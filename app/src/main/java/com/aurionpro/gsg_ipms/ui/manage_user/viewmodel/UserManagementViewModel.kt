package com.aurionpro.gsg_ipms.ui.manage_user.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.manage_user.data.common.UserManagementCommonResponseModel
import com.aurionpro.gsg_ipms.ui.manage_user.data.request.UserManagementRequest
import com.aurionpro.gsg_ipms.ui.manage_user.repository.UserManagementRepository
import com.aurionpro.gsg_ipms.ui.ticket_master.data.CommonListResponseModel
import com.aurionpro.gsg_ipms.utility.Resource
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class UserManagementViewModel(var context: Context, private val repository: UserManagementRepository) : ViewModel() {

    val common: MutableLiveData<Resource1<UserManagementCommonResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource1<UserManagementCommonResponseModel>> {
        return common
    }

    fun callUserProfileByFilterAPI(page: Int, size: Int, obj: UserManagementRequest) = viewModelScope.launch {
        safeCallUserProfileByFilterAPI(page, size, obj)
    }

    fun callAllUserMgntAPI(page: Int, size: Int, obj: UserManagementRequest) = viewModelScope.launch {
        safeCallAllUserMgntAPI(page, size, obj)
    }

    fun callOrganizationApi() = viewModelScope.launch {
        safeCallOrganizationAPI()
    }

    fun callDepartmentApi() = viewModelScope.launch {
        safeCallDepartmentAPI()
    }

    fun callRoleListAPI() = viewModelScope.launch {
        safeCallRoleListAPI()
    }

    fun callDeleteUserProfileAPI(id: String) = viewModelScope.launch {
        safeCallDeleteUserProfileAPI(id)
    }

    fun callUnlockProfileApi(id: String) = viewModelScope.launch {
        safeCallUnlockProfileAPI(id)
    }

    fun callLockProfileApi(id: String) = viewModelScope.launch {
        safeCallLockProfileAPI(id)
    }

    fun callUserProfileApi(id: String) = viewModelScope.launch {
        safeCallUserProfileAPI(id)
    }

    fun callDistrictApi(state: String) = viewModelScope.launch {
        safeDistrictAPIs(state)
    }

    fun callStateApi() = viewModelScope.launch {
        safeStateAPIs()
    }

    private suspend fun safeCallAllUserMgntAPI(page: Int, size: Int, obj: UserManagementRequest) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callUserProfileByFilter(token, page, size, obj)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.GETALL_USERPROFILE, userProfile = it)))
                    }
                } else
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

                val responseDept = repository.callDepartmentName(token)

                if (responseDept.isSuccessful) {
                    responseDept.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.GETDEPARTMENT, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseDept.errorBody()?.charStream(), "Server Error"))

                val responseRole = repository.callRoleList(token)

                if (responseRole.isSuccessful) {
                    responseRole.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.GET_ALL_ROLE_LIST, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseRole.errorBody()?.charStream(), "Server Error"))

                val responseOrg = repository.callOrganization(token)

                if (responseOrg.isSuccessful) {
                    responseOrg.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.GETORGANIZATION, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseOrg.errorBody()?.charStream(), "Server Error"))

            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun safeCallUserProfileByFilterAPI(page: Int, size: Int, obj: UserManagementRequest) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callUserProfileByFilter(token, page, size, obj)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.GETALL_USERPROFILE, userProfile = it)))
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

    private suspend fun safeCallDepartmentAPI() {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val responseDept = repository.callDepartmentName(token)

                if (responseDept.isSuccessful) {
                    responseDept.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.GETDEPARTMENT, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseDept.errorBody()?.charStream(), "Server Error"))

            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun safeCallRoleListAPI() {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val responseRole = repository.callRoleList(token)

                if (responseRole.isSuccessful) {
                    responseRole.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.GET_ALL_ROLE_LIST, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseRole.errorBody()?.charStream(), "Server Error"))

            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun safeCallOrganizationAPI() {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val responseOrg = repository.callOrganization(token)
                if (responseOrg.isSuccessful) {
                    responseOrg.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.GETORGANIZATION, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseOrg.errorBody()?.charStream(), "Server Error"))

            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun safeCallUserProfileAPI(id: String) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callUserProfile(token, id)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.GETPROFILE_BYID, userProfileByFilter = it)))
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

    private suspend fun safeCallDeleteUserProfileAPI(id: String) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callDeleteUserProfile(token, id)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.DELETE_PROFILE)))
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

    private suspend fun safeCallUnlockProfileAPI(id: String) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callUnlockProfile(token, id)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.UNLOCK_PROFILE)))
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

    private suspend fun safeCallLockProfileAPI(id: String) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callLockProfile(token, id)

                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.LOCK_PROFILE)))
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

    private suspend fun safeDistrictAPIs(state: String) {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callDistrict(token, state)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.GETALLDISTRICT, list = it)))
                    }
                } else {
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(),"Server Error"))
                }
            } else {
                common.postValue(Resource1.Error(null,"No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null,"Network Failure"))
                else -> common.postValue(Resource1.Error(null," Error ${t.message}"))
            }
        }
    }

    private suspend fun safeStateAPIs() {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callState(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource1.Success(UserManagementCommonResponseModel(ApiRequestReferralCode.GETALL_STATE, list = it)))
                    }
                } else {
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(),"Server Error"))
                }
            } else {
                common.postValue(Resource1.Error(null,"No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null,"Network Failure"))
                else -> common.postValue(Resource1.Error(null," Error ${t.message}"))
            }
        }
    }
}