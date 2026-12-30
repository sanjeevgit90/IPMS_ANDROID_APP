package com.aurionpro.gsg_ipms.util

import android.Manifest
import android.content.Context
import android.location.Address
import android.location.Geocoder
import android.util.Log
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.location.GPSTracker
import com.aurionpro.gsg_ipms.model.AddressData
import com.aurionpro.gsg_ipms.permission.DangerousPermResponseCallBack
import com.aurionpro.gsg_ipms.permission.DangerousPermissionResponse
import com.aurionpro.gsg_ipms.permission.DangerousPermissionUtils
import com.aurionpro.gsg_ipms.utility.Utility.isConnectingToInternet
import com.aurionpro.gsg_ipms.utility.Validate
import com.google.android.gms.maps.model.LatLng
import java.util.*

object GetAddress {
    var getCurrentLocation = ""
    private const val requestCode = 102
    fun getAddress(context: Context?, latitude: Double, longitude: Double): AddressData {
        val geocoder: Geocoder
        val addresses: List<Address>
        geocoder = Geocoder(context!!, Locale.getDefault())
        val addressData = AddressData()
        if (isConnectingToInternet(context)) {
            try {
                addresses =
                    geocoder.getFromLocation(latitude, longitude, 1)!! // Here 1 represent max location result to returned, by documents it recommended 1 to 5
                addressData.completeAddress = addresses[0].toString()
                addressData.address = addresses[0].getAddressLine(0) // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
                addressData.city = addresses[0].locality
                addressData.state = addresses[0].adminArea
                addressData.country = addresses[0].countryName
                addressData.postalCode = addresses[0].postalCode
                addressData.knownName = addresses[0].subLocality
            } catch (e: Exception) {
            }
        }
        return addressData
    }

    fun getLocationFromAddress(context: Context?, strAddress: String?): LatLng? {
        var latLng: LatLng? = null
        if (isConnectingToInternet(context)) {
            try {
                val coder = context?.let { Geocoder(it) }
                val address = strAddress?.let { coder?.getFromLocationName(it, 5) } ?: return null
                val location = address[0]
                location.latitude
                location.longitude
                latLng = LatLng(location.latitude, location.longitude)
            } catch (ex: Exception) {
                ex.printStackTrace()
            }
        }
        return latLng
    }

    fun fetchCityAndState(context: Context?, latLng: LatLng): AddressData? {
        return if (isConnectingToInternet(context)) {
            getAddress(context, latLng.latitude, latLng.longitude)
            //			return fetchCityAndState(fetchAddress);
        } else null
    }

    fun fetchCityAndState(fetchAddress: AddressData?): String {
        var cityAndState = ""
        try {
            if (fetchAddress != null) {
                if (Validate.notEmpty(fetchAddress.knownName) && Validate.notEmpty(fetchAddress.city)) {
                    cityAndState = fetchAddress.knownName + ", " + fetchAddress.city
                } else if (Validate.notEmpty(fetchAddress.city) && Validate.notEmpty(fetchAddress.city)) {
                    cityAndState = fetchAddress.city + ", " + fetchAddress.city
                } else if (Validate.notEmpty(fetchAddress.knownName)) {
                    cityAndState = fetchAddress.knownName
                } else if (Validate.notEmpty(fetchAddress.city)) {
                    cityAndState = fetchAddress.city
                }
            }
        } catch (e: Exception) {
        }
        return cityAndState
    }

    fun getLocation(context: Context?): String {
        getCurrentLocation = ""

        DangerousPermissionUtils
                .getPermission(context!!, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION),
                        requestCode)
                .enqueue(object : DangerousPermResponseCallBack {
                    override fun onComplete(permissionResponse: DangerousPermissionResponse?) {
                        if (permissionResponse != null) {
                            if (permissionResponse.isGranted) {
                                val gpsTracker = GPSTracker(context)
                                val gpsEnabled = gpsTracker.canGetLocation()
                                if (gpsEnabled) {
                                    val location = gpsTracker.locationx
                                    if (location != null) {
                                        Log.e(location.latitude.toString() + "", location.longitude.toString() + "")
                                        /*SharedPrefsUtil.setStringPreference(context, "latitude",
                                                                location.getLatitude() + "");
                                                        SharedPrefsUtil.setStringPreference(context, "longitude",
                                                                location.getLongitude() + "");*/Constant.sLatitude = location.latitude
                                        Constant.sLongitude = location.longitude
                                        val addressData = getAddress(context, location.latitude,
                                                location.longitude)
                                        if (addressData != null) {
                                            val currentLocation = fetchCityAndState(addressData)
                                            //								               address.setText(currentLocation);
                                            getCurrentLocation = currentLocation
                                            /*SharedPrefsUtil.setStringPreference(context, "citynstate",
                                                                    currentLocation + "");*/
                                        }
                                    }
                                }
                            }
                        }
                    }
                })

        if (!Validate.notEmpty(getCurrentLocation)) {
            getCurrentLocation = ""
        }
        return getCurrentLocation
    }
}