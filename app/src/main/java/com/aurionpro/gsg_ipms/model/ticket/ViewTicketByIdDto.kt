package com.aurionpro.gsg_ipms.model.ticket

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class ViewTicketByIdDto(
        @SerializedName("status")
        @Expose
        var status: String,

        @SerializedName("searchResults")
        @Expose
        var searchResults: List<ViewTicketByIdResultDto>,

        @SerializedName("searchCount")
        @Expose
        var searchCount: Int
)