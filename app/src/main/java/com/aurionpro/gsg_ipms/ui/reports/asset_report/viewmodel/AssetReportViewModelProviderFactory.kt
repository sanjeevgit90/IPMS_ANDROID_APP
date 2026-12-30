package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.reports.asset_report.viewmodel.AssetReportViewModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.AssetReportRepository

class AssetReportViewModelProviderFactory(
        val context: Context,
        val assetReportRepository: AssetReportRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AssetReportViewModel(context, assetReportRepository) as T
    }
}