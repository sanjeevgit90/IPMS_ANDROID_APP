package com.aurionpro.gsg_ipms.real_time_database

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

class UserLocationData : Serializable {
    /*  @SerializedName("mLocationId")
    @Expose
    private String mLocationId;*/
    @SerializedName("mLatitude")
    @Expose
    private var mLatitude = 0.0

    @SerializedName("mLongitude")
    @Expose
    private var mLongitude = 0.0

    @SerializedName("mName")
    @Expose
    private var mName: String? = null

    @SerializedName("mUserId")
    @Expose
    private var mUserId: String? = null

    @SerializedName("currenyDate")
    @Expose
    var currenyDate: Long? = null

    constructor() {}
    constructor( /*String mLocationId,*/
            mLatitude: Double, mLongitude: Double, mName: String?, mUserId: String?, currenyDate: Long) {
        // this.mLocationId = mLocationId;
        this.mLatitude = mLatitude
        this.mLongitude = mLongitude
        this.mName = mName
        this.mUserId = mUserId
        this.currenyDate = currenyDate
    }

    fun getmUserId(): String? {
        return mUserId
    }

    fun setmUserId(mUserId: String?) {
        this.mUserId = mUserId
    }

    /*  public String getmLocationId() {
        return mLocationId;
    }

    public void setmLocationId(String mLocationId) {
        this.mLocationId = mLocationId;
    }*/
    fun getmLatitude(): Double {
        return mLatitude
    }

    fun setmLatitude(mLatitude: Double) {
        this.mLatitude = mLatitude
    }

    fun getmLongitude(): Double {
        return mLongitude
    }

    fun setmLongitude(mLongitude: Double) {
        this.mLongitude = mLongitude
    }

    fun getmName(): String? {
        return mName
    }

    fun setmName(mName: String?) {
        this.mName = mName
    }
}