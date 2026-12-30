package com.aurionpro.gsg_ipms.ui.prs_master.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.prs_master.repository.AddPRSMasterRepository
import com.aurionpro.gsg_ipms.ui.prs_task.repository.AddPRSTaskRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.viewmodel.PurchaseOrderViewModel

class ViewModelProviderFactory(val context:Context,val addPRSMasterRepository: AddPRSMasterRepository): ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		return PRSMasterViewModel(context,addPRSMasterRepository) as T
	}
}