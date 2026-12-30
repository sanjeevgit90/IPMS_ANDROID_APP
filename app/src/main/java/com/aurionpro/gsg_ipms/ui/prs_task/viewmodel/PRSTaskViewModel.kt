package com.aurionpro.gsg_ipms.ui.prs_task.viewmodel

import android.content.Context
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.model.prs.PRSTaskByIdDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.prs_master.data.PRSCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.prs_master.data.request.PRSRequest
import com.aurionpro.gsg_ipms.ui.prs_master.repository.AddPRSMasterRepository
import com.aurionpro.gsg_ipms.ui.prs_task.data.PRSTaskCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.prs_task.data.request.PRSTaskRequest
import com.aurionpro.gsg_ipms.ui.prs_task.repository.AddPRSTaskRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.data.PoCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository

import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.JsonElement
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Path
import java.io.IOException

class PRSTaskViewModel(var context: Context, val addPRSTaskRepository: AddPRSTaskRepository): ViewModel() {
	val common: MutableLiveData<Resource1<PRSTaskCommonListResponseModel>> = MutableLiveData()
	var token:String?=null
	init {
		token = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	}
	fun callPRSTaskAPI(pangeno:Int,pagesize:Int,prsTaskRequest: PRSTaskRequest)= viewModelScope.launch{
		safePRSTaskAPIs(pangeno,pagesize,prsTaskRequest)
	}
	fun callAllprsHistoryTasks(pangeno:Int,pagesize:Int,prsTaskRequest: PRSTaskRequest)= viewModelScope.launch{
		safeAllprsHistoryTasks(pangeno,pagesize,prsTaskRequest)
	}
	
	fun callPRSTaskById(taskid:String) =viewModelScope.launch{
		safePRSTaskById(taskid)
	}
	fun callPRSTaskHisotyById(prsId:String) =viewModelScope.launch{
		safePRSTaskHisotyById(prsId)
	}
	fun callPRSView(prsId:String) =viewModelScope.launch{
		safePRSView(prsId)
	}
	fun callupdatePRSTask(prsTaskByIdDto:PRSTaskByIdDto) =viewModelScope.launch{
		safeupdatePRSTask(prsTaskByIdDto)
	}
	
	
	private suspend fun safeupdatePRSTask(prsTaskByIdDto:PRSTaskByIdDto) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				val responseSearchPO = addPRSTaskRepository.callupdatePRSTask(token,prsTaskByIdDto)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PRSTaskCommonListResponseModel(ApiRequestReferralCode.UPDATEPRSTASK,null,null,null,null,it)))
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
	private suspend fun safePRSTaskById(taskid:String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				val responseSearchPO = addPRSTaskRepository.callPRSTaskById(token,taskid)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PRSTaskCommonListResponseModel(ApiRequestReferralCode.GETPRSTASKBYID,null,null,null,it)))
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
	private suspend fun safeAllprsHistoryTasks(pangeno:Int,pagesize:Int,prsTaskRequest: PRSTaskRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = addPRSTaskRepository.callAllprsHistoryTasks(token,pangeno,pagesize,prsTaskRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PRSTaskCommonListResponseModel(ApiRequestReferralCode.GETALLPRS_HISTORYTASK,it)))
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
	private suspend fun safePRSTaskAPIs(pangeno:Int,pagesize:Int,prsTaskRequest: PRSTaskRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = addPRSTaskRepository.callTaskPRS(token,pangeno,pagesize,prsTaskRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PRSTaskCommonListResponseModel(ApiRequestReferralCode.GETALLPRSTASK,it)))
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
				
				val responseSearchPO = addPRSTaskRepository.callPRSTaskHisotyById(token,prsId)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PRSTaskCommonListResponseModel(ApiRequestReferralCode.GETPRSHISTORYBYID,null,it,null)))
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
				
				val responseSearchPO = addPRSTaskRepository.callPRSView(token,prsId)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PRSTaskCommonListResponseModel(ApiRequestReferralCode.GETPRSVIEW,null,null,it)))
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