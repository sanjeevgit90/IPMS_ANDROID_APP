package com.aurionpro.gsg_ipms.model.tripsearch

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TripDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("payLoad")
    @Expose
    var payLoad: List<TripSearchPayLoad>
)