package com.aurionpro.gsg_ipms.ui.home.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.home.repository.DashboardRepository
import com.aurionpro.gsg_ipms.ui.home.repository.MainActivityRepository
import com.aurionpro.gsg_ipms.ui.prs_master.repository.AddPRSMasterRepository
import com.aurionpro.gsg_ipms.ui.prs_master.viewmodel.PRSMasterViewModel
import com.aurionpro.gsg_ipms.ui.prs_task.repository.AddPRSTaskRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.viewmodel.PurchaseOrderViewModel

class ManiActivtyProviderFactory(val context:Context, val mainActivityRepository: MainActivityRepository): ViewModelProvider.Factory {
		override fun <T : ViewModel> create(modelClass: Class<T>): T {
			
			return MainActivityViewModel(context,mainActivityRepository) as T
	}
}