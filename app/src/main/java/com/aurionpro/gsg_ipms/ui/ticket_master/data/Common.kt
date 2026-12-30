package com.aurionpro.gsg_ipms.ui.ticket_master.data

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Common (
        @SerializedName("selectionid")
        @Expose
        var selectionid: String,

        @SerializedName("selectionvalue")
        @Expose
        var selectionvalue: String
)