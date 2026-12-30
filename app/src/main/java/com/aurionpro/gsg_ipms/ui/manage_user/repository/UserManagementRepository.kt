package com.aurionpro.gsg_ipms.ui.manage_user.repository

import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.manage_user.data.request.UserManagementRequest

class UserManagementRepository {
    suspend fun callDepartmentName(token: String?) = RetrofitInstance.api.getDepartmentName(token)
    suspend fun callOrganization(token: String?) = RetrofitInstance.api.getOrganization(token)
    suspend fun callUserProfileByFilter(token: String?, page: Int, size: Int, obj: UserManagementRequest) = RetrofitInstance.api.getUserProfileByFilter(token, page, size, obj)
    suspend fun callUserProfile(token: String?, id: String) = RetrofitInstance.api.getUserProfile(token, id)

    suspend fun callRoleList(token: String?) = RetrofitInstance.api.getRoleList(token)
    suspend fun callLockProfile(token: String?, id: String) = RetrofitInstance.api.getLockProfile(token, id)
    suspend fun callUnlockProfile(token: String?, id: String) = RetrofitInstance.api.getUnlockProfile(token, id)
    suspend fun callDeleteUserProfile(token: String?, id: String) = RetrofitInstance.api.deleteUserProfile(token, id)

    //Add Ticket - Basic
    suspend fun callState(token:String?) = RetrofitInstance.api.getState(token)
    suspend fun callDistrict(token:String?, state: String) = RetrofitInstance.api.getDistrict(token, state)

    //Add Ticket - OrgInfo
}