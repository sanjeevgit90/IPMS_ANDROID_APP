package com.aurionpro.gsg_ipms.ui.purchase_order.data.request

data class PoRequest(
var purchaseOrderNo:String?=null,
var accountName:String?=null,
var supplierName:String?=null,
var department:String?=null,
var fromDate:Long,
var toDate:Long,
var workflowName:String?=null,
var organisationId:String?=null){
	constructor() : this(null,null,null,null,0,0,null,null,)
}
