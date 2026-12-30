package com.aurionpro.gsg_ipms.model.viewpo

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class VenderComparisionResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("purchaseOrderNo")
    @Expose
    var purchaseOrderNo: String,

    @SerializedName("customerName")
    @Expose
    var customerName: String,

    @SerializedName("amount")
    @Expose
    var amount: Double,

    @SerializedName("deliveryTime")
    @Expose
    var deliveryTime: String,

    @SerializedName("paymentTerms")
    @Expose
    var paymentTerms: String,

    @SerializedName("quality")
    @Expose
    var quality: String,

    @SerializedName("remarks")
    @Expose
    var remarks: String,

    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("columnName")
    @Expose
    var columnName: String,

    @SerializedName("sortingOrder")
    @Expose
    var sortingOrder: String,

    @SerializedName("pageNumber")
    @Expose
    var pageNumber: Int,

    @SerializedName("pageSize")
    @Expose
    var pageSize: Int,

    @SerializedName("createdDate")
    @Expose
    var createdDate: String,

    @SerializedName("lastUpdated")
    @Expose
    var lastUpdated: String,

    @SerializedName("lastUpdatedBy")
    @Expose
    var lastUpdatedBy: String
)