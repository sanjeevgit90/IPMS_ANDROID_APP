package com.aurionpro.gsg_ipms.ui.po_task.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.model.TaskMasterSearch1
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.po_task.data.request.PoTaskRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import okhttp3.MultipartBody
import retrofit2.http.Body

class AddPOTaskRepository(var activity: Activity) {
	suspend fun callProject(token:String?) = RetrofitInstance.api.getProjectName(token)
	suspend fun callparty(token:String?) = RetrofitInstance.api.getparty(token)
	suspend fun callAllPoTask(token:String?,poTaskRequest: PoTaskRequest) = RetrofitInstance.api.getAllPoTask(token,poTaskRequest)
	suspend fun callPoHistoryById(token:String?,rcid:String) =RetrofitInstance.api.getPoHistoryById(token,rcid)
	suspend fun callRcHistoryById(token:String?,rcid:String) =RetrofitInstance.api.getRcHistoryById(token,rcid)
	suspend fun callupdatePoTask(token:String?,taskRequest: TaskMasterSearch1) =RetrofitInstance.api.updatePoTask(token,taskRequest)
	suspend fun callupdateRcTask(token:String?,taskRequest: TaskMasterSearch1) =RetrofitInstance.api.updateRCTask(token,taskRequest)
	suspend fun calluploadPoAttachment(token:String?,foldername:String,file: MultipartBody.Part) = RetrofitInstance.api.uploadPoAttachment(token,foldername,file)
	suspend fun deleteFile(token:String?,filepath: String?) =RetrofitInstance.api.deleteFile(token,filepath)
	
}