package com.aurionpro.gsg_ipms.ui.home.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.model.dashboard.DashboardAssetCountDto
import com.aurionpro.gsg_ipms.model.menu.DashboardCountDto
import com.aurionpro.gsg_ipms.model.prs.PRSViewResultDto
import com.aurionpro.gsg_ipms.model.prs.PRSWorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.prs_master.data.request.PRSRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path

class DashboardRepository(var activity: Activity) {
	suspend fun calltTaskCount(token:String?) = RetrofitInstance.api.getTaskCount(token)
	suspend fun callDashboardCount(token:String?) = RetrofitInstance.api.getDashboardCount(token)
	
}