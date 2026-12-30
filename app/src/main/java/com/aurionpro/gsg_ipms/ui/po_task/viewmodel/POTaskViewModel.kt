package com.aurionpro.gsg_ipms.ui.po_task.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.model.TaskMasterSearch1
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.po_rc_details.data.PoDetailsCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.po_task.data.PoTaskCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.po_task.data.request.PoTaskRequest
import com.aurionpro.gsg_ipms.ui.po_task.repository.AddPOTaskRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.CommonListResponseModel

import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.Gson
import com.google.gson.JsonElement
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.json.JSONObject
import java.io.File
import java.io.IOException

class POTaskViewModel(var context: Context, val addPOTaskRepository: AddPOTaskRepository): ViewModel() {
	val common: MutableLiveData<Resource1<PoTaskCommonListResponseModel>> = MutableLiveData()
	var token:String?=null
	init {
		 token = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	}
	fun callAllPoTask(poTaskRequest: PoTaskRequest) = viewModelScope.launch {
		safeAllPoTask(poTaskRequest)
	}
	fun callProjectName() = viewModelScope.launch {
		safeProjectsNmae()
	}
	fun callPartyNmae() = viewModelScope.launch {
		safePartyNmae()
	}
	fun callPOHistoryById(rcid:String) = viewModelScope.launch{
		safePOHistoryById(rcid)
	}
	fun callRcHistoryById(rcid:String) = viewModelScope.launch{
		safeRcHistoryById(rcid)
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
				
				val responseSearchPO = addPOTaskRepository.callupdateRcTask(token,taskRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoTaskCommonListResponseModel(ApiRequestReferralCode.RC_Task_UPDATE_TASKMASTER,null,null,null, it)))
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
				
				val responseSearchPO = addPOTaskRepository.callupdatePoTask(token,taskRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoTaskCommonListResponseModel(ApiRequestReferralCode.UPDATE_TASKMASTER,null,null,null, it)))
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
				
				val responseSearchPO = addPOTaskRepository.callPoHistoryById(token,rcid)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoTaskCommonListResponseModel(ApiRequestReferralCode.GETPOHISTORYBYID,null,null, it)))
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
	private suspend fun safeRcHistoryById(rcid: String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = addPOTaskRepository.callRcHistoryById(token,rcid)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoTaskCommonListResponseModel(ApiRequestReferralCode.RC_GETPOHISTORYBYID,null,null, it)))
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
	private suspend fun safeAllPoTask(poTaskRequest: PoTaskRequest) {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)){
				
				val responseSearchPO = addPOTaskRepository.callAllPoTask(token,poTaskRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PoTaskCommonListResponseModel(ApiRequestReferralCode.GETALLTASKMASTER,null, it)))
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
	private suspend fun safeProjectsNmae() {
		//common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				var token = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
				
				val response = addPOTaskRepository.callProject(token)
				if (response.isSuccessful) {
					response.body()?.let {
						common.postValue(Resource1.Success(PoTaskCommonListResponseModel(ApiRequestReferralCode.PROJECTSNAME, it)))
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
	private suspend fun safePartyNmae() {
		//common.postValue(Resource1.Loading())
		
		try {
			var token = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
			
			if (Utility.isConnectingToInternet(context)) {
				val responseparty = addPOTaskRepository.callparty(token)
				if (responseparty.isSuccessful) {
					responseparty.body()?.let {
						common.postValue(Resource1.Success(PoTaskCommonListResponseModel(ApiRequestReferralCode.GETALLPARTY, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseparty.errorBody()?.charStream(),"Server Error"))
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
			val call = addPOTaskRepository.calluploadPoAttachment(token,foldername,body)
				
				if (call != null) {
					if (call.isSuccessful) {
						call.body()?.let {
							
							//Log.d("sss", { pointer }.toString() + "sss---" + { it })
							common.postValue(Resource1.Success(PoTaskCommonListResponseModel(ApiRequestReferralCode.UPLOAD_PO_IMAGE,null,null,null,null,it)))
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
				val response = addPOTaskRepository.deleteFile(token,filepath)
				if (response.isSuccessful) {
					response.body()?.let {
						common.postValue(Resource1.Success(PoTaskCommonListResponseModel(ApiRequestReferralCode.DELETE_IMAGE, null,null,null,null,null,it)))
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
	override fun onCleared() {
		super.onCleared()
	}
}