package com.aurionpro.gsg_ipms.model.dashboard

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class DataOfInfectedPeoplePerDayDto (
    @SerializedName("searchResults")
    @Expose
    var searchResults: List<DataOfinfectedPeoplePerdayResultDto>,

    @SerializedName("count")
    @Expose
    var count: Int
)