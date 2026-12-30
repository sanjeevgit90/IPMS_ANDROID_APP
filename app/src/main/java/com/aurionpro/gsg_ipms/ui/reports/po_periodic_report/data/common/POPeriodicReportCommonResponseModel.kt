package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.common

import com.aurionpro.gsg_ipms.model.assets.AssetCountDto
import com.aurionpro.gsg_ipms.model.periodic.PeriodicReportResultDto
import com.aurionpro.gsg_ipms.model.ticket.TicketMISDto
import com.aurionpro.gsg_ipms.model.ticket.TicketMISResultDto
import com.aurionpro.gsg_ipms.model.ticket.ViewTicketByIdResultDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common

class POPeriodicReportCommonResponseModel(var api: ApiRequestReferralCode, var list: List<PeriodicReportResultDto>? = null)