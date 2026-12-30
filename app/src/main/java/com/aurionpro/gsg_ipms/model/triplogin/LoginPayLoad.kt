package com.aurionpro.gsg_ipms.model.triplogin

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class LoginPayLoad (
    @SerializedName("authToken")
    @Expose
    var authToken: String,

    @SerializedName("parentId")
    @Expose
    var parentId: Int,

    @SerializedName("serverTime")
    @Expose
    var serverTime: Long,

    @SerializedName("language")
    @Expose
    var language: String,

    @SerializedName("parentImageUrl")
    @Expose
    var parentImageUrl: String,

    @SerializedName("isChildsAvailable")
    @Expose
    var isChildsAvailable: Boolean,

    @SerializedName("isPurchasedAnyLicense")
    @Expose
    var isPurchasedAnyLicense: Boolean,

    @SerializedName("pubnubChannel")
    @Expose
    var pubnubChannel: String,

    @SerializedName("showInterstitial")
    @Expose
    var showInterstitial: Boolean,

    @SerializedName("maxCountInterstitial")
    @Expose
    var maxCountInterstitial: Int,

    @SerializedName("maxCountSkippableVideo")
    @Expose
    var maxCountSkippableVideo: Int,

    @SerializedName("batterySetting")
    @Expose
    var batterySetting: Int,

    @SerializedName("locationInterval")
    @Expose
    var locationInterval: Int,

    @SerializedName("userType")
    @Expose
    var userType: String,
)