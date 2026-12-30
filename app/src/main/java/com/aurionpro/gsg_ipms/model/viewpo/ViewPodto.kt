package com.aurionpro.gsg_ipms.model.viewpo

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class ViewPodto /*implements Parcelable*/(
        @SerializedName("status")
        @Expose
        var status: String,

        @SerializedName("messages")
        @Expose
        var messages: String,

        @SerializedName("searchResults")
        @Expose
        var searchResults: List<SearchResult>,

        @SerializedName("searchCount")
        @Expose
        var searchCount: Int
)