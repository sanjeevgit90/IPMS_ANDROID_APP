package com.aurionpro.gsg_ipms.model.assginmenu

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class MenuRightParent (
    @SerializedName("menuName")
    @Expose
    var menuName: String,

    @SerializedName("enableAdd")
    @Expose
    var enableAdd: Boolean,

    @SerializedName("enableEdit")
    @Expose
    var enableEdit: Boolean,

    @SerializedName("enableDelete")
    @Expose
    var enableDelete: Boolean,

    @SerializedName("enableView")
    @Expose
    var enableView: Boolean,

    @SerializedName("displayname")
    @Expose
    var displayname: String,

    @SerializedName("childMenu")
    @Expose
    var childMenuRights: List<ChildMenuRight>
)