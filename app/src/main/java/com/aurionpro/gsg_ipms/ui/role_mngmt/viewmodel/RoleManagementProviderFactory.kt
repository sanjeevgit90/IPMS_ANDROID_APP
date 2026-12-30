package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ProfileviewRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.RoleManagementRepository

class RoleManagementProviderFactory(val context:Context, val roleManagementRepository: RoleManagementRepository): ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		return RoleManagementViewModel(context,roleManagementRepository) as T
	}
}