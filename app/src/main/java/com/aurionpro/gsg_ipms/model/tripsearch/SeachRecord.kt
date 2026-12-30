package com.aurionpro.gsg_ipms.model.tripsearch

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class SeachRecord (
    @SerializedName("id")
    @Expose
    var id: Int,

    @SerializedName("tripId")
    @Expose
    var tripId: Int?,

    @SerializedName("parentId")
    @Expose
    var parentId: Int,

    @SerializedName("latitude")
    @Expose
    var latitude: Double,

    @SerializedName("longitude")
    @Expose
    var longitude: Double,

    @SerializedName("speed")
    @Expose
    var speed: Double,

    @SerializedName("startTime")
    @Expose
    var startTime: Long,

    @SerializedName("endTime")
    @Expose
    var endTime: Long,

    @SerializedName("batteryLevel")
    @Expose
    var batteryLevel: String,

    @SerializedName("maxSpeed")
    @Expose
    var maxSpeed: Double,

    @SerializedName("urlString")
    @Expose
    var urlString: String,

    @SerializedName("polyLine")
    @Expose
    var polyLine: String,

    @SerializedName("sourceLat")
    @Expose
    var sourceLat: Double,

    @SerializedName("sourceLong")
    @Expose
    var sourceLong: Double,

    @SerializedName("destLat")
    @Expose
    var destLat: Double,

    @SerializedName("destLong")
    @Expose
    var destLong: Double,

    @SerializedName("distance")
    @Expose
    var distance: String,

    @SerializedName("distanceValue")
    @Expose
    var distanceValue: Double,

    @SerializedName("isDriver")
    @Expose
    var isDriver: Boolean,

    @SerializedName("ewayInfoList")
    @Expose
    var ewayInfoList: List<Any>,

    @SerializedName("locationType")
    @Expose
    var locationType: String,

    @SerializedName("emailList")
    @Expose
    var emailList: List<Any>,

    @SerializedName("deliveryTime")
    @Expose
    var deliveryTime: Long,

    @SerializedName("obdSerialId")
    @Expose
    var obdSerialId: String,

    @SerializedName("isOutOfPeriod")
    @Expose
    var isOutOfPeriod: Boolean,

    @SerializedName("isEwayPackage")
    @Expose
    var isEwayPackage: Boolean,

    @SerializedName("vehicleNo")
    @Expose
    var vehicleNo: String,

    @SerializedName("sourceAddress")
    @Expose
    var sourceAddress: String,

    @SerializedName("destinationAddress")
    @Expose
    var destinationAddress: String
): Serializable