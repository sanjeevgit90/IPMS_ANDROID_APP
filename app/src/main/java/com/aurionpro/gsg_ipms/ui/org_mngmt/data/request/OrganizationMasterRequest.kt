package com.aurionpro.gsg_ipms.ui.org_mngmt.data.request

data class OrganizationMasterRequest(
        var orgName: String?,
        var orgPan: String?,
        var orgRegAddress: String?,
        var orgTan: String?,
        var orgDirectors: String?,
        var orgCountry: String?,
        var entityId: String?
)