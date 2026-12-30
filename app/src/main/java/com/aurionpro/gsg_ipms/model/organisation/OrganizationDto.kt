package com.aurionpro.gsg_ipms.model.organisation

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class OrganizationDto (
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
    var organizationId: Int,

    @SerializedName("isDeleted")
    @Expose
    var isDeleted: Boolean,

    @SerializedName("orgName")
    @Expose
    var orgName: String,

    @SerializedName("orgPan")
    @Expose
    var orgPan: String,

    @SerializedName("orgTan")
    @Expose
    var orgTan: String,

    @SerializedName("orgRegAddress")
    @Expose
    var orgRegAddress: String,

    @SerializedName("orgCountry")
    @Expose
    var orgCountry: String,

    @SerializedName("orgDirectors")
    @Expose
    var orgDirectors: String,

    @SerializedName("poHeadName")
    @Expose
    var poHeadName: String,

    @SerializedName("poHeadDesignation")
    @Expose
    var poHeadDesignation: String,

    @SerializedName("pushPo")
    @Expose
    var pushPo: String,

    @SerializedName("productFlag")
    @Expose
    var productFlag: Int
)