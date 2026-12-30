package com.aurionpro.gsg_ipms.ui.forgot_password.repository

import android.app.Activity
import com.aurionpro.gsg_ipms.model.assginmenu.AssignMenuRightDto
import com.aurionpro.gsg_ipms.model.menu.MenuDto
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.munu_mngmt.data.request.MenuFilterRequest
import com.aurionpro.gsg_ipms.ui.munu_mngmt.data.request.SaveUpdateMenuRequest
import com.aurionpro.gsg_ipms.ui.reset_password.data.request.ResetPasswordRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.FileUploadResponse
import com.google.gson.JsonElement
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

class MenuRepository(var activity: Activity) {
	suspend fun callmenuByFilter(token:String?,menuFilterRequest: MenuFilterRequest) = RetrofitInstance.api.menuByFilter(token,menuFilterRequest)
	suspend fun callmenuList(token:String?) = RetrofitInstance.api.menuList(token)
	suspend fun calladdMenu(token:String?,saveUpdateMenuRequest: SaveUpdateMenuRequest) = RetrofitInstance.api.addMenu(token,saveUpdateMenuRequest)
	suspend fun callupdateMenu(token:String?,saveUpdateMenuRequest: SaveUpdateMenuRequest) = RetrofitInstance.api.updateMenu(token,saveUpdateMenuRequest)
	suspend fun calldeleteMenu(token:String?,menuname: String) = RetrofitInstance.api.deleteMenu(token,menuname)
}

