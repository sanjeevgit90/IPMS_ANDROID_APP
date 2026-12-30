package com.aurionpro.gsg_ipms.constant

import com.aurionpro.gsg_ipms.BuildConfig.DEBUG


object ApiConstant {
    var isProduction = true //change is// return "http://gsgassetsdev.aurionpro.com:8097/ipms/"; //Development

    //UAT
    //production
    
    val trip_url ="https://app.locate365.in"
    val uRL: String
        get() = if (!DEBUG) {
           // "http://ipms.aurionpro.com:8096/ipms/" //production
          //  "http://172.16.3.166:8080/" //production
            "https://ipms.aurionpro.com/"  //production
        } else {
            // return "http://gsgassetsdev.aurionpro.com:8097/ipms/"; //Development
           // "http://ipmstest.aurionpro.com:8092/ipms/" //UAT
          //  "http://172.16.3.166:8080/" //UAT
            "https://ipms.aurionpro.com/" //Production
        }
    
    // http://ipms.aurionpro.com:8093/ipms/swagger-ui.html#
    val aai_login = uRL + "authenticate"
    val resetpassword = uRL + "resetpassword"
    val forgotpassword = uRL + "forgotpassword" //forgotpassword/sachindhanraj.choudhary@aurionpro.com
    val changepassword = uRL + "ipms/user/changepassword"
    val getDashboardCount = uRL + "ipms/user/getDashboardCount"
    val getallmenu = uRL + "ipms/role/menuhierarchy"

    //public static final String getmenu = getURL() +"ipms/menu/mymenus";
    val getmenu = uRL + "ipms/menu/mymobilemenus"
    val menuCRUD = uRL + "ipms/menu"
    val menuByFilter = uRL + "ipms/menu/menuByFilter"
    val menuselectionlist = uRL + "ipms/menu/selectionlist"
    val profileByid = uRL + "ipms/userprofile"
    val department = uRL + "ipms/department/selectionlist"
    val organization = uRL + "ipms/organization/selectionlist"
    val organization_get_add_edit = uRL + "ipms/organization"
    val getprojectname = uRL + "ipms/project/selectionlist"
    val getparty = uRL + "ipms/party/getpartyselectionlist"
    val getpotasks = uRL + "ipms/potask/getpendingpotasksfromview" //"ipms/potask/getpotasks";
    val getTicketByFilter = uRL + "ipms/ticket/getTicketByFilter"
    val getAllCategoryList = uRL + "ipms/ticketcategory/getAllCategoryList"
    val getSubcategoryByCategory = uRL + "ipms/ticketcategory/getSubcategoryByCategory" //id
    val getAllClassificationList = uRL + "ipms/ticketclassification/getAllClassificationList" //id
    val ticketTaskByFilter = uRL + "ipms/ticket/ticketTaskByFilter"
    val getallprsbyfilter = uRL + "ipms/prs/getallprsbyfilter"
    val getallprshistorytasks = uRL + "ipms/prstask/getallprshistorytasks"
    val getallpsrtasks = uRL + "ipms/prstask/getpotasks" //getallPRStask
    val getallpobyfilter = uRL + "ipms/purchaseorder/getallpobyfilter"
    val getallrcbyfilter = uRL + "ipms/ratecontract/getallrcbyfilter"
    val processworkflow = uRL + "ipms/potask/processworkflow"
    val rctaskprocessworkflow = uRL + "ipms/rctask/processworkflow"
    val getActiveLocationFromCity = uRL + "ipms/location/getActiveLocationFromCity" ///ipms/location/getActiveLocationFromCity/{city}
    val getAllLocationList = uRL + "ipms/location/getAllLocationList"
    val assetByFilter = uRL + "ipms/asset/assetByFilter"
    val getprsbyid = uRL + "ipms/prs/getprsbyid"
    val getPrsView = uRL + "ipms/prs/getPrsView"
    val assetreport = uRL + "ipms/assetreport"
    val prstask_processworkflow = uRL + "ipms/prstask/processworkflow"
    val getprstaskhistorybyid = uRL + "ipms/prstask/getprstaskhistorybyid" //675
    val ticketHistoryByFilter = uRL + "ipms/ticket/ticketHistoryByFilter" //tickethistory
    val tickettaskbyid = uRL + "ipms/ticket" //tickethistory
    val getvendorcomparisonsbypoid = uRL + "ipms/vendorcomparison/getvendorcomparisonsbypoid"
    val getassetbyId = uRL + "ipms/asset"
    val getticketbyId = uRL + "ipms/ticket/tic" //456
    val ticketView = uRL + "ipms/ticket/ticketView" //456
    val getVendorList = uRL + "ipms/ticket/getVendorList" //accpunt name//392022";
    val gettickettaskbyId = uRL + "ipms/ticket" // find ticket task by id
    val ticket_data_byid = uRL + "ipms/ticket/ticketDataById" // find ticket data
    val getpartyselectionlist = uRL + "ipms/party/getpartyselectionlist"
    val getCityFromDistrict = uRL + "ipms/city/getCityFromDistrict"
    val getAssetByLocation = uRL + "ipms/asset/getAssetByLocation"
    val ticket_task_processworkflow = uRL + "ipms/ticket/processworkflow"
    val getAuditTrail = uRL + "ipms/asset/getAuditTrail"
    val getActiveCityFromDistrict = uRL + "ipms/city/getActiveCityFromDistrict"
    val getActivePoliceStationFromCity = uRL + "ipms/policestation/getActivePoliceStationFromCity"
    val getActiveLocationFromPoliceStation = uRL + "ipms/location/getActiveLocationFromPoliceStation"
    val update_asset = uRL + "ipms/asset"
    val getprstaskbyid = uRL + "ipms/prstask/getpotaskbyid"
    val saveMobileAppKey = uRL + "ipms/userprofile/saveMobileAppKey"
    val getHistoryTicketList = uRL + "ipms/ticket/task" //ticketno
    val getrchistorybyid = uRL + "ipms/rctask/getrchistorybyid" ///{rcId}
    val getpohistorybyid = uRL + "ipms/potask/getpohistorybyid" //{poId}";
    val getAllApprovalReport = uRL + "ipms/purchaseorderreports/getAllApprovalReport"
    val getApprovalCount = uRL + "ipms/purchaseorderreports/getApprovalCount" //{account}
    val getProjectVendorWiseReport = uRL + "ipms/purchaseorderreports/getProjectVendorWiseReport"
    val getAllSupplierReport = uRL + "ipms/purchaseorderreports/getAllSupplierReport"
    val getpendingpaymentreport = uRL + "ipms/popayment/getpendingpaymentreport"
    val getmonthwisepaymentreport = uRL + "ipms/popayment/getmonthwisepaymentreport"
    val getAllCityList = uRL + "ipms/city/getAllCityList"
    val getAllDistrict = uRL + "ipms/geograpghy/getActiveDistrict" //{state}";
    val getActiveState = uRL + "ipms/geograpghy/getActiveState"
    val ticketAgingReport = uRL + "ipms/ticketReport/ticketAgingReport"
    val getCatWiseReport = uRL + "ipms/purchaseorderreports/getCatWiseReport"
    val getProductList = uRL + "ipms/product/getProductList"
    val getPoTaskCount = uRL + "ipms/potask/getTaskCount" //"ipms/potask/getPoTaskCount";
    val getRCTaskCount = uRL + "ipms/rctask/getRCTaskCount"
    val deletefile = uRL + "fileupload/deletefile"
    val uploadprofileimg = uRL + "fileupload"
    val user = uRL + "ipms/user"
    val getmanagers = uRL + "ipms/userprofile/selectionlist"
    val getuserprofile = uRL + "ipms/userprofile/selectionlist"
    val profileByFilter = uRL + "ipms/userprofile/profileByFilter" //get all profile
    val lockProfile = uRL + "ipms/userprofile/lockUnlockProfile" //{status}/entityID
    val unlockProfile = uRL + "ipms/userprofile/lockUnlockProfile" //{status}/entityID
    val getActiveVehicleList = uRL + "ipms/vehiclemaster/getActiveVehicleList"
    val tripByFilter = uRL + "ipms/tripmaster/tripByFilter"
    val updateTrip = uRL + "ipms/tripmaster/updateTrip"
    val saveTripFromThirdParty = uRL + "ipms/tripmaster/saveTripFromThirdParty"
    val myprofile = uRL + "ipms/userprofile/myprofile"
    val add_edit_delete_familymember = uRL + "ipms/userfamily"
    val editUser = uRL + "ipms/userprofile/admin"
    val getallFamilymember = uRL + "ipms/userfamily/myfamily" //get all member
    val myteamprofile = uRL + "ipms/userprofile/myteamprofile"
    val fetchQuestionnaire = uRL + "ipms/selfassessment/fetchQuestionnaire"
    val selfassessment = uRL + "ipms/selfassessment"
    val officelocation = uRL + "ipms/officelocation/selectionlist"
    val officeLocationWiseGraph = uRL + "ipms/dasboard/officeLocationWiseGraph"
    val buWiseGraph = uRL + "ipms/dasboard/buWiseGraph"
    val ticketcaptureImg = uRL + "ipms/ticket/ticketAttachment" //"ipms/ticket/captureImg";
    val po_uploadtaskattachment = uRL + "ipms/potask/uploadtaskattachment" //{folderName}
    val getActiveSubCategoryfromParent = uRL + "ipms/category/getActiveSubCategoryfromParent" //parent
    val getAllParentCategory = uRL + "ipms/category/getAllParentCategory"
    val getAllrolelist = uRL + "ipms/role/selectionlist"
    val role_add_edit = uRL + "ipms/role"

    // public static final String getAllState = getURL()+"endpoint/geography/getAllState";
    val getAllDistrictofStates = uRL + "endpoint/geography/getAllDistrictofStates"
    val getUser = uRL + "endpoint/user/getUser"
    val updateUser = uRL + "endpoint/user/updateUser"
    val changePassword = uRL + "endpoint/user/changePassword"
    val logoutapi1 = uRL + "logout"
    const val NOT_FOUND = "NOT_FOUND"

    // public static final String forgetpassword = getURL() +"/core/user/forgetpassword";
    val loginVerifivcation = uRL + "/core/user/loginverification" //need to change
    val getallorders = uRL + "/core/purchaseOrder/getallorders" //search po

    //public static final String getpurchaseorderinfo = getURL() + "/core/purchaseOrder/getpurchaseorderinfo";
    // public static final String getorderbyidview = getURL() + "ipms/purchaseorder/getorderbyidview";//{ID}
    val getpurchaseorderinfo = uRL + "ipms/purchaseorder/getpurchaseorderinfo" //{ID}
    val getratecontractinfo = uRL + "ipms/ratecontract/getratecontractinfo" //{ID}
    val getalltaskmaster = uRL + "/core/master/getalltaskmaster"
    val getallCategory = uRL + "/core/master/getallcategory"
    val getsubCategory = uRL + "/core/master/getsubcategorybycategoryid"
    val getallticketdata = uRL + "/core/master/getallticketdata"
    val getticketbyid = uRL + "/core/master/getticketbyid" //getticketbyid/{id}
    val getPOHistorybyid = uRL + "/core/master/getPOHistorybyid" //getPOHistorybyid/{id}
    val getvendorcomparisonfrompurchaseorder = uRL + "/core/master/getvendorcomparisonfrompurchaseorder"
    val projectByFilters = uRL + "ipms/project/projectByFilters"

    //error api constant
    const val STATUSCODE = "statusCode"
    const val STATUS = "status"
    const val STATUSMESSAGE = "statusMessage"
    const val ADDITIONALSTATUSMESSAGE = "additionalStatusMessage"
}