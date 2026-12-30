package com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.response


import com.google.gson.annotations.SerializedName

data class Pageable(
        @SerializedName("offset")
    val offset: Int,
        @SerializedName("pageNumber")
    val pageNumber: Int,
        @SerializedName("pageSize")
    val pageSize: Int,
        @SerializedName("paged")
    val paged: Boolean,
        @SerializedName("sort")
    val sort: Sort,
        @SerializedName("unpaged")
    val unpaged: Boolean
)