package com.aurionpro.gsg_ipms.model.product

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class ProductNameDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<ProductNameResultDto>,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int
)