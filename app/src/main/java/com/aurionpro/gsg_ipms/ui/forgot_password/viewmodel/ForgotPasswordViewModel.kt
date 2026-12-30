package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.forgot_password.data.ForgotpasswordResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.data.ResetpasswordResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ForgotPasswordRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException
import java.net.HttpURLConnection

class ForgotPasswordViewModel(var context: Context, val forgotPasswordRepository: ForgotPasswordRepository): ViewModel() {
	val common: MutableLiveData<Resource1<ForgotpasswordResponseModel>> = MutableLiveData()
	var token:String?  = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	
	
	fun callForgotpassword(username:String)= viewModelScope.launch{
		safeForgotpassword(username)
	}
	
	
	private suspend fun safeForgotpassword(username:String) {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = forgotPasswordRepository.callForgotpassword(token,username)
				if (responseSearchPO.code() == HttpURLConnection.HTTP_OK) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(ForgotpasswordResponseModel(ApiRequestReferralCode.FORGOT_PASSWORD)))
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
					common.postValue(Resource1.Error(null,t.message))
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