package com.aurionpro.gsg_ipms.model.familty

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Userprofile (
    @SerializedName("entityId")
    @Expose
    var entityId: Int,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Long,

    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

    @SerializedName("updatedDate")
    @Expose
    var updatedDate: Long,

    @SerializedName("updatedBy")
    @Expose
    var updatedBy: String,

    @SerializedName("organizationId")
    @Expose
    var organizationId: Long,

    @SerializedName("userName")
    @Expose
    var userName: String,

    @SerializedName("firstName")
    @Expose
    var firstName: String,

    @SerializedName("lastName")
    @Expose
    var lastName: String,

    @SerializedName("emailId")
    @Expose
    var emailId: String,

    @SerializedName("mobileNumber")
    @Expose
    var mobileNumber: Any,

    @SerializedName("dob")
    @Expose
    var dob: Long,

    @SerializedName("gender")
    @Expose
    var gender: String,

    @SerializedName("employeeCode")
    @Expose
    var employeeCode: String,

    @SerializedName("designation")
    @Expose
    var designation: String,

    @SerializedName("address")
    @Expose
    var address: Any,

    @SerializedName("district")
    @Expose
    var district: String,

    @SerializedName("state")
    @Expose
    var state: Any,

    @SerializedName("country")
    @Expose
    var country: Any,

    @SerializedName("mobileAppKey")
    @Expose
    var mobileAppKey: Any,

    @SerializedName("emergencyContactPerson")
    @Expose
    var emergencyContactPerson: Any,

    @SerializedName("emergencyContactMobile")
    @Expose
    var emergencyContactMobile: Any,

    @SerializedName("department")
    @Expose
    var department: String,

    @SerializedName("doj")
    @Expose
    var doj: Any,

    @SerializedName("confirmed")
    @Expose
    var confirmed: Boolean,

    @SerializedName("bloodGroup")
    @Expose
    var bloodGroup: Any,

    @SerializedName("deleted")
    @Expose
    var deleted: Boolean
)