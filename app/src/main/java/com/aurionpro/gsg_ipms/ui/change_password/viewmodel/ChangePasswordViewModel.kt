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
import com.aurionpro.gsg_ipms.ui.change_password.data.request.ChangePasswordRequest
import com.aurionpro.gsg_ipms.ui.forgot_password.data.ChangepasswordResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.data.ResetpasswordResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ChangePasswordRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.Gson
import kotlinx.coroutines.launch
import java.io.IOException

class ChangePasswordViewModel(var context: Context, val changePasswordRepository: ChangePasswordRepository): ViewModel() {
	val common: MutableLiveData<Resource1<ChangepasswordResponseModel>> = MutableLiveData()
	var token:String?  = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	
	
	fun callChangepassword(changePasswordRequest: ChangePasswordRequest)= viewModelScope.launch{
		safeChangepassword(changePasswordRequest)
	}
	
	
	private suspend fun safeChangepassword(changePasswordRequest: ChangePasswordRequest) {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				val responseSearchPO = changePasswordRepository.callChangepassword(token,changePasswordRequest)
				Log.v("httpcode",responseSearchPO.code().toString())
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(ChangepasswordResponseModel(ApiRequestReferralCode.CHANGE_PASSWORD)))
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
					common.postValue(Resource1.Error(null,"Conversion Error"))
					
				}
				}
				}
			}
		
	
	override fun onCleared() {
		super.onCleared()
	}
}