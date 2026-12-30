package com.aurionpro.gsg_ipms.ui.purchase_order.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository

class ViewModelProviderFactory(val context:Context,val addPurchaseOrderRepository: AddPurchaseOrderRepository): ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		return PurchaseOrderViewModel(context,addPurchaseOrderRepository) as T
	}
}