package com.aurionpro.gsg_ipms.model.ticket

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class ViewTicketByIdResultDto(
        @SerializedName("updatedDate")
        @Expose
        var updatedDate: Long,

        @SerializedName("ticketClosedTime")
        @Expose
        var ticketClosedTime: Long,

        @SerializedName("priority")
        @Expose
        var priority: String,

        @SerializedName("ticketOwnerName")
        @Expose
        var ticketOwnerName: String,

        @SerializedName("district")
        @Expose
        var district: String,

        @SerializedName("location")
        @Expose
        var location: String,

        @SerializedName("classifications")
        @Expose
        var classifications: String,

        @SerializedName("category")
        @Expose
        var category: String,

        @SerializedName("otherProblemDesc")
        @Expose
        var otherProblemDesc: Any,

        @SerializedName("channel")
        @Expose
        var channel: String,

        @SerializedName("otherProblemDescription")
        @Expose
        var otherProblemDescription: String,

        @SerializedName("toAddress")
        @Expose
        var toAddress: String,

        @SerializedName("description")
        @Expose
        var description: String,

        @SerializedName("ticketType")
        @Expose
        var ticketType: String,

        @SerializedName("resolution")
        @Expose
        var resolution: String,

        @SerializedName("subCategory")
        @Expose
        var subCategory: String,

        @SerializedName("ticketCategory")
        @Expose
        var ticketCategory: String,

        @SerializedName("ticketSubCategory")
        @Expose
        var ticketSubCategory: String,

        @SerializedName("assignName")
        @Expose
        var assignName: String,

        @SerializedName("ticketOwner")
        @Expose
        var ticketOwner: Int,

        @SerializedName("assetName")
        @Expose
        var assetName: String,

        @SerializedName("createdby")
        @Expose
        var createdby: String,

        @SerializedName("createdDate")
        @Expose
        var createddate: Long,

        @SerializedName("dueDate")
        @Expose
        var dueDate: Long,

        @SerializedName("accountName")
        @Expose
        var accountName: Int,

        @SerializedName("phone")
        @Expose
        var phone: String,

        @SerializedName("contactName")
        @Expose
        var contactName: String,

        @SerializedName("resolutionDate")
        @Expose
        var resolutionDate: Long,

        @SerializedName("assetid")
        @Expose
        var assetid: Int,

        @SerializedName("ticketNo")
        @Expose
        var ticketNo: String,

        @SerializedName("assetTag")
        @Expose
        var assetTag: String,

        @SerializedName("isDeleted")
        @Expose
        var isDeleted: Boolean,

        @SerializedName("ticketTitle")
        @Expose
        var ticketTitle: String,

        @SerializedName("userName")
        @Expose
        var userName: String,

        @SerializedName("mobileNo")
        @Expose
        var mobileNo: String,

        @SerializedName("email")
        @Expose
        var email: String,

        @SerializedName("contactEmail")
        @Expose
        var contactEmail: String,

        @SerializedName("ticketStatus")
        @Expose
        var ticketStatus: String,

        @SerializedName("draftFlag")
        @Expose
        var draftFlag: String,

        @SerializedName("emailid")
        @Expose
        var emailid: String,

        @SerializedName("assignto")
        @Expose
        var assignto: String,

        @SerializedName("entityId")
        @Expose
        var entityId: Int
)