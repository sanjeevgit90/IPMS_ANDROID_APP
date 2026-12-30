package com.aurionpro.gsg_ipms.model

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class EmployeeDetails(
        @SerializedName("id")
        @Expose
        var id: String,

        @SerializedName("profileName")
        @Expose
        var profileName: String,

        @SerializedName("emailId")
        @Expose
        var emailId: String,

        @SerializedName("mobileNo")
        @Expose
        var mobileNo: Long,

        @SerializedName("dob")
        @Expose
        var dob: String,

        @SerializedName("gender")
        @Expose
        var gender: String,

        @SerializedName("loginId")
        @Expose
        var loginId: String,

        @SerializedName("userId")
        @Expose
        var userId: String,

        @SerializedName("employeeCode")
        @Expose
        var employeeCode: Long,

        @SerializedName("userRole")
        @Expose
        var userRole: String,

        @SerializedName("password")
        @Expose
        var password: String,

        @SerializedName("createdTime")
        @Expose
        var createdTime: String,

        @SerializedName("isExpire")
        @Expose
        var isExpire: Boolean,

        @SerializedName("isLocked")
        @Expose
        var isLocked: Boolean,

        @SerializedName("isFirstattempt")
        @Expose
        var isFirstattempt: Boolean,

        @SerializedName("lastLoggedinDatetime")
        @Expose
        var lastLoggedinDatetime: String,

        @SerializedName("lastPasswordResetDate")
        @Expose
        var lastPasswordResetDate: String,

        @SerializedName("expiryDate")
        @Expose
        var expiryDate: String,

        @SerializedName("identificationKey")
        @Expose
        var identificationKey: String,

        @SerializedName("attemptsCount")
        @Expose
        var attemptsCount: Int
) {
    constructor() : this("", "", "", 0, "", "", "", "", 0, "", "", "", false, false, false, "", "", "", "", 0)
}