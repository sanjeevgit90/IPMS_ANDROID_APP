package com.aurionpro.gsg_ipms.model.detartment

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class DepartmentListdto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("deptName")
    @Expose
    var deptName: String,

    @SerializedName("deptCode")
    @Expose
    var deptCode: String,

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

    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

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