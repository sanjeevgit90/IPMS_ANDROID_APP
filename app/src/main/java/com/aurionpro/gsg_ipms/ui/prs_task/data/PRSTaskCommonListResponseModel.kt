package com.aurionpro.gsg_ipms.ui.prs_task.data

import com.aurionpro.gsg_ipms.model.prs.*
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.google.gson.JsonElement

class PRSTaskCommonListResponseModel(var api: ApiRequestReferralCode, var prsTaskdto: PRSTaskDto? = null, var prsWorkFlowHistoryResultDto : List<PRSWorkFlowHistoryResultDto>? = null, var prsViewResultDto : PRSViewResultDto? = null,var prsTaskByIdDto: PRSTaskByIdDto? =null,val jsonElement: JsonElement?=null )