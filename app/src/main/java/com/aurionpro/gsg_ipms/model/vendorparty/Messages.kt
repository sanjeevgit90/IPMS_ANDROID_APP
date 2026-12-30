package com.aurionpro.gsg_ipms.model.vendorparty

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Messages (
    @SerializedName("EmailPort")
    @Expose
    var emailPort: String,

    @SerializedName("SMSGroup")
    @Expose
    var sMSGroup: String,

    @SerializedName("emailId")
    @Expose
    var emailId: String,

    @SerializedName("installationReport")
    @Expose
    var installationReport: String,

    @SerializedName("delete.right")
    @Expose
    var deleteRight: String,

    @SerializedName("assetReport")
    @Expose
    var assetReport: String,

    @SerializedName("CAN_PO_REJ_EMAIL_SUBJECT")
    @Expose
    var cANPOREJEMAILSUBJECT: String,

    @SerializedName("EscalationEmailJobName")
    @Expose
    var escalationEmailJobName: String,

    @SerializedName("EmailProtocol")
    @Expose
    var emailProtocol: String,

    @SerializedName("EmailBody")
    @Expose
    var emailBody: String,

    @SerializedName("emailLevel")
    @Expose
    var emailLevel: String,

    @SerializedName("csv.split")
    @Expose
    var csvSplit: String,

    @SerializedName("groupleader")
    @Expose
    var groupleader: String,

    @SerializedName("passwordLink")
    @Expose
    var passwordLink: String,

    @SerializedName("account.master")
    @Expose
    var accountMaster: String,

    @SerializedName("SC500")
    @Expose
    var sC500: String,

    @SerializedName("TripDataGroup")
    @Expose
    var tripDataGroup: String,

    @SerializedName("EscalationEmailGroup")
    @Expose
    var escalationEmailGroup: String,

    @SerializedName("ticket.master")
    @Expose
    var ticketMaster: String,

    @SerializedName("ticketcategory.master")
    @Expose
    var ticketcategoryMaster: String,

    @SerializedName("CAN_REJ_RC_EMAIL_BODY")
    @Expose
    var cANREJRCEMAILBODY: String,

    @SerializedName("IsSSL")
    @Expose
    var isSSL: String,

    @SerializedName("PO_APPROVED_EMAIL_BODY")
    @Expose
    var pOAPPROVEDEMAILBODY: String,

    @SerializedName("AttachmentPathRelative")
    @Expose
    var attachmentPathRelative: String,

    @SerializedName("form.has.no.data")
    @Expose
    var formHasNoData: String,

    @SerializedName("EmailPassword")
    @Expose
    var emailPassword: String,

    @SerializedName("SMSSubject")
    @Expose
    var sMSSubject: String,

    @SerializedName("CronSMSSubject")
    @Expose
    var cronSMSSubject: String,

    @SerializedName("EmailHost")
    @Expose
    var emailHost: String,

    @SerializedName("rcEmailSubject")
    @Expose
    var rcEmailSubject: String,

    @SerializedName("CronEmailBody")
    @Expose
    var cronEmailBody: String,

    @SerializedName("CronEmailSubject")
    @Expose
    var cronEmailSubject: String,

    @SerializedName("manage.role.menu.name")
    @Expose
    var manageRoleMenuName: String,

    @SerializedName("dept.master")
    @Expose
    var deptMaster: String,

    @SerializedName("ForgetEmailBody")
    @Expose
    var forgetEmailBody: String,

    @SerializedName("BulkGroup")
    @Expose
    var bulkGroup: String,

    @SerializedName("popayment.master")
    @Expose
    var popaymentMaster: String,

    @SerializedName("installationReportCity")
    @Expose
    var installationReportCity: String,

    @SerializedName("allow.origins")
    @Expose
    var allowOrigins: String,

    @SerializedName("PATH")
    @Expose
    var pATH: String,

    @SerializedName("model.master")
    @Expose
    var modelMaster: String,

    @SerializedName("CAN_RC_EMAIL_SUBJECT")
    @Expose
    var cANRCEMAILSUBJECT: String,

    @SerializedName("ApplyBOQFlag")
    @Expose
    var applyBOQFlag: String,

    @SerializedName("api.error.message")
    @Expose
    var apiErrorMessage: String,

    @SerializedName("purchaseOrderMaster")
    @Expose
    var purchaseOrderMaster: String,

    @SerializedName("InstallationReportUploadPath")
    @Expose
    var installationReportUploadPath: String,

    @SerializedName("Item")
    @Expose
    var item: String,

    @SerializedName("CAN_RC_EMAIL_BODY")
    @Expose
    var cANRCEMAILBODY: String,

    @SerializedName("TripDataJobName")
    @Expose
    var tripDataJobName: String,

    @SerializedName("boq.task")
    @Expose
    var boqTask: String,

    @SerializedName("SMSUsername")
    @Expose
    var sMSUsername: String,

    @SerializedName("BulkCronExp")
    @Expose
    var bulkCronExp: String,

    @SerializedName("license.master")
    @Expose
    var licenseMaster: String,

    @SerializedName("StateDistrictDeactive")
    @Expose
    var stateDistrictDeactive: String,

    @SerializedName("CAN_RC_REJ_EMAIL_SUBJECT")
    @Expose
    var cANRCREJEMAILSUBJECT: String,

    @SerializedName("poRejectEmailBody")
    @Expose
    var poRejectEmailBody: String,

    @SerializedName("SLAReport")
    @Expose
    var sLAReport: String,

    @SerializedName("poRejectEmailSubject")
    @Expose
    var poRejectEmailSubject: String,

    @SerializedName("vehicle.master")
    @Expose
    var vehicleMaster: String,

    @SerializedName("city.master")
    @Expose
    var cityMaster: String,

    @SerializedName("geography.master")
    @Expose
    var geographyMaster: String,

    @SerializedName("EmailAddressListCronJobStartStop")
    @Expose
    var emailAddressListCronJobStartStop: String,

    @SerializedName("eng")
    @Expose
    var eng: String,

    @SerializedName("ContentUploadPathDescription")
    @Expose
    var contentUploadPathDescription: String,

    @SerializedName("EmailGroup")
    @Expose
    var emailGroup: String,

    @SerializedName("MINISTRY")
    @Expose
    var mINISTRY: String,

    @SerializedName("EmailCronExp")
    @Expose
    var emailCronExp: String,

    @SerializedName("ContentFileUploadPathRelative")
    @Expose
    var contentFileUploadPathRelative: String,

    @SerializedName("TICKETEMAILBODY")
    @Expose
    var tICKETEMAILBODY: String,

    @SerializedName("CAN_PO_EMAIL_SUBJECT")
    @Expose
    var cANPOEMAILSUBJECT: String,

    @SerializedName("location.master")
    @Expose
    var locationMaster: String,

    @SerializedName("POURL")
    @Expose
    var pOURL: String,

    @SerializedName("taskmaster")
    @Expose
    var taskmaster: String,

    @SerializedName("catWisePOReport")
    @Expose
    var catWisePOReport: String,

    @SerializedName("CAN_PO_EMAIL_BODY")
    @Expose
    var cANPOEMAILBODY: String,

    @SerializedName("appname")
    @Expose
    var appname: String,

    @SerializedName("ImageUploadPathRelative")
    @Expose
    var imageUploadPathRelative: String,

    @SerializedName("ContentFileUploadPath")
    @Expose
    var contentFileUploadPath: String,

    @SerializedName("workflowB")
    @Expose
    var workflowB: String,

    @SerializedName("CronEmailBodyStart")
    @Expose
    var cronEmailBodyStart: String,

    @SerializedName("product.master")
    @Expose
    var productMaster: String,

    @SerializedName("SMSCronExp")
    @Expose
    var sMSCronExp: String,

    @SerializedName("PO_APPROVED_EMAIL_SUBJECT")
    @Expose
    var pOAPPROVEDEMAILSUBJECT: String,

    @SerializedName("agingReport")
    @Expose
    var agingReport: String,

    @SerializedName("user.profile")
    @Expose
    var userProfile: String,

    @SerializedName("menu.master")
    @Expose
    var menuMaster: String,

    @SerializedName("EmailUsername")
    @Expose
    var emailUsername: String,

    @SerializedName("token.timeout")
    @Expose
    var tokenTimeout: String,

    @SerializedName("RC_APPROVED_EMAIL_SUBJECT")
    @Expose
    var rCAPPROVEDEMAILSUBJECT: String,

    @SerializedName("assetdepreciation.master")
    @Expose
    var assetdepreciationMaster: String,

    @SerializedName("approve.right")
    @Expose
    var approveRight: String,

    @SerializedName("SMSGatewayChannel")
    @Expose
    var sMSGatewayChannel: String,

    @SerializedName("EscalationEmailCronExp")
    @Expose
    var escalationEmailCronExp: String,

    @SerializedName("SC404")
    @Expose
    var sC404: String,

    @SerializedName("group.master")
    @Expose
    var groupMaster: String,

    @SerializedName("SC403")
    @Expose
    var sC403: String,

    @SerializedName("SC402")
    @Expose
    var sC402: String,

    @SerializedName("InstallationReportCityUploadPathRelative")
    @Expose
    var installationReportCityUploadPathRelative: String,

    @SerializedName("policeStation.master")
    @Expose
    var policeStationMaster: String,

    @SerializedName("SC401")
    @Expose
    var sC401: String,

    @SerializedName("orderBook")
    @Expose
    var orderBook: String,

    @SerializedName("consumer.jobs.package")
    @Expose
    var consumerJobsPackage: String,

    @SerializedName("rcRejectEmailSubject")
    @Expose
    var rcRejectEmailSubject: String,

    @SerializedName("RoleNotAssignedError")
    @Expose
    var roleNotAssignedError: String,

    @SerializedName("CAN_REJ_EMAIL_BODY")
    @Expose
    var cANREJEMAILBODY: String,

    @SerializedName("TicketActionHistory")
    @Expose
    var ticketActionHistory: String,

    @SerializedName("ImageUploadPath")
    @Expose
    var imageUploadPath: String,

    @SerializedName("DEACTIVE")
    @Expose
    var dEACTIVE: String,

    @SerializedName("SMSSenderID")
    @Expose
    var sMSSenderID: String,

    @SerializedName("FINANCEHEAD")
    @Expose
    var fINANCEHEAD: String,

    @SerializedName("AMENDMENT_TASK")
    @Expose
    var aMENDMENTTASK: String,

    @SerializedName("rcEmailBody")
    @Expose
    var rcEmailBody: String,

    @SerializedName("poEmailBody")
    @Expose
    var poEmailBody: String,

    @SerializedName("asset.master")
    @Expose
    var assetMaster: String,

    @SerializedName("EscalationEmailFlag")
    @Expose
    var escalationEmailFlag: String,

    @SerializedName("page.size")
    @Expose
    var pageSize: String,

    @SerializedName("EmailNotificationJob")
    @Expose
    var emailNotificationJob: String,

    @SerializedName("CronSMSBody")
    @Expose
    var cronSMSBody: String,

    @SerializedName("NEWPATH")
    @Expose
    var nEWPATH: String,

    @SerializedName("InstallationReportUploadPathRelative")
    @Expose
    var installationReportUploadPathRelative: String,

    @SerializedName("mobile.number.required.length")
    @Expose
    var mobileNumberRequiredLength: String,

    @SerializedName("service.master")
    @Expose
    var serviceMaster: String,

    @SerializedName("RC_APPROVED_EMAIL_BODY")
    @Expose
    var rCAPPROVEDEMAILBODY: String,

    @SerializedName("rcRejectEmailBody")
    @Expose
    var rcRejectEmailBody: String,

    @SerializedName("TYPEB_WORKFLOW_AMT")
    @Expose
    var tYPEBWORKFLOWAMT: String,

    @SerializedName("ImageUploadPathVirtual")
    @Expose
    var imageUploadPathVirtual: String,

    @SerializedName("eol.master")
    @Expose
    var eolMaster: String,

    @SerializedName("manufacturer.master")
    @Expose
    var manufacturerMaster: String,

    @SerializedName("TripDataCronExp")
    @Expose
    var tripDataCronExp: String,

    @SerializedName("BulkJobName")
    @Expose
    var bulkJobName: String,

    @SerializedName("driver.master")
    @Expose
    var driverMaster: String,

    @SerializedName("SMSNotificationKey")
    @Expose
    var sMSNotificationKey: String,

    @SerializedName("workflowUrl")
    @Expose
    var workflowUrl: String,

    @SerializedName("orderbook.task")
    @Expose
    var orderbookTask: String,

    @SerializedName("first_level")
    @Expose
    var firstLevel: String,

    @SerializedName("NoOfAttempts")
    @Expose
    var noOfAttempts: String,

    @SerializedName("TicketEmailSubject")
    @Expose
    var ticketEmailSubject: String,

    @SerializedName("EmailJobName")
    @Expose
    var emailJobName: String,

    @SerializedName("EmailAuthFlag")
    @Expose
    var emailAuthFlag: String,

    @SerializedName("rolename.required.validation")
    @Expose
    var rolenameRequiredValidation: String,

    @SerializedName("InstallationReportCityUploadPath")
    @Expose
    var installationReportCityUploadPath: String,

    @SerializedName("edit.right")
    @Expose
    var editRight: String,

    @SerializedName("ForgetEmailSubject")
    @Expose
    var forgetEmailSubject: String,

    @SerializedName("helpdesk")
    @Expose
    var helpdesk: String,

    @SerializedName("SMSBody")
    @Expose
    var sMSBody: String,

    @SerializedName("SMSPassword")
    @Expose
    var sMSPassword: String,

    @SerializedName("DEVSMSFailureCode")
    @Expose
    var dEVSMSFailureCode: String,

    @SerializedName("view.right")
    @Expose
    var viewRight: String,

    @SerializedName("workflowCount")
    @Expose
    var workflowCount: String,

    @SerializedName("AttachmentPath")
    @Expose
    var attachmentPath: String,

    @SerializedName("EmailNotificationKey")
    @Expose
    var emailNotificationKey: String,

    @SerializedName("hsn.master")
    @Expose
    var hsnMaster: String,

    @SerializedName("rateContractWorkflow")
    @Expose
    var rateContractWorkflow: String,

    @SerializedName("poEmailSubject")
    @Expose
    var poEmailSubject: String,

    @SerializedName("SMSJobName")
    @Expose
    var sMSJobName: String,

    @SerializedName("CronSMSBodyStart")
    @Expose
    var cronSMSBodyStart: String,

    @SerializedName("DEVSMSSuccessCode")
    @Expose
    var dEVSMSSuccessCode: String,

    @SerializedName("EmailSubject")
    @Expose
    var emailSubject: String,

    @SerializedName("COMPLETE")
    @Expose
    var cOMPLETE: String,

    @SerializedName("rolecode.required.validation")
    @Expose
    var rolecodeRequiredValidation: String,

    @SerializedName("category.master")
    @Expose
    var categoryMaster: String,

    @SerializedName("boq.master")
    @Expose
    var boqMaster: String
)