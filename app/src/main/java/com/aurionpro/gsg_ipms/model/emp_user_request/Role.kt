package com.aurionpro.gsg_ipms.model.emp_user_request

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Role (
    @SerializedName("rolename")
    @Expose
    var rolename: String,

    @SerializedName("menuRights")
    @Expose
    var menuRights: List<MenuRight>,

    @SerializedName("deleted")
    @Expose
    var deleted: Boolean
)
{
    constructor() : this("", emptyList(), false)
}