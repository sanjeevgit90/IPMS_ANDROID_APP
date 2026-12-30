package com.aurionpro.gsg_ipms.model.ticket

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TicketTaskByIdDto (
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

    @SerializedName("organizationId")
    @Expose
    var organizationId: Int,

    @SerializedName("isDeleted")
    @Expose
    var isDeleted: Boolean,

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

    @SerializedName("ticketNo")
    @Expose
    var ticketNo: String,

    @SerializedName("ticketId")
    @Expose
    var ticketId: Int,

    @SerializedName("latitude")
    @Expose
    var latitude: Double,

    @SerializedName("longitude")
    @Expose
    var longitude: Double,

    @SerializedName("escalatedOn")
    @Expose
    var escalatedOn: Long,

    @SerializedName("escalatedTo")
    @Expose
    var escalatedTo: String,

    @SerializedName("vendorname")
    @Expose
    var vendorname: Int,

    @SerializedName("captureImg")
    @Expose
    var captureImg: String
)