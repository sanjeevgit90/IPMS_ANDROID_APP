package com.aurionpro.gsg_ipms.adapter1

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
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.model.rc.RCResultdto
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import java.util.*

class RateContractAdapter constructor(private val mContext: Context, subMenuDtos: List<RCResultdto>, categoryItemClickListener: ExtendedCategoryItemClickListener) : RecyclerView.Adapter<RateContractAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: List<RCResultdto> = ArrayList()
    private val categoryItemClickListener: ExtendedCategoryItemClickListener
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.rc_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    public override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            val content: SpannableString = SpannableString(MenuListDatas.get(i).rateContractNo + "")
            content.setSpan(UnderlineSpan(), 0, content.length, 0)
            val content1: SpannableString = SpannableString("View Annex/Attachment")
            content1.setSpan(UnderlineSpan(), 0, content1.length, 0)
            viewHolder.txtpo_no.setText(content)
            viewHolder.txtOrderDate.setText(longToString(MenuListDatas.get(i).contractDate))
            viewHolder.txt_department.setText(MenuListDatas.get(i).departmentName)
            viewHolder.txt_project.setText(MenuListDatas.get(i).accName)
            viewHolder.txt_status.setText(MenuListDatas.get(i).approvalStatus)
            viewHolder.txt_workflow.setText(MenuListDatas.get(i).workflowName)
            //viewHolder.btnannex_attachment.setText(content1);
            viewHolder.layoutMenu.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(view: View) {
                    Constant.clickevent = Constant.po_no_evnt
                    //categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).getId()/*viewHolder.txtpo_no.getText().toString()*/,"");
                    categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i) /*viewHolder.txtpo_no.getText().toString()*/)
                }
            })
            /*viewHolder.btnannex_attachment.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					Constant.clickevent =Constant.annexture_attachment_evnt;
					categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).getId(),"");
				}
			});*/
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
        val txtOrderDate: TextView
        val txt_department: TextView
        val txt_project: TextView
        val txt_status: TextView
        val txt_workflow /*,btnannex_attachment*/: TextView
        val layoutMenu: LinearLayout

        init {
            txtpo_no = view.findViewById<View>(R.id.txtpo_no) as TextView
            txtOrderDate = view.findViewById<View>(R.id.txtOrderDate) as TextView
            txt_department = view.findViewById<View>(R.id.txt_department) as TextView
            txt_project = view.findViewById<View>(R.id.txt_project) as TextView
            txt_status = view.findViewById<View>(R.id.txt_status) as TextView
            txt_workflow = view.findViewById<View>(R.id.txt_workflow) as TextView
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as LinearLayout
            //btnannex_attachment = (TextView) view.findViewById(R.id.btnannex_attachment);
            //btnApro_rej = (TextView) view.findViewById(R.id.btnApro_rej);
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
    }
}