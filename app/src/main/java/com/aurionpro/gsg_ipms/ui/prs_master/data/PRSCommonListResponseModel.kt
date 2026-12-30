package com.aurionpro.gsg_ipms.ui.prs_master.data

import com.aurionpro.gsg_ipms.model.prs.PRSSearchDto
import com.aurionpro.gsg_ipms.model.prs.PRSViewResultDto
import com.aurionpro.gsg_ipms.model.prs.PRSWorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common

class PRSCommonListResponseModel(var api: ApiRequestReferralCode,  var prssearchdto: PRSSearchDto? = null,var prsWorkFlowHistoryResultDto : List<PRSWorkFlowHistoryResultDto>? = null,var prsViewResultDto : PRSViewResultDto? = null)