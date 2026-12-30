package com.aurionpro.gsg_ipms.ui.org_mngmt.repository

import com.aurionpro.gsg_ipms.network.retrofit.RetrofitInstance
import com.aurionpro.gsg_ipms.ui.org_mngmt.data.request.OrganizationMasterRequest

class OrganizationMasterRepository {

    suspend fun callOrganizationMaster(token: String?) = RetrofitInstance.api.getOrganizationMaster(token)
    suspend fun callDeleteOrganizationMaster(token: String?, id: String) = RetrofitInstance.api.deleteOrganization(token, id)
    suspend fun callPutOrganization(token: String?, obj: OrganizationMasterRequest) = RetrofitInstance.api.putOrganization(token, obj)
    suspend fun callPostOrganization(token: String?, obj: OrganizationMasterRequest) = RetrofitInstance.api.postOrganization(token, obj)

}