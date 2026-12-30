package com.aurionpro.gsg_ipms.model.viewpo

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class WorkFlowHistoryDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<WorkFlowHistoryResultDto>,

    @SerializedName("messages")
    @Expose
    var messages: Any
)