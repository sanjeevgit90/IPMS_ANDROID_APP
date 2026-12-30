package com.aurionpro.gsg_ipms.ui.asset_management.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.model.assets.AssetLocationDetailsResultDto
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.asset_management.data.request.AssetManagementRequest
import com.aurionpro.gsg_ipms.ui.asset_management.data.request.AssetUpdateRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.CityWiseReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.TicketMisRequest

class AssetManagementRepository(var activity: Activity) {

    suspend fun callProject(token:String?) = RetrofitInstance.api.getProjectName(token)
    suspend fun callTicketCategory(token:String?) = RetrofitInstance.api.getTicketCategory(token)
    suspend fun callActiveCity(token:String?, loc: String) = RetrofitInstance.api.getActiveCity(token, loc)
    suspend fun callState(token:String?) = RetrofitInstance.api.getState(token)
    suspend fun callDistrict(token:String?, state: String) = RetrofitInstance.api.getDistrict(token, state)
    suspend fun callSubcategory(token:String?, categoryID: String) = RetrofitInstance.api.getTicketSubCategory(token, categoryID)
    suspend fun callAssetByFilter(token: String?, page: Int, size: Int, obj: AssetManagementRequest) = RetrofitInstance.api.getAssetByFilter(token, page, size, obj)

    suspend fun callPoliceStationFromCity(token:String?, city:String) = RetrofitInstance.api.getPoliceStationFromCity(token, city)
    suspend fun callLocationFromPoliceStation(token:String?, pstn:String) = RetrofitInstance.api.getLocationFromPoliceStation(token, pstn)
    suspend fun callAllLocationList(token:String?) = RetrofitInstance.api.getAllLocationList(token)
    suspend fun callAuditTrail(token:String?, id: String) = RetrofitInstance.api.getAuditTrail(token, id)
    suspend fun callUpdateAsset(token:String?, obj: AssetUpdateRequest) = RetrofitInstance.api.getUpdateAsset(token, obj)

}