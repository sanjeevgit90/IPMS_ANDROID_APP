package com.aurionpro.gsg_ipms.ui.prs_task.data.request

data class PRSTaskRequest(
var prsNo:String?=null,
var approvalStatus:String?=null,
var purchaseOrderNo:String?=null,
){
	constructor() : this(null,null,null)
}
