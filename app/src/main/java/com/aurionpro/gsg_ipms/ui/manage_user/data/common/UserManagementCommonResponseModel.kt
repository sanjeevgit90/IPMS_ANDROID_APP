package com.aurionpro.gsg_ipms.ui.manage_user.data.common

import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common

class UserManagementCommonResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null, var userProfileByFilter: GetProfileResponse? = null, var userProfile: List<GetProfileResponse>? = null)