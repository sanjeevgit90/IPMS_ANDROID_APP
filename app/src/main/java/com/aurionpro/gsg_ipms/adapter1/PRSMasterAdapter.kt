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
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.model.prs.PRSSearchResultDto
import java.util.*

class PRSMasterAdapter constructor(private val mContext: Context, subMenuDtos: List<PRSSearchResultDto>, categoryItemClickListener: CategoryItemClickListener, chooseFrag: String) : RecyclerView.Adapter<PRSMasterAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: List<PRSSearchResultDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    private val frag: String
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.prs_master_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    public override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            val content: SpannableString = SpannableString(MenuListDatas.get(i).prsNo + "")
            content.setSpan(UnderlineSpan(), 0, content.length, 0)
            viewHolder.prsno.setText(content)
            viewHolder.txtpo_no.setText(MenuListDatas.get(i).purchaseOrderNo)
            viewHolder.txt_issue_cheque_to.setText(MenuListDatas.get(i).partyName)
            viewHolder.txt_Invoice_No.setText(MenuListDatas.get(i).invoiceNo)
            viewHolder.txt_Approval_Status.setText(MenuListDatas.get(i).approvalStatus)
            viewHolder.layoutMenu.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(view: View) {
                    categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).entityId.toString() + "", "")
                }
            })

            /*viewHolder.btnAction.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    categoryItemClickListener.onItemAction(MenuListDatas.get(i));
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
        val prsno: TextView
        val txt_issue_cheque_to: TextView
        val txt_Invoice_No: TextView
        val txt_Approval_Status: TextView
//        private val btnAction: TextView
//        var layout_action: LinearLayout
        var layoutMenu: LinearLayout

        init {
            txtpo_no = view.findViewById<View>(R.id.txtpo_no) as TextView
            prsno = view.findViewById<View>(R.id.prsno) as TextView
            txt_issue_cheque_to = view.findViewById<View>(R.id.txt_issue_cheque_to) as TextView
            txt_Invoice_No = view.findViewById<View>(R.id.txt_Invoice_No) as TextView
            txt_Approval_Status = view.findViewById<View>(R.id.txt_Approval_Status) as TextView
//            btnAction = view.findViewById<View>(R.id.btnAction) as TextView
//            layout_action = view.findViewById<View>(R.id.layout_action) as LinearLayout
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as LinearLayout
            //txtView = (TextView) view.findViewById(R.id.txtView);
            //btnApro_rej = (TextView) view.findViewById(R.id.btnApro_rej);
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
        frag = chooseFrag
    }
}