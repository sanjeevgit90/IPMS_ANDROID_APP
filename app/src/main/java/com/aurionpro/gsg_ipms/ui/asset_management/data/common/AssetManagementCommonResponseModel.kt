package com.aurionpro.gsg_ipms.ui.asset_management.data.common

import com.aurionpro.gsg_ipms.model.assets.AssetAuditResultDto
import com.aurionpro.gsg_ipms.model.assets.AssetLocationDetailsDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common

class AssetManagementCommonResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null, var assetLocation: AssetLocationDetailsDto? = null, var audit: List<AssetAuditResultDto>? = null)