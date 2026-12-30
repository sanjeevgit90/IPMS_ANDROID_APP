package com.aurionpro.gsg_ipms.model

import com.aurionpro.gsg_ipms.model.prs.PRSAttachment
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PRSViewResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("prsNo")
    @Expose
    var prsNo: String,

    @SerializedName("prsDate")
    @Expose
    var prsDate: String,

    @SerializedName("purchaseOrderNo")
    @Expose
    var purchaseOrderNo: String,

    @SerializedName("issueChequeTo")
    @Expose
    var issueChequeTo: String,

    @SerializedName("invoiceNo")
    @Expose
    var invoiceNo: String,

    @SerializedName("invoiceDate")
    @Expose
    var invoiceDate: String,

    @SerializedName("invoiceAmount")
    @Expose
    var invoiceAmount: Double,

    @SerializedName("paymentDueDate")
    @Expose
    var paymentDueDate: String,

    @SerializedName("description")
    @Expose
    var description: String,

    @SerializedName("note")
    @Expose
    var note: String,

    @SerializedName("department")
    @Expose
    var department: String,

    @SerializedName("projectName")
    @Expose
    var projectName: String,

    @SerializedName("location")
    @Expose
    var location: String,

    @SerializedName("requestedBy")
    @Expose
    var requestedBy: String,

    @SerializedName("approvedBy")
    @Expose
    var approvedBy: String,

    @SerializedName("signature")
    @Expose
    var signature: String,

    @SerializedName("checklist")
    @Expose
    var checklist: String,

    @SerializedName("quotation")
    @Expose
    var quotation: String,

    @SerializedName("poCopy")
    @Expose
    var poCopy: String,

    @SerializedName("checkedInvoiceCopy")
    @Expose
    var checkedInvoiceCopy: String,

    @SerializedName("approval")
    @Expose
    var approval: String,

    @SerializedName("supportingDocuments")
    @Expose
    var supportingDocuments: String,

    @SerializedName("prsApprovalStatus")
    @Expose
    var prsApprovalStatus: String,

    @SerializedName("remark")
    @Expose
    var remark: String,

    @SerializedName("invoiceFileUpload")
    @Expose
    var invoiceFileUpload: String,

    @SerializedName("invoiceFileName")
    @Expose
    var invoiceFileName: String,

    @SerializedName("updateFlag")
    @Expose
    var updateFlag: Boolean,

    @SerializedName("purchaseOrderNumber")
    @Expose
    var purchaseOrderNumber: String,

    @SerializedName("project")
    @Expose
    var project: String,

    @SerializedName("partyName")
    @Expose
    var partyName: String,

    @SerializedName("approvalStatus")
    @Expose
    var approvalStatus: String,

    @SerializedName("columnName")
    @Expose
    var columnName: String,

    @SerializedName("sortingOrder")
    @Expose
    var sortingOrder: String,

    @SerializedName("pageNumber")
    @Expose
    var pageNumber: Int,

    @SerializedName("pageSize")
    @Expose
    var pageSize: Int,

    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

    @SerializedName("createdDate")
    @Expose
    var createdDate: String,

    @SerializedName("lastUpdated")
    @Expose
    var lastUpdated: String,

    @SerializedName("lastUpdatedBy")
    @Expose
    var lastUpdatedBy: String,

    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("fromDate")
    @Expose
    var fromDate: String,

    @SerializedName("toDate")
    @Expose
    var toDate: String,

    @SerializedName("attachments")
    @Expose
    var attachments: List<PRSAttachment>,

    @SerializedName("attachList")
    @Expose
    var attachList: String
)