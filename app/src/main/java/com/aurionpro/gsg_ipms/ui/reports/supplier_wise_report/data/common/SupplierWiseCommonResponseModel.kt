package com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.data.common

import com.aurionpro.gsg_ipms.model.detartment.Departmentdto
import com.aurionpro.gsg_ipms.model.viewpo.SearchResult
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOListdto
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.data.response.PartyResponse
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.CategoryByAssetID
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.contact.ContactByOwnerID

class SupplierWiseCommonResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null, var supRes: List<SearchPOListdto>? = null, var purchaseData: SearchResult? = null, var department: Departmentdto? = null, var partyRes: List<PartyResponse>? = null)