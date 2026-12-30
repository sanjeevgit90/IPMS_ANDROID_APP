package com.aurionpro.gsg_ipms.model.role

import com.aurionpro.gsg_ipms.model.emp_user_request.MenuRight
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class RoleDto (
    @SerializedName("rolename")
    @Expose
    var rolename: String,

    @SerializedName("menuRights")
    @Expose
    var menuRights: List<MenuRight>
)