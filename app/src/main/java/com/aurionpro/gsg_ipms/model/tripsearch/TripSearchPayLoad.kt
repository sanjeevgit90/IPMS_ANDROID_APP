package com.aurionpro.gsg_ipms.model.tripsearch

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class TripSearchPayLoad (
    @SerializedName("vehicleNo")
    @Expose
    var vehicleNo: String,

    @SerializedName("mobileNo")
    @Expose
    var mobileNo: Long,

    @SerializedName("groupId")
    @Expose
    var groupId: Int,

    @SerializedName("adminId")
    @Expose
    var adminId: Int,

    @SerializedName("serialId")
    @Expose
    var serialId: String,

    @SerializedName("parentId")
    @Expose
    var parentId: Int,

    @SerializedName("records")
    @Expose
    var records: List<SeachRecord>
)