package com.aurionpro.gsg_ipms.ui.po_rc_details.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.model.TaskMasterSearch1
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.po_rc_details.data.PoDetailsCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.po_rc_details.repository.AddPODetailsRepository
import com.aurionpro.gsg_ipms.ui.po_task.data.PoTaskCommonListResponseModel
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.File
import java.io.IOException


class PODetailsViewModel(val context: Context,val poDetailsRepository: AddPODetailsRepository): ViewModel() {
	val common:MutableLiveData<Resource1<PoDetailsCommonListResponseModel>> =MutableLiveData()
	var token:String?=null
	init {
		token = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	}
	fun callPurchaseOrderInfo(poid:String) = viewModelScope.launch{
		safeCallPurchaseOrderInfo(poid)
	}
	fun callPOHistoryById(rcid:String) = viewModelScope.launch{
		safePOHistoryById(rcid)
	}
	fun callRcHistoryById(rcid:String) = viewModelScope.launch{
		safeRcHistoryById(rcid)
	}
	fun callRateContractInfo(rcid:String) = viewModelScope.launch{
		safeCallRateContractInfo(rcid)
	}
	fun callVendorComparision(id:String) = viewModelScope.launch{
		safeVendorComparision(id)
	}
	
	fun callUpdatePoTask(taskRequest: TaskMasterSearch1) = viewModelScope.launch{
		safeUpdatePoTask(taskRequest)
	}
	fun callUpdateRCTask(taskRequest: TaskMasterSearch1) = viewModelScope.launch{
		safeUpdateRCTask(taskRequest)
	}
	fun FileUploadAPI1(foldername:String,files: File?) = viewModelScope.launch {
		safeFileUploadAPI(foldername,files)
	}
	fun DeleteFile(filepath:String?) =viewModelScope.launch {
		SafeFileDelete(filepath)
	}
	private suspend fun safeUpdateRCTask(taskRequest: TaskMasterSearch1) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = poDetailsRepository.callupdateRcTask(token,taskRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoDetailsCommonListResponseModel(ApiRequestReferralCode.RC_Task_UPDATE_TASKMASTER,null,null,null,null,null, it)))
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
	private suspend fun safeUpdatePoTask(taskRequest: TaskMasterSearch1) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = poDetailsRepository.callupdatePoTask(token,taskRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoDetailsCommonListResponseModel(ApiRequestReferralCode.UPDATE_TASKMASTER,null,null,null,null,null, it)))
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
	suspend fun  safeVendorComparision(id: String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = poDetailsRepository.callVendorComparision(token,id)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoDetailsCommonListResponseModel(ApiRequestReferralCode.GETVENDERCOMPARISIONFROMPO,null,null,null,null, it)))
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
	suspend fun  safePOHistoryById(rcid: String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = poDetailsRepository.callPoHistoryById(token,rcid)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoDetailsCommonListResponseModel(ApiRequestReferralCode.GETPOHISTORYBYID,null,null,null, it)))
					}
				} else {
					responseSearchPO.errorBody()?.let {
						common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(),"Server Error"))
						
					}
					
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
	private suspend fun safeRcHistoryById(rcid: String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = poDetailsRepository.callRcHistoryById(token,rcid)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoDetailsCommonListResponseModel(ApiRequestReferralCode.RC_GETPOHISTORYBYID,null,null,null, it)))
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
	private suspend fun safeCallPurchaseOrderInfo(poid:String) {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = poDetailsRepository.callPurchaseOrderinfo(token,poid)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoDetailsCommonListResponseModel(ApiRequestReferralCode.GETPURCHASEORDERINFO,null, it)))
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
	private suspend fun safeCallRateContractInfo(rcid:String) {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = poDetailsRepository.callRateContractinfo(token,rcid)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoDetailsCommonListResponseModel(ApiRequestReferralCode.GET_RCPURCHASEORDERINFO,null,null, it)))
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
	private suspend fun safeFileUploadAPI(foldername:String,files: File?) {
		
		common.postValue(Resource1.Loading())
		try {
			
			if (Utility.isConnectingToInternet(context)) {
				
				val requestFile: RequestBody = RequestBody.create("multipart/form-data".toMediaTypeOrNull(), files!!)

// MultipartBody.Part is used to send also the actual file name

// MultipartBody.Part is used to send also the actual file name
				val body: MultipartBody.Part = MultipartBody.Part.createFormData("file", files.name, requestFile)
				val call = poDetailsRepository.calluploadPoAttachment(token,foldername,body)
				
				if (call != null) {
					if (call.isSuccessful) {
						call.body()?.let {
							
							common.postValue(Resource1.Success(PoDetailsCommonListResponseModel(ApiRequestReferralCode.UPLOAD_PO_IMAGE,null,null,null,null,null,null,it)))
						}
					} else {
						common.postValue(Resource1.Error(call.errorBody()?.charStream(),"Server Error"))
					}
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
	private suspend fun SafeFileDelete(filepath: String?) {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				val response = poDetailsRepository.deleteFile(token,filepath)
				if (response.isSuccessful) {
					response.body()?.let {
						common.postValue(Resource1.Success(PoDetailsCommonListResponseModel(ApiRequestReferralCode.DELETE_IMAGE, null,null,null,null,null,null,null,it)))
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
				else -> common.postValue(Resource1.Error(null,"Conversion Error"))
			}
		}
	}
}