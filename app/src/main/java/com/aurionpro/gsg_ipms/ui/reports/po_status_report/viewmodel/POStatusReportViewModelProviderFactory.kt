package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.POStatusReportRepository
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.TicketMisRepository

class POStatusReportViewModelProviderFactory(
        val context: Context,
        val poStatusReportRepository: POStatusReportRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return POStatusReportViewModel(context, poStatusReportRepository) as T
    }
}