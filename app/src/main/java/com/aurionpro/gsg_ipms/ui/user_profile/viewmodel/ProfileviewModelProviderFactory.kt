package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ProfileviewRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository

class ProfileviewModelProviderFactory(val context:Context, val profileviewRepository: ProfileviewRepository): ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		return ProfileviewViewModel(context,profileviewRepository) as T
	}
}