package com.aurionpro.gsg_ipms.interfaces

import androidx.core.util.Pair
import com.aurionpro.gsg_ipms.model.emp_user_request.MenuRight
import java.util.*

interface RoleMenuCheckListener {
    fun onChildmenucheck(menuRightHashMap: HashMap<String, MenuRight>, mChecked_view_Items: MutableSet<Pair<String, Long>>, mChecked_add_Items: MutableSet<Pair<String, Long>>, mChecked_edit_Items: MutableSet<Pair<String, Long>>, mChecked_delete_Items: MutableSet<Pair<String, Long>>,
                         mChecked_parent_view_Items: HashMap<String, Int>, mChecked_parent_add_Items: HashMap<String, Int>, mChecked_parent_edit_Items: HashMap<String, Int>, mChecked_parent_delete_Items: HashMap<String, Int>)
}