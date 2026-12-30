package com.aurionpro.gsg_ipms.model.userprofile

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class UserListDto (
    @SerializedName("entityId")
    @Expose
    var entityId: Int,

    @SerializedName("isDeleted")
    @Expose
    var isDeleted: Boolean,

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
    var mobileNumber: String,

    @SerializedName("dob")
    @Expose
    var dob: Int,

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

    @SerializedName("isConfirmed")
    @Expose
    var isConfirmed: Boolean,

    @SerializedName("profileImage")
    @Expose
    var profileImage: Any,

    @SerializedName("fullName")
    @Expose
    var fullName: String,

    @SerializedName("officelocation")
    @Expose
    var officelocation: Any,

    @SerializedName("blocked")
    @Expose
    var blocked: Boolean,

    @SerializedName("bloodGroup")
    @Expose
    var bloodGroup: Any
)