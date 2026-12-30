package com.aurionpro.gsg_ipms.ui.manage_user.repository

import android.graphics.Bitmap
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.manage_user.data.request.UserManagementRequest
import com.aurionpro.gsg_ipms.ui.manage_user.data.request.adduser.AddUserRequest

class AddUserRepository {
    //Add Ticket - Basic
    suspend fun callState(token:String?) = RetrofitInstance.api.getState(token)
    suspend fun callDistrict(token:String?, state: String) = RetrofitInstance.api.getDistrict(token, state)

    //Add Ticket - OrgInfo
    suspend fun callDepartment(token:String?) = RetrofitInstance.api.getDepartmentName(token)
    suspend fun callOrganization(token:String?) = RetrofitInstance.api.getOrganization(token)
    suspend fun callRole(token:String?) = RetrofitInstance.api.getRoleList(token)
    suspend fun callManager(token:String?) = RetrofitInstance.api.getManager(token)
    suspend fun callUser(obj: AddUserRequest) = RetrofitInstance.api.getUser(obj)
    suspend fun callUploadPhoto(token:String?, obj: Bitmap) = RetrofitInstance.api.uploadPhoto(token, obj)
    suspend fun callEditUserProfile(token:String?, obj: GetProfileResponse) = RetrofitInstance.api.getEditUserProfile(token, obj)
}