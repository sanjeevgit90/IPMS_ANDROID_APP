package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.TicketAgingRepository

class TicketAgingViewModelProviderFactory(
        val context: Context,
        val ticketAgingRepository: TicketAgingRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return TicketAgingViewModel(context, ticketAgingRepository) as T
    }
}