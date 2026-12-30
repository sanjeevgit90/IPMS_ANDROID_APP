package com.aurionpro.gsg_ipms.ui.forgot_password.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest

class ForgotPasswordRepository(var activity: Activity) {
	suspend fun callForgotpassword(token:String?,username:String) = RetrofitInstance.api.forgotpassword(token,username)
	}