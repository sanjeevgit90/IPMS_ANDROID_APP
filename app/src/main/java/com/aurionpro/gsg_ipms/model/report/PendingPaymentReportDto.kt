package com.aurionpro.gsg_ipms.model.report

import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.response.PendingPaymentReportResultDto
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PendingPaymentReportDto(
        @SerializedName("status")
        @Expose
        var status: String,

        @SerializedName("searchCount")
        @Expose
        var searchCount: Int,

        @SerializedName("searchResults")
        @Expose
        var searchResults: List<PendingPaymentReportResultDto>
)