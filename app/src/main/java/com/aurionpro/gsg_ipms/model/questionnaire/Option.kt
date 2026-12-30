package com.aurionpro.gsg_ipms.model.questionnaire

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Option (
    @SerializedName("id")
    @Expose
    var id: Int,

    @SerializedName("value")
    @Expose
    var value: String,

    @SerializedName("sensitive")
    @Expose
    var sensitive: Boolean
)