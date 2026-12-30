package com.aurionpro.gsg_ipms.ui.org_mngmt.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.org_mngmt.repository.OrganizationMasterRepository

class OrganizationMasterViewModelProviderFactory(
        val context: Context,
        val organizationMasterRepository: OrganizationMasterRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return OrganizationMasterViewModel(context, organizationMasterRepository) as T
    }
}