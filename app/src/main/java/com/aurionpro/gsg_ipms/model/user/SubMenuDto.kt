package com.aurionpro.gsg_ipms.model.user

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class SubMenuDto(
        @SerializedName("subMenuName")
        @Expose
        var subMenuName: String,

        @SerializedName("pageUrl")
        @Expose
        var pageUrl: String,

        @SerializedName("viewRight")
        @Expose
        var viewRight: String,

        @SerializedName("editRight")
        @Expose
        var editRight: String,

        @SerializedName("deleteRight")
        @Expose
        var deleteRight: String,

        @SerializedName("imgAttachmentFilePath")
        @Expose
        var imgAttachmentFilePath: String,

        @SerializedName("mainMenu")
        @Expose
        var mainMenu: String

) {
    override fun toString(): String {
        return "SubMenuDto{" +
                "subMenuName='" + subMenuName + '\'' +
                ", pageUrl='" + pageUrl + '\'' +
                ", viewRight='" + viewRight + '\'' +
                ", editRight='" + editRight + '\'' +
                ", deleteRight='" + deleteRight + '\'' +
                ", imgAttachmentFilePath='" + imgAttachmentFilePath + '\'' +
                '}'
    }
}