package com.aurionpro.gsg_ipms.network.retrofit.errorResponse

data class ErrorWithStatus(var timestamp:String,var status:String,var error:String,var message:String,var path:String,)

//{"timestamp":"2021-04-05T15:20:51.344+0000","status":500,"error":"Internal Server Error","message":"JWT expired at 2021-04-03T19:19:01Z. Current time: 2021-04-05T20:50:51Z, a difference of 178310344 		milliseconds.  Allowed clock skew: 0 milliseconds.","path":"/ipms/ipms/potask/getpohistorybyid/141567"}