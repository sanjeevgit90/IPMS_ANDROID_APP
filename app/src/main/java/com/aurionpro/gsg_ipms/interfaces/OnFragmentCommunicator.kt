package com.aurionpro.gsg_ipms.interfaces

import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import org.json.JSONArray
import org.json.JSONObject

interface OnFragmentCommunicator {
    fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?)
    fun OnComminicateErrorListner(api: ApiRequestReferralCode?, error: JSONObject?, response_info: String?)
}