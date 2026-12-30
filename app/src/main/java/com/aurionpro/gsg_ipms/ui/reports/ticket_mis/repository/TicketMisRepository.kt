package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.TicketMisRequest

class TicketMisRepository(var activity: Activity) {

    suspend fun callTicketMis(token: String?, page: Int, size: Int, obj: TicketMisRequest) = RetrofitInstance.api.getTicketMis(token, page, size, obj)
    suspend fun callManager(token:String?) = RetrofitInstance.api.getManager(token)
    suspend fun callViewTicket(token:String?, tid: String) = RetrofitInstance.api.getViewTicket(token, tid)
    suspend fun callProject(token:String?) = RetrofitInstance.api.getProjectName(token)
    suspend fun callTicketCategory(token:String?) = RetrofitInstance.api.getTicketCategory(token)

}