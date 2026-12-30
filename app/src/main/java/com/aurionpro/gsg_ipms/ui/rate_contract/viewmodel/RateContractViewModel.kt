package com.aurionpro.gsg_ipms.ui.rate_contract.viewmodel

import android.content.Context
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.purchase_order.data.PoCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository
import com.aurionpro.gsg_ipms.ui.rate_contract.data.RcCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.rate_contract.data.request.RCRequest
import com.aurionpro.gsg_ipms.ui.rate_contract.repository.AddRateContractRepository

import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class RateContractViewModel(var context: Context, val addRateContractRepository:AddRateContractRepository): ViewModel() {
	val common: MutableLiveData<Resource1<RcCommonListResponseModel>> = MutableLiveData()
	var token:String?=null
	init {
		token = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	}
	fun callRCCreationAPIs() = viewModelScope.launch {
		safeRCCreationAPIs()
	}
	fun callRCSearchAPI(pangeno:Int,pagesize:Int,rcRequest:RCRequest)= viewModelScope.launch{
		safeRCSearchAPIs(pangeno,pagesize,rcRequest)
	}
	
	private suspend fun safeRCCreationAPIs() {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val response = addRateContractRepository.callProject(token)
				if (response.isSuccessful) {
					response.body()?.let {
						common.postValue(Resource1.Success(RcCommonListResponseModel(ApiRequestReferralCode.PROJECTSNAME, it)))
					}
				} else {
					common.postValue(Resource1.Error(response.errorBody()?.charStream(),"Server Error"))
				}
				
				val responseDept = addRateContractRepository.callDepartment(token)
				if (responseDept.isSuccessful) {
					responseDept.body()?.let {
						common.postValue(Resource1.Success(RcCommonListResponseModel(ApiRequestReferralCode.GETDEPARTMENT, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseDept.errorBody()?.charStream(),"Server Error"))
				}
				
				val responseparty = addRateContractRepository.callparty(token)
				if (responseparty.isSuccessful) {
					responseparty.body()?.let {
						common.postValue(Resource1.Success(RcCommonListResponseModel(ApiRequestReferralCode.GETALLPARTY, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseparty.errorBody()?.charStream(),"Server Error"))
				}
				val responseSearchPO = addRateContractRepository.callSearchRC(token,1,25, RCRequest())
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(RcCommonListResponseModel(ApiRequestReferralCode.GEALLRATECONTRACT,null, it)))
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
	private suspend fun safeRCSearchAPIs(pangeno:Int,pagesize:Int,rcRequest:RCRequest) {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = addRateContractRepository.callSearchRC(token,pangeno,pagesize,rcRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(RcCommonListResponseModel(ApiRequestReferralCode.SEARCHPO,null, it)))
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
}