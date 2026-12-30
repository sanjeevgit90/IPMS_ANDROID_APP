package com.aurionpro.gsg_ipms.model.po

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class POTaskCountDto (
    @SerializedName("approvalLevel")
    @Expose
    var approvalLevel: String,

    @SerializedName("count")
    @Expose
    var count: Int
)