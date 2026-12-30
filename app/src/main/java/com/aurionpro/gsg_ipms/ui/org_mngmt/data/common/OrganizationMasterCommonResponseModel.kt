package com.aurionpro.gsg_ipms.ui.org_mngmt.data.common

import com.aurionpro.gsg_ipms.model.organisation.OrganizationDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode

class OrganizationMasterCommonResponseModel(var api: ApiRequestReferralCode, var list: List<OrganizationDto>? = null)