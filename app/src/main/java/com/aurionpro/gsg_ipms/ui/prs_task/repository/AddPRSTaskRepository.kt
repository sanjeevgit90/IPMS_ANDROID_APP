package com.aurionpro.gsg_ipms.ui.prs_task.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.model.prs.PRSTaskByIdDto
import com.aurionpro.gsg_ipms.model.prs.PRSTaskDto
import com.aurionpro.gsg_ipms.model.prs.PRSViewResultDto
import com.aurionpro.gsg_ipms.model.prs.PRSWorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.prs_master.data.request.PRSRequest
import com.aurionpro.gsg_ipms.ui.prs_task.data.request.PRSTaskRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.google.gson.JsonElement
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

class AddPRSTaskRepository(var activity: Activity) {
	suspend fun callTaskPRS(token:String?,pageno:Int, pagesize: Int, prsTaskRequest: PRSTaskRequest) = RetrofitInstance.api.getTaskPRS(token,prsTaskRequest)
	suspend fun callPRSTaskHisotyById(token:String?,prsid:String) = RetrofitInstance.api.getPRSTaskHisotyById(token,prsid)
	suspend fun callPRSView(token:String?,prsid:String) = RetrofitInstance.api.getPRSView(token,prsid)
	suspend fun callPRSTaskById(token:String?,taskid:String) = RetrofitInstance.api.getPRSTaskById(token,taskid)
	suspend fun callupdatePRSTask(token:String?,prsTaskByIdDto:PRSTaskByIdDto) = RetrofitInstance.api.updatePRSTask(token,prsTaskByIdDto)
	suspend fun callAllprsHistoryTasks(token:String?,pageno:Int, pagesize: Int, prsTaskRequest: PRSTaskRequest) = RetrofitInstance.api.getAllprsHistoryTasks(token,pageno,pagesize,prsTaskRequest)
	
	
}