package com.aurionpro.gsg_ipms.adapter1

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.model.assets.AssetAuditResultDto
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import java.util.*

class AssetAuditListAdapter(subMenuDtos: List<AssetAuditResultDto>) : RecyclerView.Adapter<AssetAuditListAdapter.ViewHolder?>() {
    var TAG = "POApprovalTaskAdapter"
    private var MenuListDatas: List<AssetAuditResultDto> = ArrayList()
    //    private lateinit var categoryItemClickListener: CategoryItemClickListener
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.asset_audit_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> $i")
        return ViewHolder(view)
    }
    
    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> $i")
        if (viewHolder != null) {
            /*if(i%2 ==0){
				viewHolder.layout_parent.setBackgroundResource(R.color.colorsky_light);
			}
			else{
				viewHolder.layout_parent.setBackgroundResource(R.color.colorWhite);
			}*/
            viewHolder.txt_updateOn.text = longToString(MenuListDatas[i].createdDate)
            viewHolder.txt_updateby.text = MenuListDatas[i].updatedBy
            viewHolder.txt_operation.text = MenuListDatas[i].operation
            viewHolder.txt_asset_name.text = MenuListDatas[i].assetname
            viewHolder.txt_categoty.text = MenuListDatas[i].category
            viewHolder.txt_sub_categoty.text = MenuListDatas[i].subcategory
            viewHolder.txt_city.text = MenuListDatas[i].city
            viewHolder.txt_police_station.text = MenuListDatas[i].policestation
            viewHolder.txt_location.text = MenuListDatas[i].location
            viewHolder.txt_assetTag.text = MenuListDatas[i].assettag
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
        val txt_updateOn: TextView
        val txt_updateby: TextView
        val txt_operation: TextView
        val txt_asset_name: TextView
        val txt_categoty: TextView
        val txt_sub_categoty: TextView
        val txt_city: TextView
        val txt_police_station: TextView
        val txt_location: TextView
        val txt_assetTag: TextView
        private val layout_parent: LinearLayout
        
        init {
            layout_parent = view.findViewById<View>(R.id.layout_parent) as LinearLayout
            txt_updateOn = view.findViewById<View>(R.id.txt_updateOn) as TextView
            txt_updateby = view.findViewById<View>(R.id.txt_updateby) as TextView
            txt_operation = view.findViewById<View>(R.id.txt_operation) as TextView
            txt_asset_name = view.findViewById<View>(R.id.txt_asset_name) as TextView
            txt_categoty = view.findViewById<View>(R.id.txt_categoty) as TextView
            txt_sub_categoty = view.findViewById<View>(R.id.txt_sub_categoty) as TextView
            txt_city = view.findViewById<View>(R.id.txt_city) as TextView
            txt_police_station = view.findViewById<View>(R.id.txt_police_station) as TextView
            txt_location = view.findViewById<View>(R.id.txt_location) as TextView
            txt_assetTag = view.findViewById<View>(R.id.txt_assetTag) as TextView
        }
    }
    
    init {
        MenuListDatas = subMenuDtos
//        categoryItemClickListener = categoryItemClickListener
    }
}