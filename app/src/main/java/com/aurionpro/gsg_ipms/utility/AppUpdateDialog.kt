package com.aurionpro.gsg_ipms.utility

import android.app.Dialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.view.Window
import android.widget.ImageView
import android.widget.TextView
import com.aurionpro.gsg_ipms.R

class AppUpdateDialog(var contxt: Context, var title: String?, var description: String?, private val isCancelable: Boolean) : Dialog(contxt) {
    private lateinit var tvTitle: TextView
    private lateinit var tvDescription: TextView
    private lateinit var tvUpdate: TextView
    lateinit var ivClose: ImageView
    override fun onCreate(savedInstanceState: Bundle) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        setContentView(R.layout.view_app_update)
        tvTitle = findViewById(R.id.tvTitle)
        tvDescription = findViewById(R.id.tvMessage)
        tvUpdate = findViewById(R.id.tvUpdateNow)
        ivClose = findViewById(R.id.ivClose)
        if (isCancelable) ivClose.setVisibility(View.VISIBLE) else ivClose.setVisibility(View.GONE)
        ivClose.setOnClickListener(View.OnClickListener { dismiss() })
        if (!TextUtils.isEmpty(title)) tvTitle.setText(title) else tvTitle.setVisibility(View.GONE)
        if (!TextUtils.isEmpty(description)) tvDescription.setText(String.format(description!!)) else tvDescription.setVisibility(View.GONE)
        tvUpdate.setOnClickListener(View.OnClickListener { // getPackageName() from Context or Activity object
            val appPackageName = contxt.packageName
            try {
                contxt.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$appPackageName")))
            } catch (activityNotFoundException: ActivityNotFoundException) {
                contxt.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName")))
            }
        })
    }
}