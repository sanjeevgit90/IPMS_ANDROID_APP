package com.aurionpro.gsg_ipms.ui.reset_password.data.request

data class ResetPasswordRequest(
var token:String?=null,
var newPassword:String?=null,
var username:String?=null){
	constructor() : this(null,null,)
}
