package com.aurionpro.gsg_ipms.model.prs

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PRSViewResultDto(
        @SerializedName("entityId")
        @Expose
        var entityId: Int,

        @SerializedName("prsNo")
        @Expose
        var prsNo: String,

        @SerializedName("prsDate")
        @Expose
        var prsDate: Long,

        @SerializedName("purchaseOrderNo")
        @Expose
        var purchaseOrderNo: Int,

        @SerializedName("issueChequeTo")
        @Expose
        var issueChequeTo: Int,

        @SerializedName("invoiceNo")
        @Expose
        var invoiceNo: String,

        @SerializedName("invoiceDate")
        @Expose
        var invoiceDate: Long,

        @SerializedName("invoiceAmount")
        @Expose
        var invoiceAmount: Double,

        @SerializedName("paymentDueDate")
        @Expose
        var paymentDueDate: Long,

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
        var projectName: Int,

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
        var quotation: Boolean,

        @SerializedName("poCopy")
        @Expose
        var poCopy: Boolean,

        @SerializedName("checkedInvoiceCopy")
        @Expose
        var checkedInvoiceCopy: Boolean,

        @SerializedName("approval")
        @Expose
        var approval: Boolean,

        @SerializedName("supportingDocuments")
        @Expose
        var supportingDocuments: Boolean,

        @SerializedName("invoiceFileUpload")
        @Expose
        var invoiceFileUpload: String,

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

        @SerializedName("totalWithoutTaxes")
        @Expose
        var totalWithoutTaxes: Double,

        @SerializedName("totalTaxes")
        @Expose
        var totalTaxes: Double,

        @SerializedName("grandTotal")
        @Expose
        var grandTotal: Double,

        @SerializedName("currency")
        @Expose
        var currency: String,

        @SerializedName("inrValue")
        @Expose
        var inrValue: Int,

        @SerializedName("poGrandTotalInr")
        @Expose
        var poGrandTotalInr: Double,

        @SerializedName("projectPin")
        @Expose
        var projectPin: String,

        @SerializedName("invoiceAmtInr")
        @Expose
        var invoiceAmtInr: Double,

        @SerializedName("grnId")
        @Expose
        var grnId: Int,

        @SerializedName("isUtilityPayment")
        @Expose
        var utilityPayment: Boolean,

        @SerializedName("office")
        @Expose
        var office: String,

        @SerializedName("billType")
        @Expose
        var billType: String,

        @SerializedName("billNo")
        @Expose
        var billNo: Int,

        @SerializedName("attachedBill")
        @Expose
        var attachedBill: String,

        @SerializedName("createdDate")
        @Expose
        var createdDate: Long,

        @SerializedName("createdBy")
        @Expose
        var createdBy: String,

        @SerializedName("updatedDate")
        @Expose
        var updatedDate: Long,

        @SerializedName("updatedBy")
        @Expose
        var updatedBy: String,

        @SerializedName("isDeleted")
        @Expose
        var isDeleted: Boolean,

        @SerializedName("organizationId")
        @Expose
        var organizationId: Int,

        @SerializedName("attachments")
        @Expose
        var attachments: List<String>
)