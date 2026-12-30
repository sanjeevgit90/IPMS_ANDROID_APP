package com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request

import com.aurionpro.gsg_ipms.model.tripsearch.SeachRecord

data class SearchTripRequest(
		var vehicle:String?=null,
		var startTime:Long?=null,
		var endTime:Long?=null,
var parentId:Int?=null){
	constructor() : this(null,null,null,null)
}
