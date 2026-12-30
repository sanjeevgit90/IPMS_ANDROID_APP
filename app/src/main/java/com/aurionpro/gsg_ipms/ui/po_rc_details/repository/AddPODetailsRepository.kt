package com.aurionpro.gsg_ipms.ui.po_rc_details.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.model.TaskMasterSearch1
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import okhttp3.MultipartBody

class AddPODetailsRepository(activity: Activity) {
	suspend fun callPurchaseOrderinfo(token:String?,poid:String) =RetrofitInstance.api.getPurchaseOrderInfo(token,poid)
	suspend fun callRateContractinfo(token:String?,rcid:String) =RetrofitInstance.api.getRateContractInfo(token,rcid)
	suspend fun callPoHistoryById(token:String?,rcid:String) =RetrofitInstance.api.getPoHistoryById(token,rcid)
	suspend fun callRcHistoryById(token:String?,rcid:String) =RetrofitInstance.api.getRcHistoryById(token,rcid)
	suspend fun callVendorComparision(token:String?,id:String) =RetrofitInstance.api.getVendorComparision(token,id)
	suspend fun callupdatePoTask(token:String?,taskRequest: TaskMasterSearch1) =RetrofitInstance.api.updatePoTask(token,taskRequest)
	suspend fun callupdateRcTask(token:String?,taskRequest: TaskMasterSearch1) =RetrofitInstance.api.updateRCTask(token,taskRequest)
	//suspend fun callUploadPoAttachment(poimage:String,file: MultipartBody.Part) =RetrofitInstance.api.uploadPoAttachment(poimage,file)
	suspend fun calluploadPoAttachment(token:String?,foldername:String,file: MultipartBody.Part) = RetrofitInstance.api.uploadPoAttachment(token,foldername,file)
	suspend fun deleteFile(token:String?,filepath: String?) =RetrofitInstance.api.deleteFile(token,filepath)
	
	
	
}