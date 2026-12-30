package com.aurionpro.gsg_ipms.model.viewpo

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class ProductDetailsList(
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

        @SerializedName("organizationId")
        @Expose
        var organizationId: Int,

        @SerializedName("purchaseOrder")
        @Expose
        var purchaseOrder: Int,

        @SerializedName("productName")
        @Expose
        var productName: Int,

        @SerializedName("rate")
        @Expose
        var rate: Double,

        @SerializedName("quantity")
        @Expose
        var quantity: Double,

        @SerializedName("amount")
        @Expose
        var amount: Double,

        @SerializedName("discount")
        @Expose
        var discount: Double,

        @SerializedName("discountAmount")
        @Expose
        var discountAmount: Double,

        @SerializedName("totalDiscount")
        @Expose
        var totalDiscount: Double,

        @SerializedName("totalAmount")
        @Expose
        var totalAmount: Double,

        @SerializedName("cgst")
        @Expose
        var cgst: Double,

        @SerializedName("sgst")
        @Expose
        var sgst: Double,

        @SerializedName("igst")
        @Expose
        var igst: Double,

        @SerializedName("hsnId")
        @Expose
        var hsnId: String,

        @SerializedName("cgstAmount")
        @Expose
        var cgstAmount: Double,

        @SerializedName("sgstAmount")
        @Expose
        var sgstAmount: Double,

        @SerializedName("igstAmount")
        @Expose
        var igstAmount: Double,

        @SerializedName("finalAmount")
        @Expose
        var finalAmount: Double,

        @SerializedName("serviceTax")
        @Expose
        var serviceTax: Double,

        @SerializedName("vat")
        @Expose
        var vat: Double,

        @SerializedName("description")
        @Expose
        var description: String,

        @SerializedName("productNameWithDesc")
        @Expose
        var productNameWithDesc: String,

        @SerializedName("baseUomData")
        @Expose
        var baseUomData: String,

        @SerializedName("product")
        @Expose
        var product: String,

        @SerializedName("productDesc")
        @Expose
        var productDesc: String,

        @SerializedName("baseuom")
        @Expose
        var baseuom: String,

        @SerializedName("taxId")
        @Expose
        var taxId: Int,

        @SerializedName("deleted")
        @Expose
        var deleted: Boolean
)