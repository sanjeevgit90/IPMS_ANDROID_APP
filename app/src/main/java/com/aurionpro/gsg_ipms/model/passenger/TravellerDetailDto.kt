package com.aurionpro.gsg_ipms.model.passenger

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TravellerDetailDto (
    @SerializedName("searchResults")
    @Expose
    var searchResults: List<TravellerDetailsResultDto>,

    @SerializedName("count")
    @Expose
    var count: Int
)