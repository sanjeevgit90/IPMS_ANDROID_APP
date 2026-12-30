package com.aurionpro.gsg_ipms.ui.prs_master.data.request

data class PRSRequest(
var prsNo:String?=null,
var fromDate:String?=null,
var toDate:String?=null,
){
	constructor() : this(null,null,null)
}
