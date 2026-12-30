package com.aurionpro.gsg_ipms.ui.org_mngmt.adapter

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.model.organisation.OrganizationDto
import java.util.*

class OrgMasterAdapter(private val mContext: Context, subMenuDtos: MutableList<OrganizationDto>, categoryItemClickListener: ExtendedCategoryItemClickListener) : RecyclerView.Adapter<OrgMasterAdapter.ViewHolder?>() {
    var TAG = "POApprovalTaskAdapter"
    private var MenuListDatas: MutableList<OrganizationDto> = ArrayList()
    private val categoryItemClickListener: ExtendedCategoryItemClickListener
    var list2: ArrayList<OrganizationDto>
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.org_master_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> $i")
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> $i")
        if (viewHolder != null) {
            viewHolder.txt_orgname.text = if (MenuListDatas[i].orgName == null) "" else MenuListDatas[i].orgName
            viewHolder.txt_pan.text = if (MenuListDatas[i].orgPan == null) "" else MenuListDatas[i].orgPan
            viewHolder.txt_directorname.text = if (MenuListDatas[i].orgDirectors == null) "" else MenuListDatas[i].orgDirectors
            viewHolder.txt_countryname.text = if (MenuListDatas[i].orgCountry == null) "" else MenuListDatas[i].orgCountry
            viewHolder.btnDelete.setOnClickListener { categoryItemClickListener.onCategoryClicked(MenuListDatas[i]) }
            if (!MenuListDatas[i].isDeleted) {
                viewHolder.btnEdit.isEnabled = true
                viewHolder.btnEdit.setBackgroundResource(R.drawable.button_color_code)
                viewHolder.btnDelete.isEnabled = true
                viewHolder.btnDelete.setBackgroundResource(R.drawable.button_color_code)
            } else {
                viewHolder.btnEdit.isEnabled = false
                viewHolder.btnEdit.setBackgroundResource(R.drawable.button_color_gray_code)
                viewHolder.btnDelete.isEnabled = false
                viewHolder.btnDelete.setBackgroundResource(R.drawable.button_color_gray_code)
            }
            viewHolder.btnEdit.setOnClickListener {
                Constant.isORGUpdate = true
                categoryItemClickListener.onItemAction(MenuListDatas[i])
            }
        }
    }

    override fun getItemCount(): Int {
        Log.d(TAG, "BusinessAdapter -> getItemCount() " + MenuListDatas.size)
        return if (MenuListDatas.size > 0) {
            MenuListDatas.size
        } else {
            0
        }
    }

    fun filter(charText: String) {
        var charText = charText
        charText = charText.toLowerCase(Locale.getDefault())
        MenuListDatas.clear()
        if (charText.length == 0) {
            MenuListDatas.addAll(list2)
        } else {
            for (i in list2.indices) {
                if (list2[i].orgName.toLowerCase(Locale.getDefault()).contains(charText)) {
                    MenuListDatas.add(list2[i])
                }
            }
        }
        notifyDataSetChanged()
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txt_orgname: TextView
        val txt_pan: TextView
        val txt_directorname: TextView
        val txt_countryname: TextView
        private val layoutMenu: LinearLayout
        val btnDelete: TextView
        val btnEdit: TextView

        init {
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as LinearLayout
            txt_orgname = view.findViewById<View>(R.id.txt_orgname) as TextView
            txt_pan = view.findViewById<View>(R.id.txt_pan) as TextView
            txt_directorname = view.findViewById<View>(R.id.txt_directorname) as TextView
            txt_countryname = view.findViewById<View>(R.id.txt_countryname) as TextView
            btnDelete = view.findViewById<View>(R.id.btnDelete) as TextView
            btnEdit = view.findViewById<View>(R.id.btnEdit) as TextView
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
        list2 = ArrayList()
        list2.addAll(MenuListDatas)
    }
}