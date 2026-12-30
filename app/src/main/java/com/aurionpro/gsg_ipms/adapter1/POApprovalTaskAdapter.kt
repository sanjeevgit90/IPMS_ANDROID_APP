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
import com.aurionpro.gsg_ipms.model.TaskMasterSearch1
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import java.math.BigDecimal
import java.text.NumberFormat
import java.util.*

class POApprovalTaskAdapter(private val mContext: Context, subMenuDtos: List<TaskMasterSearch1>, categoryItemClickListener: ExtendedCategoryItemClickListener) : RecyclerView.Adapter<POApprovalTaskAdapter.ViewHolder?>() {
    var TAG = "POApprovalTaskAdapter"
    private var MenuListDatas: List<TaskMasterSearch1> = ArrayList()
    private val categoryItemClickListener: ExtendedCategoryItemClickListener
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.taskmaster_search_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> $i")
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> $i")
        if (viewHolder != null) {
            val content = SpannableString(MenuListDatas[i].purchaseOrderNo + "")
            content.setSpan(UnderlineSpan(), 0, content.length, 0)
            val content1 = SpannableString("View Annex/Attachment")
            content1.setSpan(UnderlineSpan(), 0, content1.length, 0)
            viewHolder.txtpo_no.text = content
            viewHolder.txt_org.text = MenuListDatas[i].orgName
            viewHolder.txtapproval_level.text = MenuListDatas[i].stageName + ""
            // viewHolder.txtpo_status.setText(MenuListDatas.get(i).getApprovalStatus());
            viewHolder.txttask_status.text = MenuListDatas[i].approvalStatus
            viewHolder.txtworkflowtype.text = MenuListDatas[i].workflowName + ""
            //  viewHolder.txt_grandTotal.setText(String.format("%.2f", MenuListDatas.get(i).getGrandTotal())+"");
            viewHolder.txt_projectname.text = MenuListDatas[i].projectName
            viewHolder.txt_Last_date_approval.text = longToString(MenuListDatas[i].createdDate)
            viewHolder.txt_Last_approver_name.text = MenuListDatas[i].actionedBy
            viewHolder.txt_currency.text = MenuListDatas[i].currency
            viewHolder.txt_Party_Name.text = MenuListDatas[i].partyName
            viewHolder.txt_podate.text = longToString(MenuListDatas[i].orderDate)
            if (MenuListDatas[i].currency.equals("INR", ignoreCase = true)) {
                //  viewHolder.txt_grandTotal.setText("₹ "+NumberFormat.getNumberInstance(Locale.getDefault()).format(new BigDecimal(String.format("%.2f", MenuListDatas.get(i).getGrandTotal())+"")));
                viewHolder.txt_grandTotal.text = "₹ " + NumberFormat.getNumberInstance(Locale.getDefault()).format(BigDecimal(String.format("%.2f", MenuListDatas[i].grandTotal)))
            } else if (MenuListDatas[i].currency.equals("USD", ignoreCase = true)) {
                //viewHolder.txt_grandTotal.setText("$ "+NumberFormat.getNumberInstance(Locale.getDefault()).format(new BigDecimal(String.format("%.2f", MenuListDatas.get(i).getGrandTotal())+"")));
                viewHolder.txt_grandTotal.text = "$ " + NumberFormat.getNumberInstance(Locale.getDefault()).format(BigDecimal(String.format("%.2f", MenuListDatas[i].grandTotal)))
            } else if (MenuListDatas[i].currency.equals("EUR", ignoreCase = true)) {
                // viewHolder.txt_grandTotal.setText("€ "+NumberFormat.getNumberInstance(Locale.getDefault()).format(new BigDecimal(String.format("%.2f", MenuListDatas.get(i).getGrandTotal())+"")));
                viewHolder.txt_grandTotal.text = "€ " + NumberFormat.getNumberInstance(Locale.getDefault()).format(BigDecimal(String.format("%.2f", MenuListDatas[i].grandTotal)))
            } else {
                //  viewHolder.txt_grandTotal.setText(NumberFormat.getNumberInstance(Locale.getDefault()).format(new BigDecimal(String.format("%.2f", MenuListDatas.get(i).getGrandTotal())+"")));
                if (MenuListDatas[i].currencySymbol != null) {
                    viewHolder.txt_grandTotal.text = MenuListDatas[i].currencySymbol + " " + NumberFormat.getNumberInstance(Locale.getDefault()).format(BigDecimal(String.format("%.2f", MenuListDatas[i].grandTotal)))
                } else {
                    viewHolder.txt_grandTotal.text = NumberFormat.getNumberInstance(Locale.getDefault()).format(BigDecimal(String.format("%.2f", MenuListDatas[i].grandTotal)))
                }
            }


            // viewHolder.btnannex_attachment.setText(content1);
            try {
                //comment for temporarly
                if (MenuListDatas[i].taskCount > 1) {
                    viewHolder.txttype.text = "REPEAT"
                    viewHolder.txttype.setTextColor(mContext.resources.getColor(R.color.Repeat_Text_color))
                } else {
                    viewHolder.txttype.text = "NEW"
                    viewHolder.txttype.setTextColor(mContext.resources.getColor(R.color.NEW_text_color))
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            if (MenuListDatas[i].stageName != null) {
                if (MenuListDatas[i].stageName == "PO TEAM") {
                    viewHolder.btnApro_rej.visibility = View.GONE
                } else {
                    viewHolder.btnApro_rej.visibility = View.VISIBLE
                }
                if (MenuListDatas[i].poRcFlag != null) {
                    if (MenuListDatas[i].poRcFlag == "PO") {
                        viewHolder.txtPoRcFlag.text = "Purchase Order"
                        viewHolder.lbl_pono.text = mContext.getString(R.string.Purchase_Order_No)
                        viewHolder.lbl_po_created_date.text = "PO Order date"
                    } else if (MenuListDatas[i].poRcFlag == "AMENDED") {
                        viewHolder.txtPoRcFlag.text = "Amended"
                        // viewHolder.po_layout.setBackgroundResource(R.drawable.sh_r_gradiant_orange);
                    } else if (MenuListDatas[i].poRcFlag == "RC") {
                        viewHolder.txtPoRcFlag.text = "Rate Contract"
                        viewHolder.lbl_pono.text = mContext.getString(R.string.RateContractNo)
                        viewHolder.lbl_po_created_date.text = "RC Order date"
                    }
                }
            }
            viewHolder.layoutMenu.setOnClickListener {
                Constant.clickevent = Constant.po_no_evnt
                categoryItemClickListener.onCategoryClicked(MenuListDatas[i])
            }
            /*viewHolder.btnannex_attachment.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Constant.clickevent =Constant.annexture_attachment_evnt;
                    categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).getPoId()+"",MenuListDatas.get(i).getPoRcFlag());
                }
            });*/viewHolder.btnApro_rej.setOnClickListener { categoryItemClickListener.onItemAction(MenuListDatas[i]) }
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
        val txtpo_no: TextView

        /*txtpo_status,*/
        val txtapproval_level: TextView
        val txttask_status: TextView
        val txt_org: TextView
        val txtworkflowtype: TextView
        val txt_grandTotal: TextView
        val txt_projectname: TextView
        val   /*txtView,*/txtPoRcFlag: TextView
        val txttype: TextView
        val txt_Last_approver_name: TextView
        val txt_Last_date_approval: TextView
        val txt_Party_Name: TextView
        val txt_currency: TextView
        val txt_podate: TextView
        val lbl_po_created_date: TextView
        val lbl_pono: TextView
        val layoutMenu /*,po_layout*/: LinearLayout
        val btnApro_rej: TextView

        init {
            txtpo_no = view.findViewById<View>(R.id.txtpo_no) as TextView
            //txtpo_status = (TextView) view.findViewById(R.id.txtpo_status);
            txtapproval_level = view.findViewById<View>(R.id.txtapproval_level) as TextView
            txttask_status = view.findViewById<View>(R.id.txttask_status) as TextView
            txtworkflowtype = view.findViewById<View>(R.id.txtworkflowtype) as TextView
            txt_org = view.findViewById<View>(R.id.txt_org) as TextView
            txt_grandTotal = view.findViewById<View>(R.id.txt_grandTotal) as TextView
            txt_projectname = view.findViewById<View>(R.id.txt_projectname) as TextView
            // txtView = (TextView) view.findViewById(R.id.txtView);
            txtPoRcFlag = view.findViewById<View>(R.id.txtPoRcFlag) as TextView
            txttype = view.findViewById<View>(R.id.txttype) as TextView
            txt_Last_approver_name = view.findViewById<View>(R.id.txt_Last_approver_name) as TextView
            txt_Last_date_approval = view.findViewById<View>(R.id.txt_Last_date_approval) as TextView
            txt_Party_Name = view.findViewById<View>(R.id.txt_Party_Name) as TextView
            txt_currency = view.findViewById<View>(R.id.txt_currency) as TextView
            txt_podate = view.findViewById<View>(R.id.txt_podate) as TextView
            lbl_po_created_date = view.findViewById<View>(R.id.lbl_po_created_date) as TextView
            lbl_pono = view.findViewById<View>(R.id.lbl_pono) as TextView
            btnApro_rej = view.findViewById<View>(R.id.btnApro_rej) as TextView
            //btnannex_attachment = (TextView) view.findViewById(R.id.btnannex_attachment);
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as LinearLayout
            // po_layout =(LinearLayout)view.findViewById(R.id.po_layout);
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
    }
}