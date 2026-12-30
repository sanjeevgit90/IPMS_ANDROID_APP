package com.aurionpro.gsg_ipms.network.retrofit.errorResponse

import android.app.Activity
import android.util.Log
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.*
import java.io.Reader


class ErrorResponseCommonFile(val activity: Activity, val errorData: Reader?, val massage1: String?, val supportFragmentManager: androidx.fragment.app.FragmentManager) {
	private var sharedPreferenceManager: SharedPreferenceManager? = null
		init {
		sharedPreferenceManager = SharedPreferenceManager.instance
		errorHandle()
			Log.d("TAG12", "charStream errorWithStatusCode:  ${errorData}")
	}
	
	private fun errorHandle():Unit{
		/*var errorWithStatus:ErrorWithStatus?=null
		var errorWithStatusCode:ErrorWithStatusCode?=null*/
		try {
			val gson =Gson()
			/*try {
				 errorWithStatus = gson.fromJson(errorData!!, ErrorWithStatus::class.java)
				Log.d("TAG", "ErrorResponseCommonFile ErrorWithStatus:  ${errorWithStatus}")
				Log.d("TAG", "ErrorResponseCommonFile ErrorWithStatus:  ${errorWithStatus.message}")
			}catch (e:Exception){
			e.printStackTrace()
			}
			try {
				 errorWithStatusCode = gson.fromJson(errorData!!, ErrorWithStatusCode::class.java)
				Log.d("TAG", "ErrorResponseCommonFile errorWithStatusCode:  ${errorWithStatusCode}")
				Log.d("TAG", "ErrorResponseCommonFile errorWithStatusCode:  ${errorWithStatusCode.errorMessage}")
			}catch (e:Exception){
				e.printStackTrace()
			}*/
			try{
				/*var errorWithStatus : ErrorWithStatus?= gson.fromJson(errorData!!, ErrorWithStatus::class.java)
				var errorWithStatusCode : ErrorWithStatusCode?= gson.fromJson(errorData!!, ErrorWithStatusCode::class.java)
				val gson = Gson()*/
				var jsonObject : JsonObject?= gson.fromJson(errorData!!, JsonObject::class.java)
				
				Log.v("safeGetDrawermenu", jsonObject.toString())
				
				//var  jsonObject : JsonObject = gson.toJsonTree(jsonElement).getAsJsonObject();
				if(jsonObject!!.has("status")){
					if (jsonObject.get("message").toString().contains("The Token has expired")) {
						Utility.showToastOverlay(supportFragmentManager, jsonObject.get("message").toString() + "!please Login Again!", R.mipmap.error_icon)
						killPref()
						Thread.sleep(1000)
						Utility.callLoginActivity(activity!!)
						
						//loginActivity
					} else if (jsonObject.get("message").toString().contains("JWT expired at")) {
						Utility.showToastOverlay(supportFragmentManager, jsonObject.get("message").toString() + "!please Login Again!", R.mipmap.error_icon)
						
						killPref()
						Thread.sleep(1000)
						Utility.callLoginActivity(activity!!)
					} else {
						Utility.showToastOverlay(supportFragmentManager, jsonObject.get("message").toString(), R.mipmap.error_icon)
						
					}
					//
				}
				else if(jsonObject!!.has("statusCode")){
					val jsonArray = jsonObject.get("errorDetail") as JsonArray
					Log.v("jsonArray", jsonArray.toString())
					
					var errors = ""
					if (jsonArray.isJsonArray()) {
						
						for (pa in jsonArray) {
							if (pa !is JsonNull) {
								var paymentObj = (pa as JsonPrimitive).toString()
								val element = paymentObj
								errors += element
								
								Utility.showToastOverlay(supportFragmentManager, errors, R.mipmap.error_icon)
							}
							
						}
						
					}else {
						Utility.showToastOverlay(supportFragmentManager, "Status Code: ${jsonObject.get("statusCode")}", R.mipmap.error_icon)
					}
				}
				
				
			}
			catch (e: Exception){
				e.printStackTrace()
				Utility.showToastOverlay(supportFragmentManager, massage1+"", R.mipmap.error_icon)
			}
			
		}
		catch (e: JsonSyntaxException){
			Log.d("TAG", "ErrorResponseCommonFile JsonSyntaxException:  ${massage1}")
			Utility.showToastOverlay(supportFragmentManager, massage1.toString(), R.mipmap.error_icon)
		}
		catch (e: java.lang.Exception){
			e.printStackTrace()
		}
	}
	private fun killPref() {
		sharedPreferenceManager?.setStringValue(Constant.ROLEJOB, "")
		sharedPreferenceManager?.setStringValue(Constant.USERTOKEN, "")
		sharedPreferenceManager?.setStringValue(Constant.SELECTEDDISTRICT, "")
	}
}