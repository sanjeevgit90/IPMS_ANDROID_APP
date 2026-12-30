package com.aurionpro.gsg_ipms.ui.asset_management.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.asset_management.data.common.AssetManagementCommonResponseModel
import com.aurionpro.gsg_ipms.ui.asset_management.data.request.AssetManagementRequest
import com.aurionpro.gsg_ipms.ui.asset_management.data.request.AssetUpdateRequest
import com.aurionpro.gsg_ipms.ui.asset_management.repository.AssetManagementRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException

class AssetManagementViewModel(var context: Context, private val repository: AssetManagementRepository) : ViewModel() {
    
    val common: MutableLiveData<Resource1<AssetManagementCommonResponseModel>> = MutableLiveData()
    private val audit: MutableLiveData<Resource1<AssetManagementCommonResponseModel>> = MutableLiveData()
    
    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
    
    fun getCommon(): LiveData<Resource1<AssetManagementCommonResponseModel>> {
        return common
    }
    
    fun getAudit(): LiveData<Resource1<AssetManagementCommonResponseModel>> {
        return audit
    }
    
    fun callAllAssetApi(page: Int, size: Int, obj: AssetManagementRequest) = viewModelScope.launch {
        safeCallAllAssetAPIs(page, size, obj)
    }
    
    fun callAssetByFilterApi(page: Int, size: Int, obj: AssetManagementRequest) = viewModelScope.launch {
        safeCallAssetByFilterAPI(page, size, obj)
    }
    
    fun callSubCategoryApi(cid: String) = viewModelScope.launch {
        safeCallSubCategoryAPI(cid)
    }
    
    fun callDistrictApi(state: String) = viewModelScope.launch {
        safeCallDistrictAPI(state)
    }
    
    fun callActiveCityApi(loc: String) = viewModelScope.launch {
        safeCallActiveCityAPI(loc)
    }
    
    fun callPoliceStationFromCityApi(loc: String) = viewModelScope.launch {
        safeCallPoliceStationFromCityAPI(loc)
    }
    
    fun callLocationFromPoliceStationApi(pstn: String) = viewModelScope.launch {
        safeCallLocationFromPoliceStationAPI(pstn)
    }
    
    fun callStateApi() = viewModelScope.launch {
        safeCallStateAPI()
    }
    
    fun callLocationApi() = viewModelScope.launch {
        safeCallLocationAPI()
    }
    
    fun callUpdateAssetApi(obj: AssetUpdateRequest) = viewModelScope.launch {
        safeCallUpdateAssetAPI(obj)
    }
    
    fun callAuditTrailApi(id: String) = viewModelScope.launch {
        safeCallAuditTrailAPI(id)
    }
    
    private suspend fun safeCallAllAssetAPIs(page: Int, size: Int, obj: AssetManagementRequest) {
        common.postValue(Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val response = repository.callProject(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.PROJECTSNAME, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))
                
                val responseManager = repository.callTicketCategory(token)
                if (responseManager.isSuccessful) {
                    responseManager.body()?.let {
                        common.value = (Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETALLCATEGORY, list = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseManager.errorBody()?.charStream(), "Server Error"))
                
                val responseProj = repository.callAssetByFilter(token, page, size, obj)
                if (responseProj.isSuccessful) {
                    responseProj.body()?.let {
                        common.value = (Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETALLASSETDATA, assetLocation = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseProj.errorBody()?.charStream(), "Server Error"))
                
            } else
                common.postValue(Resource1.Error(null, "No internet connection"))
            
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, "Conversion Error"))
            }
        }
    }
    
    private suspend fun safeCallAssetByFilterAPI(page: Int, size: Int, obj: AssetManagementRequest) {
        common.value = (Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val responseProj = repository.callAssetByFilter(token, page, size, obj)
                if (responseProj.isSuccessful) {
                    responseProj.body()?.let {
                        common.value = (Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETALLASSETDATA, assetLocation = it)))
                    }
                } else
                    common.postValue(Resource1.Error(responseProj.errorBody()?.charStream(), "Server Error"))
                
            } else
                common.postValue(Resource1.Error(null, "No internet connection"))
            
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
                else -> common.postValue(Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }
    
    
    private suspend fun safeCallStateAPI() {
        //common.value = (Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val response = repository.callState(token)
                
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETALL_STATE, list = it)))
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
    
    private suspend fun safeCallLocationAPI() {
        //common.value = (Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val response = repository.callAllLocationList(token)
                
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETALLLOCATIONFORDROPDOWN, list = it)))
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
    
    private suspend fun safeCallPoliceStationFromCityAPI(city: String) {
        //common.value = (Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val response = repository.callPoliceStationFromCity(token, city)
                
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETACTIVE_POLICESTATION_FROM_CITY, list = it)))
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
    
    private suspend fun safeCallLocationFromPoliceStationAPI(pstn: String) {
        //common.value = (Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val response = repository.callLocationFromPoliceStation(token, pstn)
                
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETACTIVE_LOCATION_FROM_POLICESTATION, list = it)))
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
    
    private suspend fun safeCallUpdateAssetAPI(obj: AssetUpdateRequest) {
        //common.value = (Resource1.Loading())
        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callUpdateAsset(token, obj)
                
                withContext(Dispatchers.IO) {
                    if (response.isSuccessful) {
                        response.body()?.let {
                            audit.postValue(Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.UPDATEASSETDATA)))
                        }
                    } else {
                        audit.postValue(Resource1.Error(response.errorBody()?.charStream(), "Server Error"))
                    }
                }
            } else
                audit.value = (Resource1.Error(null, "No internet connection"))
            
        } catch (t: Throwable) {
            when (t) {
                is IOException -> audit.value = (Resource1.Error(null, "Network Failure"))
                else -> audit.value = (Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }
    
    private suspend fun safeCallDistrictAPI(state: String) {
        //common.value = (Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val response = repository.callDistrict(token, state)
                
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETALLDISTRICT, list = it)))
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
    
    private suspend fun safeCallSubCategoryAPI(cid: String) {
        //common.value = (Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val response = repository.callSubcategory(token, cid)
                
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETSUBALLCATEGORY, list = it)))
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
    
    private suspend fun safeCallAuditTrailAPI(id: String) {
        //common.value = (Resource1.Loading())
        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callAuditTrail(token, id)
                
                if (response.isSuccessful) {
                    response.body()?.let {
                        withContext(Dispatchers.IO) {
                            if (it.isNotEmpty())
                                audit.postValue(Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETASSETAUDITBYID, audit = it)))
                            else
                                audit.postValue(Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETASSETAUDITBYID, audit = null)))
                        }
                    }
                } else {
                    audit.value = (Resource1.Error(response.errorBody()?.charStream(), "Server Error"))
                }
            } else
                audit.value = (Resource1.Error(null, "No internet connection"))
            
        } catch (t: Throwable) {
            when (t) {
                is IOException -> audit.value = (Resource1.Error(null, "Network Failure"))
                else -> audit.value = (Resource1.Error(null, " Error ${t.message}"))
            }
        }
    }
    
    private suspend fun safeCallActiveCityAPI(loc: String) {
        //common.value = (Resource1.Loading())
        
        try {
            if (Utility.isConnectingToInternet(context)) {
                
                val response = repository.callActiveCity(token, loc)
                
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource1.Success(AssetManagementCommonResponseModel(ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT, list = it)))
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