package com.aurionpro.gsg_ipms.ui.prs_master.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.model.prs.PRSViewResultDto
import com.aurionpro.gsg_ipms.model.prs.PRSWorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.prs_master.data.request.PRSRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

class AddPRSMasterRepository(var activity: Activity) {
	suspend fun callSearchPRS(token:String?,pageno:Int, pagesize: Int, prsRequest: PRSRequest) = RetrofitInstance.api.getSearchPRS(token,pageno,pagesize,prsRequest)
	suspend fun callPRSTaskHisotyById(token:String?,prsid:String) = RetrofitInstance.api.getPRSTaskHisotyById(token,prsid)
	suspend fun callPRSView(token:String?,prsid:String) = RetrofitInstance.api.getPRSView(token,prsid)
	
}