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
import com.aurionpro.gsg_ipms.model.ticket.TicketTaskByIdDto
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import java.util.*

class TicketNoHistoryAdapter constructor(private val mContext: Context, subMenuDtos: List<TicketTaskByIdDto>, categoryItemClickListener: CategoryItemClickListener /*, String chooseFrag*/) : RecyclerView.Adapter<TicketNoHistoryAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: List<TicketTaskByIdDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    private val frag: String? = null
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ticket_no_history_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    public override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            if (viewHolder != null) {
                /*if (i % 2 == 0) {
                    viewHolder.layout_parent.setBackgroundResource(R.color.colorsky_light);
                } else {
                    viewHolder.layout_parent.setBackgroundResource(R.color.tertiary_color);
                }*/
                //SpannableString content = new SpannableString(MenuListDatas.get(i).getAssetName()+"");
                //content.setSpan(new UnderlineSpan(), 0, content.length(), 0);
                if (MenuListDatas.get(i).updatedBy == null) {
                    viewHolder.txt_approve_reject_By.setText("")
                } else {
                    var getname: String = ""
                    try {
                        getname = MenuListDatas.get(i).updatedBy
                        getname = getname.split("@").toTypedArray().get(0).replace(".", " ")
                    } catch (e: NullPointerException) {
                        e.message
                    }
                    viewHolder.txt_approve_reject_By.setText(getname)
                }
                viewHolder.txt_approval_level.setText(MenuListDatas.get(i).stageName)
                viewHolder.txt_create_date.setText(longToString(MenuListDatas.get(i).createdDate))

                // viewHolder.txt_approval_reject_on.setText(Utility.longToString(MenuListDatas.get(i).getUpdatedDate()));
                viewHolder.txt_approval_reject_on.setText(MenuListDatas.get(i).assignToUser)
                viewHolder.txt_status.setText(MenuListDatas.get(i).approvalStatus)
                viewHolder.txt_remarks.setText(MenuListDatas.get(i).remark)
            }

            /* SpannableString content = new SpannableString(MenuListDatas.get(i).getTicketNo() + "");
            content.setSpan(new UnderlineSpan(), 0, content.length(), 0);
            viewHolder.txtpo_no.setText(content);

            // viewHolder.txtTicketTitle.setText(MenuListDatas.get(i).ti());
            viewHolder.txt_assign_to.setText(MenuListDatas.get(i).getAssignToRole());
            //viewHolder.txt_ticket_type.setText(MenuListDatas.get(i).());
            viewHolder.txt_status.setText(MenuListDatas.get(i).getApprovalStatus());
           // viewHolder.txt_priority.setText(MenuListDatas.get(i).p());
            viewHolder.txt_remark.setText(MenuListDatas.get(i).getRemark()+"");
            viewHolder.txt_action_by.setText(MenuListDatas.get(i).getUpdatedBy()+"");
            viewHolder.txt_create_date.setText(Utility.longToString(MenuListDatas.get(i).getCreatedDate()));

            viewHolder.txtpo_no.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                 //   categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).getTicketId(), "");
                                    }
            });
            viewHolder.btnAction.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                 //   categoryItemClickListener.onItemAction(MenuListDatas.get(i));
                }
            });*/
            /* SpannableString content = new SpannableString(MenuListDatas.get(i).getTicketNo() + "");
            content.setSpan(new UnderlineSpan(), 0, content.length(), 0);
            viewHolder.txtpo_no.setText(content);

            // viewHolder.txtTicketTitle.setText(MenuListDatas.get(i).ti());
            viewHolder.txt_assign_to.setText(MenuListDatas.get(i).getAssignToRole());
            //viewHolder.txt_ticket_type.setText(MenuListDatas.get(i).());
            viewHolder.txt_status.setText(MenuListDatas.get(i).getApprovalStatus());
           // viewHolder.txt_priority.setText(MenuListDatas.get(i).p());
            viewHolder.txt_remark.setText(MenuListDatas.get(i).getRemark()+"");
            viewHolder.txt_action_by.setText(MenuListDatas.get(i).getUpdatedBy()+"");
            viewHolder.txt_create_date.setText(Utility.longToString(MenuListDatas.get(i).getCreatedDate()));

            viewHolder.txtpo_no.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                 //   categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).getTicketId(), "");
                                    }
            });
            viewHolder.btnAction.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                 //   categoryItemClickListener.onItemAction(MenuListDatas.get(i));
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
        val txt_approval_level: TextView
        val txt_create_date: TextView
        val txt_approve_reject_By: TextView
        val txt_approval_reject_on: TextView
        val txt_status: TextView
        val txt_remarks: TextView
        private val layout_parent: LinearLayout

        init {
            layout_parent = view.findViewById<View>(R.id.layout_parent) as LinearLayout
            txt_approval_level = view.findViewById<View>(R.id.txt_approval_level) as TextView
            txt_create_date = view.findViewById<View>(R.id.txt_create_date) as TextView
            txt_approve_reject_By = view.findViewById<View>(R.id.txt_approve_reject_By) as TextView
            txt_approval_reject_on = view.findViewById<View>(R.id.txt_approval_reject_on) as TextView
            txt_status = view.findViewById<View>(R.id.txt_status) as TextView
            txt_remarks = view.findViewById<View>(R.id.txt_remarks) as TextView
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
        // this.frag = chooseFrag;
    }
}