package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.CityWiseReportRequest

class CityWiseReportRepository(var activity: Activity) {

    suspend fun callAllCity(token: String?) = RetrofitInstance.api.getAllCity(token)
    suspend fun callActiveCity(token:String?, loc: String) = RetrofitInstance.api.getActiveCity(token, loc)
    suspend fun callAssetById(token:String?, id: String) = RetrofitInstance.api.getAssetById(token, id)
    suspend fun callAssetByFilter(token: String?, page: Int, size: Int, obj: CityWiseReportRequest) = RetrofitInstance.api.getAssetByFilter(token, page, size, obj)
    suspend fun callActiveLocationFromCity(token:String?, loc:String) = RetrofitInstance.api.getActiveLocationFromCity(token, loc)

}