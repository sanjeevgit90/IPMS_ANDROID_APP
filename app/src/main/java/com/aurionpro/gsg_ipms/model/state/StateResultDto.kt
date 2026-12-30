package com.aurionpro.gsg_ipms.model.state

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class StateResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("geographyCode")
    @Expose
    var geographyCode: String,

    @SerializedName("geographyName")
    @Expose
    var geographyName: String,

    @SerializedName("geographyDescription")
    @Expose
    var geographyDescription: String,

    @SerializedName("parentGeographyId")
    @Expose
    var parentGeographyId: String,

    @SerializedName("lastUpdatedBy")
    @Expose
    var lastUpdatedBy: String,

    @SerializedName("lastUpdated")
    @Expose
    var lastUpdated: Long,

    @SerializedName("active")
    @Expose
    var active: Boolean
)