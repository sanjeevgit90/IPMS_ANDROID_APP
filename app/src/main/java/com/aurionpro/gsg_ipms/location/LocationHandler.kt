package com.aurionpro.gsg_ipms.location

import android.app.AlertDialog
import android.app.ProgressDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.location.Location
import android.os.Handler
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.location.LocationMonitor.OnLocationChangedListener

/**
 * Created by sachin choudhary on 25/09/2019.
 */
class LocationHandler(private val mContext: Context, private val mLocationChangedListener: onLocationResponseListener) {
    var isRunning = false
    var selectedClass: Intent? = null
    private var mLocationMonitorManager: LocationMonitorManager? = null
    private var mProgressDialog: ProgressDialog? = null
    fun checkWithLastLocation() {
        isRunning = true
        if (!hasLocation()) {
            newLocation
        } else {
            notifyResponseResult(true)
        }
    }

    val newLocation: Unit
        get() {
            isRunning = true
            if (!showDisabledGpsSettings()) {
                initLocationMonitorManage(mContext)
            }
        }

    private fun showDisabledGpsSettings(): Boolean {
        return if (!canGetLocation(mContext)) {
            true
        } else false
    }

    fun showProgressDialog() {
        if (mProgressDialog != null && mProgressDialog!!.isShowing) {
            return
        }
        if (canGetLocation(mContext)) {
            try {
                hideProgressDialog()
                mProgressDialog = ProgressDialog(mContext, AlertDialog.THEME_HOLO_LIGHT)
                mProgressDialog!!.setMessage("Fetching Location...")
                mProgressDialog!!.isIndeterminate = false
                mProgressDialog!!.setCancelable(false)
                mProgressDialog!!.setButton(DialogInterface.BUTTON_NEGATIVE, "Cancel"
                ) { dialog, which ->
                    notifyResponseResult(false)
                    dialog.dismiss()
                }
                mProgressDialog!!.show()
                val progressRunnable = Runnable { if (mProgressDialog != null) mProgressDialog!!.dismiss() }
                val pdCanceller = Handler()
                pdCanceller.postDelayed(progressRunnable, 3000)
            } catch (e: Exception) {
            }
        }
    }

    fun hideProgressDialog() {
        try {
            if (mProgressDialog != null) {
                mProgressDialog!!.dismiss()
            }
        } catch (e: Exception) {
        }
    }

    private fun initLocationMonitorManage(context: Context) {
        showProgressDialog()

        mLocationMonitorManager = LocationMonitorManager(context, object : OnLocationChangedListener{
            override fun onLocationChanged(location: Location?, lastLocation: Location?) {
                if (location != null) {
                    if (currentLoc.isEmpty()) {
                        val broadcastIntent = Intent()
                        broadcastIntent.action = Constant.mBroadcasAction
                        broadcastIntent.putExtra(Constant.RECEIVE_LOC, location.latitude)
                        mContext.sendBroadcast(broadcastIntent)
                    }
                    setLocationx(location)
                    mLocationMonitorManager!!.stopLocation()
                    notifyResponseResult(true)
                }
            }
        })

        mLocationMonitorManager!!.startLocation()
    }

    private fun notifyResult() {
        /*sachin Intent broadcastIntent = new Intent();
		broadcastIntent.setAction(Dashboard.mBroadcastStringAction);
		broadcastIntent.putExtra(Dashboard.RECEIVE_LOC, "loc");
		mContext.sendBroadcast(broadcastIntent);*/
    }

    private fun notifyResponseResult(responseResult: Boolean) {
        hideProgressDialog()
        if (Validate.notNull(mLocationChangedListener)) {
            mLocationChangedListener.onResponse(responseResult)
        }
    }

    interface onLocationResponseListener {
        fun onResponse(success: Boolean)
    }

    companion object {
        var location: Location? = null
            private set
        var currentLoc = ""
        private fun setLocationx(location: Location) {
            Companion.location = location
        }

        fun hasLocation(): Boolean {
            return !Validate.isNull(location)
        }

        fun canGetLocation(context: Context?): Boolean {
            //GPSTracker gpsTracker = new GPSTracker(context); //sachin 06/04/2020
            //Boolean gpsEnabled = gpsTracker.canGetLocation();//sachin 06/04/2020
            return true
        }
    }
}