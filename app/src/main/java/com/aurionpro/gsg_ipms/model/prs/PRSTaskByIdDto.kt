package com.aurionpro.gsg_ipms.model.prs

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PRSTaskByIdDto (
    @SerializedName("entityId")
    @Expose
    var entityId: Int,

    @SerializedName("stageName")
    @Expose
    var stageName: String,

    @SerializedName("workflowName")
    @Expose
    var workflowName: String,

    @SerializedName("assignToRole")
    @Expose
    var assignToRole: String,

    @SerializedName("assignToUser")
    @Expose
    var assignToUser: Any,

    @SerializedName("approvalStatus")
    @Expose
    var approvalStatus: String,

    @SerializedName("remark")
    @Expose
    var remark: String,

    @SerializedName("prsId")
    @Expose
    var prsId: Int,

    @SerializedName("uploadFile")
    @Expose
    var uploadFile: Any,

    @SerializedName("deleted")
    @Expose
    var deleted: Boolean
)