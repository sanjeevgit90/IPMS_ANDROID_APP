package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.forgot_password.data.RoleManagementResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.RoleManagementRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.Gson
import kotlinx.coroutines.launch

import java.io.IOException

class RoleManagementViewModel(var context: Context, val roleManagementRepository: RoleManagementRepository): ViewModel() {
	val common: MutableLiveData<Resource1<RoleManagementResponseModel>> = MutableLiveData()
	var token:String?  = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	
	fun getCommon(): LiveData<Resource1<RoleManagementResponseModel>> {
		return common
	}
	fun callRoleList()= viewModelScope.launch{
		safeRoleList()
	}
	fun callDeactivateRole(rolename: String)= viewModelScope.launch{
		safeDeactivateRole(rolename)
	}
	
	private suspend fun safeRoleList() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = roleManagementRepository.callgetRoleList(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(RoleManagementResponseModel(ApiRequestReferralCode.GET_ROLELIST,it)))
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
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safeDeactivateRole(rolename:String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = roleManagementRepository.calldeactivateRole(token,rolename)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(RoleManagementResponseModel(ApiRequestReferralCode.DEACTIVATE_ROLE,null,it)))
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