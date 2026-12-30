package com.aurionpro.gsg_ipms.ui.ticket_master.data.request

data class AllTicketsRequest(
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