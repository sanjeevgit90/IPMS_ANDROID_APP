package com.aurionpro.gsg_ipms.ui.ticket_master.data

import com.aurionpro.gsg_ipms.model.ticket.TicketSearchDto
import com.aurionpro.gsg_ipms.model.ticket.ViewTicketByIdResultDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.CategoryByAssetID
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.TicketCreationResponse
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.contact.ContactByOwnerID

class CommonListResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null, var assetData: CategoryByAssetID? = null, var contactData: ContactByOwnerID? = null, var boolValue: Boolean? = null, var ticketData: TicketCreationResponse? = null, var allTicketDto: TicketSearchDto? = null, var ticketViewData: ViewTicketByIdResultDto? = null)