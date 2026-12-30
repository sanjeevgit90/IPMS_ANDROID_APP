package com.aurionpro.gsg_ipms.model.assginmenu

import com.aurionpro.gsg_ipms.model.emp_user_request.MenuRight
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AssignMenuRightDto (
    @SerializedName("rolename")
    @Expose
    var rolename: String,

    @SerializedName("deleted")
    @Expose
    var deleted: Boolean,

    @SerializedName("menuRights")
    @Expose
    var menuRights: List<MenuRight>
){
    constructor() : this("", false, emptyList())
}