package com.aurionpro.gsg_ipms.model.state

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class StateDto (
    @SerializedName("selectionid")
    @Expose
    var selectionid: String,

    @SerializedName("selectionvalue")
    @Expose
    var selectionvalue: String
)