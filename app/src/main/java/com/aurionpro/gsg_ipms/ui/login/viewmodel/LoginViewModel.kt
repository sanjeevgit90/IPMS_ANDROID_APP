package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorWithStatus
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorWithStatusCode
import com.aurionpro.gsg_ipms.ui.forgot_password.data.LoginResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.data.ResetpasswordResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.LoginRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository
import com.aurionpro.gsg_ipms.ui.login.data.request.LoginRequest
import com.aurionpro.gsg_ipms.ui.reset_password.data.request.ResetPasswordRequest
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.Gson
import com.google.gson.JsonElement
import kotlinx.coroutines.launch
import java.io.IOException

class LoginViewModel(var context: Context, val loginRepository: LoginRepository): ViewModel() {
	val common: MutableLiveData<Resource1<LoginResponseModel>> = MutableLiveData()
	
	fun callLogin(loginRequest: LoginRequest)= viewModelScope.launch{
		safeLogin(loginRequest)
	}
	fun callGetDrawermenu()= viewModelScope.launch{
		safeGetDrawermenu()
	}
	
	
	private suspend fun safeLogin(loginRequest: LoginRequest) {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				//Log.v("token",token)
				val responseSearchPO = loginRepository.callLogin(loginRequest)
				Log.v("menudrawer",responseSearchPO.toString())
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(LoginResponseModel(ApiRequestReferralCode.LOGIN,it)))
					}
				} else {
					/*val gson = Gson()
					var errorWithStatusCode : JsonElement?= gson.fromJson(responseSearchPO.errorBody()?.charStream(), JsonElement::class.java)
					Log.v("safeLogin",errorWithStatusCode.toString())*/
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
					common.postValue(Resource1.Error(null,"Conversion Error"))
					
				}
				}
				}
			}
	private suspend fun safeGetDrawermenu() {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				var token:String?  = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
				Log.v("token","token::"+token)
				val responseSearchPO = loginRepository.callGetDrawermenu(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(LoginResponseModel(ApiRequestReferralCode.GETMENU,null,it)))
					}
				} else {
					/*val gson = Gson()
					var errorWithStatusCode : JsonElement?= gson.fromJson(responseSearchPO.errorBody()?.charStream(), JsonElement::class.java)
					Log.v("safeGetDrawermenu",errorWithStatusCode.toString())*/
					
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
					common.postValue(Resource1.Error(null,"Conversion Error"))
					
				}
			}
		}
	}
	
	override fun onCleared() {
		super.onCleared()
	}
}