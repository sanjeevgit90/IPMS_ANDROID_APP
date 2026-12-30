package com.aurionpro.gsg_ipms.model.triplogin

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TripLogin (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("payLoad")
    @Expose
    var payLoad: LoginPayLoad,

    @SerializedName("err")
    @Expose
    var err: Err,
)