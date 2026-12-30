package com.aurionpro.gsg_ipms.adapter1

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.database.DatabaseHelper
import com.aurionpro.gsg_ipms.database.DatabaseHelper.Companion.getInstance
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.model.NotificationDto
import java.util.*

class NotificationAdapter(private val mContext: Context, subMenuDtos: List<NotificationDto>, categoryItemClickListener: CategoryItemClickListener) : RecyclerView.Adapter<NotificationAdapter.ViewHolder?>() {
    var TAG = "POApprovalTaskAdapter"
    private var MenuListDatas: List<NotificationDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    private val menuColor = intArrayOf(R.color.orange_dark, R.color.blue_dash, R.color.po_dash, R.color.redlight_bottom)
    var database: DatabaseHelper?
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.notification_list_item, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> $i")
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> $i")
        if (viewHolder != null) {
            viewHolder.txttitle.text = MenuListDatas[i].title + ""
            viewHolder.txtbody.text = MenuListDatas[i].message + ""
            viewHolder.txtdate.text = MenuListDatas[i].timestamp + ""
            if (MenuListDatas[i].status.equals("0", ignoreCase = true)) {
                viewHolder.imgMenu.setImageResource(R.drawable.ic_drafts_black_24dp)
            } else {
                viewHolder.imgMenu.setImageResource(R.drawable.ic_email_black_24dp)
            }
            viewHolder.layout_parent.setOnClickListener {
                database!!.updateNotificationFlag(MenuListDatas[i].nId.toLong())
                categoryItemClickListener.onCategoryClicked(MenuListDatas[i].purchaseOrderNo, MenuListDatas[i].notificationType)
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
        val txttitle: TextView
        val txtbody: TextView
        val txtdate: TextView
        val imgMenu: ImageView
        val layout_parent: LinearLayout

        init {
            layout_parent = view.findViewById<View>(R.id.layout_parent) as LinearLayout
            txttitle = view.findViewById<View>(R.id.txttitle) as TextView
            imgMenu = view.findViewById<View>(R.id.imgMenu) as ImageView
            txtbody = view.findViewById<View>(R.id.txtbody) as TextView
            txtdate = view.findViewById<View>(R.id.txtdate) as TextView
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
        database = getInstance(mContext)
    }
}