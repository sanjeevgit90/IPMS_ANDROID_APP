package com.aurionpro.gsg_ipms.model.menu

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class MenuDto (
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
    var description: String?,

    @SerializedName("urlpath")
    @Expose
    var urlpath: String,

    @SerializedName("parent")
    @Expose
    var parent: Parent?,

    @SerializedName("childmenu")
    @Expose
    var childmenu: List<Childmenu>,

    @SerializedName("isDeleted")
    @Expose
    var deleted: Boolean
){
    constructor() : this("", 0, "","", "",null, emptyList(), false)
}