package com.aurionpro.gsg_ipms.model.ticketcategory

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TicketCategoryResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("categoryName")
    @Expose
    var categoryName: String,

    @SerializedName("ticketType")
    @Expose
    var ticketType: Any,

    @SerializedName("type")
    @Expose
    var type: Any,

    @SerializedName("ticket")
    @Expose
    var ticket: Any,

    @SerializedName("ticketStatus")
    @Expose
    var ticketStatus: Any,

    @SerializedName("parentCategoryId")
    @Expose
    var parentCategoryId: Any,

    @SerializedName("pageSize")
    @Expose
    var pageSize: Int,

    @SerializedName("pageNumber")
    @Expose
    var pageNumber: Int,

    @SerializedName("sortingOrder")
    @Expose
    var sortingOrder: Any,

    @SerializedName("columnName")
    @Expose
    var columnName: Any,

    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("ticketForLevel")
    @Expose
    var ticketForLevel: Any
)