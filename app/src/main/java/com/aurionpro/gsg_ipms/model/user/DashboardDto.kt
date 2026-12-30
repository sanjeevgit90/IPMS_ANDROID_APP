package com.aurionpro.gsg_ipms.model.user

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class DashboardDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<DashboardResultDto>,

    @SerializedName("messages")
    @Expose
    var messages: Any
)