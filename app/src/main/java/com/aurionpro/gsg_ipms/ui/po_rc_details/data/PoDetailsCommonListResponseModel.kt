package com.aurionpro.gsg_ipms.ui.po_rc_details.data

import com.aurionpro.gsg_ipms.model.TaskMasterSearch1
import com.aurionpro.gsg_ipms.model.view_rc.RCViewSearchResult2
import com.aurionpro.gsg_ipms.model.viewpo.SearchResult
import com.aurionpro.gsg_ipms.model.viewpo.VenderComparisionResultDto
import com.aurionpro.gsg_ipms.model.viewpo.WorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.FileUploadResponse
import com.google.gson.JsonElement

class PoDetailsCommonListResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null, var searchpo: SearchResult? = null, val rcView: RCViewSearchResult2?=null, val workflowHistory:List<WorkFlowHistoryResultDto>?=null, val vendorComparision:List<VenderComparisionResultDto>?=null, val taskRequest: JsonElement?=null, val fileuploadResponse: FileUploadResponse?= null, var boolValue: Boolean? = null)