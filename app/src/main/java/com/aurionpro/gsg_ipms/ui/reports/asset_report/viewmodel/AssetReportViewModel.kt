package com.aurionpro.gsg_ipms.ui.reports.asset_report.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.common.AssetReportCommonResponseModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.AssetReportRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class AssetReportViewModel(var context: Context, private val repository: AssetReportRepository) : ViewModel() {

    val common: MutableLiveData<Resource1<AssetReportCommonResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource1<AssetReportCommonResponseModel>> {
        return common
    }

    fun callAssetReportApi(wiseReport: String, district: String?, state: String?) = viewModelScope.launch {
        safeCallAssetReportAPI(wiseReport, district, state)
    }

    private suspend fun safeCallAssetReportAPI(wiseReport: String, district: String?, state: String?) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                if (district != null && !district.equals("", ignoreCase = true)){
                    val response = repository.callAssetReport(token, wiseReport, district, state)

                    if (response.isSuccessful) {
                        response.body()?.let {
                            common.value = (Resource1.Success(AssetReportCommonResponseModel(ApiRequestReferralCode.GETASSETSCOUNT, list = it)))
                        }
                    } else
                        common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

                }
                else{
                    val response = repository.callAssetReport(token, wiseReport)

                    if (response.isSuccessful) {
                        response.body()?.let {
                            common.value = (Resource1.Success(AssetReportCommonResponseModel(ApiRequestReferralCode.GETASSETSCOUNT, list = it)))
                        }
                    } else
                        common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

                }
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