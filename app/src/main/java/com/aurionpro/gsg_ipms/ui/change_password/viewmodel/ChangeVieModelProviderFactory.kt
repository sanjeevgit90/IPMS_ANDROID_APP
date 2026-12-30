package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ChangePasswordRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository

class ChangeVieModelProviderFactory(val context:Context, val changePasswordRepository: ChangePasswordRepository): ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		return ChangePasswordViewModel(context,changePasswordRepository) as T
	}
}