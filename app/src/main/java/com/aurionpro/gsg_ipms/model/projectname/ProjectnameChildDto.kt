package com.aurionpro.gsg_ipms.model.projectname

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class ProjectnameChildDto(
        @SerializedName("id")
        @Expose
        var id: String,

        @SerializedName("projectType")
        @Expose
        var projectType: String,

        @SerializedName("accountName")
        @Expose
        var accountName: String,

        @SerializedName("clientName")
        @Expose
        var clientName: Any,

        @SerializedName("projectManager")
        @Expose
        var projectManager: Any,

        @SerializedName("accountManager")
        @Expose
        var accountManager: Any,

        @SerializedName("techArchManager")
        @Expose
        var techArchManager: Any,

        @SerializedName("practiceNm")
        @Expose
        var practiceNm: Any,

        @SerializedName("practiceHead")
        @Expose
        var practiceHead: Any,

        @SerializedName("projLoc")
        @Expose
        var projLoc: Any,

        @SerializedName("projStartDt")
        @Expose
        var projStartDt: Any,

        @SerializedName("projStopDt")
        @Expose
        var projStopDt: Any,

        @SerializedName("poAttachment")
        @Expose
        var poAttachment: Any,

        @SerializedName("planAttachment")
        @Expose
        var planAttachment: Any,

        @SerializedName("projStatus")
        @Expose
        var projStatus: Any,

        @SerializedName("remark")
        @Expose
        var remark: Any,

        @SerializedName("progress")
        @Expose
        var progress: Any,

        @SerializedName("paymentReceived")
        @Expose
        var paymentReceived: Any,

        @SerializedName("poAttached")
        @Expose
        var poAttached: Boolean,

        @SerializedName("projectPlan")
        @Expose
        var projectPlan: Boolean,

        @SerializedName("createdBy")
        @Expose
        var createdBy: Any,

        @SerializedName("lastUpdatedBy")
        @Expose
        var lastUpdatedBy: Any,

        @SerializedName("createdDate")
        @Expose
        var createdDate: Any,

        @SerializedName("lastUpdated")
        @Expose
        var lastUpdated: Any,

        @SerializedName("status")
        @Expose
        var status: String,

        @SerializedName("projectPin")
        @Expose
        var projectPin: String,

        @SerializedName("isActive")
        @Expose
        var isActive: Boolean,

        @SerializedName("columnName")
        @Expose
        var columnName: Any,

        @SerializedName("sortingOrder")
        @Expose
        var sortingOrder: Any,

        @SerializedName("pageNumber")
        @Expose
        var pageNumber: Int,

        @SerializedName("pageSize")
        @Expose
        var pageSize: Int,

        @SerializedName("active")
        @Expose
        private var active: Boolean
)
