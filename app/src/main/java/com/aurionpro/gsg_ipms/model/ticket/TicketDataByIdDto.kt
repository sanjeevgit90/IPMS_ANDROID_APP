package com.aurionpro.gsg_ipms.model.ticket

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TicketDataByIdDto (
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
    var updatedDate: Any,

    @SerializedName("updatedBy")
    @Expose
    var updatedBy: Any,

    @SerializedName("organizationId")
    @Expose
    var organizationId: Int,

    @SerializedName("isDeleted")
    @Expose
    var isDeleted: Boolean,

    @SerializedName("ticketNo")
    @Expose
    var ticketNo: String,

    @SerializedName("state")
    @Expose
    var state: String,

    @SerializedName("district")
    @Expose
    var district: String,

    @SerializedName("location")
    @Expose
    var location: String,

    @SerializedName("category")
    @Expose
    var category: String,

    @SerializedName("classifications")
    @Expose
    var classifications: String,

    @SerializedName("email")
    @Expose
    var email: String,

    @SerializedName("channel")
    @Expose
    var channel: String,

    @SerializedName("phone")
    @Expose
    var phone: String,

    @SerializedName("ticketTitle")
    @Expose
    var ticketTitle: String,

    @SerializedName("accountName")
    @Expose
    var accountName: Int,

    @SerializedName("description")
    @Expose
    var description: String,

    @SerializedName("otherProblemDescription")
    @Expose
    var otherProblemDescription: Any,

    @SerializedName("assetid")
    @Expose
    var assetid: Int,

    @SerializedName("ticketOwner")
    @Expose
    var ticketOwner: Int,

    @SerializedName("ticketType")
    @Expose
    var ticketType: String,

    @SerializedName("contactName")
    @Expose
    var contactName: String,

    @SerializedName("resolutionDate")
    @Expose
    var resolutionDate: Long,

    @SerializedName("resolution")
    @Expose
    var resolution: String,

    @SerializedName("subCategory")
    @Expose
    var subCategory: Any,

    @SerializedName("vehiclesUsed")
    @Expose
    var vehiclesUsed: String,

    @SerializedName("department")
    @Expose
    var department: Any,

    @SerializedName("ticketCategory")
    @Expose
    var ticketCategory: String,

    @SerializedName("ticketSubcategory")
    @Expose
    var ticketSubcategory: String,

    @SerializedName("flag")
    @Expose
    var flag: Boolean,

    @SerializedName("dueDate")
    @Expose
    var dueDate: Long,

    @SerializedName("ticketClosedTime")
    @Expose
    var ticketClosedTime: Any,

    @SerializedName("attachment")
    @Expose
    var attachment: String,

    @SerializedName("ticketStatus")
    @Expose
    var ticketStatus: String,

    @SerializedName("toAddress")
    @Expose
    var toAddress: Any,

    @SerializedName("priority")
    @Expose
    var priority: String,

    @SerializedName("assignTo")
    @Expose
    var assignTo: Int,

    @SerializedName("assetName")
    @Expose
    var assetName: String
)