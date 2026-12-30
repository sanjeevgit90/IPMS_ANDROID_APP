package com.aurionpro.gsg_ipms.ui.manage_user.viewmodel

import android.content.Context
import android.graphics.Bitmap
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.manage_user.data.common.AddUserCommonResponseModel
import com.aurionpro.gsg_ipms.ui.manage_user.data.common.UserManagementCommonResponseModel
import com.aurionpro.gsg_ipms.ui.manage_user.data.request.UserManagementRequest
import com.aurionpro.gsg_ipms.ui.manage_user.data.request.adduser.AddUserRequest
import com.aurionpro.gsg_ipms.ui.manage_user.data.respose.AddUserResponse
import com.aurionpro.gsg_ipms.ui.manage_user.repository.AddUserRepository
import com.aurionpro.gsg_ipms.ui.manage_user.repository.UserManagementRepository
import com.aurionpro.gsg_ipms.ui.ticket_master.data.CommonListResponseModel
import com.aurionpro.gsg_ipms.utility.Resource
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class AddUserViewModel(var context: Context, private val repository: AddUserRepository) : ViewModel() {

    val common: MutableLiveData<Resource1<AddUserCommonResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource1<AddUserCommonResponseModel>> {
        return common
    }

    fun callAllAddUserAPI() = viewModelScope.launch {
        safeCallAllAddUserAPI()
    }

    fun callOrganizationApi() = viewModelScope.launch {
        safeCallOrganizationAPI()
    }

    fun callRoleListAPI() = viewModelScope.launch {
        safeCallRoleListAPI()
    }

    fun callManagerAPI() = viewModelScope.launch {
        safeCallManagerAPI()
    }

    fun callEditUserProfileApi(obj: GetProfileResponse) = viewModelScope.launch {
        safeCallEditUserProfileAPI(obj)
    }

    fun callDistrictApi(state: String) = viewModelScope.launch {
        safeDistrictAPIs(state)
    }

    fun callStateApi() = viewModelScope.launch {
        safeStateAPIs()
    }

    fun callUploadPhotoApi(obj: Bitmap) = viewModelScope.launch {
        safeUploadPhoto(obj)
    }

    fun callDepartmentAPI() = viewModelScope.launch {
        safeCallDepartmentAPI()
    }

    fun callUserApi(obj: AddUserRequest) = viewModelScope.launch {
        safeCallUserAPI(obj)
    }

    private suspend fun safeCallAllAddUserAPI() {
//        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callState(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.GETALL_STATE, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

                val responseDept = repository.callDepartment(token)
                if (responseDept.isSuccessful) {
                    responseDept.body()?.let {
                        common.value = (Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.GETDEPARTMENT, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseDept.errorBody()?.charStream(), "Server Error"))

                val responseRole = repository.callRole(token)
                if (responseRole.isSuccessful) {
                    responseRole.body()?.let {
                        common.value = (Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.GET_ALL_ROLE_LIST, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseRole.errorBody()?.charStream(), "Server Error"))

                val responseOrg = repository.callOrganization(token)
                if (responseOrg.isSuccessful) {
                    responseOrg.body()?.let {
                        common.value = (Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.GETORGANIZATION, list = it)))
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

    private suspend fun safeCallManagerAPI() {
//        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callManager(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.GETMANAGER, list = it)))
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
//        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callDepartment(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.GETDEPARTMENT, list = it)))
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

    private suspend fun safeCallEditUserProfileAPI(obj: GetProfileResponse) {
//        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val responseDept = repository.callEditUserProfile(token, obj)

                if (responseDept.isSuccessful) {
                    responseDept.body()?.let {
                        common.value = (Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.EDITUSER)))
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

    private suspend fun safeCallUserAPI(obj: AddUserRequest) {
        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val responseRole = repository.callUser(obj)

                if (responseRole.isSuccessful) {
                    responseRole.body()?.let {
                        common.value = (Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.USER)))
                    }
                } else
                    common.value = (Resource1.Error(responseRole.errorBody()?.charStream(), "Server Error ${responseRole.message()}"))

            } else
                common.value = (Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value = (Resource1.Error(null, "Network Failure"))
                else -> common.value = (Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun safeCallRoleListAPI() {
//        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val responseRole = repository.callRole(token)

                if (responseRole.isSuccessful) {
                    responseRole.body()?.let {
                        common.value = (Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.USER, list = it)))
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
//        common.value = (Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val responseOrg = repository.callOrganization(token)
                if (responseOrg.isSuccessful) {
                    responseOrg.body()?.let {
                        common.value = (Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.GETORGANIZATION, list = it)))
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

    private suspend fun safeDistrictAPIs(state: String) {
//        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callDistrict(token, state)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.GETALLDISTRICT, list = it)))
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
//        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callState(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.GETALL_STATE, list = it)))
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

    private suspend fun safeUploadPhoto(obj: Bitmap) {
//        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callUploadPhoto(token, obj)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource1.Success(AddUserCommonResponseModel(ApiRequestReferralCode.UPLOADPROFILE_IMG)))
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