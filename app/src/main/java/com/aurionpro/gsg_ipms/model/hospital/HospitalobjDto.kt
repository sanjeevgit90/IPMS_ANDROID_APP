package com.aurionpro.gsg_ipms.model.hospital

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class HospitalobjDto (
    @SerializedName("searchResults")
    @Expose
    var searchResults: List<HospitalResultDto>
)