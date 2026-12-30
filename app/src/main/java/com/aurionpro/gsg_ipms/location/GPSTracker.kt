package com.aurionpro.gsg_ipms.location

import android.Manifest
import android.app.*
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import android.os.IBinder
import androidx.core.app.ActivityCompat
import com.aurionpro.gsg_ipms.location.GPSTracker

/**
 * Created by sachin choudhary.
 */
class GPSTracker(private val mContext: Context) : Service(), LocationListener {
    protected var locationManager: LocationManager? = null

    // flag for GPS status
    var isGPSEnabled = false

    // flag for network status
    var isNetworkEnabled = false

    // flag for GPS status
    var canGetLocation = false

    // The minimum distance to change Updates in meters
    var locationx // location
            : Location? = null

    // The minimum time between updates in milliseconds
    var latitudex // latitude
            = 0.0

    // Declaring a Location Manager
    var longitudex // longitude
            = 0.0

    fun getLocation(): Location? {
        try {
            locationManager = mContext.getSystemService(LOCATION_SERVICE) as LocationManager
            // getting GPS status
            isGPSEnabled = locationManager!!.isProviderEnabled(LocationManager.GPS_PROVIDER)
            // getting network status
            isNetworkEnabled = locationManager!!.isProviderEnabled(LocationManager.NETWORK_PROVIDER)
            if (!isGPSEnabled) {
                // no network provider is enabled
            } else {
                canGetLocation = true
                // First get location from Network Provider
                if (isNetworkEnabled) {
                    try {
                        /*if (ActivityCompat.checkSelfPermission((Activity)mContext, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

						}*/
                        if (ActivityCompat.checkSelfPermission((mContext as Activity), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                            /*ActivityCompat.requestPermissions((Activity)mContext, new String[]{
									android.Manifest.permission.ACCESS_FINE_LOCATION
							}, 10);*/
                            // TODO: Consider calling
                            //    ActivityCompat#requestPermissions
                            // here to request the missing permissions, and then overriding
                            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                            //                                          int[] grantResults)
                            // to handle the case where the user grants the permission. See the documentation
                            // for ActivityCompat#requestPermissions for more details.
                            return null
                        }
                        locationManager!!.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, MIN_TIME_BW_UPDATES,
                                MIN_DISTANCE_CHANGE_FOR_UPDATES.toFloat(), this)
                        if (locationManager != null) {
                            locationx = locationManager!!.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
                            if (locationx != null) {
                                latitudex = locationx!!.latitude
                                longitudex = locationx!!.longitude
                            }
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                // if GPS Enabled get lat/long using GPS Services
                if (isGPSEnabled) {
                    if (locationx == null) {
                        locationManager!!.requestLocationUpdates(LocationManager.GPS_PROVIDER, MIN_TIME_BW_UPDATES,
                                MIN_DISTANCE_CHANGE_FOR_UPDATES.toFloat(), this)
                        if (locationManager != null) {
                            locationx = locationManager!!.getLastKnownLocation(LocationManager.GPS_PROVIDER)
                            if (locationx != null) {
                                latitudex = locationx!!.latitude
                                longitudex = locationx!!.longitude
                            }
                        }
                    }
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return locationx
    }

    /**
     * Stop using GPS listener Calling this function will stop using GPS in your
     * app
     */
    fun stopUsingGPS() {
        /*if (locationManager != null) {
		    locationManager.removeUpdates(GPSTracker.this);
		}*/
        /*if (locationManager != null) {
		    if (ContextCompat.checkSelfPermission(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}) == PackageManager.PERMISSION_GRANTED
		            || ContextCompat.checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
		        locationManager.removeUpdates(GPSTracker.this);
		    }
		}*/
        try {
            locationManager!!.removeUpdates(this@GPSTracker)
        } catch (e: SecurityException) {
        }
    }

    /**
     * Function to get latitude
     */
    fun getLatitude(): Double {
        if (locationx != null) {
            latitudex = locationx!!.latitude
        }
        // return latitude
        return latitudex
    }

    /**
     * Function to get longitude
     */
    fun getLongitude(): Double {
        if (locationx != null) {
            longitudex = locationx!!.longitude
        }
        // return longitude
        return longitudex
    }

    /**
     * Function to check GPS/wifi enabled
     *
     * @return boolean
     */
    fun canGetLocation(): Boolean {
        return canGetLocation
    }

    fun resetLocation(): Boolean {
        return false
    }

    override fun onLocationChanged(location: Location) {}
    override fun onProviderDisabled(provider: String) {}
    override fun onProviderEnabled(provider: String) {}
    override fun onStatusChanged(provider: String, status: Int, extras: Bundle) {}
    override fun onBind(arg0: Intent): IBinder? {
        return null
    }

    companion object {
        private const val MIN_DISTANCE_CHANGE_FOR_UPDATES: Long = 2 // 2 meters
        private const val MIN_TIME_BW_UPDATES = (1000 * 10 * 1 // 10 Seconds
                ).toLong()
    }

    init {
        getLocation()
    }
}