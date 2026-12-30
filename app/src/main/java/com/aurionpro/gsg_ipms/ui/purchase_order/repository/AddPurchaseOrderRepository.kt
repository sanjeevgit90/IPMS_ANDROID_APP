package com.aurionpro.gsg_ipms.ui.purchase_order.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest

class AddPurchaseOrderRepository(var activity: Activity) {
	suspend fun callProject(token:String?) = RetrofitInstance.api.getProjectName(token)
	suspend fun callDepartment(token:String?) = RetrofitInstance.api.getDepartmentName(token)
	suspend fun callOrganization(token:String?) = RetrofitInstance.api.getOrganization(token)
	suspend fun callparty(token:String?) = RetrofitInstance.api.getparty(token)
	suspend fun callSearchPo(token:String?,pageno:Int, pagesize: Int, poRequest:PoRequest) = RetrofitInstance.api.getSearchPO(token,pageno,pagesize,poRequest)
}