package com.aurionpro.gsg_ipms.ui.login.data.response

import com.aurionpro.gsg_ipms.model.user.DistrictParentDto
import com.google.gson.annotations.SerializedName

data class LoginApiResponse(
        @SerializedName("firstName")
    val firstName: String,
        @SerializedName("jwt")
    val jwt: String,
        @SerializedName("lastName")
    val lastName: String,
        @SerializedName("userdistrict")
    val userdistrict: List<DistrictParentDto>,
        @SerializedName("userid")
    val userid: Int,
        @SerializedName("userrights")
    val userrights: String
)