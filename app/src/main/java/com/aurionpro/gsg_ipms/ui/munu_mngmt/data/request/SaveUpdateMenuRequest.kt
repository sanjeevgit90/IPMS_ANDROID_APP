package com.aurionpro.gsg_ipms.ui.munu_mngmt.data.request

import com.aurionpro.gsg_ipms.model.menu.Childmenu
import com.google.gson.annotations.SerializedName

data class SaveUpdateMenuRequest(@SerializedName("childmenu")
                                 val childmenu: List<Childmenu>,
                                 @SerializedName("description")
                                 val description: Any,
                                 @SerializedName("displayname")
                                 val displayname: String,
                                 @SerializedName("isDeleted")
                                 val isDeleted: Boolean,
                                 @SerializedName("menuname")
                                 val menuname: String,
                                 @SerializedName("menuorder")
                                 val menuorder: Int,
                                 @SerializedName("parent")
                                 val parent: Parent,
                                 @SerializedName("urlpath")
                                 val urlpath: String
)