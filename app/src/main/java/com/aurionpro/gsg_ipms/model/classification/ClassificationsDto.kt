package com.aurionpro.gsg_ipms.model.classification

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class ClassificationsDto (
    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("searchCount")
    @Expose
    var searchCount: Int,

    @SerializedName("searchResults")
    @Expose
    var searchResults: List<ClassificationsResultDto>,

    @SerializedName("messages")
    @Expose
    var messages: Any
)