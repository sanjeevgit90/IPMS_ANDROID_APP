package com.aurionpro.gsg_ipms.model.assets

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssetAuditResultDto(
        @SerializedName("entityId")
        @Expose
        var entityId: Int,

        @SerializedName("createdDate")
        @Expose
        var createdDate: Long,

        @SerializedName("createdBy")
        @Expose
        private var createdBy: String,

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
        var isDeleted: Boolean = false,

        @SerializedName("assettag")
        @Expose
        var assettag: String,

        @SerializedName("assetname")
        @Expose
        var assetname: String,

        @SerializedName("serialno")
        @Expose
        var serialno: String,

        @SerializedName("orderno")
        @Expose
        var orderno: String,

        @SerializedName("deliverychallanno")
        @Expose
        var deliverychallanno: String,

        @SerializedName("depreciation")
        @Expose
        var depreciation: String,

        @SerializedName("eol")
        @Expose
        var eol: String,

        @SerializedName("notes")
        @Expose
        var notes: String,

        @SerializedName("assetstatus")
        @Expose
        var assetstatus: String,

        @SerializedName("vendorname")
        @Expose
        var vendorname: String,

        @SerializedName("projectname")
        @Expose
        var projectname: Int,

        @SerializedName("purchasedate")
        @Expose
        var purchasedate: Long,

        @SerializedName("warrantytilldate")
        @Expose
        var warrantytilldate: Long,

        @SerializedName("location")
        @Expose
        var location: String,

        @SerializedName("productid")
        @Expose
        var productid: Int,

        @SerializedName("category")
        @Expose
        var category: String,

        @SerializedName("subcategory")
        @Expose
        var subcategory: String,

        @SerializedName("city")
        @Expose
        var city: String,

        @SerializedName("policestation")
        @Expose
        var policestation: String,

        @SerializedName("district")
        @Expose
        var district: String,

        @SerializedName("state")
        @Expose
        var state: String,

        @SerializedName("operation")
        @Expose
        var operation: String,

        @SerializedName("assetid")
        @Expose
        var assetid: Int,

        @SerializedName("project")
        @Expose
        var project: String,

        @SerializedName("vendor")
        @Expose
        var vendor: String,

        @SerializedName("product")
        @Expose
        var product: String
) {
    fun getCreatedBy(): Any? {
        return createdBy
    }

    fun setCreatedBy(createdBy: String) {
        this.createdBy = createdBy
    }
}