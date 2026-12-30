package com.aurionpro.gsg_ipms.network

import android.content.Context
import android.util.Log
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.VolleyError
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.model.assets.AssetLocationDetailsResultDto
import com.aurionpro.gsg_ipms.model.prs.PRSTaskByIdDto
import com.aurionpro.gsg_ipms.model.ticket.TicketTaskByIdDto
import com.aurionpro.gsg_ipms.utility.Utility.stringTolong
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject

class ApiHandler  //  SharedPreferenceManager sharedPreferenceManager;//pragati
private constructor() {
    var securityToken: String? = null
        set(securityToken) {
            field = securityToken
            isLoggedIn = true
        }
    private val gcmToken: String? = null
    private var isLoggedIn = false
    var context: Context? = null
    fun loginVerification(username: String?, pass: String?): JSONObject {
        val jsonObject = JSONObject()
        try {
            jsonObject.put("username", username)
            jsonObject.put("password", pass)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return jsonObject
    }

    fun getViewPO(context: Context?, listener: Response.Listener<String>, errorListener: Response.ErrorListener?, poid: String?) {
        val jsonObject = JSONObject()
        try {
            //  String requestUrl=Constants.WMM_URL+ "/users/"+ URLEncoder.encode(Id, "UTF-8")+"/activity?date="+ URLEncoder.encode(date, "UTF-8")+"&timeZoneOffset="+timeZoneOffset;
            val requestUrl = ApiConstant.getpurchaseorderinfo
            Log.i("", "set password at object:>>> $jsonObject")
            val requestMenuList = VolleyStringRequest(context, Request.Method.POST, poid!!, Constant.TAG_getpurchaseorderinfo, requestUrl, listener, errorListener)
            VolleySingleton.instance.getRequestQueue(context)
                    ?.add(requestMenuList)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    interface OnResponseListener<T> {
        fun onResponse(`object`: T)
        fun onResponseError(error: VolleyError?)
    }

    companion object {
        val instance= ApiHandler()

        @JvmStatic
        fun inpuResetPassword(token: String?, newpassword: String?, username: String?): JSONObject {
            val jsonObject = JSONObject()
            try {
                jsonObject.put("token", token)
                jsonObject.put("newPassword", newpassword)
                jsonObject.put("username", username)
                // jsonObject.put("confirmPassword", confirmPassword);
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        @JvmStatic
        fun inputChangePassword(oldpassword: String?, newpassword: String?): JSONObject {
            val jsonObject = JSONObject()
            try {
                jsonObject.put("oldPassword", oldpassword)
                jsonObject.put("newPassword", newpassword)
                // jsonObject.put("confirmPassword", confirmPassword);
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun getEmail(travellerId: String?, phccId: String?, email: String?): JSONObject {
            val jsonObject = JSONObject()
            try {
                jsonObject.put("travellerId", travellerId)
                jsonObject.put("phccId", phccId)
                jsonObject.put("email", email)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun getAllUserProfile(PageNo: Int, pagesize: Int, firstname: String?, empcode: String?, designation: String?, dept: String?, role: String?, org: String?): JSONObject {
            var firstname = firstname
            var empcode = empcode
            var designation = designation
            var dept = dept
            var role = role
            var org = org
            val jsonObject = JSONObject()
            try {
                if (dept == Constant.search_department || dept == "") {
                    dept = null
                }
                if (role == Constant.search_role || role == "") {
                    role = null
                }
                if (org == Constant.search_organization || org == "") {
                    org = null
                }
                if (firstname == "") {
                    firstname = null
                }
                if (empcode == "") {
                    empcode = null
                }
                if (designation == "") {
                    designation = null
                }
                jsonObject.put("fullName", firstname)
                jsonObject.put("employeeCode", empcode)
                jsonObject.put("designation", designation)
                jsonObject.put("department", dept)
                jsonObject.put("roles", role)
                jsonObject.put("organizations", org!!.toInt())
                jsonObject.put("confirmed", true)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun getTraveler(PageNo: Int, pagesize: Int, travellerCountryOfOrgin: String, travellingDestination: String?, travellerArrivalDate: String, travellerBodyTemp: String): JSONObject {
            var travellerCountryOfOrgin = travellerCountryOfOrgin
            var travellingDestination = travellingDestination
            var travellerArrivalDate = travellerArrivalDate
            val jsonObject = JSONObject()
            try {
                if (travellerCountryOfOrgin == Constant.hint_Search_travellerCountryOfOrgin) {
                    travellerCountryOfOrgin = ""
                }
                if (travellingDestination == Constant.hint_Search_travellingDestination) {
                    travellingDestination = null
                }
                if (travellingDestination == Constant.hint_Search_travellingDestination) {
                    travellingDestination = null
                }
                if (travellerArrivalDate == Constant.hint_Search_travellerArrivalDate) {
                    travellerArrivalDate = "0"
                    //  jsonObject.put("travellerArrivalDate", travellerArrivalDate);
                } else {
                    jsonObject.put("travellerArrivalDate", stringTolong(travellerArrivalDate))
                    //convert date string into timpstap
                }
                if (travellerBodyTemp != "") {
                    jsonObject.put("travellerBodyTemp", travellerBodyTemp)
                }
                jsonObject.put("travellerCountryOfOrgin", travellerCountryOfOrgin)
                jsonObject.put("travellingDestination", travellingDestination)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun updatetaskmasterInputWithFlag(taskId: Int, taskstatus: String?, Remark: String?, uploadedFileName: String?, uploadFile: String?, uploadFlag: Boolean, poRcFlag: String?, poID: Int): JSONObject {
            val jsonObject = JSONObject()
            try {
                jsonObject.put("entityId", taskId)
                jsonObject.put("approvalStatus", taskstatus)
                jsonObject.put("remark", Remark)
                jsonObject.put("poRcFlag", poRcFlag)
                //jsonObject.put("stageName", stagename);
                jsonObject.put("poId", poID)
                jsonObject.put("uploadFile", uploadFile)

                /* if (uploadFlag) {
                jsonObject.put("uploadedFileName", uploadedFileName);
                jsonObject.put("uploadFile", uploadFile);
                jsonObject.put("uploadFlag", uploadFlag);
            }*/
                // jsonObject.put("workflowName", "Type A");
                //  jsonObject.put("workflowType", "Type A");
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun allPoOrderrInput(PageNo: Int, pagesize: Int, purchaseOrderNo: String?, dept: String?, projectName: String?, vendor: String?, fromdate: String?, toDate: String?, workflow: String?, orgId: String?): JSONObject {
            var purchaseOrderNo = purchaseOrderNo
            var dept = dept
            var projectName = projectName
            var vendor = vendor
            var fromdate = fromdate
            var toDate = toDate
            var workflow = workflow
            var orgId = orgId
            val jsonObject = JSONObject()
            try {
                if (dept == Constant.hint_Search_by_Department || dept == "") {
                    dept = null
                }
                if (projectName == Constant.hint_Search_by_project || projectName == "") {
                    projectName = null
                }
                if (vendor == Constant.hint_Search_by_vender || vendor == "") {
                    vendor = null
                }
                if (fromdate == Constant.hint_Search_by_From_Date || fromdate == "") {
                    fromdate = null
                }
                if (toDate == Constant.hint_Search_by_To_Date || toDate == "") {
                    toDate = null
                }
                if (workflow == Constant.hint_Search_by_workflow || workflow == "") {
                    workflow = null
                }
                if (orgId == Constant.hint_Search_by_org || orgId == "") {
                    orgId = null
                }
                if (purchaseOrderNo == "") {
                    purchaseOrderNo = null
                }
               // jsonObject.put("pageNumber", PageNo.toString())
               // jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("purchaseOrderNo", purchaseOrderNo)
                jsonObject.put("accountName","" /*projectName*/) // PROJECT NAME
                jsonObject.put("supplierName", vendor) //VENDER NAME
                jsonObject.put("department", dept)
                jsonObject.put("fromDate", if (fromdate == null) null else stringTolong(fromdate))
                jsonObject.put("toDate", if (toDate == null) null else stringTolong(toDate))
                jsonObject.put("workflowName", workflow)
                jsonObject.put("organisationId", orgId)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun allRCTaskInput(PageNo: Int, pagesize: Int, profileId: String?, approvalStatus: String?, purchaseOrderNo: String?, approvalLevel: String?, projectName: String?, vendor: String?): JSONObject {
            var approvalStatus = approvalStatus
            var approvalLevel = approvalLevel
            var projectName = projectName
            var vendor = vendor
            val jsonObject = JSONObject()
            try {
                if (approvalStatus == Constant.hint_serach_by_po_status) {
                    approvalStatus = null
                }
                if (approvalLevel == Constant.hint_Search_by_aprroval_level) {
                    approvalLevel = null
                }
                if (projectName == Constant.hint_Search_by_project) {
                    projectName = null
                }
                if (vendor == Constant.hint_Search_by_vender) {
                    vendor = null
                }
                //   if(purchaseOrderNo.equals(""))
                jsonObject.put("pageNumber", PageNo.toString())
                jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("profileId", profileId /*consumerProfile.getId()*/)
                jsonObject.put("approvalStatus", approvalStatus)
                jsonObject.put("rateContractNo", purchaseOrderNo)
                jsonObject.put("approvalLevel", approvalLevel)
                jsonObject.put("accountName", projectName) // PROJECT NAME
                jsonObject.put("supplierName", vendor) //VENDER NAME
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun allTaskMasterInput(PageNo: Int, pagesize: Int, profileId: String?, approvalStatus: String?, purchaseOrderNo: String?, approvalLevel: String?, projectName: String?, vendor: String?): JSONObject {
            var approvalStatus = approvalStatus
            var purchaseOrderNo = purchaseOrderNo
            var approvalLevel = approvalLevel
            var projectName = projectName
            var vendor = vendor
            val jsonObject = JSONObject()
            try {
                if (approvalStatus == Constant.hint_serach_by_po_status || approvalStatus == "") {
                    approvalStatus = null
                }
                if (approvalLevel == Constant.hint_Search_by_aprroval_level || approvalLevel == "") {
                    approvalLevel = null
                }
                if (projectName == Constant.hint_Search_by_project || projectName == "") {
                    projectName = null
                }
                if (vendor == Constant.hint_Search_by_vender || vendor == "") {
                    vendor = null
                }
                if (purchaseOrderNo == "") {
                    purchaseOrderNo = null
                }

                //   if(purchaseOrderNo.equals(""))
               // jsonObject.put("pageNumber", PageNo.toString())
               // jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("purchaseOrderNo", purchaseOrderNo)
                jsonObject.put("stageName", approvalLevel)
                jsonObject.put("accountName", projectName) // PROJECT NAME
                jsonObject.put("supplierName", vendor) //VENDER NAME
                jsonObject.put("poApprovalStatus", approvalStatus) //VENDER NAME
                
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun getMenuFilterInput(PageNo: Int, pagesize: Int, displayname: String?, menuname: String?): JSONObject {
            var displayname = displayname
            var menuname = menuname
            val jsonObject = JSONObject()
            try {
                if (displayname == "") {
                    displayname = null
                }
                if (menuname == "") {
                    menuname = null
                }
                /* jsonObject.put("pageNumber", String.valueOf(PageNo));
            jsonObject.put("pageSize", String.valueOf(pagesize));*/
                jsonObject.put("displayname", displayname)
                jsonObject.put("menuname", menuname)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun getMenuAddUpdate(displayname: String?, menuname: String?, menuorder: String?, urlpath: String?, parent: JSONObject?, childmenu: JSONArray?): JSONObject {
            var displayname = displayname
            var menuname = menuname
            var menuorder = menuorder
            var urlpath = urlpath
            val jsonObject = JSONObject()
            try {
                if (displayname == "") {
                    displayname = null
                }
                if (menuname == "") {
                    menuname = null
                }
                if (menuorder == "") {
                    menuorder = null
                }
                if (urlpath == "") {
                    urlpath = null
                }
          
                jsonObject.put("displayname", displayname)
                jsonObject.put("menuname", menuname)
                jsonObject.put("menuorder", menuorder)
                jsonObject.put("urlpath", urlpath)
                jsonObject.put("parent", parent)
                jsonObject.put("childmenu", childmenu)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun getORGAddUpdate(orgName: String?, orgCountry: String?, orgDirectors: String?, orgPan: String?, orgTan: String?, orgRegAddress: String?): JSONObject {
            var orgName = orgName
            var orgCountry = orgCountry
            var orgDirectors = orgDirectors
            var orgPan = orgPan
            var orgTan = orgTan
            var orgRegAddress = orgRegAddress
            val jsonObject = JSONObject()
            try {
                if (orgName == "") {
                    orgName = null
                }
                if (orgCountry == "") {
                    orgCountry = null
                }
                if (orgDirectors == "") {
                    orgDirectors = null
                }
                if (orgPan == "") {
                    orgPan = null
                }
                if (orgTan == "") {
                    orgTan = null
                }
                if (orgRegAddress == "") {
                    orgRegAddress = null
                }
                /* jsonObject.put("pageNumber", String.valueOf(PageNo));
            jsonObject.put("pageSize", String.valueOf(pagesize));*/jsonObject.put("orgName", orgName)
                jsonObject.put("orgPan", orgPan)
                jsonObject.put("orgRegAddress", orgRegAddress)
                jsonObject.put("orgTan", orgTan)
                jsonObject.put("orgDirectors", orgDirectors)
                jsonObject.put("orgCountry", orgCountry)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun getAssetLocationInput(PageNo: Int, pagesize: Int, assetname: String?, serialno: String?, assetTag: String?, projectName: String?, category: String?, subCategory: String?, district: String?, city: String?, policeStation: String?, locationID: String?, state: String?): JSONObject {
            var assetname = assetname
            var serialno = serialno
            var assetTag = assetTag
            var projectName = projectName
            var category = category
            var subCategory = subCategory
            var district = district
            var city = city
            var policeStation = policeStation
            var locationID = locationID
            var state = state
            val jsonObject = JSONObject()
            try {
                if (projectName == Constant.hint_Search_by_project || projectName == "") {
                    projectName = null
                }
                if (category == Constant.hint_Search_by_select_category || category == "null" || category == "") {
                    category = null
                }
                if (subCategory == Constant.hint_Search_by_select_sub_category || subCategory == "null" || subCategory == "") {
                    subCategory = null
                }
                if (state == Constant.hint_Search_by_state || state == "" || state == "null") {
                    state = null
                }
                if (district == Constant.hint_Search_by_district || district == "null" || district == "") {
                    district = null
                }
                if (city == Constant.hint_Search_by_select_city || city == "null" || city == "") {
                    city = null
                }
                if (policeStation == Constant.hint_Search_by_select_policeStation || policeStation == "null" || policeStation == "") {
                    policeStation = null
                }
                if (locationID == Constant.hint_Search_by_select_location || locationID == "null" || locationID == "") {
                    locationID = null
                }
                if (assetname == "") {
                    assetname = null
                }
                if (serialno == "") {
                    serialno = null
                }
                if (assetTag == "") {
                    assetTag = null
                }


                /* if (workflow.equals(Constant.hint_Search_by_workflow)) {
                workflow = null;
            }*/
                //   if(purchaseOrderNo.equals(""))
                jsonObject.put("pageNumber", PageNo.toString())
                jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("assetname", assetname)
                jsonObject.put("serialno", serialno)
                jsonObject.put("assettag", assetTag)
                jsonObject.put("projectname", projectName) // PROJECT NAME
                jsonObject.put("category", category)
                jsonObject.put("subcategory", subCategory)
                jsonObject.put("state", state)
                jsonObject.put("district", district)
                jsonObject.put("city", city)
                jsonObject.put("policestation", policeStation)
                jsonObject.put("location", locationID)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun getPOsummaryReportInput(PageNo: Int, pagesize: Int, projectName: String?, fromdate: String?, toDate: String?, wiseReport: String?, category: String?, subCategory: String?, productId: String?): JSONObject {
            var projectName = projectName
            var fromdate = fromdate
            var toDate = toDate
            var category = category
            var subCategory = subCategory
            var productId = productId
            val jsonObject = JSONObject()
            try {
                if (productId == Constant.hint_Search_by_select_product || productId == "null" || productId == "") {
                    productId = null
                }
                if (projectName == Constant.hint_Search_by_project || projectName == "") {
                    projectName = null
                }
                if (category == Constant.hint_Search_by_select_category || category == "null" || category == "") {
                    category = null
                }
                if (subCategory == Constant.hint_Search_by_select_sub_category || subCategory == "null" || subCategory == "") {
                    subCategory = null
                }
                if (fromdate == Constant.hint_Search_by_From_Date || fromdate == "") {
                    fromdate = null
                }
                if (toDate == Constant.hint_Search_by_To_Date || toDate == "") {
                    toDate = null
                }
                /* if (workflow.equals(Constant.hint_Search_by_workflow)) {
                workflow = null;
            }*/

                //   if(purchaseOrderNo.equals(""))
                jsonObject.put("pageNumber", PageNo.toString())
                jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("accountName", projectName) // PROJECT NAME
                jsonObject.put("fromDate", if (fromdate == null) null else stringTolong(fromdate))
                jsonObject.put("toDate", if (toDate == null) null else stringTolong(toDate))
                jsonObject.put("wiseReport", wiseReport)
                jsonObject.put("category", category)
                jsonObject.put("subCategory", subCategory)
                jsonObject.put("productId", productId)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun allPoOrderrInput(PageNo: Int, pagesize: Int, profileId: String?, purchaseOrderNo: String?, dept: String?, projectName: String?, vendor: String?, fromdate: String?, toDate: String?, workflow: String?, orgId: String?): JSONObject {
            var dept = dept
            var projectName = projectName
            var vendor = vendor
            var fromdate = fromdate
            var toDate = toDate
            var workflow = workflow
            var orgId = orgId
            val jsonObject = JSONObject()
            try {
                if (dept == Constant.hint_Search_by_Department) {
                    dept = null
                }
                if (projectName == Constant.hint_Search_by_project) {
                    projectName = null
                }
                if (vendor == Constant.hint_Search_by_vender) {
                    vendor = null
                }
                if (fromdate == Constant.hint_Search_by_From_Date) {
                    fromdate = null
                }
                if (toDate == Constant.hint_Search_by_To_Date) {
                    toDate = null
                }
                if (workflow == Constant.hint_Search_by_workflow) {
                    workflow = null
                }
                if (orgId == Constant.hint_Search_by_org) {
                    orgId = null
                }
                //   if(purchaseOrderNo.equals(""))
                jsonObject.put("pageNumber", PageNo.toString())
                jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("profileId", profileId /*consumerProfile.getId()*/)
                /* jsonObject.put("approvalStatus", approvalStatus);*/jsonObject.put("purchaseOrderNo", purchaseOrderNo)
                /*  jsonObject.put("approvalLevel", approvalLevel);*/jsonObject.put("accountName", projectName) // PROJECT NAME
                jsonObject.put("supplierName", vendor) //VENDER NAME
                jsonObject.put("department", dept)
                jsonObject.put("fromDate", fromdate)
                jsonObject.put("toDate", toDate)
                jsonObject.put("workflowName", workflow)
                jsonObject.put("organisationId", orgId)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun ticketSearchInput(PageNo: Int, pagesize: Int, ticketNo: String?, assetName: String?, accountName: String?, ticketType: String?, status: String?, priority: String?, ticketOwner: String?, fromDate: String?, toDate: String?): JSONObject {
            var ticketNo = ticketNo
            var assetName = assetName
            var accountName = accountName
            var ticketType = ticketType
            var status = status
            var priority = priority
            var ticketOwner = ticketOwner
            var fromDate = fromDate
            var toDate = toDate
            val jsonObject = JSONObject()
            try {
                if (accountName == Constant.Search_by_account_name || accountName.equals("", ignoreCase = true)) {
                    accountName = null
                }
                if (ticketType == Constant.select_ticket_type || ticketType.equals("", ignoreCase = true)) {
                    ticketType = null
                }
                if (status == Constant.select_status || status.equals("", ignoreCase = true)) {
                    status = null
                }
                if (priority == Constant.select_priority || priority.equals("", ignoreCase = true)) {
                    priority = null
                }
                if (ticketOwner == Constant.select_ticket_owner || ticketOwner.equals("", ignoreCase = true)) {
                    ticketOwner = null
                }
                if (fromDate == Constant.hint_Search_by_From_Date || fromDate.equals("", ignoreCase = true)) {
                    fromDate = null
                }
                if (toDate == Constant.hint_Search_by_To_Date || toDate.equals("", ignoreCase = true)) {
                    toDate = null
                }
                if (ticketNo == "") {
                    ticketNo = null
                }
                if (assetName == "") {
                    assetName = null
                }
                jsonObject.put("pageNumber", PageNo.toString())
                jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("ticketNo", ticketNo)
                jsonObject.put("assetName", assetName)
                jsonObject.put("accountName", accountName) // PROJECT NAME
                jsonObject.put("ticketType", ticketType)
                jsonObject.put("ticketStatus", status)
                jsonObject.put("priority", priority)
                jsonObject.put("ticketOwner", ticketOwner)
                jsonObject.put("fromDate", if (fromDate == null) null else stringTolong(fromDate))
                jsonObject.put("toDate", if (toDate == null) null else stringTolong(toDate))
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun ticketAgingInput(PageNo: Int, pagesize: Int, ticketNo: String?, accountName: String?, status: String?, priority: String?, verderName: String?): JSONObject {
            var ticketNo = ticketNo
            var accountName = accountName
            var status = status
            var priority = priority
            var verderName = verderName
            val jsonObject = JSONObject()
            try {
                if (accountName == Constant.Search_by_account_name || accountName.equals("", ignoreCase = true)) {
                    accountName = null
                }
                if (verderName == Constant.Select_Vender_Name || verderName.equals("", ignoreCase = true)) {
                    verderName = null
                }
                if (status == Constant.select_status || status.equals("", ignoreCase = true)) {
                    status = null
                }
                if (priority == Constant.select_priority || priority.equals("", ignoreCase = true)) {
                    priority = null
                }
                if (ticketNo == "") {
                    ticketNo = null
                }
                jsonObject.put("pageNumber", PageNo.toString())
                jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("ticketNo", ticketNo)
                jsonObject.put("accountName", accountName) // PROJECT NAME
                jsonObject.put("priority", priority)
                jsonObject.put("ticketStatus", status)
                jsonObject.put("vendorName", verderName)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun PRSSearchInput(PageNo: Int, pagesize: Int, prsNo: String?, fromDate: String?, toDate: String?): JSONObject {
            var fromDate = fromDate
            var toDate = toDate
            val jsonObject = JSONObject()
            try {
                if (fromDate == Constant.hint_Search_by_From_Date) {
                    fromDate = null
                }
                if (toDate == Constant.hint_Search_by_To_Date) {
                    toDate = null
                }
              //  jsonObject.put("pageNumber", PageNo.toString())
              //  jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("prsNo", prsNo)
                jsonObject.put("fromDate", if (fromDate == null) null else stringTolong(fromDate))
                jsonObject.put("toDate", if (toDate == null) null else stringTolong(toDate))
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun getOpenTicketInput(PageNo: Int, pagesize: Int, ticketNo: String?, assetName: String?, ticketType: String?, status: String?, priority: String?, ticketOwner: String?): JSONObject {
            var ticketNo = ticketNo
            var assetName = assetName
            var ticketType = ticketType
            var status = status
            var priority = priority
            var ticketOwner = ticketOwner
            val jsonObject = JSONObject()
            try {


                /*if (accountName.equals(Constant.Search_by_account_name)) {
                accountName = null;
            }*/
                if (ticketNo == "") {
                    ticketNo = null
                }
                if (assetName == "") {
                    assetName = null
                }
                if (ticketType == Constant.select_ticket_type) {
                    ticketType = null
                }
                if (status == Constant.select_status) {
                    status = null
                }
                if (priority == Constant.select_priority) {
                    priority = null
                }
                if (ticketOwner == Constant.select_ticket_owner) {
                    ticketOwner = null
                }

               // jsonObject.put("pageNumber", PageNo.toString())
               // jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("ticketNo", ticketNo)
                jsonObject.put("assetName", assetName)
                jsonObject.put("ticketType", ticketType)
                jsonObject.put("approvalStatus", status)
                jsonObject.put("priority", priority)
                jsonObject.put("ticketOwnerName", ticketOwner)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun getprsTaskInput(PageNo: Int, pagesize: Int, profileId: String?, prsNo: String?, taskStatus: String?, purchaseOrderNo: String?): JSONObject {
            var prsNo = prsNo
            var taskStatus = taskStatus
            var purchaseOrderNo = purchaseOrderNo
            val jsonObject = JSONObject()
            try {
                if (taskStatus == Constant.select_status) {
                    taskStatus = null
                }
                if (prsNo == "") {
                    prsNo = null
                }
                if (purchaseOrderNo == "") {
                    purchaseOrderNo = null
                }
               // jsonObject.put("pageNumber", PageNo.toString())
              //  jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("prsNo", prsNo)
                jsonObject.put("approvalStatus", taskStatus)
                //jsonObject.put("remark", remark);
                jsonObject.put("purchaseOrderNo", purchaseOrderNo)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun updateprsTaskInput(taskResultDto: PRSTaskByIdDto): JSONObject {
            val jsonObject = JSONObject()
            try {
                jsonObject.put("entityId" /*"taskId"*/, taskResultDto.entityId)
                jsonObject.put("stageName", taskResultDto.stageName)
                jsonObject.put("workflowName", taskResultDto.workflowName)
                jsonObject.put("assignToRole", taskResultDto.assignToRole)
                jsonObject.put("assignToUser", taskResultDto.assignToUser)
                jsonObject.put("remark", taskResultDto.remark)
                jsonObject.put("prsId", taskResultDto.prsId)
                jsonObject.put("uploadFile", taskResultDto.uploadFile)
                jsonObject.put("deleted", taskResultDto.deleted)

                
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun supplierWiseReportInput(PageNo: Int, pagesize: Int, projectName: String?, vendor: String?, fromdate: String?, toDate: String?): JSONObject {
            var projectName = projectName
            var vendor = vendor
            var fromdate = fromdate
            var toDate = toDate
            val jsonObject = JSONObject()
            try {
                if (projectName == Constant.hint_Search_by_project || projectName.equals("", ignoreCase = true)) {
                    projectName = null
                }
                if (vendor == Constant.hint_Search_by_vender || vendor.equals("", ignoreCase = true)) {
                    vendor = null
                }
                if (fromdate == Constant.hint_Search_by_From_Date || fromdate.equals("", ignoreCase = true)) {
                    fromdate = null
                }
                if (toDate == Constant.hint_Search_by_To_Date || toDate.equals("", ignoreCase = true)) {
                    toDate = null
                }
                jsonObject.put("pageNumber", PageNo.toString())
                jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("accountName", projectName) // PROJECT NAME
                jsonObject.put("supplierName", vendor) //VENDER NAME
                jsonObject.put("fromDate", if (fromdate == null) null else stringTolong(fromdate))
                jsonObject.put("toDate", if (toDate == null) null else stringTolong(toDate))
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun reportApprovalstatusdetailsInput(PageNo: Int, pagesize: Int, approvalStatus: String?, projectName: String?): JSONObject {
            var projectName = projectName
            val jsonObject = JSONObject()
            try {
                if (projectName == Constant.hint_Search_by_project || projectName == "") {
                    projectName = null
                }
                jsonObject.put("pageNumber", PageNo.toString())
                jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("approvalStatus", approvalStatus) // PROJECT NAME
                jsonObject.put("accountName", projectName) // PROJECT NAME
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun reportApprovalCountInput(PageNo: Int, pagesize: Int, projectName: String?): JSONObject {
            var projectName = projectName
            val jsonObject = JSONObject()
            try {
                if (projectName == Constant.hint_Search_by_project) {
                    projectName = null
                }

                //   if(purchaseOrderNo.equals(""))
                // jsonObject.put("pageNumber", String.valueOf(PageNo));
                //  jsonObject.put("pageSize", String.valueOf(pagesize));
                jsonObject.put("accountName", projectName) // PROJECT NAME
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun PendingPaymentReportInput(PageNo: Int, pagesize: Int, tillDate: String?): JSONObject {
            var tillDate = tillDate
            val jsonObject = JSONObject()
            try {
                if (tillDate == Constant.hint_Search_by_Till_Date) {
                    tillDate = null
                }
                jsonObject.put("pageNumber", PageNo.toString())
                jsonObject.put("pageSize", pagesize.toString())
                //jsonObject.put("toDate", tillDate);
                jsonObject.put("toDate", stringTolong(tillDate))
                /* {
                "amount": 0,
                    "entityId": 0,
                    "partyId": 0,
                    "partyName": "string",
                    "poNumber": "string",
                    "projectId": 0,
                    "projectName": "string",
                    "purchaseOrderNo": 0,
                    "scheduleDate": 0
            }*/
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun monthlyPaymentReportInput(PageNo: Int, pagesize: Int, Month: String?, year: String?): JSONObject {
            var Month = Month
            var year = year
            val jsonObject = JSONObject()
            try {
                if (year == Constant.hint_Search_by_year) {
                    year = null
                }
                if (Month == Constant.hint_Search_by_Month) {
                    Month = null
                }
                jsonObject.put("pageNumber", PageNo.toString())
                jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("month", Month)
                jsonObject.put("year", year)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun periodicReportInput(PageNo: Int, pagesize: Int, wiseReport: String?, fromdate: String?, toDate: String?): JSONObject {
            var fromdate = fromdate
            var toDate = toDate
            val jsonObject = JSONObject()
            try {
                if (fromdate == Constant.hint_Search_by_From_Date) {
                    fromdate = null
                }
                if (toDate == Constant.hint_Search_by_To_Date) {
                    toDate = null
                }

                //   if(purchaseOrderNo.equals(""))
                jsonObject.put("pageNumber", PageNo.toString())
                jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("wiseReport", wiseReport) //project or supplier
                jsonObject.put("fromDate", if (fromdate == null) null else stringTolong(fromdate))
                jsonObject.put("toDate", if (toDate == null) null else stringTolong(toDate))
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun getAssetCountInput(PageNo: Int, pagesize: Int, wiseReport: String?, district: String?, state: String?): JSONObject {
            var district = district
            val jsonObject = JSONObject()
            try {

                // jsonObject.put("pageNumber", String.valueOf(PageNo));
                // jsonObject.put("pageSize", String.valueOf(pagesize));
                if (district == Constant.hint_Search_by_district) {
                    district = null
                }
                jsonObject.put("wiseReport", wiseReport) //project or supplier
                jsonObject.put("district", district)
                jsonObject.put("state", state)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun allRateContractInput(PageNo: Int, pagesize: Int, profileId: String?, RCOrderNo: String?, dept: String?, projectName: String?, vendor: String?, fromdate: String?, toDate: String?): JSONObject {
            var RCOrderNo = RCOrderNo
            var dept = dept
            var projectName = projectName
            var vendor = vendor
            var fromdate = fromdate
            var toDate = toDate
            val jsonObject = JSONObject()
            try {
                if (dept == Constant.hint_Search_by_Department || dept == "") {
                    dept = null
                }
                if (projectName == Constant.hint_Search_by_project || projectName == "") {
                    projectName = null
                }
                if (vendor == Constant.hint_Search_by_vender || vendor == "") {
                    vendor = null
                }
                if (fromdate == Constant.hint_Search_by_From_Date || fromdate == "") {
                    fromdate = null
                }
                if (toDate == Constant.hint_Search_by_To_Date || toDate == "") {
                    toDate = null
                }
                if (RCOrderNo == "") {
                    RCOrderNo = null
                }
                //   if(purchaseOrderNo.equals(""))
                //jsonObject.put("pageNumber", PageNo.toString())
               // jsonObject.put("pageSize", pagesize.toString())
                jsonObject.put("rateContractNo", RCOrderNo)
                jsonObject.put("accountName", projectName) // PROJECT NAME
                jsonObject.put("supplierName", vendor) //VENDER NAME
                jsonObject.put("department", dept)
                jsonObject.put("fromDate", if (fromdate == null) null else stringTolong(fromdate))
                jsonObject.put("toDate", if (toDate == null) null else stringTolong(toDate))
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun updatetAssetLocationData(assetLocationDetailsResultDto: AssetLocationDetailsResultDto): JSONObject {
            val jsonObject = JSONObject()
            try {
                jsonObject.put("assetname", assetLocationDetailsResultDto.assetname)
                jsonObject.put("assetstatus", assetLocationDetailsResultDto.assetstatus)
                jsonObject.put("assettag", assetLocationDetailsResultDto.assettag)
                jsonObject.put("deliverychallanno", assetLocationDetailsResultDto.deliverychallanno)
                jsonObject.put("depreciation", assetLocationDetailsResultDto.depreciation)
                jsonObject.put("entityId", assetLocationDetailsResultDto.entityId)
                jsonObject.put("eol", assetLocationDetailsResultDto.eol)
                jsonObject.put("notes", assetLocationDetailsResultDto.notes)
                jsonObject.put("orderno", assetLocationDetailsResultDto.orderno)
                jsonObject.put("productid", assetLocationDetailsResultDto.productid)
                jsonObject.put("projectname", assetLocationDetailsResultDto.projectid)
                jsonObject.put("purchasedate", assetLocationDetailsResultDto.purchasedate)
                jsonObject.put("vendorname", assetLocationDetailsResultDto.vendorname.toInt())
                jsonObject.put("warrantytilldate", assetLocationDetailsResultDto.warrantytilldate)
                jsonObject.put("serialno", assetLocationDetailsResultDto.serialno)
                jsonObject.put("location", assetLocationDetailsResultDto.location)
                jsonObject.put("policestation", assetLocationDetailsResultDto.policestation)
                jsonObject.put("city", assetLocationDetailsResultDto.city)


                /* jsonObject.put("account",assetLocationDetailsResultDto.getAccount());
            jsonObject.put("accountName",assetLocationDetailsResultDto.getAccountName());
            jsonObject.put("assetDistrict",assetLocationDetailsResultDto.getDistrict());
            jsonObject.put("assetId",assetLocationDetailsResultDto.getAssetId());
            jsonObject.put("assetName",assetLocationDetailsResultDto.getAssetName());
            jsonObject.put("assetState",assetLocationDetailsResultDto.getAssetState());
            jsonObject.put("assetStatus",assetLocationDetailsResultDto.getAssetStatus());
            jsonObject.put("assetTag",assetLocationDetailsResultDto.getAssetTag());*/
                // jsonObject.put("category",assetLocationDetailsResultDto.getCategory());
                //  jsonObject.put("categoryName",assetLocationDetailsResultDto.getCategory());
                /*jsonObject.put("checkMark",assetLocationDetailsResultDto.getCheckMark());
            jsonObject.put("city",assetLocationDetailsResultDto.getCity());
            jsonObject.put("cityName",assetLocationDetailsResultDto.getCityName());
            jsonObject.put("columnName",assetLocationDetailsResultDto.getColumnName());
            jsonObject.put("consumerDistrict",assetLocationDetailsResultDto.getConsumerDistrict());
            jsonObject.put("consumerState",assetLocationDetailsResultDto.getConsumerState());
            jsonObject.put("createdBy",assetLocationDetailsResultDto.getCreatedBy());
            jsonObject.put("createdDate",assetLocationDetailsResultDto.getCreatedDate());
            jsonObject.put("deliveryChallanNo",assetLocationDetailsResultDto.getDeliveryChallanNo());
            jsonObject.put("depreciation",assetLocationDetailsResultDto.getDepreciation());
            jsonObject.put("depreciationName",assetLocationDetailsResultDto.getDepreciationName());
            jsonObject.put("districtName",assetLocationDetailsResultDto.getDistrictName());
            jsonObject.put("eol",assetLocationDetailsResultDto.getEol());
            jsonObject.put("eolName",assetLocationDetailsResultDto.getEolName());
            jsonObject.put("entityId",assetLocationDetailsResultDto.getEntityId());
            jsonObject.put("isAllSelected",assetLocationDetailsResultDto.getIsAllSelected());
            jsonObject.put("lastUpdated",assetLocationDetailsResultDto.getLastUpdated());
            jsonObject.put("lastUpdatedBy",assetLocationDetailsResultDto.getLastUpdatedBy());
            jsonObject.put("location",assetLocationDetailsResultDto.getLocation());
            jsonObject.put("location1",assetLocationDetailsResultDto.getLocation1());
            jsonObject.put("locationName",assetLocationDetailsResultDto.getLocationName());
            jsonObject.put("manufacturer",assetLocationDetailsResultDto.getManufacturer());
            jsonObject.put("manufacturerName",assetLocationDetailsResultDto.getManufacturerName());
            jsonObject.put("model",assetLocationDetailsResultDto.getModel());
            jsonObject.put("modelName",assetLocationDetailsResultDto.getModelName());
            jsonObject.put("notes",assetLocationDetailsResultDto.getNotes());
            jsonObject.put("operation",assetLocationDetailsResultDto.getOperation());
            jsonObject.put("orderNo",assetLocationDetailsResultDto.getOrderNo());
            jsonObject.put("pageNumber",assetLocationDetailsResultDto.getPageNumber());
            jsonObject.put("pageSize",assetLocationDetailsResultDto.getPageSize());
            jsonObject.put("policeStation",assetLocationDetailsResultDto.getPoliceStation());
            jsonObject.put("policeStationName",assetLocationDetailsResultDto.getPoliceStationName());
            jsonObject.put("productName",assetLocationDetailsResultDto.getProductName());
            jsonObject.put("purchaseDate",assetLocationDetailsResultDto.getPurchaseDate());
            jsonObject.put("serialNo",assetLocationDetailsResultDto.getSerialNo());
            jsonObject.put("sortingOrder",assetLocationDetailsResultDto.getSortingOrder());
            jsonObject.put("stateName",assetLocationDetailsResultDto.getStateName());
            jsonObject.put("status",assetLocationDetailsResultDto.getStatus());
            jsonObject.put("stock",assetLocationDetailsResultDto.getStock());
            jsonObject.put("subCategory",assetLocationDetailsResultDto.getSubCategory());
            jsonObject.put("subCategoryName",assetLocationDetailsResultDto.getSubCategoryName());
            jsonObject.put("type",assetLocationDetailsResultDto.getType());
            jsonObject.put("vendor",assetLocationDetailsResultDto.getVendor());
            jsonObject.put("vendorName",assetLocationDetailsResultDto.getVendorName());
            jsonObject.put("warrantyTillDate",assetLocationDetailsResultDto.getWarrantyTillDate());*/

                /*
             */
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun updatetTicketHistoryData2(taskByIdDto: TicketTaskByIdDto, selectedAssignId: String, captureImg: String?, resolutionDate: String?, classifications: JSONArray, ticketCategory: String?, ticketSubCategory: String?,
                                      resolution: String?, trip: String?, vendorname: String?, ticket_close_time: String?): JSONObject {
            var selectedAssignId = selectedAssignId
            var captureImg = captureImg
            var resolutionDate = resolutionDate
            var ticketCategory = ticketCategory
            var ticketSubCategory = ticketSubCategory
            var resolution = resolution
            var trip = trip
            var vendorname = vendorname
            var ticket_close_time = ticket_close_time
            val jsonObject = JSONObject()
            if (resolutionDate == Constant.select_resolvedDate) {
                resolutionDate = null
            }
            if (ticketCategory == null) {
                ticketCategory = null
            }
            if (ticketSubCategory == null) {
                ticketSubCategory = null
            }
            if (resolution.equals("", ignoreCase = true)) {
                resolution = null
            }
            if (selectedAssignId.equals("", ignoreCase = true)) {
                selectedAssignId = ""
            }
            if (captureImg.equals("", ignoreCase = true)) {
                captureImg = null
            }
            if (vendorname.equals("", ignoreCase = true)) {
                vendorname = null
            }
            if (trip.equals("", ignoreCase = true)) {
                trip = null
            }
            if (ticket_close_time.equals("", ignoreCase = true)) {
                ticket_close_time = null
            }
            try {
                if (resolutionDate.equals("null", ignoreCase = true) || resolutionDate.equals("", ignoreCase = true)) {
                    resolutionDate = "0"
                    jsonObject.put("resolutionDate", null)
                } else {
                    jsonObject.put("resolutionDate", resolutionDate!!.toLong())
                }
                var classification: String? = ""
                if (classifications.length() > 0) {
                    for (i in 0 until classifications.length()) {
                        if (i == classifications.length() - 1) {
                            classification += classifications[i]
                        } else {
                            classification += classifications[i].toString() + ","
                        }
                    }
                }
                jsonObject.put("classifications", classification /*classifications*/)
                jsonObject.put("resolution", resolution)
                jsonObject.put("ticketCategory", ticketCategory)
                jsonObject.put("ticketSubcategory", ticketSubCategory)
                jsonObject.put("ticketClosedTime", ticket_close_time)
                jsonObject.put("assignName", selectedAssignId)
                jsonObject.put("captureImg", captureImg)
                jsonObject.put("approvalStatus", taskByIdDto.approvalStatus)
                jsonObject.put("remark", taskByIdDto.remark)
                jsonObject.put("latitude", taskByIdDto.latitude)
                jsonObject.put("longitude", taskByIdDto.longitude)
                jsonObject.put("remark", taskByIdDto.remark)
                jsonObject.put("ticketId", taskByIdDto.ticketId)
                jsonObject.put("ticketNo", taskByIdDto.ticketNo)
                jsonObject.put("entityId", taskByIdDto.entityId)
                jsonObject.put("trip", trip)
                jsonObject.put("vendorname", vendorname)
            } catch (e: Exception) {
            }
            return jsonObject
        }

        fun updatetTicketHistoryData(action: String?, assignedTo: String?, Remark: String?, ticketId: Int,
                                     resolutionDate: String, classifications: JSONArray?, ticketCategory: String?, ticketSubCategory: String?,
                                     resolution: String?, latitude: String?, longitude: String?, captureAssetImg: String?, assetUploadFlag: Boolean, assetUploadedFileName: String?): JSONObject {
            var resolutionDate = resolutionDate
            var ticketCategory = ticketCategory
            var ticketSubCategory = ticketSubCategory
            val jsonObject = JSONObject()
            run {}
            try {
                if (resolutionDate == Constant.select_resolvedDate) {
                    resolutionDate = ""
                }
                jsonObject.put("action", action)
                if (resolutionDate == "" || resolutionDate == Constant.select_resolvedDate) {
                    jsonObject.put("assignedTo", assignedTo)
                }
                if (ticketCategory == null) {
                    ticketCategory = ""
                }
                if (ticketSubCategory == null) {
                    ticketSubCategory = ""
                }
                jsonObject.put("remark", Remark)
                jsonObject.put("ticketId", ticketId)
                jsonObject.put("resolutionDate", resolutionDate)
                jsonObject.put("classifications", classifications)
                jsonObject.put("ticketCategory", ticketCategory)
                jsonObject.put("ticketSubcategory", ticketSubCategory)
                jsonObject.put("resolution", resolution)
                jsonObject.put("latitude", latitude)
                jsonObject.put("longitude", longitude)
                jsonObject.put("captureAssetImg", captureAssetImg)
                jsonObject.put("assetUploadFlag", assetUploadFlag)
                jsonObject.put("assetUploadedFileName", assetUploadedFileName)

                //this filed is not availbable in Dto
                /*    "vendorname": null,
                    "assetname": "Pole",
                    firstname*/
                /*{
                    "accountName": 0,
                    "approvalStatus": "Escalated",
                    "assignName": long,//
                    "assignToRole": "null",//continu
                    "assignToUser": "string",
                    "classifications": "string",
                    "contactEmail": "string",
                    "createdBy": "string",
                    "createdDate": 0,
                    "deleted": true,
                    "entityId": 0,
                    "escalatedOn": 0,
                    "escalatedTo": "string",
                    "latitude": 0,
                    "longitude": 0,
                    "organizationId": 0,
                    "remark": "string890890890",
                    "resolution": "string090990",
                    "stageName": "string",
                    "ticketCategory": "string",
                    "ticketNo": "string",
                    "ticketStatus": "string",
                    "ticketSubcategory": "string",
                    "updatedBy": "string",
                    "updatedDate": 0,
                    "vendorname": "string",
                    "workflowName": "string"
            }*/
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun putNotificationRegId(profileId: String?, mobileAppKey: String?): JSONObject {
            val jsonObject = JSONObject()
            try {

                // jsonObject.put("id", profileId);
                jsonObject.put("mobileAppKey", mobileAppKey)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }

        fun updatetaskmasterInput(taskId: String?, taskstatus: String?, Remark: String?, uploadedFileName: String?, uploadFile: String?, uploadFlag: Boolean): JSONObject {
            val jsonObject = JSONObject()

            /*{"taskId": "6457a51f-ba32-4916-ae37-9705eb97b758",
							"poId": "e660c0ec-adcd-4599-9929-2575de0049eb",
							"approvalLevel": "PO HEAD",
							"taskStatus": "PENDING",
							"approvalStatus": "BU_HEAD_REJECTED",
							"remark": "test"}*/try {
                jsonObject.put("taskId", taskId)
                jsonObject.put("taskStatus", taskstatus)
                jsonObject.put("remark", Remark)
                if (uploadFlag) {
                    jsonObject.put("uploadedFileName", uploadedFileName)
                    jsonObject.put("uploadFile", uploadFile)
                    jsonObject.put("uploadFlag", uploadFlag)
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return jsonObject
        }
    }
}