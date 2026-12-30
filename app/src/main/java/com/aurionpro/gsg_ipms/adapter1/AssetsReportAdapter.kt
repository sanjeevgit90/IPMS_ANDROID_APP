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
import com.aurionpro.gsg_ipms.model.assets.AssetCountDto
import java.util.*

class AssetsReportAdapter(private val mContext: Context, subMenuDtos: List<AssetCountDto>, categoryItemClickListener: CategoryItemClickListener) : RecyclerView.Adapter<AssetsReportAdapter.ViewHolder?>() {
    var TAG = "POApprovalTaskAdapter"
    private var MenuListDatas: List<AssetCountDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.asset_report_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> $i")
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> $i")
        if (viewHolder != null) {
            /*if(i%2 ==0){
				viewHolder.layout_parent.setBackgroundResource(R.color.colorsky_light);
			}
			else{
				viewHolder.layout_parent.setBackgroundResource(R.color.colorWhite);
			}*/
            viewHolder.txtsearchcount.text = MenuListDatas[i].count.toString() + ""
            viewHolder.txtVenderName.text = MenuListDatas[i].parent
            if (MenuListDatas[i].child != null) {
                viewHolder.txtTotlaAmt.text = MenuListDatas[i].child.toString() + ""
            } else {
                viewHolder.txtTotlaAmt.text = ""
            }
            viewHolder.txtsearchcount.setOnClickListener {
                //	categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).getApprovalStatus()/*viewHolder.txtpo_no.getText().toString()*/,"");
            }
            /*viewHolder.btnApro_rej.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					categoryItemClickListener.onItemAction(MenuListDatas.get(i));
					}
			});*/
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
        val txtVenderName: TextView
        val txtsearchcount: TextView
        val txtTotlaAmt: TextView
        private val layout_parent: LinearLayout

        init {
            layout_parent = view.findViewById<View>(R.id.layout_parent) as LinearLayout
            txtVenderName = view.findViewById<View>(R.id.txtVenderName) as TextView
            txtsearchcount = view.findViewById<View>(R.id.txtsearchcount) as TextView
            txtTotlaAmt = view.findViewById<View>(R.id.txtTotlaAmt) as TextView
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
    }
}