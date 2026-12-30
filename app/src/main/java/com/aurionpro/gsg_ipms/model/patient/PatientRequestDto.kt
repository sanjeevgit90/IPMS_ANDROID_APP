package com.aurionpro.gsg_ipms.model.patient

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PatientRequestDto (
    @SerializedName("id")
    @Expose
    var id: String,

    @SerializedName("patientName")
    @Expose
    var patientName: String,

    @SerializedName("patientGender")
    @Expose
    var patientGender: String,

    @SerializedName("patientAge")
    @Expose
    var patientAge: String,

    @SerializedName("patientContact")
    @Expose
    var patientContact: String,

    @SerializedName("patientRelativeName")
    @Expose
    var patientRelativeName: String,

    @SerializedName("patientRelativeContact")
    @Expose
    var patientRelativeContact: String,

    @SerializedName("emergencyContact")
    @Expose
    var emergencyContact: String,

    @SerializedName("patientOccupations")
    @Expose
    var patientOccupations: String,

    @SerializedName("patientEconomic")
    @Expose
    var patientEconomic: String,

    @SerializedName("familyMemberCount")
    @Expose
    var familyMemberCount: Int,

    @SerializedName("quarantineLevel")
    @Expose
    var quarantineLevel: String,

    @SerializedName("medicalHistory")
    @Expose
    var medicalHistory: String,

    @SerializedName("addressStreet")
    @Expose
    var addressStreet: String,

    @SerializedName("addressLocality")
    @Expose
    var addressLocality: String,

    @SerializedName("addressCity")
    @Expose
    var addressCity: String,

    @SerializedName("addressDistrict")
    @Expose
    var addressDistrict: String,

    @SerializedName("addressState")
    @Expose
    var addressState: String,

    @SerializedName("addressPincode")
    @Expose
    var addressPincode: String,

    @SerializedName("quarantineLocationLat")
    @Expose
    var quarantineLocationLat: Double,

    @SerializedName("quarantineLocationLong")
    @Expose
    var quarantineLocationLong: Double,

    @SerializedName("travellingHistoryCountry")
    @Expose
    var travellingHistoryCountry: String,

    @SerializedName("travellingHistoryPlace")
    @Expose
    var travellingHistoryPlace: String,

    @SerializedName("travellingHistoryDate")
    @Expose
    var travellingHistoryDate: Long,

    @SerializedName("peopleWithPatient")
    @Expose
    var peopleWithPatient: String,

    @SerializedName("hospitalName")
    @Expose
    var hospitalName: String
)