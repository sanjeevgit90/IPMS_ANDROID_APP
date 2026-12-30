package com.aurionpro.gsg_ipms.ui.asset_management.data.request

data class AssetManagementRequest(
        var assetname: String?,
        var serialno: String?,
        var assettag: String?,
        var projectname: String?,
        var category: String?,
        var subcategory: String?,
        var state: String?,
        var district: String?,
        var city: String?,
        var policestation: String?,
        var location: String?
)