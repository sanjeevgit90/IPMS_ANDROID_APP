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
import com.aurionpro.gsg_ipms.model.ticket.TicketMISResultDto
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import java.util.*

class TicketMISAdapter constructor(private val mContext: Context, subMenuDtos: List<TicketMISResultDto>, categoryItemClickListener: CategoryItemClickListener, chooseFrag: String) : RecyclerView.Adapter<TicketMISAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: List<TicketMISResultDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    private val frag: String
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ticket_mis_serach_item_list, viewGroup,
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
            // viewHolder.txt_priority.setText(MenuListDatas.get(i).getPriority());
            viewHolder.txt_ticket_owner.setText(MenuListDatas.get(i).ticketOwner.toString() + "")
            viewHolder.txt_assign_to.setText(MenuListDatas.get(i).assignName + "")
            //viewHolder.txt_create_date.setText(Utility.longToString(MenuListDatas.get(i).getCreatedDate()));
            viewHolder.txt_USID.setText(MenuListDatas.get(i).location)
            // viewHolder.txt_district.setText(MenuListDatas.get(i).getDistrict());
            //  viewHolder.txt_Category.setText(MenuListDatas.get(i).getTicketCategory());
            // viewHolder.txt_subcategory.setText(MenuListDatas.get(i).getTicketSubcategory());
            // viewHolder.txt_Problem_Identified_Category.setText(MenuListDatas.get(i).getOtherproblemdescription());
            viewHolder.txt_TicketResolutionDate.setText(longToString(MenuListDatas.get(i).resolutionDate))
            // viewHolder.txt_TicketClosedDateTime.setText(Utility.longToString(MenuListDatas.get(i).getTicketClosedTime()));
            viewHolder.txt_TotalTicketCloserTime.setText(MenuListDatas.get(i).totalCloserTime)
            viewHolder.txt_closeBy.setText(MenuListDatas.get(i).updatedBy)
            /*    if (frag.equals(Constant.F_TAG_TICKET_DETAILS)) {
                viewHolder.layout_action.setVisibility(View.GONE);
                }
               else if (frag.equals(Constant.F_TAG_TICKET_PENDING)) {

                viewHolder.layout_action.setVisibility(View.VISIBLE);
            }*/viewHolder.layoutMenu.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(view: View) {
                    categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).entityId.toString(), "")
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
        val txtTicketTitle: TextView
        val txt_asset_name: TextView
        val txt_ticket_type: TextView
        val txt_status: TextView

        /*txt_priority,*/
        val txt_ticket_owner: TextView
        val txt_assign_to /*, txt_create_date,*/ /* btnAction*/: TextView
        val txt_USID: TextView

        /*txt_district,txt_Category,txt_subcategory,*/ /*txt_Problem_Identified_Category,*/
        val txt_TicketResolutionDate: TextView

        /*txt_TicketClosedDateTime,*/
        val txt_TotalTicketCloserTime: TextView
        val txt_closeBy: TextView
        var layoutMenu: LinearLayout

        init {
            txtpo_no = view.findViewById<View>(R.id.txtpo_no) as TextView
            txtTicketTitle = view.findViewById<View>(R.id.txtTicketTitle) as TextView
            txt_asset_name = view.findViewById<View>(R.id.txt_asset_name) as TextView
            txt_ticket_type = view.findViewById<View>(R.id.txt_ticket_type) as TextView
            txt_status = view.findViewById<View>(R.id.txt_status) as TextView
            //txt_priority = (TextView) view.findViewById(R.id.txt_priority);
            txt_ticket_owner = view.findViewById<View>(R.id.txt_ticket_owner) as TextView
            txt_assign_to = view.findViewById<View>(R.id.txt_assign_to) as TextView
            // txt_create_date = (TextView) view.findViewById(R.id.txt_create_date);
            txt_USID = view.findViewById<View>(R.id.txt_USID) as TextView
            //  txt_district = (TextView) view.findViewById(R.id.txt_district);
            // txt_Category = (TextView) view.findViewById(R.id.txt_Category);
            //txt_subcategory = (TextView) view.findViewById(R.id.txt_subcategory);
            txt_closeBy = view.findViewById<View>(R.id.txt_closeBy) as TextView

            // txt_Problem_Identified_Category = (TextView) view.findViewById(R.id.txt_Problem_Identified_Category);
            txt_TicketResolutionDate = view.findViewById<View>(R.id.txt_TicketResolutionDate) as TextView
            // txt_TicketClosedDateTime = (TextView) view.findViewById(R.id.txt_TicketClosedDateTime);
            txt_TotalTicketCloserTime = view.findViewById<View>(R.id.txt_TotalTicketCloserTime) as TextView

            // btnAction = (TextView) view.findViewById(R.id.btnAction);
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as LinearLayout
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
        frag = chooseFrag
    }
}