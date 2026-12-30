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
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.response.PendingPaymentReportResultDto
import com.aurionpro.gsg_ipms.utility.Utility
import java.util.*

class PendingPaymentReportAdapter(private val mContext: Context, subMenuDtos: MutableList<PendingPaymentReportResultDto>, categoryItemClickListener: CategoryItemClickListener) : RecyclerView.Adapter<PendingPaymentReportAdapter.ViewHolder?>() {
    var TAG = "POApprovalTaskAdapter"
    private var MenuListDatas: List<PendingPaymentReportResultDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.pending_payment_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> $i")
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> $i")
        if (viewHolder != null) {
           /* if (i % 2 == 0) {
                viewHolder.layout_parent.setBackgroundResource(R.color.colorsky_light)
            } else {
                viewHolder.layout_parent.setBackgroundResource(R.color.colorWhite)
            }*/
            viewHolder.txtpoNumber.text = MenuListDatas[i].poNumber + ""
            viewHolder.txtVenderName.text = MenuListDatas[i].partyName
            viewHolder.txtTotlaAmt.text = "\u20B9" + MenuListDatas[i].amount + ""
            viewHolder.txtscheduledate.text = Utility.longToString(MenuListDatas[i].scheduleDate)
            viewHolder.txtTotlaAmt.setOnClickListener {
                //	categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).getApprovalStatus()/*viewHolder.txtpo_no.getText().toString()*/,"");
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

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtVenderName: TextView
        val txtTotlaAmt: TextView
        val txtscheduledate: TextView
        val txtpoNumber: TextView
        val layout_parent: LinearLayout

        init {
            layout_parent = view.findViewById<View>(R.id.layout_parent) as LinearLayout
            txtVenderName = view.findViewById<View>(R.id.txtVenderName) as TextView
            txtscheduledate = view.findViewById<View>(R.id.txtscheduledate) as TextView
            txtTotlaAmt = view.findViewById<View>(R.id.txtTotlaAmt) as TextView
            txtpoNumber = view.findViewById<View>(R.id.txtpoNumber) as TextView
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
    }
}