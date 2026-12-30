package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request

data class TicketMisRequest(
        var ticketNo: String?,
        var assetName: String?,
        var accountName: Long?,
        var ticketType: String?,
        var ticketStatus: String?,
        var priority: String?,
        var ticketOwner: String?,
        var fromDate: Long?,
        var toDate: Long?
)