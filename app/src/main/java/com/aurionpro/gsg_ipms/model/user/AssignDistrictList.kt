package com.aurionpro.gsg_ipms.model.user

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssignDistrictList (
    @SerializedName("geographyname")
    @Expose
    var geographyname: String,

    @SerializedName("parentgeography")
    @Expose
    var parentgeography: String
)