package com.aurionpro.gsg_ipms.ui.home.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.model.dashboard.DashboardAssetCountDto
import com.aurionpro.gsg_ipms.model.menu.DashboardCountDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.home.data.DashboardCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.home.repository.DashboardRepository
import com.aurionpro.gsg_ipms.ui.prs_master.data.PRSCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.prs_master.data.request.PRSRequest
import com.aurionpro.gsg_ipms.ui.prs_master.repository.AddPRSMasterRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.data.PoCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository
import com.aurionpro.gsg_ipms.ui.ticket_master.data.CommonListResponseModel
import com.aurionpro.gsg_ipms.utility.Resource

import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import java.io.IOException

class DashboardViewModel(var context: Context, val dashboardRepository:DashboardRepository): ViewModel() {
	val common: MutableLiveData<Resource1<DashboardCommonListResponseModel>> = MutableLiveData()
	var token:String?=null
	init {
		token = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	}
	
	fun callTasknDashboardCount()= viewModelScope.launch{
		safeTasknDashboardCount()
		//safeDashboardCount()
	}
	
	private suspend fun safeTasknDashboardCount() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				try {
					val responseTaskcount = dashboardRepository.calltTaskCount(token)
					if (responseTaskcount.isSuccessful) {
						responseTaskcount.body()?.let {
							common.postValue(Resource1.Success(DashboardCommonListResponseModel(ApiRequestReferralCode.GETPOTASKCOUNT, it)))
						}
					} else {
						common.postValue(Resource1.Error(responseTaskcount.errorBody()?.charStream(), "Server Error"))
					}
				} catch (t: Throwable) {
					when (t) {
						is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
						else -> common.postValue(Resource1.Error(null, "Conversion Error"))
					}
				}
				try {
					val responseSearchPO = dashboardRepository.callDashboardCount(token)
					if (responseSearchPO.isSuccessful) {
						responseSearchPO.body()?.let {
							common.postValue(Resource1.Success(DashboardCommonListResponseModel(ApiRequestReferralCode.GET_DASHBOARD_COUNT, null, it)))
						}
					} else {
						common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(), "Server Error"))
					}
					
					
				} catch (t: Throwable) {
					when (t) {
						is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
						else -> common.postValue(Resource1.Error(null, "Conversion Error"))
					}
				}
			}
					else {
						common.postValue(Resource1.Error(null, "No internet connection"))
					}
				
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> common.postValue(Resource1.Error(null,"Network Failure"))
				else -> common.postValue(Resource1.Error(null,"Conversion Error"))
			}
		}
	}
	private suspend fun safeDashboardCount() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
					val responseTaskcount = dashboardRepository.calltTaskCount(token)
					Log.d("TAG", "POTasjCOUNT1 $responseTaskcount")
					if (responseTaskcount.isSuccessful) {
						responseTaskcount.body()?.let {
							Log.d("TAG", "POTasjCOUNT2 $responseTaskcount")
							common.postValue(Resource1.Success(DashboardCommonListResponseModel(ApiRequestReferralCode.GETPOTASKCOUNT, dashboardCountDto=it,null)))
						}
					} else {
						Log.d("TAG", "POTasjCOUNT3 $responseTaskcount")
						common.postValue(Resource1.Error(responseTaskcount.errorBody()?.charStream(), "Server Error"))
					
				}
					/*val responseSearchPO = dashboardRepository.callDashboardCount(token)
					Log.d("TAG", "DashboardCOUNT1 $responseSearchPO")
					if (responseSearchPO.isSuccessful) {
						responseSearchPO.body()?.let {
							Log.d("TAG", "DashboardCOUNT2 $responseSearchPO")
							common.postValue(Resource1.Success(DashboardCommonListResponseModel(ApiRequestReferralCode.GET_DASHBOARD_COUNT, null, dashboardAssetCountDto=it)))
						}
					} else {
						Log.d("TAG", "DashboardCOUNT3 $responseSearchPO")
						common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(), "Server Error"))
					}*/
				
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