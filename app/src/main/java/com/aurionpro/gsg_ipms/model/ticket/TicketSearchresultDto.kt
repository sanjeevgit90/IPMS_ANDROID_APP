package com.aurionpro.gsg_ipms.model.ticket

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TicketSearchresultDto (
    @SerializedName("entityId")
    @Expose
    var entityId: Int,

    @SerializedName("ticketClosedTime")
    @Expose
    var ticketClosedTime: Long,

    @SerializedName("category")
    @Expose
    var category: String,

    @SerializedName("classifications")
    @Expose
    var classifications: String,

    @SerializedName("dueDate")
    @Expose
    var dueDate: Long,

    @SerializedName("email")
    @Expose
    var email: String,

    @SerializedName("channel")
    @Expose
    var channel: String,

    @SerializedName("phone")
    @Expose
    var phone: String,

    @SerializedName("priority")
    @Expose
    var priority: String,

    @SerializedName("resolution")
    @Expose
    var resolution: String,

    @SerializedName("ticketStatus")
    @Expose
    var ticketStatus: String,

    @SerializedName("subCategory")
    @Expose
    var subCategory: String,

    @SerializedName("ticketTitle")
    @Expose
    var ticketTitle: String,

    @SerializedName("toAddress")
    @Expose
    var toAddress: Any,

    @SerializedName("accountName")
    @Expose
    var accountName: Int,

    @SerializedName("description")
    @Expose
    var description: String,

    @SerializedName("assetName")
    @Expose
    var assetName: String,

    @SerializedName("contactName")
    @Expose
    var contactName: String,

    @SerializedName("ticketOwner")
    @Expose
    var ticketOwner: Int,

    @SerializedName("ticketType")
    @Expose
    var ticketType: String,

    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Long,

    @SerializedName("updatedBy")
    @Expose
    var updatedBy: String,

    @SerializedName("updatedDate")
    @Expose
    var updatedDate: Long,

    @SerializedName("resolutionDate")
    @Expose
    var resolutionDate: Long,

    @SerializedName("assignTo")
    @Expose
    var assignTo: Int,

    @SerializedName("assetId")
    @Expose
    var assetId: Int,

    @SerializedName("ticketOwnerName")
    @Expose
    var ticketOwnerName: String,

    @SerializedName("ticketOwnerEmail")
    @Expose
    var ticketOwnerEmail: String,

    @SerializedName("ticketNo")
    @Expose
    var ticketNo: String,

    @SerializedName("assignName")
    @Expose
    var assignName: String,

    @SerializedName("assignmail")
    @Expose
    var assignmail: String,

    @SerializedName("projectName")
    @Expose
    var projectName: String,

    @SerializedName("flag")
    @Expose
    var flag: Boolean,

    @SerializedName("district")
    @Expose
    var district: String,

    @SerializedName("location")
    @Expose
    var location: String,

    @SerializedName("attachment")
    @Expose
    var attachment: String,

    @SerializedName("vehiclesUsed")
    @Expose
    var vehiclesUsed: String,

    @SerializedName("assetTag")
    @Expose
    var assetTag: String,

    @SerializedName("otherproblemdescription")
    @Expose
    var otherproblemdescription: String,

    @SerializedName("department")
    @Expose
    var department: String,

    @SerializedName("ticketCategory")
    @Expose
    var ticketCategory: String,

    @SerializedName("ticketSubcategory")
    @Expose
    var ticketSubcategory: String,

    @SerializedName("totalCloserTime")
    @Expose
    var totalCloserTime: String,

    @SerializedName("productName")
    @Expose
    var productName: String,

    @SerializedName("productModel")
    @Expose
    var productModel: String,

    @SerializedName("serialNo")
    @Expose
    var serialNo: String,

    @SerializedName("violationTime")
    @Expose
    var violationTime: String,

    @SerializedName("vendorName")
    @Expose
    var vendorName: String?,

    @SerializedName("vendor")
    @Expose
    var vendor: String,

    @SerializedName("vendoremail")
    @Expose
    var vendoremail: String,

    @SerializedName("ccEmailDl")
    @Expose
    var ccEmailDl: Any,

    @SerializedName("dailyEmailDl")
    @Expose
    var dailyEmailDl: String,

    @SerializedName("emailFormat")
    @Expose
    var emailFormat: String,

    @SerializedName("escalatedOn")
    @Expose
    var escalatedOn: Int,

    @SerializedName("escalatedTo")
    @Expose
    var escalatedTo: String,

    @SerializedName("state")
    @Expose
    var state: String
)