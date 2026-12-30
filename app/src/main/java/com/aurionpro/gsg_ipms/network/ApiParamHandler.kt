package com.aurionpro.gsg_ipms.network

import org.json.JSONException
import org.json.JSONObject

object ApiParamHandler {
    fun loginparam(userId: String?, password: String?): JSONObject? {
        val jsonObject = JSONObject()
        try {
            jsonObject.put("userId", userId)
            jsonObject.put("password", password)
            return jsonObject
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        return null
    }
}