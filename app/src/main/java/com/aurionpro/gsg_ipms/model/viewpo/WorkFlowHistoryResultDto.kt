package com.aurionpro.gsg_ipms.model.viewpo

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class WorkFlowHistoryResultDto (
    @SerializedName("entityId")
    @Expose
    var entityId: Int,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Long,

    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

    @SerializedName("updatedDate")
    @Expose
    var updatedDate: Long,

    @SerializedName("updatedBy")
    @Expose
    var updatedBy: String,

    @SerializedName("isDeleted")
    @Expose
    var isDeleted: Boolean,

    @SerializedName("organizationId")
    @Expose
    var organizationId: Int,

    @SerializedName("poId")
    @Expose
    var poId: Int,

    @SerializedName("uploadFile")
    @Expose
    var uploadFile: String,

    @SerializedName("poRcFlag")
    @Expose
    var poRcFlag: String,

    @SerializedName("stageName")
    @Expose
    var stageName: String,

    @SerializedName("workflowName")
    @Expose
    var workflowName: String,

    @SerializedName("assignToRole")
    @Expose
    var assignToRole: String,

    @SerializedName("assignToUser")
    @Expose
    var assignToUser: String,

    @SerializedName("approvalStatus")
    @Expose
    var approvalStatus: String,

    @SerializedName("remark")
    @Expose
    var remark: String,

    @SerializedName("purchaseOrderNo")
    @Expose
    var purchaseOrderNo: String,

    @SerializedName("poApprovalStatus")
    @Expose
    var poApprovalStatus: String,

    @SerializedName("supplierName")
    @Expose
    var supplierName: Int,

    @SerializedName("accountName")
    @Expose
    var accountName: Int,

    @SerializedName("organisationId")
    @Expose
    var organisationId: Int
)