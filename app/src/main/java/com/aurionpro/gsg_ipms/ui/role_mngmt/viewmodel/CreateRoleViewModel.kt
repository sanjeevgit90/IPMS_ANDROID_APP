package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import android.util.Log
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
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ProfileviewRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository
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

class CreateRoleViewModel(var context: Context, val createRoleRepository: CreateRoleRepository): ViewModel() {
	val common: MutableLiveData<Resource1<RoleResponseModel>> = MutableLiveData()
	var token:String?  = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	
	
	fun callmenuhierarchy()= viewModelScope.launch{
		safemenuhierarchy()
	}
	fun callsaveRole(assignMenuRightDto: AssignMenuRightDto)= viewModelScope.launch{
		safesaveRole(assignMenuRightDto)
	}
	fun callupdateRole(assignMenuRightDto: AssignMenuRightDto)= viewModelScope.launch{
		safeupdateRole(assignMenuRightDto)
	}
	fun callgetRoleRight_by_ID(rolename:String)= viewModelScope.launch{
		safegetRoleRight_by_ID(rolename)
	}
	
	
	private suspend fun safemenuhierarchy() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = createRoleRepository.callmenuhierarchy(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(RoleResponseModel(ApiRequestReferralCode.GETALLMENU,it)))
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
	private suspend fun safesaveRole(assignMenuRightDto: AssignMenuRightDto) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = createRoleRepository.callsaveRole(token,assignMenuRightDto)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(RoleResponseModel(ApiRequestReferralCode.ROLE_ADD_EDIT,it)))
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
	private suspend fun safeupdateRole(assignMenuRightDto: AssignMenuRightDto) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = createRoleRepository.callupdateRole(token,assignMenuRightDto)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(RoleResponseModel(ApiRequestReferralCode.ROLE_ADD_EDIT,it)))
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
	private suspend fun safegetRoleRight_by_ID(rolename: String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token",token.toString())
				val responseSearchPO = createRoleRepository.callgetRoleRight_by_ID(token,rolename)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(RoleResponseModel(ApiRequestReferralCode.GET_ROLE_RIGHT_BYID,it)))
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