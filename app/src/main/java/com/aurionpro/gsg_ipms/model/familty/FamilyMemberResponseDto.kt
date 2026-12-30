package com.aurionpro.gsg_ipms.model.familty

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class FamilyMemberResponseDto (
    @SerializedName("entityId")
    @Expose
    var entityId: Int,

    @SerializedName("memberName")
    @Expose
    var memberName: String,

    @SerializedName("relationship")
    @Expose
    var relationship: String,

    @SerializedName("dob")
    @Expose
    var dob: Long,

    @SerializedName("memberContact")
    @Expose
    var memberContact: String,

    @SerializedName("userprofile")
    @Expose
    var userprofile: Userprofile,

    @SerializedName("deleted")
    @Expose
    var deleted: Boolean
)