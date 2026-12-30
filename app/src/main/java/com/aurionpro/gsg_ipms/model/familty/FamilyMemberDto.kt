package com.aurionpro.gsg_ipms.model.familty

import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class FamilyMemberDto (
    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Int,

    @SerializedName("deleted")
    @Expose
    var deleted: Boolean,

    @SerializedName("dob")
    @Expose
    var dob: Int,

    @SerializedName("entityId")
    @Expose
    var entityId: Int,

    @SerializedName("memberContact")
    @Expose
    var memberContact: String,

    @SerializedName("memberName")
    @Expose
    var memberName: String,

    @SerializedName("organizationId")
    @Expose
    var organizationId: Int,

    @SerializedName("relationship")
    @Expose
    var relationship: String,

    @SerializedName("updatedBy")
    @Expose
    var updatedBy: String,

    @SerializedName("updatedDate")
    @Expose
    var updatedDate: Int,

    @SerializedName("userprofile")
    @Expose
    var userprofile: GetProfileResponse
)