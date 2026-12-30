package com.aurionpro.gsg_ipms.ui.asset_management.data.request

data class AssetUpdateRequest(
        var assetname: String?,
        var assetstatus: String?,
        var assettag: String?,
        var deliverychallanno: String?,
        var depreciation: String?,
        var entityId: String?,
        var eol: String?,
        var notes: String?,
        var orderno: String?,
        var productid: Int?,
        var projectname: Int?,
        var purchasedate: Long?,
        var vendorname: String?,
        var warrantytilldate: Long?,
        var serialno: String?,
        var location: String?,
        var policestation: String?,
        var city: String?
)