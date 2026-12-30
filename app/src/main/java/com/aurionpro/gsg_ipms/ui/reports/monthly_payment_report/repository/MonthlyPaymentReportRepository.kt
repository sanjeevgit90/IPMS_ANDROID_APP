package com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reports.monthly_payment_report.data.request.MonthlyPaymentReportRequest
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.request.PendingPaymentReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.POPeriodicReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.TicketMisRequest

class MonthlyPaymentReportRepository(var activity: Activity) {

    suspend fun callMonthlyPayment(token: String?, page: Int, size: Int, obj: MonthlyPaymentReportRequest) = RetrofitInstance.api.getMonthlyPayment(token, page, size, obj)


}