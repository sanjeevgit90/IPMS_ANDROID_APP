package com.aurionpro.gsg_ipms.ui.purchase_order.data

import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common

class PoCommonListResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null, var searchpo: SearchPOdto? = null)