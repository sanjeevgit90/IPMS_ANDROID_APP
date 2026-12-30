package com.aurionpro.gsg_ipms.model.assginmenu

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class AssignMenuRightRequstDto (
    @SerializedName("rolename")
    @Expose
    var rolename: String,

    @SerializedName("deleted")
    @Expose
    var deleted: Boolean,

    @SerializedName("menuRights")
    @Expose
    var menuRights: List<ChildMenuRight>
)