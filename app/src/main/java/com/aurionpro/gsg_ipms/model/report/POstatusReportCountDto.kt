package com.aurionpro.gsg_ipms.model.report

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class POstatusReportCountDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("messages")
    @Expose
    var messages: Any,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<PostatusReportCountResultDto>
)