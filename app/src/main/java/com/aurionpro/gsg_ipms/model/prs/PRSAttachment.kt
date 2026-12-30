package com.aurionpro.gsg_ipms.model.prs

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PRSAttachment (
    @SerializedName("name")
    @Expose
    var name: String,

    @SerializedName("base64data")
    @Expose
    var base64data: Any,

    @SerializedName("src")
    @Expose
    var src: String
)