package com.aurionpro.gsg_ipms.model.patient

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PatientResponseDto (
    @SerializedName("searchResults")
    @Expose
    var searchResults: List<PatientResponseResultDto>,

    @SerializedName("count")
    @Expose
    var count: Int,

    @SerializedName("status")
    @Expose
    var status: String
)