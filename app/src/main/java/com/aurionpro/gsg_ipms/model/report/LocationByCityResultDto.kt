package com.aurionpro.gsg_ipms.model.report

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class LocationByCityResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("locationName")
    @Expose
    var locationName: String,

    @SerializedName("locationAddress")
    @Expose
    var locationAddress: String,

    @SerializedName("policeStation")
    @Expose
    var policeStation: String,

    @SerializedName("zip")
    @Expose
    var zip: Any,

    @SerializedName("lattitude")
    @Expose
    var lattitude: String,

    @SerializedName("longitude")
    @Expose
    var longitude: String,

    @SerializedName("contactPerson")
    @Expose
    var contactPerson: String,

    @SerializedName("phoneNo")
    @Expose
    var phoneNo: String,

    @SerializedName("emailId")
    @Expose
    var emailId: Any,

    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("pageSize")
    @Expose
    var pageSize: Int,

    @SerializedName("pageNumber")
    @Expose
    var pageNumber: Int,

    @SerializedName("sortingOrder")
    @Expose
    var sortingOrder: Any,

    @SerializedName("columnName")
    @Expose
    var columnName: Any,

    @SerializedName("policeStationName")
    @Expose
    var policeStationName: String,

    @SerializedName("cityName")
    @Expose
    var cityName: String,

    @SerializedName("stateName")
    @Expose
    var stateName: String,

    @SerializedName("districtName")
    @Expose
    var districtName: String,

    @SerializedName("city")
    @Expose
    var city: String,

    @SerializedName("state")
    @Expose
    var state: String,

    @SerializedName("country")
    @Expose
    var country: String,

    @SerializedName("district")
    @Expose
    var district: String,

    @SerializedName("isprioritySite")
    @Expose
    var isprioritySite: Boolean,

    @SerializedName("surveyDate")
    @Expose
    var surveyDate: String,

    @SerializedName("approvalDate")
    @Expose
    var approvalDate: String,

    @SerializedName("createdBy")
    @Expose
    var createdBy: Any,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Any,

    @SerializedName("lastUpdated")
    @Expose
    var lastUpdated: Any,

    @SerializedName("lastUpdatedBy")
    @Expose
    var lastUpdatedBy: Any
)