package com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.repository.MonthlyPaymentReportRepository
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.repository.PendingPaymentReportRepository

class MonthlyPaymentReportViewModelProviderFactory(
        val context: Context,
        val monthlyPaymentReportRepository: MonthlyPaymentReportRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MonthlyPaymentReportViewModel(context, monthlyPaymentReportRepository) as T
    }
}