package com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request

data class UpdateTicketTaskRequest(
		var resolutionDate:String?=null,
		var classifications:String?=null,
		var resolution:String?=null,
		var ticketCategory:String?=null,
		var ticketSubcategory:String?=null,
		var ticketClosedTime:String?=null,
		var assignName:String?=null,
		var captureImg:String?=null,
		var approvalStatus:String?=null,
		var latitude:Double?=null,
		var longitude:Double?=null,
		var remark:String?=null,
		var ticketId:Int?=null,
		var ticketNo:String?=null,
		var entityId:Int?=null,
		var trip:String?=null,
		var vendorname:String?=null){
	constructor() : this(null,null,null,null,null,null,null,null,null,
			null,null,null,null,null,null,null,null)
}