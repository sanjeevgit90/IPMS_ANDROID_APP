package com.aurionpro.gsg_ipms.model.assets

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssetLocationDetailsResultDto(
        @SerializedName("entityId")
        @Expose
        var entityId: Int,

        @SerializedName("organizationId")
        @Expose
        var organizationId: Int,

        @SerializedName("isdeleted")
        @Expose
        var isdeleted: Boolean,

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
        var notes: Any,

        @SerializedName("assetstatus")
        @Expose
        var assetstatus: String,

        @SerializedName("vendorname")
        @Expose
        var vendorname: String,

        @SerializedName("projectid")
        @Expose
        var projectid: Int,

        @SerializedName("projectname")
        @Expose
        var projectname: String,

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

        @SerializedName("productname")
        @Expose
        var productname: String,

        @SerializedName("locationid")
        @Expose
        var locationid: String,

        @SerializedName("policestation")
        @Expose
        var policestation: String,

        @SerializedName("city")
        @Expose
        var city: String,

        @SerializedName("district")
        @Expose
        var district: String,

        @SerializedName("state")
        @Expose
        var state: String,

        @SerializedName("manufacturer")
        @Expose
        var manufacturer: String,

        @SerializedName("model")
        @Expose
        var model: String)