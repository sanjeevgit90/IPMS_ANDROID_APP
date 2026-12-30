package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request

data class TicketAgingRequest(
        var ticketNo: String?,
        var accountName: Long?,
        var ticketStatus: String?,
        var priority: String?,
        var vendorName: String?
)