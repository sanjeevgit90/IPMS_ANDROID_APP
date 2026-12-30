package com.aurionpro.gsg_ipms.ui.forgot_password.data

import com.aurionpro.gsg_ipms.model.menu.MenuDto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.login.data.response.LoginApiResponse
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.google.gson.JsonElement

class LoginResponseModel(var api: ApiRequestReferralCode,var loginApiResponse: LoginApiResponse?=null,var menulist: List<MenuDto>?=null )