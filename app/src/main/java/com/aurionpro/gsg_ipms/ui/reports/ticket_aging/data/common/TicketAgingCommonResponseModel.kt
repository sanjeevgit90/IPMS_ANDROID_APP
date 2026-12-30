package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.common

import com.aurionpro.gsg_ipms.model.ticket.*
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common

class TicketAgingCommonResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null, var allTicketDto: TicketSearchDto? = null, var ticketViewData: ViewTicketByIdResultDto? = null, var ticketIdData: ViewTicketByIdDto? = null)