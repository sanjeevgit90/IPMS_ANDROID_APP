package com.aurionpro.gsg_ipms.reports.po_summary_report.viewmodel

import android.content.Context
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.reports.po_summary_report.data.common.POSummaryReportCommonResponseModel
import com.aurionpro.gsg_ipms.reports.po_summary_report.data.request.CategoryWiseRequest
import com.aurionpro.gsg_ipms.reports.po_summary_report.repository.POSummaryReportRepository
import com.aurionpro.gsg_ipms.utility.Resource
import com.aurionpro.gsg_ipms.utility.Resource.Error
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class POSummaryReportViewModel(var context: Context, private val repository: POSummaryReportRepository) : ViewModel() {
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
    val common: MutableLiveData<Resource<POSummaryReportCommonResponseModel>> = MutableLiveData()
    val sharedPreferenceManager: SharedPreferenceManager? = SharedPreferenceManager.instance

    fun callServices() = viewModelScope.launch {
        safeCallAPIs()
    }

    fun callCategoryWiseAPI(catReq: CategoryWiseRequest) = viewModelScope.launch {
        safeCategoryWiseAPI(catReq)
    }

    fun callSubCategoryAPI(pid: String) = viewModelScope.launch {
        safeSubCategoryAPI(pid)
    }

    fun callPurchaseInfoAPI(poid: String) = viewModelScope.launch {
        safePurchaseInfoAPI(poid)
    }

    private suspend fun safeCallAPIs() {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.getProjectName(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value= (Resource.Success(POSummaryReportCommonResponseModel(ApiRequestReferralCode.PROJECTSNAME, it, null)))
                    }
                } else {
                    common.postValue(Error("Server Error"+response.errorBody().toString()))
                }

                val catResponse = repository.getCategory(token)
                if (catResponse.isSuccessful) {
                    catResponse.body()?.let {
                        common.value= (Resource.Success(POSummaryReportCommonResponseModel(ApiRequestReferralCode.PO_GETALLCATEGORY, it, null)))
                    }
                } else {
                    common.postValue(Error("Server Error"+catResponse.errorBody().toString()))
                }

                val productDataResponse = repository.getProductData(token)
                if (productDataResponse.isSuccessful) {
                    productDataResponse.body()?.let {
                        common.value= (Resource.Success(POSummaryReportCommonResponseModel(ApiRequestReferralCode.GETALLPRODUCTDATA, it, null)))
                    }
                } else {
                    common.postValue(Error("Server Error"+productDataResponse.errorBody().toString()))
                }
            } else {
                common.postValue(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Error("Network Failure"))
                else -> common.postValue(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safeSubCategoryAPI(cid: String) {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.getSubCategory(token, cid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value= (Resource.Success(POSummaryReportCommonResponseModel(ApiRequestReferralCode.GETSUBALLCATEGORY, it)))
                    }
                } else {
                    common.postValue(Error("Server Error"))
                }
            } else {
                common.postValue(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Error("Network Failure"))
                else -> common.postValue(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safeCategoryWiseAPI(cid: CategoryWiseRequest) {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.getCategoryReport(token, cid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value= (Resource.Success(POSummaryReportCommonResponseModel(ApiRequestReferralCode.REPORT_GET_CAT_WISE_REPORT, catRes =  it)))
                    }
                } else {
                    common.postValue(Error("Server Error"))
                }
            } else {
                common.postValue(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Error("Network Failure"))
                else -> common.postValue(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safePurchaseInfoAPI(poid: String) {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.getPurchaseInfo(token, poid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value= (Resource.Success(POSummaryReportCommonResponseModel(ApiRequestReferralCode.GETPURCHASEORDERINFO, purchaseData =  it)))
                    }
                } else {
                    common.postValue(Error("Server Error"))
                }
            } else {
                common.postValue(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Error("Network Failure"))
                else -> common.postValue(Error("Conversion Error ${t.message}"))
            }
        }
    }
}