package com.aurionpro.gsg_ipms.model.organisation

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class OrgDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<OrgResultDto>,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int
)