package com.aurionpro.gsg_ipms.model.rc

import com.aurionpro.gsg_ipms.model.Sort
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class RContractdto (
    @SerializedName("content")
    @Expose
    var content: List<RCResultdto>,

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
       @SerializedName("messages")
       @Expose
       private String messages;
       @SerializedName("searchResults")
       @Expose
       private List<RCResultdto> searchResults = null;
       @SerializedName("searchCount")
       @Expose
       private Integer searchCount;
   
       public String getStatus() {
           return status;
       }
   
       public void setStatus(String status) {
           this.status = status;
       }
   
       public String getMessages() {
           return messages;
       }
   
       public void setMessages(String messages) {
           this.messages = messages;
       }
   
       public List<RCResultdto> getSearchResults() {
           return searchResults;
       }
   
       public void setSearchResults(List<RCResultdto> searchResults) {
           this.searchResults = searchResults;
       }
   
       public Integer getSearchCount() {
           return searchCount;
       }
   
       public void setSearchCount(Integer searchCount) {
           this.searchCount = searchCount;
       }
   
   */
    @SerializedName("empty")
    @Expose
    var empty: Boolean
)