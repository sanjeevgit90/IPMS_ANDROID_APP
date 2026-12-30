package com.aurionpro.gsg_ipms.ui.home.data

import com.aurionpro.gsg_ipms.model.dashboard.DashboardAssetCountDto
import com.aurionpro.gsg_ipms.model.menu.DashboardCountDto
import com.aurionpro.gsg_ipms.model.prs.PRSSearchDto
import com.aurionpro.gsg_ipms.model.prs.PRSViewResultDto
import com.aurionpro.gsg_ipms.model.prs.PRSWorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header

class DashboardCommonListResponseModel(var api: ApiRequestReferralCode, var dashboardCountDto: List<DashboardCountDto>? = null, var dashboardAssetCountDto : List<DashboardAssetCountDto>? = null)



