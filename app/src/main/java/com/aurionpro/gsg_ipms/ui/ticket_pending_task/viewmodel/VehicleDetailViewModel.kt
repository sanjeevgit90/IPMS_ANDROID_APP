package com.aurionpro.gsg_ipms.ui.ticket_pending_task.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.model.prs.PRSTaskByIdDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.forgot_password.data.PendingTicketResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.data.VehicleDetailsResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.VehicleDetailRepository
import com.aurionpro.gsg_ipms.ui.prs_master.data.PRSCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.prs_master.data.request.PRSRequest
import com.aurionpro.gsg_ipms.ui.prs_master.repository.AddPRSMasterRepository
import com.aurionpro.gsg_ipms.ui.prs_task.data.PRSTaskCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.prs_task.data.request.PRSTaskRequest
import com.aurionpro.gsg_ipms.ui.prs_task.repository.AddPRSTaskRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.data.PoCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.LoginTripRequest
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.SearchTripRequest
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.TripByFilterRequest
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.network.RetrofitInstanceTrip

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

class VehicleDetailViewModel(var context: Context, val vehicleDetailRepository: VehicleDetailRepository): ViewModel() {
	val common: MutableLiveData<Resource1<VehicleDetailsResponseModel>> = MutableLiveData()
	var token:String?=null
	init {
		token = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	}
	fun callTripLogin(loginTripRequest: LoginTripRequest)= viewModelScope.launch{
		safeTripLogin(loginTripRequest)
	}
	fun callTripSearch(token:String?,searchTripRequest: SearchTripRequest)= viewModelScope.launch{
		safeTripSearch(token,searchTripRequest)
	}
	fun callTripByFilter(tripByFilterRequest: TripByFilterRequest)= viewModelScope.launch{
		safetripByFilter(tripByFilterRequest)
	}
	fun callgetActiveVehicleList()= viewModelScope.launch{
		safegetActiveVehicleList()
	}
	fun callTripDestinationAddress(token:String?,lat:Double,long:Double)= viewModelScope.launch{
		safeTripDestinationAddress(token,lat,long)
	}
	
	private suspend fun safeTripLogin(loginTripRequest: LoginTripRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = vehicleDetailRepository.callTripLogin(loginTripRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(VehicleDetailsResponseModel(ApiRequestReferralCode.TRIPLOGIN,it)))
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
	private suspend fun safeTripSearch(token:String?,searchTripRequest: SearchTripRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = vehicleDetailRepository.callTripSearch(token,searchTripRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(VehicleDetailsResponseModel(ApiRequestReferralCode.TRIPSEARCH,null,it)))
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
	private suspend fun safetripByFilter(tripByFilterRequest: TripByFilterRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = vehicleDetailRepository.calltripByFilter(token,tripByFilterRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(VehicleDetailsResponseModel(ApiRequestReferralCode.TRIPBYFILTER,null,null,null,null,it)))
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
	private suspend fun safegetActiveVehicleList() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = vehicleDetailRepository.callgetActiveVehicleList(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(VehicleDetailsResponseModel(ApiRequestReferralCode.ACTIVEVEHICLELIST,null,null,it)))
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
	private suspend fun safeTripDestinationAddress(token:String?,lat:Double,long:Double) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = vehicleDetailRepository.callTripDestinationAddress(token,lat,long)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(VehicleDetailsResponseModel(ApiRequestReferralCode.TRIPDESTINATIONADDRESS,null,null,null,null,null,it,lat,long)))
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
	
	override fun onCleared() {
		super.onCleared()
	}
}