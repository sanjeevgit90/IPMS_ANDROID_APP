package com.aurionpro.gsg_ipms.service

import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.database.DatabaseHelper
import com.aurionpro.gsg_ipms.database.DatabaseHelper.Companion.getInstance
import com.aurionpro.gsg_ipms.model.NotificationDto
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager.Companion.instance
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import org.json.JSONException
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

class MyFirebaseMessagingService : FirebaseMessagingService() {
    private var notificationUtils: NotificationUtils? = null
    private var database: DatabaseHelper? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    override fun onNewToken(token: String) {
        Log.d(TAG, "Refreshed token: $token")

        // If you want to send messages to this application instance or
        // manage this apps subscriptions on the server side, send the
        // Instance ID token to your app server.
        Log.d(TAG, token)
        storeRegIdInPref(token)
        //sendRegistrationToServer(token);
    }

    private fun storeRegIdInPref(token: String) {
        val sharedPreferenceManager = SharedPreferenceManager.instance
        sharedPreferenceManager?.setStringValue(Constant.NOTIFICATION_Reg_Id, token)
        /* SharedPreferences pref = getApplicationContext().getSharedPreferences(Config.SHARED_PREF, 0);
        SharedPreferences.Editor editor = pref.edit();
        editor.putString("regId", token);
        editor.commit();*/
    }

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        try {
            Log.e(TAG, "From: " + remoteMessage.from)
            database = DatabaseHelper.getInstance(this)
            sharedPreferenceManager = SharedPreferenceManager.instance
            if (remoteMessage == null) return
            // Check if message contains a notification payload.

            // Check if message contains a data payload.
            if (remoteMessage.data.size > 0) {
                Log.e(TAG, "Data Payload: " + remoteMessage.data.toString())
                try {
                    val json = JSONObject(remoteMessage.data as Map<*, *>)
                    handleDataMessage(json)
                } catch (e: Exception) {
                    Log.e(TAG, "Exception: " + e.message)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun handleNotification(message: String?) {
        if (!NotificationUtils.Companion.isAppIsInBackground(applicationContext)) {
            // app is in foreground, broadcast the push message
            val pushNotification = Intent(Config.PUSH_NOTIFICATION)
            pushNotification.putExtra("message", message)
            LocalBroadcastManager.getInstance(this).sendBroadcast(pushNotification)

            // play notification sound
            val notificationUtils = NotificationUtils(applicationContext)
            notificationUtils.playNotificationSound()
        } else {
            // If the app is in background, firebase itself handles the notification
        }
    }

    private fun handleDataMessage(json: JSONObject) {
        Log.e(TAG, "push json: $json")
        try {
            // JSONObject data = json.getJSONObject("data");
            val notificationType = json.getString("notificationType")
            if (!notificationType.equals("ticket", ignoreCase = true)) {

                //PO notification
                val title = json.getString("title")
                val body = json.getString("body")
                var purchaseOrderNo = json.getString("purchaseOrderNo")
                val purchaseOrderNo1 = purchaseOrderNo.split("::").toTypedArray()
                try {
                    purchaseOrderNo = purchaseOrderNo1[1].trim { it <= ' ' }
                } catch (e: ArrayIndexOutOfBoundsException) {
                    purchaseOrderNo = purchaseOrderNo1[0].trim { it <= ' ' }
                    e.printStackTrace()
                }
                val rowId = database!!.addNotification(NotificationDto(0, title, body, purchaseOrderNo, "1", timeMilliSec, timeMilliSec_sorting, notificationType))

                //rowId is use to unread notification approvaltask fragment
                //sharedPreferenceManager.setLongValue(Constant.ISNOTIFICATION_READ, rowId);
                if (!NotificationUtils.Companion.isAppIsInBackground(applicationContext)) {
                    // app is in foreground, broadcast the push message
                    val pushNotification = Intent(Config.PUSH_NOTIFICATION)
                    pushNotification.putExtra("message", body)
                    LocalBroadcastManager.getInstance(this).sendBroadcast(pushNotification)
                    val notificationUtils = NotificationUtils(applicationContext)
                    notificationUtils.playNotificationSound()
                } else {
                    // app is in background, show the notification in notification tray
                    sharedPreferenceManager!!.setStringValue(Constant.NOTIFICATION_PONO, purchaseOrderNo)
                    sharedPreferenceManager!!.setStringValue(Constant.NOTICFICATION_TICKETNO, "")
                    val resultIntent = Intent(applicationContext, MainActivity::class.java)
                    resultIntent.putExtra(Constant.NOTIFICATION_PONO, purchaseOrderNo)
                    database!!.updateNotificationFlag(rowId) //on notification click database value also update
                    showNotificationMessage(applicationContext, title, body, "" /*timestamp*/, resultIntent)
                }
            } else {
                //ticket notification
                val title = json.getString("title")
                val body = json.getString("body")
                val ticketNo = json.getString("ticketNo")
                val rowId = database!!.addNotification(NotificationDto(0, title, body, ticketNo, "1", timeMilliSec, timeMilliSec_sorting, notificationType))

                //rowId is use to unread notification approvaltask fragment
                // sharedPreferenceManager.setLongValue(Constant.ISNOTIFICATION_READ, rowId);
                if (!NotificationUtils.Companion.isAppIsInBackground(applicationContext)) {
                    // app is in foreground, broadcast the push message
                    val pushNotification = Intent(Config.PUSH_NOTIFICATION)
                    pushNotification.putExtra("message", body)
                    LocalBroadcastManager.getInstance(this).sendBroadcast(pushNotification)
                    val notificationUtils = NotificationUtils(applicationContext)
                    notificationUtils.playNotificationSound()
                } else {
                    // app is in background, show the notification in notification tray
                    sharedPreferenceManager!!.setStringValue(Constant.NOTIFICATION_PONO, "")
                    sharedPreferenceManager!!.setStringValue(Constant.NOTICFICATION_TICKETNO, ticketNo) //background
                    val resultIntent = Intent(applicationContext, MainActivity::class.java)
                    resultIntent.putExtra(Constant.NOTIFICATIONTYPE, notificationType)
                    resultIntent.putExtra(Constant.NOTICFICATION_TICKETNO, ticketNo)
                    // database.updateNotificationFlag(rowId);//on notification click database value also update
                    showNotificationMessage(applicationContext, title, body, "" /*timestamp*/, resultIntent)
                }
            }
        } catch (e: JSONException) {
            Log.e(TAG, "Json Exception: " + e.message)
        } catch (e: Exception) {
            Log.e(TAG, "Exception: " + e.message)
        }
    }

    /**
     * Showing notification with text only
     */
    private fun showNotificationMessage(context: Context, title: String, message: String, timeStamp: String, intent: Intent) {
        notificationUtils = NotificationUtils(context)
        // intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        intent.action = Intent.ACTION_MAIN
        intent.addCategory(Intent.CATEGORY_LAUNCHER)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED
        notificationUtils!!.showNotificationMessage(title, message, timeStamp, intent)
    }

    /**
     * Showing notification with text and image
     */
    private fun showNotificationMessageWithBigImage(context: Context, title: String, message: String, timeStamp: String, intent: Intent, imageUrl: String) {
        notificationUtils = NotificationUtils(context)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        notificationUtils!!.showNotificationMessage(title, message, timeStamp, intent, imageUrl)
    }

    companion object {
        private val TAG = MyFirebaseMessagingService::class.java.simpleName
        val timeMilliSec: String
            get() {
                val calendar = Calendar.getInstance()
                val timestamp = calendar.timeInMillis
                val dateFormat = SimpleDateFormat("dd-MM-yyyy hh:mm a")
                calendar.timeInMillis = timestamp
                return dateFormat.format(calendar.time)
            }
        val timeMilliSec_sorting: Long
            get() {
                val calendar = Calendar.getInstance()
                val timestamp = calendar.timeInMillis
                val time = System.currentTimeMillis()
                val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                calendar.timeInMillis = timestamp
                return time
            }
    }
}