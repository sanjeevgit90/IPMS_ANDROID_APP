package com.aurionpro.gsg_ipms.ui.manage_user.adapter

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.ItemClickListener
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.util.FontSelection
import com.aurionpro.gsg_ipms.utility.Utility
import java.util.*

class SearchEmpAdapter(private val mContext: Context, travellerDetailsResultDtos: List<GetProfileResponse>, categoryItemClickListener: ItemClickListener) : RecyclerView.Adapter<SearchEmpAdapter.ViewHolder?>() {
    var TAG = "POApprovalTaskAdapter"
    private var userListArr: List<GetProfileResponse> = ArrayList()
    private val itemClickListener: ItemClickListener
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.search_emp_item, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> $i")
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> $i")
        if (viewHolder != null) {
            val fullname = userListArr[i].firstName + " " + userListArr[i].lastName
            val designation = if (userListArr[i].designation == null) "" else userListArr[i].designation
            val email = if (userListArr[i].emailId == null) "" else userListArr[i].emailId
            val mobile = if (userListArr[i].mobileNumber == null) "" else userListArr[i].mobileNumber
            val empcode = if (userListArr[i].employeeCode == null) "" else userListArr[i].employeeCode
            val doj = if (userListArr[i].doj == null) "" else Utility.longToString(userListArr[i].doj)
            val address = if (userListArr[i].address == null) "" else userListArr[i].address
            viewHolder.txt_username.text = fullname
            viewHolder.txt_designation.text = designation
            viewHolder.txt_email.text = email
            viewHolder.txt_mobile.text = mobile
            viewHolder.txt_empcode.text = empcode
            viewHolder.txt_doj.text = doj
            viewHolder.txt_address.text = address
            if (userListArr[i].deleted != null && userListArr[i].deleted == true) {
                viewHolder.txt_Delete.isEnabled = false
                viewHolder.txt_Edit.isEnabled = false
                viewHolder.txt_Lock.isEnabled = false
                viewHolder.txt_Delete.setBackgroundResource(R.color.colorgraysky)
                viewHolder.txt_Edit.setBackgroundResource(R.color.colorgraysky)
                viewHolder.txt_Lock.setBackgroundResource(R.color.colorgraysky)
            } else {
                viewHolder.txt_Delete.isEnabled = true
                viewHolder.txt_Edit.isEnabled = true
                viewHolder.txt_Lock.isEnabled = true
                viewHolder.txt_Delete.setBackgroundResource(R.drawable.sh_r_white1)
                viewHolder.txt_Edit.setBackgroundResource(R.color.colorPrimary)
                viewHolder.txt_Lock.setBackgroundResource(R.color.colorPrimary)
            }
            viewHolder.txt_Edit.setOnClickListener {
                Constant.isEdit = true
                Constant.isView = false
                Constant.isLock = false
                Constant.isDelete = false
                itemClickListener.itemClicked(userListArr[i])
            }
            viewHolder.txt_view.setOnClickListener {
                Constant.isEdit = false
                Constant.isView = true
                Constant.isLock = false
                Constant.isDelete = false
                itemClickListener.itemClicked(userListArr[i])
            }
            viewHolder.txt_Delete.setOnClickListener {
                Constant.isEdit = false
                Constant.isView = false
                Constant.isLock = false
                Constant.isDelete = true
                itemClickListener.itemClicked(userListArr[i])
            }
            viewHolder.txt_Lock.setOnClickListener {
                Constant.isEdit = false
                Constant.isView = false
                Constant.isLock = true
                Constant.isDelete = false
                itemClickListener.itemClicked(userListArr[i])
            }
            if (userListArr[i].confirmed != null) {
                if (userListArr[i].isBlocked) {
                    viewHolder.txt_Lock.text = "Unlock"
                } else {
                    viewHolder.txt_Lock.text = "Lock"
                }
            }
        }
    }

    override fun getItemCount(): Int {
        Log.d(TAG, "BusinessAdapter -> getItemCount() " + userListArr.size)
        return if (userListArr.size > 0) {
            userListArr.size
        } else {
            0
        }
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val layoutMenu: CardView
        private val lbl_username: TextView
        private val lbl_designation: TextView
        private val lbl_email: TextView
        private val lbl_mobile: TextView
        private val lbl_address: TextView
        private val lbl_empcode: TextView
        private val lbl_doj: TextView
        val txt_username: TextView
        val txt_designation: TextView
        val txt_email: TextView
        val txt_mobile: TextView
        val txt_address: TextView
        val txt_empcode: TextView
        val txt_doj: TextView
        val txt_view: TextView
        val txt_Edit: TextView
        val txt_Lock: TextView
        val txt_Delete: TextView

        init {
            layoutMenu = view.findViewById<View>(R.id.layoutMenu) as CardView
            lbl_username = view.findViewById<View>(R.id.lbl_username) as TextView
            lbl_email = view.findViewById<View>(R.id.lbl_email) as TextView
            lbl_doj = view.findViewById<View>(R.id.lbl_doj) as TextView
            lbl_designation = view.findViewById<View>(R.id.lbl_designation) as TextView
            lbl_mobile = view.findViewById<View>(R.id.lbl_mobile) as TextView
            lbl_empcode = view.findViewById<View>(R.id.lbl_empcode) as TextView
            lbl_address = view.findViewById<View>(R.id.lbl_address) as TextView
            txt_view = view.findViewById<View>(R.id.txt_view) as TextView
            txt_Edit = view.findViewById<View>(R.id.txt_Edit) as TextView
            txt_Lock = view.findViewById<View>(R.id.txt_Lock) as TextView
            txt_Delete = view.findViewById<View>(R.id.txt_Delete) as TextView
            txt_username = view.findViewById<View>(R.id.txt_username) as TextView
            txt_email = view.findViewById<View>(R.id.txt_email) as TextView
            txt_empcode = view.findViewById<View>(R.id.txt_empcode) as TextView
            txt_designation = view.findViewById<View>(R.id.txt_designation) as TextView
            txt_mobile = view.findViewById<View>(R.id.txt_mobile) as TextView
            txt_doj = view.findViewById<View>(R.id.txt_doj) as TextView
            txt_address = view.findViewById<View>(R.id.txt_address) as TextView
            Utility.setTypeFace(mContext, FontSelection.openSans_Bold, txt_username)
            Utility.setTypeFace(mContext, FontSelection.openSans_Bold, txt_designation)
            Utility.setTypeFace(mContext, FontSelection.openSans_Bold, txt_email)
            Utility.setTypeFace(mContext, FontSelection.openSans_Bold, txt_mobile)
            Utility.setTypeFace(mContext, FontSelection.openSans_Bold, txt_empcode)
            Utility.setTypeFace(mContext, FontSelection.openSans_Bold, txt_doj)
            Utility.setTypeFace(mContext, FontSelection.openSans_Bold, txt_address)
            Utility.setTypeFace(mContext, FontSelection.openSans_Light, lbl_username)
            Utility.setTypeFace(mContext, FontSelection.openSans_Light, lbl_designation)
            Utility.setTypeFace(mContext, FontSelection.openSans_Light, lbl_email)
            Utility.setTypeFace(mContext, FontSelection.openSans_Light, lbl_mobile)
            Utility.setTypeFace(mContext, FontSelection.openSans_Light, lbl_empcode)
            Utility.setTypeFace(mContext, FontSelection.openSans_Light, lbl_doj)
            Utility.setTypeFace(mContext, FontSelection.openSans_Light, lbl_address)
        }
    }

    init {
        userListArr = travellerDetailsResultDtos
        itemClickListener = categoryItemClickListener
    }
}