package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.forgot_password.data.ProfileViewResponseModel
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ProfileviewRepository
import com.aurionpro.gsg_ipms.ui.user_profile.viewmodel.Event
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.File
import java.io.IOException

class ProfileviewViewModel(var context: Context, val profileviewRepository: ProfileviewRepository) : ViewModel() {
	val common: MutableLiveData<Resource1<ProfileViewResponseModel>> = MutableLiveData()
	val edit: MutableLiveData<Event<Resource1<ProfileViewResponseModel>>> = MutableLiveData()
	
	var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")
	
	fun getCommon(): LiveData<Resource1<ProfileViewResponseModel>> {
		return common
	}
	fun getEdit(): LiveData<Event<Resource1<ProfileViewResponseModel>>> {
		return edit
	}
	
	fun callgetProfilebyId(profileid: String) = viewModelScope.launch {
		safegetProfilebyId(profileid)
	}
	
	fun callgetMyprofile() = viewModelScope.launch {
		safegetMyprofile()
	}
	
	fun callgetUserProfile(userid: String) = viewModelScope.launch {
		safegetUserProfile(userid)
	}
	
	fun callDepartment() = viewModelScope.launch {
		safeDepartment()
	}
	
	fun callDistrict(state: String) = viewModelScope.launch {
		safeDistrict(state)
	}
	
	fun callOrganization() = viewModelScope.launch {
		safeOrganization()
	}
	
	fun callState() = viewModelScope.launch {
		safeState()
	}
	
	fun callAllManager() = viewModelScope.launch {
		safegAllManager()
	}
	
	fun callEditProfile(getProfileResponse: GetProfileResponse) = viewModelScope.launch {
		safeEditProfile(getProfileResponse)
	}
	
	fun callUploadProfileImage(foldername: String, files: File?) = viewModelScope.launch {
		safeUploadProfileImage(foldername, files)
	}
	
	private suspend fun safegetProfilebyId(profileid: String) {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token", token.toString())
				val responseSearchPO = profileviewRepository.callgetProfilebyId(token, profileid)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(ProfileViewResponseModel(ApiRequestReferralCode.GETPROFILE_BYID, null, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(), "Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null, "No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null, "Network Failure"))
				}
				else -> {
					common.postValue(Resource1.Error(null, "Conversion Error"))
					
				}
			}
		}
	}
	
	private suspend fun safegetMyprofile() {
		common.postValue(Resource1.Loading())
		
		try {
			if (Utility.isConnectingToInternet(context)) {
				
				val responseSearchPO = profileviewRepository.callgetMyprofile(token)
				Log.v("responseSearchPO", responseSearchPO.toString())
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(ProfileViewResponseModel(ApiRequestReferralCode.GETMYPROFIEL, null, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(), "Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null, "No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null, "Network Failure"))
				}
				else -> {
					common.postValue(Resource1.Error(null, "Conversion Error"))
					
				}
			}
		}
	}
	
	private suspend fun safegetUserProfile(userid: String) {
		edit.postValue(Event(Resource1.Loading()))
		withContext(Dispatchers.IO) {
			try {
				if (Utility.isConnectingToInternet(context)) {
					Log.v("token", token.toString())
					val responseSearchPO = profileviewRepository.callgetUserProfile(token, userid)
					if (responseSearchPO.isSuccessful) {
						responseSearchPO.body()?.let {
							edit.postValue(Event(Resource1.Success(ProfileViewResponseModel(ApiRequestReferralCode.GETPROFILE_BYID_SUPADMIN, null, it))))
						}
					} else {
						edit.postValue(Event(Resource1.Error(responseSearchPO.errorBody()?.charStream(), "Server Error")))
					}
				} else {
					edit.postValue(Event(Resource1.Error(null, "No internet connection")))
				}
				
			} catch (t: Throwable) {
				when (t) {
					is IOException -> {
						Log.e("Exception", t.stackTraceToString())
						edit.postValue(Event(Resource1.Error(null, "Network Failure")))
					}
					else -> {
						Log.e("Exception", t.stackTraceToString())
						edit.postValue(Event(Resource1.Error(null, "Conversion Error")))
						
					}
				}
			}
		}
	}
	
	private suspend fun safeDepartment() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token", token.toString())
				val responseSearchPO = profileviewRepository.callDepartment(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(ProfileViewResponseModel(ApiRequestReferralCode.GETDEPARTMENT, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(), "Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null, "No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null, "Network Failure"))
				}
				else -> {
					common.postValue(Resource1.Error(null, "Conversion Error"))
					
				}
			}
		}
	}
	
	private suspend fun safeOrganization() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token", token.toString())
				val responseSearchPO = profileviewRepository.callOrganization(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(ProfileViewResponseModel(ApiRequestReferralCode.GETORGANIZATION, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(), "Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null, "No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null, "Network Failure"))
				}
				else -> {
					common.postValue(Resource1.Error(null, "Conversion Error"))
					
				}
			}
		}
	}
	
	private suspend fun safeDistrict(state: String) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token", token.toString())
				val responseSearchPO = profileviewRepository.callDistrict(token, state)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(ProfileViewResponseModel(ApiRequestReferralCode.GETALLDISTRICT, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(), "Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null, "No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null, "Network Failure"))
				}
				else -> {
					common.postValue(Resource1.Error(null, "Conversion Error"))
					
				}
			}
		}
	}
	
	private suspend fun safeState() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token", token.toString())
				val responseSearchPO = profileviewRepository.callState(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(ProfileViewResponseModel(ApiRequestReferralCode.GETALL_STATE, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(), "Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null, "No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null, "Network Failure"))
				}
				else -> {
					common.postValue(Resource1.Error(null, "Conversion Error"))
					
				}
			}
		}
	}
	
	private suspend fun safegAllManager() {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token", token.toString())
				val responseSearchPO = profileviewRepository.callAllManager(token)
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(ProfileViewResponseModel(ApiRequestReferralCode.GETMANAGER, it)))
					}
				} else {
					common.postValue(Resource1.Error(responseSearchPO.errorBody()?.charStream(), "Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null, "No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					common.postValue(Resource1.Error(null, "Network Failure"))
				}
				else -> {
					common.postValue(Resource1.Error(null, "Conversion Error"))
					
				}
			}
		}
	}
	
	private suspend fun safeEditProfile(getProfileResponse: GetProfileResponse) {
		common.postValue(Resource1.Loading())
		try {
			if (Utility.isConnectingToInternet(context)) {
				Log.v("token", token.toString())
				val responseSearchPO = profileviewRepository.callgetEditUserProfile(token, getProfileResponse)
				Log.v("safeEditProfile", responseSearchPO.raw().toString())
				if (responseSearchPO.isSuccessful) {
					responseSearchPO.body()?.let {
						common.postValue(Resource1.Success(ProfileViewResponseModel(ApiRequestReferralCode.EDITUSER, null, it)))
					}
				} else {
					/*try {
						val gson =Gson()
						Log.d("TAG11", "charStream errorWithStatusCode:  ${responseSearchPO.errorBody()?.charStream()}")
						val errorWithStatusCode = gson.fromJson(responseSearchPO.errorBody()?.charStream(), ErrorWithStatusCode::class.java)
						Log.d("TAG11", "ErrorResponseCommonFile errorWithStatusCode:  ${errorWithStatusCode}")
						Log.d("TAG11", "ErrorResponseCommonFile errorWithStatusCode:  ${errorWithStatusCode.errorMessage}")
					}catch (e:Exception){
						Log.d("TAG11", "ErrorResponseCommonFileqqq")
					e.printStackTrace()
					}*/
					common.postValue(Resource1.Error(responseSearchPO.errorBody()!!.charStream(), "Server Error"))
				}
			} else {
				common.postValue(Resource1.Error(null, "No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> {
					Log.e("Exception", t.stackTraceToString())
					common.postValue(Resource1.Error(null, "Network Failure"))
				}
				else -> {
					Log.e("Exception", t.stackTraceToString())
					common.postValue(Resource1.Error(null, "Conversion Error"))
					
				}
			}
		}
	}
	
	private suspend fun safeUploadProfileImage(foldername: String, files: File?) {
		
		common.postValue(Resource1.Loading())
		try {
			
			if (Utility.isConnectingToInternet(context)) {
				
				val requestFile: RequestBody = RequestBody.create("multipart/form-data".toMediaTypeOrNull(), files!!)
				
				val body: MultipartBody.Part = MultipartBody.Part.createFormData("file", files.name, requestFile)
				val call = profileviewRepository.calluploadProfileImage(token, body)
				
				if (call != null) {
					if (call.isSuccessful) {
						call.body()?.let {
							
							//Log.d("sss", { pointer }.toString() + "sss---" + { it })
							common.postValue(Resource1.Success(ProfileViewResponseModel(ApiRequestReferralCode.UPLOADPROFILE_IMG, null, null, it)))
						}
					} else {
						common.postValue(Resource1.Error(call.errorBody()?.charStream(), "Server Error"))
					}
				}
				
			} else {
				common.postValue(Resource1.Error(null, "No internet connection"))
			}
			
		} catch (t: Throwable) {
			when (t) {
				is IOException -> common.postValue(Resource1.Error(null, "Network Failure"))
				else -> common.postValue(Resource1.Error(null, "Conversion Error"))
			}
			
		}
	}
	
	override fun onCleared() {
		super.onCleared()
	}
}