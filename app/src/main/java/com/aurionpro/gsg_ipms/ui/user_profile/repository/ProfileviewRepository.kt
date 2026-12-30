package com.aurionpro.gsg_ipms.ui.forgot_password.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reset_password.data.request.ResetPasswordRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.FileUploadResponse
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

class ProfileviewRepository(var activity: Activity) {
	suspend fun callgetProfilebyId(token:String?,profileid: String) = RetrofitInstance.api.getProfilebyId(token,profileid)
	suspend fun callgetMyprofile(token:String?) = RetrofitInstance.api.getMyprofile(token)
	suspend fun callgetUserProfile(token:String?,userid: String) = RetrofitInstance.api.getUserProfile(token,userid)
	suspend fun callDepartment(token:String?) = RetrofitInstance.api.getDepartmentName(token)
	suspend fun callOrganization(token:String?) = RetrofitInstance.api.getOrganization(token)
	suspend fun callDistrict(token:String?, state: String) = RetrofitInstance.api.getDistrict(token, state)
	suspend fun callState(token:String?) = RetrofitInstance.api.getState(token)
	suspend fun callAllManager(token:String?) = RetrofitInstance.api.getallManager(token)
	suspend fun callgetEditUserProfile(token:String?,getProfileResponse: GetProfileResponse) = RetrofitInstance.api.getEditUserProfile(token,getProfileResponse)
	suspend fun calluploadProfileImage(token:String?,file: MultipartBody.Part) = RetrofitInstance.api.uploadProfileImage(token,file)
	
}

