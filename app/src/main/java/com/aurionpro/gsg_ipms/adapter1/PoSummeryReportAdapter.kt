package com.aurionpro.gsg_ipms.adapter1

import android.content.Context
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOListdto
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import java.util.*

class PoSummeryReportAdapter constructor(categoryItemClickListener: CategoryItemClickListener) : RecyclerView.Adapter<PoSummeryReportAdapter.ViewHolder>() {
    //private var MenuListDatas: List<SearchPOListdto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener = categoryItemClickListener
    
    private val differCallback = object : DiffUtil.ItemCallback<SearchPOListdto>() {
        override fun areItemsTheSame(oldItem: SearchPOListdto, newItem: SearchPOListdto): Boolean {
            return oldItem.createdDate == newItem.createdDate
        }
        
        override fun areContentsTheSame(oldItem: SearchPOListdto, newItem: SearchPOListdto): Boolean {
            return oldItem == newItem
        }
    }
    
    val differ = AsyncListDiffer(this, differCallback)
    
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.po_summery_report_item_list, viewGroup,
                false)
        Log.d("TAG", "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }
    
    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d("TAG", "onBindViewHolder -> " + i)
//        if (viewHolder != null) {
        val listData = differ.currentList[i]
        
        val content: SpannableString = SpannableString(listData.purchaseOrderNo + "")
        content.setSpan(UnderlineSpan(), 0, content.length, 0)
        viewHolder.txtpo_no.setText(content)
        viewHolder.txtCreateDate.setText(longToString(listData.createdDate))
        viewHolder.txt_supp_name.setText(listData.suppName)
        viewHolder.txt_purchase_name.setText(listData.buyName)
        viewHolder.txt_status.setText(listData.approvalStatus)
        if (listData.currencySymbol != null) {
            viewHolder.txt_total_val.setText(listData.currencySymbol + " " + listData.grandTotal + "")
        } else {
            viewHolder.txt_total_val.setText(listData.grandTotal.toString() + "")
        }
        viewHolder.txt_orderType.setText(listData.currency + "")
        viewHolder.txtpo_no.setOnClickListener(object : View.OnClickListener {
            public override fun onClick(view: View) {
                categoryItemClickListener.onCategoryClicked(listData.entityId.toString() + "", "")
            }
        })
//        }
    }
    
    override fun getItemCount(): Int {
        // Log.d(TAG, "BusinessAdapter -> getItemCount() " + MenuListDatas.size)
        return differ.currentList.size
    }
    
    inner class ViewHolder constructor(view: View) : RecyclerView.ViewHolder(view) {
        val txtpo_no: TextView
        val txt_status //txtOrderDate,txt_department,txt_workflowtxt_project,;
                : TextView
        val   /*btnApro_rej,*/ /*txtView,*/txtCreateDate: TextView
        val txt_supp_name: TextView
        val txt_purchase_name: TextView
        val txt_total_val: TextView
        val txt_orderType: TextView
        
        init {
            txtpo_no = view.findViewById<View>(R.id.txtpo_no) as TextView
            txtCreateDate = view.findViewById<View>(R.id.txtCreateDate) as TextView
            txt_supp_name = view.findViewById<View>(R.id.txt_supp_name) as TextView
            txt_total_val = view.findViewById<View>(R.id.txt_total_val) as TextView
            txt_status = view.findViewById<View>(R.id.txt_status) as TextView
            txt_purchase_name = view.findViewById<View>(R.id.txt_purchase_name) as TextView
            txt_orderType = view.findViewById<View>(R.id.txt_orderType) as TextView
            
            //txtView = (TextView) view.findViewById(R.id.txtView);
            //btnApro_rej = (TextView) view.findViewById(R.id.btnApro_rej);
        }
    }
    
    init {
//        MenuListDatas = subMenuDtos
    }
}