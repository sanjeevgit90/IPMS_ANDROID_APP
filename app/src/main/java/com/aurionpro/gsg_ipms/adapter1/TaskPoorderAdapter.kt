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
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOListdto
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import java.util.*

class TaskPoorderAdapter constructor(private val mContext: Context, subMenuDtos: MutableList<SearchPOListdto>, categoryItemClickListener: ExtendedCategoryItemClickListener, chooseFrag: Int) : RecyclerView.Adapter<TaskPoorderAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: MutableList<SearchPOListdto> = ArrayList()
    private val categoryItemClickListener: ExtendedCategoryItemClickListener
    private var frag: Int = 0
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_po_order_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    public override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            val content: SpannableString = SpannableString(MenuListDatas.get(i).purchaseOrderNo + "")
            content.setSpan(UnderlineSpan(), 0, content.length, 0)
            val content1: SpannableString = SpannableString("View Annex/Attachment")
            content1.setSpan(UnderlineSpan(), 0, content1.length, 0)
            viewHolder.txtpo_no.setText(content)
            viewHolder.txt_department.setText(MenuListDatas.get(i).departmentName)
            viewHolder.txt_project.setText(MenuListDatas.get(i).accName)
            viewHolder.txt_status.setText(MenuListDatas.get(i).approvalStatus)
            viewHolder.txt_workflow.setText(MenuListDatas.get(i).workflowName)
            viewHolder.txt_orderType.setText(MenuListDatas.get(i).orderType)
            if (frag == 0) {
                viewHolder.txtOrderDate.setText(longToString(MenuListDatas.get(i).orderDate))
                viewHolder.lbl_order_date.setText("Order Date")
                viewHolder.lbl_workflow.setVisibility(View.VISIBLE)
                viewHolder.txt_workflow.setVisibility(View.VISIBLE)
            } else { //POAprovalStatusReportDetailsFragment
                viewHolder.txtOrderDate.setText(longToString(MenuListDatas.get(i).orderDate))
                viewHolder.lbl_order_date.setText("Create Date")
                viewHolder.lbl_workflow.setVisibility(View.GONE)
                viewHolder.txt_workflow.setVisibility(View.GONE)
            }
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
        val txt_workflow: TextView
        val   /*btnApro_rej,*/ /*txtView,*/lbl_order_date: TextView
        val lbl_workflow: TextView
        val txt_orderType /*,btnannex_attachment*/: TextView
        val layoutMenu: LinearLayout

        init {
            txtpo_no = view.findViewById<View>(R.id.txtpo_no) as TextView
            txt_orderType = view.findViewById<View>(R.id.txt_orderType) as TextView
            txtOrderDate = view.findViewById<View>(R.id.txtOrderDate) as TextView
            txt_department = view.findViewById<View>(R.id.txt_department) as TextView
            txt_project = view.findViewById<View>(R.id.txt_project) as TextView
            txt_status = view.findViewById<View>(R.id.txt_status) as TextView
            txt_workflow = view.findViewById<View>(R.id.txt_workflow) as TextView
            lbl_order_date = view.findViewById<View>(R.id.lbl_order_date) as TextView
            lbl_workflow = view.findViewById<View>(R.id.lbl_workflow) as TextView
            //btnannex_attachment = (TextView) view.findViewById(R.id.btnannex_attachment);
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as LinearLayout
            //btnApro_rej = (TextView) view.findViewById(R.id.btnApro_rej);
        }
    }

    init {
        // 1 POAprovalStatusReportDetailsFragment
        //0  PurchaseOrderFragment
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
        frag = chooseFrag
    }
}