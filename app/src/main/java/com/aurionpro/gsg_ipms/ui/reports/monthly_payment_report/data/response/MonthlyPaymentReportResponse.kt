package com.aurionpro.gsg_ipms.ui.reports.monthly_payment_report.data.response

import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.response.PendingPaymentReportResultDto
import com.google.gson.annotations.SerializedName

data class MonthlyPaymentReportResponse(
    @SerializedName("content")
    val content: List<PendingPaymentReportResultDto>,
    @SerializedName("empty")
    val empty: Boolean,
    @SerializedName("first")
    val first: Boolean,
    @SerializedName("last")
    val last: Boolean,
    @SerializedName("number")
    val number: Int,
    @SerializedName("numberOfElements")
    val numberOfElements: Int,
    @SerializedName("pageable")
    val pageable: Pageable,
    @SerializedName("size")
    val size: Int,
    @SerializedName("sort")
    val sort: Sort,
    @SerializedName("totalElements")
    val totalElements: Int,
    @SerializedName("totalPages")
    val totalPages: Int
)