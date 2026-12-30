package com.aurionpro.gsg_ipms.model.menu

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class DashboardCountDto (
    @SerializedName("count")
    @Expose
    var count: Int,

    @SerializedName("approvalLevel")
    @Expose
    var approvalLevel: String
)