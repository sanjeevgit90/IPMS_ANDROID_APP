package com.aurionpro.gsg_ipms.ui

import android.app.AlertDialog
import android.app.Dialog
import com.aurionpro.gsg_ipms.ui.CommonDialogFragment.CommonDialogListener
import android.os.Bundle
import android.content.DialogInterface
import androidx.fragment.app.DialogFragment
import com.aurionpro.gsg_ipms.ui.CommonDialogFragment

class CommonDialogFragment : DialogFragment() {
    interface CommonDialogListener {
        fun onDialogPositive1Click(dialog: DialogFragment?)
    }

    private var mTitle: String? = null
    private var mMessage: String? = null
    private var mActionbtn: String? = null
    private var mListener: CommonDialogListener? = null
    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        retainInstance = true
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(activity)
        builder.setMessage(mMessage)
                .setTitle(mTitle)
        builder.setPositiveButton(mActionbtn) { dialog, id ->
            if (mListener != null) {
                mListener!!.onDialogPositive1Click(this@CommonDialogFragment)
            }
        }
        return builder.create()
    }

    companion object {
        fun newInstance(title: String?, message: String?, actionbtn: String?, listener: CommonDialogListener?): CommonDialogFragment {
            val fragment = CommonDialogFragment()
            fragment.mTitle = title
            fragment.mMessage = message
            fragment.mActionbtn = actionbtn
            fragment.mListener = listener
            return fragment
        }
    }
}