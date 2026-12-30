package com.aurionpro.gsg_ipms.model.user

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class DistrictParentDto (
    @SerializedName("id")
    @Expose
    var id: AssignDistrictList,

    @SerializedName("geographycode")
    @Expose
    var geographycode: Int,

    @SerializedName("deleted")
    @Expose
    var deleted: Boolean
)
