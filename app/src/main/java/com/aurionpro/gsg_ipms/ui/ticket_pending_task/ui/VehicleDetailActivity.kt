package com.aurionpro.gsg_ipms.ui.ticket_pending_task.ui

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.VehicleAdapter
import com.aurionpro.gsg_ipms.adapter1.VehicleAdapterDatabase
import com.aurionpro.gsg_ipms.camera.CameraUtils
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.interfaces.VehicleCheckboxListener
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.model.ticket.TripdatabaseDto
import com.aurionpro.gsg_ipms.model.triplogin.TripLogin
import com.aurionpro.gsg_ipms.model.tripsearch.SeachRecord
import com.aurionpro.gsg_ipms.model.tripsearch.TripDto
import com.aurionpro.gsg_ipms.model.tripsearch.TripSearchPayLoad
import com.aurionpro.gsg_ipms.network.*
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.VehicleDetailRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.ResetPasswordViewModel
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.ResetVieModelProviderFactory
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.VehicleDetailsVieModelProviderFactory
import com.aurionpro.gsg_ipms.ui.login.ui.LoginNewActivity
import com.aurionpro.gsg_ipms.ui.prs_task.data.request.PRSTaskRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.LoginTripRequest
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.SearchTripRequest
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.TripByFilterRequest
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.viewmodel.VehicleDetailViewModel
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.currentDate
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class VehicleDetailActivity : AppCompatActivity(), RestApiStringCall.VolleyCallback, RestApiJsonCall.VolleyCallback, RestApiJsonArrayCall.VolleyCallback, View.OnClickListener, RestLatLongCall.VolleyCallback, VehicleCheckboxListener {
    private var context: Context? = null
    private var spinnervehiclename: Spinner? = null
    private var txt_ticketCretedDate: TextView? = null
    private var btnSearch: Button? = null
    private var btnAddTrip: Button? = null
    private var recycleviewsearch: RecyclerView? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var layout_nodata: LinearLayout? = null
    private var layout_list: LinearLayout? = null
    var ticketNo: String? = null
    var ticketId = 0
    private lateinit var vehicleDetailViewModel: VehicleDetailViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vehicle_detail)
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar!!.setDisplayHomeAsUpEnabled(true)
        supportActionBar!!.setDisplayShowTitleEnabled(true)
        supportActionBar!!.title = "ADD TRIP"
        context = this
        sharedPreferenceManager = SharedPreferenceManager.instance
        if (intent.hasExtra("ticketId")) {
            ticketId = intent.getIntExtra("ticketId", 0)
            ticketNo = intent.getStringExtra("ticketNo")
        }
        val fab = findViewById<FloatingActionButton>(R.id.fab)
        fab.setOnClickListener { }
        initView()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    @SuppressLint("SuspiciousIndentation")
    private fun initView() {
        spinnervehiclename = findViewById<View>(R.id.spinnervehiclename) as Spinner
        txt_ticketCretedDate = findViewById<View>(R.id.txt_ticketCretedDate) as TextView
        btnSearch = findViewById<View>(R.id.btnSearch) as Button
        btnAddTrip = findViewById<View>(R.id.btnAddTrip) as Button
        recycleviewsearch = findViewById<View>(R.id.recycleviewsearch) as RecyclerView
        layout_list = findViewById<View>(R.id.layout_list) as LinearLayout
        layout_nodata = findViewById<View>(R.id.layout_nodata) as LinearLayout
        txt_ticketCretedDate!!.setOnClickListener(this)
        btnSearch!!.setOnClickListener(this)
        btnAddTrip!!.setOnClickListener(this)
    
        val vehicleDetailRepository = VehicleDetailRepository(this!!)
        val viewmodelProviderFactory = VehicleDetailsVieModelProviderFactory(this!!, vehicleDetailRepository)
        vehicleDetailViewModel = ViewModelProvider(this, viewmodelProviderFactory).get(VehicleDetailViewModel::class.java)
        vehicleDetailViewModel.callgetActiveVehicleList()
        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.ACTIVEVEHICLELIST, "", null, null, null)
        vehicleDetailViewModel.common.observe(this, androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                
                    if (response.data?.api == ApiRequestReferralCode.ACTIVEVEHICLELIST) {
                        val list =response.data?.list
                        if(list !=null && list.size>0){
                            try {
                                //if (jsonArray!!.length() > 0) {
                                 //   val gson = Gson()
                                  //  val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                                    vihicleList = list//gson.fromJson(jsonArray.toString(), userListType)
                                    if (vihicleList.size > 0) {
                                        val categoryresult = vihicleList //ticketCategoryDto.getSearchResults();
                                        val vehicleName = ArrayList<String?>()
                                        if (categoryresult.size > 0) {
                                            vehicleName.add(Constant.select_vehicle_name)
                                            //ticketcategoryId.add("");
                                            var i = 0
                                            while (i < categoryresult.size) {
                                                vehicleName.add(categoryresult[i].selectionvalue)
                                                i++
                                            }
                                            val vehicleAdapter: ArrayAdapter<String> = ArrayAdapter<String>(context!!, android.R.layout.simple_spinner_item, vehicleName)
                                            vehicleAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                                            spinnervehiclename!!.adapter = vehicleAdapter
                                        }
                                    }
                                //}
                            } catch (e: NumberFormatException) {
                            } catch (e: JsonIOException) {
                                hideOverlay(supportFragmentManager)
                            }
                        }
                    }
                            else if (response.data?.api == ApiRequestReferralCode.TRIPBYFILTER) {
                                val list =response.data?.TripdatabaseArr
                                if(list !=null && list.size>0){
                            try {
                               // if (jsonArray!!.length() > 0) {
                                    layout_list!!.visibility = View.VISIBLE
                                    layout_nodata!!.visibility = View.GONE
                                    btnAddTrip!!.visibility = View.VISIBLE
                                    //val gson = Gson()
                                  //  val userListType = object : TypeToken<ArrayList<TripdatabaseDto?>?>() {}.type
                                    triplistdatabase =list// gson.fromJson(jsonArray.toString(), userListType)
                                    if (triplistdatabase.size > 0) {
                                        settripdatabaseAdapter()
                                    }
                               /* } else {
                                    btnAddTrip!!.visibility = View.GONE
                                    layout_list!!.visibility = View.GONE
                                    layout_nodata!!.visibility = View.VISIBLE
                                }*/
                            } catch (e: NumberFormatException) {
                            } catch (e: JsonIOException) {
                                hideOverlay(supportFragmentManager)
                            }
                        }
                                else {
                                    btnAddTrip!!.visibility = View.GONE
                                    layout_list!!.visibility = View.GONE
                                    layout_nodata!!.visibility = View.VISIBLE
                                }
                    }
                    else if (response.data?.api == ApiRequestReferralCode.TRIPSEARCH) {
                        val tripDto =response.data?.tripDto
                        if(tripDto !=null ){
                            try {
                                if (tripDto.status.equals("SUCCESS", ignoreCase = true)) {
                                   // val gson = Gson()
                                   // tripDto = gson.fromJson(jobject.toString(), TripDto::class.java)
                                    if (tripDto.payLoad.size > 0) {
                                        if (tripDto.payLoad[0].records.size > 0) {
                                            var isTripPresent = false
                                            val classificationsResult = tripDto.payLoad[0].records
                                            var i = 0
                                            while (i < classificationsResult.size) {
                                                if (classificationsResult[i].tripId != null) {
                                                    tripVehicleList.add(classificationsResult[i])
                                                    isTripPresent = true
                                                  var token =  sharedPreferenceManager!!.getStringValue(Constant.TRIP_AUTHTOCKEN,"")
                                                    vehicleDetailViewModel.callTripDestinationAddress(token,classificationsResult[i].sourceLat, classificationsResult[i].sourceLong)
                                                    vehicleDetailViewModel.callTripDestinationAddress(token,classificationsResult[i].destLat, classificationsResult[i].destLong)
    
                                                   // RestLatLongCall.instance.postServerJsonResponse(Request.Method.GET, context!!, ApiRequestReferralCode.TRIPDESTINATIONADDRESS, null, classificationsResult[i].sourceLat, classificationsResult[i].sourceLong, null, null)
                                                   // RestLatLongCall.instance.postServerJsonResponse(Request.Method.GET, context!!, ApiRequestReferralCode.TRIPDESTINATIONADDRESS, null, classificationsResult[i].destLat, classificationsResult[i].destLong, null, null)
                                                }
                                                i++
                                            }
                                            settripAdapter(tripVehicleList)
                                            if (isTripPresent) {
                                                btnAddTrip!!.visibility = View.VISIBLE
                                                layout_list!!.visibility = View.VISIBLE
                                                layout_nodata!!.visibility = View.GONE
                                            } else {
                                                btnAddTrip!!.visibility = View.GONE
                                                layout_list!!.visibility = View.GONE
                                                layout_nodata!!.visibility = View.VISIBLE
                                            }
                                        } else {
                                            btnAddTrip!!.visibility = View.GONE
                                            layout_list!!.visibility = View.GONE
                                            layout_nodata!!.visibility = View.VISIBLE
                                        }
                                    }
                                    hideOverlay(supportFragmentManager)
                                } else if (tripDto.status.equals("FAILURE", ignoreCase = true)) {
                                    btnAddTrip!!.visibility = View.GONE
                                    layout_list!!.visibility = View.GONE
                                    layout_nodata!!.visibility = View.VISIBLE
                                }
                            } catch (e: JsonIOException) {
                                hideOverlay(supportFragmentManager)
                            } catch (e: JSONException) {
                                e.printStackTrace()
                            }
                        }
                    }
                    else if (response.data?.api == ApiRequestReferralCode.TRIPLOGIN) {
                        val tripLogin =response.data?.tripLogin
                        if(tripLogin !=null ){
                            try {
                                if (tripLogin.status.equals("SUCCESS", ignoreCase = true)) {
                                    //val gson = Gson()
                                   // tripLogin = gson.fromJson(jobject.toString(), TripLogin::class.java)
                                    sharedPreferenceManager!!.setStringValue(Constant.TRIP_AUTHTOCKEN, tripLogin.payLoad.authToken) //
                                    sharedPreferenceManager!!.setIntegerValue(Constant.TRIP_PARENT_ID, tripLogin.payLoad.parentId) //
                                    try {
                                        val sdf = SimpleDateFormat("dd/MM/yyyy")
                                        val sdfend = SimpleDateFormat("dd/MM/yyyy HH:mm:ss")
                                        var strDate: Date? = null
                                        var enddate: Date? = null
                                        strDate = sdf.parse(txt_ticketCretedDate!!.text.toString())
                                        val formattedDate = sdf.format(strDate.time)
                                        enddate = sdfend.parse("$formattedDate 23:59:59")
                                        strDate.time
                                        val jsonObject = JSONObject()
                                        jsonObject.put("vehicle", spinnervehiclename!!.selectedItem)
                                        jsonObject.put("startTime", strDate.time)
                                        jsonObject.put("endTime", enddate.time)
                                        jsonObject.put("parentId", tripLogin.payLoad.parentId)
                                        val gson = Gson()
                                        val searchTripRequest = gson.fromJson(jsonObject.toString(), SearchTripRequest::class.java)
                                        vehicleDetailViewModel.callTripSearch(tripLogin.payLoad.authToken,searchTripRequest)
                                        // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.TRIPSEARCH, jsonObject, null, null)
                                    } catch (e: JSONException) {
                                        e.printStackTrace()
                                    } catch (e: ParseException) {
                                        e.printStackTrace()
                                    }
                                } else {
                                }
                            } catch (e: JsonIOException) {
                                hideOverlay(supportFragmentManager)
                            } catch (e: JSONException) {
                                e.printStackTrace()
                            }
                        }
                    }
                    else if (response.data?.api == ApiRequestReferralCode.TRIPDESTINATIONADDRESS) {
                        val addressResponse =response.data?.addressResponse
                        val Lat =response.data?.lat
                        val Lng =response.data?.long
                        if(addressResponse !=null ){
                            try {
                                if (addressResponse.status.equals("SUCCESS", ignoreCase = true)) {
                                    var i = 0
                                    while (i < tripVehicleList.size) {
                                        if (Lat == tripVehicleList[i].destLat && Lng == tripVehicleList[i].destLong) {
                                            tripVehicleList[i].destinationAddress = addressResponse.payLoad
                                        }
                                        if (Lat == tripVehicleList[i].sourceLat && Lng == tripVehicleList[i].sourceLong) {
                                            tripVehicleList[i].sourceAddress = addressResponse.payLoad
                                        }
                                        i++
                                    }
                                    mAdapter2!!.notifyDataSetChanged()
                                }
                            } catch (e: Exception) {
                            }
                        }
                    }
                    hideOverlay(this!!.supportFragmentManager)
                }
                is Resource1.Error -> {
                    hideOverlay(this!!.supportFragmentManager)
                    ErrorResponseCommonFile(this!!,response.errorData,response.message,this!!.supportFragmentManager)
                
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(this!!.supportFragmentManager)
                }
            }
        })
    }

    var ad_classic: ArrayAdapter<String>? = null
    var mAdapter2: VehicleAdapter? = null
    private fun settripAdapter(tripVehicleList: List<SeachRecord>) {
        mAdapter2 = VehicleAdapter(context!!, this.tripVehicleList, this@VehicleDetailActivity)
        @SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
        recycleviewsearch!!.layoutManager = manager
        recycleviewsearch!!.adapter = mAdapter2
        mAdapter2!!.notifyDataSetChanged()
        //btnAddTrip.setVisibility(View.VISIBLE);
    }

    private fun settripdatabaseAdapter( /*List<TripdatabaseDto> triplistdatabase*/) {
        val mAdapter2 = VehicleAdapterDatabase(context!!, triplistdatabase, this@VehicleDetailActivity)
        @SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
        recycleviewsearch!!.layoutManager = manager
        recycleviewsearch!!.adapter = mAdapter2
        mAdapter2.notifyDataSetChanged()
    }

    var vihicleList: List<Common> = ArrayList()
    var triplistdatabase: List<TripdatabaseDto> = ArrayList()
    lateinit var tripLogin: TripLogin
    lateinit var tripDto: TripDto
    var tripVehicleList: MutableList<SeachRecord> = ArrayList()
    override fun onSuccessResponse(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?) {
        when (api) {
            ApiRequestReferralCode.ACTIVEVEHICLELIST -> try {
                if (jsonArray!!.length() > 0) {
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    vihicleList = gson.fromJson(jsonArray.toString(), userListType)
                    if (vihicleList.size > 0) {
                        val categoryresult = vihicleList //ticketCategoryDto.getSearchResults();
                        val vehicleName = ArrayList<String?>()
                        if (categoryresult.size > 0) {
                            vehicleName.add(Constant.select_vehicle_name)
                            //ticketcategoryId.add("");
                            var i = 0
                            while (i < categoryresult.size) {
                                vehicleName.add(categoryresult[i].selectionvalue)
                                i++
                            }
                            val vehicleAdapter: ArrayAdapter<String> = ArrayAdapter<String>(context!!, android.R.layout.simple_spinner_item, vehicleName)
                            vehicleAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                            spinnervehiclename!!.adapter = vehicleAdapter
                        }
                    }
                }
            } catch (e: NumberFormatException) {
            } catch (e: JsonIOException) {
                hideOverlay(supportFragmentManager)
            }
            ApiRequestReferralCode.TRIPBYFILTER -> try {
                if (jsonArray!!.length() > 0) {
                    layout_list!!.visibility = View.VISIBLE
                    layout_nodata!!.visibility = View.GONE
                    btnAddTrip!!.visibility = View.VISIBLE
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<TripdatabaseDto?>?>() {}.type
                    triplistdatabase = gson.fromJson(jsonArray.toString(), userListType)
                    if (triplistdatabase.size > 0) {
                        settripdatabaseAdapter()
                    }
                } else {
                    btnAddTrip!!.visibility = View.GONE
                    layout_list!!.visibility = View.GONE
                    layout_nodata!!.visibility = View.VISIBLE
                }
            } catch (e: NumberFormatException) {
            } catch (e: JsonIOException) {
                hideOverlay(supportFragmentManager)
            }
            ApiRequestReferralCode.TRIPLOGIN -> {
                hideOverlay(supportFragmentManager)
                try {
                    if (jobject!!.getString(ApiConstant.STATUS).equals("SUCCESS", ignoreCase = true)) {
                        val gson = Gson()
                        tripLogin = gson.fromJson(jobject.toString(), TripLogin::class.java)
                        sharedPreferenceManager!!.setStringValue(Constant.TRIP_AUTHTOCKEN, tripLogin.payLoad.authToken) //
                        sharedPreferenceManager!!.setIntegerValue(Constant.TRIP_PARENT_ID, tripLogin.payLoad.parentId) //
                        try {
                            val sdf = SimpleDateFormat("dd/MM/yyyy")
                            val sdfend = SimpleDateFormat("dd/MM/yyyy HH:mm:ss")
                            var strDate: Date? = null
                            var enddate: Date? = null
                            strDate = sdf.parse(txt_ticketCretedDate!!.text.toString())
                            val formattedDate = sdf.format(strDate.time)
                            enddate = sdfend.parse("$formattedDate 23:59:59")
                            strDate.time
                            val jsonObject = JSONObject()
                            jsonObject.put("vehicle", spinnervehiclename!!.selectedItem)
                            jsonObject.put("startTime", strDate.time)
                            jsonObject.put("endTime", enddate.time)
                            jsonObject.put("parentId", tripLogin.payLoad.parentId)
                            val gson = Gson()
                            val searchTripRequest = gson.fromJson(jsonObject.toString(), SearchTripRequest::class.java)
                           vehicleDetailViewModel.callTripSearch(tripLogin.payLoad.authToken,searchTripRequest)
                           // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.TRIPSEARCH, jsonObject, null, null)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        } catch (e: ParseException) {
                            e.printStackTrace()
                        }
                    } else {
                    }
                } catch (e: JsonIOException) {
                    hideOverlay(supportFragmentManager)
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            }
            /*ApiRequestReferralCode.TRIPSEARCH -> {
                hideOverlay(supportFragmentManager)
                try {
                    if (jobject!!.getString(ApiConstant.STATUS).equals("SUCCESS", ignoreCase = true)) {
                        val gson = Gson()
                        tripDto = gson.fromJson(jobject.toString(), TripDto::class.java)
                        if (tripDto.payLoad.size > 0) {
                            if (tripDto.payLoad[0].records.size > 0) {
                                var isTripPresent = false
                                val classificationsResult = tripDto.payLoad[0].records
                                var i = 0
                                while (i < classificationsResult.size) {
                                    if (classificationsResult[i].tripId != null) {
                                        tripVehicleList.add(classificationsResult[i])
                                        isTripPresent = true
                                        RestLatLongCall.instance.postServerJsonResponse(Request.Method.GET, context!!, ApiRequestReferralCode.TRIPDESTINATIONADDRESS, null, classificationsResult[i].sourceLat, classificationsResult[i].sourceLong, null, null)
                                        RestLatLongCall.instance.postServerJsonResponse(Request.Method.GET, context!!, ApiRequestReferralCode.TRIPDESTINATIONADDRESS, null, classificationsResult[i].destLat, classificationsResult[i].destLong, null, null)
                                    }
                                    i++
                                }
                                settripAdapter(tripVehicleList)
                                if (isTripPresent) {
                                    btnAddTrip!!.visibility = View.VISIBLE
                                    layout_list!!.visibility = View.VISIBLE
                                    layout_nodata!!.visibility = View.GONE
                                } else {
                                    btnAddTrip!!.visibility = View.GONE
                                    layout_list!!.visibility = View.GONE
                                    layout_nodata!!.visibility = View.VISIBLE
                                }
                            } else {
                                btnAddTrip!!.visibility = View.GONE
                                layout_list!!.visibility = View.GONE
                                layout_nodata!!.visibility = View.VISIBLE
                            }
                        }
                        hideOverlay(supportFragmentManager)
                    } else if (jobject.getString(ApiConstant.STATUS).equals("FAILURE", ignoreCase = true)) {
                        btnAddTrip!!.visibility = View.GONE
                        layout_list!!.visibility = View.GONE
                        layout_nodata!!.visibility = View.VISIBLE
                    }
                } catch (e: JsonIOException) {
                    hideOverlay(supportFragmentManager)
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            }*/

            else -> {}
        }
    }

    override fun onSuccessResponse(api: ApiRequestReferralCode?, Lat: Double?, Lng: Double?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?) {
        when (api) {
            ApiRequestReferralCode.TRIPDESTINATIONADDRESS -> try {
                if (jobject!!.getString(ApiConstant.STATUS).equals("SUCCESS", ignoreCase = true)) {
                    var i = 0
                    while (i < tripVehicleList.size) {
                        if (Lat == tripVehicleList[i].destLat && Lng == tripVehicleList[i].destLong) {
                            tripVehicleList[i].destinationAddress = jobject.getString("payLoad")
                        }
                        if (Lat == tripVehicleList[i].sourceLat && Lng == tripVehicleList[i].sourceLong) {
                            tripVehicleList[i].sourceAddress = jobject.getString("payLoad")
                        }
                        
                        i++
                    }
                    mAdapter2!!.notifyDataSetChanged()
                }
            } catch (e: Exception) {
            }

            else -> {}
        }
    }

    override fun onErrorResponse(api: ApiRequestReferralCode?, error: String?, fragmentCommunicator: OnFragmentCommunicator?) {
        var jsonObject1: JSONObject? = null
        try {
            jsonObject1 = JSONObject(error)
            if (jsonObject1.has("apierror")) {
                jsonObject1 = JSONObject(jsonObject1.getString("apierror"))
                // fragmentCommunicator.OnComminicateErrorListner(api, jsonObject1, "");
            } else if (jsonObject1.has("message")) {
                if (jsonObject1.getString("message").contains("The Token has expired")) {
                    showToastOverlay(supportFragmentManager, jsonObject1.getString("message") + "!please Login Again!", R.mipmap.error_icon)
                    Thread.sleep(1000)
                    val i = Intent(context, LoginNewActivity::class.java)
                    i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(i)
                    finish()

                    //loginActivity
                } else if (jsonObject1.getString("message").contains("JWT expired at")) {
                    showToastOverlay(supportFragmentManager, jsonObject1.getString("message") + "!please Login Again!", R.mipmap.error_icon)
                    Thread.sleep(1000)
                    val i = Intent(context, LoginNewActivity::class.java)
                    i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(i)
                    finish()
                } else {
                    fragmentCommunicator!!.OnComminicateErrorListner(api, jsonObject1, "")
                }
            } else if (jsonObject1.has("statusCode")) {
                fragmentCommunicator!!.OnComminicateErrorListner(api, jsonObject1, "")
            } else {
                fragmentCommunicator!!.OnComminicateErrorListner(api, null, error)
            }
        } catch (e: JSONException) {
            e.printStackTrace()
        } catch (e: InterruptedException) {
            e.printStackTrace()
        }
    }

    override fun onClick(v: View) {
        when (v.id) {
            R.id.btnSearch -> {
                if (spinnervehiclename!!.selectedItemPosition <= 0) {
                    Toast.makeText(context, "select Vehicle!", Toast.LENGTH_SHORT).show()
                    return
                }
                if (txt_ticketCretedDate!!.text.toString().equals("Created Date Time", ignoreCase = true)) {
                    Toast.makeText(context, "select Created Date Time!", Toast.LENGTH_SHORT).show()
                    return
                }
                val sdf = SimpleDateFormat("dd/MM/yyyy")
                val sdfend = SimpleDateFormat("dd/MM/yyyy HH:mm:ss")
                var strDate: Date? = null
                var enddate: Date? = null
                var currentDate: Date? = null
                try {
                    strDate = sdf.parse(txt_ticketCretedDate!!.text.toString())
                    val formattedDate = sdf.format(strDate.time)
                    enddate = sdfend.parse("$formattedDate 23:59:59")
                    strDate.time
                    currentDate = sdf.parse(currentDate())
                    if (currentDate.after(strDate)) {
                        //oudate
                        try {
                            val jsonObject = JSONObject()
                            jsonObject.put("vehicleNo", spinnervehiclename!!.selectedItem)
                            jsonObject.put("startTime", strDate.time)
                            jsonObject.put("endTime", enddate.time)
                            val gson = Gson()
                            val tripByFilterRequest = gson.fromJson(jsonObject.toString(), TripByFilterRequest::class.java)
                            vehicleDetailViewModel.callTripByFilter(tripByFilterRequest)
                           // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.TRIPBYFILTER, "", jsonObject, null, null)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                    } else {
                        //indate
                        val jsonObject = JSONObject()
                        try {
                            jsonObject.put("emailId", "jitendra.dubey@aurionpro.com")
                            jsonObject.put("password", "959444170")
                            val gson = Gson()
                            val loginTripRequest = gson.fromJson(jsonObject.toString(), LoginTripRequest::class.java)
                            vehicleDetailViewModel.callTripLogin(loginTripRequest)
                           // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.TRIPLOGIN, jsonObject, null, null)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                    }
                } catch (e: ParseException) {
                    e.printStackTrace()
                }
            }
            R.id.btnAddTrip -> try {
                val sdf1 = SimpleDateFormat("dd/MM/yyyy")
                // SimpleDateFormat sdfend1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                var strDate1: Date? = null
                // Date enddate1 = null;
                var currentDate1: Date? = null
                strDate1 = sdf1.parse(txt_ticketCretedDate!!.text.toString())

                //String formattedDate = sdf1.format(strDate1.getTime());
                //enddate1 = sdfend1.parse(formattedDate + " 23:59:59");
                // strDate1.getTime();
                currentDate1 = sdf1.parse(currentDate())
                if (currentDate1.after(strDate1)) {
                    try {
                        if (selectedIdkArr != null && selectedIdkArr!!.size > 0) {
                            val ticketArr = ArrayList<String?>()
                            var i = 0
                            while (i < selectedIdkArr!!.size) {
                                ticketArr.add(ticketNo)
                                i++
                            }
                            if (ticketId != 0) {
                                val message = ""
                                val intent = Intent()
                                intent.putExtra("IDs", selectedIdkArr)
                                intent.putExtra("TICKETS", ticketArr)
                                intent.putExtra("TICKETNID", ticketId)
                                intent.putExtra("CURRENTDATE", false)
                                setResult(CameraUtils.VEHICLE_PAGE_REQUEST_CODE, intent)
                                finish() //finishing activity

                                /*JSONArray list = new JSONArray(selectedIdkArr);
                                    JSONArray tickets = new JSONArray(ticketArr);
                                    JSONObject jsonObject = new JSONObject();
                                    jsonObject.put("idList", list);
                                    jsonObject.put("ticketNo", tickets);
                                    jsonObject.put("ticketId", ticketId);
*/
                                // RestApiJsonCall.getInstance().postServerJsonResponse(Request.Method.PUT, context, ApiRequestReferralCode.UPDATEATRIP, jsonObject, null, null);
                            } else {
                            }
                        } else {
                            Snackbar.make(v, "Select Trip!", Snackbar.LENGTH_LONG)
                                    .setAction("Action", null).show()
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                } else {
                    if (selectedRecordskArr != null && selectedRecordskArr!!.size > 0) {
                        val intent = Intent()
                        intent.putExtra("IDs", selectedRecordskArr)
                        intent.putExtra("VEHICLENO", spinnervehiclename!!.selectedItem as String)
                        intent.putExtra("CURRENTDATE", true)
                        setResult(CameraUtils.VEHICLE_PAGE_REQUEST_CODE, intent)
                        finish() //finishing activity
                    } else {
                        Snackbar.make(v, "Select Trip!", Snackbar.LENGTH_LONG)
                                .setAction("Action", null).show()
                    }
                }
            } catch (e: Exception) {
            }
            R.id.txt_ticketCretedDate -> {
                ////////////////////////////////////////////////////
                // hideKeyboard();
                val mYear: Int
                val mMonth: Int
                val mDay: Int
                val mhh: Int
                val mMM: Int
                val mss: Int
                // Get Current Date
                val c = Calendar.getInstance()
                mYear = c[Calendar.YEAR]
                mMonth = c[Calendar.MONTH]
                mDay = c[Calendar.DAY_OF_MONTH]
                mhh = c[Calendar.HOUR_OF_DAY]
                mMM = c[Calendar.MINUTE]
                mss = c[Calendar.SECOND]
                //////
                val datePickerDialog1 = DatePickerDialog(context!!, R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                    val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year + " " + mhh + ":" + mMM + ":" + mss
                    txt_ticketCretedDate?.text = entereddob
                    txt_ticketCretedDate?.hint = null
                    txt_ticketCretedDate?.hint = c.timeInMillis.toString() + ""
                }, mYear, mMonth, mDay)
                datePickerDialog1.show()
            }
        }
    }

    var selectedIdkArr: ArrayList<Int>? = null
    override fun itemChecked(IdsArr: ArrayList<Int>) {
        if (IdsArr != null) {
            selectedIdkArr = IdsArr
            //selectedIdkArr = IdsArr.toArray(selectedIdkArr);
            //str_array=IdsArr.toArray(new String[0]);
            // Log.e("gfg",selectedIdkArr.toString());
        }
    }

    var selectedRecordskArr: ArrayList<SeachRecord>? = null
    override fun itemLiveCheck(IdsArr: ArrayList<SeachRecord>) {
        selectedRecordskArr = IdsArr
    }
}