package com.aurionpro.gsg_ipms.ui.reports.asset_report.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.common.POPeriodicReportCommonResponseModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.POPeriodicReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.POPeriodicReportRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class POPeriodicReportViewModel(var context: Context, private val repository: POPeriodicReportRepository) : ViewModel() {

    val common: MutableLiveData<Resource1<POPeriodicReportCommonResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource1<POPeriodicReportCommonResponseModel>> {
        return common
    }

    fun callProjectVendorReportApi(page: Int, size: Int, obj: POPeriodicReportRequest) = viewModelScope.launch {
        safeCallProjectVendorReportAPI(page, size, obj)
    }

    private suspend fun safeCallProjectVendorReportAPI(page: Int, size: Int, obj: POPeriodicReportRequest) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callProjectVendorReport(token, page, size, obj)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(POPeriodicReportCommonResponseModel(ApiRequestReferralCode.GETPROJECT_VENDOR_WISEREPORT, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }
}