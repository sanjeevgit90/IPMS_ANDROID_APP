package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.PendingTicketRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository

class PendingTicketVieModelProviderFactory(val context:Context, val pendingTicketRepository: PendingTicketRepository): ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		return PendingTicketViewModel(context,pendingTicketRepository) as T
	}
}