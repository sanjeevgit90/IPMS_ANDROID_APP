package com.aurionpro.gsg_ipms.ui.ticket_master.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.CommonListResponseModel
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.FileUploadResponse
import com.aurionpro.gsg_ipms.ui.ticket_master.repository.AddTicketRepository
import com.aurionpro.gsg_ipms.utility.Resource
import com.aurionpro.gsg_ipms.utility.Resource.Error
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

class TicketCreationViewModel(var context: Context, private val repository: AddTicketRepository) : ViewModel() {

//    val any = MediatorLiveData<Resource<CommonResponseModel>>()

    val common: MutableLiveData<Resource<CommonListResponseModel>> = MutableLiveData()
    val fileresponse: MutableLiveData<Resource<FileUploadResponse>> = MutableLiveData()
    var uploadIndex = -1
    private var uploadURL = ""
    private var totalFileLength: Long = 0
    private var totalFileUploaded: Long = 0
    private var filekey = "picture"
    lateinit var files: Array<File?>
    var pointer: Int = 0

    var token: String? = SharedPreferenceManager.instance?.getStringValue(Constant.USERTOKEN, "")

    fun getCommon(): LiveData<Resource<CommonListResponseModel>> {
        return common
    }

    fun callTicketCreationAPIs() = viewModelScope.launch {
        safeCallTicketCreationAPIs()
    }

    fun callTicketDetailsAPIs(tid: String) = viewModelScope.launch {
        safeCallTicketDetailsAPIs(tid)
    }

    fun callProjectAPI() = viewModelScope.launch {
        safeProjectAPI()
    }

    fun callStateAPI() = viewModelScope.launch {
        safeStateAPIs()
    }

    fun callDistrictAPI(state: String) = viewModelScope.launch {
        safeDistrictAPIs(state)
    }

    fun callUniqueIDAPI(pid: String) = viewModelScope.launch {
        safeUniqueIDAPI(pid)
    }

    fun callAssetAPI(uid: String) = viewModelScope.launch {
        safeAssetAPI(uid)
    }

    fun callCategoryAndSubAPI(aid: String) = viewModelScope.launch {
        safeCategoryAndSubAPI(aid)
    }

    fun callProblemStatementAPI(pid: String) = viewModelScope.launch {
        safeProblemStatementAPI(pid)
    }

    fun FileUploadAPI(files: Array<File?>) = viewModelScope.launch {
        // safeFileUploadAPI(files)
    }

    fun FileUploadAPI1(files: File?) = viewModelScope.launch {
        safeFileUploadAPI(files)
    }

    fun DeleteFile(filepath: String?) = viewModelScope.launch {
        SafeFileDelete(filepath)
    }

    private suspend fun SafeFileDelete(filepath: String?) {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.deleteFile(token,filepath)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource.Success(CommonListResponseModel(ApiRequestReferralCode.DELETE_IMAGE, boolValue = it)))
                    }
                } else {
                    common.value=(Error("Server Error"))
                }
            } else {
                common.value=(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value=(Error("Network Failure"))
                else -> common.value=(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safeStateAPIs() {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callState(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource.Success(CommonListResponseModel(ApiRequestReferralCode.GETALL_STATE, list = it)))
                    }
                } else {
                    common.value=(Error("Server Error"))
                }
            } else {
                common.value=(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value=(Error("Network Failure"))
                else -> common.value=(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safeCallTicketDetailsAPIs(tid: String) {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.getTicket(token, tid)
                if (response.isSuccessful) {
                    response.body()?.let {
//                        withContext(Dispatchers.Main) {
                            common.value=(Resource.Success(CommonListResponseModel(ApiRequestReferralCode.TICKET_DATA_BYID, ticketData = it)))
//                        }
                    }
                } else {
                    common.value=(Error("Server Error"))
                }
            } else {
                common.value=(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.value=(Error("Network Failure"))
                else -> common.value=(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safeDistrictAPIs(state: String) {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callDistrict(token, state)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource.Success(CommonListResponseModel(ApiRequestReferralCode.GETALLDISTRICT, list = it)))
                    }
                } else {
                    common.postValue(Error("Server Error"))
                }
            } else {
                common.postValue(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Error("Network Failure"))
                else -> common.postValue(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safeUniqueIDAPI(pid: String) {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callUniqueID(token, pid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource.Success(CommonListResponseModel(ApiRequestReferralCode.GET_UNIQUE_ID, list = it)))
                    }
                } else {
                    common.postValue(Error("Server Error"))
                }
            } else {
                common.postValue(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Error("Network Failure"))
                else -> common.postValue(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safeAssetAPI(uid: String) {
        common.postValue(Resource.Loading())
        Log.d("TAG", "safeAssetAPI: uid $uid")
        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callAsset(token, uid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource.Success(CommonListResponseModel(ApiRequestReferralCode.GETASSETBYID, list = it)))
                    }
                } else {
                    common.postValue(Error("Server Error"))
                }
            } else {
                common.postValue(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Error("Network Failure"))
                else -> common.postValue(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safeCategoryAndSubAPI(aid: String) {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callCatAndSub(token, aid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource.Success(CommonListResponseModel(ApiRequestReferralCode.GETSUBCATEGORYBYTICKETID, assetData = it)))
                    }
                } else {
                    common.postValue(Error("Server Error"))
                }
            } else {
                common.postValue(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Error("Network Failure"))
                else -> common.postValue(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safeProblemStatementAPI(pid: String) {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callProblemReport(token, pid)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value=(Resource.Success(CommonListResponseModel(ApiRequestReferralCode.GET_PROBLEM_STATEMENT, list = it)))
                    }
                } else {
                    common.postValue(Error("Server Error"))
                }
            } else {
                common.postValue(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Error("Network Failure"))
                else -> common.postValue(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safeProjectAPI() {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {
                val response = repository.callProject(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.value = (Resource.Success(CommonListResponseModel(ApiRequestReferralCode.PROJECTSNAME, list = it)))
                    }
                } else {
                    common.postValue(Error("Server Error"))
                }
            } else {
                common.postValue(Error("No internet connection"))
            }
        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Error("Network Failure"))
                else -> common.postValue(Error("Conversion Error"))
            }
        }
    }

    private suspend fun safeCallTicketCreationAPIs() {
        common.postValue(Resource.Loading())

        try {
            if (Utility.isConnectingToInternet(context)) {

                val response = repository.callProject(token)
                if (response.isSuccessful) {
                    response.body()?.let {
                        common.postValue(Resource.Success(CommonListResponseModel(ApiRequestReferralCode.PROJECTSNAME, list = it)))
                    }
                } else {
                    common.postValue(Error("Server Error"))
                }

                val responseState = repository.callState(token)
                if (responseState.isSuccessful) {
                    responseState.body()?.let {
                        common.value=(Resource.Success(CommonListResponseModel(ApiRequestReferralCode.GETALL_STATE, list = it)))
                    }
                } else {
                    common.postValue(Error("Server Error"))
                }

            } else {
                common.postValue(Error("No internet connection"))
            }

        } catch (t: Throwable) {
            when (t) {
                is IOException -> common.postValue(Error("Network Failure"))
                else -> common.postValue(Error("Conversion Error"))
            }
        }
    }

    private suspend fun uploadNext() {
        if (files.size > 0) {
            if (uploadIndex != -1) totalFileUploaded = totalFileUploaded + files[uploadIndex]!!.length()
            uploadIndex++
            if (uploadIndex < files.size) {
                uploadSingleFile(uploadIndex)
            } /*else {
                fileUploaderCallback!!.onFinish(responses)
            }*/
        } /*else {
            fileUploaderCallback!!.onFinish(responses)
        }*/
    }

    private suspend fun uploadSingleFile(index: Int) {

        val requestFile: RequestBody = RequestBody.create("multipart/form-data".toMediaTypeOrNull(), files[index]!!)

// MultipartBody.Part is used to send also the actual file name

// MultipartBody.Part is used to send also the actual file name
        val body: MultipartBody.Part = MultipartBody.Part.createFormData("file", files[index]!!.name, requestFile)

// add another part within the multipart request

// add another part within the multipart request
        //val fullName: RequestBody = RequestBody.create("multipart/form-data".toMediaTypeOrNull(), "Your Name")
        val call = repository.uploadFile(token,body)

        if (call != null) {
            if (call.isSuccessful) {
                call.body()?.let {

                    Log.d("sss", { pointer }.toString() + "sss---" + { it })
                    fileresponse.postValue(Resource.Success(it))
                }
            } else {
                fileresponse.postValue(Error("Server Error"))
            }
        }
        //////////
        /*val fileBody = files[index]?.let { PRRequestBody(it) }
        val filePart: MultipartBody.Part = MultipartBody.Part.createFormData(filekey, files[index]!!.name, fileBody!!)
        val call = repository.uploadFile(filePart)
        Log.d("ccc", { pointer }.toString() + "ccc---")
        if (call != null) {
            if (call.isSuccessful) {
                call.body()?.let {
                    
                    Log.d("sss", { pointer }.toString() + "sss---" + { it })
                    fileresponse.postValue(Resource.Success(it))
                }
            } else {
                fileresponse.postValue(Error("Server Error"))
            }
        }*/
        /* call = if (auth_token.isEmpty()) {
             //uploadInterface.uploadFile(uploadURL, filePart)
             call = repository.uploadFile(filePart)
         } else {
             uploadInterface.uploadFile(uploadURL, filePart, auth_token)
         }*/
        /*call.enqueue(object : Callback<JsonElement?> {
            override fun onResponse(call: Call<JsonElement?>?, response: Response<JsonElement?>) {
                if (response.isSuccessful) {
                    val jsonElement = response.body()
                    responses[index] = jsonElement.toString()
                } else {
                    responses[index] = ""
                }
                uploadNext()
            }
            
            override fun onFailure(call: Call<JsonElement?>?, t: Throwable?) {
                fileUploaderCallback!!.onError()
            }
        })*/
    }

    private suspend fun safeFileUploadAPI(files: File?) {

        fileresponse.postValue(Resource.Loading())

        try {

            if (Utility.isConnectingToInternet(context)) {
                /*  totalFileUploaded = 0
                  totalFileLength = 0
                  uploadIndex = -1
                  this.files = files
                  for (i in files.indices) {
                      totalFileLength = totalFileLength + files[i]!!.length()
                  }
                 // uploadNext()

                  val fileBody = files?.let { PRRequestBody(it) }
                  val filePart: MultipartBody.Part = MultipartBody.Part.createFormData(filekey, files!!.name, fileBody!!)
                  val call = repository.uploadFile(filePart)
                  Log.d("ccc", {pointer}.toString()+"ccc---")
                  if (call != null) {
                      if (call.isSuccessful) {
                          call.body()?.let {

                              Log.d("sss", {pointer}.toString()+"sss---"+{it})
                              fileresponse.postValue(Resource.Success(it))
                          }
                      } else {
                          fileresponse.postValue(Error("Server Error"))
                      }
                  }*/


                //pass it like this

                //pass it like this
                // val file = File("/storage/emulated/0/Download/Corrections 6.jpg")
                val requestFile: RequestBody = RequestBody.create("multipart/form-data".toMediaTypeOrNull(), files!!)

// MultipartBody.Part is used to send also the actual file name

// MultipartBody.Part is used to send also the actual file name
                val body: MultipartBody.Part = MultipartBody.Part.createFormData("file", files.name, requestFile)

// add another part within the multipart request

// add another part within the multipart request
                //val fullName: RequestBody = RequestBody.create("multipart/form-data".toMediaTypeOrNull(), "Your Name")
                val call = repository.uploadFile(token,body)

                if (call != null) {
                    if (call.isSuccessful) {
                        call.body()?.let {

                            Log.d("sss", { pointer }.toString() + "sss---" + { it })
                            fileresponse.postValue(Resource.Success(it))
                        }
                    } else {
                        fileresponse.postValue(Error("Server Error"))
                    }
                }
                //service.updateProfile(id, fullName, body, Byte1.other)
                // val fileUploader = FileUploader()
                // fileUploader.uploadFiles("/", "file", filesToUpload)
            } else {
                fileresponse.postValue(Error("No internet connection"))
            }

        } catch (t: Throwable) {
            when (t) {
                is IOException -> fileresponse.postValue(Error("Network Failure"))
                else -> fileresponse.postValue(Error("Conversion Error"))
            }

        }
    }
    /* private suspend fun safeFileUploadAPI(files: Array<File?>) {

             fileresponse.postValue(Resource.Loading())

             try {

                     if (Utility.isConnectingToInternet(context)) {
                         ///val response = repository.uploadFile(files)
                         totalFileUploaded = 0
                         totalFileLength = 0
                         uploadIndex = -1
                         this.files = files
                         for (i in files.indices) {
                             totalFileLength = totalFileLength + files[i]!!.length()
                         }
                         uploadNext()
                         // val fileUploader = FileUploader()
                         // fileUploader.uploadFiles("/", "file", filesToUpload)
                     } else {
                         fileresponse.postValue(Error("No internet connection"))
                     }

             } catch (t: Throwable) {
                 when (t) {
                     is IOException -> fileresponse.postValue(Error("Network Failure"))
                     else -> fileresponse.postValue(Error("Conversion Error"))
                 }

         }
     }*/
}