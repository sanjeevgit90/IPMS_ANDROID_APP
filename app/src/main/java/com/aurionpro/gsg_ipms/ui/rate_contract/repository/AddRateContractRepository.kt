package com.aurionpro.gsg_ipms.ui.rate_contract.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.rate_contract.data.request.RCRequest

class AddRateContractRepository(var activity: Activity) {
	suspend fun callProject(token:String?) = RetrofitInstance.api.getProjectName(token)
	suspend fun callDepartment(token:String?) = RetrofitInstance.api.getDepartmentName(token)
	suspend fun callparty(token:String?) = RetrofitInstance.api.getparty(token)
	suspend fun callSearchRC(token:String?,pageno:Int, pagesize: Int, rcRequest: RCRequest) = RetrofitInstance.api.getSearchRc(token,pageno,pagesize,rcRequest)
}