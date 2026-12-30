package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.common.POStatusReportCommonResponseModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.POStatusReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.TicketMisRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.POStatusReportRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class POStatusReportViewModel(var context: Context, private val repository: POStatusReportRepository) : ViewModel() {

    val common: MutableLiveData<Resource1<POStatusReportCommonResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource1<POStatusReportCommonResponseModel>> {
        return common
    }

    fun callApprovalReportApi(page: Int, size: Int, obj: POStatusReportRequest) = viewModelScope.launch {
        safeCallApprovalReportAPI(page, size, obj)
    }

    fun callApprovalCountApi(pid: String) = viewModelScope.launch {
        safeApprovalCountAPI(pid)
    }

    fun callProjectNameApi() = viewModelScope.launch {
        safeCallProjectNameAPI()
    }

    fun callPurchaseOrderApi(poid: String) = viewModelScope.launch {
        safeCallPurchaseOrderAPI(poid)
    }

    private suspend fun safeCallProjectNameAPI() {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val responseProj = repository.callProject(token)
                if (responseProj.isSuccessful) {
                    responseProj.body()?.let {
                        common.value = (Resource1.Success(POStatusReportCommonResponseModel(ApiRequestReferralCode.PROJECTSNAME, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseProj.errorBody()?.charStream(), "Server Error"))

            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, "Conversion Error"))
            }
        }
    }

    private suspend fun safeApprovalCountAPI(pid: String) {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val responseProj = repository.callApprovalCount(token, pid)
                if (responseProj.isSuccessful) {
                    responseProj.body()?.let {
                        common.value = (Resource1.Success(POStatusReportCommonResponseModel(ApiRequestReferralCode.REPORT_GETAPPROVAL_COUNT, approvalCount = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseProj.errorBody()?.charStream(), "Server Error"))

            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, "Conversion Error"))
            }
        }
    }

    private suspend fun safeCallApprovalReportAPI(page: Int, size: Int, obj: POStatusReportRequest) {

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callApprovalReport(token, page, size, obj)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(POStatusReportCommonResponseModel(ApiRequestReferralCode.REPORT_GETALLAPPROVAL_REPORT, approvalReport = it)))
                    }
                } else
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, "Conversion Error"))
            }
        }
    }

    private suspend fun safeCallPurchaseOrderAPI(poid: String) {

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callPurchaseOrderInfo(token, poid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(POStatusReportCommonResponseModel(ApiRequestReferralCode.GETPURCHASEORDERINFO, purchaseOrder = it)))
                    }
                } else
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, "Conversion Error"))
            }
        }
    }
}