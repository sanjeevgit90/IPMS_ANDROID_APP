package com.aurionpro.gsg_ipms.model.rc_task

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class RCTaskResultDto (
    @SerializedName("taskId")
    @Expose
    var taskId: String,

    @SerializedName("rcId")
    @Expose
    var rcId: String,

    @SerializedName("approvalLevel")
    @Expose
    var approvalLevel: String,

    @SerializedName("taskStatus")
    @Expose
    var taskStatus: String,

    @SerializedName("remark")
    @Expose
    var remark: String,

    @SerializedName("rateContractNo")
    @Expose
    var rateContractNo: String,

    @SerializedName("approvalStatus")
    @Expose
    var approvalStatus: String,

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
    var lastUpdatedBy: String,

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

    @SerializedName("profileId")
    @Expose
    var profileId: String,

    @SerializedName("uploadFile")
    @Expose
    var uploadFile: String,

    @SerializedName("uploadedFileName")
    @Expose
    var uploadedFileName: String,

    @SerializedName("uploadFlag")
    @Expose
    var uploadFlag: Boolean,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int,

    @SerializedName("workflowLevelName")
    @Expose
    var workflowLevelName: String,

    @SerializedName("supplierName")
    @Expose
    var supplierName: String,

    @SerializedName("accountName")
    @Expose
    var accountName: String
)