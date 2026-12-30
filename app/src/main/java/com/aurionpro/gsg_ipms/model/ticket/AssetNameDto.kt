package com.aurionpro.gsg_ipms.model.ticket

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssetNameDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<AssetNameResultDto>,

    @SerializedName("SearchCount")
    @Expose
    var searchCount: Int
)