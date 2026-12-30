package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.CreateRoleRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.MenuRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ProfileviewRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository

class MenuProviderFactory(val context:Context, val menuRepository: MenuRepository): ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		return MenuViewModel(context,menuRepository) as T
	}
}