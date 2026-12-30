package com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.data.common.SupplierWiseCommonResponseModel
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.data.request.SupplierWiseRequest
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.repository.SupplierWiseReportRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class SupplierWiseReportViewModel(var context: Context, private val repository: SupplierWiseReportRepository) : ViewModel() {

    val common: MutableLiveData<Resource1<SupplierWiseCommonResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource1<SupplierWiseCommonResponseModel>> {
        return common
    }

    fun callPOInfo(id: String) = viewModelScope.launch {
        safePOInfo(id)
    }

    fun callSupplier(page: Int, size: Int, obj: SupplierWiseRequest) = viewModelScope.launch {
        safeCallSupplierAPIs(page, size, obj)
    }

    fun callAllServices(page: Int, size: Int, obj: SupplierWiseRequest) = viewModelScope.launch {
        safeCallAllAPIs(page, size, obj)
    }

    private suspend fun safeCallAllAPIs(page: Int, size: Int, obj: SupplierWiseRequest) {

        common.value = Resource1.Loading()

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.getProjectName(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(SupplierWiseCommonResponseModel(ApiRequestReferralCode.PROJECTSNAME, list = it)))
                    }
                } else {
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))
                }

                val party = repository.getParty(token)
                if (party.isSuccessful) {
                    party.body()?.let {
                        common.value = (Resource1.Success(SupplierWiseCommonResponseModel(ApiRequestReferralCode.GETALLPARTY, partyRes = it)))
                    }
                } else
                    common.postValue(Resource1.Error(party.errorBody()?.charStream(), "Server Error"))

                val supRep = repository.getSupplierReport(token, page, size, obj)
                if (supRep.isSuccessful) {
                    supRep.body()?.let {
                        common.value = (Resource1.Success(SupplierWiseCommonResponseModel(ApiRequestReferralCode.GETALL_SUPPLIER_REPORT, supRes = it)))
                    }
                } else
                    common.postValue(Resource1.Error(supRep.errorBody()?.charStream(), "Server Error"))


            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun safeCallSupplierAPIs(page: Int, size: Int, obj: SupplierWiseRequest) {
        common.value = Resource1.Loading()
        try {
            if (Utility.isConnectingToInternet(context)) {

                val supRep = repository.getSupplierReport(token, page, size, obj)
                if (supRep.isSuccessful) {
                    supRep.body()?.let {
                        common.value = (Resource1.Success(SupplierWiseCommonResponseModel(ApiRequestReferralCode.GETALL_SUPPLIER_REPORT, supRes = it)))
                    }
                } else
                    common.postValue(Resource1.Error(supRep.errorBody()?.charStream(), "Server Error"))


            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun safePOInfo(id: String) {
        common.value = Resource1.Loading()
        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.getPurchaseInfo(token, id)
                if (response.isSuccessful) {
                    response.body().let {
                        common.value = (Resource1.Success(SupplierWiseCommonResponseModel(ApiRequestReferralCode.GETPURCHASEORDERINFO, purchaseData = it)))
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