package com.aurionpro.gsg_ipms.model.view_rc

import androidx.lifecycle.LiveData
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class ViewRCDtoLiveData(
        @SerializedName("status")
        @Expose
        var status: String,

        @SerializedName("messages")
        @Expose
        var messages: String,

        @SerializedName("searchResults")
        @Expose
        var searchResults: List<RCViewSearchResult2>,

        @SerializedName("searchCount")
        @Expose
        var searchCount: Int
) : LiveData<ViewRCDtoLiveData?>()