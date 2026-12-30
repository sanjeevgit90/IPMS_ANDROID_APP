package com.aurionpro.gsg_ipms.ui.rate_contract.data

import com.aurionpro.gsg_ipms.model.rc.RContractdto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common

class RcCommonListResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null, var rcontractdto: RContractdto? = null)