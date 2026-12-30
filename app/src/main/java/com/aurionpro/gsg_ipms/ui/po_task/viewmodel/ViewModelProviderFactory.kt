package com.aurionpro.gsg_ipms.ui.po_task.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.po_task.repository.AddPOTaskRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.viewmodel.PurchaseOrderViewModel

class ViewModelProviderFactory(val context:Context,val addPOTaskRepository: AddPOTaskRepository): ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		return POTaskViewModel(context,addPOTaskRepository) as T
	}
}