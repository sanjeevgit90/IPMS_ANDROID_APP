package com.aurionpro.gsg_ipms.model.classification

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class ClassificationsResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("project")
    @Expose
    var project: String,

    @SerializedName("value")
    @Expose
    var value: String,

    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

    @SerializedName("createdDate")
    @Expose
    var createdDate: String,

    @SerializedName("projectName")
    @Expose
    var projectName: String,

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

    @SerializedName("status")
    @Expose
    var status: Any
)