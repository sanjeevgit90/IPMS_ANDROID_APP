package com.aurionpro.gsg_ipms.model.dashboard

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class DataOfInfectedPeopleAirportDto (
    @SerializedName("searchResults")
    @Expose
    var searchResults: List<DataOfInfectedPeopleAirportResultDto>,

    @SerializedName("count")
    @Expose
    var count: Int
)