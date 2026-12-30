package com.aurionpro.gsg_ipms.ui.manage_user.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.manage_user.repository.UserManagementRepository
import com.aurionpro.gsg_ipms.ui.org_mngmt.repository.OrganizationMasterRepository
import com.aurionpro.gsg_ipms.ui.org_mngmt.viewmodel.OrganizationMasterViewModel

class UserManagementViewModelProviderFactory(
        val context: Context,
        val userManagementRepository: UserManagementRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return UserManagementViewModel(context, userManagementRepository) as T
    }
}