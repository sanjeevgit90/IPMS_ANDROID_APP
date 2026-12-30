package com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.data.request.SupplierWiseRequest

class SupplierWiseReportRepository(var activity: Activity) {

    suspend fun getProjectName(token: String?) = RetrofitInstance.api.getProjectName(token)
    suspend fun getParty(token: String?) = RetrofitInstance.api.getParty(token)
    suspend fun getSupplierReport(token: String?, page: Int, size: Int, obj: SupplierWiseRequest) = RetrofitInstance.api.getSupplierReport(token, page, size, obj)
    suspend fun getPurchaseInfo(token: String?, poid: String) = RetrofitInstance.api.getPurchaseOrderInfo(token, poid)

}