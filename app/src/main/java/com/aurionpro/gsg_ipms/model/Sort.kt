package com.aurionpro.gsg_ipms.model

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Sort (
    @SerializedName("sorted")
    @Expose
    var sorted: Boolean,

    @SerializedName("unsorted")
    @Expose
    var unsorted: Boolean,

    @SerializedName("empty")
    @Expose
    var empty: Boolean,
)