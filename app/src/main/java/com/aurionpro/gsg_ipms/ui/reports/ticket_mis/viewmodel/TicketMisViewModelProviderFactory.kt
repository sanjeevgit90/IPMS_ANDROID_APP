package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.TicketMisRepository

class TicketMisViewModelProviderFactory(
        val context: Context,
        val poSummaryReportRepository: TicketMisRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return TicketMisViewModel(context, poSummaryReportRepository) as T
    }
}