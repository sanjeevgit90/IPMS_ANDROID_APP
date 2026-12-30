package com.aurionpro.gsg_ipms.ui.forgot_password.data

import com.aurionpro.gsg_ipms.model.ticket.*
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.FileUploadResponse
import com.google.gson.JsonElement

class PendingTicketResponseModel(var api: ApiRequestReferralCode, var list:List<Common>?=null, var TicketTaskdto: TicketTaskdto? =null,var ticketHistoryDto: TicketHistoryDto?=null,var ticketTaskArr : List<TicketTaskByIdDto>?=null,var ticketTaskByIdDto : TicketTaskByIdDto?=null,
                                 var ticketDataByIdDto: TicketDataByIdDto?=null,var viewTicketByIdResultDto: ViewTicketByIdResultDto?=null,var jsonElement: JsonElement?=null,val fileuploadResponse: FileUploadResponse?= null,var TripdatabaseArr:List<TripdatabaseDto>?=null)