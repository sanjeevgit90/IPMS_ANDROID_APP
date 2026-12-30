package com.aurionpro.gsg_ipms.adapter1

import android.content.Context
import android.graphics.Typeface
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseExpandableListAdapter
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.core.util.Pair
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.interfaces.RoleMenuCheckListener
import com.aurionpro.gsg_ipms.model.emp_user_request.MenuRight
import com.aurionpro.gsg_ipms.model.role.MenucheckHolderDto
import java.util.*

class ExpandableAssignMenuAdapter : BaseExpandableListAdapter {
    private var context: Context
    private var listDataHeader: List<MenuRight>
    private var listDataChild: HashMap<MenuRight, List<MenuRight>>
    private var roleMenuCheckListener: RoleMenuCheckListener

    //child view handle
    //private  Set<Pair<String, Long>> child_mChecked_view_Items1 = new HashSet<Pair<String, Long>>();
    private var child_mChecked_view_Items: MutableSet<Pair<String, Long>> = HashSet()
    private var child_mChecked_add_Items: MutableSet<Pair<String, Long>> = HashSet()
    private var child_mChecked_edit_Items: MutableSet<Pair<String, Long>> = HashSet()
    private var child_mChecked_delete_Items: MutableSet<Pair<String, Long>> = HashSet()
    private var child_SelectedItemsMap: HashMap<String, MenuRight>

    //parent view handle
    private var parent_mChecked_view_Items: HashMap<String, Int> = HashMap()
    private var parent_mChecked_add_Items: HashMap<String, Int> = HashMap()
    private var parent_mChecked_edit_Items: HashMap<String, Int> = HashMap()
    private var parent_mChecked_delete_Items: HashMap<String, Int> = HashMap()
    private var parent_SelectedItemsMap: HashMap<String, MenuRight>
    private val menucheckholder = HashMap<String, MenucheckHolderDto>()

    /////////
    constructor(context: Context, listDataHeader: List<MenuRight>,
                listChildData: HashMap<MenuRight, List<MenuRight>>, roleMenuCheckListener: RoleMenuCheckListener) {
        this.context = context
        this.listDataHeader = listDataHeader
        listDataChild = listChildData
        this.roleMenuCheckListener = roleMenuCheckListener
        parent_SelectedItemsMap = HashMap()
        child_SelectedItemsMap = HashMap()
    }

    constructor(context: Context, listDataHeader: List<MenuRight>,
                listChildData: HashMap<MenuRight, List<MenuRight>>,
                child_SelectedItemsMap: HashMap<String, MenuRight>,
                parent_mChecked_view_Items: HashMap<String, Int>, parent_mChecked_add_Items: HashMap<String, Int>, parent_mChecked_edit_Items: HashMap<String, Int>, parent_mChecked_delete_Items: HashMap<String, Int>,
                child_mChecked_view_Items: MutableSet<Pair<String, Long>>, child_mChecked_add_Items: MutableSet<Pair<String, Long>>, child_mChecked_edit_Items: MutableSet<Pair<String, Long>>, child_mChecked_delete_Items: MutableSet<Pair<String, Long>>,
                roleMenuCheckListener: RoleMenuCheckListener) {
        this.context = context
        this.listDataHeader = listDataHeader
        listDataChild = listChildData
        this.roleMenuCheckListener = roleMenuCheckListener
        parent_SelectedItemsMap = HashMap()
        this.child_SelectedItemsMap = child_SelectedItemsMap
        this.parent_mChecked_view_Items = parent_mChecked_view_Items
        this.parent_mChecked_add_Items = parent_mChecked_add_Items
        this.parent_mChecked_edit_Items = parent_mChecked_edit_Items
        this.parent_mChecked_delete_Items = parent_mChecked_delete_Items
        this.child_mChecked_view_Items = child_mChecked_view_Items
        this.child_mChecked_add_Items = child_mChecked_add_Items
        this.child_mChecked_edit_Items = child_mChecked_edit_Items
        this.child_mChecked_delete_Items = child_mChecked_delete_Items
    }

    override fun getChild(groupPosition: Int, childPosititon: Int): MenuRight {
        return listDataChild[listDataHeader[groupPosition]]!![childPosititon]
    }

    override fun getChildId(groupPosition: Int, childPosition: Int): Long {
        return childPosition.toLong()
    }

    override fun getChildView(groupPosition: Int, childPosition: Int,
                              isLastChild: Boolean, convertView: View?, parent: ViewGroup): View {
        var convertView = convertView
        val childText = getChild(groupPosition, childPosition).displayname
        val childmenuName = getChild(groupPosition, childPosition).menuName
        if (convertView == null) {
            val infalInflater = context
                    .getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            convertView = infalInflater.inflate(R.layout.list_group_assignmenu_child, null)
        }
        val txtListChild = convertView!!.findViewById<TextView>(R.id.lblListItem)
        txtListChild.text = childText

        ////////////////////////////
        val chk_child_view = convertView!!.findViewById<CheckBox>(R.id.chk_child_view)
        val chk_child_add = convertView!!.findViewById<CheckBox>(R.id.chk_child_add)
        val chk_child_edit = convertView!!.findViewById<CheckBox>(R.id.chk_child_edit)
        val chk_child_delete = convertView!!.findViewById<CheckBox>(R.id.chk_child_delete)
        //child view checkbox handle on load
        val chk_view_tag = Pair(childmenuName, getChildId(groupPosition, childPosition))
        chk_child_view.tag = chk_view_tag
        // set checked if groupId/childId in checked items
        chk_child_view.isChecked = child_mChecked_view_Items.contains(chk_view_tag)
        Log.v("test", child_mChecked_view_Items.toString())
        Log.v("tag", chk_view_tag.toString())
        //child Add checkbox handle on load
        val chk_add_tag = Pair(childmenuName, getChildId(groupPosition, childPosition))
        chk_child_add.tag = chk_add_tag
        // set checked if groupId/childId in checked items
        chk_child_add.isChecked = child_mChecked_add_Items.contains(chk_add_tag)

        //child Edit checkbox handle on load
        val chk_edit_tag = Pair(childmenuName, getChildId(groupPosition, childPosition))
        chk_child_edit.tag = chk_edit_tag
        // set checked if groupId/childId in checked items
        chk_child_edit.isChecked = child_mChecked_edit_Items.contains(chk_edit_tag)

        //child Delete checkbox handle on load
        val chk_delete_tag = Pair(childmenuName, getChildId(groupPosition, childPosition))
        chk_child_delete.tag = chk_delete_tag
        // set checked if groupId/childId in checked items
        chk_child_delete.isChecked = child_mChecked_delete_Items.contains(chk_delete_tag)

        /////////////////////////////
        val menuRight = MenuRight()

        //child view checkbox listner
        chk_child_view.setOnClickListener { v ->
            val cb = v as CheckBox
            val chk_view_tag = v.getTag() as Pair<String, Long>
            if (cb.isChecked) {
                child_mChecked_view_Items.add(chk_view_tag)
                menuRight.menuName = childmenuName
                menuRight.enableView = true
                menuRight.enableAdd = chk_child_add.isChecked
                menuRight.enableEdit = chk_child_edit.isChecked
                menuRight.enableDelete = chk_child_delete.isChecked
                child_SelectedItemsMap[childmenuName] = menuRight
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            } else {
                menuRight.menuName = childmenuName
                menuRight.enableView = false
                menuRight.enableAdd = chk_child_add.isChecked
                menuRight.enableEdit = chk_child_edit.isChecked
                menuRight.enableDelete = chk_child_delete.isChecked
                child_SelectedItemsMap[childmenuName] = menuRight
                child_mChecked_view_Items.remove(chk_view_tag)
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            }
        }
        //child ADD checkbox listner
        chk_child_add.setOnClickListener { v ->
            val cb = v as CheckBox
            val chk_add_tag = v.getTag() as Pair<String, Long>
            if (cb.isChecked) {
                menuRight.menuName = childmenuName
                menuRight.enableView = chk_child_view.isChecked
                menuRight.enableAdd = true
                menuRight.enableEdit = chk_child_edit.isChecked
                menuRight.enableDelete = chk_child_delete.isChecked
                child_SelectedItemsMap[childmenuName] = menuRight
                child_mChecked_add_Items.add(chk_add_tag)
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            } else {
                menuRight.menuName = childmenuName
                menuRight.enableView = chk_child_view.isChecked
                menuRight.enableAdd = false
                menuRight.enableEdit = chk_child_edit.isChecked
                menuRight.enableDelete = chk_child_delete.isChecked
                child_SelectedItemsMap[childmenuName] = menuRight
                child_mChecked_add_Items.remove(chk_add_tag)
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            }
        }
        //child edit checkbox listner
        chk_child_edit.setOnClickListener { v ->
            val cb = v as CheckBox
            val chk_edit_tag = v.getTag() as Pair<String, Long>
            if (cb.isChecked) {
                menuRight.menuName = childmenuName
                menuRight.enableView = chk_child_view.isChecked
                menuRight.enableAdd = chk_child_add.isChecked
                menuRight.enableEdit = true
                menuRight.enableDelete = chk_child_delete.isChecked
                child_SelectedItemsMap[childmenuName] = menuRight
                child_mChecked_edit_Items.add(chk_edit_tag)
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            } else {
                menuRight.menuName = childmenuName
                menuRight.enableView = chk_child_view.isChecked
                menuRight.enableAdd = chk_child_add.isChecked
                menuRight.enableEdit = false
                menuRight.enableDelete = chk_child_delete.isChecked
                child_SelectedItemsMap[childmenuName] = menuRight
                child_mChecked_edit_Items.remove(chk_edit_tag)
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            }
        }
        //child delete checkbox listner
        chk_child_delete.setOnClickListener { v ->
            val cb = v as CheckBox
            val chk_delete_tag = v.getTag() as Pair<String, Long>
            if (cb.isChecked) {
                menuRight.menuName = childmenuName
                menuRight.enableView = chk_child_view.isChecked
                menuRight.enableAdd = chk_child_add.isChecked
                menuRight.enableEdit = chk_child_edit.isChecked
                menuRight.enableDelete = true
                child_SelectedItemsMap[childmenuName] = menuRight
                child_mChecked_delete_Items.add(chk_delete_tag)
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            } else {
                menuRight.menuName = childmenuName
                menuRight.enableView = chk_child_view.isChecked
                menuRight.enableAdd = chk_child_add.isChecked
                menuRight.enableEdit = chk_child_edit.isChecked
                menuRight.enableDelete = false
                child_SelectedItemsMap[childmenuName] = menuRight
                child_mChecked_delete_Items.remove(chk_delete_tag)
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            }
        }

        /* if (selectedItemIds != null && selectedItemIds.get(holder.productid) != null) {
            holder.editQty.setText(quantityListArray.get(holder.productid));
        } else {
            holder.editQty.setText("");
        }*/return convertView
    }

    override fun getChildrenCount(groupPosition: Int): Int {
        return if (listDataChild[listDataHeader[groupPosition]] == null) 0 else listDataChild[listDataHeader[groupPosition]]!!
                .size
    }

    override fun getGroup(groupPosition: Int): MenuRight {
        return listDataHeader[groupPosition]
    }

    override fun getGroupCount(): Int {
        return listDataHeader.size
    }

    override fun getGroupId(groupPosition: Int): Long {
        return groupPosition.toLong()
    }

    override fun getGroupView(groupPosition: Int, isExpanded: Boolean,
                              convertView: View?, parent: ViewGroup): View {
        Log.v("convertView",convertView.toString())
        var convertView = convertView
        val headerTitle = getGroup(groupPosition).displayname
        val menuname = getGroup(groupPosition).menuName
        Log.v("convertView",convertView.toString())
        if (convertView == null) {
            Log.v("convertView1",convertView.toString())
            val infalInflater = context
                    .getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            convertView = infalInflater.inflate(R.layout.list_group_assignmenu_header, null)
        }
        val lblListHeader = convertView!!.findViewById<TextView>(R.id.lblListHeader)
        val img_arrow = convertView!!.findViewById<ImageView>(R.id.img_arrow)
        lblListHeader.setTypeface(null, Typeface.BOLD)
        lblListHeader.text = headerTitle
        val ischildren = if (getGroup(groupPosition).childMenuRights!!.size > 0) true else false
        val imageResourceId = if (isExpanded) R.drawable.up_arrow else R.drawable.arrow
        img_arrow.setImageResource(imageResourceId)
        if (!ischildren) {
            img_arrow.setImageResource(R.drawable.right_arrow)
        }

        ////////////////////////////
        val chk_parent_view = convertView.findViewById<CheckBox>(R.id.chk_parent_view)
        val chk_parent_add = convertView.findViewById<CheckBox>(R.id.chk_parent_add)
        val chk_parent_edit = convertView.findViewById<CheckBox>(R.id.chk_parent_edit)
        val chk_parent_delete = convertView.findViewById<CheckBox>(R.id.chk_parent_delete)
        //  MenucheckHolderDto holderDto = new MenucheckHolderDto();
        val menuRight = MenuRight()
        chk_parent_view.setOnClickListener { v ->
            val cb = v as CheckBox
            if (cb.isChecked) {
                menuRight.menuName = menuname
                menuRight.enableView = true
                menuRight.enableAdd = chk_parent_add.isChecked
                menuRight.enableEdit = chk_parent_edit.isChecked
                menuRight.enableDelete = chk_parent_delete.isChecked
                child_SelectedItemsMap[menuname] = menuRight
                parent_mChecked_view_Items!![menuname] = groupPosition
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
                //  roleMenuCheckListener.onParentmenucheck(parent_SelectedItemsMap, parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items,parent_mChecked_delete_Items);

                // orgSelectedItems.add(menuname);
                // holderDto.setEnableView(true);
                // menucheckholder.put(menuname,holderDto);
            } else {
                menuRight.menuName = menuname
                menuRight.enableView = false
                menuRight.enableAdd = chk_parent_add.isChecked
                menuRight.enableEdit = chk_parent_edit.isChecked
                menuRight.enableDelete = chk_parent_delete.isChecked
                child_SelectedItemsMap[menuname] = menuRight
                parent_mChecked_view_Items!!.remove(menuname)
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)

                //   roleMenuCheckListener.onParentmenucheck(parent_SelectedItemsMap, parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items,parent_mChecked_delete_Items);

                // orgSelectedItems.remove(menuname);
                // holderDto.setEnableView(false);
                // menucheckholder.put(menuname,holderDto);
            }
        }
        chk_parent_add.setOnClickListener { v ->
            val cb = v as CheckBox
            if (cb.isChecked) {
                menuRight.menuName = menuname
                menuRight.enableView = chk_parent_view.isChecked
                menuRight.enableAdd = true
                menuRight.enableEdit = chk_parent_edit.isChecked
                menuRight.enableDelete = chk_parent_delete.isChecked
                child_SelectedItemsMap[menuname] = menuRight
                parent_mChecked_add_Items!![menuname] = groupPosition
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            } else {
                menuRight.menuName = menuname
                menuRight.enableView = chk_parent_view.isChecked
                menuRight.enableAdd = false
                menuRight.enableEdit = chk_parent_edit.isChecked
                menuRight.enableDelete = chk_parent_delete.isChecked
                child_SelectedItemsMap[menuname] = menuRight
                parent_mChecked_add_Items!!.remove(menuname)
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            }
        }
        chk_parent_edit.setOnClickListener { v ->
            val cb = v as CheckBox
            if (cb.isChecked) {
                menuRight.menuName = menuname
                menuRight.enableView = chk_parent_view.isChecked
                menuRight.enableAdd = chk_parent_add.isChecked
                menuRight.enableEdit = true
                menuRight.enableDelete = chk_parent_delete.isChecked
                child_SelectedItemsMap[menuname] = menuRight
                parent_mChecked_edit_Items!![menuname] = groupPosition
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)

                // roleMenuCheckListener.onParentmenucheck(parent_SelectedItemsMap, parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items,parent_mChecked_delete_Items);
            } else {
                menuRight.menuName = menuname
                menuRight.enableView = chk_parent_view.isChecked
                menuRight.enableAdd = chk_parent_add.isChecked
                menuRight.enableEdit = false
                menuRight.enableDelete = chk_parent_delete.isChecked
                child_SelectedItemsMap[menuname] = menuRight
                parent_mChecked_edit_Items!!.remove(menuname)
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)

                // roleMenuCheckListener.onParentmenucheck(parent_SelectedItemsMap, parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items,parent_mChecked_delete_Items);
            }
        }
        chk_parent_delete.setOnClickListener { v ->
            val cb = v as CheckBox
            if (cb.isChecked) {
                menuRight.menuName = menuname
                menuRight.enableView = chk_parent_view.isChecked
                menuRight.enableAdd = chk_parent_add.isChecked
                menuRight.enableEdit = chk_parent_edit.isChecked
                menuRight.enableDelete = true
                child_SelectedItemsMap[menuname] = menuRight
                parent_mChecked_delete_Items!![menuname] = groupPosition
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            } else {
                menuRight.menuName = menuname
                menuRight.enableView = chk_parent_view.isChecked
                menuRight.enableAdd = chk_parent_add.isChecked
                menuRight.enableEdit = chk_parent_edit.isChecked
                menuRight.enableDelete = false
                child_SelectedItemsMap[menuname] = menuRight
                parent_mChecked_delete_Items!!.remove(menuname)
                roleMenuCheckListener.onChildmenucheck(child_SelectedItemsMap, child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items,
                        parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items)
            }
        }
        //Tp prevent change the checked positioning
        if (parent_mChecked_view_Items != null && parent_mChecked_view_Items!![menuname] != null) {
            // viewHolder.itemView.setChecked(orgCheckboxState.get(orgSelectedItems.get(position)), true);
            chk_parent_view.isChecked = true
        } else {
            // viewHolder.itemView.setItemChecked(orgCheckboxState.get(orgSelectedItems.get(i)), false);
            chk_parent_view.isChecked = false
        }
        // ADD
        if (parent_mChecked_add_Items != null && parent_mChecked_add_Items!![menuname] != null) {
            // viewHolder.itemView.setChecked(orgCheckboxState.get(orgSelectedItems.get(position)), true);
            chk_parent_add.isChecked = true
        } else {
            // viewHolder.itemView.setItemChecked(orgCheckboxState.get(orgSelectedItems.get(i)), false);
            chk_parent_add.isChecked = false
        }
        //Edit
        if (parent_mChecked_edit_Items != null && parent_mChecked_edit_Items!![menuname] != null) {
            // viewHolder.itemView.setChecked(orgCheckboxState.get(orgSelectedItems.get(position)), true);
            chk_parent_edit.isChecked = true
        } else {
            // viewHolder.itemView.setItemChecked(orgCheckboxState.get(orgSelectedItems.get(i)), false);
            chk_parent_edit.isChecked = false
        }
        //Delete
        if (parent_mChecked_delete_Items != null && parent_mChecked_delete_Items!![menuname] != null) {
            // viewHolder.itemView.setChecked(orgCheckboxState.get(orgSelectedItems.get(position)), true);
            chk_parent_delete.isChecked = true
        } else {
            // viewHolder.itemView.setItemChecked(orgCheckboxState.get(orgSelectedItems.get(i)), false);
            chk_parent_delete.isChecked = false
        }
        // set OnClickListener to handle checked switches
        /////////////////////////////
        return convertView
    }

    override fun hasStableIds(): Boolean {
        return false
    }

    override fun isChildSelectable(groupPosition: Int, childPosition: Int): Boolean {
        return true
    }
}