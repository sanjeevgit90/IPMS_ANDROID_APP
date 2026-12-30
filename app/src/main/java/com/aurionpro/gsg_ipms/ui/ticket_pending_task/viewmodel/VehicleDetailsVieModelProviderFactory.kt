package com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.PendingTicketRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.VehicleDetailRepository
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.viewmodel.VehicleDetailViewModel

class VehicleDetailsVieModelProviderFactory(val context:Context, val vehicleDetailRepository: VehicleDetailRepository): ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		return VehicleDetailViewModel(context,vehicleDetailRepository) as T
	}
}