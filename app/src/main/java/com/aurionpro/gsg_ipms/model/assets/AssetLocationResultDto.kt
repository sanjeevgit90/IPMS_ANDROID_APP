package com.aurionpro.gsg_ipms.model.assets

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssetLocationResultDto(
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
        var zip: String,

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
        var emailId: String,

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
        var sortingOrder: String,

        @SerializedName("columnName")
        @Expose
        var columnName: String,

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
        var createdBy: String,

        @SerializedName("createdDate")
        @Expose
        var createdDate: String,

        @SerializedName("lastUpdated")
        @Expose
        var lastUpdated: String,

        @SerializedName("lastUpdatedBy")
        @Expose
        var lastUpdatedBy: String
) {
    constructor() : this("", "", "", "", "", "", "", "","","","",0,0,"","","","","","","","","","",false,"","","","","","")
}