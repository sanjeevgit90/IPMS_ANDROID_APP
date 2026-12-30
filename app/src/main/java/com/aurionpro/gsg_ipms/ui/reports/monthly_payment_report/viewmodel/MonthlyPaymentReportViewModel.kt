package com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.reports.monthly_payment_report.data.request.MonthlyPaymentReportRequest
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.common.MonthlyPaymentReportCommonResponseModel
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.common.PendingPaymentReportCommonResponseModel
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.request.PendingPaymentReportRequest
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.repository.MonthlyPaymentReportRepository
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.repository.PendingPaymentReportRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class MonthlyPaymentReportViewModel(var context: Context, private val repository: MonthlyPaymentReportRepository) : ViewModel() {

    val common: MutableLiveData<Resource1<MonthlyPaymentReportCommonResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource1<MonthlyPaymentReportCommonResponseModel>> {
        return common
    }

    fun callMonthlyPaymentApi(page: Int, size: Int, obj: MonthlyPaymentReportRequest) = viewModelScope.launch {
        safeCallMonthlyPaymentAPI(page, size, obj)
    }

    private suspend fun safeCallMonthlyPaymentAPI(page: Int, size: Int, obj: MonthlyPaymentReportRequest) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callMonthlyPayment(token, page, size, obj)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(MonthlyPaymentReportCommonResponseModel(ApiRequestReferralCode.GETMONTHLTY_WISE_PAYMENT_REPORT, response = it)))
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