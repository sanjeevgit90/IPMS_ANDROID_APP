package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.common.CityWiseCommonResponseModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.CityWiseReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.CityWiseReportRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class CityWiseReportViewModel(var context: Context, private val repository: CityWiseReportRepository) : ViewModel() {

    val common: MutableLiveData<Resource1<CityWiseCommonResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource1<CityWiseCommonResponseModel>> {
        return common
    }

    fun callAllCityApi() = viewModelScope.launch {
        safeCallAllCityAPI()
    }

    fun callActiveCityApi(id: String) = viewModelScope.launch {
        safeCallActiveCityAPI(id)
    }

    fun callAssetByIdApi(id: String) = viewModelScope.launch {
        safeCallAssetByIdAPI(id)
    }

    fun callLocationByCityApi(loc: String) = viewModelScope.launch {
        safeCallLocationByCityAPI(loc)
    }

    fun callAssetByLocationApi(page: Int, size: Int, obj: CityWiseReportRequest) = viewModelScope.launch {
        safeCallAssetByLocationAPI(page, size, obj)
    }

    private suspend fun safeCallAllCityAPI() {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callAllCity(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CityWiseCommonResponseModel(ApiRequestReferralCode.GETALLCITYLIST, list = it)))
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

    private suspend fun safeCallAssetByIdAPI(id: String) {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callAssetById(token, id)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CityWiseCommonResponseModel(ApiRequestReferralCode.GETASSETBYID, locationById = it)))
                    }
                } else
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, "Unknown Error ${t.message}"))
            }
        }
    }

    private suspend fun safeCallLocationByCityAPI(loc: String) {

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callActiveLocationFromCity(token, loc)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CityWiseCommonResponseModel(ApiRequestReferralCode.GETLOCATIONBYCITY, list = it)))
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

    private suspend fun safeCallActiveCityAPI(tid: String) {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callActiveCity(token, tid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CityWiseCommonResponseModel(ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT, list = it)))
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

    private suspend fun safeCallAssetByLocationAPI(page: Int, size: Int, obj: CityWiseReportRequest) {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callAssetByFilter(token, page, size, obj)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CityWiseCommonResponseModel(ApiRequestReferralCode.GETASSETBYLOCALTION, assetLocationDetails = it)))
                    }
                } else
                    common.value = (Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

            } else
                common.value = (Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value = (Resource1.Error(null, "Network Failure"))
                else -> common.value = (Resource1.Error(null, "Unknown Error ${t.message}"))
            }
        }
    }
}