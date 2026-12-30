package com.aurionpro.gsg_ipms.model

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class UserProfileDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("firstName")
    @Expose
    var firstName: String,

    @SerializedName("lastName")
    @Expose
    var lastName: String,

    @SerializedName("gender")
    @Expose
    var gender: String,

    @SerializedName("phoneNo")
    @Expose
    var phoneNo: Long,

    @SerializedName("occupation")
    @Expose
    var occupation: String,

    @SerializedName("userRole")
    @Expose
    var userRole: String,

    @SerializedName("email")
    @Expose
    var email: String,

    @SerializedName("dateOfBirth")
    @Expose
    var dateOfBirth: String,

    @SerializedName("attachment")
    @Expose
    var attachment: String,

    @SerializedName("address")
    @Expose
    var address: String,

    @SerializedName("district")
    @Expose
    var district: String,

    @SerializedName("state")
    @Expose
    var state: String,

    @SerializedName("country")
    @Expose
    var country: String,

    @SerializedName("createdDate")
    @Expose
    var createdDate: String,

    @SerializedName("lastUpdatedBy")
    @Expose
    var lastUpdatedBy: String,

    @SerializedName("lastUpdated")
    @Expose
    var lastUpdated: String,

    @SerializedName("loginId")
    @Expose
    var loginId: String,

    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

    @SerializedName("employeeNo")
    @Expose
    var employeeNo: Int,

    @SerializedName("mobileAppKey")
    @Expose
    var mobileAppKey: String,

    @SerializedName("userLocation")
    @Expose
    var userLocation: String
)