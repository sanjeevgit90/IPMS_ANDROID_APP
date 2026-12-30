package com.aurionpro.gsg_ipms.ui.munu_mngmt.data

import com.aurionpro.gsg_ipms.model.assginmenu.AssignMenuRightDto
import com.aurionpro.gsg_ipms.model.menu.MenuDto
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.FileUploadResponse
import com.google.gson.JsonElement

class MenuMasterResponseModel(var api: ApiRequestReferralCode, var list: List<Common>? = null,var MenuArr: List<MenuDto>?= null,val jsonElement: JsonElement?=null)