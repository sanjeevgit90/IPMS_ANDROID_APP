package com.aurionpro.gsg_ipms.ui.po_task.data.request

data class PoTaskRequest(
var purchaseOrderNo:String?=null,
var stageName:String?=null,
var accountName:String?=null,
var supplierName:String?=null,
var poApprovalStatus:String?=null,
){
	constructor() : this(null,null,null,null,null)
	
}
