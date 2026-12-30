package com.aurionpro.gsg_ipms.model.assets

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssetLocationDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<AssetLocationResultDto>
)