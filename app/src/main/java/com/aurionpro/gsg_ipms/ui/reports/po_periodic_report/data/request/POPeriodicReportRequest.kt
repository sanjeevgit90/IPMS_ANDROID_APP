package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request

data class POPeriodicReportRequest(
        var wiseReport: String?,
        var fromDate: Long?,
        var toDate: Long?
)