package com.aurionpro.gsg_ipms.ui.forgot_password.data

import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.FileUploadResponse
import com.google.gson.JsonElement

class ProfileViewResponseModel(var api: ApiRequestReferralCode,var list: List<Common>? = null, var getProfileResponse: GetProfileResponse?=null,fileUploadResponse: FileUploadResponse?=null)