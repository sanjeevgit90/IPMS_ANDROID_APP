package com.aurionpro.gsg_ipms.model.ticket

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TicketVenderNameResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("project")
    @Expose
    var project: String,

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
    var ccEmailDl: Any,

    @SerializedName("dailyEmailDl")
    @Expose
    var dailyEmailDl: String,

    @SerializedName("contact")
    @Expose
    var contact: Any,

    @SerializedName("emailFormat")
    @Expose
    var emailFormat: Any,

    @SerializedName("emailSubject")
    @Expose
    var emailSubject: Any
)