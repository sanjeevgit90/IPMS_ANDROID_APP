package com.aurionpro.gsg_ipms.model.user

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class DashboardResultDto (
    @SerializedName("approvalLevel")
    @Expose
    var approvalLevel: String,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int
)