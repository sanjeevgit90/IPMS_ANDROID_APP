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
import com.aurionpro.gsg_ipms.model.ticket.TicketSearchresultDto
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import java.util.*

class TicketAgingAdapter constructor(private val mContext: Context, subMenuDtos: List<TicketSearchresultDto>, categoryItemClickListener: CategoryItemClickListener, chooseFrag: String) : RecyclerView.Adapter<TicketAgingAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: List<TicketSearchresultDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    private val frag: String
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ticket_aging_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    public override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            val content: SpannableString = SpannableString(MenuListDatas.get(i).ticketNo + "")
            content.setSpan(UnderlineSpan(), 0, content.length, 0)
            viewHolder.txtpo_no.setText(content)
            viewHolder.txtTicketTitle.setText(MenuListDatas.get(i).ticketTitle)
            viewHolder.txt_asset_name.setText(MenuListDatas.get(i).assetName)
            viewHolder.txt_ticket_type.setText(MenuListDatas.get(i).ticketType)
            viewHolder.txt_status.setText(MenuListDatas.get(i).ticketStatus)
            viewHolder.txt_priority.setText(MenuListDatas.get(i).priority)
            viewHolder.txt_ticket_owner.setText(MenuListDatas.get(i).ticketOwnerName + "")
            viewHolder.txt_assign_to.setText(MenuListDatas.get(i).assignName + "")
            viewHolder.txt_create_date.setText(longToString(MenuListDatas.get(i).createdDate))
            //viewHolder.txt_escalatedOn.setText(MenuListDatas.get(i).getEscalatedOn()+"");
            if (MenuListDatas.get(i).vendorName.isNullOrEmpty()) {
                viewHolder.txt_venderName.setText("NA")
            } else {
                viewHolder.txt_venderName.setText(MenuListDatas.get(i).vendorName.toString())
            }
            viewHolder.txt_agingSince.setText(longToString(MenuListDatas.get(i).createdDate))
            /* if (frag.equals(Constant.F_TAG_TICKET_DETAILS)) {
                viewHolder.layout_action.setVisibility(View.GONE);
                }
            else if (frag.equals(Constant.F_TAG_TICKET_PENDING)) {
                viewHolder.layout_action.setVisibility(View.VISIBLE);
            }*/viewHolder.layoutMenu.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(view: View) {
                    categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).entityId.toString(), "")
                }
            })
            /*  viewHolder.btnAction.setOnClickListener(new View.OnClickListener() {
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
        val txtTicketTitle: TextView
        val txt_asset_name: TextView
        val txt_ticket_type: TextView
        val txt_status: TextView
        val txt_priority: TextView
        val txt_ticket_owner: TextView
        val txt_assign_to: TextView
        val txt_create_date: TextView

        //        private val btnAction: TextView
        val   /*txt_escalatedOn,*/txt_venderName: TextView
        val txt_agingSince: TextView
        var layoutMenu: LinearLayout

        init {
            txtpo_no = view.findViewById<View>(R.id.txtpo_no) as TextView
            txtTicketTitle = view.findViewById<View>(R.id.txtTicketTitle) as TextView
            txt_asset_name = view.findViewById<View>(R.id.txt_asset_name) as TextView
            txt_ticket_type = view.findViewById<View>(R.id.txt_ticket_type) as TextView
            txt_status = view.findViewById<View>(R.id.txt_status) as TextView
            txt_priority = view.findViewById<View>(R.id.txt_priority) as TextView
            txt_ticket_owner = view.findViewById<View>(R.id.txt_ticket_owner) as TextView
            txt_assign_to = view.findViewById<View>(R.id.txt_assign_to) as TextView
            txt_create_date = view.findViewById<View>(R.id.txt_create_date) as TextView
            // txt_escalatedOn = (TextView) view.findViewById(R.id.txt_escalatedOn);
            txt_venderName = view.findViewById<View>(R.id.txt_venderName) as TextView
            txt_agingSince = view.findViewById<View>(R.id.txt_agingSince) as TextView
//            btnAction = view.findViewById<View>(R.id.btnAction) as TextView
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