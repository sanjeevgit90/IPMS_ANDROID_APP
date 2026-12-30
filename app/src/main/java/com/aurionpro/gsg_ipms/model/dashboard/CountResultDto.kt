package com.aurionpro.gsg_ipms.model.dashboard

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class CountResultDto(@field:Expose @field:SerializedName("name") var name: String, @field:Expose @field:SerializedName("count") var count: Int, @SerializedName("code")
@Expose
var code: String)