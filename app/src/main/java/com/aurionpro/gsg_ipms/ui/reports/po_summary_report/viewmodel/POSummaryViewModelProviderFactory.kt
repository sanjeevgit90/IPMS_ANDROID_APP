package com.aurionpro.gsg_ipms.reports.po_summary_report.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.reports.po_summary_report.repository.POSummaryReportRepository

class POSummaryViewModelProviderFactory(
        val context: Context,
        val poSummaryReportRepository: POSummaryReportRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return POSummaryReportViewModel(context, poSummaryReportRepository) as T
    }
}