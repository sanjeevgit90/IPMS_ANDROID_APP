package com.aurionpro.gsg_ipms.model.user

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class User(
        @SerializedName("token")
        @Expose
        var token: String,

        @SerializedName("consumerProfile")
        @Expose
        var consumerProfile: ConsumerProfile,

        @SerializedName("menuList")
        @Expose
        var menuList: List<MenuList>,

        @SerializedName("roleObj")
        @Expose
        var roleObj: List<String>
) {
    override fun toString(): String {
        return "User{" +
                "token='" + token + '\'' +
                ", consumerProfile=" + consumerProfile +
                ", menuList=" + menuList +
                ", roleObj=" + roleObj +
                '}'
    }
}