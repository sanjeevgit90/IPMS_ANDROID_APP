package com.aurionpro.gsg_ipms.network

import android.app.AlertDialog
import android.app.ProgressDialog
import android.content.Context
import android.content.DialogInterface
import android.graphics.Bitmap
import android.util.Log
import androidx.fragment.app.FragmentManager
import com.android.volley.AuthFailureError
import com.android.volley.Response
import com.android.volley.toolbox.Volley
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.network.network1.fileupload.DataPart
import com.aurionpro.gsg_ipms.network.network1.fileupload.VolleyMultipartRequest
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility.isConnectingToInternet
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.util.*

class UploadImageVolleyRequest private constructor() {
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var strToken: String? = ""

    interface VolleyCallback {
        fun onSuccessResponse(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?)
        fun onErrorResponse(api: ApiRequestReferralCode?, error: String?, fragmentCommunicator: OnFragmentCommunicator?)
    }

    //VolleyRequestArray requestMenuList = null;
    var volleyMultipartRequest: VolleyMultipartRequest? = null
    fun postServerJsonResponse(method: Int, context: Context?, api: ApiRequestReferralCode?, bitmap: Bitmap, fragmentCommunicator: OnFragmentCommunicator?, fragmentManager: FragmentManager?) {
        //JSONObject jsonObject = new JSONObject();UPDATEPRSTASK
        var requestUrl: String? = ""
        try {
            sharedPreferenceManager = SharedPreferenceManager.instance
            strToken = sharedPreferenceManager!!.getStringValue(Constant.USERTOKEN, "")
            if (isConnectingToInternet(context)) {
                showProgressDialog(context)
                when (api) {
                    ApiRequestReferralCode.UPLOAD_IMAGE -> requestUrl = ApiConstant.ticketcaptureImg
                    ApiRequestReferralCode.UPLOADPROFILE_IMG -> requestUrl = ApiConstant.uploadprofileimg
                    ApiRequestReferralCode.UPLOAD_PO_IMAGE -> requestUrl = ApiConstant.po_uploadtaskattachment + "/poimage"
                    ApiRequestReferralCode.DELETE_IMAGE -> requestUrl = ApiConstant.deletefile
					else -> {}
				}

                //   String requestUrl = ApiConstant.captureImg;
                volleyMultipartRequest = object : VolleyMultipartRequest(Method.POST, requestUrl!! /*ROOT_URL*/,
                        Response.Listener { response ->
                            try {
                                val obj = JSONObject(String(response.data))
                                hideProgressDialog()
                                // Log.i("", "get Response:>>> " + response);
                                (context as RestApiJsonArrayCall.VolleyCallback).onSuccessResponse(api, null, null, obj, fragmentCommunicator)

                                //   {"fileName":"5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","filePath":"\/uploadFile\/ticktaskupload\/5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","status":"SUCCESS"}
                                //Toast.makeText(context, obj.getString("message"), Toast.LENGTH_SHORT).show();
                            } catch (e: JSONException) {
                                e.printStackTrace()
                            }
                        },
                        Response.ErrorListener { error ->
                            Log.i("VolleyError", " VolleyError$error")
                            var jsonError: String? = ""
                            hideProgressDialog()
                            //((VolleyCallback) context).onErrorResponse(api,error.toString() /*jsonError*/,fragmentCommunicator);
                            val networkResponse = error.networkResponse
                            if (networkResponse != null && networkResponse.data != null) {
                                jsonError = String(networkResponse.data)
                                try {
                                    (context as RestApiJsonArrayCall.VolleyCallback).onErrorResponse(api, jsonError, fragmentCommunicator)
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            } else {
                                (context as RestApiJsonArrayCall.VolleyCallback).onErrorResponse(api, error.toString() /*jsonError*/, fragmentCommunicator)
                            }
                        }) {

                    //TODO : Check for this
//                    override fun getByteData(): Map<String, DataPart> {
//                        val params: MutableMap<String, DataPart> = HashMap()
//                        val imagename = System.currentTimeMillis()
//                        params["file"] = DataPart("$imagename.png", getFileDataFromDrawable(bitmap))
//                        return params
//                    }

                    @Throws(AuthFailureError::class)
                    override fun getHeaders(): Map<String, String> {
                        val params: MutableMap<String, String> = HashMap()
                        //  params.put("Content-Type", "application/json");
                        params[AUTHORIZATION] = strToken!!
                        return params
                    }
                }

                //adding the request to volley
                Volley.newRequestQueue(context).add(volleyMultipartRequest)
            } else {
                showNetworkError(context)
                Log.i("NetworkError", "network error")
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getFileDataFromDrawable(bitmap: Bitmap): ByteArray {
        val byteArrayOutputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream)
        return byteArrayOutputStream.toByteArray()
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
                    if (volleyMultipartRequest != null) {
                        volleyMultipartRequest!!.cancel()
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
        val instance = UploadImageVolleyRequest()
        const val AUTHORIZATION = "authorization"

        private val uniqueTag: String
            private get() {
                val time = Date().time
                return time.toString()
            }
    }
}