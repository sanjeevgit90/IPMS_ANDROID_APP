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
import com.aurionpro.gsg_ipms.model.assets.AssetLocationDetailsResultDto
import java.util.*

class AssetByLocationAdapter(private val mContext: Context, subMenuDtos: List<AssetLocationDetailsResultDto>, categoryItemClickListener: CategoryItemClickListener) : RecyclerView.Adapter<AssetByLocationAdapter.ViewHolder?>() {
    var TAG = "POApprovalTaskAdapter"
    private var MenuListDatas: List<AssetLocationDetailsResultDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.asset_by_location_item_list, viewGroup,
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
            val content = SpannableString(MenuListDatas[i].assetname + "")
            content.setSpan(UnderlineSpan(), 0, content.length, 0)
            viewHolder.txtassetsName.text = content
            viewHolder.txtCategoty.text = MenuListDatas[i].category
            viewHolder.txtSub_categoty.text = MenuListDatas[i].subcategory + ""
            viewHolder.txtassetsName.setOnClickListener { categoryItemClickListener.onCategoryClicked(MenuListDatas[i].entityId.toString() + "", "") }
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
        val txtSub_categoty: TextView
        val txtCategoty: TextView
        val txtassetsName: TextView
        private val layout_parent: LinearLayout

        init {
            layout_parent = view.findViewById<View>(R.id.layout_parent) as LinearLayout
            txtSub_categoty = view.findViewById<View>(R.id.txtSub_categoty) as TextView
            txtCategoty = view.findViewById<View>(R.id.txtCategoty) as TextView
            txtassetsName = view.findViewById<View>(R.id.txtassetsName) as TextView
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
    }
}