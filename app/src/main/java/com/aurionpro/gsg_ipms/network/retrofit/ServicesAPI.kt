package com.aurionpro.gsg_ipms.network.retrofit

import android.graphics.Bitmap
import com.aurionpro.gsg_ipms.model.TaskMasterSearch1
import com.aurionpro.gsg_ipms.model.assets.*
import com.aurionpro.gsg_ipms.model.assginmenu.AssignMenuRightDto
import com.aurionpro.gsg_ipms.model.dashboard.DashboardAssetCountDto
import com.aurionpro.gsg_ipms.model.menu.DashboardCountDto
import com.aurionpro.gsg_ipms.model.menu.MenuDto
import com.aurionpro.gsg_ipms.model.organisation.OrganizationDto
import com.aurionpro.gsg_ipms.model.periodic.PeriodicReportResultDto
import com.aurionpro.gsg_ipms.model.po.SearchTaskPOdto
import com.aurionpro.gsg_ipms.model.prs.*
import com.aurionpro.gsg_ipms.model.rc.RContractdto
import com.aurionpro.gsg_ipms.model.report.PostatusReportCountResultDto
import com.aurionpro.gsg_ipms.model.ticket.*
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.model.view_rc.RCViewSearchResult2
import com.aurionpro.gsg_ipms.model.viewpo.SearchResult
import com.aurionpro.gsg_ipms.model.viewpo.VenderComparisionResultDto
import com.aurionpro.gsg_ipms.model.viewpo.WorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.reports.po_summary_report.data.request.CategoryWiseRequest
import com.aurionpro.gsg_ipms.ui.asset_management.data.reponse.AssetUpdateResponse
import com.aurionpro.gsg_ipms.ui.asset_management.data.request.AssetManagementRequest
import com.aurionpro.gsg_ipms.ui.asset_management.data.request.AssetUpdateRequest
import com.aurionpro.gsg_ipms.ui.change_password.data.request.ChangePasswordRequest
import com.aurionpro.gsg_ipms.ui.home.data.request.MobilekeyRequest
import com.aurionpro.gsg_ipms.ui.login.data.request.LoginRequest
import com.aurionpro.gsg_ipms.ui.login.data.response.LoginApiResponse
import com.aurionpro.gsg_ipms.ui.manage_user.data.request.UserManagementRequest
import com.aurionpro.gsg_ipms.ui.manage_user.data.request.adduser.AddUserRequest
import com.aurionpro.gsg_ipms.ui.manage_user.data.respose.AddUserResponse
import com.aurionpro.gsg_ipms.ui.manage_user.data.respose.UnlockProfileResponse
import com.aurionpro.gsg_ipms.ui.munu_mngmt.data.request.MenuFilterRequest
import com.aurionpro.gsg_ipms.ui.munu_mngmt.data.request.SaveUpdateMenuRequest
import com.aurionpro.gsg_ipms.ui.org_mngmt.data.request.OrganizationMasterRequest
import com.aurionpro.gsg_ipms.ui.po_task.data.request.PoTaskRequest
import com.aurionpro.gsg_ipms.ui.prs_master.data.request.PRSRequest
import com.aurionpro.gsg_ipms.ui.prs_task.data.request.PRSTaskRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOListdto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.ui.rate_contract.data.request.RCRequest
import com.aurionpro.gsg_ipms.ui.reports.monthly_payment_report.data.request.MonthlyPaymentReportRequest
import com.aurionpro.gsg_ipms.ui.reports.monthly_payment_report.data.response.MonthlyPaymentReportResponse
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.request.PendingPaymentReportRequest
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.response.PendingPaymentResponse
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
import com.google.gson.JsonElement
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface ServicesAPI {
	
	
	// Common API
	@GET("/ipms/ipms/project/selectionlist")
	suspend fun getProjectName(@Header("authorization") token: String?): Response<List<Common>>
	
	@GET("/ipms/ipms/department/selectionlist")
	suspend fun getDepartmentName(@Header("authorization") token: String?): Response<List<Common>>
	
	@GET("/ipms/ipms/geograpghy/getActiveState")
	suspend fun getState(@Header("authorization") token: String?): Response<List<Common>>
	
	@GET("/ipms/ipms/geograpghy/getActiveDistrict/{state}")
	suspend fun getDistrict(@Header("authorization") token: String?, @Path("state") state: String): Response<List<Common>>
	
	@GET("/ipms/ipms/organization/selectionlist")
	suspend fun getOrganization(@Header("authorization") token: String?): Response<List<Common>>
	
	@GET("/ipms/ipms/party/getpartyselectionlist")
	suspend fun getparty(@Header("authorization") token: String?): Response<List<Common>>
	
	@GET("/ipms/ipms/userprofile/selectionlist")
	suspend fun getallManager(@Header("authorization") token: String?): Response<List<Common>>
	
	@GET("/ipms/ipms/purchaseorder/getpurchaseorderinfo/{poid}")
	suspend fun getPurchaseOrderInfo(@Header("authorization") token: String?, @Path("poid") poid: String): Response<SearchResult>
	
	///// Purchase Order
	@POST("/ipms/ipms/purchaseorder/getallpobyfilter")
	suspend fun getSearchPO(@Header("authorization") token: String?, @Query("page") page: Int,
                            @Query("size") size: Int,
                            @Body request: PoRequest): Response<SearchPOdto>
	
    
	@GET("/ipms/ipms/vendorcomparison/getvendorcomparisonsbypoid/{id}")
    suspend fun getVendorComparision(@Header("authorization") token: String?, @Path("id") id: String): Response<List<VenderComparisionResultDto>>
    
    
    //Rate Contract
	@POST("/ipms/ipms/ratecontract/getallrcbyfilter")
	suspend fun getSearchRc(@Header("authorization") token: String?, @Query("page") page: Int,
                            @Query("size") size: Int,
                            @Body request: RCRequest): Response<RContractdto>
   
    @GET("/ipms/ipms/ratecontract/getratecontractinfo/{rcid}")
    suspend fun getRateContractInfo(@Header("authorization") token: String?, @Path("rcid") rcid: String): Response<RCViewSearchResult2>
    
    @GET("/ipms/ipms/rctask/getrchistorybyid/{rcid}")
    suspend fun getRcHistoryById(@Header("authorization") token: String?, @Path("rcid") rcid: String): Response<List<WorkFlowHistoryResultDto>>
    
    @GET("/ipms/ipms/potask/getpohistorybyid/{rcid}")
    suspend fun getPoHistoryById(@Header("authorization") token: String?, @Path("rcid") rcid: String): Response<List<WorkFlowHistoryResultDto>>
    
    //PRS
	@POST("/ipms/ipms/prs/getallprsbyfilter")
	suspend fun getSearchPRS(@Header("authorization") token: String?, @Query("page") page: Int,
                             @Query("size") size: Int, @Body request: PRSRequest): Response<PRSSearchDto>
    @POST("/ipms/ipms/prstask/getallprshistorytasks")
    suspend fun getAllprsHistoryTasks(@Header("authorization") token: String?, @Query("page") page: Int,
                                      @Query("size") size: Int, @Body request: PRSTaskRequest): Response<PRSTaskDto>
    @GET("/ipms/ipms/prstask/getprstaskhistorybyid/{prsid}")
    suspend fun getPRSTaskHisotyById(@Header("authorization") token: String?, @Path("prsid") prsid: String): Response<List<PRSWorkFlowHistoryResultDto>>
    
    @GET("/ipms/ipms/prs/getPrsView/{id}")
    suspend fun getPRSView(@Header("authorization") token: String?, @Path("id") id: String): Response<PRSViewResultDto>
    
    //PO Task
	@POST("/ipms/ipms/prstask/getpotasks")
	suspend fun getTaskPRS(@Header("authorization") token: String?, @Body request: PRSTaskRequest): Response<PRSTaskDto>
	
	@POST("/ipms/ipms/prstask/processworkflow")
	suspend fun updatePRSTask(@Header("authorization") token: String?, @Body request: PRSTaskByIdDto): Response<JsonElement>
	
	@GET("/ipms/ipms/prstask/getpotaskbyid/{taskid}")
	suspend fun getPRSTaskById(@Header("authorization") token: String?, @Path("taskid") taskid: String): Response<PRSTaskByIdDto>
	
	@POST("/ipms/ipms/potask/getpendingpotasksfromview")
	suspend fun getAllPoTask(@Header("authorization") token: String?, @Body request: PoTaskRequest): Response<SearchTaskPOdto>
    
    @Multipart
    @POST("ipms/potask/uploadtaskattachment/{poimage}")
    suspend fun uploadPoAttachment(@Header("authorization") token: String?, @Path("poimage") poimage: String, @Part file: MultipartBody.Part): Response<FileUploadResponse>
    
    
    
    
    @POST("/ipms/ipms/potask/processworkflow")
	suspend fun updatePoTask(@Header("authorization") token: String?, @Body taskRequest: TaskMasterSearch1): Response<JsonElement>//Response<List<TaskMasterSearch1>>
	
	//Rate Contract Task
	@POST("/ipms/ipms/rctask/processworkflow")
	suspend fun updateRCTask(@Header("authorization") token: String?, @Body taskRequest: TaskMasterSearch1): Response<JsonElement>
	
	//Dashboard
	@GET("/ipms/ipms/potask/getTaskCount")
	suspend fun getTaskCount(@Header("authorization") token: String?): Response<List<DashboardCountDto>>
	
	@GET("/ipms/ipms/user/getDashboardCount")
	suspend fun getDashboardCount(@Header("authorization") token: String?): Response<List<DashboardAssetCountDto>>
	
    //-----------Ticket Master-----------

    @POST("/ipms/ipms/ticket/getTicketByFilter")
    suspend fun getAllTickets(@Header("authorization") token: String?, @Query("page") page: Int,
                              @Query("size") size: Int, @Body request: AllTicketsRequest): Response<TicketSearchDto>

    @GET("/ipms/ipms/ticket/ticketView/{id}")
    suspend fun getViewTicket(@Header("authorization") token: String?, @Path("id") id: String): Response<ViewTicketByIdResultDto>

    @GET("/ipms/ipms/userprofile/selectionlist")
    suspend fun getManager(@Header("authorization") token: String?): Response<List<Common>>

    @GET("/ipms/ipms/location/getActiveLocationFromDisrict/{pid}")
    suspend fun getUniqueID(@Header("authorization") token: String?, @Path("pid") state: String): Response<List<Common>>

    @GET("ipms/asset/getAssetByLocation")
    suspend fun getAsset(@Header("authorization") token: String?, @Query("locationid", encoded = true) locatnid: String): Response<List<Common>>

    @GET("ipms/asset/{assetid}")
    suspend fun getCategoryAndSub(@Header("authorization") token: String?, @Path("assetid") id: String): Response<CategoryByAssetID>

    @GET("/ipms/ipms/userprofile/{ownerid}")
    suspend fun getContact(@Header("authorization") token: String?, @Path("ownerid") id: String): Response<ContactByOwnerID>

    @GET("/ipms/ipms/userprofile/selectionUserlist")
    suspend fun getUserProfile(@Header("authorization") token: String?): Response<List<Common>>

    @GET("/ipms/ipms/ticketcategory/getActiveCategoryList")
    suspend fun getTicketCategory(@Header("authorization") token: String?): Response<List<Common>>

    @GET("/ipms/ipms/ticketcategory/getSubcategoryByCategory/{category}")
    suspend fun getTicketSubCategory(@Header("authorization") token: String?, @Path("category") category: String): Response<List<Common>>

    @GET("/ipms/ipms/ticketproblemreport/getProblemByProjectList/{pid}")
    suspend fun getProblemReport(@Header("authorization") token: String?, @Path("pid") id: String): Response<List<Common>>

    @GET("/ipms/ipms/ticketclassification/getClassificationByProjectList/{pid}")
    suspend fun getClassification(@Header("authorization") token: String?, @Path("pid") id: String): Response<List<Common>>

    @POST("/ipms/fileupload/deletefile")
    suspend fun deleteFile(@Header("authorization") token: String?, @Body request: String?): Response<Boolean>
    
    
    @Multipart
    @POST("/ipms/ipms/ticket/ticketAttachment")
    suspend fun uploadFile(@Header("authorization") token:String?,@Part file: MultipartBody.Part): Response<FileUploadResponse>
    
    @POST("/ipms/ipms/ticket")
    suspend fun createTicket(@Header("authorization") token:String?, @Body request: TicketCreationResponse): Response<TicketCreationResponse>
    
    @PUT("/ipms/ipms/ticket/updateTicketData")
    suspend fun updateTicket(@Header("authorization") token:String?, @Body request: TicketCreationResponse): Response<TicketCreationResponse>
    
    @GET("/ipms/ipms/ticket/tic/{tid}")
    suspend fun getTicket(@Header("authorization") token:String?, @Path("tid") id: String): Response<TicketCreationResponse>
    
    //----------------PO Summary Report-----------------
    
    @GET("/ipms/ipms/category/getAllParentCategory")
    suspend fun getCategory(@Header("authorization") token:String?): Response<List<Common>>
    
    @GET("/ipms/ipms/category/getActiveSubCategoryfromParent")
    suspend fun getSubCategory(@Header("authorization") token:String?, @Query("parent") parent: String): Response<List<Common>>
    
    @GET("/ipms/ipms/product/getProductList")
    suspend fun getProductData(@Header("authorization") token:String?): Response<List<Common>>
    
    @POST("/ipms/ipms/purchaseorderreports/getCatWiseReport")
    suspend fun getCategoryReport(@Header("authorization") token: String?, @Body request: CategoryWiseRequest): Response<List<SearchPOListdto>>


    //-----------Suppiler Wise Report----------------

    @GET("/ipms/ipms/potask/getTaskCount")
    suspend fun getParty(@Header("authorization") token: String?): Response<List<PartyResponse>>

    @POST("/ipms/ipms/purchaseorderreports/getAllSupplierReport")
    suspend fun getSupplierReport(@Header("authorization") token: String?, @Query("page") page: Int,
                                  @Query("size") size: Int, @Body request: SupplierWiseRequest): Response<List<SearchPOListdto>>

    //----------Ticket Mis ----------

    @POST("/ipms/ipms/ticket/getTicketByFilter")
    suspend fun getTicketMis(@Header("authorization") token: String?, @Query("page") page: Int,
                              @Query("size") size: Int, @Body request: TicketMisRequest): Response<TicketMISDto>

    //-----------Ticket Aging ------------

    @POST("/ipms/ipms/ticketReport/ticketAgingReport")
    suspend fun getTicketAging(@Header("authorization") token: String?, @Query("page") page: Int,
                             @Query("size") size: Int, @Body request: TicketAgingRequest): Response<TicketSearchDto>

    //----------City Wise Report--------------

    @GET("/ipms/ipms/city/getActiveCityFromDistrict/{city}")
    suspend fun getActiveCity(@Header("authorization") token: String?, @Path("city") id: String): Response<List<Common>>

    @GET("/ipms/ipms/city/getAllCityList")
    suspend fun getAllCity(@Header("authorization") token: String?): Response<List<Common>>

    @GET("/ipms/ipms/asset/{id}")
    suspend fun getAssetById(@Header("authorization") token: String?, @Path("id") id: String): Response<AssetViewByIDResultDto>

    @GET("/ipms/ipms/location/getActiveLocationFromCity/{loc}")
    suspend fun getActiveLocationFromCity(@Header("authorization") token: String?, @Path("loc") id: String): Response<List<Common>>

    @POST("/ipms/ipms/asset/assetByFilter")
    suspend fun getAssetByFilter(@Header("authorization") token: String?, @Query("page") page: Int,
                                 @Query("size") size: Int, @Body request: CityWiseReportRequest): Response<AssetLocationDetailsDto>

    //---------Asset Report-----------
    @GET("/ipms/ipms/assetreport/{wiseReport}")
    suspend fun getAssetReport(@Header("authorization") token: String?, @Path("wiseReport") wiseReport: String,  @Query("district") district: String?, @Query("state") state: String?): Response<List<AssetCountDto>>

    @GET("/ipms/ipms/assetreport/{wiseReport}")
    suspend fun getAssetReport(@Header("authorization") token: String?, @Path("wiseReport") wiseReport: String): Response<List<AssetCountDto>>

    //---------PO Status Report ----------------

    @GET("/ipms/ipms/purchaseorderreports/getApprovalCount/{pid}")
    suspend fun getApprovalCount(@Header("authorization") token: String?, @Path("pid") pid: String): Response<List<PostatusReportCountResultDto>>


    @POST("/ipms/ipms/purchaseorderreports/getAllApprovalReport")
    suspend fun getApprovalReport(@Header("authorization") token: String?, @Query("page") page: Int,
                                 @Query("size") size: Int, @Body request: POStatusReportRequest): Response<List<SearchPOListdto>>
	
	//forgotpassword
	
	@GET("/ipms/forgotpassword/{forgotpassword}")
	suspend fun forgotpassword(@Header("authorization") token: String?, @Path("forgotpassword") forgotpassword: String): Response<Unit>
	///---------resetpassword--------
	@POST("/ipms/resetpassword")
	suspend fun resetpassword(@Header("authorization") token: String?, @Body resetPasswordRequest: ResetPasswordRequest): Response<Unit>
	///---------changepassword--------
	@POST("/ipms/ipms/user/changepassword")
	suspend fun changepassword(@Header("authorization") token: String?, @Body changePasswordRequest: ChangePasswordRequest): Response<Unit>
	///---------authenticate--------
	@POST("/ipms/authenticate")
	suspend fun login( @Body loginRequest: LoginRequest): Response<LoginApiResponse>
	
	///---------menu API--------
	@GET("/ipms/ipms/menu/mymobilemenus")
	suspend fun getDrawermenu(@Header("authorization") token: String?): Response<List<MenuDto>>
	
	//------------userprofile--------
	
	@GET("/ipms/ipms/userprofile/{profileid}")
	suspend fun getProfilebyId(@Header("authorization") token: String?, @Path("profileid") profileid: String): Response<GetProfileResponse>
	@GET("/ipms/ipms/userprofile/myprofile")
	suspend fun getMyprofile(@Header("authorization") token: String?): Response<GetProfileResponse>
	@GET("/ipms/ipms/userprofile/{userid}")
	suspend fun getUserProfile(@Header("authorization") token: String?, @Path("userid") userid: String): Response<GetProfileResponse>
	
	@PUT("/ipms/ipms/userprofile/admin")
	suspend fun getEditUserProfile(@Header("authorization") token: String?, @Body getProfileResponse: GetProfileResponse): Response<GetProfileResponse>
	
	@Multipart
	@POST("ipms/userprofile/uploadProfileImage")
	suspend fun uploadProfileImage(@Header("authorization") token: String?, @Part file: MultipartBody.Part): Response<FileUploadResponse>
	
	//------------pending Ticket Task----------
	
	@POST("/ipms/ipms/ticket/ticketTaskByFilter")
	suspend fun getticketTaskByFilter(@Header("authorization") token: String?,  @Body request: TicketPendingSearchRequest): Response<TicketTaskdto>
	
	@GET("/ipms/ipms/ticketcategory/getAllCategoryList")
	suspend fun getAllCategoryList(@Header("authorization") token: String?): Response<List<Common>>
	
	@GET("/ipms/ipms/ticketclassification/getAllClassificationList")
	suspend fun getAllClassificationList(@Header("authorization") token: String?): Response<List<Common>>
	
	@POST("/ipms/ipms/ticket/ticketHistoryByFilter")
	suspend fun getticketHistoryByFilter(@Header("authorization") token: String?, @Query("page") page: Int,
	                         @Query("size") size: Int, @Body request: TicketPendingSearchRequest): Response<TicketHistoryDto>
	
	@GET("/ipms/ipms/ticket/task/{ticketno}")
	suspend fun getTicketTaskHistory(@Header("authorization") token: String?, @Path("ticketno") ticketno: String): Response<List<TicketTaskByIdDto>>
	
	@GET("/ipms/ipms/ticket/{ticketno}")
	suspend fun getFindTicketById(@Header("authorization") token: String?, @Path("ticketno") ticketno: String): Response<TicketTaskByIdDto>
	
	@GET("/ipms/ipms/ticket/ticketDataById/{ticketno}")
	suspend fun getTicketdataById(@Header("authorization") token: String?, @Path("ticketno") ticketno: String): Response<TicketDataByIdDto>
	
	@GET("/ipms/ipms/ticket/ticketView/{ticketno}")
	suspend fun ticketView(@Header("authorization") token: String?, @Path("ticketno") ticketno: String): Response<ViewTicketByIdResultDto>
	
	@POST("/ipms/ipms/ticket/processworkflow")
	suspend fun updateTicketTask(@Header("authorization") token: String?,@Query("assignName") assignName: String, @Body updateTicketTaskRequest: UpdateTicketTaskRequest): Response<JsonElement>
	
	@PUT("/ipms/ipms/tripmaster/updateTrip")
	suspend fun updateTrip(@Header("authorization") token: String?, @Body updateTripRequest: UpdateTripRequest): Response<JsonElement>
	
	@POST("/ipms/ipms/tripmaster/saveTripFromThirdParty")
	suspend fun saveTripFromThirdParty(@Header("authorization") token: String?, @Body saveTripRequest: SaveTripRequest): Response<JsonElement>
	
	@POST("/ipms/ipms/tripmaster/tripByFilter")
	suspend fun tripByFilter(@Header("authorization") token: String?, @Body tripByFilterRequest: TripByFilterRequest): Response<List<TripdatabaseDto>>
	
	//-------------Vehicle Details ----------------
	@GET("/ipms/ipms/vehiclemaster/getActiveVehicleList")
	suspend fun getActiveVehicleList(@Header("authorization") token: String?): Response<List<Common>>
	
	
	
	//-----------PO Periodic Report-----------
	
	@POST("/ipms/ipms/purchaseorderreports/getProjectVendorWiseReport")
	suspend fun getProjectVendorReport(@Header("authorization") token: String?, @Query("page") page: Int,
	                                   @Query("size") size: Int, @Body request: POPeriodicReportRequest): Response<List<PeriodicReportResultDto>>
	
	//----------Pending Payment Report----------
	
	@POST("/ipms/ipms/popayment/getpendingpaymentreport")
	suspend fun getPendingPayment(@Header("authorization") token: String?, @Query("page") page: Int,
	                              @Query("size") size: Int, @Body request: PendingPaymentReportRequest): Response<PendingPaymentResponse>
	
	
	//----------Pending Payment Report----------
	
	@POST("/ipms/ipms/popayment/getmonthwisepaymentreport")
	suspend fun getMonthlyPayment(@Header("authorization") token: String?, @Query("page") page: Int,
	                              @Query("size") size: Int, @Body request: MonthlyPaymentReportRequest): Response<MonthlyPaymentReportResponse>
	
	//----------Asset Management -----------
	
	@GET("/ipms/ipms/policestation/getActivePoliceStationFromCity/{city}")
	suspend fun getPoliceStationFromCity(@Header("authorization") token: String?, @Path("city") city: String): Response<List<Common>>
	
	@GET("/ipms/ipms/location/getActiveLocationFromPoliceStation/{pstn}")
	suspend fun getLocationFromPoliceStation(@Header("authorization") token: String?, @Path("pstn") pstn: String): Response<List<Common>>
	
	@GET("/ipms/ipms/location/getAllLocationList")
	suspend fun getAllLocationList(@Header("authorization") token: String?): Response<List<Common>>
	
	@GET("/ipms/ipms/asset/getAuditTrail/{id}")
	suspend fun getAuditTrail(@Header("authorization") token: String?, @Path("id") id: String): Response<List<AssetAuditResultDto>>
	
	@PUT("/ipms/ipms/asset")
	suspend fun getUpdateAsset(@Header("authorization") token: String?, @Body updateObject: AssetUpdateRequest): Response<AssetUpdateResponse>
	
	@POST("/ipms/ipms/asset/assetByFilter")
	suspend fun getAssetByFilter(@Header("authorization") token: String?, @Query("page") page: Int,
	                             @Query("size") size: Int, @Body request: AssetManagementRequest): Response<AssetLocationDetailsDto>

    //-----------Organization Master ------------

    @GET("/ipms/ipms/organization")
    suspend fun getOrganizationMaster(@Header("authorization") token: String?): Response<List<OrganizationDto>>

    @PUT("/ipms/ipms/organization")
    suspend fun putOrganization(@Header("authorization") token: String?, @Body updateObject: OrganizationMasterRequest): Response<OrganizationMasterRequest>

    @POST("/ipms/ipms/organization")
    suspend fun postOrganization(@Header("authorization") token: String?, @Body updateObject: OrganizationMasterRequest): Response<OrganizationMasterRequest>

    @DELETE("/ipms/ipms/organization/{entityId}")
    suspend fun deleteOrganization(@Header("authorization") token: String?, @Path("entityId") entityId: String): Response<OrganizationMasterRequest>

    //-----------Manage User --------------

    @POST("/ipms/ipms/userprofile/profileByFilter")
    suspend fun getUserProfileByFilter(@Header("authorization") token: String?, @Query("page") page: Int,
                                       @Query("size") size: Int, @Body updateObject: UserManagementRequest): Response<List<GetProfileResponse>>

    @GET("/ipms/ipms/role/selectionlist")
    suspend fun getRoleList(@Header("authorization") token: String?): Response<List<Common>>

    @GET("/ipms/ipms/userprofile/lockUnlockProfile/UNLOCK/{id}")
    suspend fun getUnlockProfile(@Header("authorization") token: String?, @Path("id") id: String): Response<UnlockProfileResponse>

    @GET("/ipms/ipms/userprofile/lockUnlockProfile/LOCK/{id}")
    suspend fun getLockProfile(@Header("authorization") token: String?, @Path("id") id: String): Response<UnlockProfileResponse>

    @DELETE("/ipms/ipms/userprofile/{entityId}")
    suspend fun deleteUserProfile(@Header("authorization") token: String?, @Path("entityId") entityId: String): Response<OrganizationMasterRequest>

    @POST("/ipms/ipms/user")
    suspend fun getUser(@Body addUserRequest: AddUserRequest): Response<AddUserResponse>

    @POST("/ipms/fileupload")
    suspend fun uploadPhoto(@Header("authorization") token: String?, @Body updateObject: Bitmap): Response<GetProfileResponse>

	
	///---------Role/Menu Master-------------
	
	@GET("/ipms/ipms/role/menuhierarchy")
	suspend fun menuhierarchy(@Header("authorization") token: String?): Response<AssignMenuRightDto>
	
	@GET("/ipms/ipms/role/menuhierarchy/{rolename}")
	suspend fun getRoleRight_by_ID(@Header("authorization") token: String?, @Path("rolename") rolename: String): Response<AssignMenuRightDto>
	
	@POST("/ipms/ipms/role")
	suspend fun saveRole(@Header("authorization") token: String?,@Body request:AssignMenuRightDto): Response<AssignMenuRightDto>
	
	@PUT("/ipms/ipms/role")
	suspend fun updateRole(@Header("authorization") token: String?,@Body request:AssignMenuRightDto): Response<AssignMenuRightDto>
	
	@GET("/ipms/ipms/role")
	suspend fun getRoleRightList(@Header("authorization") token: String?): Response<List<AssignMenuRightDto>>
	
	@DELETE("/ipms/ipms/role/{rolename}")
	suspend fun deactivateRole(@Header("authorization") token: String?, @Path("rolename") rolename: String): Response<JsonElement>
	
	//------menu master --------
	
	@POST("/ipms/ipms/menu/menuByFilter")
	suspend fun menuByFilter(@Header("authorization") token: String?,@Body request: MenuFilterRequest): Response<List<MenuDto>>
	
	@GET("/ipms/ipms/menu/selectionlist")
	suspend fun menuList(@Header("authorization") token: String?): Response<List<Common>>
	
	@POST("/ipms/ipms/menu")
	suspend fun addMenu(@Header("authorization") token: String?,@Body request: SaveUpdateMenuRequest): Response<JsonElement>
	
	@PUT("/ipms/ipms/menu")
	suspend fun updateMenu(@Header("authorization") token: String?,@Body request: SaveUpdateMenuRequest): Response<JsonElement>
	
	@DELETE("/ipms/ipms/menu/{menuname}")
	suspend fun deleteMenu(@Header("authorization") token: String?,@Path("menuname")menuname:String): Response<JsonElement>
	
	//----------mainActivity-------------
	
	@POST("/ipms/ipms/userprofile/saveMobileAppKey")
	suspend fun saveMobileAppKey(@Header("authorization") token: String?,@Body request: MobilekeyRequest): Response<JsonElement>
	
	
	
	
}