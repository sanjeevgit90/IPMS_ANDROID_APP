package com.aurionpro.gsg_ipms.ui.prs_master.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.prs_master.data.PRSCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.prs_master.data.request.PRSRequest
import com.aurionpro.gsg_ipms.ui.prs_master.repository.AddPRSMasterRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.data.PoCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository

import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.io.IOException

class PRSMasterViewModel(var context: Context, val addPRSMasterRepository:AddPRSMasterRepository): ViewModel() {
	val common: MutableLiveData<Resource1<PRSCommonListResponseModel>> = MutableLiveData()
	var token:String?=null
	init {
		token = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	}
	
	/*fun callPRSSearchAPI(pangeno:Int,pagesize:Int,prsRequest:PRSRequest)= viewModelScope.launch{
		safePRSSearchAPIs(pangeno,pagesize,prsRequest)
	}*/
	fun callPRSSearchAPI(pangeno:Int,pagesize:Int,prsRequest:PRSRequest)= runBlocking<Unit>(Dispatchers.Default){
		safePRSSearchAPIs(pangeno,pagesize,prsRequest)
	}
	
	
	fun callPRSTaskHisotyById(prsId:String) =viewModelScope.launch{
		safePRSTaskHisotyById(prsId)
	}
	fun callPRSView(prsId:String) =viewModelScope.launch{
		safePRSView(prsId)
	}
	
	private suspend fun safePRSSearchAPIs(pangeno:Int,pagesize:Int,prsRequest: PRSRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = addPRSMasterRepository.callSearchPRS(token,pangeno,pagesize,prsRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PRSCommonListResponseModel(ApiRequestReferralCode.GETALL_PRSSEARCH,it)))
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
	
	private suspend fun safePRSTaskHisotyById(prsId:String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = addPRSMasterRepository.callPRSTaskHisotyById(token,prsId)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PRSCommonListResponseModel(ApiRequestReferralCode.GETPRSHISTORYBYID,null,it,null)))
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
	private suspend fun safePRSView(prsId:String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = addPRSMasterRepository.callPRSView(token,prsId)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PRSCommonListResponseModel(ApiRequestReferralCode.GETPRSVIEW,null,null,it)))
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
				else ->{
					
						common.postValue(Resource1.Error(null,t.toString(),null)) }
			}
		}
	}
	override fun onCleared() {
		super.onCleared()
	}
}