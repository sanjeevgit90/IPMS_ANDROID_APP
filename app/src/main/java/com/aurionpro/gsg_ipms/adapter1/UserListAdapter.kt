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
import com.aurionpro.gsg_ipms.model.userprofile.UserListDto
import java.util.*

class UserListAdapter constructor(private val mContext: Context, subMenuDtos: List<UserListDto>, categoryItemClickListener: CategoryItemClickListener, chooseFrag: String) : RecyclerView.Adapter<UserListAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var MenuListDatas: List<UserListDto> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener
    private val frag: String
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.user_list_item, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    public override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            /*SpannableString content = new SpannableString(MenuListDatas.get(i).getSelectionvalue()+ "");
            content.setSpan(new UnderlineSpan(), 0, content.length(), 0);*/
            viewHolder.txtpo_no.setText(MenuListDatas.get(i).fullName)

            /*viewHolder.layoutMenu.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                categoryItemClickListener.onCategoryClicked(String.valueOf(MenuListDatas.get(i).getEntityId())*/
            /*String.valueOf(MenuListDatas.get(i).getTicketId())*/ /*, "");
                                    }
            });*/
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
        private val btnview: TextView
        private val btnedit: TextView
        private val btndeactivate: TextView
        var layoutMenu: LinearLayout

        init {
            txtpo_no = view.findViewById<View>(R.id.txtpo_no) as TextView
            btndeactivate = view.findViewById<View>(R.id.btndeactivate) as TextView
            btnedit = view.findViewById<View>(R.id.btnedit) as TextView
            btnview = view.findViewById<View>(R.id.btnview) as TextView
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as LinearLayout
        }
    }

    init {
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
        frag = chooseFrag
    }
}