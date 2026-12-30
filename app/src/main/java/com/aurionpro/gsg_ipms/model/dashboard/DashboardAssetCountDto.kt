package com.aurionpro.gsg_ipms.model.dashboard

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class DashboardAssetCountDto(
        @SerializedName("approvedprs")
        @Expose
        var approvedprs: Int,

        @SerializedName("pendingprs")
        @Expose
        var pendingprs: Int,

        @SerializedName("approvedpo")
        @Expose
        var approvedpo: Int,

        @SerializedName("assets")
        @Expose
        var assets: Int,

        @SerializedName("pendingpo")
        @Expose
        var pendingpo: Int,

        @SerializedName("pendingrc")
        @Expose
        var pendingrc: Int,

        @SerializedName("tickets")
        @Expose
        var tickets: Int,

        @SerializedName("approvedrc")
        @Expose
        var approvedrc: Int
)