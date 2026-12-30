package com.aurionpro.gsg_ipms.model.organisation

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class OrgResultDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("organisationName")
    @Expose
    var organisationName: String,

    @SerializedName("documentType")
    @Expose
    var documentType: Any,

    @SerializedName("country")
    @Expose
    var country: Any,

    @SerializedName("pushPo")
    @Expose
    var pushPo: Any,

    @SerializedName("transactionDocumentType")
    @Expose
    var transactionDocumentType: Any,

    @SerializedName("warehouse")
    @Expose
    var warehouse: Any,

    @SerializedName("status")
    @Expose
    var status: Any,

    @SerializedName("createdBy")
    @Expose
    var createdBy: Any,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Any,

    @SerializedName("lastUpdatedBy")
    @Expose
    var lastUpdatedBy: Any,

    @SerializedName("lastUpdated")
    @Expose
    var lastUpdated: Any,

    @SerializedName("poHeadName")
    @Expose
    var poHeadName: Any,

    @SerializedName("poHeadDesignation")
    @Expose
    var poHeadDesignation: Any,

    @SerializedName("productFlag")
    @Expose
    var productFlag: Int,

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
    var pageSize: Int
)