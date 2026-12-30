package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.POPeriodicReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.TicketMisRequest

class POPeriodicReportRepository(var activity: Activity) {

    suspend fun callProjectVendorReport(token: String?, page: Int, size: Int, obj: POPeriodicReportRequest) = RetrofitInstance.api.getProjectVendorReport(token, page, size, obj)


}