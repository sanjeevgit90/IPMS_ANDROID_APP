package com.aurionpro.gsg_ipms.model.viewpo

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Attachment (
    @SerializedName("name")
    @Expose
    var name: String,

    @SerializedName("base64data")
    @Expose
    var base64data: String,

    @SerializedName("src")
    @Expose
    var src: String
)