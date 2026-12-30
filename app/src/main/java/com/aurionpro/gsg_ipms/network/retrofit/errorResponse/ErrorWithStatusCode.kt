package com.aurionpro.gsg_ipms.network.retrofit.errorResponse

data class ErrorWithStatusCode(var statusCode:String,val errorMessage:String,var errorDetail:List<String>,var pathUrl:String,var errorTimeStamp:String)
/*
"Error": {
	"statusCode": "INTERNAL_SERVER_ERROR",
	"errorMessage": "Internal Error",
	"errorDetail": ["Illegal char <\"> at index 36: D:\\tomcat9\\ipms-erp-test-server\\bin\\\"http:\\ipmstest.aurionpro.com\\uploadFile\\Purchase Order\\Task Attachments\\poimage\\dfd4dc6d-a62b-4c5b-809c-ba1ebb38e6d5-1617446096177.jpg\""],
	"pathUrl": "uri=/ipms/fileupload/deletefile",
	"errorTimeStamp": 1617448640398
}*/
/*
{"statusCode":"INTERNAL_SERVER_ERROR",
	"errorMessage":"Internal Error",
	"errorDetail":["Access is denied"],
	"pathUrl":"uri=/ipms/ipms/userprofile/admin",
	"errorTimeStamp":1618344453897}*/
