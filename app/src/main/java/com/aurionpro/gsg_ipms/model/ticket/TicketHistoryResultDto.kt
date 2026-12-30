package com.aurionpro.gsg_ipms.model.ticket

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TicketHistoryResultDto(
        @SerializedName("ticketNo")
        @Expose
        var ticketNo: String,

        @SerializedName("entityId")
        @Expose
        var entityId: Int,

        @SerializedName("escalatedOn")
        @Expose
        var escalatedOn: Int,

        @SerializedName("escalatedTo")
        @Expose
        var escalatedTo: String,

        @SerializedName("approvalStatus")
        @Expose
        var approvalStatus: String,

        @SerializedName("assetName")
        @Expose
        var assetName: String,

        @SerializedName("assignToUser")
        @Expose
        var assignToUser: String,

        @SerializedName("assignToRole")
        @Expose
        var assignToRole: String,

        @SerializedName("ticketOwnerName")
        @Expose
        var ticketOwnerName: String,

        @SerializedName("ticketTitle")
        @Expose
        var ticketTitle: String,

        @SerializedName("priority")
        @Expose
        var priority: String,

        @SerializedName("ticketType")
        @Expose
        var ticketType: String,

        @SerializedName("latitude")
        @Expose
        var latitude: Double,

        @SerializedName("longitude")
        @Expose
        var longitude: Double,

        @SerializedName("accountname")
        @Expose
        var accountname: Int,

        @SerializedName("vendorname")
        @Expose
        var vendorname: Int,

        @SerializedName("ticketId")
        @Expose
        var ticketId: Int,

        @SerializedName("assignname")
        @Expose
        var assignname: String
)