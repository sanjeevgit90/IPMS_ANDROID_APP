package com.aurionpro.gsg_ipms.ui.forgot_password.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.change_password.data.request.ChangePasswordRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest

class ChangePasswordRepository(var activity: Activity) {
	suspend fun callChangepassword(token:String?,changePasswordRequest: ChangePasswordRequest) = RetrofitInstance.api.changepassword(token,changePasswordRequest)
	}