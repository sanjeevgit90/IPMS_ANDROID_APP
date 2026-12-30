package com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.common.PendingPaymentReportCommonResponseModel
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.request.PendingPaymentReportRequest
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.repository.PendingPaymentReportRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class PendingPaymentReportViewModel(var context: Context, private val repository: PendingPaymentReportRepository) : ViewModel() {

    val common: MutableLiveData<Resource1<PendingPaymentReportCommonResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource1<PendingPaymentReportCommonResponseModel>> {
        return common
    }

    fun callPendingPaymentApi(page: Int, size:Int, obj: PendingPaymentReportRequest) = viewModelScope.launch {
        safeCallPendingPaymentAPI(page, size, obj)
    }

    private suspend fun safeCallPendingPaymentAPI(page: Int, size:Int, obj: PendingPaymentReportRequest) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callPendingPayment(token, page, 5, obj)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(PendingPaymentReportCommonResponseModel(ApiRequestReferralCode.REPORT_PENDING_PAYMENT, response = it)))
                    }
                } else
                    common.value=(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

            } else
                common.value=(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value=(Resource1.Error(null, "Network Failure"))
                else -> common.value=(Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }
}