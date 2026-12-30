package com.aurionpro.gsg_ipms.ui.manage_user.data.request.adduser


import com.google.gson.annotations.SerializedName

data class AddUserRequest(
    @SerializedName("address")
    val address: String,
    @SerializedName("bloodGroup")
    val bloodGroup: String,
    @SerializedName("confirmed")
    val confirmed: Boolean,
    @SerializedName("country")
    val country: String,
    @SerializedName("department")
    val department: String,
    @SerializedName("designation")
    val designation: String,
    @SerializedName("district")
    val district: String,
    @SerializedName("dob")
    val dob: Long,
    @SerializedName("doj")
    val doj: Long,
    @SerializedName("emailId")
    val emailId: String,
    @SerializedName("emergencyContactMobile")
    val emergencyContactMobile: String,
    @SerializedName("emergencyContactPerson")
    val emergencyContactPerson: String,
    @SerializedName("employeeCode")
    val employeeCode: String,
    @SerializedName("firstName")
    val firstName: String,
    @SerializedName("gender")
    val gender: String,
    @SerializedName("lastName")
    val lastName: String,
    @SerializedName("mappeddistrict")
    val mappeddistrict: List<Mappeddistrict>,
    @SerializedName("mobileNumber")
    val mobileNumber: String,
    @SerializedName("organizations")
    val organizations: List<Organization>,
    @SerializedName("password")
    val password: String,
    @SerializedName("profileImage")
    var profileImage: String,
    @SerializedName("roles")
    val roles: List<Role>,
    @SerializedName("state")
    val state: String,
    @SerializedName("userName")
    val userName: String
)