package com.aurionpro.gsg_ipms.network

import android.util.Log
import com.android.volley.Response
import com.android.volley.VolleyError
import com.aurionpro.gsg_ipms.network.ApiHandler.OnResponseListener

/**
 * A simple adapter between OnResponseListener and volley.Response.Listener + volley.Response.ErrorListener
 *
 * @param <T>
</T> */
internal class VolleyResponseListenerAdapter<T>(private val mListener: OnResponseListener<T>?) : Response.Listener<T>, Response.ErrorListener {
    override fun onResponse(response: T) {
        Log.d(TAG, response.toString())
        mListener?.onResponse(response)
    }

    override fun onErrorResponse(error: VolleyError) {
        logError(error)
        mListener?.onResponseError(error)
    }

    private fun logError(error: VolleyError) {
        Log.d(TAG, error.toString())
        val response = error.networkResponse
        if (response != null) {
            Log.d(TAG, "statuscode = " + response.statusCode)
            Log.d(TAG, "data = " + String(response.data))
            Log.d(TAG, "notmodified = " + response.notModified)
        }
    }

    companion object {
        private const val TAG = "RequestManager" //Keeping the tag the same as RequestManager for easy log filtering
    }
}