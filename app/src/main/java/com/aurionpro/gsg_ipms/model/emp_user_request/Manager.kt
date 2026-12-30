package com.aurionpro.gsg_ipms.model.emp_user_request

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Manager (
    @SerializedName("entityId")
    @Expose
    var entityId: Long,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Any,

    @SerializedName("createdBy")
    @Expose
    var createdBy: Any,

    @SerializedName("updatedDate")
    @Expose
    var updatedDate: Any,

    @SerializedName("updatedBy")
    @Expose
    var updatedBy: Any,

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
    var dob: Any,

    @SerializedName("gender")
    @Expose
    var gender: String,

    @SerializedName("employeeCode")
    @Expose
    var employeeCode: Any,

    @SerializedName("designation")
    @Expose
    var designation: Any,

    @SerializedName("address")
    @Expose
    var address: Any,

    @SerializedName("district")
    @Expose
    var district: Any,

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
    var department: Any,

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