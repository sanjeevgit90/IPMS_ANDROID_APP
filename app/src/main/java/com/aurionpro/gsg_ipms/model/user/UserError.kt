package com.aurionpro.gsg_ipms.model.user

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class UserError(
        @SerializedName("statusCode")
        @Expose
        var statusCode: String,

        @SerializedName("status")
        @Expose
        var status: String,

        @SerializedName("statusMessage")
        @Expose
        var statusMessage: Any,

        @SerializedName("additionalStatusMessage")
        @Expose
        var additionalStatusMessage: String
) {
    override fun toString(): String {
        return "UserError{" +
                "statusCode='" + statusCode + '\'' +
                ", status='" + status + '\'' +
                ", statusMessage=" + statusMessage +
                ", additionalStatusMessage='" + additionalStatusMessage + '\'' +
                '}'
    }
}