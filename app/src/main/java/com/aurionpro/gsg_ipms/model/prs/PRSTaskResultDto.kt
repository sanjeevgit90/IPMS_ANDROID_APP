package com.aurionpro.gsg_ipms.model.prs

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PRSTaskResultDto (
    @SerializedName("taskid")
    @Expose
    var taskid: Int,

    @SerializedName("prsId")
    @Expose
    var prsId: Int,

    @SerializedName("approvalstatus")
    @Expose
    var approvalstatus: String,

    @SerializedName("workflowname")
    @Expose
    var workflowname: String,

    @SerializedName("prsNo")
    @Expose
    var prsNo: String,

    @SerializedName("prsDate")
    @Expose
    var prsDate: Long,

    @SerializedName("purchaseOrderNo")
    @Expose
    var purchaseOrderNo: Int,

    @SerializedName("issueChequeTo")
    @Expose
    var issueChequeTo: Int,

    @SerializedName("invoiceNo")
    @Expose
    var invoiceNo: String,

    @SerializedName("invoiceDate")
    @Expose
    var invoiceDate: Long,

    @SerializedName("invoiceAmount")
    @Expose
    var invoiceAmount: Double,

    @SerializedName("paymentDueDate")
    @Expose
    var paymentDueDate: Long,

    @SerializedName("description")
    @Expose
    var description: String,

    @SerializedName("note")
    @Expose
    var note: String,

    @SerializedName("department")
    @Expose
    var department: String,

    @SerializedName("projectName")
    @Expose
    var projectName: Int,

    @SerializedName("location")
    @Expose
    var location: String,

    @SerializedName("requestedBy")
    @Expose
    var requestedBy: String,

    @SerializedName("approvedBy")
    @Expose
    var approvedBy: String,

    @SerializedName("signature")
    @Expose
    var signature: String,

    @SerializedName("checklist")
    @Expose
    var checklist: String,

    @SerializedName("quotation")
    @Expose
    var quotation: Boolean,

    @SerializedName("poCopy")
    @Expose
    var poCopy: String,

    @SerializedName("checkedInvoiceCopy")
    @Expose
    var checkedInvoiceCopy: String,

    @SerializedName("approval")
    @Expose
    var approval: String,

    @SerializedName("supportingDocuments")
    @Expose
    var supportingDocuments: String,

    @SerializedName("invoiceFileUpload")
    @Expose
    var invoiceFileUpload: String,

    @SerializedName("purchaseOrderNumber")
    @Expose
    var purchaseOrderNumber: String,

    @SerializedName("project")
    @Expose
    var project: String,

    @SerializedName("partyName")
    @Expose
    var partyName: String,

    @SerializedName("approvalStatus")
    @Expose
    var approvalStatus: String,

    @SerializedName("totalWithoutTaxes")
    @Expose
    var totalWithoutTaxes: Double,

    @SerializedName("totalTaxes")
    @Expose
    var totalTaxes: Double,

    @SerializedName("grandTotal")
    @Expose
    var grandTotal: Double,

    @SerializedName("currency")
    @Expose
    var currency: String,

    @SerializedName("inrValue")
    @Expose
    var inrValue: Int,

    @SerializedName("poGrandTotalInr")
    @Expose
    var poGrandTotalInr: Double,

    @SerializedName("projectPin")
    @Expose
    var projectPin: String,

    @SerializedName("invoiceAmtInr")
    @Expose
    var invoiceAmtInr: Double,

    @SerializedName("grnId")
    @Expose
    var grnId: Int,

    @SerializedName("isUtilityPayment")
    @Expose
    var isUtilityPayment: Boolean,

    @SerializedName("office")
    @Expose
    var office: String,

    @SerializedName("billType")
    @Expose
    var billType: String,

    @SerializedName("billNo")
    @Expose
    var billNo: String,

    @SerializedName("attachedBill")
    @Expose
    var attachedBill: String,

    @SerializedName("createdDate")
    @Expose
    var createdDate: Long,

    @SerializedName("createdBy")
    @Expose
    var createdBy: String,

    @SerializedName("updatedDate")
    @Expose
    var updatedDate: Long,

    @SerializedName("updatedBy")
    @Expose
    var updatedBy: String,

    @SerializedName("isDeleted")
    @Expose
    var isDeleted: Boolean,

    /*@SerializedName("taskId")
       @Expose
       private String taskId;
       @SerializedName("prsId")
       @Expose
       private String prsId;
       @SerializedName("approvalLevel")
       @Expose
       private String approvalLevel;
       @SerializedName("taskStatus")
       @Expose
       private String taskStatus;
       @SerializedName("remark")
       @Expose
       private String remark;
       @SerializedName("prsApprovalStatus")
       @Expose
       private String prsApprovalStatus;
       @SerializedName("prsNo")
       @Expose
       private String prsNo;
       @SerializedName("approvalStatus")
       @Expose
       private String approvalStatus;
       @SerializedName("createdBy")
       @Expose
       private String createdBy;
       @SerializedName("createdDate")
       @Expose
       private String createdDate;
       @SerializedName("lastUpdated")
       @Expose
       private String lastUpdated;
       @SerializedName("lastUpdatedBy")
       @Expose
       private String lastUpdatedBy;
       @SerializedName("columnName")
       @Expose
       private String columnName;
       @SerializedName("sortingOrder")
       @Expose
       private String sortingOrder;
       @SerializedName("pageNumber")
       @Expose
       private Integer pageNumber;
       @SerializedName("pageSize")
       @Expose
       private Integer pageSize;
       @SerializedName("profileId")
       @Expose
       private String profileId;
       @SerializedName("accountId")
       @Expose
       private String accountId;
       @SerializedName("uploadFile")
       @Expose
       private String uploadFile;
       @SerializedName("uploadedFileName")
       @Expose
       private String uploadedFileName;
       @SerializedName("uploadFlag")
       @Expose
       private Boolean uploadFlag;
       @SerializedName("searchCount")
       @Expose
       private Integer searchCount;
       @SerializedName("workflowLevelName")
       @Expose
       private String workflowLevelName;
       @SerializedName("approvedBy")
       @Expose
       private String approvedBy;
       @SerializedName("Id")
       @Expose
       private String id;
   
       public String getTaskId() {
           return taskId;
       }
   
       public void setTaskId(String taskId) {
           this.taskId = taskId;
       }
   
       public String getPrsId() {
           return prsId;
       }
   
       public void setPrsId(String prsId) {
           this.prsId = prsId;
       }
   
       public String getApprovalLevel() {
           return approvalLevel;
       }
   
       public void setApprovalLevel(String approvalLevel) {
           this.approvalLevel = approvalLevel;
       }
   
       public String getTaskStatus() {
           return taskStatus;
       }
   
       public void setTaskStatus(String taskStatus) {
           this.taskStatus = taskStatus;
       }
   
       public String getRemark() {
           return remark;
       }
   
       public void setRemark(String remark) {
           this.remark = remark;
       }
   
       public String getPrsApprovalStatus() {
           return prsApprovalStatus;
       }
   
       public void setPrsApprovalStatus(String prsApprovalStatus) {
           this.prsApprovalStatus = prsApprovalStatus;
       }
   
       public String getPrsNo() {
           return prsNo;
       }
   
       public void setPrsNo(String prsNo) {
           this.prsNo = prsNo;
       }
   
       public String getApprovalStatus() {
           return approvalStatus;
       }
   
       public void setApprovalStatus(String approvalStatus) {
           this.approvalStatus = approvalStatus;
       }
   
       public String getCreatedBy() {
           return createdBy;
       }
   
       public void setCreatedBy(String createdBy) {
           this.createdBy = createdBy;
       }
   
       public String getCreatedDate() {
           return createdDate;
       }
   
       public void setCreatedDate(String createdDate) {
           this.createdDate = createdDate;
       }
   
       public String getLastUpdated() {
           return lastUpdated;
       }
   
       public void setLastUpdated(String lastUpdated) {
           this.lastUpdated = lastUpdated;
       }
   
       public String getLastUpdatedBy() {
           return lastUpdatedBy;
       }
   
       public void setLastUpdatedBy(String lastUpdatedBy) {
           this.lastUpdatedBy = lastUpdatedBy;
       }
   
       public String getColumnName() {
           return columnName;
       }
   
       public void setColumnName(String columnName) {
           this.columnName = columnName;
       }
   
       public String getSortingOrder() {
           return sortingOrder;
       }
   
       public void setSortingOrder(String sortingOrder) {
           this.sortingOrder = sortingOrder;
       }
   
       public Integer getPageNumber() {
           return pageNumber;
       }
   
       public void setPageNumber(Integer pageNumber) {
           this.pageNumber = pageNumber;
       }
   
       public Integer getPageSize() {
           return pageSize;
       }
   
       public void setPageSize(Integer pageSize) {
           this.pageSize = pageSize;
       }
   
       public String getProfileId() {
           return profileId;
       }
   
       public void setProfileId(String profileId) {
           this.profileId = profileId;
       }
   
       public String getAccountId() {
           return accountId;
       }
   
       public void setAccountId(String accountId) {
           this.accountId = accountId;
       }
   
       public String getUploadFile() {
           return uploadFile;
       }
   
       public void setUploadFile(String uploadFile) {
           this.uploadFile = uploadFile;
       }
   
       public String getUploadedFileName() {
           return uploadedFileName;
       }
   
       public void setUploadedFileName(String uploadedFileName) {
           this.uploadedFileName = uploadedFileName;
       }
   
       public Boolean getUploadFlag() {
           return uploadFlag;
       }
   
       public void setUploadFlag(Boolean uploadFlag) {
           this.uploadFlag = uploadFlag;
       }
   
       public Integer getSearchCount() {
           return searchCount;
       }
   
       public void setSearchCount(Integer searchCount) {
           this.searchCount = searchCount;
       }
   
       public String getWorkflowLevelName() {
           return workflowLevelName;
       }
   
       public void setWorkflowLevelName(String workflowLevelName) {
           this.workflowLevelName = workflowLevelName;
       }
   
       public String getApprovedBy() {
           return approvedBy;
       }
   
       public void setApprovedBy(String approvedBy) {
           this.approvedBy = approvedBy;
       }
   
       public String getId() {
           return id;
       }
   
       public void setId(String id) {
           this.id = id;
       }
   */
    @SerializedName("organizationId")
    @Expose
    var organizationId: Int
)