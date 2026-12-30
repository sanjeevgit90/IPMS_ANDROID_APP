package com.aurionpro.gsg_ipms.ui.home.data.request
import com.google.gson.annotations.SerializedName


data class MobilekeyRequest(
var mobileAppKey:String?=null
){
	constructor() : this(null)
}