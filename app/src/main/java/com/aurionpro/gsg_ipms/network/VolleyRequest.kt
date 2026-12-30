package com.aurionpro.gsg_ipms.network

import android.content.Context
import android.util.Log
import com.android.volley.*
import com.android.volley.toolbox.HttpHeaderParser
import com.android.volley.toolbox.HttpHeaderParser.*
import com.android.volley.toolbox.JsonObjectRequest
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager.Companion.instance
import org.json.JSONException
import org.json.JSONObject
import java.io.UnsupportedEncodingException
import java.nio.charset.Charset
import java.util.*

open class VolleyRequest : JsonObjectRequest {
    private var apiTag: String? = null
    private var headers: Map<String, String>? = null
    var context: Context? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null

    private constructor(method: Int, url: String, jsonRequest: JSONObject,
                        listener: Response.Listener<JSONObject>, errorListener: Response.ErrorListener) : super(method, url, jsonRequest, listener, errorListener) {
        setRetryPolicy()
    }

    constructor(context: Context?, apiTag: String,
                jsonRequest: JSONObject, listener: Response.Listener<JSONObject>,
                errorListener: Response.ErrorListener) : this(Method.POST, apiTag, jsonRequest, listener, errorListener) {
        setRetryPolicy()
        this.context = context
    }

    constructor(context: Context?, apiTag: String?, isGet: Boolean?, url: String,
                jsonRequest: JSONObject?, listener: Response.Listener<JSONObject?>?,
                errorListener: Response.ErrorListener?) : super(Method.GET, url, jsonRequest,
            listener, errorListener) {
        setRetryPolicy()
        Log.d("url", url)
        this.context = context
        this.apiTag = apiTag
    }

    constructor(context: Context?, method: Int, apiTag: String?, url: String,
                jsonRequest: JSONObject, listener: Response.Listener<JSONObject>,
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
        /*if(!(apiTag.equalsIgnoreCase(Constant.TAG_LOGIN))) {
			params.put(X_Auth_Token, sharedPreferenceManager.getStringValue(Constant.USERTOKEN, ""));
		}*/if (ApiHandler.instance.securityToken != null) {
            Log.i("", "IF TOKEN NOT NULL =====> " + ApiHandler.instance.securityToken)
            //params.put(AUTHORIZATION, "Basic " + ApiHandler.getInstance().getSecurityToken());
        } else {
            //Log.i("","IF TOKEN IS NULL =====> "+sharedPreferenceManager.getStringValue(Constants.SECURITY_TOKEN,null));
            //params.put(AUTHORIZATION,"Basic " + sharedPreferenceManager.getStringValue(Constants.SECURITY_TOKEN,null));
        }
        Log.i("Volley", "Value of AuthCode $params")
        return params
    }

    override fun parseNetworkResponse(response: NetworkResponse): Response<JSONObject> {
        // TODO Auto-generated method stub
        headers = response.headers
        /*String authCode=headers.get(AUTHORIZATION);
		Log.i("Volley", "Value of AuthCode in Res==>"+authCode );
		if(authCode!=null)
		ApiHandler.getInstance().setSecurityToken(authCode);*/
/*
		String jsonString="";
		try {
			jsonString = new String(response.data, HttpHeaderParser.parseCharset(response.headers));
			JSONArray intervention = new JSONArray(jsonString);

			if (intervention instanceof JSONArray) {

			}
			else {
				JSONArray createarr = new JSONArray();
				JSONObject object = new JSONObject();
				object.put("str",jsonString);
				createarr.put(object);
				jsonString =createarr.toString();

			}
			return Response.success(new JSONArray(jsonString), HttpHeaderParser.parseCacheHeaders(response));

		} catch (UnsupportedEncodingException e) {

			return Response.error(new ParseError(e));
		}
		catch (Exception e){

		}*/
        var jsonString = ""
        return try {
            jsonString = String(response.data, Charset.forName(PROTOCOL_CHARSET))
            //jsonString = String(response.data, Charset.forName("UTF-8"))
            Response.success(JSONObject(jsonString), parseCacheHeaders(response))
        } catch (e: UnsupportedEncodingException) {
            Response.error(ParseError(e))
        } catch (je: JSONException) {
            try {
                val jsonObject = JSONObject()
                jsonObject.put("str", jsonString)
                Response.success(
                        JSONObject(jsonObject.toString()), parseCacheHeaders(response))
            } catch (e: JSONException) {
                e.printStackTrace()
                Response.error(ParseError(je))
            }
        }


        //super.parseNetworkResponse(response);
    }

    override fun parseNetworkError(volleyError: VolleyError): VolleyError {
        return super.parseNetworkError(volleyError)
    }

    override fun deliverResponse(response: JSONObject) {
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
                90000,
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
}