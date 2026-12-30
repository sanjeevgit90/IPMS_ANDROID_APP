package com.aurionpro.gsg_ipms.model.patient

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

class PatientResponseResultDto : Serializable {
    @SerializedName("id")
    @Expose
    var id: String? = null

    @SerializedName("patientName")
    @Expose
    var patientName: String? = null

    @SerializedName("patientGender")
    @Expose
    var patientGender: String? = null

    @SerializedName("patientAge")
    @Expose
    var patientAge: Long? = null

    @SerializedName("patientContact")
    @Expose
    var patientContact: String? = null

    @SerializedName("patientRelativeName")
    @Expose
    var patientRelativeName: String? = null

    @SerializedName("patientRelativeContact")
    @Expose
    var patientRelativeContact: String? = null

    @SerializedName("emergencyContact")
    @Expose
    var emergencyContact: String? = null

    @SerializedName("patientOccupations")
    @Expose
    var patientOccupations: String? = null

    @SerializedName("patientEconomic")
    @Expose
    var patientEconomic: String? = null

    @SerializedName("familyMemberCount")
    @Expose
    var familyMemberCount: Int? = null

    @SerializedName("quarantineLevel")
    @Expose
    var quarantineLevel: String? = null

    @SerializedName("medicalHistory")
    @Expose
    var medicalHistory: String? = null

    @SerializedName("addressStreet")
    @Expose
    var addressStreet: String? = null

    @SerializedName("addressLocality")
    @Expose
    var addressLocality: String? = null

    @SerializedName("addressCity")
    @Expose
    var addressCity: String? = null

    @SerializedName("addressDistrict")
    @Expose
    var addressDistrict: String? = null

    @SerializedName("addressState")
    @Expose
    var addressState: String? = null

    @SerializedName("addressDistrictName")
    @Expose
    var addressDistrictName: String? = null

    @SerializedName("addressStateName")
    @Expose
    var addressStateName: String? = null

    @SerializedName("addressPincode")
    @Expose
    var addressPincode: String? = null

    @SerializedName("quarantineLocationLat")
    @Expose
    var quarantineLocationLat: Double? = null

    @SerializedName("quarantineLocationLong")
    @Expose
    var quarantineLocationLong: Double? = null

    @SerializedName("travellingHistoryCountry")
    @Expose
    var travellingHistoryCountry: String? = null

    @SerializedName("travellingHistoryPlace")
    @Expose
    var travellingHistoryPlace: String? = null

    @SerializedName("travellingHistoryDate")
    @Expose
    var travellingHistoryDate: Long? = null

    @SerializedName("peopleWithPatient")
    @Expose
    var peopleWithPatient: String? = null

    @SerializedName("createdDate")
    @Expose
    var createdDate: Long? = null

    @SerializedName("hospitalName")
    @Expose
    var hospitalName: String? = null
}