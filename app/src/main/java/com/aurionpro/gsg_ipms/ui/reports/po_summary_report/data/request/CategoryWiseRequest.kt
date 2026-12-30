package com.aurionpro.gsg_ipms.reports.po_summary_report.data.request

data class CategoryWiseRequest(
        var pageNumber: String?,
        var pageSize: String?,
        var accountName: String?,
        var category: String?,
        var fromDate: Long?,
        var productId: String?,
        var subcategory: String?,
        var toDate: Long?,
        var wiseReport: String?
)