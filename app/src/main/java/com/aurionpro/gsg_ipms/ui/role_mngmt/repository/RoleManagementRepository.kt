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

class RoleManagementRepository(var activity: Activity) {
	suspend fun callgetRoleList(token:String?) = RetrofitInstance.api.getRoleRightList(token)
	suspend fun calldeactivateRole(token:String?,rolename: String) = RetrofitInstance.api.deactivateRole(token,rolename)
	
	
}
