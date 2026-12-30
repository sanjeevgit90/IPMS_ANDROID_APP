package com.aurionpro.gsg_ipms.model.emp_user_request

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class EmpUserRequestDto (
    @SerializedName("firstName")
    @Expose
    var firstName: String,

    @SerializedName("lastName")
    @Expose
    var lastName: String,

    @SerializedName("password")
    @Expose
    var password: String,

    @SerializedName("mobileNumber")
    @Expose
    var mobileNumber: String,

    @SerializedName("gender")
    @Expose
    var gender: String,

    @SerializedName("bloodGroup")
    @Expose
    var bloodGroup: String,

    @SerializedName("dob")
    @Expose
    var dob: Long,

    @SerializedName("emailId")
    @Expose
    var emailId: String,

    @SerializedName("emergencyContactMobile")
    @Expose
    var emergencyContactMobile: String,

    @SerializedName("emergencyContactPerson")
    @Expose
    var emergencyContactPerson: String,

    @SerializedName("address")
    @Expose
    var address: String,

    @SerializedName("state")
    @Expose
    var state: String,

    @SerializedName("district")
    @Expose
    var district: String,

    @SerializedName("country")
    @Expose
    var country: String,

    @SerializedName("userName")
    @Expose
    var userName: String,

    @SerializedName("confirmed")
    @Expose
    var confirmed: Boolean,

    @SerializedName("department")
    @Expose
    var department: String,

    @SerializedName("designation")
    @Expose
    var designation: String,

    @SerializedName("doj")
    @Expose
    var doj: Long,

    @SerializedName("employeeCode")
    @Expose
    var employeeCode: String,

    @SerializedName("manager")
    @Expose
    var manager: Manager,

    @SerializedName("organizations")
    @Expose
    var organizations: List<Organization>,

    @SerializedName("roles")
    @Expose
    var roles: List<Role>
)