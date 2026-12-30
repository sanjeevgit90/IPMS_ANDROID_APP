package com.aurionpro.gsg_ipms.location

import android.app.AlarmManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.location.Geocoder
import android.location.Location
import android.os.Handler
import android.os.IBinder
import android.text.format.DateUtils
import android.util.Log
import com.aurionpro.gsg_ipms.location.LocationMonitor.OnLocationChangedListener
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager.Companion.instance
import java.util.*

class MonitorService : Service() {
    private val TAG = "MonitorService"

    //private DatabaseReference databaseLocation;
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private val alarmManager: AlarmManager? = null
    private val pendingIntent: PendingIntent? = null
    private val REQUEST_CODE = 100

    private val mLocationChangedListener = object : OnLocationChangedListener {
        override fun onLocationChanged(location: Location?, lastLocation: Location?) {
            if (location != null) {
                Log.d(TAG, location.toString())
            }
            sendLocation(location)
        }
    }

    override fun onCreate() {
        //FCMService.subscribeToTopic(Constants.FCM_TOPIC);
        mLocationMonitorManager = LocationMonitorManager(this, mLocationChangedListener)
        startLocation()
        callAsynchronousTask()
        Log.d(TAG, ">>>onCreate()")
        sharedPreferenceManager = instance
        //databaseLocation = FirebaseDatabase.getInstance().getReference("PatientRegistration/users");
    }

    override fun onStartCommand(intent: Intent, flags: Int, startId: Int): Int {
        isRunning = true
        if (mLocationMonitorManager == null) {
            mLocationMonitorManager = LocationMonitorManager(this, mLocationChangedListener)
        }

        //////////////////////////////////

        /*final Location location = mLocationMonitorManager.getPreviousBestLocation();
		if(location !=null) {
			final String empname =sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_NAME,"");
			final String empID =sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_CODE,"");
			 if(!empID.isEmpty()){

				 ValueEventListener eventListener = new ValueEventListener() {
					 @Override
					 public void onDataChange(DataSnapshot dataSnapshot) {
						 if(!dataSnapshot.exists()) {
							 //create new user

							 Log.d(TAG, dataSnapshot.getChildren()+"");
							 // String id = databaseLocation.push().getKey();
							 UserLocationData userLocationData = new UserLocationData(location.getLatitude(), location.getLongitude(), empname, empID, Calendar.getInstance().getTime().getTime());
							 databaseLocation.child(empID).setValue(userLocationData);

						 }
						 else{
						 	// update user
							 UserLocationData userLocationData = new UserLocationData(location.getLatitude(), location.getLongitude(), empname, empID, Calendar.getInstance().getTime().getTime());
							 databaseLocation.child(empID).setValue(userLocationData);

						 }
					 }

					 @Override
					 public void onCancelled(DatabaseError databaseError) {
						 Log.d(TAG, databaseError.getMessage()); //Don't ignore errors!
					 }
				 };
				 databaseLocation.child(empID).addListenerForSingleValueEvent(eventListener);

			 }
		}*/
        // Creating the pending intent to send to the BroadcastReceiver
        /*alarmManager = (AlarmManager)getSystemService(Context.ALARM_SERVICE);
		Intent intent1 = new Intent(this, MyAlarmReceiver.class);
		pendingIntent = PendingIntent.getBroadcast(this, REQUEST_CODE, intent1, PendingIntent.FLAG_UPDATE_CURRENT);

		long ONE_MINUTE_IN_MILLIS=60000;//millisecs
		Calendar calendar = Calendar.getInstance();
		long t= (calendar.getTimeInMillis()+ (5* ONE_MINUTE_IN_MILLIS));
		calendar.setTimeInMillis(t);

		alarmManager.setRepeating(
				AlarmManager.RTC,
				calendar.getTimeInMillis(),
				AlarmManager.INTERVAL_DAY,
				pendingIntent);*/


        ///////////////////////
        Log.d(TAG, ">>>onStartCommand()")
        // If we get killed, after returning from here, restart
        return START_STICKY
    }

    override fun onBind(intent: Intent): IBinder? {
        // We don't provide binding, so return null
        return null
    }

    override fun onDestroy() {
        isRunning = false
        Log.d(TAG, ">>>onDestroy()")
    }

    private fun sendLocation(location: Location?) {
        if (location != null) {
            Log.e("location_", location.latitude.toString() + "")
        }
    }

    private fun getCompleteAddressString(LATITUDE: Double, LONGITUDE: Double): String {
        var strAdd = ""
        val geocoder = Geocoder(this, Locale.getDefault())
        try {
            val addresses = geocoder.getFromLocation(LATITUDE, LONGITUDE, 1)
            if (addresses != null) {
                val returnedAddress = addresses[0]
                val strReturnedAddress = StringBuilder("")
                for (i in 0 until returnedAddress.maxAddressLineIndex) {
                    strReturnedAddress.append(returnedAddress.getAddressLine(i)).append("\n")
                }
                strAdd = strReturnedAddress.toString()
                Log.w(TAG, "" + strReturnedAddress.toString())
            } else {
                Log.w(TAG, "No Address returned!")
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Log.w(TAG, "Canont get Address!")
        }
        return strAdd
    }

    private fun getString(value: String): String {
        return "\"" + value + "\""
    }

    private fun callAsynchronousTask() {
        val handler = Handler()
        val timer = Timer()
        val doAsynchronousTask: TimerTask = object : TimerTask() {
            override fun run() {
                handler.post {
                    Log.d(TAG, "Service is running...")
                    val location = mLocationMonitorManager?.previousBestLocation
                    sendLocation(location)
                    //////////////////////////////////////////////////////
                    /* databaseLocation = FirebaseDatabase.getInstance().getReference("locationdata");
        
                                String empname = sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_NAME,"");
                                String empcode = sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_CODE,"");
        
                                String id = databaseLocation.push().getKey();
                                UserLocationData userLocationData =new UserLocationData(id,String.valueOf(location.getLatitude()),String.valueOf(location.getLongitude()),empname,empcode, Calendar.getInstance().getTime().getTime());
                                databaseLocation.child(empcode).child(id).setValue(userLocationData);*/
                }
            }
        }
        timer.schedule(doAsynchronousTask, 0, 5 * DateUtils.MINUTE_IN_MILLIS * DateUtils.SECOND_IN_MILLIS)
    }

    companion object {
        @JvmField
        var isRunning = false
        private var mLocationMonitorManager: LocationMonitorManager? = null
        fun startLocation() {
            if (mLocationMonitorManager != null) {
                mLocationMonitorManager!!.startLocation()
            }
        }

        fun stopLocation() {
            if (mLocationMonitorManager != null) {
                mLocationMonitorManager!!.stopLocation()
            }
        }
    }
}