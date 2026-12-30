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
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.model.menu.MenuDto
import java.util.*

class MenuMasterAdapter(private val mContext: Context, subMenuDtos: List<MenuDto>, categoryItemClickListener: ExtendedCategoryItemClickListener) : RecyclerView.Adapter<MenuMasterAdapter.ViewHolder?>() {
    var TAG = "POApprovalTaskAdapter"
    private var MenuListDatas: List<MenuDto> = ArrayList()
    private val categoryItemClickListener: ExtendedCategoryItemClickListener
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.menu_master_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> $i")
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> $i")
        if (viewHolder != null) {
            viewHolder.txt_displayname.text = MenuListDatas[i].displayname
            viewHolder.txt_menuname.text = MenuListDatas[i].menuname
            viewHolder.txt_pageURL.text = MenuListDatas[i].urlpath
            viewHolder.txt_parentname.text = if (MenuListDatas[i].parent == null) "" else MenuListDatas[i].parent!!.displayname
            /*viewHolder.layoutMenu.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i));
				}
			});*/viewHolder.btnDelete.setOnClickListener { categoryItemClickListener.onCategoryClicked(MenuListDatas[i]) }
            if (!MenuListDatas[i].deleted) {
                viewHolder.btnEdit.isEnabled = true
                viewHolder.btnEdit.setBackgroundResource(R.drawable.button_color_code)
            } else {
                viewHolder.btnEdit.isEnabled = false
                viewHolder.btnEdit.setBackgroundResource(R.drawable.button_color_gray_code)
            }
            viewHolder.btnEdit.setOnClickListener {
                Constant.isMenuUpdate = true
                categoryItemClickListener.onItemAction(MenuListDatas[i])
            }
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
        val txt_displayname: TextView
        val txt_menuname: TextView
        val txt_pageURL: TextView
        val txt_parentname: TextView
        private val layoutMenu: LinearLayout
        val btnDelete: TextView
        val btnEdit: TextView

        init {
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as LinearLayout
            txt_displayname = view.findViewById<View>(R.id.txt_displayname) as TextView
            txt_menuname = view.findViewById<View>(R.id.txt_menuname) as TextView
            txt_pageURL = view.findViewById<View>(R.id.txt_pageURL) as TextView
            txt_parentname = view.findViewById<View>(R.id.txt_parentname) as TextView
            btnDelete = view.findViewById<View>(R.id.btnDelete) as TextView
            btnEdit = view.findViewById<View>(R.id.btnEdit) as TextView
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
    }
}