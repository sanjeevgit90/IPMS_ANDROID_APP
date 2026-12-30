package com.aurionpro.gsg_ipms.utility

import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorWithStatus

sealed class Resource<T>(
        open val data: T? = null,
        val message: String? = null
) {
    class Success<T>(data: T) : Resource<T>(data)
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)
    
    
    class Loading<T> : Resource<T>()
}