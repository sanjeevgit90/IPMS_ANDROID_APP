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
import com.aurionpro.gsg_ipms.model.viewpo.VenderComparisionResultDto
import java.util.*

class VenderComparisionListAdapter constructor(private val mContext: Context, subMenuDtos: List<VenderComparisionResultDto>) : RecyclerView.Adapter<VenderComparisionListAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: List<VenderComparisionResultDto> = ArrayList()
    private lateinit var categoryItemClickListener: CategoryItemClickListener
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.vender_comparision_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    public override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            if (i % 2 == 0) {
                viewHolder.layout_parent.setBackgroundResource(R.color.colorsky_light)
            } else {
                viewHolder.layout_parent.setBackgroundResource(R.color.colorWhite)
            }
            viewHolder.txt_customerName.setText(MenuListDatas.get(i).customerName)
            viewHolder.txt_amount.setText(MenuListDatas.get(i).amount.toString() + "")
            viewHolder.txt_paymentTerm.setText(MenuListDatas.get(i).paymentTerms)
            viewHolder.txt_quality.setText(MenuListDatas.get(i).quality)
            viewHolder.txt_deliveryTime.setText(MenuListDatas.get(i).deliveryTime)
            viewHolder.txt_remarks.setText(MenuListDatas.get(i).remarks)
        }
    }

    public override fun getItemCount(): Int {
        Log.d(TAG, "BusinessAdapter -> getItemCount() " + MenuListDatas.size)
        if (MenuListDatas.size > 0) {
            return MenuListDatas.size
        } else {
            return 0
        }
    }

    inner class ViewHolder constructor(view: View) : RecyclerView.ViewHolder(view) {
        val txt_customerName: TextView
        val txt_amount: TextView
        val txt_paymentTerm: TextView
        val txt_quality: TextView
        val txt_deliveryTime: TextView
        val txt_remarks: TextView
        val layout_parent: LinearLayout

        init {
            layout_parent = view.findViewById<View>(R.id.layout_parent) as LinearLayout
            txt_customerName = view.findViewById<View>(R.id.txt_customerName) as TextView
            txt_amount = view.findViewById<View>(R.id.txt_amount) as TextView
            txt_paymentTerm = view.findViewById<View>(R.id.txt_paymentTerm) as TextView
            txt_quality = view.findViewById<View>(R.id.txt_quality) as TextView
            txt_deliveryTime = view.findViewById<View>(R.id.txt_deliveryTime) as TextView
            txt_remarks = view.findViewById<View>(R.id.txt_remarks) as TextView
        }
    }

    init {
        MenuListDatas = subMenuDtos
        categoryItemClickListener = categoryItemClickListener
    }
}