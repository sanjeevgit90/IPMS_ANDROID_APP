package com.aurionpro.gsg_ipms.model.ticket

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TripdatabaseDto(
        @SerializedName("entityId")
        @Expose
        var entityId: Int,

        @SerializedName("createdDate")
        @Expose
        var createdDate: Long,

        @SerializedName("createdBy")
        @Expose
        var createdBy: Any,

        @SerializedName("updatedDate")
        @Expose
        private var updatedDate: Long,

        @SerializedName("updatedBy")
        @Expose
        var updatedBy: Any,

        @SerializedName("organizationId")
        @Expose
        var organizationId: Any,

        @SerializedName("isDeleted")
        @Expose
        var isDeleted: Any,

        @SerializedName("ticketId")
        @Expose
        var ticketId: Any,

        @SerializedName("recordId")
        @Expose
        var recordId: String,

        @SerializedName("tripId")
        @Expose
        var tripId: String,

        @SerializedName("parentId")
        @Expose
        var parentId: String,

        @SerializedName("groupId")
        @Expose
        var groupId: Any,

        @SerializedName("latitude")
        @Expose
        var latitude: Double,

        @SerializedName("longitude")
        @Expose
        var longitude: Double,

        @SerializedName("startTime")
        @Expose
        var startTime: Long,

        @SerializedName("endTime")
        @Expose
        var endTime: Long,

        @SerializedName("maxSpeed")
        @Expose
        var maxSpeed: Double,

        @SerializedName("urlString")
        @Expose
        var urlString: String,

        @SerializedName("polyline")
        @Expose
        var polyline: String,

        @SerializedName("sourceLat")
        @Expose
        var sourceLat: Double,

        @SerializedName("sourceLong")
        @Expose
        var sourceLong: Double,

        @SerializedName("destinationLat")
        @Expose
        var destinationLat: Double,

        @SerializedName("destinationLong")
        @Expose
        var destinationLong: Double,

        @SerializedName("distance")
        @Expose
        var distance: Double,

        @SerializedName("locationType")
        @Expose
        var locationType: String,

        @SerializedName("ignitionEvent")
        @Expose
        var ignitionEvent: Any,

        @SerializedName("vehicleNo")
        @Expose
        var vehicleNo: String,

        @SerializedName("sourceAdd")
        @Expose
        var sourceAdd: String,

        @SerializedName("destAdd")
        @Expose
        var destAdd: String,

        @SerializedName("idList")
        @Expose
        var idList: Any,

        @SerializedName("records")
        @Expose
        var records: Any
)