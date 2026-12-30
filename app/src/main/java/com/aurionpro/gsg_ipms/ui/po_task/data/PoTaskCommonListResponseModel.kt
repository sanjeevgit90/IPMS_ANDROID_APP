package com.aurionpro.gsg_ipms.ui.po_task.data

import com.aurionpro.gsg_ipms.model.po.SearchTaskPOdto
import com.aurionpro.gsg_ipms.model.viewpo.WorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.po_task.data.request.PoTaskRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.FileUploadResponse
import com.google.gson.JsonElement

class PoTaskCommonListResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null, var searchTaskPOdto: SearchTaskPOdto? = null,val workflowHistory:List<WorkFlowHistoryResultDto>?=null,val jsonElement: JsonElement?=null,val fileuploadResponse: FileUploadResponse?= null,var boolValue: Boolean? = null)