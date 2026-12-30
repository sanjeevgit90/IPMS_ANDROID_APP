package com.aurionpro.gsg_ipms.model.dashboard

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class DataOfinfectedPeoplePerdayResultDto(@field:Expose @field:SerializedName("dateWise") var dateWise: String, @field:Expose @field:SerializedName("count") var count: Int)