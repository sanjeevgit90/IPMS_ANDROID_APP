package com.aurionpro.gsg_ipms.model.ticket

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssetNameResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("assetTag")
    @Expose
    var assetTag: Any,

    @SerializedName("assetName")
    @Expose
    var assetName: String,

    @SerializedName("serialNo")
    @Expose
    var serialNo: Any,

    @SerializedName("type")
    @Expose
    var type: Any,

    @SerializedName("category")
    @Expose
    var category: Any,

    @SerializedName("subCategory")
    @Expose
    var subCategory: Any,

    @SerializedName("city")
    @Expose
    var city: Any,

    @SerializedName("policeStation")
    @Expose
    var policeStation: Any,

    @SerializedName("location")
    @Expose
    var location: Any,

    @SerializedName("location1")
    @Expose
    var location1: Any,

    @SerializedName("status")
    @Expose
    var status: Any,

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
    var warrantyTillDate: Any,

    @SerializedName("orderNo")
    @Expose
    var orderNo: Any,

    @SerializedName("deliveryChallanNo")
    @Expose
    var deliveryChallanNo: Any,

    @SerializedName("depreciation")
    @Expose
    var depreciation: Any,

    @SerializedName("eol")
    @Expose
    var eol: Any,

    @SerializedName("notes")
    @Expose
    var notes: Any,

    @SerializedName("assetStatus")
    @Expose
    var assetStatus: Any,

    @SerializedName("productName")
    @Expose
    var productName: Any,

    @SerializedName("purchaseDate")
    @Expose
    var purchaseDate: Any,

    @SerializedName("accountName")
    @Expose
    var accountName: Any,

    @SerializedName("vendorName")
    @Expose
    var vendorName: Any,

    @SerializedName("createdBy")
    @Expose
    var createdBy: Any,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Any,

    @SerializedName("lastUpdated")
    @Expose
    var lastUpdated: Any,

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
    var consumerState: Any,

    @SerializedName("stateName")
    @Expose
    var stateName: Any,

    @SerializedName("consumerDistrict")
    @Expose
    var consumerDistrict: Any,

    @SerializedName("districtName")
    @Expose
    var districtName: Any,

    @SerializedName("assetId")
    @Expose
    var assetId: Any,

    @SerializedName("operation")
    @Expose
    var operation: Any,

    @SerializedName("categoryName")
    @Expose
    var categoryName: Any,

    @SerializedName("subCategoryName")
    @Expose
    var subCategoryName: Any,

    @SerializedName("product")
    @Expose
    var product: Any,

    @SerializedName("account")
    @Expose
    var account: Any,

    @SerializedName("vendor")
    @Expose
    var vendor: Any,

    @SerializedName("cityName")
    @Expose
    var cityName: Any,

    @SerializedName("locationName")
    @Expose
    var locationName: Any,

    @SerializedName("policeStationName")
    @Expose
    var policeStationName: Any,

    @SerializedName("depreciationName")
    @Expose
    var depreciationName: Any,

    @SerializedName("eolName")
    @Expose
    var eolName: Any,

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