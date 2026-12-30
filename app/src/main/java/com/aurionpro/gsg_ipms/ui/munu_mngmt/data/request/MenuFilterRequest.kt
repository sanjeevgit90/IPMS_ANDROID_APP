package com.aurionpro.gsg_ipms.ui.munu_mngmt.data.request

data class MenuFilterRequest(
var displayname:String?=null,
var menuname:String?=null
){
	constructor() : this(null,null)
	
}
