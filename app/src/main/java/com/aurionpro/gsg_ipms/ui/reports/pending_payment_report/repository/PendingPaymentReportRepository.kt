package com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.request.PendingPaymentReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.POPeriodicReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.TicketMisRequest

class PendingPaymentReportRepository(var activity: Activity) {

    suspend fun callPendingPayment(token: String?, page: Int, size:Int, obj: PendingPaymentReportRequest) = RetrofitInstance.api.getPendingPayment(token, page, size, obj)


}