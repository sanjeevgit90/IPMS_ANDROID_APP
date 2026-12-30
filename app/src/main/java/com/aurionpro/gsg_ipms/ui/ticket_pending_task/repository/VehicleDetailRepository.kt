package com.aurionpro.gsg_ipms.ui.forgot_password.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.model.triplogin.TripLogin
import com.aurionpro.gsg_ipms.model.tripsearch.TripDto
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.*
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.response.AddressResponse
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.network.RetrofitInstanceTrip
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

class VehicleDetailRepository(var activity: Activity) {
	suspend fun callTripLogin(loginTripRequest: LoginTripRequest) = RetrofitInstanceTrip.api.TripLogin(loginTripRequest)
	suspend fun callTripSearch(token:String?,searchTripRequest: SearchTripRequest) = RetrofitInstanceTrip.api.TripSearch(token,searchTripRequest)
	suspend fun callTripDestinationAddress(token:String?,lat:Double,long:Double) = RetrofitInstanceTrip.api.TripDestinationAddress(token,lat,long)
	
	suspend fun calltripByFilter(token:String?, tripByFilterRequest: TripByFilterRequest) = RetrofitInstance.api.tripByFilter(token, tripByFilterRequest)
	suspend fun callgetActiveVehicleList(token:String?) = RetrofitInstance.api.getActiveVehicleList(token)
	
	
	
}