package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.common

import com.aurionpro.gsg_ipms.model.report.PostatusReportCountResultDto
import com.aurionpro.gsg_ipms.model.ticket.TicketMISDto
import com.aurionpro.gsg_ipms.model.ticket.TicketMISResultDto
import com.aurionpro.gsg_ipms.model.ticket.ViewTicketByIdResultDto
import com.aurionpro.gsg_ipms.model.viewpo.SearchResult
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOListdto
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common

class POStatusReportCommonResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null, var purchaseOrder: SearchResult? = null, var approvalCount: List<PostatusReportCountResultDto>? = null, var approvalReport: List<SearchPOListdto>? = null)