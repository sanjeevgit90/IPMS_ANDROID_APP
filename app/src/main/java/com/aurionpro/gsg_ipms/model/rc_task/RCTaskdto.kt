package com.aurionpro.gsg_ipms.model.rc_task

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class RCTaskdto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<RCTaskResultDto>
)