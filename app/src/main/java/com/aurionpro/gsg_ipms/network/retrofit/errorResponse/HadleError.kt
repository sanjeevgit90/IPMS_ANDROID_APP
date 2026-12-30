package com.aurionpro.gsg_ipms.network.retrofit.errorResponse

import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode

class HadleError(var api: ApiRequestReferralCode, message: String?=null, error: ErrorWithStatus?=null, error1: ErrorWithStatusCode?=null) {
}