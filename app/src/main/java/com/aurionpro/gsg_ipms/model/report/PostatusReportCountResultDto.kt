package com.aurionpro.gsg_ipms.model.report

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PostatusReportCountResultDto(
        @SerializedName("approvalStatus")
        @Expose
        var approvalStatus: String,

        @SerializedName("approvalStatusCount")
        @Expose
        var approvalStatusCount: Int,
)