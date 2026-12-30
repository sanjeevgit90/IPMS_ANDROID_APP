package com.aurionpro.gsg_ipms.model.product

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class CategoryResultDto (
    //category and sub category are same fields
    @SerializedName("categoryName")
    @Expose
    var categoryName: String,

    @SerializedName("categoryType")
    @Expose
    var categoryType: Any,

    @SerializedName("type")
    @Expose
    var type: String,

    @SerializedName("category")
    @Expose
    var category: Any,

    @SerializedName("categoryStatus")
    @Expose
    var categoryStatus: Any,

    @SerializedName("parentCategoryId")
    @Expose
    var parentCategoryId: Any,

    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("pageSize")
    @Expose
    var pageSize: Int,

    @SerializedName("pageNumber")
    @Expose
    var pageNumber: Int,

    @SerializedName("sortingOrder")
    @Expose
    var sortingOrder: Any,

    @SerializedName("columnName")
    @Expose
    var columnName: Any,

    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("categoryForLevel")
    @Expose
    var categoryForLevel: Any,

    @SerializedName("parentCategoryName")
    @Expose
    var parentCategoryName: Any
)