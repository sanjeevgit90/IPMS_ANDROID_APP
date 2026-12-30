package com.aurionpro.gsg_ipms.ui.asset_management.data.reponse


import com.google.gson.annotations.SerializedName

data class AssetUpdateResponse(
    @SerializedName("assetname")
    val assetname: String?,
    @SerializedName("assetstatus")
    val assetstatus: String?,
    @SerializedName("assettag")
    val assettag: String?,
    @SerializedName("createdBy")
    val createdBy: Any?,
    @SerializedName("createdDate")
    val createdDate: Any?,
    @SerializedName("deliverychallanno")
    val deliverychallanno: String?,
    @SerializedName("depreciation")
    val depreciation: String?,
    @SerializedName("entityId")
    val entityId: Int?,
    @SerializedName("eol")
    val eol: String?,
    @SerializedName("isDeleted")
    val isDeleted: Boolean?,
    @SerializedName("location")
    val location: String?,
    @SerializedName("notes")
    val notes: String?,
    @SerializedName("orderno")
    val orderno: String?,
    @SerializedName("organizationId")
    val organizationId: Any?,
    @SerializedName("productid")
    val productid: Int?,
    @SerializedName("projectname")
    val projectname: Int?,
    @SerializedName("purchasedate")
    val purchasedate: Long?,
    @SerializedName("serialno")
    val serialno: String?,
    @SerializedName("updatedBy")
    val updatedBy: String?,
    @SerializedName("updatedDate")
    val updatedDate: Long?,
    @SerializedName("vendorname")
    val vendorname: Int?,
    @SerializedName("warrantytilldate")
    val warrantytilldate: Long?
)