package com.aurionpro.gsg_ipms.model.triplogin

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Err (
    @SerializedName("errorCode")
    @Expose
    var errorCode: String,

    @SerializedName("errorMessage")
    @Expose
    var errorMessage: String,
)