package com.aurionpro.gsg_ipms.model.prs

import com.aurionpro.gsg_ipms.model.Sort
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PRSTaskDto (
    @SerializedName("content")
    @Expose
    var content: List<PRSTaskResultDto>,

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

    /*@SerializedName("status")
   @Expose
   private String status;
   @SerializedName("searchCount")
   @Expose
   private Integer searchCount;
   @SerializedName("searchResults")
   @Expose
   private List<PRSTaskResultDto> searchResults = null;
   
   public String getStatus() {
   return status;
   }
   
   public void setStatus(String status) {
   this.status = status;
   }
   
   public Integer getSearchCount() {
   return searchCount;
   }
   
   public void setSearchCount(Integer searchCount) {
   this.searchCount = searchCount;
   }
   
   public List<PRSTaskResultDto> getSearchResults() {
   return searchResults;
   }
   
   public void setSearchResults(List<PRSTaskResultDto> searchResults) {
   this.searchResults = searchResults;
   }*/
    @SerializedName("empty")
    @Expose
    var empty: Boolean
)