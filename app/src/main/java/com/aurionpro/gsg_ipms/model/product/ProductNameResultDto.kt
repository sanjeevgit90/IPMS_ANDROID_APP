package com.aurionpro.gsg_ipms.model.product

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class ProductNameResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("productName")
    @Expose
    var productName: String,

    @SerializedName("serialNo")
    @Expose
    var serialNo: String,

    @SerializedName("barcode")
    @Expose
    var barcode: Any,

    @SerializedName("type")
    @Expose
    var type: String,

    @SerializedName("category")
    @Expose
    var category: String,

    @SerializedName("categoryName")
    @Expose
    var categoryName: String,

    @SerializedName("subCategory")
    @Expose
    var subCategory: String,

    @SerializedName("subCategoryName")
    @Expose
    var subCategoryName: String,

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

    @SerializedName("description")
    @Expose
    var description: String,

    @SerializedName("hsnCode")
    @Expose
    var hsnCode: String,

    @SerializedName("hsnCodeValue")
    @Expose
    var hsnCodeValue: String,

    @SerializedName("hsnDescription")
    @Expose
    var hsnDescription: Any,

    @SerializedName("baseUom")
    @Expose
    var baseUom: String,

    @SerializedName("isHazardous")
    @Expose
    var isHazardous: Any,

    @SerializedName("hazardousGoodType")
    @Expose
    var hazardousGoodType: Any,

    @SerializedName("status")
    @Expose
    var status: String,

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
    var pageSize: Int
)