package com.aurionpro.gsg_ipms.constant

object Constant {
    var IMG_CODE = 222
    var isgetAssetLocationList = true
    @JvmField
    var isMenuUpdate = false
    @JvmField
    var isORGUpdate = false
    var sLatitude = 0.0
    var sLongitude = 0.0
    const val Broadcast_BACKTODASHBOARD = "broadcast_backtodashboard"
    const val IS_PERMISSION_DENIED = "permission_denied"
    var isFamilySel = false
    const val address1 = "ADDRESS1"
    var TAG_LOGIN = "tag_login"
    var TAG_ALL_TASK_MASTER = "tag_all_task_master"
    var TAG_getpurchaseorderinfo = "tag_getpurchaseorderinfo"
    var U_UPDATE_TASK_MASTER_DATA = "u_update_task_masteradata" //service unique tag
    var U_ADDRESS_CHILD = "u_address_child"

    ///fragment tag
    var F_TAG_MAIN_MENU = "F_TAG_MAIN_MENU"
    var F_TAG_SUB_MENU = "F_TAG_SUB_MENU"
    var F_TAG_PO_APPROVAL_TASK = "F_TAG_PO_APPROVAL_TASK"
    var F_TAG_PURCHASE_ORDER = "F_TAG_PURCHASE_ORDER"
    var F_TAG_RATE_CONTRACT = "F_TAG_RATE_CONTRACT"
    var F_TAG_RATE_CONTRACT_TASK = "F_TAG_RATE_CONTRACT_TASK"
    var F_TAG_PO_AMENDMENT = "F_TAG_PO_AMENDMENT_TASK"
    var F_TAG_PO_STATUS_REPORT = "F_TAG_PO_STATUS_REPORT"
    var F_TAG_PO_APROVAL_STATUS_REPORT_DETAILS = "F_TAG_PO_APROVAL_STATUS_REPORT_DETAILS"
    var F_TAG_PO_SUMMARY_REPORT = "F_TAG_PO_SUMMARY_REPORT"
    var F_TAG_PO_PERIODIC_REPORT = "F_TAG_PO_PERIODIC_REPORT"
    var F_TAG_SUPPLIER_WISE_REPORT = "F_TAG_SUPPLIER_WISE_REPORT"
    var F_TAG_PENDING_PAYMENT_REPORT = "F_TAG_PENDING PAYMENT_REPORT"
    var F_TAG_Monthly_PAYMENT_REPORT = "F_TAG_MONTHLY_PAYMENT_REPORT"
    var F_TAG_ASSETS_REPORT = "F_TAG_ASSETS_REPORT"
    var F_TAG_CITY_ASSETS_REPORT = "F_TAG_CITY_ASSETS_REPORT"
    var F_TAG_DASHBOARD = "F_TAG_DASHBOARD"
    var F_TAG_NOTIFICATION = "F_TAG_NOTIFICATION"
    @JvmField
    var F_TAG_TICKET_PENDING = "F_TAG_TICKET_PENDING"
    var F_TAG_TICKET_DETAILS = "F_TAG_TICKET_DETAILS"
    @JvmField
    var F_TAG_HISTORY_DETAILS = "F_TAG_HISTORY_DETAILS"
    var F_TAG_PRS_MASTER = "F_TAG_PRS_MASTER"
    var F_TAG_PRS_TASK_MASTER = "F_TAG_PRS_TASK_MASTER"
    var F_TAG_ASSET_MANANGEMENT = "F_TAG_ASSET_MANAGEMENT"
    var F_TAG_TICKET_MIS = "F_TAG_TICKET_MIS"
    var F_TAG_PREVENTIVE_MAINTENANCE = "F_TAG_PREVENTIVE_MAINTENANCE"
    var CONSUMERPROFILE = "CONSUMERPROFILE"
    var MENULIST = "MENULIST"
    var ASSIGN_DISTRICT = "Assign_district"
    const val ARG_PARAM1 = "param1"
    const val ARG_PARAM2 = "param2"

    //folder Name
    var MENUFOLDER = "MENUFOLDER"

    //share preference
    var USERTOKEN = "USERTOKEN"
    var ROLEJOB = "ROLEJOB"
    var SELECTEDDISTRICT = "selecteddistrict"
    var FB_menuname = "fb_menuname" //fb fragment bundle

    //hintd
    var hint_serach_by_po_status = "Search by Po status"
    var hint_Search_by_aprroval_level = "Search by Approval level"
    var hint_Search_by_project = "Search by Project"
    var hint_Search_by_state = "Search by State"
    var hint_Search_by_district = "Search by District"
    var total_count = "Total Count : "
    var hint_Search_by_vender = "Search by Vendor"
    var hint_Search_by_Department = "Search by Department"
    var hint_Search_by_From_Date = "From Date"
    var hint_Search_by_To_Date = "To Date"
    var hint_Search_by_workflow = "Select WorkFlow"
    var hint_Search_by_Till_Date = "Till Date"
    var hint_Search_by_year = "-Select Year-"
    var hint_Search_by_Month = "-Select Month-"
    var hint_Search_by_select_category = "Select Category"
    var hint_Search_by_select_sub_category = "Select Sub Category"
    var hint_Search_by_select_product = "Select Product"
    var hint_Search_by_select_city = "-Select City-"
    var hint_Search_by_select_location = " -Select Location-"
    var hint_Search_by_org = "Search by Organisation"
    var hint_Search_District = " -Select District-"
    var hint_Search_by_City = " -Select City-"
    var hint_Search_by_select_policeStation = " -Select PoliceStation-"
    var hint_Asset_Status = " -Asset Status-"
    var select_ticket_type = "Select Ticket Type"
    var Search_by_account_name = "Search by account"
    var select_status = "Select Status"
    var select_priority = "Select Priority"
    var select_ticket_owner = "Select Ticket Owner"
    var select_classification = "select Classification"
    var select_ticket_category = "Select Ticket Category"
    var select_vehicle_name = "Vehicle Name"
    var select_ticket_subcategory = "Select Ticket Sub-Category"
    var Select_Sub_Category = "Select Sub Category"
    var select_vendor_name = "Select Vendor Name"
    var search_by_parent_menu = "Select Menu"
    var select_Asset_name = "Select Asset Name"
    var select_Assignedto = "Select Assigned To"
    var select_Action = "Select Action"
    var select_resolvedDate = "Select Resolved Date *"
    var select_closeDate = "Ticket Closed Time *"
    var Select_Vender_Name = "Select Vender Name"
    var select_trip = "Select trip"

    //preventive Maintenance
    var date = "Date"
    var hint_select_date_range = "Select Both From Date & To Date!"

    //page size
    const val PAGE_SIZE = 25

    //Page Title
    var TITLE_DASHBOARD = "DASHBOARD"
    var TITLE_SUBMENU = "IPMS"
    var TITLE_PO_DETAIL = "PURCHASE ORDER"
    var TITLE_PO_APPROVAL_TASK = "PO APPROVAL TASK"
    var TITLE_RATE_CONTRACT = "RATE CONTRACT"
    var TITLE_RATE_CONTRACT_TASK = "RATE CONTRACT TASK"
    var TITLE_PO_STATUS_REPORT = "PO STATUS REPORT"
    var TITLE_PO_SUMMARY_REPORT = "PO SUMMARY REPORT"
    var TITLE_PO_PERIODIC_REPORT = "PO PERIODIC REPORT"
    var TITLE_SUPPLIER_WISE__REPORT = "SUPPLIER WISE REPORT"
    var TITLE_PENDING_PAYMENT__REPORT = "PENDING PAYMENT REPORT"
    var TITLE_MONTHLY_PAYMENT__REPORT = "MONTHLY PAYMENT REPORT"
    var TITLE_ASSETS__REPORT = "ASSETS REPORT"
    var TITLE_CITY_ASSETS__REPORT = "CITY WISE ASSETS"
    var TITLE_NOTIFICATION = "NOTIFICATION"
    var TITLE_REPORT = "REPORT"
    var TITLE_PO_MANAGEMENT = "PO MANAGEMENT"
    var TITLE_HELP_DESK = "HELP DESK"
    var TITLE_TICKET_MASTER = "TICKET MASTER"
    var TITLE_PENDING_TICKET = "PENDING TICKETS"
    var TITLE_TICKETS_HISTORY = "TICKETS HISTORY"
    var TITLE_PRS_MASTER = "PRS MASTER"
    var TITLE_PRS_TASK_MASTER = "PRS TASK MASTER"
    var TITLE_ASSET_MANAGEMENT = "ASSET MANAGEMENT"
    var TITLE_ASSET_SETTING = "ASSET SETTINGS"
    var TITLE_MIS = "TICKET MIS REPORT"
    var TITLE_PREVENTIVE_MAINTENANCE = "PREVENTIVE MAINTENANCE"

    //image gallaty
    const val IMAGE_DIRECTORY_NAME = "GSG_gallary"
    const val IMG_URL = "img_url"

    //notification
    const val NOTIFICATION_PONO = "message"
    const val NOTIFICATIONTYPE = "notificationType"
    const val NOTICFICATION_TICKETNO = "ticketNo"
    const val NOTIFICATION_Reg_Id = "RegId"
    const val ISNOTIFICATION_READ = "isNotificationRead"
    const val TRIP_AUTHTOCKEN = "authToken"
    const val TRIP_PARENT_ID = "parentId"
    const val mNotification = 1
    const val mLogin = 2

    // po Approval event
    @JvmField
    var clickevent = 0 //default
    const val po_no_evnt = 0
    const val annexture_attachment_evnt = 1
    const val ROLE_TEAMLEADER = "ROLE_TEAM_LEADER" //"ROLE_TEAMLEADER";
    const val ROLE_SUPERADMIN = "ROLE_SUPERADMIN"
    const val Search_by_AssetName = "Search by Asset Name"
    const val Search_by_Station_Location = "Search by Station Location"
    const val Search_by_AssetCategory = "Search by Asset Category"
    const val SearchbyPMstatus = "Search by PM status"

    ///Clolsed
    const val mBroadcastStringAction = "com.truiton.broadcast.string"
    const val mBroadcasAction = "com.truiton.broadcast.loc"
    const val RECEIVE_LOC = "com.ipms.RECEIVE_LOC"
    const val SCAN_CONTENT = "scan_content"
    var isView = false
    var isEdit = false
    var isLock = false
    var isDelete = false
    @JvmField
    var isRoleEdit = false
    @JvmField
    var isRoleCreate = false
    @JvmField
    var isRoleView = false
    var isShowProfileByID = "isShowProfileByID"
    var isActivityEditMode = "isActivityEditMode"
    var callActivityfromlogin = "callactivittyfromlogin"
    var ASC = "ASC"
    var DESC = "DESC"
    const val menuProfile = "Profile"
    const val menuRegisterEmployee = "RegisterEmployee"
    const val menuSearchEmployee = "SearchEmployee"
    const val menuFamilyMembers = "FamilyMembers"
    const val menuTeamMembers = "TeamMembers"
    var TAG_SAVE_SENSITIVE_COUNTRY = "tag_save_sensitive_country"
    var PASSENGER_DETAILS = "PASSANGER_DETAILS"
    var EMP_USER_DETAILS = "PASSANGER_DETAILS"
    var Role_DETAILS = "ROLE_DETAILS"
    var F_TAG_BODY_TEMP = "F_TAG_BODY_TEMP"
    var F_TAG_SCANNER_DETAILS = "F_TAG_SCANNER_DETAILS"
    var hint_Search_location = "Select location"
    var hint_Search_location_in_city = "Select location in City"
    var hint_Search_travellerArrivalDate = "Select Traveller Arrival Date"
    var hint_Search_travellerCountryOfOrgin = "Select Traveller Country OfOrgin"
    var hint_Search_travellingDestination = "Select Travelling Destination"
    var TITLE_PATIENT_TRACKING_MAP = "PATIENT TRACKING MAP"

    //To ckeck it on  submit registration form .toward to check  all field have fill or not on first tab page.
    var isPatientInfoFilled = false
    var broadcasrLogoutReceiver = "com.package.ACTION_LOGOUT"
    const val search_department = "Search by Department"
    const val search_role = "Search by Role"
    const val search_organization = "Search by Organization"
    const val state = "Common"

    ////////////////
    var EMPLOYEE_CODE = "employee_code"
    var EMPLOYEE_NAME = "employee_name"
    var EMPLOYEE_LASTNAME = "employee_lastname"
    var patientobj = "patientobj" //hintd

    var ticketCreationRequest_data = "ticketCreationRequest_data"
    var ticketCreationProjectID = "ticketCreationProjectID"
    var isTicketCreationInfoFilled = false
    var ticketID = "ticketID"
}