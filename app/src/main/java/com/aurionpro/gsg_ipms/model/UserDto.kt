package com.aurionpro.gsg_ipms.model

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class UserDto (
    @SerializedName("role")
    @Expose
    var role: String,

    @SerializedName("profile")
    @Expose
    var profile: String,

    @SerializedName("employeeDetails")
    @Expose
    var employeeDetails: EmployeeDetails,

    @SerializedName("token")
    @Expose
    var token: String,

    @SerializedName("employeeCode")
    @Expose
    var employeeCode: String
)