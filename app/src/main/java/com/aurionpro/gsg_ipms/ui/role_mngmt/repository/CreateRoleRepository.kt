package com.aurionpro.gsg_ipms.ui.forgot_password.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.model.assginmenu.AssignMenuRightDto
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reset_password.data.request.ResetPasswordRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.FileUploadResponse
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

class CreateRoleRepository(var activity: Activity) {
	suspend fun callmenuhierarchy(token:String?) = RetrofitInstance.api.menuhierarchy(token)
	suspend fun callsaveRole(token:String?,assignMenuRightDto: AssignMenuRightDto) = RetrofitInstance.api.saveRole(token,assignMenuRightDto)
	suspend fun callupdateRole(token:String?,assignMenuRightDto: AssignMenuRightDto) = RetrofitInstance.api.updateRole(token,assignMenuRightDto)
	suspend fun callgetRoleRight_by_ID(token:String?,rolename:String) = RetrofitInstance.api.getRoleRight_by_ID(token,rolename)
	
	
}

