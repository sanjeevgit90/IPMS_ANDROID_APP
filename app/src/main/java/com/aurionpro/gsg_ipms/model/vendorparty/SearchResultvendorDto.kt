package com.aurionpro.gsg_ipms.model.vendorparty

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class SearchResultvendorDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("partyType")
    @Expose
    var partyType: Any,

    @SerializedName("partyNo")
    @Expose
    var partyNo: String,

    @SerializedName("partyName")
    @Expose
    var partyName: String,

    @SerializedName("contactPersonName")
    @Expose
    var contactPersonName: String,

    @SerializedName("mobileNo")
    @Expose
    var mobileNo: String,

    @SerializedName("landlineNo")
    @Expose
    var landlineNo: Any,

    @SerializedName("emailId")
    @Expose
    var emailId: Any,

    @SerializedName("addressChildList")
    @Expose
    var addressChildList: List<AddressChildListDto>,

    @SerializedName("dateOfIncorporation")
    @Expose
    var dateOfIncorporation: Any,

    @SerializedName("dateOfIncorporationAttachment")
    @Expose
    var dateOfIncorporationAttachment: Any,

    @SerializedName("natureOfServiceProviding")
    @Expose
    var natureOfServiceProviding: Any,

    @SerializedName("smeRegNo")
    @Expose
    var smeRegNo: Any,

    @SerializedName("panNo")
    @Expose
    var panNo: Any,

    @SerializedName("panNoAttachment")
    @Expose
    var panNoAttachment: Any,

    @SerializedName("tanNo")
    @Expose
    var tanNo: Any,

    @SerializedName("tanNoAttachment")
    @Expose
    var tanNoAttachment: Any,

    @SerializedName("arnNo")
    @Expose
    var arnNo: Any,

    @SerializedName("arnNoAttachment")
    @Expose
    var arnNoAttachment: Any,

    @SerializedName("gstChildList")
    @Expose
    var gstChildList: List<GstChildListDto>,

    @SerializedName("hsnSacCode")
    @Expose
    var hsnSacCode: Any,

    @SerializedName("bankName")
    @Expose
    var bankName: Any,

    @SerializedName("bankNameAttachment")
    @Expose
    var bankNameAttachment: Any,

    @SerializedName("productServiceDescription")
    @Expose
    var productServiceDescription: Any,

    @SerializedName("branchNameandAddress")
    @Expose
    var branchNameandAddress: Any,

    @SerializedName("accountType")
    @Expose
    var accountType: Any,

    @SerializedName("accountNo")
    @Expose
    var accountNo: Any,

    @SerializedName("micrCode")
    @Expose
    var micrCode: Any,

    @SerializedName("ifscNeftCode")
    @Expose
    var ifscNeftCode: Any,

    @SerializedName("remarks")
    @Expose
    var remarks: Any,

    @SerializedName("pageSize")
    @Expose
    var pageSize: Int,

    @SerializedName("pageNumber")
    @Expose
    var pageNumber: Int,

    @SerializedName("sortingOrder")
    @Expose
    var sortingOrder: Any,

    @SerializedName("columnName")
    @Expose
    var columnName: Any,

    @SerializedName("doiFileName")
    @Expose
    var doiFileName: Any,

    @SerializedName("panFileName")
    @Expose
    var panFileName: Any,

    @SerializedName("tanFileName")
    @Expose
    var tanFileName: Any,

    @SerializedName("arnFileName")
    @Expose
    var arnFileName: Any,

    @SerializedName("chequeFileName")
    @Expose
    var chequeFileName: Any,

    @SerializedName("filePath")
    @Expose
    var filePath: Any,

    @SerializedName("status")
    @Expose
    var status: String,

    @SerializedName("doiUpdateFlag")
    @Expose
    var doiUpdateFlag: Boolean,

    @SerializedName("panUpdateFlag")
    @Expose
    var panUpdateFlag: Boolean,

    @SerializedName("tanUpdateFlag")
    @Expose
    var tanUpdateFlag: Boolean,

    @SerializedName("arnUpdateFlag")
    @Expose
    var arnUpdateFlag: Boolean,

    @SerializedName("chequeUpdateFlag")
    @Expose
    var chequeUpdateFlag: Boolean
)