package com.aurionpro.gsg_ipms.model.ticket

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TicketVendorDto (
    @SerializedName("project")
    @Expose
    var project: Int,

    @SerializedName("projectPin")
    @Expose
    var projectPin: String,

    @SerializedName("vendorName")
    @Expose
    var vendorName: String,

    @SerializedName("emailId")
    @Expose
    var emailId: String,

    @SerializedName("ccEmailDl")
    @Expose
    var ccEmailDl: String,

    @SerializedName("dailyEmailDl")
    @Expose
    var dailyEmailDl: String,

    @SerializedName("contact")
    @Expose
    var contact: String,

    @SerializedName("emailFormat")
    @Expose
    var emailFormat: String,

    @SerializedName("emailSubject")
    @Expose
    var emailSubject: String,

    @SerializedName("entityId")
    @Expose
    var entityId: Int,

    @SerializedName("accountName")
    @Expose
    var accountName: Int
)