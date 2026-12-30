package com.aurionpro.gsg_ipms.ui.ticket_master.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.CommonListResponseModel
import com.aurionpro.gsg_ipms.ui.ticket_master.repository.AddTicketRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class TicketLoggingViewModel(var context: Context, private val repository: AddTicketRepository) : ViewModel() {

    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    val common: MutableLiveData<Resource1<CommonListResponseModel>> = MutableLiveData()
    val sharedPreferenceManager: SharedPreferenceManager? = SharedPreferenceManager.instance

    fun getCommon(): LiveData<Resource1<CommonListResponseModel>> {
        return common
    }

    fun callTicketLoggingAPIs() = viewModelScope.launch {
        safeCallTicketLoggingAPIs()
    }

    fun callContactsAPI(pid: String) = viewModelScope.launch {
        safeContactsAPI(pid)
    }

    fun callClassificationAPI() = viewModelScope.launch {
        safeClassificationAPI()
    }

    fun callProblemStatementAPI(pid: String) = viewModelScope.launch {
        safeProblemStatementAPI(pid)
    }

    fun callSubCategoryAPI(pid: String) = viewModelScope.launch {
        safeSubCategoryAPI(pid)
    }

    private suspend fun safeContactsAPI(oid: String) {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callContact(token, oid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GET_CONTACTS, contactData = it)))
                    }
                } else
                    common.value = (Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

            } else
                common.value = (Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value = (Resource1.Error(null, "Network Failure"))
                else -> common.value = (Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun safeProblemStatementAPI(pid: String) {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callProblemReport(token, pid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GET_PROBLEM_STATEMENT, list = it)))
                    }
                } else
                    common.value = (Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

            } else
                common.value = (Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value = (Resource1.Error(null, "Network Failure"))
                else -> common.value = (Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun safeSubCategoryAPI(cid: String) {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callSubcategory(token, cid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETSUBALLCATEGORY, list = it)))
                    }
                } else
                    common.value = (Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

            } else
                common.value = (Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value = (Resource1.Error(null, "Network Failure"))
                else -> common.value = (Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun safeClassificationAPI() {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val projectId = sharedPreferenceManager!!.getStringValue(Constant.ticketCreationProjectID, "")
                if (projectId != null) {
                    val responseClass = repository.callClassification(token, projectId)
                    if (responseClass.isSuccessful) {
                        responseClass.body()?.let {
                            common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETALLCLASSIFICATIONS, list = it)))
                        }
                    } else
                        common.value = (Resource1.Error(responseClass.errorBody()?.charStream(), "Server Error"))
                }
            } else
                common.value = (Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value = (Resource1.Error(null, "Network Failure"))
                else -> common.value = (Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun safeCallTicketLoggingAPIs() {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val responseUserProfile = repository.callUserProfile(token)
                if (responseUserProfile.isSuccessful) {
                    responseUserProfile.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETALL_USERPROFILE, list = it)))
                    }
                } else
                    common.value = (Resource1.Error(responseUserProfile.errorBody()?.charStream(), "Server Error"))


                val responseTicketCategory = repository.callTicketCategory(token)
                if (responseTicketCategory.isSuccessful) {
                    responseTicketCategory.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETALLCATEGORY, list = it)))
                    }
                } else
                    common.value = (Resource1.Error(responseTicketCategory.errorBody()?.charStream(), "Server Error"))


                val responseDept = repository.callDept(token)
                if (responseDept.isSuccessful) {
                    responseDept.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETDEPARTMENT, list = it)))
                    }
                } else
                    common.value = (Resource1.Error(responseDept.errorBody()?.charStream(), "Server Error"))


            } else
                common.value = (Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value = (Resource1.Error(null, "Network Failure"))
                else -> common.value = (Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    fun sendTicketData() = viewModelScope.launch {
        sendTicketDataApi()
    }

    fun updateTicketData() = viewModelScope.launch {
        updateTicketDataApi()
    }

    private suspend fun sendTicketDataApi() {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val ticketCreationResponse = sharedPreferenceManager?.ticketCreationResponse
                if (ticketCreationResponse != null) {
                    val responseTicketCategory = repository.createTicket(token, ticketCreationResponse)
                    if (responseTicketCategory.isSuccessful) {
                        responseTicketCategory.body()?.let {
                            common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.TICKET_CREATED)))
                        }
                    } else
                        common.value = (Resource1.Error(responseTicketCategory.errorBody()?.charStream(), "Server Error"))
                }
            } else
                common.value = (Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value = (Resource1.Error(null, "Network Failure"))
                else -> common.value = (Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }

    private suspend fun updateTicketDataApi() {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val ticketCreationResponse = sharedPreferenceManager?.ticketCreationResponse
                if (ticketCreationResponse != null) {
                    val responseTicketCategory = repository.updateTicket(token, ticketCreationResponse)
                    if (responseTicketCategory.isSuccessful) {
                        responseTicketCategory.body()?.let {
                            common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.TICKET_UPDATED)))
                        }
                    } else
                        common.value = (Resource1.Error(responseTicketCategory.errorBody()?.charStream(), "Server Error"))
                }
            } else
                common.value = (Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value = (Resource1.Error(null, "Network Failure"))
                else -> common.value = (Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }
}