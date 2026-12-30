package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.reports.asset_report.viewmodel.POPeriodicReportViewModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.POPeriodicReportRepository

class POPeriodicReportViewModelProviderFactory(
        val context: Context,
        val poPeriodicReportRepository: POPeriodicReportRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return POPeriodicReportViewModel(context, poPeriodicReportRepository) as T
    }
}