package com.aurionpro.gsg_ipms.model.userprofile

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Id (
    @SerializedName("geographyname")
    @Expose
    var geographyname: String,

    @SerializedName("parentgeography")
    @Expose
    var parentgeography: String
){
    constructor():this("","")
}