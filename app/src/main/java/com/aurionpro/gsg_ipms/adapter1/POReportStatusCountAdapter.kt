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
import com.aurionpro.gsg_ipms.model.report.PostatusReportCountResultDto
import java.util.*

class POReportStatusCountAdapter constructor(private val mContext: Context, subMenuDtos: List<PostatusReportCountResultDto>, categoryItemClickListener: CategoryItemClickListener) : RecyclerView.Adapter<POReportStatusCountAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: List<PostatusReportCountResultDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.po_sts_report_cont_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            /*if(i%2 ==0){
				viewHolder.layout_parent.setBackgroundResource(R.color.colorsky_light);
			}
			else{
				viewHolder.layout_parent.setBackgroundResource(R.color.colorWhite);
			}*/
            val content: SpannableString = SpannableString(MenuListDatas.get(i).approvalStatusCount.toString() + "")
            content.setSpan(UnderlineSpan(), 0, content.length, 0)
            viewHolder.txtsearchcount.setText(content)
            viewHolder.txtAppv_status.setText(MenuListDatas.get(i).approvalStatus)
            viewHolder.layout_parent.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(view: View) {
                    categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).approvalStatus /*viewHolder.txtpo_no.getText().toString()*/, "")
                }
            })
            /*viewHolder.btnApro_rej.setOnClickListener(new View.OnClickListener() {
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
        val txtAppv_status: TextView
        val txtsearchcount: TextView
        val layout_parent: LinearLayout

        init {
            layout_parent = view.findViewById<View>(R.id.layout_parent) as LinearLayout
            txtAppv_status = view.findViewById<View>(R.id.txtAppv_status) as TextView
            txtsearchcount = view.findViewById<View>(R.id.txtsearchcount) as TextView
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
    }
}