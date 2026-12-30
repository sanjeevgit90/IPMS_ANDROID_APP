package com.aurionpro.gsg_ipms.location

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.text.format.DateUtils
import androidx.core.app.ActivityCompat
import com.aurionpro.gsg_ipms.permission.DangerousPermResponseCallBack
import com.aurionpro.gsg_ipms.permission.DangerousPermissionResponse
import com.aurionpro.gsg_ipms.permission.DangerousPermissionUtils
import com.google.android.gms.common.ConnectionResult
import com.google.android.gms.common.api.GoogleApiClient
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
import com.google.android.gms.location.LocationListener
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices

class LocationMonitor(private val mContext: Context) {
    var lastLocation: Location? = null
        private set
    private var mGoogleApiClient: GoogleApiClient? = null
    private var mLocationRequest: LocationRequest? = null
    private var mLocationListener: MyLocationListener? = null
    var locationUpdatedListener: OnLocationChangedListener? = null
    fun startLocation() {
        if (mLocationListener == null) {
            if (mGoogleApiClient != null) {
                mGoogleApiClient!!.connect()
            }
        }
    }

    fun stopLocation() {
        stopLocationUpdates()
    }

    @Synchronized
    private fun buildGoogleApiClient() {
        mGoogleApiClient = GoogleApiClient.Builder(mContext)
                .addConnectionCallbacks(MyGoogleApiClientConnectionCallbacks())
                .addOnConnectionFailedListener(MyGoogleApiClientOnConnectionFailedListener())
                .addApi(LocationServices.API).build()
    }

    private fun startLocationUpdates() {
        createLocationRequest()
        mLocationListener = MyLocationListener()
        if (ActivityCompat.checkSelfPermission(mContext,
                        Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return
        }
		mGoogleApiClient?.let { LocationServices.FusedLocationApi.requestLocationUpdates(it,
			mLocationRequest!!, mLocationListener!!
		) }
        //LocationServices.FusedLocationApi.requestLocationUpdates(mGoogleApiClient, mLocationRequest, mLocationListener);
    }

    @SuppressLint("RestrictedApi")
    private fun createLocationRequest() {
        mLocationRequest = LocationRequest()
        mLocationRequest!!.priority = LocationRequest.PRIORITY_HIGH_ACCURACY
        mLocationRequest!!.smallestDisplacement = smallestDisplacement
        //mLocationRequest.setInterval(10 * DateUtils.SECOND_IN_MILLIS);
        mLocationRequest!!.interval = 5 * DateUtils.MINUTE_IN_MILLIS //prevent excesive wakeup
    }

    private fun stopLocationUpdates() {
        handleTaskWithUserPermission(REQUEST_CODE_STOP_LOCATION_UPDATES)
    }

    private fun updateLocation(location: Location, lastLocation: Location?) {
        if (locationUpdatedListener != null) {
            locationUpdatedListener!!.onLocationChanged(location, lastLocation)
        }
    }

    private fun handleTaskWithUserPermission(requestCode: Int) {
        DangerousPermissionUtils
                .getPermission(mContext, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION),
                        requestCode)
                .enqueue(object : DangerousPermResponseCallBack {
                    override fun onComplete(permissionResponse: DangerousPermissionResponse?) {
                        if (permissionResponse != null) {
                            if (permissionResponse.isGranted) {
                                if (permissionResponse.requestCode == REQUEST_CODE_START_LOCATION_UPDATES) {
                                    if (ActivityCompat.checkSelfPermission(mContext,
                                                    Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                                        return
                                    }
                                    val mLastLocation = mGoogleApiClient?.let {
										LocationServices.FusedLocationApi
											.getLastLocation(it)
									}
                                    if (mLastLocation != null) {
                                        if (lastLocation == null) {
                                            lastLocation = mLastLocation
                                        }
                                        updateLocation(mLastLocation, lastLocation)
                                    }
                                    startLocationUpdates()
                                } else if (permissionResponse.requestCode == REQUEST_CODE_STOP_LOCATION_UPDATES) {
                                    if (mLocationListener != null) {
										(mLocationListener as LocationListener?)?.let {
											mGoogleApiClient?.let { it1 ->
												LocationServices.FusedLocationApi.removeLocationUpdates(
													it1,
													it
												)
											}
										}
                                    }
                                }
                            } else {
                                /*Snackbar.make(
                                                        findViewById(R.id.drawer_layout),
                                                        R.string.permission_denied_explanation,
                                                        Snackbar.LENGTH_INDEFINITE)
                                                        .setAction(R.string.settings, new View.OnClickListener() {
                                                            @Override
                                                            public void onClick(View view) {
                                                                // Build intent that displays the App settings screen.
                                                                Intent intent = new Intent();
                                                                intent.setAction(
                                                                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                                                                Uri uri = Uri.fromParts("package",
                                                                        BuildConfig.APPLICATION_ID, null);
                                                                intent.setData(uri);
                                                                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                                                startActivity(intent);
                                                            }
                                                        })
                                                        .show();*/
                            }
                        }
                    }
                })
    }

    interface OnLocationChangedListener {
        fun onLocationChanged(location: Location?, lastLocation: Location?)
    }

    private inner class MyGoogleApiClientConnectionCallbacks : ConnectionCallbacks {
        override fun onConnected(bundle: Bundle?) {
            handleTaskWithUserPermission(REQUEST_CODE_START_LOCATION_UPDATES)
        }

        override fun onConnectionSuspended(i: Int) {}
    }

    private inner class MyGoogleApiClientOnConnectionFailedListener : OnConnectionFailedListener {
        override fun onConnectionFailed(connectionResult: ConnectionResult) {}
    }

    private inner class MyLocationListener : LocationListener {
        override fun onLocationChanged(location: Location) {
            if (lastLocation == null) {
                lastLocation = location
            }
            updateLocation(location, lastLocation)
            lastLocation = location
        } /*public void onLocationChanged(final Location loc)
		{
			if (mLastLocation == null)
			{
				mLastLocation = loc;
			}

			updateLocation(loc, mLastLocation);
			mLastLocation = loc;
		}*/
    }

    companion object {
        private var mLocationSmallestDisplacement = 200.0f
        private const val REQUEST_CODE_START_LOCATION_UPDATES = 101
        private const val REQUEST_CODE_STOP_LOCATION_UPDATES = 102
        var smallestDisplacement: Float
            get() = mLocationSmallestDisplacement
            set(smallestDisplacement) {
                mLocationSmallestDisplacement = mLocationSmallestDisplacement
            }
    }

    init {
        buildGoogleApiClient()
    }
}