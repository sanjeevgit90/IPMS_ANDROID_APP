package com.aurionpro.gsg_ipms.ui.purchase_order.data.response

import com.aurionpro.gsg_ipms.model.Sort
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class SearchPOdto (
        @SerializedName("content")
    @Expose
    var content: List<SearchPOListdto>,
        
        @SerializedName("last")
    @Expose
    var last: Boolean,
        
        @SerializedName("totalPages")
    @Expose
    var totalPages: Int,
        
        @SerializedName("totalElements")
    @Expose
    var totalElements: Int,
        
        @SerializedName("size")
    @Expose
    var size: Int,
        
        @SerializedName("number")
    @Expose
    var number: Int,
        
        @SerializedName("sort")
    @Expose
    var sort: Sort,
        
        @SerializedName("first")
    @Expose
    var first: Boolean,
        
        @SerializedName("numberOfElements")
    @Expose
    var numberOfElements: Int,
        
        @SerializedName("empty")
    @Expose
    var empty: Boolean
)