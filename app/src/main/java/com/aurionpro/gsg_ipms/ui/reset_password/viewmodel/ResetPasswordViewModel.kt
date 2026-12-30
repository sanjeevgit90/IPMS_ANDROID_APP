package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.forgot_password.data.ResetpasswordResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository
import com.aurionpro.gsg_ipms.ui.reset_password.data.request.ResetPasswordRequest
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.launch
import java.io.IOException

class ResetPasswordViewModel(var context: Context, val resetPasswordRepository: ResetPasswordRepository): ViewModel() {
	val common: MutableLiveData<Resource1<ResetpasswordResponseModel>> = MutableLiveData()
	var token:String?  = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	
	
	fun callResetpassword(resetPasswordRequest: ResetPasswordRequest)= viewModelScope.launch{
		safeResetpassword(resetPasswordRequest)
	}
	
	
	private suspend fun safeResetpassword(resetPasswordRequest: ResetPasswordRequest) {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = resetPasswordRepository.callResetpassword(token,resetPasswordRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(ResetpasswordResponseModel(ApiRequestReferralCode.RESET_PASSWORD)))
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
					common.postValue(Resource1.Error(null,"Conversion Error"))
					
				}
				}
				}
			}
		
	
	override fun onCleared() {
		super.onCleared()
	}
}