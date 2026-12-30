package com.aurionpro.gsg_ipms.model.emp_user_request

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class MenuRight (
    @SerializedName("menuName")
    @Expose
    var menuName: String,

    @SerializedName("enableAdd")
    @Expose
    var enableAdd: Boolean,

    @SerializedName("enableEdit")
    @Expose
    var enableEdit: Boolean,

    @SerializedName("enableDelete")
    @Expose
    var enableDelete: Boolean,

    @SerializedName("enableView")
    @Expose
    var enableView: Boolean,

    @SerializedName("displayname")
    @Expose
    var displayname: String?,

    /*
   @SerializedName("menuName")
   @Expose
   private String menuName;
   @SerializedName("enableAdd")
   @Expose
   private Boolean enableAdd;
   @SerializedName("enableEdit")
   @Expose
   private Boolean enableEdit;
   @SerializedName("enableDelete")
   @Expose
   private Boolean enableDelete;
   @SerializedName("enableView")
   @Expose
   private Boolean enableView;
   
   public String getMenuName() {
   return menuName;
   }
   
   public void setMenuName(String menuName) {
   this.menuName = menuName;
   }
   
   public Boolean getEnableAdd() {
   return enableAdd;
   }
   
   public void setEnableAdd(Boolean enableAdd) {
   this.enableAdd = enableAdd;
   }
   
   public Boolean getEnableEdit() {
   return enableEdit;
   }
   
   public void setEnableEdit(Boolean enableEdit) {
   this.enableEdit = enableEdit;
   }
   
   public Boolean getEnableDelete() {
   return enableDelete;
   }
   
   public void setEnableDelete(Boolean enableDelete) {
   this.enableDelete = enableDelete;
   }
   
   public Boolean getEnableView() {
   return enableView;
   }
   
   public void setEnableView(Boolean enableView) {
   this.enableView = enableView;
   }
   */
    @SerializedName("childMenu")
    @Expose
    var childMenuRights: List<MenuRight>?
){
    constructor(): this("", false, false, false, false, "", emptyList())
}