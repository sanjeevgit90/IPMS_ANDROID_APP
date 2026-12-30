package com.aurionpro.gsg_ipms.model.hospital

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class HospitalResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("phccName")
    @Expose
    var phccName: String,

    @SerializedName("phccAddress")
    @Expose
    var phccAddress: String,

    @SerializedName("nearestAirport")
    @Expose
    var nearestAirport: String,

    @SerializedName("distanceFromAirport")
    @Expose
    var distanceFromAirport: Long,

    @SerializedName("isolationVacency")
    @Expose
    var isolationVacency: Long,

    @SerializedName("icuVacency")
    @Expose
    var icuVacency: Long,

    @SerializedName("otherServices")
    @Expose
    var otherServices: String,

    @SerializedName("nearestRailwayStation")
    @Expose
    var nearestRailwayStation: String,

    @SerializedName("nearestBusStation")
    @Expose
    var nearestBusStation: String,

    @SerializedName("pincode")
    @Expose
    var pincode: Long,

    @SerializedName("contactName")
    @Expose
    var contactName: String,

    @SerializedName("emergencyContact")
    @Expose
    var emergencyContact: String,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Long,

    @SerializedName("lastUpdatedBy")
    @Expose
    var lastUpdatedBy: String,

    @SerializedName("lastUpdated")
    @Expose
    var lastUpdated: Long,

    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

    @SerializedName("latitude")
    @Expose
    var latitude: Double,

    @SerializedName("phccEmail")
    @Expose
    var phccEmail: String,

    @SerializedName("longitude")
    @Expose
    var longitude: Double
)