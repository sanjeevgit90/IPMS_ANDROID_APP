package com.aurionpro.gsg_ipms.model.passenger

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class PassengerDetails (
    @SerializedName("FORMAT_CODE")
    @Expose
    var fORMAT_CODE: String,

    @SerializedName("PASSENGER_NAME")
    @Expose
    var pASSENGER_NAME: String,

    @SerializedName("NUMBER_OF_SEGMENTS")
    @Expose
    var nUMBER_OF_SEGMENTS: String,

    @SerializedName("ELECTRONIC_TICKET_INDICATOR")
    @Expose
    var eLECTRONIC_TICKET_INDICATOR: String,

    @SerializedName("DATE_OF_FLIGHT")
    @Expose
    var dATE_OF_FLIGHT: String,

    @SerializedName("FROM_CITY_AIRPORT_CODE")
    @Expose
    var fROM_CITY_AIRPORT_CODE: String,

    @SerializedName("FLIGHT_NUMBER")
    @Expose
    var fLIGHT_NUMBER: String,

    @SerializedName("COMPARTMENT_CODE")
    @Expose
    var cOMPARTMENT_CODE: String,

    @SerializedName("TO_CITY_AIRPORT_CODE")
    @Expose
    var tO_CITY_AIRPORT_CODE: String,

    @SerializedName("CHECK_IN_SEQUENCE_NUMBER")
    @Expose
    var cHECK_IN_SEQUENCE_NUMBER: String,

    @SerializedName("OPERATING_CARRIER_DESIGNATOR")
    @Expose
    var oPERATING_CARRIER_DESIGNATOR: String,

    @SerializedName("PASSENGER_STATUS")
    @Expose
    var pASSENGER_STATUS: String,

    @SerializedName("SEAT_NUMBER")
    @Expose
    var sEAT_NUMBER: String,

    @SerializedName("OPERATING_CARRIER_PNR_CODE")
    @Expose
    var oPERATING_CARRIER_PNR_CODE: String
)