package com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request

import com.aurionpro.gsg_ipms.model.tripsearch.SeachRecord

data class TripByFilterRequest(
		var vehicleNo:String?=null,
		var startTime:Long?=null,
		var endTime:Long?=null){
	constructor() : this(null,null)
}

