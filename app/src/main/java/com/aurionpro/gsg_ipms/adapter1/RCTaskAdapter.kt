package com.aurionpro.gsg_ipms.adapter1

import android.content.Context
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.model.rc_task.RCTaskResultDto
import java.util.*

class RCTaskAdapter constructor(private val mContext: Context, subMenuDtos: List<RCTaskResultDto>, categoryItemClickListener: CategoryItemClickListener) : RecyclerView.Adapter<RCTaskAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: List<RCTaskResultDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.rc_task_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    public override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            val content: SpannableString = SpannableString(MenuListDatas.get(i).rateContractNo + "")
            content.setSpan(UnderlineSpan(), 0, content.length, 0)
            viewHolder.txtpo_no.setText(content)
            //viewHolder.txt_remarks.setText(MenuListDatas.get(i).getRemark());
            viewHolder.txtapproval_level.setText(MenuListDatas.get(i).approvalLevel)
            viewHolder.txtpo_status.setText(MenuListDatas.get(i).approvalStatus)
            viewHolder.txttask_status.setText(MenuListDatas.get(i).taskStatus)
            if ((MenuListDatas.get(i).approvalLevel == "PO TEAM")) {
                viewHolder.btnApro_rej.setVisibility(View.GONE)
            } else {
                viewHolder.btnApro_rej.setVisibility(View.VISIBLE)
            }
            viewHolder.txtpo_no.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(view: View) {
                    categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).rcId /*viewHolder.txtpo_no.getText().toString()*/, "")
                }
            })
            viewHolder.btnApro_rej.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(v: View) {
                    categoryItemClickListener.onItemAction(MenuListDatas.get(i))
                }
            })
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
        val txtpo_no: TextView
        val txtpo_status: TextView
        val txtapproval_level: TextView
        val txttask_status: TextView
        private val txt_remarks: TextView
        val btnApro_rej /*,txtView*/: TextView

        init {
            txtpo_no = view.findViewById<View>(R.id.txtpo_no) as TextView
            txtpo_status = view.findViewById<View>(R.id.txtpo_status) as TextView
            txtapproval_level = view.findViewById<View>(R.id.txtapproval_level) as TextView
            txttask_status = view.findViewById<View>(R.id.txttask_status) as TextView
            txt_remarks = view.findViewById<View>(R.id.txt_remarks) as TextView
            //txtView = (TextView) view.findViewById(R.id.txtView);
            btnApro_rej = view.findViewById<View>(R.id.btnApro_rej) as TextView
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
    }
}