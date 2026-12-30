package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository

class ResetVieModelProviderFactory(val context:Context, val resetPasswordRepository: ResetPasswordRepository): ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		return ResetPasswordViewModel(context,resetPasswordRepository) as T
	}
}