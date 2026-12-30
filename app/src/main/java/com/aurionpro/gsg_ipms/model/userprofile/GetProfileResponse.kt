package com.aurionpro.gsg_ipms.model.userprofile

import com.aurionpro.gsg_ipms.model.emp_user_request.Manager
import com.aurionpro.gsg_ipms.model.emp_user_request.Organization
import com.aurionpro.gsg_ipms.model.emp_user_request.Role
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class GetProfileResponse(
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
        var mobileNumber: String,

        @SerializedName("dob")
        @Expose
        var dob: Long?,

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
        var address: String,

        @SerializedName("district")
        @Expose
        var district: String,

        @SerializedName("state")
        @Expose
        var state: String?,

        @SerializedName("country")
        @Expose
        var country: String,

        @SerializedName("mobileAppKey")
        @Expose
        var mobileAppKey: String,

        @SerializedName("emergencyContactPerson")
        @Expose
        var emergencyContactPerson: String,

        @SerializedName("emergencyContactMobile")
        @Expose
        var emergencyContactMobile: String,

        @SerializedName("department")
        @Expose
        var department: String,

        @SerializedName("doj")
        @Expose
        var doj: Long?,

        @SerializedName("roles")
        @Expose
        var roles: List<Role>,

        @SerializedName("organizations")
        @Expose
        var organizations: List<Organization>,

        @SerializedName("manager")
        @Expose
        var manager: Manager?,

        @SerializedName("isConfirmed")
        @Expose
        var confirmed: Boolean,

        @SerializedName("bloodGroup")
        @Expose
        var bloodGroup: String,

        @SerializedName("isDeleted")
        @Expose
        var deleted: Boolean,

        @SerializedName("profileImage")
        @Expose
        var profileImage: String,

        @SerializedName("officelocation")
        @Expose
        var officelocation: String,

        @SerializedName("blocked")
        @Expose
        var isBlocked: Boolean = false,

        @SerializedName("mappeddistrict")
        @Expose
        var mappeddistrict: List<Mappeddistrict>
) : Serializable {
    constructor() : this(0, 0, "", "", "", 0, "", "", "", "", "", 0, "", "", "", "", "", "", "", "", "", "", "", 0, emptyList(), emptyList(), null, false, "", false, "", "", false, emptyList())
}