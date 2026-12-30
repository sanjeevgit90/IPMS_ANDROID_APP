package com.aurionpro.gsg_ipms.network

import android.app.AlertDialog
import android.app.ProgressDialog
import android.content.Context
import android.content.DialogInterface
import android.util.Log
import androidx.fragment.app.FragmentManager
import com.android.volley.AuthFailureError
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.network.network1.CustomRequest
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import org.json.JSONArray
import org.json.JSONObject
import java.util.*
import kotlin.coroutines.suspendCoroutine


class RestApiJsonArrayCall private constructor() {
    private lateinit var sharedPreferenceManager: SharedPreferenceManager
    private var strToken = ""

    interface VolleyCallback {
        fun onSuccessResponse(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?)
        fun onErrorResponse(api: ApiRequestReferralCode?, error: String?, fragmentCommunicator: OnFragmentCommunicator?)
    }

    //VolleyRequestArray requestMenuList = null;
    var requestMenuList: CustomRequest? = null
    fun postServerJsonResponse1(method: Int, context: Context?, api: ApiRequestReferralCode?, data: String?, jsonObject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?, fragmentManager: FragmentManager?) {
        var requestUrl: String? = ""
        try {
            sharedPreferenceManager = SharedPreferenceManager.instance!!
            strToken = sharedPreferenceManager.getStringValue(Constant.USERTOKEN, "").toString()
            if (Utility.isConnectingToInternet(context)) {
                showProgressDialog(context)
                when (api) {
                    ApiRequestReferralCode.LOGIN -> requestUrl = ApiConstant.aai_login
                    ApiRequestReferralCode.GETMENU -> requestUrl = ApiConstant.getmenu
                    ApiRequestReferralCode.USERPROFILE_BY_FILTER -> requestUrl = ApiConstant.profileByFilter
                    ApiRequestReferralCode.GETMENUBYFILTER -> requestUrl = ApiConstant.menuByFilter
                    ApiRequestReferralCode.GETMENUSELECTIONLIST -> requestUrl = ApiConstant.menuselectionlist
                    ApiRequestReferralCode.GET_ROLELIST -> requestUrl = ApiConstant.role_add_edit
                    ApiRequestReferralCode.GETDEPARTMENT -> requestUrl = ApiConstant.department
                    ApiRequestReferralCode.PROJECTSNAME -> requestUrl = ApiConstant.getprojectname
                    ApiRequestReferralCode.GETORGANIZATION -> requestUrl = ApiConstant.organization
                    ApiRequestReferralCode.ORGANIZATION_GETALL -> requestUrl = ApiConstant.organization_get_add_edit
                    ApiRequestReferralCode.GETALLPARTY -> requestUrl = ApiConstant.getparty
                    ApiRequestReferralCode.SEARCHPO -> {
                        //  requestUrl =ApiConstant.getallpobyfilter;
                        requestUrl = ApiConstant.getallpobyfilter + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETALLTASKMASTER -> {
                        requestUrl = ApiConstant.getpotasks
                        //requestUrl =ApiConstant.getpotasks+"?page="+jsonObject.get("pageNumber")+"&size="+jsonObject.get("pageSize");
                        jsonObject!!.put("pageNumber", null)
                        jsonObject!!.put("pageSize", null)
                    }
                    ApiRequestReferralCode.UPDATE_TASKMASTER -> requestUrl = ApiConstant.processworkflow
                    ApiRequestReferralCode.RC_Task_UPDATE_TASKMASTER -> requestUrl = ApiConstant.rctaskprocessworkflow
                    ApiRequestReferralCode.GETALLTICKETDATA -> {
                        //requestUrl =ApiConstant.getTicketByFilter;
                        requestUrl = ApiConstant.getTicketByFilter + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETALLCATEGORY -> requestUrl = ApiConstant.getAllCategoryList
                    ApiRequestReferralCode.PO_GETALLCATEGORY -> requestUrl = ApiConstant.getAllParentCategory
                    ApiRequestReferralCode.PO_GETALLSUBCATEGORY -> {
                        //requestUrl = ApiConstant.getActiveSubCategoryfromParent+"/"+jsonObject.get("body");
                        requestUrl = ApiConstant.getActiveSubCategoryfromParent + "?parent=" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETSUBALLCATEGORY -> {
                        requestUrl = ApiConstant.getSubcategoryByCategory + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.VENDORLIST -> {
                        requestUrl = ApiConstant.getVendorList + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETLOCATIONBYCITY -> {
                        requestUrl = ApiConstant.getActiveLocationFromCity + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETALL_ASSET_FORDROPDOWN -> {
                        requestUrl = ApiConstant.getAllLocationList
                        jsonObject!!.put("body", null)
                    }
                    ApiRequestReferralCode.GETALLLOCATIONFORDROPDOWN -> requestUrl = ApiConstant.getAllLocationList
                    ApiRequestReferralCode.GETALLCLASSIFICATIONS -> requestUrl = ApiConstant.getAllClassificationList
                    ApiRequestReferralCode.GETALL_OPEN_TICKET -> {
                        requestUrl = ApiConstant.ticketTaskByFilter
                        //requestUrl =ApiConstant.ticketTaskByFilter+"?page="+jsonObject.get("pageNumber")+"&size="+jsonObject.get("pageSize");
                        jsonObject!!.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.ACTIVEVEHICLELIST -> requestUrl = ApiConstant.getActiveVehicleList
                    ApiRequestReferralCode.GETALLPRS_HISTORYTASK -> {
                        // requestUrl = ApiConstant.getallprshistorytasks;
                        requestUrl = ApiConstant.getallprshistorytasks + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETALLPRSTASK -> {
                        requestUrl = ApiConstant.getallpsrtasks
                        // requestUrl =ApiConstant.getallpsrtasks+"?page="+jsonObject.get("pageNumber")+"&size="+jsonObject.get("pageSize");
                        jsonObject!!.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.UPDATEPRSTASK -> requestUrl = ApiConstant.prstask_processworkflow
                    ApiRequestReferralCode.GETALL_PRSSEARCH -> {
                        //requestUrl = ApiConstant.getallprsbyfilter;
                        requestUrl = ApiConstant.getallprsbyfilter + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GEALLRATECONTRACT -> {
                        //requestUrl = ApiConstant.getallrcbyfilter;
                        requestUrl = ApiConstant.getallrcbyfilter + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETASSETSCOUNT -> {
                        requestUrl = if (jsonObject!!["district"].toString().equals("", ignoreCase = true)) {
                            ApiConstant.assetreport + "/" + jsonObject["wiseReport"]
                        } else {
                            ApiConstant.assetreport + "/" + jsonObject["wiseReport"] + "?district=" + jsonObject["district"] + "&state=" + jsonObject["state"]
                        }
                        jsonObject.put("wiseReport", null)
                        jsonObject.put("district", null)
                        jsonObject.put("state", null)
                    }
                    ApiRequestReferralCode.GETPRSHISTORYBYID -> {
                        requestUrl = ApiConstant.getprstaskhistorybyid + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETPRSTASKBYID -> {
                        requestUrl = ApiConstant.getprstaskbyid + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETHISTORY_TICKET_LIST -> {
                        // requestUrl =ApiConstant.ticketHistoryByFilter;
                        requestUrl = ApiConstant.ticketHistoryByFilter + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GET_TICKET_TASK_HISTORY -> {
                        requestUrl = ApiConstant.getHistoryTicketList + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETTICKETAGING -> {
                        //requestUrl =ApiConstant.ticketAgingReport;
                        requestUrl = ApiConstant.ticketAgingReport + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETFIND_TICKET_TASK_BYID -> {
                        requestUrl = ApiConstant.gettickettaskbyId + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETTICKETBYID -> {
                        requestUrl = ApiConstant.getticketbyId + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETVENDERCOMPARISIONFROMPO -> {
                        requestUrl = ApiConstant.getvendorcomparisonsbypoid + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETASSETBYID -> {
                        requestUrl = ApiConstant.getassetbyId + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETASSETAUDITBYID -> {
                        requestUrl = ApiConstant.getAuditTrail + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.REPORT_GETALLAPPROVAL_REPORT -> {
                        requestUrl = ApiConstant.getAllApprovalReport
                        //requestUrl =ApiConstant.getAllApprovalReport+"?page="+jsonObject.get("pageNumber")+"&size="+jsonObject.get("pageSize");
                        jsonObject!!.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.REPORT_GETAPPROVAL_COUNT -> {
                        requestUrl = ApiConstant.getApprovalCount + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETMANAGER -> requestUrl = ApiConstant.getmanagers
                    ApiRequestReferralCode.RC_GETPOHISTORYBYID -> {
                        requestUrl = ApiConstant.getrchistorybyid + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETPOHISTORYBYID -> {
                        requestUrl = ApiConstant.getpohistorybyid + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETALL_USERPROFILE -> requestUrl = ApiConstant.profileByFilter
                    ApiRequestReferralCode.USER -> requestUrl = ApiConstant.user
                    ApiRequestReferralCode.GETALLASSETDATA -> {
                        requestUrl = ApiConstant.assetByFilter + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETPRSVIEW -> {
                        requestUrl = ApiConstant.getPrsView + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETVENDER -> requestUrl = ApiConstant.getpartyselectionlist
                    ApiRequestReferralCode.GETALLCITYFORDROPDOWN -> {
                        requestUrl = ApiConstant.getActiveCityFromDistrict + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETALLCITYLIST -> requestUrl = ApiConstant.getAllCityList
                    ApiRequestReferralCode.GETASSETBYLOCALTION ->                        /* requestUrl = ApiConstant.getAssetByLocation+"/"+jsonObject.get("body");
                        jsonObject.put("body",null);*/requestUrl = ApiConstant.assetByFilter
                    ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT -> {
                        requestUrl = ApiConstant.getActiveCityFromDistrict + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETACTIVE_POLICESTATION_FROM_CITY -> {
                        requestUrl = ApiConstant.getActivePoliceStationFromCity + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETACTIVE_LOCATION_FROM_POLICESTATION -> {
                        requestUrl = ApiConstant.getActiveLocationFromPoliceStation + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.UPDATEASSETDATA -> requestUrl = ApiConstant.update_asset
                    ApiRequestReferralCode.GETPROJECT_VENDOR_WISEREPORT -> {
                        requestUrl = ApiConstant.getProjectVendorWiseReport + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETALL_SUPPLIER_REPORT -> {
                        requestUrl = ApiConstant.getAllSupplierReport + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.REPORT_PENDING_PAYMENT -> {
                        requestUrl = ApiConstant.getpendingpaymentreport
                        //requestUrl = ApiConstant.getpendingpaymentreport + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject!!.put("pageNumber", null)
                        jsonObject!!.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETMONTHLTY_WISE_PAYMENT_REPORT -> {
                        requestUrl = ApiConstant.getmonthwisepaymentreport + "?page=" + jsonObject!!["pageNumber"] + "&size=" + jsonObject["pageSize"]
                        jsonObject.put("pageNumber", null)
                        jsonObject.put("pageSize", null)
                    }
                    ApiRequestReferralCode.REPORT_GET_CAT_WISE_REPORT -> {
                        requestUrl = ApiConstant.getCatWiseReport
                        // requestUrl =ApiConstant.getCatWiseReport+"?page="+jsonObject.get("pageNumber")+"&size="+jsonObject.get("pageSize");
                        jsonObject!!.put("pageNumber", null)
                        jsonObject!!.put("pageSize", null)
                    }
                    ApiRequestReferralCode.GETALLPRODUCTDATA -> requestUrl = ApiConstant.getProductList
                    ApiRequestReferralCode.GETALL_STATE -> requestUrl = ApiConstant.getActiveState
                    ApiRequestReferralCode.GETTEAM_LEADER_STATE -> requestUrl = ApiConstant.getActiveState
                    ApiRequestReferralCode.GETALLDISTRICT -> {
                        requestUrl = ApiConstant.getAllDistrict + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETTEAM_LEADER_DISTRICT -> {
                        requestUrl = ApiConstant.getAllDistrict + "/" + jsonObject!!["body"]
                        jsonObject.put("body", null)
                    }
                    ApiRequestReferralCode.GETPOTASKCOUNT -> requestUrl = ApiConstant.getPoTaskCount
                    ApiRequestReferralCode.GET_DASHBOARD_COUNT -> requestUrl = ApiConstant.getDashboardCount
                    ApiRequestReferralCode.GETRCTASKCOUNT -> requestUrl = ApiConstant.getRCTaskCount
                    ApiRequestReferralCode.GET_ALL_ROLE_LIST -> requestUrl = ApiConstant.getAllrolelist
                    ApiRequestReferralCode.TRIPBYFILTER -> requestUrl = ApiConstant.tripByFilter
                    ApiRequestReferralCode.OFFICELOCATION -> requestUrl = ApiConstant.officelocation
                    ApiRequestReferralCode.BU_WISE_GRAPH -> requestUrl = ApiConstant.buWiseGraph
                    ApiRequestReferralCode.OFFICE_LOCATION_WISE_GRAPH -> requestUrl = ApiConstant.officeLocationWiseGraph
					else -> {}
				}
                Log.i("", "set password at object:>>> $jsonObject")
                requestMenuList = object : CustomRequest(method, requestUrl, jsonObject, Response.Listener { response ->
                    hideProgressDialog()
                    Log.i("", "get Response:>>> " + response);
                    (context as VolleyCallback).onSuccessResponse(api, null, response, null, fragmentCommunicator)
                }, Response.ErrorListener { error ->
                    Log.i("VolleyError", " VolleyError$error")
                    var jsonError: String? = ""
                    hideProgressDialog()
                    //((VolleyCallback) context).onErrorResponse(api,error.toString() /*jsonError*/,fragmentCommunicator);
                    val networkResponse = error.networkResponse
                    if (networkResponse?.data != null) {
                        jsonError = String(networkResponse.data)
                        try {
                            //{"statusCode":"SC403","status":"TOKEN_INVALID","statusMessage":"Token is Invalid","additionalStatusMessage":"Token is Invalid"}
                            //   {"timestamp":"2020-04-25T17:16:16.862+0000","status":500,"error":"Internal Server Error","message":"The Token has expired on Sat Apr 25 20:43:45 IST 2020.","path":"/covid-api/endpoint/geography/getAllState"}
                            // String statusMessage = jsonObject1.getString("statusMessage");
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
                        if (api != ApiRequestReferralCode.LOGIN) {
                            params[AUTHORIZATION] = strToken
                        }
                        return params
                    }
                }
                /*  requestMenuList.setRetryPolicy(new DefaultRetryPolicy(
                        100000,
                        requestMenuList.DEFAULT_MAX_RETRIES,
                        requestMenuList.DEFAULT_BACKOFF_MULT));*/
                VolleySingleton.instance.getRequestQueue(context)
                        ?.add(requestMenuList)
            } else {
                //  Utility.hideOverlay(fragmentManager);
                //   Utility.showToastOverlay(fragmentManager,"Please check internet connection!", R.mipmap.error_icon);
                showNetworkError(context)
                //   Utility.showToastOverlay(fragmentManager,"Please check internet connection!",R.mipmap.error_icon);
                Log.i("NetworkError", "network error")
                // ((VolleyCallback)context).onErrorResponse(api, null);
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

//    suspend fun callRequest(method: Int, context: Context?, api: ApiRequestReferralCode?, data: String?, jsonObject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?, fragmentManager: FragmentManager?) = suspendCoroutine<String> { cont ->
//        val queue = Volley.newRequestQueue(context)
//        //val url = "http://www.google.com/"
//        val requestUrl = ApiConstant.getprojectname
//
//        val request = object : JsonObjectRequest(method, requestUrl,
//                Response.Listener { response ->
//                    if (response != null) {
//                        Log.d("TAG", "callRequest: " + response)
//                    } else {
//                        Log.e("Your Array Response", "Data Null")
//                    }
//                },
//                Response.ErrorListener { error ->
//                    Log.d("TAG", "callError: " + error)
//                }) {
//
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val params: MutableMap<String, String> = HashMap()
//                params["Content-Type"] = "application/json"
//                if (api != ApiRequestReferralCode.LOGIN) {
//                    params[AUTHORIZATION] = strToken
//                }
//                return params
//            }
//        }
//
//        queue.add(request)
//    }

    suspend fun callRequest(method: Int, context: Context?, api: ApiRequestReferralCode?, data: String?, jsonObject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?, fragmentManager: FragmentManager?) {
//        val queue = Volley.newRequestQueue(context)

        var requestUrl: String? = ""
        try {
            sharedPreferenceManager = SharedPreferenceManager.instance!!
            strToken = sharedPreferenceManager.getStringValue(Constant.USERTOKEN, "").toString()
            if (Utility.isConnectingToInternet(context)) {
                showProgressDialog(context)
//                when (api) {
//                    ApiRequestReferralCode.GETDEPARTMENT ->
//                        globalsc.launch {
//                            RetrofitInstance.api.getProjectName(1)
//                        }
//
//                    ApiRequestReferralCode.PROJECTSNAME ->
//                        RetrofitInstance.api.getProjectName(1)
//                }
            } else {
                //  Utility.hideOverlay(fragmentManager);
                //   Utility.showToastOverlay(fragmentManager,"Please check internet connection!", R.mipmap.error_icon);
                showNetworkError(context)
                //   Utility.showToastOverlay(fragmentManager,"Please check internet connection!",R.mipmap.error_icon);
                Log.i("NetworkError", "network error")
                // ((VolleyCallback)context).onErrorResponse(api, null);
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

//        val request = object : JsonObjectRequest(method, requestUrl,
//                Response.Listener { response ->
//                    if (response != null) {
//                        Log.d("TAG", "callRequest: " + response)
//                    } else {
//                        Log.e("Your Array Response", "Data Null")
//                    }
//                },
//                Response.ErrorListener { error ->
//                    Log.d("TAG", "callError: " + error)
//                }) {
//
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val params: MutableMap<String, String> = HashMap()
//                params["Content-Type"] = "application/json"
//                if (api != ApiRequestReferralCode.LOGIN) {
//                    params[AUTHORIZATION] = strToken
//                }
//                return params
//            }
//        }

//        queue.add(request)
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
        showErrorPopup(context, "No Network", "Please check the internet connection")
    }

    private fun showResponseError(context: Context) {
        showErrorPopup(context, "No Data", "Please try after sometime")
    }

    private lateinit var mAlertDialog: AlertDialog
    private var mProgressDialog: ProgressDialog? = null
    private val mProgressDialog1: ProgressDialog? = null
    private fun showErrorPopup(context: Context?, title: String, message: String) {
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
        const val AUTHORIZATION = "authorization"

        val instance = RestApiJsonArrayCall()

        private val uniqueTag: String
            private get() {
                val time = Date().time
                return time.toString()
            }
    }
}