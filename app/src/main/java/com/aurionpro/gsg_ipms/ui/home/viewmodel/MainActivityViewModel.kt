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
import com.aurionpro.gsg_ipms.ui.home.data.MainActivityResponseModel
import com.aurionpro.gsg_ipms.ui.home.data.request.MobilekeyRequest
import com.aurionpro.gsg_ipms.ui.home.repository.DashboardRepository
import com.aurionpro.gsg_ipms.ui.home.repository.MainActivityRepository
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

class MainActivityViewModel(var context: Context, val mainActivityRepository:MainActivityRepository): ViewModel() {
	val common: MutableLiveData<Resource1<MainActivityResponseModel>> = MutableLiveData()
	var token:String?=null
	init {
		token = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	}
	
	fun calltsaveMobileAppKey(mobilekeyRequest: MobilekeyRequest)= viewModelScope.launch{
		safetsaveMobileAppKey(mobilekeyRequest)
		//safeDashboardCount()
	}
	
	private suspend fun safetsaveMobileAppKey(mobilekeyRequest: MobilekeyRequest) {
		//common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				try {
					val responseTaskcount = mainActivityRepository.calltsaveMobileAppKey(token,mobilekeyRequest)
					if (responseTaskcount.isSuccessful) {
						responseTaskcount.body()?.let {
							common.postValue(Resource1.Success(MainActivityResponseModel(ApiRequestReferralCode.SAVEMOBILEAPPKEY, it)))
						}
					} else {
						common.postValue(Resource1.Error(responseTaskcount.errorBody()?.charStream(), "Server Error"))
					}
				} catch (t: Throwable) {
					when (t) {
						is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
						else -> common.postValue(Resource1.Error(null, t.message))
					}
				}
				
			}
			else {
						common.postValue(Resource1.Error(null, "No internet connection"))
					}
				
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> common.postValue(Resource1.Error(null,"Network Failure"))
				else -> common.postValue(Resource1.Error(null,t.message))
			}
		}
	}
	
	override fun onCleared() {
		super.onCleared()
	}
}