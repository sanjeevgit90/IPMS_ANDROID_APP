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
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.model.assginmenu.AssignMenuRightDto
import java.util.*

class RoleListAdapter constructor(private val mContext: Context, subMenuDtos: MutableList<AssignMenuRightDto>, categoryItemClickListener: CategoryItemClickListener, chooseFrag: String) : RecyclerView.Adapter<RoleListAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: MutableList<AssignMenuRightDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    private val frag: String
    var list2: ArrayList<AssignMenuRightDto>
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.role_list_item, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    public override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            /*SpannableString content = new SpannableString(MenuListDatas.get(i).getSelectionvalue()+ "");
            content.setSpan(new UnderlineSpan(), 0, content.length(), 0);*/
            viewHolder.txtpo_no.setText(MenuListDatas.get(i).rolename)
            if (MenuListDatas.get(i).deleted) {
                viewHolder.btnlock.setEnabled(false)
                viewHolder.btnlock.setImageResource(R.drawable.ic_delete_black_24)
                viewHolder.btnlock.setBackgroundResource(R.drawable.button_color_gray_code)
                viewHolder.btnedit.setEnabled(false)
                viewHolder.btnedit.setImageResource(R.drawable.ic_edit_black_24dp)
                viewHolder.btnedit.setBackgroundResource(R.drawable.button_color_gray_code)
            } else {
                viewHolder.btnlock.setEnabled(true)
                viewHolder.btnlock.setImageResource(R.drawable.ic_delete_white_24)
                viewHolder.btnlock.setBackgroundResource(R.drawable.delete_btn_bg)
                viewHolder.btnedit.setEnabled(true)
                viewHolder.btnedit.setImageResource(R.drawable.ic_edit_white_24dp)
                viewHolder.btnedit.setBackgroundResource(R.drawable.edit_btn_bg)
            }
            viewHolder.btnedit.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(v: View) {
                    Constant.isRoleView = false
                    Constant.isRoleEdit = true
                    Constant.isRoleCreate = false
                    categoryItemClickListener.onItemAction(MenuListDatas.get(i))
                }
            })
            viewHolder.btnview.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(v: View) {
                    Constant.isRoleView = true
                    Constant.isRoleEdit = false
                    Constant.isRoleCreate = false
                    categoryItemClickListener.onItemAction(MenuListDatas.get(i))
                }
            })
            viewHolder.btnlock.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(v: View) {
                    categoryItemClickListener.onCategoryClicked(MenuListDatas.get(i).rolename, "")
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

    fun filter(charText: String) {
        var charText: String = charText
        charText = charText.toLowerCase(Locale.getDefault())
        MenuListDatas.clear()
        if (charText.length == 0) {
            MenuListDatas.addAll(list2)
        } else {
            for (i in list2.indices) {
                if (list2.get(i).rolename.toLowerCase(Locale.getDefault()).contains(charText)) {
                    MenuListDatas.add(list2.get(i))
                }
            }
        }
        notifyDataSetChanged()
    }

    inner class ViewHolder constructor(view: View) : RecyclerView.ViewHolder(view) {
        val txtpo_no: TextView
        val btnview: ImageView
        val btnedit: ImageView
        val btnlock: ImageView
        var layoutMenu: LinearLayout

        init {
            txtpo_no = view.findViewById<View>(R.id.txtpo_no) as TextView
            btnlock = view.findViewById<View>(R.id.btnlock) as ImageView
            btnedit = view.findViewById<View>(R.id.btnedit) as ImageView
            btnview = view.findViewById<View>(R.id.btnview) as ImageView
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as LinearLayout
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
        frag = chooseFrag
        list2 = ArrayList()
        list2.addAll(MenuListDatas)
    }
}