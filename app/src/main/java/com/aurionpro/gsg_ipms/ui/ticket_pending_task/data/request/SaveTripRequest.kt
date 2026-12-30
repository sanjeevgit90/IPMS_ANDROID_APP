package com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request

import com.aurionpro.gsg_ipms.model.tripsearch.SeachRecord

data class SaveTripRequest(
		var records:List<SeachRecord>?=null,
		var vehicleNo:String?=null){
	constructor() : this(null,null)
}

