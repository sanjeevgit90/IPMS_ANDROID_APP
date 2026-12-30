package com.aurionpro.gsg_ipms.model.report

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssetByLocationResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("assetTag")
    @Expose
    var assetTag: String,

    @SerializedName("assetName")
    @Expose
    var assetName: String,

    @SerializedName("serialNo")
    @Expose
    var serialNo: String,

    @SerializedName("type")
    @Expose
    var type: Any,

    @SerializedName("category")
    @Expose
    var category: String,

    @SerializedName("subCategory")
    @Expose
    var subCategory: String,

    @SerializedName("city")
    @Expose
    var city: String,

    @SerializedName("policeStation")
    @Expose
    var policeStation: String,

    @SerializedName("location")
    @Expose
    var location: String,

    @SerializedName("location1")
    @Expose
    var location1: Any,

    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("manufacturer")
    @Expose
    var manufacturer: Any,

    @SerializedName("manufacturerName")
    @Expose
    var manufacturerName: Any,

    @SerializedName("model")
    @Expose
    var model: Any,

    @SerializedName("modelName")
    @Expose
    var modelName: Any,

    @SerializedName("warrantyTillDate")
    @Expose
    var warrantyTillDate: String,

    @SerializedName("orderNo")
    @Expose
    var orderNo: String,

    @SerializedName("deliveryChallanNo")
    @Expose
    var deliveryChallanNo: String,

    @SerializedName("depreciation")
    @Expose
    var depreciation: String,

    @SerializedName("eol")
    @Expose
    var eol: String,

    @SerializedName("notes")
    @Expose
    var notes: Any,

    @SerializedName("assetStatus")
    @Expose
    var assetStatus: String,

    @SerializedName("productName")
    @Expose
    var productName: String,

    @SerializedName("purchaseDate")
    @Expose
    var purchaseDate: String,

    @SerializedName("accountName")
    @Expose
    var accountName: String,

    @SerializedName("vendorName")
    @Expose
    var vendorName: String,

    @SerializedName("createdBy")
    @Expose
    var createdBy: Any,

    @SerializedName("createdDate")
    @Expose
    var createdDate: String,

    @SerializedName("lastUpdated")
    @Expose
    var lastUpdated: String,

    @SerializedName("lastUpdatedBy")
    @Expose
    var lastUpdatedBy: Any,

    @SerializedName("columnName")
    @Expose
    var columnName: Any,

    @SerializedName("sortingOrder")
    @Expose
    var sortingOrder: Any,

    @SerializedName("pageNumber")
    @Expose
    var pageNumber: Int,

    @SerializedName("pageSize")
    @Expose
    var pageSize: Int,

    @SerializedName("assetDistrict")
    @Expose
    var assetDistrict: Any,

    @SerializedName("assetState")
    @Expose
    var assetState: Any,

    @SerializedName("consumerState")
    @Expose
    var consumerState: String,

    @SerializedName("stateName")
    @Expose
    var stateName: String,

    @SerializedName("consumerDistrict")
    @Expose
    var consumerDistrict: String,

    @SerializedName("districtName")
    @Expose
    var districtName: String,

    @SerializedName("assetId")
    @Expose
    var assetId: Any,

    @SerializedName("operation")
    @Expose
    var operation: Any,

    @SerializedName("categoryName")
    @Expose
    var categoryName: String,

    @SerializedName("subCategoryName")
    @Expose
    var subCategoryName: String,

    @SerializedName("product")
    @Expose
    var product: String,

    @SerializedName("account")
    @Expose
    var account: String,

    @SerializedName("vendor")
    @Expose
    var vendor: String,

    @SerializedName("cityName")
    @Expose
    var cityName: String,

    @SerializedName("locationName")
    @Expose
    var locationName: String,

    @SerializedName("policeStationName")
    @Expose
    var policeStationName: String,

    @SerializedName("depreciationName")
    @Expose
    var depreciationName: String,

    @SerializedName("eolName")
    @Expose
    var eolName: String,

    @SerializedName("checkMark")
    @Expose
    var checkMark: Any,

    @SerializedName("stock")
    @Expose
    var stock: Any,

    @SerializedName("isAllSelected")
    @Expose
    var isAllSelected: Any
)