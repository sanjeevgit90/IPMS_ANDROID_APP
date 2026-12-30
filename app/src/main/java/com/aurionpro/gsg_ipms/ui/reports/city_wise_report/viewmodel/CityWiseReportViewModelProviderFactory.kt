package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.CityWiseReportRepository
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.TicketMisRepository

class CityWiseReportViewModelProviderFactory(
        val context: Context,
        val cityWiseReportRepository: CityWiseReportRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return CityWiseReportViewModel(context, cityWiseReportRepository) as T
    }
}