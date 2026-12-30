package com.aurionpro.gsg_ipms.model.dashboard

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class DataOfInfectedPeopleAirportResultDto (
    @SerializedName("locationName")
    @Expose
    var locationName: String,

    @SerializedName("count")
    @Expose
    var count: Int
)