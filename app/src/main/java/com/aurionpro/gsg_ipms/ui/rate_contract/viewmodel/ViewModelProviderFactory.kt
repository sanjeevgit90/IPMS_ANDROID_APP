package com.aurionpro.gsg_ipms.ui.rate_contract.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.viewmodel.PurchaseOrderViewModel
import com.aurionpro.gsg_ipms.ui.rate_contract.repository.AddRateContractRepository

class ViewModelProviderFactory(val context:Context,val addRateContractRepository: AddRateContractRepository): ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		return RateContractViewModel(context,addRateContractRepository) as T
	}
}