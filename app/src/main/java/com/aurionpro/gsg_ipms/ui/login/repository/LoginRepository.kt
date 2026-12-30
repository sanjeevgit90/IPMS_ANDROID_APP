package com.aurionpro.gsg_ipms.ui.forgot_password.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.login.data.request.LoginRequest
import com.aurionpro.gsg_ipms.ui.reset_password.data.request.ResetPasswordRequest

class LoginRepository(var activity: Activity) {
	suspend fun callLogin(loginRequest: LoginRequest) = RetrofitInstance.api.login(loginRequest)
	suspend fun callGetDrawermenu(token:String?) = RetrofitInstance.api.getDrawermenu(token)
	}
