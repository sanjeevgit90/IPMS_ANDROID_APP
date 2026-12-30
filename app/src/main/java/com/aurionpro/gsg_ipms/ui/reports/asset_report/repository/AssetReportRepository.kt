package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.TicketMisRequest

class AssetReportRepository(var activity: Activity) {

    suspend fun callAssetReport(token: String?, wiseReport: String, district: String?, state: String?) = RetrofitInstance.api.getAssetReport(token,wiseReport, district, state)
    suspend fun callAssetReport(token: String?, wiseReport: String) = RetrofitInstance.api.getAssetReport(token, wiseReport)
}