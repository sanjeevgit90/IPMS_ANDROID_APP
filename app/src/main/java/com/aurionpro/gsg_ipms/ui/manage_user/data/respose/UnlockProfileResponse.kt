package com.aurionpro.gsg_ipms.ui.manage_user.data.respose


import com.google.gson.annotations.SerializedName

data class UnlockProfileResponse(
    @SerializedName("accountExpiryDate")
    val accountExpiryDate: Long,
    @SerializedName("enabled")
    val enabled: Boolean,
    @SerializedName("failedAttemptCount")
    val failedAttemptCount: Int,
    @SerializedName("firstAttempt")
    val firstAttempt: Boolean,
    @SerializedName("forgotPasswordToken")
    val forgotPasswordToken: String?,
    @SerializedName("lastPasswordResetDate")
    val lastPasswordResetDate: Long,
    @SerializedName("password")
    val password: String,
    @SerializedName("username")
    val username: String
)