package com.aurionpro.gsg_ipms.ui.forgot_password.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reset_password.data.request.ResetPasswordRequest

class ResetPasswordRepository(var activity: Activity) {
	suspend fun callResetpassword(token:String?,resetPasswordRequest: ResetPasswordRequest) = RetrofitInstance.api.resetpassword(token,resetPasswordRequest)
	}