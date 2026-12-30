package com.aurionpro.gsg_ipms.interfaces

import java.util.*

interface ItemCheckboxListener {
    fun itemClicked(orgCheckboxState: HashMap<String, String>, orgSelectedItems: ArrayList<String>, orgSelectedItemIDS: ArrayList<String>)
}