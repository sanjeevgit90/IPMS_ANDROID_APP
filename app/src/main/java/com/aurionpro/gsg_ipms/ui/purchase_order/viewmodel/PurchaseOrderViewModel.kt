package com.aurionpro.gsg_ipms.ui.purchase_order.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorWithStatus
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorWithStatusCode
import com.aurionpro.gsg_ipms.ui.purchase_order.data.PoCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository
import com.aurionpro.gsg_ipms.utility.Resource
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.Gson
import kotlinx.coroutines.launch
import java.io.IOException

class PurchaseOrderViewModel(var context: Context, val purchaseorderRepository: AddPurchaseOrderRepository): ViewModel() {
	val common: MutableLiveData<Resource1<PoCommonListResponseModel>> = MutableLiveData()
	var token:String?=null
	init {
		token = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	}
	fun callPOCreationAPIs() = viewModelScope.launch {
		safePOCreationAPIs()
	}
	fun callPOSearchAPI(pangeno: Int, pagesize: Int, poRequest: PoRequest)= viewModelScope.launch{
		safePOSearchAPIs(pangeno, pagesize, poRequest)
	}
	
	private suspend fun safePOCreationAPIs() {
		common.postValue(Resource1.Loading())
		
		try {
			
			if (Utility.isConnectingToInternet(context)) {
				
				val response = purchaseorderRepository.callProject(token)
				if (response.isSuccessful) {
					response.body()?.let {
						common.postValue(Resource1.Success(PoCommonListResponseModel(ApiRequestReferralCode.PROJECTSNAME, it)))
					}
				} else {
					common.postValue(Resource1.Error(response.errorBody()?.charStream(),"Server Error"))
				}
				
				val responseDept = purchaseorderRepository.callDepartment(token)
				if (responseDept.isSuccessful) {
					responseDept.body()?.let {
						common.postValue(Resource1.Success(PoCommonListResponseModel(ApiRequestReferralCode.GETDEPARTMENT, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseDept.errorBody()?.charStream(),"Server Error"))
				}
				val responseorg = purchaseorderRepository.callOrganization(token)
				if (responseorg.isSuccessful) {
					responseorg.body()?.let {
						common.postValue(Resource1.Success(PoCommonListResponseModel(ApiRequestReferralCode.GETORGANIZATION, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseorg.errorBody()?.charStream(),"Server Error"))
				}
				val responseparty = purchaseorderRepository.callparty(token)
				if (responseparty.isSuccessful) {
					responseparty.body()?.let {
						common.postValue(Resource1.Success(PoCommonListResponseModel(ApiRequestReferralCode.GETALLPARTY, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseparty.errorBody()?.charStream(),"Server Error"))
				}
				
				
				val responseSearchPO = purchaseorderRepository.callSearchPo(token, 1, 25, PoRequest())
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoCommonListResponseModel(ApiRequestReferralCode.SEARCHPO, null, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(),"Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null,"No internet connection"))
			}
		} catch (t: Throwable) {
			when (t) {
				is IOException -> common.postValue(Resource1.Error(null,"Network Failure"))
				else -> common.postValue(Resource1.Error(null,"Conversion Error"))
			}
		}
	}
	private suspend fun safePOSearchAPIs(pangeno: Int, pagesize: Int, poRequest: PoRequest) {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = purchaseorderRepository.callSearchPo(token, pangeno, pagesize, poRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoCommonListResponseModel(ApiRequestReferralCode.SEARCHPO, null, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(),"Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null,"No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					common.postValue(Resource1.Error(null,"Conversion Error"))
					
				}
				}
				}
			}
		
	
	override fun onCleared() {
		super.onCleared()
	}
}