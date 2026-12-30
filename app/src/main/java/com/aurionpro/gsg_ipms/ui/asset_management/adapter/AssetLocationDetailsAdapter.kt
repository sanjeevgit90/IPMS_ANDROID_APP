package com.aurionpro.gsg_ipms.ui.asset_management.adapter

import android.content.Context
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.model.assets.AssetLocationDetailsResultDto
import java.util.*

class AssetLocationDetailsAdapter(private val mContext: Context, subMenuDtos: List<AssetLocationDetailsResultDto>, categoryItemClickListener: ExtendedCategoryItemClickListener) : RecyclerView.Adapter<AssetLocationDetailsAdapter.ViewHolder?>() {
    var TAG = "POApprovalTaskAdapter"
    private var MenuListDatas: List<AssetLocationDetailsResultDto> = ArrayList()
    private val categoryItemClickListener: ExtendedCategoryItemClickListener
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.asset_location_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> $i")
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> $i")
        if (viewHolder != null) {
            val content = SpannableString(MenuListDatas[i].assetname + "")
            content.setSpan(UnderlineSpan(), 0, content.length, 0)
            viewHolder.txtassetname.text = content
            viewHolder.txt_unique_id.text = MenuListDatas[i].location
            viewHolder.txt_district.text = MenuListDatas[i].district
            viewHolder.txt_sub_categoty.text = MenuListDatas[i].subcategory
            viewHolder.txt_city.text = MenuListDatas[i].city
            viewHolder.layoutMenu.setOnClickListener { //	categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).getId()/*viewHolder.txtpo_no.getText().toString()*/,"");
                categoryItemClickListener.onCategoryClicked(MenuListDatas[i])
            }
            viewHolder.btnView.setOnClickListener { categoryItemClickListener.onCategoryClicked(MenuListDatas[i]) }
            viewHolder.btnEdit.setOnClickListener { categoryItemClickListener.onItemAction(MenuListDatas[i]) }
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

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtassetname: TextView
        val txt_unique_id: TextView
        val txt_district: TextView
        val txt_sub_categoty: TextView
        val txt_city //txtOrderDate,txt_department,txt_workflowtxt_project,;
                : TextView
        val layoutMenu: LinearLayout
        val btnView: TextView
        val btnEdit: TextView

        init {
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as LinearLayout
            txt_city = view.findViewById<View>(R.id.txt_city) as TextView
            txtassetname = view.findViewById<View>(R.id.txtassetname) as TextView
            txt_district = view.findViewById<View>(R.id.txt_district) as TextView
            txt_sub_categoty = view.findViewById<View>(R.id.txt_sub_categoty) as TextView
            txt_unique_id = view.findViewById<View>(R.id.txt_unique_id) as TextView
            btnView = view.findViewById<View>(R.id.btnView) as TextView
            btnEdit = view.findViewById<View>(R.id.btnEdit) as TextView
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
    }
}