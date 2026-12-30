package com.aurionpro.gsg_ipms.reciever

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.aurionpro.gsg_ipms.location.MonitorService

class BootCompletedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (Intent.ACTION_BOOT_COMPLETED == intent.action && !MonitorService.isRunning) {
            val tracking = Intent(context, MonitorService::class.java)
            context.startService(tracking)
        }
    }
}