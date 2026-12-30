package com.aurionpro.gsg_ipms.model.user

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class ConsumerProfile(
        @SerializedName("id")
        @Expose
        var id: String,

        @SerializedName("firstName")
        @Expose
        var firstName: String,

        @SerializedName("lastName")
        @Expose
        var lastName: String,

        @SerializedName("gender")
        @Expose
        var gender: String,

        @SerializedName("mobileNo")
        @Expose
        var mobileNo: Long = 0,

        @SerializedName("occupation")
        @Expose
        var occupation: String,

        @SerializedName("consumerRole")
        @Expose
        var consumerRole: String,

        @SerializedName("emailId")
        @Expose
        var emailId: String,

        @SerializedName("dateOfBirth")
        @Expose
        var dateOfBirth: Long = 0,

        @SerializedName("attachment")
        @Expose
        var attachment: String,

        @SerializedName("status")
        @Expose
        var status: String,

        @SerializedName("consumerAddress")
        @Expose
        var consumerAddress: String,

        @SerializedName("consumerDistrict")
        @Expose
        var consumerDistrict: String,

        @SerializedName("consumerState")
        @Expose
        var consumerState: String,

        @SerializedName("consumerCountry")
        @Expose
        var consumerCountry: String,

        @SerializedName("createdDate")
        @Expose
        var createdDate: Long = 0,

        @SerializedName("lastUpdatedBy")
        @Expose
        var lastUpdatedBy: String,

        @SerializedName("lastUpdated")
        @Expose
        var lastUpdated: Long = 0,

        @SerializedName("loginId")
        @Expose
        var loginId: String,

        @SerializedName("createdBy")
        @Expose
        var createdBy: String,

        @SerializedName("level")
        @Expose
        var level: String,

        @SerializedName("employeeCode")
        @Expose
        var employeeCode: String,

        @SerializedName("active")
        @Expose
        var active: Boolean,

        @SerializedName("blocked")
        @Expose
        var blocked: Boolean
) {
    override fun toString(): String {
        return "ConsumerProfile{" +
                "id='" + id + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", gender='" + gender + '\'' +
                ", mobileNo=" + mobileNo +
                ", occupation=" + occupation +
                ", consumerRole=" + consumerRole +
                ", emailId='" + emailId + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", attachment=" + attachment +
                ", status='" + status + '\'' +
                ", consumerAddress=" + consumerAddress +
                ", consumerDistrict=" + consumerDistrict +
                ", consumerState=" + consumerState +
                ", consumerCountry=" + consumerCountry +
                ", createdDate=" + createdDate +
                ", lastUpdatedBy='" + lastUpdatedBy + '\'' +
                ", lastUpdated=" + lastUpdated +
                ", loginId='" + loginId + '\'' +
                ", createdBy=" + createdBy +
                ", level=" + level +
                ", employeeCode=" + employeeCode +
                ", active=" + active +
                ", blocked=" + blocked +
                '}'
    }
}