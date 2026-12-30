package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.TicketAgingRequest

class TicketAgingRepository(var activity: Activity) {

    suspend fun callTicketAging(token: String?, page: Int, size: Int, obj: TicketAgingRequest) = RetrofitInstance.api.getTicketAging(token, page, size, obj)
    suspend fun callManager(token:String?) = RetrofitInstance.api.getManager(token)
    suspend fun callViewTicket(token:String?, tid: String) = RetrofitInstance.api.getViewTicket(token, tid)
    suspend fun callProject(token:String?) = RetrofitInstance.api.getProjectName(token)
    suspend fun callTicketCategory(token:String?) = RetrofitInstance.api.getTicketCategory(token)
    suspend fun callTicketSubCategory(token:String?, category: String) = RetrofitInstance.api.getTicketSubCategory(token, category)

}