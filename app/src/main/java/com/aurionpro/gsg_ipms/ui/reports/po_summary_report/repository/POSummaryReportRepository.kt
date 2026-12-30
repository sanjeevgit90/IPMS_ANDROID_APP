package com.aurionpro.gsg_ipms.reports.po_summary_report.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.reports.po_summary_report.data.request.CategoryWiseRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.*
import com.aurionpro.gsg_ipms.ui.ticket_master.data.request.TicketCreationRequest
import okhttp3.MultipartBody
import org.json.JSONObject
import retrofit2.Response
import java.util.*

class POSummaryReportRepository(var activity: Activity) {

    suspend fun getProjectName(token:String?) = RetrofitInstance.api.getProjectName(token)
    suspend fun getCategory(token:String?) = RetrofitInstance.api.getCategory(token)
    suspend fun getProductData(token:String?) = RetrofitInstance.api.getProductData(token)
    suspend fun getCategoryReport(token:String?, catReq: CategoryWiseRequest) = RetrofitInstance.api.getCategoryReport(token, catReq)
    suspend fun getSubCategory(token:String?, pid: String) = RetrofitInstance.api.getSubCategory(token, pid)
    suspend fun getPurchaseInfo(token:String?, poid: String) = RetrofitInstance.api.getPurchaseOrderInfo(token, poid)

}