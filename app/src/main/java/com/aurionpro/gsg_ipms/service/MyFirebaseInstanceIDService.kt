package com.aurionpro.gsg_ipms.service

import android.content.Intent
import android.util.Log
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager.Companion.instance

/*
class MyFirebaseInstanceIDService : FirebaseInstanceIdService() {
    override fun onTokenRefresh() {
        super.onTokenRefresh()
        val refreshedToken = FirebaseInstanceId.getInstance().token
        // eYOwbQd3Tsg:APA91bFLOYLJUTUD0seT3ftQQGW55CLv5aBOsjJRLpq_jsxwF_fXpKyUwTMs2NQAVZhfVK-4aEl-DbsTf43O5nGjHbR8Js-5c3mSxF8I5bRAPXzkcXIKctMvqC6PRXgkC2YJ5j_dSCyv
        // Saving reg id to shared preferences
        storeRegIdInPref(refreshedToken)

        // sending reg id to your server
        sendRegistrationToServer(refreshedToken)
        // Notify UI that registration has completed, so the progress indicator can be hidden.
        val registrationComplete = Intent(Config.REGISTRATION_COMPLETE)
        registrationComplete.putExtra("token", refreshedToken)
        LocalBroadcastManager.getInstance(this).sendBroadcast(registrationComplete)
    }

    private fun sendRegistrationToServer(token: String?) {
        // sending gcm token to server
        Log.e(TAG, "sendRegistrationToServer: $token")
    }

    private fun storeRegIdInPref(token: String?) {
        val sharedPreferenceManager = instance
        sharedPreferenceManager!!.setStringValue(Constant.NOTIFICATION_Reg_Id, token)
        */
/* SharedPreferences pref = getApplicationContext().getSharedPreferences(Config.SHARED_PREF, 0);
        SharedPreferences.Editor editor = pref.edit();
        editor.putString("regId", token);
        editor.commit();*//*

    }

    companion object {
       private val TAG = MyFirebaseInstanceIDService::class.java.simpleName
    }
}*/
