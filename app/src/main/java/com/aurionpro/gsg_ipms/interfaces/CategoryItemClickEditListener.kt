package com.aurionpro.gsg_ipms.interfaces

interface CategoryItemClickEditListener {
    fun onCategoryClicked(menuname: String?, PoRcFlag: String?)
    fun onItemAction(masterSearch1: Any?)
    fun onItemEdit(id: String?)
}