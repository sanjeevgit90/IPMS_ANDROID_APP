package com.aurionpro.gsg_ipms.network.network1

import com.android.volley.*
import com.android.volley.toolbox.HttpHeaderParser
import com.android.volley.toolbox.JsonRequest
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.UnsupportedEncodingException
import java.nio.charset.Charset

open class CustomRequest : JsonRequest<JSONArray> {
    /**
     * Creates a new request.
     * @param method the HTTP method to use
     * @param url URL to fetch the JSON from
     * @param requestBody A [String] to post with the request. Null is allowed and
     * indicates no parameters will be posted along with request.
     * @param listener Listener to receive the JSON response
     * @param errorListener Error listener, or null to ignore errors.
     */
    constructor(method: Int, url: String?, requestBody: String?, listener: Response.Listener<JSONArray?>?, errorListener: Response.ErrorListener?) : super(method, url, requestBody, listener, errorListener) {}

    /**
     * Creates a new request.
     * @param url URL to fetch the JSON from
     * @param listener Listener to receive the JSON response
     * @param errorListener Error listener, or null to ignore errors.
     */
    constructor(url: String?, listener: Response.Listener<JSONArray?>?, errorListener: Response.ErrorListener?) : super(Method.GET, url, null, listener, errorListener) {}

    /**
     * Creates a new request.
     * @param method the HTTP method to use
     * @param url URL to fetch the JSON from
     * @param listener Listener to receive the JSON response
     * @param errorListener Error listener, or null to ignore errors.
     */
    constructor(method: Int, url: String?, listener: Response.Listener<JSONArray?>?, errorListener: Response.ErrorListener?) : super(method, url, null, listener, errorListener) {}

    /**
     * Creates a new request.
     * @param method the HTTP method to use
     * @param url URL to fetch the JSON from
     * @param jsonRequest A [JSONArray] to post with the request. Null is allowed and
     * indicates no parameters will be posted along with request.
     * @param listener Listener to receive the JSON response
     * @param errorListener Error listener, or null to ignore errors.
     */
    constructor(method: Int, url: String?, jsonRequest: JSONArray?, listener: Response.Listener<JSONArray?>?, errorListener: Response.ErrorListener?) : super(method, url, jsonRequest?.toString(), listener, errorListener) {}

    /**
     * Creates a new request.
     * @param method the HTTP method to use
     * @param url URL to fetch the JSON from
     * @param jsonRequest A [JSONObject] to post with the request. Null is allowed and
     * indicates no parameters will be posted along with request.
     * @param listener Listener to receive the JSON response
     * @param errorListener Error listener, or null to ignore errors.
     */
    constructor(method: Int, url: String?, jsonRequest: JSONObject?, listener: Response.Listener<JSONArray?>?, errorListener: Response.ErrorListener?) : super(method, url, jsonRequest?.toString(), listener, errorListener) {
        setRetryPolicy()
    }

    /**
     * Constructor which defaults to `GET` if `jsonRequest` is
     * `null`, `POST` otherwise.
     *
     * //@see #MyjsonPostRequest(int, String, JSONArray, Listener, ErrorListener) */
    constructor(url: String?, jsonRequest: JSONArray?, listener: Response.Listener<JSONArray?>?, errorListener: Response.ErrorListener?) : this(if (jsonRequest == null) Method.GET else Method.POST, url, jsonRequest, listener, errorListener) {}

    /**
     * Constructor which defaults to `GET` if `jsonRequest` is
     * `null`, `POST` otherwise.
     *
     * //@see #MyjsonPostRequest(int, String, JSONObject, Listener, ErrorListener)
     */
    constructor(url: String?, jsonRequest: JSONObject?, listener: Response.Listener<JSONArray?>?, errorListener: Response.ErrorListener?) : this(if (jsonRequest == null) Method.GET else Method.POST, url, jsonRequest, listener, errorListener) {}

    override fun parseNetworkResponse(response: NetworkResponse): Response<JSONArray> {
        var jsonString = ""
        return try {
            jsonString = String(response.data, Charset.forName(PROTOCOL_CHARSET))
            val intervention = JSONArray(jsonString)
            if (intervention is JSONArray) {
            } else {
                val createarr = JSONArray()
                val `object` = JSONObject()
                `object`.put("str", jsonString)
                createarr.put(`object`)
                jsonString = createarr.toString()
            }
            Response.success(JSONArray(jsonString), HttpHeaderParser.parseCacheHeaders(response))
        } catch (e: UnsupportedEncodingException) {
            Response.error(ParseError(e))
        } catch (je: JSONException) {
            try {
                return if (jsonString.equals("", ignoreCase = true)) {
                    val jsonArray = JSONArray()
                    Response.success(jsonArray, HttpHeaderParser.parseCacheHeaders(response))
                } else {
                    val jsonArray = JSONArray()
                    val jsonObject = JSONObject(jsonString)
                    jsonArray.put(jsonObject)
                    Response.success(jsonArray, HttpHeaderParser.parseCacheHeaders(response))
                }
            } catch (ex: JSONException) {
                ex.printStackTrace()
                /*
            JSONArray createarr = new JSONArray();
            JSONObject object = new JSONObject();*/
                /* try {
                object.put("str",jsonString);
                createarr.put(object);
                jsonString =createarr.toString();
                return Response.success(new JSONArray(object.toString()), HttpHeaderParser.parseCacheHeaders(response));
            } catch (JSONException e) {
                e.printStackTrace();
            }*/
            }
            Response.error(ParseError(je))
        }
    }

    override fun parseNetworkError(volleyError: VolleyError): VolleyError {
        return super.parseNetworkError(volleyError)
    }

    fun isJSONobj(test: String?): Boolean {
        try {
            JSONObject(test)
        } catch (ex: JSONException) {
            // edited, to include @Arthur's comment
            // e.g. in case JSONArray is valid as well...
            try {
                JSONArray(test)
            } catch (ex1: JSONException) {
                return false
            }
        }
        return true
    }

    fun setRetryPolicy() {
        this.retryPolicy = DefaultRetryPolicy(
                110000,
                DEFAULT_MAX_RETRIES,
                DEFAULT_BACKOFF_MULT)
    }

    companion object {
        protected const val PROTOCOL_CHARSET = "utf-8"

        /** The default number of retries  */
        const val DEFAULT_MAX_RETRIES = 1

        /** The default backoff multiplier  */
        const val DEFAULT_BACKOFF_MULT = 1f
    }
}