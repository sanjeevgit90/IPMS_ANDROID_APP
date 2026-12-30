package com.aurionpro.gsg_ipms.network

import android.content.Context
import com.android.volley.*
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.utility.Utility.isConnectingToInternet
import java.security.cert.CertificateException
import javax.net.ssl.SSLException
import javax.net.ssl.SSLHandshakeException

object VolleyErrorHelper {
    /**
     * Returns appropriate message which is to be displayed to the user against
     * the specified error object.
     *
     * @param error
     * @param context
     * @return
     */
    fun getMessage(error: Any, context: Context): String {
        if (error is TimeoutError) {
            return context.resources.getString(R.string.technical_glitch)
        } else if (error is AuthFailureError) {
            return context.resources.getString(R.string.technical_glitch)
        } else if (error is SSLHandshakeException || error is CertificateException || error is SSLException) {
            return context.resources.getString(R.string.technical_glitch)
        } else if (error is NoConnectionError) {
            return if (error.cause is SSLHandshakeException || error.cause is SSLException || error.cause is CertificateException) {
                context.resources.getString(R.string.technical_glitch)
            } else if (isConnectingToInternet(context)) {
                context.resources.getString(R.string.technical_glitch)
            } else {
                context.resources.getString(R.string.volley_no_connection)
            }
        } else if (isServerProblem(error)) {
            return handleServerError(error, context)
        } else if (isNetworkProblem(error)) {
            return context.resources.getString(R.string.volley_no_internet)
        }
        return context.resources.getString(R.string.technical_glitch)
    }

    /**
     * Determines whether the error is related to network
     *
     * @param error
     * @return
     */
    private fun isNetworkProblem(error: Any): Boolean {
        return error is NetworkError
    }

    /**
     * Determines whether the error is related to server
     *
     * @param error
     * @return
     */
    private fun isServerProblem(error: Any): Boolean {
        return (error is ServerError
                || error is AuthFailureError)
    }

    /**
     * Handles the server error, tries to determine whether to show a stock
     * message or to show a message retrieved from the server.
     *
     * @param err
     * @param context
     * @return
     */
    private fun handleServerError(err: Any, context: Context): String {
        val error = err as VolleyError
        val response = error.networkResponse
        return if (response != null) {
            when (response.statusCode) {
                403 -> context.resources.getString(R.string.technical_glitch)
                404 -> context.resources.getString(R.string.technical_glitch)
                422, 401, 888 -> context.resources.getString(R.string.technical_glitch)
                else -> context.resources.getString(R.string.technical_glitch)
            }
        } else {
            context.resources.getString(R.string.technical_glitch)
        }
    }
}