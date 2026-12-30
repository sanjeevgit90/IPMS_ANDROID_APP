package com.aurionpro.gsg_ipms.model.emp_user_request

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Organization (
        @SerializedName("entityId")
        @Expose
        var entityId: String,
        
        @SerializedName("orgName")
        @Expose
        var orgName: String,
        
        @SerializedName("orgPan")
        @Expose
        var orgPan: Any,
        
        @SerializedName("orgTan")
        @Expose
        var orgTan: String,
        
        @SerializedName("orgRegAddress")
        @Expose
        var orgRegAddress: String,
        
        @SerializedName("orgCountry")
        @Expose
        var orgCountry: String,
        
        @SerializedName("orgDirectors")
        @Expose
        var orgDirectors: Any,
        
        @SerializedName("deleted")
        @Expose
        var deleted: Boolean
){constructor(): this("0","","","","","","",false)}