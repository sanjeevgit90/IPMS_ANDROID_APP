package com.aurionpro.gsg_ipms.model.user

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class MenuList(
        @SerializedName("menuName")
        @Expose
        var menuName: String,

        @SerializedName("title")
        @Expose
        var title: String,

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

        @SerializedName("subMenuDto")
        @Expose //private List<SubMenuDto> subMenuDto = null;
        var subMenuDto: String
) {
    override fun toString(): String {
        return "MenuList{" +
                "menuName='" + menuName + '\'' +
                ", title=" + title +
                ", pageUrl='" + pageUrl + '\'' +
                ", viewRight='" + viewRight + '\'' +
                ", editRight='" + editRight + '\'' +
                ", deleteRight='" + deleteRight + '\'' +
                ", imgAttachmentFilePath='" + imgAttachmentFilePath + '\'' +
                ", subMenuDto=" + subMenuDto +
                '}'
    }
}