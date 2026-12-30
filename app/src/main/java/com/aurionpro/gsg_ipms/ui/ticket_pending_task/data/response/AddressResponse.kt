package com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.response

import com.aurionpro.gsg_ipms.model.ticket.AssetNameResultDto
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AddressResponse (
        @SerializedName("status")
    @Expose
    var status: String,
        @SerializedName("payLoad")
        @Expose
        var payLoad: String
        
)