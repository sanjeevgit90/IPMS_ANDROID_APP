package com.aurionpro.gsg_ipms.model.report

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AllcityResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("cityName")
    @Expose
    var cityName: String,

    @SerializedName("cityCode")
    @Expose
    var cityCode: String,

    @SerializedName("district")
    @Expose
    var district: String,

    @SerializedName("status")
    @Expose
    var status: String,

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

    @SerializedName("stateId")
    @Expose
    var stateId: String,

    @SerializedName("districtName")
    @Expose
    var districtName: String,

    @SerializedName("stateName")
    @Expose
    var stateName: String,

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
    var lastUpdatedBy: Any
)