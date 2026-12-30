package com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.response

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PendingPaymentReportResultDto (
        @SerializedName("amount")
        val amount: Double,
        @SerializedName("cashBackReceived")
        val cashBackReceived: Double,
        @SerializedName("createdBy")
        val createdBy: Any,
        @SerializedName("createdDate")
        val createdDate: Long,
        @SerializedName("ddBank")
        val ddBank: Any,
        @SerializedName("ddNumber")
        val ddNumber: Any,
        @SerializedName("entityId")
        val entityId: Int,
        @SerializedName("interestPaid")
        val interestPaid: Double,
        @SerializedName("invoiceDate")
        val invoiceDate: Any,
        @SerializedName("invoiceNumber")
        val invoiceNumber: Any,
        @SerializedName("isDeleted")
        val isDeleted: Boolean,
        @SerializedName("month")
        val month: Any,
        @SerializedName("organizationId")
        val organizationId: Int,
        @SerializedName("partyId")
        val partyId: Int,
        @SerializedName("partyName")
        val partyName: String,
        @SerializedName("paymentDate")
        val paymentDate: Any,
        @SerializedName("paymentMode")
        val paymentMode: String,
        @SerializedName("poNumber")
        val poNumber: String,
        @SerializedName("projectId")
        val projectId: Int,
        @SerializedName("projectName")
        val projectName: String,
        @SerializedName("purchaseOrderNo")
        val purchaseOrderNo: Int,
        @SerializedName("scheduleDate")
        val scheduleDate: Long,
        @SerializedName("toDate")
        val toDate: Any,
        @SerializedName("updatedBy")
        val updatedBy: Any,
        @SerializedName("updatedDate")
        val updatedDate: Any,
        @SerializedName("year")
        val year: Any
)