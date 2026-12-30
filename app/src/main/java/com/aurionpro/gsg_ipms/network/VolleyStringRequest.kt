package com.aurionpro.gsg_ipms.network

import android.content.Context
import android.util.Log
import com.android.volley.*
import com.android.volley.toolbox.StringRequest
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager.Companion.instance
import java.io.UnsupportedEncodingException
import java.util.*

open class VolleyStringRequest : StringRequest {
    private var apiTag: String? = null
    private val headers: Map<String, String>? = null
    var context: Context? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null

    constructor(url: String?, listener: Response.Listener<String?>?, errorListener: Response.ErrorListener?) : super(url, listener, errorListener) {}
    constructor(context: Context?, method: Int, body: String, tag: String?, url: String?, listener: Response.Listener<String>, errorListener: Response.ErrorListener?) : super(method, url, listener, errorListener) {
        this.context = context
        request_body = body
        apiTag = tag
        this.tag = apiTag!!
    }

    @Throws(AuthFailureError::class)
    override fun getHeaders(): Map<String, String> {
        sharedPreferenceManager = instance
        val params = HashMap<String, String>()
        params[CONTENT_TYPE] = CONTENT_TYPE_VALUE
        if (!apiTag.equals(Constant.TAG_LOGIN, ignoreCase = true)) {
            params[AUTHORIZATION] = sharedPreferenceManager!!.getStringValue(Constant.USERTOKEN, "")!!
        }
        return params
    }

    @Throws(AuthFailureError::class)
    override fun getBody(): ByteArray? {
        return try {
            if (request_body == null)
                null
            else
                request_body!!.toByteArray(charset("utf-8"))
        } catch (uee: UnsupportedEncodingException) {
            VolleyLog.wtf("Unsupported Encoding while trying to get the bytes of %s using %s", request_body, "utf-8")
            super.getBody()
        }
    }

    override fun setTag(tag: Any): Request<*> {
        return super.setTag(tag)
    }

    override fun deliverResponse(response: String) {
        super.deliverResponse(response)
    }

    override fun parseNetworkResponse(response: NetworkResponse): Response<String> {
        Log.e("VolleyStringRequest", response.data.size.toString() + "")
        return super.parseNetworkResponse(response)
    }

    override fun getErrorListener(): Response.ErrorListener {
        Log.e("VolleyStringRequest", "error")
        return super.getErrorListener()
    }

    companion object {
        const val CONTENT_TYPE = "Content-Type"
        const val CONTENT_TYPE_VALUE = "application/json; charset=utf-8"
        const val AUTHORIZATION = "authorization"
        const val X_Auth_Token = "X-Auth-Token"
        var request_body: String? = null
    }
}