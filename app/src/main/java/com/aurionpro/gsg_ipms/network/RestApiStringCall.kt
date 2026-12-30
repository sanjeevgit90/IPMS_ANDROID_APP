package com.aurionpro.gsg_ipms.network

import android.app.AlertDialog
import android.app.ProgressDialog
import android.content.Context
import android.content.DialogInterface
import android.util.Log
import com.android.volley.AuthFailureError
import com.android.volley.Response
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility.isConnectingToInternet
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

class RestApiStringCall private constructor() {
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var strToken: String? = ""

    interface VolleyCallback {
        fun onSuccessResponse(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?)
        fun onErrorResponse(api: ApiRequestReferralCode?, error: String?, fragmentCommunicator: OnFragmentCommunicator?)
    }

    var requestMenuList: VolleyStringRequest? = null
    fun postServerJsonResponse1(method: Int, context: Context?, api: ApiRequestReferralCode, body: String?, fragmentCommunicator: OnFragmentCommunicator?) {
        var body = body
        val jsonObject = JSONObject()
        var requestUrl = ""
        try {
            showProgressDialog(context)
            sharedPreferenceManager = SharedPreferenceManager.instance
            strToken = sharedPreferenceManager!!.getStringValue(Constant.USERTOKEN, "")
            if (isConnectingToInternet(context)) {
                when (api) {
                    ApiRequestReferralCode.GETPROFILE_BYID -> {
                        requestUrl = ApiConstant.profileByid + "/" + body
                        body = null
                    }
                    ApiRequestReferralCode.DELETE_IMAGE -> requestUrl = ApiConstant.deletefile
                    ApiRequestReferralCode.GETUSER -> requestUrl = ApiConstant.getUser + "?id=" + body
					else -> {}
				}
                Log.i("API: ", "Current URL:>>> $requestUrl")
                // Log.i("", "set password at object:>>> " + jsonObject);
                //VolleyStringRequest requestMenuList = new VolleyStringRequest(context, method, null,getUniqueTag(),requestUrl)
                requestMenuList = object : VolleyStringRequest(context, method, body!!, uniqueTag,
                        requestUrl, Response.Listener { response ->
                    hideProgressDialog()
                    // Log.i("API: ", "Current response:>>> " +response);
                    (context as VolleyCallback).onSuccessResponse(api, response, null, null, fragmentCommunicator)
                }, Response.ErrorListener { error ->
                    hideProgressDialog()
                    Log.e("VolleyError", " VolleyError$error")
                    // com.android.volley.TimeoutError
                    var jsonError: String? = ""
                    //((VolleyCallback) context).onErrorResponse(api,error.toString() /*jsonError*/,fragmentCommunicator);
                    val networkResponse = error.networkResponse
                    if (networkResponse != null && networkResponse.data != null) {
                        jsonError = String(networkResponse.data)
                        try {
                            //{"statusCode":"SC403","status":"TOKEN_INVALID","statusMessage":"Token is Invalid","additionalStatusMessage":"Token is Invalid"}
                            val jsonObject1 = JSONObject(jsonError)
                            // String statusMessage = jsonObject1.getString("statusMessage");
                            (context as VolleyCallback).onErrorResponse(api, jsonError /*jsonError*/, fragmentCommunicator)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                    } else if (error.toString().contains("volley.TimeoutError")) {
                        (context as VolleyCallback).onErrorResponse(api, "TimeoutError" /*jsonError*/, fragmentCommunicator)
                    } else if (error.toString().contains("volley.NoConnectionError")) {
                        (context as VolleyCallback).onErrorResponse(api, "NoConnectionError" /*jsonError*/, fragmentCommunicator)
                    }
                    //com.android.volley.NoConnectionError: java.net.ConnectException: Connection refused
                }) {
                    /*  @Override
                    protected Map<String, String> getParams()
                    {
                        Log.e("params", passedparams + "");
                        return passedparams;
                    }*/
                    @Throws(AuthFailureError::class)
                    override fun getHeaders(): Map<String, String> {
                        val params: MutableMap<String, String> = HashMap()
                        params["Content-Type"] = "application/json"
                        if (api != ApiRequestReferralCode.LOGIN) {
                            params[X_Auth_Token] = strToken!!
                        }
                        return params
                    }
                }
                VolleySingleton.instance.getRequestQueue(context)?.add(requestMenuList)
            } else {
                showNetworkError(context)
                // ((VolleyCallback) context).onErrorResponse(api, null);
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun showProgressDialog(context: Context?) {
        try {
            hideProgressDialog()
            mProgressDialog = ProgressDialog(context, AlertDialog.THEME_HOLO_LIGHT)
            mProgressDialog!!.setMessage("Please Wait...")
            mProgressDialog!!.isIndeterminate = false
            mProgressDialog!!.setCancelable(false)
            mProgressDialog!!.setButton(DialogInterface.BUTTON_NEGATIVE, "Cancel") { dialog, which ->
                try {
                    if (requestMenuList != null) {
                        requestMenuList!!.cancel()
                    }
                } catch (e: Exception) {
                }
                hideProgressDialog()
            }
            mProgressDialog!!.show()
        } catch (e: Exception) {
        }
    }

    fun hideProgressDialog() {
        try {
            if (mProgressDialog != null && mProgressDialog!!.isShowing) {
                mProgressDialog!!.dismiss()
            }
            mProgressDialog = null
        } catch (e: Exception) {
        }
    }

    private fun showNetworkError(context: Context?) {
        showErrorPopup(context!!, "No Network", "Please check the internet connection")
    }

    private fun showResponseError(context: Context) {
        showErrorPopup(context, "No Data", "Please try after sometime")
    }

    private var mAlertDialog: AlertDialog? = null
    private var mProgressDialog: ProgressDialog? = null
    private fun showErrorPopup(context: Context, title: String, message: String) {
        try {
            hideErrorPopup()
            val builder = AlertDialog.Builder(context, AlertDialog.THEME_HOLO_LIGHT)
            builder.setTitle(title).setMessage(message).setCancelable(false).setPositiveButton("OK"
            ) { dialog, id -> dialog.dismiss() }
            mAlertDialog = builder.create()
            mAlertDialog?.show()
        } catch (e: Exception) {
        }
    }

    private fun hideErrorPopup() {
        try {
            if (mAlertDialog != null) {
                mAlertDialog!!.dismiss()
            }
            mAlertDialog = null
        } catch (e: Exception) {
        }
    }

    companion object {
        val instance = RestApiStringCall()

        private val uniqueTag: String
            private get() {
                val time = Date().time
                return time.toString()
            }
    }
}