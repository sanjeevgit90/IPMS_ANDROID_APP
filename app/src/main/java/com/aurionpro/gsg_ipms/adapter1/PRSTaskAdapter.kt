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
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.model.prs.PRSTaskResultDto
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import java.util.*

class PRSTaskAdapter constructor(private val mContext: Context, subMenuDtos: List<PRSTaskResultDto>, categoryItemClickListener: ExtendedCategoryItemClickListener, chooseFrag: String) : RecyclerView.Adapter<PRSTaskAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: List<PRSTaskResultDto> = ArrayList()
    private val categoryItemClickListener: ExtendedCategoryItemClickListener
    private val frag: String
    private var mLastClickTime: Long = System.currentTimeMillis()
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.prs_task_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    public override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            val content: SpannableString = SpannableString(MenuListDatas.get(i).prsNo + "")
            content.setSpan(UnderlineSpan(), 0, content.length, 0)
            if ((frag == "PRSTask")) {
                viewHolder.txtprsNo.setText(content)
            } else {
                viewHolder.txtprsNo.setText(MenuListDatas.get(i).prsNo)
            }
            viewHolder.txt_grandTotal.setText(String.format("%.2f", MenuListDatas.get(i).invoiceAmount) + "")
            viewHolder.txt_createdDate.setText(longToString(MenuListDatas.get(i).createdDate))
            viewHolder.txt_prsapprovalStatus.setText(MenuListDatas.get(i).approvalStatus)
            viewHolder.txt_projectname.setText(MenuListDatas.get(i).project)
            viewHolder.txt_status.setText(MenuListDatas.get(i).partyName)
            if ((frag == "PRSHistory")) {
                viewHolder.layout_action.setVisibility(View.GONE)
            } else if ((frag == "PRSTask")) {
                viewHolder.layout_action.setVisibility(View.VISIBLE)
            }
            if ((MenuListDatas.get(i).approvalStatus == "PO TEAM")) { // need to discuused
                viewHolder.btnApro_rej.setVisibility(View.GONE)
            } else {
                viewHolder.btnApro_rej.setVisibility(View.VISIBLE)
            }
            viewHolder.layoutMenu.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(view: View) {
                    if ((frag == "PRSTask")) {
                        val now: Long = System.currentTimeMillis()
                        if (now - mLastClickTime < CLICK_TIME_INTERVAL) {
                            return
                        }
                        mLastClickTime = now
                        categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i))
                    }
                }
            })
            viewHolder.btnApro_rej.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(v: View) {
                    val now: Long = System.currentTimeMillis()
                    if (now - mLastClickTime < CLICK_TIME_INTERVAL) {
                        return
                    }
                    mLastClickTime = now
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
        val txtprsNo: TextView
        val txt_projectname: TextView
        val txt_prsapprovalStatus: TextView
        val txt_status: TextView
        val btnApro_rej: TextView
        val txt_createdDate: TextView
        val txt_grandTotal /* txtTicketTitle, txt_asset_name, txt_ticket_type, txt_priority, txt_ticket_owner, txt_assign_to, txt_create_date, btnAction;*/: TextView
        var layout_action: LinearLayout
        var layoutMenu: LinearLayout

        init {
            txtprsNo = view.findViewById<View>(R.id.txtprsNo) as TextView
            txt_grandTotal = view.findViewById<View>(R.id.txt_grandTotal) as TextView
            txt_createdDate = view.findViewById<View>(R.id.txt_createdDate) as TextView
            txt_projectname = view.findViewById<View>(R.id.txt_projectname) as TextView
            txt_prsapprovalStatus = view.findViewById<View>(R.id.txt_prsapprovalStatus) as TextView
            txt_status = view.findViewById<View>(R.id.txt_status) as TextView
            layout_action = view.findViewById<View>(R.id.layout_action) as LinearLayout
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as LinearLayout


            //txtView = (TextView) view.findViewById(R.id.txtView);
            btnApro_rej = view.findViewById<View>(R.id.btnApro_rej) as TextView
        }
    }

    companion object {
        private val CLICK_TIME_INTERVAL: Long = 800
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
        frag = chooseFrag
    }
}