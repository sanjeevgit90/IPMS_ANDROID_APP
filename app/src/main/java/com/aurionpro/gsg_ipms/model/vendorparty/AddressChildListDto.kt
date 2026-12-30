package com.aurionpro.gsg_ipms.model.vendorparty

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AddressChildListDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("partyId")
    @Expose
    var partyId: String,

    @SerializedName("addressType")
    @Expose
    var addressType: Any,

    @SerializedName("address1")
    @Expose
    var address1: String,

    @SerializedName("address2")
    @Expose
    var address2: String,

    @SerializedName("landmark")
    @Expose
    var landmark: Any,

    @SerializedName("city")
    @Expose
    var city: Any,

    @SerializedName("district")
    @Expose
    var district: Any,

    @SerializedName("state")
    @Expose
    var state: String,

    @SerializedName("country")
    @Expose
    var country: Any,

    @SerializedName("pinCode")
    @Expose
    var pinCode: Any,

    @SerializedName("createdBy")
    @Expose
    var createdBy: Any,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Any,

    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("cityName")
    @Expose
    var cityName: Any,

    @SerializedName("districtName")
    @Expose
    var districtName: Any,

    @SerializedName("stateName")
    @Expose
    var stateName: Any,

    @SerializedName("fullAddress")
    @Expose
    var fullAddress: String
)