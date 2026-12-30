package com.aurionpro.gsg_ipms.model.periodic

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PeriodicReportResultDto (
    @SerializedName("count")
    @Expose
    var count: Int,

    @SerializedName("name")
    @Expose
    var name: String,

    /* public Object getSubName() {
          return subName;
      }
  
      public void setSubName(Object subName) {
          this.subName = subName;
      }
  
      public Object getSearchCount() {
          return searchCount;
      }
  
      public void setSearchCount(Object searchCount) {
          this.searchCount = searchCount;
      }*/
    /*@SerializedName("subName")
           @Expose
           private Object subName;
           @SerializedName("searchCount")
           @Expose
           private Object searchCount;*/
    @SerializedName("allTotalOfPo")
    @Expose
    var allTotalOfPo: Double
)