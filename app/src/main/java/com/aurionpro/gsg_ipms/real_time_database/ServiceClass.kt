package com.aurionpro.gsg_ipms.real_time_database

import android.app.AlarmManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import java.util.*

class ServiceClass : Service() {
    var alarmManager: AlarmManager? = null
    var pendingIntent: PendingIntent? = null
    private val REQUEST_CODE = 100
    override fun onBind(intent: Intent): IBinder? {
        return null
    }

    override fun onCreate() {
        // TODO Auto-generated method stub
        super.onCreate()
        Log.d("Testing", "Service got created")
        // Toast.makeText(this, "ServiceClass.onCreate()", Toast.LENGTH_LONG).show();
    }

    override fun onStart(intent: Intent, startId: Int) {
        // TODO Auto-generated method stub
        super.onStart(intent, startId)

        // Creating the pending intent to send to the BroadcastReceiver
        alarmManager = getSystemService(ALARM_SERVICE) as AlarmManager
        val intent1 = Intent(this, MyAlarmReceiver::class.java)
        pendingIntent = PendingIntent.getBroadcast(this, REQUEST_CODE, intent1, PendingIntent.FLAG_UPDATE_CURRENT)
        val ONE_MINUTE_IN_MILLIS: Long = 60000 //millisecs
        // Calendar calendar = Calendar.getInstance();
        val calendar = Calendar.getInstance()
        val t = calendar.timeInMillis + 3 * ONE_MINUTE_IN_MILLIS
        calendar.timeInMillis = t
        // Starts the alarm manager
        alarmManager!!.setRepeating(
                AlarmManager.RTC,
                calendar.timeInMillis,
                AlarmManager.INTERVAL_DAY,
                pendingIntent!!
        )
        //  Toast.makeText(this, "ServiceClass.onStart()", Toast.LENGTH_LONG).show();
        Log.d("Testing", "Service got started")
    }

    override fun onDestroy() {
        // TODO Auto-generated method stub
        super.onDestroy()
        // cancel alarm manager
        val alarmManager = getSystemService(ALARM_SERVICE) as AlarmManager
        alarmManager?.cancel(pendingIntent!!)
    }
}