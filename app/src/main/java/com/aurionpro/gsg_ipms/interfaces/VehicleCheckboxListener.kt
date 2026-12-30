package com.aurionpro.gsg_ipms.interfaces

import com.aurionpro.gsg_ipms.model.tripsearch.SeachRecord
import java.util.*

interface VehicleCheckboxListener {
    fun itemChecked(IdsArr: ArrayList<Int>)
    fun itemLiveCheck(IdsArr: ArrayList<SeachRecord>)
}