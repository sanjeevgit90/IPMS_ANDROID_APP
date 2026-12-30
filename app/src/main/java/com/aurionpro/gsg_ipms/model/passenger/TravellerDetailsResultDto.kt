package com.aurionpro.gsg_ipms.model.passenger

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TravellerDetailsResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("travellerName")
    @Expose
    var travellerName: String,

    @SerializedName("travellerAge")
    @Expose
    var travellerAge: Int,

    @SerializedName("travellerAddress")
    @Expose
    var travellerAddress: String,

    @SerializedName("travellerCountryOfOrgin")
    @Expose
    var travellerCountryOfOrgin: String,

    @SerializedName("travellingSource")
    @Expose
    var travellingSource: String,

    @SerializedName("travellingDestination")
    @Expose
    var travellingDestination: String,

    @SerializedName("travellingStartDate")
    @Expose
    var travellingStartDate: Long,

    @SerializedName("pnrNumber")
    @Expose
    var pnrNumber: String,

    @SerializedName("travellerFlightNumber")
    @Expose
    var travellerFlightNumber: String,

    @SerializedName("travellerArrivalDate")
    @Expose
    var travellerArrivalDate: Long,

    @SerializedName("travellerBodyTemp")
    @Expose
    var travellerBodyTemp: Int,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Long,

    @SerializedName("lastUpdatedBy")
    @Expose
    var lastUpdatedBy: String,

    @SerializedName("lastUpdated")
    @Expose
    var lastUpdated: String,

    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

    @SerializedName("countrySensitivityLevel")
    @Expose
    var countrySensitivityLevel: String,

    @SerializedName("familyMemberCount")
    @Expose
    var familyMemberCount: Int,

    @SerializedName("medicalHistory")
    @Expose
    var medicalHistory: String
)