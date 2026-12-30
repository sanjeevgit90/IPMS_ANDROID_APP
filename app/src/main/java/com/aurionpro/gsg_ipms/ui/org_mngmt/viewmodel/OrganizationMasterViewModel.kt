package com.aurionpro.gsg_ipms.ui.org_mngmt.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.org_mngmt.data.common.OrganizationMasterCommonResponseModel
import com.aurionpro.gsg_ipms.ui.org_mngmt.data.request.OrganizationMasterRequest
import com.aurionpro.gsg_ipms.ui.org_mngmt.repository.OrganizationMasterRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class OrganizationMasterViewModel(var context: Context, private val repository: OrganizationMasterRepository) : ViewModel() {

    val common: MutableLiveData<Resource1<OrganizationMasterCommonResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource1<OrganizationMasterCommonResponseModel>> {
        return common
    }

    fun callGetOrganizationMasterApi() = viewModelScope.launch {
        safeCallOrganizationMasterAPI()
    }

    fun callPostOrganizationApi(obj: OrganizationMasterRequest) = viewModelScope.launch {
        safeCallPostOrganizationAPI(obj)
    }

    fun callPutOrganizationApi(obj: OrganizationMasterRequest) = viewModelScope.launch {
        safeCallPutOrganizationAPI(obj)
    }

    fun callDeleteOrganizationApi(id: String) = viewModelScope.launch {
        safeCallDeleteOrganizationAPI(id)
    }

    private suspend fun safeCallOrganizationMasterAPI() {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callOrganizationMaster(token)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(OrganizationMasterCommonResponseModel(ApiRequestReferralCode.ORGANIZATION_GETALL, list = it)))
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

    private suspend fun safeCallPostOrganizationAPI(obj: OrganizationMasterRequest) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callPostOrganization(token, obj)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(OrganizationMasterCommonResponseModel(ApiRequestReferralCode.ORGANIZATION_ADD_EDIT)))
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

    private suspend fun safeCallPutOrganizationAPI(obj: OrganizationMasterRequest) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callPutOrganization(token, obj)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(OrganizationMasterCommonResponseModel(ApiRequestReferralCode.ORGANIZATION_ADD_EDIT)))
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

    private suspend fun safeCallDeleteOrganizationAPI(id: String) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callDeleteOrganizationMaster(token, id)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(OrganizationMasterCommonResponseModel(ApiRequestReferralCode.ORGANIZATION_DELETE)))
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