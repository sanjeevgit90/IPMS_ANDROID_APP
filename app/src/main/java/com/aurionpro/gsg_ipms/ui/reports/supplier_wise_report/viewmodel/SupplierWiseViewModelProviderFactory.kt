package com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.repository.SupplierWiseReportRepository

class SupplierWiseViewModelProviderFactory(
        val context: Context,
        val poSummaryReportRepository: SupplierWiseReportRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return SupplierWiseReportViewModel(context, poSummaryReportRepository) as T
    }
}