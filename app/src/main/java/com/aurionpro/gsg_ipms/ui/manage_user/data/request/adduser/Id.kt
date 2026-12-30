package com.aurionpro.gsg_ipms.ui.manage_user.data.request.adduser


import com.google.gson.annotations.SerializedName

data class Id(
    @SerializedName("geographyname")
    val geographyname: String,
    @SerializedName("parentgeography")
    val parentgeography: String
)