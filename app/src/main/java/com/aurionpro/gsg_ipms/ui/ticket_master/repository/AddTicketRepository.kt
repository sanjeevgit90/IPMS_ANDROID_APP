package com.aurionpro.gsg_ipms.ui.ticket_master.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.ticket_master.data.request.AllTicketsRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.TicketCreationResponse
import okhttp3.MultipartBody

class AddTicketRepository(var activity: Activity) {

    suspend fun callAllTickets(token: String?, page: Int, size: Int, obj: AllTicketsRequest) =
            RetrofitInstance.api.getAllTickets(token, page, size, obj)

    suspend fun callManager(token:String?) = RetrofitInstance.api.getManager(token)
    suspend fun callViewTicket(token:String?, tid: String) = RetrofitInstance.api.getViewTicket(token, tid)

    suspend fun callProject(token:String?) = RetrofitInstance.api.getProjectName(token)
    suspend fun callDept(token:String?) = RetrofitInstance.api.getDepartmentName(token)
    suspend fun callState(token:String?) = RetrofitInstance.api.getState(token)
    suspend fun callDistrict(token:String?, state: String) = RetrofitInstance.api.getDistrict(token, state)
    suspend fun callUniqueID(token:String?, pid: String) = RetrofitInstance.api.getUniqueID(token, pid)
    suspend fun callProblemReport(token:String?, pid: String) = RetrofitInstance.api.getProblemReport(token, pid)
    suspend fun callClassification(token:String?, pid: String) = RetrofitInstance.api.getClassification(token, pid)
    suspend fun callAsset(token:String?, uid: String) = RetrofitInstance.api.getAsset(token, uid)

    suspend fun callUserProfile(token:String?) = RetrofitInstance.api.getUserProfile(token)
    suspend fun callTicketCategory(token:String?) = RetrofitInstance.api.getTicketCategory(token)
    suspend fun callCatAndSub(token:String?, assetId: String) = RetrofitInstance.api.getCategoryAndSub(token, assetId)
    suspend fun callContact(token:String?, ownerID: String) = RetrofitInstance.api.getContact(token, ownerID)
    suspend fun callSubcategory(token:String?, categoryID: String) = RetrofitInstance.api.getTicketSubCategory(token, categoryID)

    suspend fun getTicket(token:String?, data: String) = RetrofitInstance.api.getTicket(token, data)

    suspend fun createTicket(token:String?, data: TicketCreationResponse) = RetrofitInstance.api.createTicket(token, data)
    suspend fun updateTicket(token:String?, data: TicketCreationResponse) = RetrofitInstance.api.updateTicket(token, data)

    suspend fun uploadFile(token:String?,file: MultipartBody.Part) = RetrofitInstance.api.uploadFile(token,file)
    suspend fun deleteFile(token:String?,filepath: String?) = RetrofitInstance.api.deleteFile(token,filepath)
}