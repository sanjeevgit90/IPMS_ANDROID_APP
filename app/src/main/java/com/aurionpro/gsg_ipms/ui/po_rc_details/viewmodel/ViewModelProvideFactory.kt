package com.aurionpro.gsg_ipms.ui.po_rc_details.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.po_rc_details.repository.AddPODetailsRepository

class ViewModelProvideFactory(val context: Context,val addPODetailsRepository: AddPODetailsRepository):ViewModelProvider.Factory {
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		
		return PODetailsViewModel(context,addPODetailsRepository) as T
	}
}