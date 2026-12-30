package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.POStatusReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.TicketMisRequest

class POStatusReportRepository(var activity: Activity) {

    suspend fun callProject(token: String?) = RetrofitInstance.api.getProjectName(token)
    suspend fun callApprovalCount(token: String?, pid: String) = RetrofitInstance.api.getApprovalCount(token, pid)

    suspend fun callApprovalReport(token: String?, page: Int, size: Int, obj: POStatusReportRequest) = RetrofitInstance.api.getApprovalReport(token, page, size, obj)
    suspend fun callPurchaseOrderInfo(token: String?, poid: String) = RetrofitInstance.api.getPurchaseOrderInfo(token, poid)
}