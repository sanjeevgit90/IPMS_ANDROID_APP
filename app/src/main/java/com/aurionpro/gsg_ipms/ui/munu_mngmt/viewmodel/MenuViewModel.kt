package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import android.util.Log
import android.view.Menu
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.model.assginmenu.AssignMenuRightDto
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorWithStatusCode
import com.aurionpro.gsg_ipms.ui.forgot_password.data.ProfileViewResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.data.ResetpasswordResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.data.RoleResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.CreateRoleRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.MenuRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ProfileviewRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository
import com.aurionpro.gsg_ipms.ui.munu_mngmt.data.MenuMasterResponseModel
import com.aurionpro.gsg_ipms.ui.munu_mngmt.data.request.MenuFilterRequest
import com.aurionpro.gsg_ipms.ui.munu_mngmt.data.request.SaveUpdateMenuRequest
import com.aurionpro.gsg_ipms.ui.po_task.data.PoTaskCommonListResponseModel
import com.aurionpro.gsg_ipms.ui.reset_password.data.request.ResetPasswordRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.CommonListResponseModel
import com.aurionpro.gsg_ipms.utility.Resource
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.Gson
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.File
import java.io.IOException

class MenuViewModel(var context: Context, val menuRepository: MenuRepository): ViewModel() {
	val common: MutableLiveData<Resource1<MenuMasterResponseModel>> = MutableLiveData()
	var token:String?  = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	
	
	fun callmenuByFilter(menuFilterRequest: MenuFilterRequest)= viewModelScope.launch{
		safemenuByFilter(menuFilterRequest)
	}
	fun callmenuList()= viewModelScope.launch{
		safemenuList()
	}
	fun calladdMenu(saveUpdateMenuRequest: SaveUpdateMenuRequest)= viewModelScope.launch{
		safeaddMenu(saveUpdateMenuRequest)
	}
	fun callupdateMenu(saveUpdateMenuRequest: SaveUpdateMenuRequest)= viewModelScope.launch{
		safeupdateMenu(saveUpdateMenuRequest)
	}
	fun calldeleteMenu(menuname: String)= viewModelScope.launch{
		safedeleteMenu(menuname)
	}
	private suspend fun safemenuList() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = menuRepository.callmenuList(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(MenuMasterResponseModel(ApiRequestReferralCode.GETMENUSELECTIONLIST,it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(),"Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null,"No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safeaddMenu(saveUpdateMenuRequest: SaveUpdateMenuRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = menuRepository.calladdMenu(token,saveUpdateMenuRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(MenuMasterResponseModel(ApiRequestReferralCode.MENUCRUD,null,null,it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(),"Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null,"No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safeupdateMenu(saveUpdateMenuRequest: SaveUpdateMenuRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = menuRepository.callupdateMenu(token,saveUpdateMenuRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(MenuMasterResponseModel(ApiRequestReferralCode.MENUCRUD,null,null,it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(),"Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null,"No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	private suspend fun safedeleteMenu(menuname: String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = menuRepository.calldeleteMenu(token,menuname)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(MenuMasterResponseModel(ApiRequestReferralCode.MENUDELETE,null,null,it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(),"Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null,"No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
			}
		}
	}
	
	private suspend fun safemenuByFilter(menuFilterRequest: MenuFilterRequest) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = menuRepository.callmenuByFilter(token,menuFilterRequest)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(MenuMasterResponseModel(ApiRequestReferralCode.GETMENUBYFILTER,null,it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(),"Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null,"No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null,"Network Failure"))
				}
				else -> {
					Log.e("Exception",t.stackTraceToString())
					common.postValue(Resource1.Error(null,t.message))
				}
				}
				}
	}
	
	override fun onCleared() {
		super.onCleared()
	}
}