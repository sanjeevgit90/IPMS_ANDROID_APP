package com.aurionpro.gsg_ipms.ui.forgot_password.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.*
import okhttp3.MultipartBody

class PendingTicketRepository(var activity: Activity) {
	suspend fun callAllManager(token:String?) = RetrofitInstance.api.getallManager(token)
	suspend fun callgetAllCategoryList(token:String?) = RetrofitInstance.api.getAllCategoryList(token)
	suspend fun callgetAllClassificationList(token:String?) = RetrofitInstance.api.getAllClassificationList(token)
	suspend fun callgetticketTaskByFilter(token:String?,ticketPendingSearchRequest: TicketPendingSearchRequest) = RetrofitInstance.api.getticketTaskByFilter(token,ticketPendingSearchRequest)
	suspend fun callgetticketHistoryByFilter(token:String?,pageno:Int, pagesize: Int,ticketPendingSearchRequest: TicketPendingSearchRequest) = RetrofitInstance.api.getticketHistoryByFilter(token,pageno,pagesize,ticketPendingSearchRequest)
	
	suspend fun callgetTicketTaskHistory(token:String?,ticketno:String) = RetrofitInstance.api.getTicketTaskHistory(token,ticketno)
	suspend fun callgetFindTicketById(token:String?,ticketno:String) = RetrofitInstance.api.getFindTicketById(token,ticketno)
	suspend fun callgetTicketdataById(token:String?,ticketno:String) = RetrofitInstance.api.getTicketdataById(token,ticketno)
	suspend fun callticketView(token:String?,ticketno:String) = RetrofitInstance.api.ticketView(token,ticketno)
	suspend fun callupdateTicketTask(token:String?,assignName:String,updateTicketTaskRequest: UpdateTicketTaskRequest) = RetrofitInstance.api.updateTicketTask(token,assignName,updateTicketTaskRequest)
	suspend fun uploadFile(token:String?,file: MultipartBody.Part) = RetrofitInstance.api.uploadFile(token,file)
	suspend fun callTicketSubCategory(token:String?, category: String) = RetrofitInstance.api.getTicketSubCategory(token, category)
	suspend fun callupdateTrip(token:String?, updateTripRequest: UpdateTripRequest) = RetrofitInstance.api.updateTrip(token, updateTripRequest)
	suspend fun callsaveTripFromThirdParty(token:String?, saveTripRequest: SaveTripRequest) = RetrofitInstance.api.saveTripFromThirdParty(token, saveTripRequest)
	suspend fun calltripByFilter(token:String?, tripByFilterRequest: TripByFilterRequest) = RetrofitInstance.api.tripByFilter(token, tripByFilterRequest)
	
	}
