package com.aurionpro.gsg_ipms.network

import android.content.Context
import android.util.Log
import com.android.volley.*
import com.android.volley.toolbox.JsonArrayRequest
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager.Companion.instance
import org.json.JSONArray
import java.util.*

class VolleyRequestArray private constructor(method: Int, url: String, jsonRequest: JSONArray,
                                             listener: Response.Listener<JSONArray>, errorListener: Response.ErrorListener) : JsonArrayRequest(method, url, jsonRequest, listener, errorListener) {
    private var apiTag: String? = null
    private lateinit var headers: Map<String, String>
    var context: Context? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null

    /*public VolleyRequestArray(Context context, String apiTag,
                              JSONObject jsonRequest, Listener<JSONArray> listener,
                              ErrorListener errorListener) {

	   this(Method.POST, apiTag, jsonRequest, listener, errorListener);

        setRetryPolicy();
		this.context = context;
	}
	public VolleyRequestArray(Context context, String apiTag, Boolean isGet, String url,
                              JSONObject jsonRequest, Listener<JSONObject> listener,
                              ErrorListener errorListener) {
		super(Method.GET, url, jsonRequest,
				listener, errorListener);



		setRetryPolicy();
		Log.d("url", String.valueOf(url));

		this.context = context;
		this.apiTag = apiTag;
	}*/
    constructor(context: Context?, method: Int, apiTag: String?, url: String,
                jsonRequest: JSONArray, listener: Response.Listener<JSONArray>,
                errorListener: Response.ErrorListener) : this(method, url, jsonRequest,
            listener, errorListener) {
        setRetryPolicy()
        Log.i("url=>>>>>>>", "" + url)
        this.apiTag = apiTag
        this.context = context
        this.tag = apiTag
    }

    @Throws(AuthFailureError::class)
    override fun getParams(): Map<String, String> {
        // TODO Auto-generated method stub
        return super.getParams()
    }

    @Throws(AuthFailureError::class)
    override fun getHeaders(): Map<String, String> {
        // TODO Auto-generated method stub
        sharedPreferenceManager = instance
        val params = HashMap<String, String>()
        params[CONTENT_TYPE] = CONTENT_TYPE_VALUE
        if (!apiTag.equals(Constant.TAG_LOGIN, ignoreCase = true)) {
            params[AUTHORIZATION] = sharedPreferenceManager!!.getStringValue(Constant.USERTOKEN, "")!!
        }
        if (ApiHandler.instance.securityToken != null) {
            Log.i("", "IF TOKEN NOT NULL =====> " + ApiHandler.instance.securityToken)
            //params.put(AUTHORIZATION, "Basic " + ApiHandler.getInstance().getSecurityToken());
        } else {
            //Log.i("","IF TOKEN IS NULL =====> "+sharedPreferenceManager.getStringValue(Constants.SECURITY_TOKEN,null));
            //params.put(AUTHORIZATION,"Basic " + sharedPreferenceManager.getStringValue(Constants.SECURITY_TOKEN,null));
        }
        Log.i("Volley", "Value of AuthCode $params")
        return params
    }

    override fun parseNetworkResponse(response: NetworkResponse): Response<JSONArray> {
        // TODO Auto-generated method stub
        headers = response.headers
        val authCode = headers.get(AUTHORIZATION)
        Log.i("Volley", "Value of AuthCode in Res==>$authCode")
        if (authCode != null) ApiHandler.instance.securityToken = authCode
        return super.parseNetworkResponse(response)
    }

    override fun parseNetworkError(volleyError: VolleyError): VolleyError {
        return super.parseNetworkError(volleyError)
    }

    override fun deliverResponse(response: JSONArray) {
        // TODO Auto-generated method stub

        // try {
        // response.putOpt(ConstantJSONParameter.API_TAG, apiTag);
        // if (Constants.LOGIN_TAG.equals(apiTag) && headers != null) {
        // response.putOpt(ConstantJSONParameter.SECURE_TOKEN,
        // headers.get(ConstantJSONParameter.SECURE_TOKEN));
        // }
        // } catch (JSONException e) {
        // // TODO Auto-generated catch block
        // e.printStackTrace();
        // }
        super.deliverResponse(response)
        Log.v("response", "response")
    }

    fun setRetryPolicy() {
        this.retryPolicy = DefaultRetryPolicy(
                30000,
                DEFAULT_MAX_RETRIES,
                DEFAULT_BACKOFF_MULT)
    }

    fun updateRetryPolicyForUploadApiCall() {
        this.retryPolicy = DefaultRetryPolicy(
                60000,
                DEFAULT_MAX_RETRIES,
                DEFAULT_BACKOFF_MULT)
    }

    override fun getErrorListener(): Response.ErrorListener {
        Log.v("response_error", "error")
        return super.getErrorListener()
    }

    companion object {
        const val CONTENT_TYPE = "Content-Type"

        /*public static final String CONTENT_TYPE_VALUE = "application/json; charset=utf-8";*/
        const val CONTENT_TYPE_VALUE = "application/json"
        const val AUTHORIZATION = "authorization"
        const val X_Auth_Token = "x-auth-token"
        const val DEFAULT_TIMEOUT_MS = 2500

        /** The default number of retries  */
        const val DEFAULT_MAX_RETRIES = 0

        /** The default backoff multiplier  */
        const val DEFAULT_BACKOFF_MULT = 1f
    }

    init {
        setRetryPolicy()
    }
}