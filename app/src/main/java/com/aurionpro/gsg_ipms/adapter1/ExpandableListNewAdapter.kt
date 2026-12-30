package com.aurionpro.gsg_ipms.adapter1

import android.content.Context
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.*
import android.widget.BaseExpandableListAdapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.model.MenuModel
import java.util.*

class ExpandableListNewAdapter(private val context: Context, private val listDataHeader: List<MenuModel>,
                               private val listDataChild: HashMap<MenuModel, List<MenuModel>?>) : BaseExpandableListAdapter() {
    override fun getChild(groupPosition: Int, childPosititon: Int): MenuModel {
        return listDataChild[listDataHeader[groupPosition]]!![childPosititon]
    }

    override fun getChildId(groupPosition: Int, childPosition: Int): Long {
        return childPosition.toLong()
    }

    override fun getChildView(groupPosition: Int, childPosition: Int,
                              isLastChild: Boolean, convertView: View?, parent: ViewGroup): View {
        var convertView = convertView
        val childText = getChild(groupPosition, childPosition).displayname
        if (convertView == null) {
            val layoutInflater =
                    this.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            convertView = layoutInflater.inflate(R.layout.list_group_child, null)
        }
        val txtListChild = convertView!!.findViewById<TextView>(R.id.lblListItem)
        if (txtListChild != null) {
            txtListChild.text = childText
        }
        val txtListChild1 = convertView.findViewById<LinearLayout>(R.id.ggg)

        //+++++++++++++++++++++++ child view animation++++++++++
        val set = AnimationSet(true)
        var animation: Animation = AlphaAnimation(0.0f, 1.0f)
        animation.duration = 300
        set.addAnimation(animation)
        animation = TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0.0f, Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, 1.0f, Animation.RELATIVE_TO_SELF, 0.0f
        )
        animation.setDuration(500)
        set.addAnimation(animation)
        val controller = LayoutAnimationController(set, 0.5f)
        if (txtListChild1 != null) {
            txtListChild1.layoutAnimation = controller
        }
        //+++++++++++++++++++++++ child view animation++++++++++
        return convertView
    }

    override fun getChildrenCount(groupPosition: Int): Int {
        return if (listDataChild[listDataHeader[groupPosition]] == null) 0 else listDataChild[listDataHeader[groupPosition]]!!
                .size
    }

    override fun getGroup(groupPosition: Int): MenuModel {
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
        var convertView = convertView
        val headerTitle = getGroup(groupPosition).displayname
        if (convertView == null) {
            val infalInflater = context
                    .getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            convertView = infalInflater.inflate(R.layout.list_group_header, null)
        }
        val lblListHeader = convertView!!.findViewById<TextView>(R.id.lblListHeader)
        val img_arrow = convertView.findViewById<ImageView>(R.id.img_arrow)
        lblListHeader.setTypeface(null, Typeface.BOLD)
        lblListHeader.text = headerTitle
        val ischildren = getGroup(groupPosition).hasChildren
        val imageResourceId = if (isExpanded) R.drawable.up_arrow else R.drawable.arrow
        img_arrow.setImageResource(imageResourceId)
        if (!ischildren) {
            img_arrow.setImageResource(R.drawable.right_arrow)
        }
        return convertView
    }

    override fun hasStableIds(): Boolean {
        return false
    }

    override fun isChildSelectable(groupPosition: Int, childPosition: Int): Boolean {
        return true
    }
}