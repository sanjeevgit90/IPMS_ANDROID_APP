package com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request

data class TicketPendingSearchRequest(
var ticketNo:String?=null,
var assetName:String?=null,
var ticketType:String?=null,
var approvalStatus:String?=null,
var priority:String?=null,
var ticketOwnerName:String?=null){
	constructor() : this(null,null,null,null,null,null,)
}
