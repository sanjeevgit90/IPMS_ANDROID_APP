package com.aurionpro.gsg_ipms.model.rc

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class RCResultdto (
    @SerializedName("entityId")
    @Expose
    var entityId: Int,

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

    @SerializedName("organizationId")
    @Expose
    var organizationId: Int,

    @SerializedName("rateContractNo")
    @Expose
    var rateContractNo: String,

    @SerializedName("contractDate")
    @Expose
    var contractDate: Long,

    @SerializedName("department")
    @Expose
    var department: Int,

    @SerializedName("accountName")
    @Expose
    var accountName: Int,

    @SerializedName("contractType")
    @Expose
    var contractType: String,

    @SerializedName("modeOfPayment")
    @Expose
    var modeOfPayment: String,

    @SerializedName("suppliersReference")
    @Expose
    var suppliersReference: String,

    @SerializedName("otherReference")
    @Expose
    var otherReference: Any,

    @SerializedName("dispatchThrough")
    @Expose
    var dispatchThrough: String,

    @SerializedName("currency")
    @Expose
    var currency: String,

    @SerializedName("deliveryTerm")
    @Expose
    var deliveryTerm: String,

    @SerializedName("invoiceToAddress")
    @Expose
    var invoiceToAddress: Int,

    @SerializedName("supplierDetails")
    @Expose
    var supplierDetails: Int,

    @SerializedName("billFromState")
    @Expose
    var billFromState: String,

    @SerializedName("billToAddress")
    @Expose
    var billToAddress: Int,

    @SerializedName("shipToAddress")
    @Expose
    var shipToAddress: Int,

    @SerializedName("termsConditions")
    @Expose
    var termsConditions: String,

    @SerializedName("uploadedTermsAnnexure")
    @Expose
    var uploadedTermsAnnexure: String,

    @SerializedName("additionalTerms")
    @Expose
    var additionalTerms: String,

    @SerializedName("approvalStatus")
    @Expose
    var approvalStatus: String,

    @SerializedName("signedCopyPath")
    @Expose
    var signedCopyPath: String,

    @SerializedName("supplierName")
    @Expose
    var supplierName: Int,

    @SerializedName("buyerName")
    @Expose
    var buyerName: Int,

    @SerializedName("billFromGstNo")
    @Expose
    var billFromGstNo: String,

    @SerializedName("billToGstNo")
    @Expose
    var billToGstNo: String,

    @SerializedName("includeTerms")
    @Expose
    var includeTerms: String,

    @SerializedName("grandTotal")
    @Expose
    var grandTotal: Double,

    @SerializedName("totalTaxes")
    @Expose
    var totalTaxes: Double,

    @SerializedName("totalWithoutTaxes")
    @Expose
    var totalWithoutTaxes: Double,

    @SerializedName("isHistoricData")
    @Expose
    var isHistoricData: String,

    @SerializedName("workflowName")
    @Expose
    var workflowName: String,

    @SerializedName("remark")
    @Expose
    var remark: String,

    @SerializedName("validTill")
    @Expose
    var validTill: Long,

    @SerializedName("maxLimit")
    @Expose
    var maxLimit: Double,

    @SerializedName("organisationId")
    @Expose
    var organisationId: Int,

    @SerializedName("invoicetoname")
    @Expose
    var invoicetoname: String,

    @SerializedName("invoicetoaddressforhistory")
    @Expose
    var invoicetoaddressforhistory: String,

    @SerializedName("invoicetocontact")
    @Expose
    var invoicetocontact: String,

    @SerializedName("invoicetophone")
    @Expose
    var invoicetophone: String,

    @SerializedName("invoicetoemail")
    @Expose
    var invoicetoemail: String,

    @SerializedName("suppliernameforhistory")
    @Expose
    var suppliernameforhistory: String,

    @SerializedName("supplieraddress")
    @Expose
    var supplieraddress: String,

    @SerializedName("suppliercontact")
    @Expose
    var suppliercontact: String,

    @SerializedName("supplierphone")
    @Expose
    var supplierphone: String,

    @SerializedName("supplieremail")
    @Expose
    var supplieremail: String,

    @SerializedName("billtoname")
    @Expose
    var billtoname: String,

    @SerializedName("billtoaddressforhistory")
    @Expose
    var billtoaddressforhistory: String,

    @SerializedName("billtocontact")
    @Expose
    var billtocontact: String,

    @SerializedName("billtophone")
    @Expose
    var billtophone: String,

    @SerializedName("billtoemail")
    @Expose
    var billtoemail: String,

    @SerializedName("billtogstin")
    @Expose
    var billtogstin: String,

    @SerializedName("shiptoname")
    @Expose
    var shiptoname: String,

    @SerializedName("shiptoaddressforhistory")
    @Expose
    var shiptoaddressforhistory: String,

    @SerializedName("shiptocontact")
    @Expose
    var shiptocontact: String,

    @SerializedName("shiptophone")
    @Expose
    var shiptophone: String,

    @SerializedName("shiptoemail")
    @Expose
    var shiptoemail: String,

    @SerializedName("suppName")
    @Expose
    var suppName: String,

    @SerializedName("suppContactPerson")
    @Expose
    var suppContactPerson: String,

    @SerializedName("suppMobNo")
    @Expose
    var suppMobNo: String,

    @SerializedName("suppEmail")
    @Expose
    var suppEmail: String,

    @SerializedName("buyName")
    @Expose
    var buyName: String,

    @SerializedName("buyContactPerson")
    @Expose
    var buyContactPerson: String,

    @SerializedName("buyMobNo")
    @Expose
    var buyMobNo: String,

    @SerializedName("buyEmail")
    @Expose
    var buyEmail: String,

    @SerializedName("suppAddress")
    @Expose
    var suppAddress: String,

    @SerializedName("suppCity")
    @Expose
    var suppCity: String,

    @SerializedName("suppDist")
    @Expose
    var suppDist: String,

    @SerializedName("suppState")
    @Expose
    var suppState: String,

    @SerializedName("buyInvoAddress")
    @Expose
    var buyInvoAddress: String,

    @SerializedName("buyInvoCity")
    @Expose
    var buyInvoCity: String,

    @SerializedName("buyInvoDist")
    @Expose
    var buyInvoDist: String,

    @SerializedName("buyInvoState")
    @Expose
    var buyInvoState: String,

    @SerializedName("buyBillToGstNo")
    @Expose
    var buyBillToGstNo: String,

    @SerializedName("buyBillToAddress")
    @Expose
    var buyBillToAddress: String,

    @SerializedName("buyBillToCity")
    @Expose
    var buyBillToCity: String,

    @SerializedName("buyBillToDist")
    @Expose
    var buyBillToDist: String,

    @SerializedName("buyBillToState")
    @Expose
    var buyBillToState: String,

    @SerializedName("buyShipToAddress")
    @Expose
    var buyShipToAddress: String,

    @SerializedName("buyShipToCity")
    @Expose
    var buyShipToCity: String,

    @SerializedName("buyShipToDist")
    @Expose
    var buyShipToDist: String,

    @SerializedName("buyShipToState")
    @Expose
    var buyShipToState: String,

    @SerializedName("departmentName")
    @Expose
    var departmentName: String,

    @SerializedName("accName")
    @Expose
    var accName: String,

    @SerializedName("currencySymbol")
    @Expose
    var currencySymbol: Any,

    @SerializedName("organisationName")
    @Expose
    var organisationName: String,

    @SerializedName("rcProductDetailsList")
    @Expose
    var rcProductDetailsList: Any
)