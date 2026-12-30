package com.aurionpro.gsg_ipms.model.report

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssetByLocationDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<AssetByLocationResultDto>,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int
)