package com.aurionpro.gsg_ipms.model.vendorparty

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class GstChildListDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("partyId")
    @Expose
    var partyId: String,

    @SerializedName("state")
    @Expose
    var state: String,

    @SerializedName("gstNo")
    @Expose
    var gstNo: String,

    @SerializedName("gstNoAttachment")
    @Expose
    var gstNoAttachment: Any,

    @SerializedName("attachmentFileName")
    @Expose
    var attachmentFileName: Any,

    @SerializedName("createdBy")
    @Expose
    var createdBy: Any,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Any,

    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("stateName")
    @Expose
    var stateName: Any
)