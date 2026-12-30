package com.aurionpro.gsg_ipms.utility

import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorWithStatus
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorWithStatusCode
import java.io.Reader

sealed class Resource1<T>(
        open val data: T? = null,
        val errorData: Reader? = null,
        val message: String? =null,
) {
    class Success<T>(data: T) : Resource1<T>(data)
    //class Error<T>(message: String, data: T? = null) : Resource1<T>(data, message)
    class Error<T>(errorData: Reader?,message:String?,  data: T? = null) : Resource1<T>(data,errorData, message)
    
    
    class Loading<T> : Resource1<T>()
}