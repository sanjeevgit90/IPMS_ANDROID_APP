package com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.data.request

data class SupplierWiseRequest(
        var accountName: String?,
        var supplierName: String?,
        var fromDate: Long?,
        var toDate: Long?
)