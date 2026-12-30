package com.aurionpro.gsg_ipms.model.menu

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Parent (
    @SerializedName("menuname")
    @Expose
    var menuname: String,

    @SerializedName("menuorder")
    @Expose
    var menuorder: Int,

    @SerializedName("displayname")
    @Expose
    var displayname: String,

    @SerializedName("description")
    @Expose
    var description: String,

    @SerializedName("urlpath")
    @Expose
    var urlpath: String,

    @SerializedName("parent")
    @Expose
    var parent: Parent,

    @SerializedName("isDeleted")
    @Expose
    var deleted: Boolean
)