package com.aurionpro.gsg_ipms.ui.login.data.request
import com.google.gson.annotations.SerializedName


data class LoginRequest(
var username:String?=null,
var password:String?=null){
	constructor() : this(null,null,)
}