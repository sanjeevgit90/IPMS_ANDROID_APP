package com.aurionpro.gsg_ipms.ui.rate_contract.data.request

data class RCRequest(
var rateContractNo:String?=null,
var accountName:String?=null,
var supplierName:String?=null,
var department:String?=null,
var fromDate:Long,
var toDate:Long){
	constructor() : this(null,null,null,null,0,0)
}
