package com.aurionpro.gsg_ipms.ui.asset_management.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.ui.asset_management.repository.AssetManagementRepository

class AssetManagementViewModelProviderFactory(
        val context: Context,
        val assetManagementRepository: AssetManagementRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AssetManagementViewModel(context, assetManagementRepository) as T
    }
}