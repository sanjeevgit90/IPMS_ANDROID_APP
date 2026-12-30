package com.aurionpro.gsg_ipms.ui.ticket_master.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.ticket_master.repository.AddTicketRepository

class TicketDetailsViewModelProviderFactory(
        val context: Context,
        val addTicketRepository: AddTicketRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return TicketDetailsViewModel(context, addTicketRepository) as T
    }
}