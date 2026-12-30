package com.aurionpro.gsg_ipms.model.vendorparty

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.itextpdf.awt.geom.misc.Messages

data class AllpartyvenderDto (
    @SerializedName("status")
    @Expose
    var status: Any,

    @SerializedName("messages")
    @Expose
    var messages: Messages,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<SearchResultvendorDto>
)