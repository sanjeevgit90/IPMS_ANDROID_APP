package com.aurionpro.gsg_ipms.location

import android.content.Context
import android.location.Location

class LocationMonitorManager(context: Context, locationChangedListener: LocationMonitor.OnLocationChangedListener?) {
    private val mLocationMonitor: LocationMonitor?
    val previousBestLocation: Location?
        get() = if (mLocationMonitor != null && mLocationMonitor.lastLocation != null) {
            mLocationMonitor.lastLocation
        } else null

    fun startLocation() {
        mLocationMonitor!!.startLocation()
    }

    fun stopLocation() {
        mLocationMonitor!!.stopLocation()
    }

    init {
        mLocationMonitor = LocationMonitor(context)
        mLocationMonitor.locationUpdatedListener = locationChangedListener
    }
}