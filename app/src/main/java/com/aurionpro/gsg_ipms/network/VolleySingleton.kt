package com.aurionpro.gsg_ipms.network

import android.content.Context
import com.android.volley.RequestQueue
import com.android.volley.toolbox.Volley

class VolleySingleton {

    var _requestQueue: RequestQueue? = null
    fun getRequestQueue(_context: Context?): RequestQueue? {
        if (_requestQueue == null) {
            _requestQueue = Volley.newRequestQueue(_context)
        }
        return _requestQueue
    }

    fun cancelRequest(TAG: String?) {
        if (_requestQueue != null) {
            _requestQueue!!.cancelAll(TAG)
        }
    }

    companion object {
        val instance = VolleySingleton()
    }
}