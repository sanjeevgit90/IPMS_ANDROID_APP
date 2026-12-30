package com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request

data class UpdateTripRequest(
var idList:List<Int>?=null,
var ticketNo:String?=null,
var ticketId:String?=null){
	constructor() : this(null,null,null)
}
/*"idList": [372682, 372683],
"ticketNo": ["GSG0009202000040178", "GSG0009202000040178"],
"ticketId": 368988*/
