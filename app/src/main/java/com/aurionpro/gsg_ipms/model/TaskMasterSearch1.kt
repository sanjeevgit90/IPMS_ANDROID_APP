package com.aurionpro.gsg_ipms.model

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class TaskMasterSearch1(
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
        var poId: Int?,

        @SerializedName("rcId")
        @Expose
        var rcId: Int,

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
        var purchaseOrderNo: String?,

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
        var organisationId: Int,

        @SerializedName("projectName")
        @Expose
        var projectName: String,

        @SerializedName("orgName")
        @Expose
        var orgName: String,

        @SerializedName("taskCount")
        @Expose
        var taskCount: Int,

        @SerializedName("grandTotal")
        @Expose
        var grandTotal: Double,

        @SerializedName("partyName")
        @Expose
        var partyName: String,

        @SerializedName("currency")
        @Expose
        var currency: String,

        @SerializedName("actionedBy")
        @Expose
        var actionedBy: String,

        @SerializedName("currencySymbol")
        @Expose
        var currencySymbol: String,

        @SerializedName("orderDate")
        @Expose
        var orderDate: Long
) : Serializable