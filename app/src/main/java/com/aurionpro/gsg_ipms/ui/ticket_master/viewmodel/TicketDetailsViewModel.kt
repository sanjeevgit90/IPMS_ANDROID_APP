package com.aurionpro.gsg_ipms.ui.ticket_master.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.request.AllTicketsRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.CommonListResponseModel
import com.aurionpro.gsg_ipms.ui.ticket_master.repository.AddTicketRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class TicketDetailsViewModel(var context: Context, private val repository: AddTicketRepository) : ViewModel() {

    val common: MutableLiveData<Resource1<CommonListResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource1<CommonListResponseModel>> {
        return common
    }

    fun callAllTicketsApi(page: Int, size: Int, obj: AllTicketsRequest) = viewModelScope.launch {
        safeCallAllTicketsAPIs(page, size, obj)
    }

    fun callTicketsApi(page: Int, size: Int, obj: AllTicketsRequest) = viewModelScope.launch {
        safeCallTicketsAPIs(page, size, obj)
    }

    fun callViewTicketApi(tid:String) = viewModelScope.launch {
        safeCallViewTicketAPIs(tid)
    }

    private suspend fun safeCallTicketsAPIs(page: Int, size: Int, obj: AllTicketsRequest) {
        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callAllTickets(token, page, size, obj)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETALLTICKETDATA, allTicketDto = it)))
                    }
                } else
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))

                val responseManager = repository.callManager(token)
                if (responseManager.isSuccessful) {
                    responseManager.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETMANAGER, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseManager.errorBody()?.charStream(), "Server Error"))

                val responseProj = repository.callProject(token)
                if (responseProj.isSuccessful) {
                    responseProj.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.PROJECTSNAME, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseProj.errorBody()?.charStream(), "Server Error"))

                val responseTCat = repository.callTicketCategory(token)
                if (responseTCat.isSuccessful) {
                    responseTCat.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETALLCATEGORY, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseTCat.errorBody()?.charStream(), "Server Error"))


            } else
                common.postValue(Resource1.Error(null, "No internet connection"))

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, "Conversion Error"))
            }
        }
    }

    private suspend fun safeCallAllTicketsAPIs(page: Int, size: Int, obj: AllTicketsRequest) {
        //common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callAllTickets(token, page, size, obj)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETALLTICKETDATA, allTicketDto = it)))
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

    private suspend fun safeCallManagerAPIs() {
//        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callManager(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETMANAGER, list = it)))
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

    private suspend fun safeCallProjectsAPIs() {
//        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callProject(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.PROJECTSNAME, list = it)))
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

    private suspend fun safeCallCategoryAPIs() {
//        common.postValue(Resource1.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callTicketCategory(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETALLCATEGORY, list = it)))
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

    private suspend fun safeCallViewTicketAPIs(tid: String) {

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callViewTicket(token, tid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(CommonListResponseModel(ApiRequestReferralCode.GETTICKETVIEW, ticketViewData = it)))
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
}