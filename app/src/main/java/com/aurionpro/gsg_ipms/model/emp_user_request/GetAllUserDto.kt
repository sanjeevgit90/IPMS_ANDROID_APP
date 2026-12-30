package com.aurionpro.gsg_ipms.model.emp_user_request

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class GetAllUserDto (
    @SerializedName("username")
    @Expose
    var username: String,

    @SerializedName("password")
    @Expose
    var password: String,

    @SerializedName("enabled")
    @Expose
    var enabled: Boolean,

    @SerializedName("active")
    @Expose
    var active: Boolean,

    @SerializedName("accountLocked")
    @Expose
    var accountLocked: Boolean,

    @SerializedName("accountExpired")
    @Expose
    var accountExpired: Boolean,

    @SerializedName("credentialExpired")
    @Expose
    var credentialExpired: Boolean
)