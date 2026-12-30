package com.aurionpro.gsg_ipms.model.assets

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssetCountDto (
    @SerializedName("parent")
    @Expose
    var parent: String,

    @SerializedName("count")
    @Expose
    var count: Int,

    @SerializedName("child")
    @Expose
    var child: Any
)