package com.aurionpro.gsg_ipms.reports.po_summary_report.data.common

import com.aurionpro.gsg_ipms.model.viewpo.SearchResult
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOListdto
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.CategoryByAssetID
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.contact.ContactByOwnerID

class POSummaryReportCommonResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null, var catRes: List<SearchPOListdto>? = null, var purchaseData: SearchResult? = null)