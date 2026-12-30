package com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request

import com.aurionpro.gsg_ipms.model.tripsearch.SeachRecord

data class LoginTripRequest(
		var emailId:String?=null,
		var password:String?=null){
	constructor() : this(null,null)
}

