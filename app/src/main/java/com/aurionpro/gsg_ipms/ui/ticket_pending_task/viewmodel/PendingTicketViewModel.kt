package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.forgot_password.data.PendingTicketResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.PendingTicketRepository
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.*
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.File
import java.io.IOException

class PendingTicketViewModel(var context: Context, val pendingTicketRepository: PendingTicketRepository): ViewModel() {
	val common: MutableLiveData<Resource1<PendingTicketResponseModel>> = MutableLiveData()
	var token:String?  = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	
	
	fun callAllManager()= viewModelScope.launch{
		safeAllManager()
	}
	fun callgetAllCategoryList()= viewModelScope.launch{
		safegetAllCategoryList()
	}
	fun callgetAllClassificationList()= viewModelScope.launch{
		safegetAllClassificationList()
	}
	fun getticketHistoryByFilter(pageno:Int, pagesize: Int,ticketPendingSearchRequest: TicketPendingSearchRequest)= viewModelScope.launch{
		safeticketHistoryByFilter(pageno,pagesize,ticketPendingSearchRequest)
	}
	fun callgetticketTaskByFilter(ticketPendingSearchRequest: TicketPendingSearchRequest)= viewModelScope.launch{
		safegetticketTaskByFilter(ticketPendingSearchRequest)
	}
	
	fun callgetTicketTaskHistory(ticketno:String)= viewModelScope.launch{
		safegetTicketTaskHistory(ticketno)
	}
	fun callFileUploadAPI(files: File?)= viewModelScope.launch{
		safeFileUploadAPI(files)
	}
	
	
	fun callgetFindTicketById(ticketno:String)= viewModelScope.launch{
		safegetFindTicketById(ticketno)
	}
	fun callgetTicketdataById(ticketno:String)= viewModelScope.launch{
		safegetTicketdataById(ticketno)
	}
	fun callticketView(ticketno:String)= viewModelScope.launch{
		safeticketView(ticketno)
	}
	fun callupdateTicketTask(assignName:String,updateTicketTaskRequest: UpdateTicketTaskRequest)= viewModelScope.launch{
		safeupdateTicketTask(assignName,updateTicketTaskRequest)
	}
	fun callTicketSubCategory(category:String)= viewModelScope.launch{
		safeTicketSubCategory(category)
	}
	fun callupdateTrip(updateTripRequest: UpdateTripRequest)= viewModelScope.launch{
		safecallupdateTrip(updateTripRequest)
	}
	fun callaveTripFromThirdParty(saveTripRequest: SaveTripRequest)= viewModelScope.launch{
		safesaveTripFromThirdParty(saveTripRequest)
	}
	fun callTripByFilter(tripByFilterRequest: TripByFilterRequest)= viewModelScope.launch{
		safetripByFilter(tripByFilterRequest)
	}
	
	private suspend fun safeupdateTicketTask(assignName:String,updateTicketTaskRequest: UpdateTicketTaskRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = pendingTicketRepository.callupdateTicketTask(token,assignName,updateTicketTaskRequest)
				Log.v("update Ticket",responseSearchPO.toString())
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.UPDATE_TICKET_HISTORYDATA,null,null,null,null,null,null,null,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safegetTicketTaskHistory(ticketno: String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callgetTicketTaskHistory(token,ticketno)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.GET_TICKET_TASK_HISTORY,null,null,null,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safeticketView(ticketno: String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callticketView(token,ticketno)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.GETTICKETVIEW,null,null,null,null,null,null,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safegetFindTicketById(ticketno: String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callgetFindTicketById(token,ticketno)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.GETFIND_TICKET_TASK_BYID,null,null,null,null,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safegetTicketdataById(ticketno: String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callgetTicketdataById(token,ticketno)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.TICKET_DATA_BYID,null,null,null,null,null,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safegetAllCategoryList() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callgetAllCategoryList(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.GETALLCATEGORY,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	
	private suspend fun safegetAllClassificationList() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callgetAllClassificationList(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.GETALLCLASSIFICATIONS,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	
	private suspend  fun safegetticketTaskByFilter(ticketPendingSearchRequest: TicketPendingSearchRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callgetticketTaskByFilter(token,ticketPendingSearchRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.GETALL_OPEN_TICKET,null,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safeticketHistoryByFilter(pageno:Int, pagesize: Int,ticketPendingSearchRequest: TicketPendingSearchRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callgetticketHistoryByFilter(token,pageno,pagesize,ticketPendingSearchRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.GETHISTORY_TICKET_LIST,null,null,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safeTicketSubCategory(category:String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callTicketSubCategory(token,category)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.GETSUBALLCATEGORY,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safeAllManager() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callAllManager(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.GETMANAGER,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
				}
				}
			}
	private suspend fun safecallupdateTrip(updateTripRequest: UpdateTripRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callupdateTrip(token,updateTripRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.UPDATEATRIP,null,null,null,null,null,null,null,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	
	private suspend fun safesaveTripFromThirdParty(saveTripRequest: SaveTripRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.callsaveTripFromThirdParty(token,saveTripRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.SAVETRIPFROMTHIRDPARTY,null,null,null,null,null,null,null,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safetripByFilter(tripByFilterRequest: TripByFilterRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = pendingTicketRepository.calltripByFilter(token,tripByFilterRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.TRIPBYFILTER,null,null,null,null,null,null,null,null,null,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	
	private suspend fun safeFileUploadAPI(files: File?) {
		
		common.postValue(Resource1.Loading())
		try {
			
			if (Utility.isConnectingToInternet(context)) {
				
				val requestFile: RequestBody = RequestBody.create("multipart/form-data".toMediaTypeOrNull(), files!!)

				val body: MultipartBody.Part = MultipartBody.Part.createFormData("file", files.name, requestFile)
				val call = pendingTicketRepository.uploadFile(token,body)
				
				if (call != null) {
					if (call.isSuccessful) {
						call.body()?.let {
							
							common.postValue(Resource1.Success(PendingTicketResponseModel(ApiRequestReferralCode.UPLOAD_IMAGE,null,null,null,null,null,null,null,null,it)))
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
	
	override fun onCleared() {
		super.onCleared()
	}
}