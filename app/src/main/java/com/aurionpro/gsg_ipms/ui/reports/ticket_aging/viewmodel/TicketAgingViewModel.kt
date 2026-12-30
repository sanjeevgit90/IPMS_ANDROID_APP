package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.common.TicketAgingCommonResponseModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.TicketAgingRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.TicketAgingRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class TicketAgingViewModel(var context: Context, private val repository: TicketAgingRepository) : ViewModel() {
    
    val common: MutableLiveData<Resource1<TicketAgingCommonResponseModel>> = MutableLiveData()
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
    
    fun getCommon(): LiveData<Resource1<TicketAgingCommonResponseModel>> {
        return common
    }
    
    fun callAllTicketsApi(page: Int, size: Int, obj: TicketAgingRequest) = viewModelScope.launch {
        safeCallAllTicketsAPIs(page, size, obj)
    }
    
    fun callTicketsApi(page: Int, size: Int, obj: TicketAgingRequest) = viewModelScope.launch {
        safeCallTicketsAPIs(page, size, obj)
    }
    
    fun callViewTicketApi(tid: String) = viewModelScope.launch {
        safeCallViewTicketAPIs(tid)
    }
    
    fun callSubCategoryApi(tid: String) = viewModelScope.launch {
        safeSubCategoryAPIs(tid)
    }
    
    private suspend fun safeCallTicketsAPIs(page: Int, size: Int, obj: TicketAgingRequest) {
        common.postValue(Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val response = repository.callTicketAging(token, page, size, obj)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(TicketAgingCommonResponseModel(ApiRequestReferralCode.GETTICKETAGING, allTicketDto = it)))
                    }
                } else
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))
                
                val responseManager = repository.callManager(token)
                if (responseManager.isSuccessful) {
                    responseManager.body()?.let {
                        common.value = (Resource1.Success(TicketAgingCommonResponseModel(ApiRequestReferralCode.GETVENDER, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseManager.errorBody()?.charStream(), "Server Error"))
                
                val responseProj = repository.callProject(token)
                if (responseProj.isSuccessful) {
                    responseProj.body()?.let {
                        common.value = (Resource1.Success(TicketAgingCommonResponseModel(ApiRequestReferralCode.PROJECTSNAME, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseProj.errorBody()?.charStream(), "Server Error"))
                
                val responseTCat = repository.callTicketCategory(token)
                if (responseTCat.isSuccessful) {
                    responseTCat.body()?.let {
                        common.value = (Resource1.Success(TicketAgingCommonResponseModel(ApiRequestReferralCode.GETALLCATEGORY, list = it)))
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
    
    private suspend fun safeCallAllTicketsAPIs(page: Int, size: Int, obj: TicketAgingRequest) {
        common.postValue(Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val response = repository.callTicketAging(token, page, size, obj)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(TicketAgingCommonResponseModel(ApiRequestReferralCode.GETTICKETAGING, allTicketDto = it)))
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
    
    private suspend fun safeSubCategoryAPIs(cat: String) {
        common.postValue(Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val response = repository.callTicketSubCategory(token, cat)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(TicketAgingCommonResponseModel(ApiRequestReferralCode.GETMANAGER, list = it)))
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
                        common.value = (Resource1.Success(TicketAgingCommonResponseModel(ApiRequestReferralCode.GETTICKETVIEW, ticketViewData = it)))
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