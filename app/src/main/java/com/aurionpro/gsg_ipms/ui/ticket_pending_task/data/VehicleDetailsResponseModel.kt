package com.aurionpro.gsg_ipms.ui.forgot_password.data

import com.aurionpro.gsg_ipms.model.ticket.*
import com.aurionpro.gsg_ipms.model.triplogin.TripLogin
import com.aurionpro.gsg_ipms.model.tripsearch.TripDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.FileUploadResponse
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.response.AddressResponse
import com.google.gson.JsonElement

class VehicleDetailsResponseModel(var api: ApiRequestReferralCode, var tripLogin: TripLogin? =null,var tripDto: TripDto? =null,var list:List<Common>?=null,var tripdatabaseDto:TripdatabaseDto?=null,var TripdatabaseArr:List<TripdatabaseDto>?=null,var addressResponse: AddressResponse?=null,var lat :Double?=null,var long :Double?=null)