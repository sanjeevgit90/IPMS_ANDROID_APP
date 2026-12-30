package com.aurionpro.gsg_ipms.model.prs

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PRSViewDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("messages")
    @Expose
    var messages: String,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<PRSViewResultDto>
)