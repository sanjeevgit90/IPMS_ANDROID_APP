package com.aurionpro.gsg_ipms.model.viewpo

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class SearchResult2(
        @SerializedName("id")
        @Expose
        var id: String,

        @SerializedName("purchaseOrderNo")
        @Expose
        var purchaseOrderNo: String,

        @SerializedName("orderDate")
        @Expose
        var orderDate: String,

        @SerializedName("department")
        @Expose
        var department: String,

        @SerializedName("accountName")
        @Expose
        var accountName: String,

        @SerializedName("orderType")
        @Expose
        var orderType: String,

        @SerializedName("modeOfPayment")
        @Expose
        var modeOfPayment: String,

        @SerializedName("suppliersReference")
        @Expose
        var suppliersReference: String,

        @SerializedName("otherReference")
        @Expose
        var otherReference: String,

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
        var invoiceToAddress: String,

        @SerializedName("supplierDetails")
        @Expose
        var supplierDetails: String,

        @SerializedName("billFromState")
        @Expose
        var billFromState: String,

        @SerializedName("billToAddress")
        @Expose
        var billToAddress: String,

        @SerializedName("shipToAddress")
        @Expose
        var shipToAddress: String,

        @SerializedName("termsConditions")
        @Expose
        var termsConditions: String,

        @SerializedName("uploadedTermsAnnexure")
        @Expose
        var uploadedTermsAnnexure: String,

        @SerializedName("uploadedTermsAnnexureFileName")
        @Expose
        var uploadedTermsAnnexureFileName: String,

        @SerializedName("additionalTerms")
        @Expose
        var additionalTerms: String,

        @SerializedName("approvalStatus")
        @Expose
        var approvalStatus: String,

        @SerializedName("signedCopyPath")
        @Expose
        var signedCopyPath: String,

        @SerializedName("signedCopyFileName")
        @Expose
        var signedCopyFileName: String,

        @SerializedName("supplierName")
        @Expose
        var supplierName: String,

        @SerializedName("buyerName")
        @Expose
        var buyerName: String,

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

        @SerializedName("suppAddress1")
        @Expose
        var suppAddress1: String,

        @SerializedName("suppAddress2")
        @Expose
        var suppAddress2: String,

        @SerializedName("suppLandmark")
        @Expose
        var suppLandmark: String,

        @SerializedName("suppPincode")
        @Expose
        var suppPincode: String,

        @SerializedName("suppCity")
        @Expose
        var suppCity: String,

        @SerializedName("suppDist")
        @Expose
        var suppDist: String,

        @SerializedName("suppState")
        @Expose
        var suppState: String,

        @SerializedName("suppCountry")
        @Expose
        var suppCountry: String,

        @SerializedName("buyInvoAddress1")
        @Expose
        var buyInvoAddress1: String,

        @SerializedName("buyInvoAddress2")
        @Expose
        var buyInvoAddress2: String,

        @SerializedName("buyInvoLandmark")
        @Expose
        var buyInvoLandmark: String,

        @SerializedName("buyInvoPincode")
        @Expose
        var buyInvoPincode: String,

        @SerializedName("buyInvoCity")
        @Expose
        var buyInvoCity: String,

        @SerializedName("buyInvoDist")
        @Expose
        var buyInvoDist: String,

        @SerializedName("buyInvoState")
        @Expose
        var buyInvoState: String,

        @SerializedName("buyInvoCountry")
        @Expose
        var buyInvoCountry: String,

        @SerializedName("buyBillToAddress1")
        @Expose
        var buyBillToAddress1: String,

        @SerializedName("buyBillToAddress2")
        @Expose
        var buyBillToAddress2: String,

        @SerializedName("buyBillToLandmark")
        @Expose
        var buyBillToLandmark: String,

        @SerializedName("buyBillToPincode")
        @Expose
        var buyBillToPincode: String,

        @SerializedName("buyBillToCity")
        @Expose
        var buyBillToCity: String,

        @SerializedName("buyBillToDist")
        @Expose
        var buyBillToDist: String,

        @SerializedName("buyBillToState")
        @Expose
        var buyBillToState: String,

        @SerializedName("buyBillToCountry")
        @Expose
        var buyBillToCountry: String,

        @SerializedName("buyBillToGstNo")
        @Expose
        var buyBillToGstNo: String,

        @SerializedName("buyShipToAddress1")
        @Expose
        var buyShipToAddress1: String,

        @SerializedName("buyShipToAddress2")
        @Expose
        var buyShipToAddress2: String,

        @SerializedName("buyShipToLandmark")
        @Expose
        var buyShipToLandmark: String,

        @SerializedName("buyShipToPincode")
        @Expose
        var buyShipToPincode: String,

        @SerializedName("buyShipToCity")
        @Expose
        var buyShipToCity: String,

        @SerializedName("buyShipToDist")
        @Expose
        var buyShipToDist: String,

        @SerializedName("buyShipToState")
        @Expose
        var buyShipToState: String,

        @SerializedName("buyShipToCountry")
        @Expose
        var buyShipToCountry: String,

        @SerializedName("deptName")
        @Expose
        var deptName: String,

        @SerializedName("accName")
        @Expose
        var accName: String,

        @SerializedName("suppGstState")
        @Expose
        var suppGstState: String,

        @SerializedName("createdBy")
        @Expose
        var createdBy: String,

        @SerializedName("createdDate")
        @Expose
        var createdDate: String,

        @SerializedName("lastUpdated")
        @Expose
        var lastUpdated: String,

        @SerializedName("lastUpdatedBy")
        @Expose
        var lastUpdatedBy: String,

        @SerializedName("fromDate")
        @Expose
        var fromDate: String,

        @SerializedName("toDate")
        @Expose
        var toDate: String,

        @SerializedName("isHistoricData")
        @Expose
        var isHistoricData: String,

        @SerializedName("columnName")
        @Expose
        var columnName: String,

        @SerializedName("sortingOrder")
        @Expose
        var sortingOrder: String,

        @SerializedName("pageNumber")
        @Expose
        var pageNumber: Int,

        @SerializedName("pageSize")
        @Expose
        var pageSize: Int,

        @SerializedName("workflowName")
        @Expose
        var workflowName: String,

        @SerializedName("poMadeFrom")
        @Expose
        var poMadeFrom: String,

        @SerializedName("rateContractId")
        @Expose
        var rateContractId: String,

        @SerializedName("productDetailsList")
        @Expose
        var productDetailsList: List<ProductDetailsList>,

        @SerializedName("fileAttachment1")
        @Expose
        var fileAttachment1: String,

        @SerializedName("fileAttachment1FileName")
        @Expose
        var fileAttachment1FileName: String,

        @SerializedName("fileAttachment2")
        @Expose
        var fileAttachment2: String,

        @SerializedName("fileAttachment2FileName")
        @Expose
        var fileAttachment2FileName: String,

//
        @SerializedName("fileAttachment3")
        @Expose
        var fileAttachment3: String,

        @SerializedName("fileAttachment3FileName")
        @Expose
        var fileAttachment3FileName: String,

        @SerializedName("fileAttachment4")
        @Expose
        var fileAttachment4: String,

        @SerializedName("fileAttachment4FileName")
        @Expose
        var fileAttachment4FileName: String,

        @SerializedName("fileAttachment5")
        @Expose
        var fileAttachment5: String,

        @SerializedName("fileAttachment5FileName")
        @Expose
        var fileAttachment5FileName: String,

        @SerializedName("fileAttachment6")
        @Expose
        var fileAttachment6: String,

        @SerializedName("fileAttachment6FileName")
        @Expose
        var fileAttachment6FileName: String,

        @SerializedName("fileAttachment7")
        @Expose
        var fileAttachment7: String,

        @SerializedName("fileAttachment7FileName")
        @Expose
        var fileAttachment7FileName: String,

        @SerializedName("fileAttachment8")
        @Expose
        var fileAttachment8: String,

        @SerializedName("fileAttachment8FileName")
        @Expose
        var fileAttachment8FileName: String,

        @SerializedName("fileAttachment9")
        @Expose
        var fileAttachment9: String,

        @SerializedName("fileAttachment9FileName")
        @Expose
        var fileAttachment9FileName: String,

        @SerializedName("fileAttachment10")
        @Expose
        var fileAttachment10: String,

        @SerializedName("fileAttachment10FileName")
        @Expose
        var fileAttachment10FileName: String,

        @SerializedName("attachments")
        @Expose
        var attachArray: List<Attachment>
)