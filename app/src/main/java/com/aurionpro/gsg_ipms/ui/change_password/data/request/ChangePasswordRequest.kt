package com.aurionpro.gsg_ipms.ui.change_password.data.request

data class ChangePasswordRequest(
var oldPassword:String?=null,
var newPassword:String?=null){
	constructor() : this(null,null)
}