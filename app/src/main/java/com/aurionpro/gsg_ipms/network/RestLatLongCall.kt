package com.aurionpro.gsg_ipms.network

import android.app.AlertDialog
import android.app.ProgressDialog
import android.content.Context
import android.content.DialogInterface
import android.util.Log
import androidx.fragment.app.FragmentManager
import com.android.volley.AuthFailureError
import com.android.volley.Response
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.isConnectingToInternet
import org.json.JSONObject
import java.util.*

class RestLatLongCall private constructor() {
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var strToken: String? = ""

    interface VolleyCallback {
        fun onSuccessResponse(api: ApiRequestReferralCode?, Lat: Double?, Lng: Double?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?)
        fun onErrorResponse(api: ApiRequestReferralCode?, error: String?, fragmentCommunicator: OnFragmentCommunicator?)
    }

    var requestMenuList: VolleyRequest? = null
    fun postServerJsonResponse1(method: Int, context: Context, api: ApiRequestReferralCode, jobject: JSONObject?, lat: Double, lng: Double, fragmentCommunicator: OnFragmentCommunicator?, fragmentManager: FragmentManager?) {
        // JSONObject jsonObject = new JSONObject();
        var requestUrl = ""
        try {
            sharedPreferenceManager = SharedPreferenceManager.instance
            strToken = sharedPreferenceManager!!.getStringValue(Constant.USERTOKEN, "")
            if (isConnectingToInternet(context)) {
                showProgressDialog(context)
                when (api) {
                    ApiRequestReferralCode.TRIPDESTINATIONADDRESS -> requestUrl = "https://app.locate365.in/get-address?lat=$lat&long=$lng"
					else -> {}
				}
                Log.i("", "set password at object:>>> $requestUrl")
                requestMenuList = object : VolleyRequest(context, method, uniqueTag,
                        requestUrl, jobject!!, Response.Listener { response ->
                    hideProgressDialog()
                    // Log.i("", "get Response:>>> " + response);
                    (context as VolleyCallback).onSuccessResponse(api, lat, lng, response, fragmentCommunicator)
                }, Response.ErrorListener { error ->
                    Log.i("VolleyError", " VolleyError$error")
                    var jsonError: String? = ""
                    hideProgressDialog()
                    val networkResponse = error.networkResponse
                    if (networkResponse != null && networkResponse.data != null) {
                        jsonError = String(networkResponse.data)
                        try {
                            (context as VolleyCallback).onErrorResponse(api, jsonError, fragmentCommunicator)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    } else {
                        (context as VolleyCallback).onErrorResponse(api, error.toString() /*jsonError*/, fragmentCommunicator)
                    }
                }) {
                    @Throws(AuthFailureError::class)
                    override fun getHeaders(): Map<String, String> {
                        val params: MutableMap<String, String> = HashMap()
                        params["Content-Type"] = "application/json"
                        params["Accept"] = "application/json"
                        if (api != ApiRequestReferralCode.LOGIN) {
                            if (api == ApiRequestReferralCode.TRIPLOGIN) {
                            } else if (api == ApiRequestReferralCode.TRIPSEARCH || api == ApiRequestReferralCode.TRIPDESTINATIONADDRESS || api == ApiRequestReferralCode.TRIPSourceADDRESS) {
                                val authToken = sharedPreferenceManager!!.getStringValue(Constant.TRIP_AUTHTOCKEN, "")
                                params["authToken"] = authToken!!
                            } else {
                                params[AUTHORIZATION] = strToken!!
                            }
                        }
                        return params
                    }
                }
                VolleySingleton.instance.getRequestQueue(context)
                        ?.add(requestMenuList)
            } else {
                hideOverlay(fragmentManager)
                //Utility.showToastOverlay(fragmentManager,"Please check internet connection!", R.mipmap.error_icon);
                showNetworkError(context)
                //   Utility.showToastOverlay(fragmentManager,"Please check internet connection!",R.mipmap.error_icon);
                Log.i("NetworkError", "network error")
                // ((VolleyCallback)context).onErrorResponse(api, null);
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
            e.printStackTrace()
        }
    }

    /*public void showProgressDialog1(Context context) {
        try {
            hideProgressDialog();
            mProgressDialog1 = new ProgressDialog(context, AlertDialog.THEME_HOLO_LIGHT);
            mProgressDialog1.setMessage("Please Wait.......");
            mProgressDialog1.setIndeterminate(false);
            mProgressDialog1.setCancelable(false);
            mProgressDialog1.setButton(DialogInterface.BUTTON_NEGATIVE, "Cancel", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    try {
                        if (requestMenuList != null) {
                            requestMenuList.cancel();
                        }
                    } catch (Exception e) {
                    }
                    hideProgressDialog();
                }
            });
            mProgressDialog1.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }*/
    /* public  void hideProgressDialog1() {
        try {
            if (mProgressDialog1 != null && mProgressDialog1.isShowing()) {
                mProgressDialog1.dismiss();
            }
            mProgressDialog1 = null;
        } catch (Exception e) {
        }
    }*/
    fun hideProgressDialog() {
        try {
            if (mProgressDialog != null && mProgressDialog!!.isShowing) {
                mProgressDialog!!.dismiss()
            }
            mProgressDialog = null
        } catch (e: Exception) {
        }
    }

    private fun showNetworkError(context: Context) {
        showErrorPopup(context, "No Network", "Please check the internet connection")
    }

    private fun showResponseError(context: Context) {
        showErrorPopup(context, "No Data", "Please try after sometime")
    }

    private var mAlertDialog: AlertDialog? = null
    private var mProgressDialog: ProgressDialog? = null
    private val mProgressDialog1: ProgressDialog? = null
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
        val instance= RestLatLongCall()

        private val uniqueTag: String
            private get() {
                val time = Date().time
                return time.toString()
            }
    }
}