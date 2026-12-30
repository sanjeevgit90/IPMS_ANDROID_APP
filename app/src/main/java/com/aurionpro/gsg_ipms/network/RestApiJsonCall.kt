package com.aurionpro.gsg_ipms.network

import android.app.AlertDialog
import android.app.ProgressDialog
import android.content.Context
import android.content.DialogInterface
import android.util.Log
import androidx.fragment.app.FragmentManager
import com.android.volley.AuthFailureError
import com.android.volley.Response
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import org.json.JSONArray
import org.json.JSONObject
import java.util.*

class RestApiJsonCall private constructor() {
    private lateinit var sharedPreferenceManager: SharedPreferenceManager
    private var strToken = ""

    interface VolleyCallback {
        fun onSuccessResponse(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?)
        fun onErrorResponse(api: ApiRequestReferralCode?, error: String?, fragmentCommunicator: OnFragmentCommunicator?)
    }

    var requestMenuList: VolleyRequest? = null
    fun postServerJsonResponse1(method: Int, context: Context?, api: ApiRequestReferralCode, jobject: JSONObject, fragmentCommunicator: OnFragmentCommunicator?, fragmentManager: FragmentManager?) {
        // JSONObject jsonObject = new JSONObject();
        var requestUrl = ""
        try {
            sharedPreferenceManager = SharedPreferenceManager.instance!!
            strToken = sharedPreferenceManager.getStringValue(Constant.USERTOKEN, "").toString()
            if (Utility.isConnectingToInternet(context)) {
                showProgressDialog(context)
                when (api) {
                    ApiRequestReferralCode.LOGIN -> requestUrl = ApiConstant.aai_login
                    ApiRequestReferralCode.GETMENU -> requestUrl = ApiConstant.getmenu
                    ApiRequestReferralCode.GETALLMENU -> requestUrl = ApiConstant.getallmenu
                    ApiRequestReferralCode.MENUCRUD -> requestUrl = ApiConstant.menuCRUD
                    ApiRequestReferralCode.MENUDELETE -> {
                        requestUrl = ApiConstant.menuCRUD + "/" + jobject!!["menuname"]
                        jobject.put("menuname", null)
                    }
                    ApiRequestReferralCode.ROLE_ADD_EDIT -> requestUrl = ApiConstant.role_add_edit
                    ApiRequestReferralCode.DEACTIVATE_ROLE -> {
                        requestUrl = ApiConstant.role_add_edit + "/" + jobject!!["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.ORGANIZATION_ADD_EDIT -> requestUrl = ApiConstant.organization_get_add_edit
                    ApiRequestReferralCode.ORGANIZATION_DELETE -> {
                        requestUrl = ApiConstant.organization_get_add_edit + "/" + jobject!!["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GET_ROLE_RIGHT_BYID -> {
                        requestUrl = ApiConstant.getallmenu + "/" + jobject!!["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETMYPROFIEL -> requestUrl = ApiConstant.myprofile
                    ApiRequestReferralCode.GETTICKETBYID -> {
                        requestUrl = ApiConstant.getticketbyId + "/" + jobject!!["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETTICKETVIEW -> {
                        requestUrl = ApiConstant.ticketView + "/" + jobject!!["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETPROFILE_BYID -> {
                        requestUrl = ApiConstant.profileByid + "/" + jobject!!["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETPROFILE_BYID_SUPADMIN -> {
                        requestUrl = ApiConstant.profileByid + "/" + jobject!!["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.UPDATE_TICKET_HISTORYDATA -> {
                        requestUrl = if (jobject!!["assignName"] == "") {
                            ApiConstant.ticket_task_processworkflow
                        } else {
                            ApiConstant.ticket_task_processworkflow + "?assignName=" + jobject!!["assignName"]
                        }
                        jobject.put("assignName", null)
                    }
                    ApiRequestReferralCode.SAVEMOBILEAPPKEY -> requestUrl = ApiConstant.saveMobileAppKey
                    ApiRequestReferralCode.CHANGE_PASSWORD -> requestUrl = ApiConstant.changepassword
                    ApiRequestReferralCode.FORGOT_PASSWORD -> requestUrl = ApiConstant.forgotpassword + "/" + jobject.getString("username")
                    ApiRequestReferralCode.RESET_PASSWORD -> requestUrl = ApiConstant.resetpassword
                    ApiRequestReferralCode.EDITUSER -> requestUrl = ApiConstant.editUser
                    ApiRequestReferralCode.UPDATE_USER -> requestUrl = ApiConstant.updateUser
                    ApiRequestReferralCode.GETPURCHASEORDERINFO -> {
                        requestUrl = ApiConstant.getpurchaseorderinfo + "/" + jobject!!["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GET_RCPURCHASEORDERINFO -> {
                        requestUrl = ApiConstant.getratecontractinfo + "/" + jobject!!["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETALLASSETDATA -> {
                        // requestUrl =ApiConstant.assetByFilter;
                        requestUrl = ApiConstant.assetByFilter + "?page=" + jobject!!["pageNumber"] + "&size=" + jobject!!["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.SEARCHPO -> {
                        //  requestUrl =ApiConstant.getallpobyfilter;
                        requestUrl = ApiConstant.getallpobyfilter + "?page=" + jobject["pageNumber"] + "&size=" + jobject["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETALLTASKMASTER -> {
                        requestUrl = ApiConstant.getpotasks
                        //requestUrl =ApiConstant.getpotasks+"?page="+jobject.get("pageNumber")+"&size="+jobject.get("pageSize");
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.UPDATE_TASKMASTER -> requestUrl = ApiConstant.processworkflow
                    ApiRequestReferralCode.RC_Task_UPDATE_TASKMASTER -> requestUrl = ApiConstant.rctaskprocessworkflow
                    ApiRequestReferralCode.GETALLTICKETDATA -> {
                        //requestUrl =ApiConstant.getTicketByFilter;
                        requestUrl = ApiConstant.getTicketByFilter + "?page=" + jobject["pageNumber"] + "&size=" + jobject["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETALLCATEGORY -> requestUrl = ApiConstant.getAllCategoryList
                    ApiRequestReferralCode.PO_GETALLCATEGORY -> requestUrl = ApiConstant.getAllParentCategory
                    ApiRequestReferralCode.PO_GETALLSUBCATEGORY -> {
                        requestUrl = ApiConstant.getActiveSubCategoryfromParent + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETSUBALLCATEGORY -> {
                        requestUrl = ApiConstant.getSubcategoryByCategory + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETLOCATIONBYCITY -> {
                        requestUrl = ApiConstant.getActiveLocationFromCity + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETALL_ASSET_FORDROPDOWN -> {
                        requestUrl = ApiConstant.getAllLocationList
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETALLLOCATIONFORDROPDOWN -> requestUrl = ApiConstant.getAllLocationList
                    ApiRequestReferralCode.GETALLCLASSIFICATIONS -> requestUrl = ApiConstant.getAllClassificationList
                    ApiRequestReferralCode.GETALL_OPEN_TICKET -> {
                        requestUrl = ApiConstant.ticketTaskByFilter
                        //requestUrl =ApiConstant.ticketTaskByFilter+"?page="+jobject.get("pageNumber")+"&size="+jobject.get("pageSize");
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETALLPRS_HISTORYTASK -> {
                        // requestUrl = ApiConstant.getallprshistorytasks;
                        requestUrl = ApiConstant.getallprshistorytasks + "?page=" + jobject["pageNumber"] + "&size=" + jobject["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETALLPRSTASK -> {
                        requestUrl = ApiConstant.getallpsrtasks
                        // requestUrl =ApiConstant.getallpsrtasks+"?page="+jobject.get("pageNumber")+"&size="+jobject.get("pageSize");
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.UPDATEPRSTASK -> requestUrl = ApiConstant.prstask_processworkflow
                    ApiRequestReferralCode.GETALL_PRSSEARCH -> {
                        //requestUrl = ApiConstant.getallprsbyfilter;
                        requestUrl = ApiConstant.getallprsbyfilter + "?page=" + jobject["pageNumber"] + "&size=" + jobject["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GEALLRATECONTRACT -> {
                        //requestUrl = ApiConstant.getallrcbyfilter;
                        requestUrl = ApiConstant.getallrcbyfilter + "?page=" + jobject["pageNumber"] + "&size=" + jobject["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETASSETSCOUNT -> {
                        requestUrl = if (jobject["district"].toString().equals("", ignoreCase = true)) {
                            ApiConstant.assetreport + "/" + jobject["wiseReport"]
                        } else {
                            ApiConstant.assetreport + "/" + jobject["wiseReport"] + "?district=" + jobject["district"] + "&state=" + jobject["state"]
                        }
                        jobject.put("wiseReport", null)
                        jobject.put("district", null)
                        jobject.put("state", null)
                    }
                    ApiRequestReferralCode.GETPRSHISTORYBYID -> {
                        requestUrl = ApiConstant.getprstaskhistorybyid + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETPRSTASKBYID -> {
                        requestUrl = ApiConstant.getprstaskbyid + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETHISTORY_TICKET_LIST -> {
                        // requestUrl =ApiConstant.ticketHistoryByFilter;
                        requestUrl = ApiConstant.ticketHistoryByFilter + "?page=" + jobject["pageNumber"] + "&size=" + jobject["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GET_TICKET_TASK_HISTORY -> {
                        requestUrl = ApiConstant.getHistoryTicketList + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETTICKETAGING -> {
                        requestUrl = ApiConstant.ticketAgingReport
                        //requestUrl =ApiConstant.ticketAgingReport+"?page="+jobject.get("pageNumber")+"&size="+jobject.get("pageSize");
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETFIND_TICKET_TASK_BYID -> {
                        requestUrl = ApiConstant.gettickettaskbyId + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.TICKET_DATA_BYID -> {
                        requestUrl = ApiConstant.ticket_data_byid + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETVENDERCOMPARISIONFROMPO -> {
                        requestUrl = ApiConstant.getvendorcomparisonsbypoid + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETASSETBYID -> {
                        requestUrl = ApiConstant.getassetbyId + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETASSETAUDITBYID -> {
                        requestUrl = ApiConstant.getAuditTrail + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.REPORT_GETALLAPPROVAL_REPORT -> {
                        requestUrl = ApiConstant.getAllApprovalReport
                        // requestUrl =ApiConstant.getAllApprovalReport+"?page="+jobject.get("pageNumber")+"&size="+jobject.get("pageSize");
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.REPORT_GETAPPROVAL_COUNT -> {
                        requestUrl = ApiConstant.getApprovalCount + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETMANAGER -> requestUrl = ApiConstant.getmanagers
                    ApiRequestReferralCode.RC_GETPOHISTORYBYID -> {
                        requestUrl = ApiConstant.getrchistorybyid + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETPOHISTORYBYID -> {
                        requestUrl = ApiConstant.getpohistorybyid + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETALL_USERPROFILE -> requestUrl = ApiConstant.profileByFilter
                    ApiRequestReferralCode.USER -> requestUrl = ApiConstant.user
                    ApiRequestReferralCode.LOCK_PROFILE -> {
                        requestUrl = ApiConstant.lockProfile + "/LOCK/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.UNLOCK_PROFILE -> {
                        requestUrl = ApiConstant.unlockProfile + "/UNLOCK/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.DELETE_PROFILE -> {
                        requestUrl = ApiConstant.profileByid + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETPRSVIEW -> {
                        requestUrl = ApiConstant.getPrsView + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETVENDER -> requestUrl = ApiConstant.getpartyselectionlist
                    ApiRequestReferralCode.GETALLCITYFORDROPDOWN -> {
                        requestUrl = ApiConstant.getActiveCityFromDistrict + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETALLCITYLIST -> requestUrl = ApiConstant.getAllCityList
                    ApiRequestReferralCode.GETASSETBYLOCALTION -> {
                        requestUrl = ApiConstant.assetByFilter + "?page=" + jobject["pageNumber"] + "&size=" + jobject["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT -> {
                        requestUrl = ApiConstant.getActiveCityFromDistrict + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETACTIVE_POLICESTATION_FROM_CITY -> {
                        requestUrl = ApiConstant.getActivePoliceStationFromCity + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.GETACTIVE_LOCATION_FROM_POLICESTATION -> {
                        requestUrl = ApiConstant.getActiveLocationFromPoliceStation + "/" + jobject["body"]
                        jobject.put("body", null)
                    }
                    ApiRequestReferralCode.UPDATEASSETDATA -> requestUrl = ApiConstant.update_asset
                    ApiRequestReferralCode.GETPROJECT_VENDOR_WISEREPORT -> {
                        requestUrl = ApiConstant.getProjectVendorWiseReport + "?page=" + jobject["pageNumber"] + "&size=" + jobject["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETALL_SUPPLIER_REPORT -> {
                        requestUrl = ApiConstant.getAllSupplierReport + "?page=" + jobject["pageNumber"] + "&size=" + jobject["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.REPORT_PENDING_PAYMENT -> {
                        requestUrl = ApiConstant.getpendingpaymentreport + "?page=" + jobject["pageNumber"] + "&size=" + jobject["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETMONTHLTY_WISE_PAYMENT_REPORT -> {
                        requestUrl = ApiConstant.getmonthwisepaymentreport + "?page=" + jobject["pageNumber"] + "&size=" + jobject["pageSize"]
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.REPORT_GET_CAT_WISE_REPORT -> {
                        requestUrl = ApiConstant.getCatWiseReport
                        // requestUrl =ApiConstant.getCatWiseReport+"?page="+jobject.get("pageNumber")+"&size="+jobject.get("pageSize");
                        jobject.put("pageNumber", null)
                        jobject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETALLPRODUCTDATA -> requestUrl = ApiConstant.getProductList
                    ApiRequestReferralCode.TRIPLOGIN -> requestUrl = "https://app.locate365.in/business/login"
                    ApiRequestReferralCode.TRIPSEARCH -> requestUrl = "https://app.locate365.in/obd-search"
                    ApiRequestReferralCode.SAVETRIPFROMTHIRDPARTY -> requestUrl = ApiConstant.saveTripFromThirdParty
                    ApiRequestReferralCode.UPDATEATRIP -> requestUrl = ApiConstant.updateTrip
					else -> {}
				}
                Log.i("", "set password at object:>>> $requestUrl")
                requestMenuList = object : VolleyRequest(context, method, uniqueTag,
                        requestUrl, jobject, Response.Listener { response ->
                    hideProgressDialog()
                    // Log.i("", "get Response:>>> " + response);
                    (context as VolleyCallback).onSuccessResponse(api, null, null, response, fragmentCommunicator)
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
                            } else if (api == ApiRequestReferralCode.TRIPSEARCH) {
                                val authToken = sharedPreferenceManager.getStringValue(Constant.TRIP_AUTHTOCKEN, "").toString()
                                params["authToken"] = authToken
                            } else {
                                params[AUTHORIZATION] = strToken
                            }
                        }
                        return params
                    }
                }
                VolleySingleton.instance.getRequestQueue(context)?.add(requestMenuList)
            } else {
                Utility.hideOverlay(fragmentManager)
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

    private fun showNetworkError(context: Context?) {
        showErrorPopup(context!!, "No Network", "Please check the internet connection")
    }

    private fun showResponseError(context: Context) {
        showErrorPopup(context, "No Data", "Please try after sometime")
    }

    private lateinit var mAlertDialog: AlertDialog
    private var mProgressDialog: ProgressDialog? = null
    private fun showErrorPopup(context: Context, title: String, message: String) {
        try {
            hideErrorPopup()
            val builder = AlertDialog.Builder(context, AlertDialog.THEME_HOLO_LIGHT)
            builder.setTitle(title).setMessage(message).setCancelable(false).setPositiveButton("OK"
            ) { dialog, id -> dialog.dismiss() }
            mAlertDialog = builder.create()
            mAlertDialog.show()
        } catch (e: Exception) {
        }
    }

    private fun hideErrorPopup() {
        try {
            mAlertDialog.dismiss()
        } catch (e: Exception) {
        }
    }

    companion object {
        val instance = RestApiJsonCall()

        private val uniqueTag: String
            private get() {
                val time = Date().time
                return time.toString()
            }
    }
}