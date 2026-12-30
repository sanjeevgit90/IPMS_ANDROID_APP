package com.aurionpro.gsg_ipms.ui.ticket_pending_task.network

import com.aurionpro.gsg_ipms.model.TaskMasterSearch1
import com.aurionpro.gsg_ipms.model.assets.*
import com.aurionpro.gsg_ipms.model.dashboard.DashboardAssetCountDto
import com.aurionpro.gsg_ipms.model.menu.DashboardCountDto
import com.aurionpro.gsg_ipms.model.menu.MenuDto
import com.aurionpro.gsg_ipms.model.periodic.PeriodicReportResultDto
import com.aurionpro.gsg_ipms.model.po.SearchTaskPOdto
import com.aurionpro.gsg_ipms.model.prs.*
import com.aurionpro.gsg_ipms.model.rc.RContractdto
import com.aurionpro.gsg_ipms.model.report.PostatusReportCountResultDto
import com.aurionpro.gsg_ipms.model.ticket.*
import com.aurionpro.gsg_ipms.model.triplogin.TripLogin
import com.aurionpro.gsg_ipms.model.tripsearch.TripDto
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.model.view_rc.RCViewSearchResult2
import com.aurionpro.gsg_ipms.model.viewpo.SearchResult
import com.aurionpro.gsg_ipms.model.viewpo.VenderComparisionResultDto
import com.aurionpro.gsg_ipms.model.viewpo.WorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.reports.po_summary_report.data.request.CategoryWiseRequest
import com.aurionpro.gsg_ipms.ui.asset_management.data.request.AssetManagementRequest
import com.aurionpro.gsg_ipms.ui.change_password.data.request.ChangePasswordRequest
import com.aurionpro.gsg_ipms.ui.login.data.request.LoginRequest
import com.aurionpro.gsg_ipms.ui.login.data.response.LoginApiResponse
import com.aurionpro.gsg_ipms.ui.po_task.data.request.PoTaskRequest
import com.aurionpro.gsg_ipms.ui.prs_master.data.request.PRSRequest
import com.aurionpro.gsg_ipms.ui.prs_task.data.request.PRSTaskRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOListdto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.ui.rate_contract.data.request.RCRequest
import com.aurionpro.gsg_ipms.ui.reports.monthly_payment_report.data.request.MonthlyPaymentReportRequest
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.request.PendingPaymentReportRequest
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.data.request.SupplierWiseRequest
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.data.response.PartyResponse
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.*
import com.aurionpro.gsg_ipms.ui.reset_password.data.request.ResetPasswordRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.request.AllTicketsRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.TicketCreationResponse
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.CategoryByAssetID
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.FileUploadResponse
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.contact.ContactByOwnerID
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.*
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.response.AddressResponse
import com.google.gson.JsonElement
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface ServicesAPITrip {
	
	
	//-------------Vehicle Details ----------------
	@POST("/business/login")
	suspend fun TripLogin(@Body request: LoginTripRequest): Response<TripLogin>
	@POST("/obd-search")
	suspend fun TripSearch(@Header("authToken") token: String?,@Body request: SearchTripRequest): Response<TripDto>
	
	@GET("/get-address")
	suspend fun TripDestinationAddress(@Header("authToken") token: String?,@Query("lat") lat: Double, @Query("long") long: Double): Response<AddressResponse>
	
	
}