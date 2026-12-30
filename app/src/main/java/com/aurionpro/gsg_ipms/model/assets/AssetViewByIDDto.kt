package com.aurionpro.gsg_ipms.model.assets

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssetViewByIDDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<AssetViewByIDResultDto>,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int
)