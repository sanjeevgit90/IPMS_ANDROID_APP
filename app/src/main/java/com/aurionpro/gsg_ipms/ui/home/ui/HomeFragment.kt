package com.aurionpro.gsg_ipms.ui.home.ui

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.DisplayMetrics
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.android.volley.Request
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.ItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.dashboard.DashboardAssetCountDto
import com.aurionpro.gsg_ipms.model.menu.DashboardCountDto
import com.aurionpro.gsg_ipms.model.menu.MenuDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.RestApiJsonArrayCall.Companion.instance
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.home.Menudapter
import com.aurionpro.gsg_ipms.ui.home.repository.DashboardRepository
import com.aurionpro.gsg_ipms.ui.home.viewmodel.DashboardViewModel
import com.aurionpro.gsg_ipms.ui.home.viewmodel.ViewModelProviderFactory
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

class HomeFragment : Fragment(), View.OnClickListener, ItemClickListener {
    private var mClss: Class<*>? = null
    private var navController: NavController? = null
    //private TextView txt_loginuser;
    var sharedPreferenceManager: SharedPreferenceManager? = null
    private var POrecycleviewsearch /*,RCrecycleviewsearch*/: RecyclerView? = null
    private var swipeRefreshLayout: SwipeRefreshLayout? = null
    private var mPOAdapter: Menudapter? = null
    private val mRCAdapter: Menudapter? = null
    private var height = 0
    private var menuDtos: List<MenuDto>? = null
    private var   /*rc_task_layout,*/po_task_layout: LinearLayout? = null
    private var layout_nodata_found: LinearLayout? = null

    // private TextView txtrcMenu,txtrcCount,txtpoMenu,txtpoCount;
    private var txttotalpo_approved: TextView? = null
    private var txttotalpo_pending: TextView? = null
    private var txttotalrc_approved: TextView? = null
    private var txttotalrc_pending: TextView? = null
    private var txttotal_vendor_invoice_approved: TextView? = null
    private var txttotal_vendor_invoice_pending: TextView? = null
    private var txttotal_asset_uploaded_approved: TextView? = null
    private lateinit var dahshboardViewmodel:DashboardViewModel

    /*txttotal_asset_uploaded_pending,*/
    private var txttotal_ticket_raises_approved /*,txttotal_ticket_raises_pending*/: TextView? = null

    @SuppressLint("WrongConstant")
    override fun onCreateView(inflater: LayoutInflater,
                              container: ViewGroup?, savedInstanceState: Bundle?): View? {
        /*homeViewModel =
                ViewModelProviders.of(this).get(HomeViewModel.class);*/
        val root = inflater.inflate(R.layout.fragment_home, container, false)
        sharedPreferenceManager = SharedPreferenceManager.instance
        //rc_task_layout = (LinearLayout) root.findViewById(R.id.rc_task_layout);
        po_task_layout = root.findViewById<View>(R.id.po_task_layout) as LinearLayout
        /*txtrcMenu = (TextView) root.findViewById(R.id.txtrcMenu);
        txtrcCount = (TextView) root.findViewById(R.id.txtrcCount);
        txtpoMenu = (TextView) root.findViewById(R.id.txtpoMenu);
        txtpoCount = (TextView) root.findViewById(R.id.txtpoCount);*/layout_nodata_found = root.findViewById<View>(R.id.layout_nodata_found) as LinearLayout
        txttotalpo_approved = root.findViewById<View>(R.id.txttotalpo_approved) as TextView
        txttotalpo_pending = root.findViewById<View>(R.id.txttotalpo_pending) as TextView
        txttotalrc_approved = root.findViewById<View>(R.id.txttotalrc_approved) as TextView
        txttotalrc_pending = root.findViewById<View>(R.id.txttotalrc_pending) as TextView
        txttotal_vendor_invoice_approved = root.findViewById<View>(R.id.txttotal_vendor_invoice_approved) as TextView
        txttotal_vendor_invoice_pending = root.findViewById<View>(R.id.txttotal_vendor_invoice_pending) as TextView
        txttotal_asset_uploaded_approved = root.findViewById<View>(R.id.txttotal_asset_uploaded_approved) as TextView
        // txttotal_asset_uploaded_pending = (TextView) root.findViewById(R.id.txttotal_asset_uploaded_pending);
        txttotal_ticket_raises_approved = root.findViewById<View>(R.id.txttotal_ticket_raises_approved) as TextView
        // txttotal_ticket_raises_pending = (TextView) root.findViewById(R.id.txttotal_ticket_raises_pending);
        val displaymetrics = DisplayMetrics()
        activity!!.windowManager.defaultDisplay.getMetrics(displaymetrics)
        height = displaymetrics.heightPixels //remove user name display space
        height = height - (MainActivity.height * 3 + 10)
        height =  /*displaymetrics.heightPixels*/height / 3
        height = height - Utility.dpToPx(31, activity)
        height = height + 2
        POrecycleviewsearch = root.findViewById<View>(R.id.POrecycleviewsearch) as RecyclerView
        // RCrecycleviewsearch = (RecyclerView) root.findViewById(R.id.RCrecycleviewsearch);
        swipeRefreshLayout = root.findViewById<View>(R.id.swipeRefreshLayout) as SwipeRefreshLayout
        list
        val manager1 = LinearLayoutManager(activity, LinearLayout.VERTICAL, false)
        POrecycleviewsearch!!.layoutManager = manager1
        swipeRefreshLayout!!.setOnRefreshListener {
            refreshItems()
        }
        return root
    }

    private fun refreshItems() {
        poTaskCountDto = ArrayList()
        //  rcTaskCountDto = new ArrayList<DashboardCountDto>();;
        swipeRefreshLayout!!.isRefreshing = true
        swipeRefreshLayout!!.isEnabled = false
        menuDtos = ArrayList()
        list
        dahshboardViewmodel.callTasknDashboardCount()
        //dahshboardViewmodel.callDashboardCount()
       // instance.postServerJsonResponse(Request.Method.GET, activity!!, ApiRequestReferralCode.GETPOTASKCOUNT, "", null, onFragmentCommunicator, fragmentManager)
       // instance.postServerJsonResponse(Request.Method.GET, activity!!, ApiRequestReferralCode.GET_DASHBOARD_COUNT, "", null, onFragmentCommunicator, fragmentManager)
    }

    fun onItemsLoadComplete() {
        try {
            swipeRefreshLayout!!.isEnabled = true
            swipeRefreshLayout!!.isRefreshing = false
        } catch (e: Exception) {
        }
    }

    private val list: Unit
        private get() {
            mPOAdapter = Menudapter(activity, height, poTaskCountDto, this, 0)
            POrecycleviewsearch!!.adapter = mPOAdapter
            mPOAdapter!!.notifyDataSetChanged()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
        menuDtos = ArrayList()
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        navController = Navigation.findNavController(view)
        poTaskCountDto = ArrayList()
        val dashboardRepository =DashboardRepository(activity!!)
        val viewmodelProviderFactory =ViewModelProviderFactory(activity!!,dashboardRepository)
        dahshboardViewmodel = ViewModelProvider(this,viewmodelProviderFactory).get(DashboardViewModel::class.java)
        dahshboardViewmodel.callTasknDashboardCount()
        //dahshboardViewmodel.callDashboardCount()
        //instance.postServerJsonResponse(Request.Method.GET, activity!!, ApiRequestReferralCode.GETPOTASKCOUNT, "", null, onFragmentCommunicator, fragmentManager)
       // instance.postServerJsonResponse(Request.Method.GET, activity!!, ApiRequestReferralCode.GET_DASHBOARD_COUNT, "", null, onFragmentCommunicator, fragmentManager)
        dahshboardViewmodel.common.observe(viewLifecycleOwner, androidx.lifecycle.Observer{ response ->
            when (response) {
                is Resource1.Success -> {
                    Utility.hideOverlay(activity!!.supportFragmentManager)
                    Log.d("TAG", "POTasjCOUNTF ${response.data?.api}")
                    if (response.data?.api == ApiRequestReferralCode.GETPOTASKCOUNT) {
                        val poobj = response.data?.dashboardCountDto
                       Log.d("TAG", "POTasjCOUNT $poobj")
                        if (poobj != null) {
                                onItemsLoadComplete()
                                try {
                                   // val gson = Gson()
                                   // val userListType = object : TypeToken<ArrayList<DashboardCountDto?>?>() {}.type
                                    poTaskCountDto = poobj//gson.fromJson(jsonArray.toString(), userListType)
                                    if (poTaskCountDto.size == 0) {
                                    } else if (poTaskCountDto.size > 0) {
                                        POrecycleviewsearch!!.visibility = View.VISIBLE
                                        layout_nodata_found!!.visibility = View.GONE
                                    }
        
                                    mPOAdapter = Menudapter(activity, 0, poTaskCountDto, object : ItemClickListener {
                                        override fun itemClicked(masterSearch1: Any?) {
                
                                            val masterSearch = masterSearch1 as DashboardCountDto
                                            val stagename = masterSearch.approvalLevel
                                            if (!stagename.equals("", ignoreCase = true)) {
                                                val bundle = Bundle()
                                                bundle.putString(Constant.ARG_PARAM1, stagename)
                                                navController!!.navigate(R.id.action_navigation_home_to_POApprovalTasklFragment2, bundle)
                                            } else {
                                            }
                
                                        }
                                    }, 0)
        
                                    POrecycleviewsearch!!.adapter = mPOAdapter
                                    mPOAdapter!!.notifyDataSetChanged()
                                } catch (e: NumberFormatException) {
                                } catch (e: JsonIOException) {
                                    Utility.hideOverlay(fragmentManager)
                                }
                            
                        }
                        // Log.d("TAG", "onViewCreated: Response $list")
                    }
                    else if (response.data?.api == ApiRequestReferralCode.GET_DASHBOARD_COUNT) {
                        val poobj = response.data?.dashboardAssetCountDto
                        
                            if (poobj != null) {
                                onItemsLoadComplete()
                                try {
                                   // val gson = Gson()
                                    //val userListType = object : TypeToken<ArrayList<DashboardAssetCountDto?>?>() {}.type
                                    AssetCountDto = poobj//gson.fromJson(jsonArray.toString(), userListType)
                                    if (AssetCountDto.size == 0) {
                                        POrecycleviewsearch!!.visibility = View.GONE
                                        layout_nodata_found!!.visibility = View.VISIBLE
                                    } else if (AssetCountDto.size > 0) {
                                        POrecycleviewsearch!!.visibility = View.VISIBLE
                                        layout_nodata_found!!.visibility = View.GONE
                                        txttotalpo_approved!!.text = AssetCountDto[0].approvedpo.toString() + ""
                                        txttotalpo_pending!!.text = AssetCountDto[0].pendingpo.toString() + ""
                                        txttotalrc_approved!!.text = AssetCountDto[0].approvedrc.toString() + ""
                                        txttotalrc_pending!!.text = AssetCountDto[0].pendingrc.toString() + ""
                                        txttotal_vendor_invoice_approved!!.text = AssetCountDto[0].approvedprs.toString() + ""
                                        txttotal_vendor_invoice_pending!!.text = AssetCountDto[0].pendingprs.toString() + ""
                                        txttotal_asset_uploaded_approved!!.text = AssetCountDto[0].assets.toString() + ""
                                        txttotal_ticket_raises_approved!!.text = AssetCountDto[0].tickets.toString() + ""
                                    }
        
                                    mPOAdapter = Menudapter(activity, 0, poTaskCountDto, object : ItemClickListener {
                                        override fun itemClicked(masterSearch1: Any?) {
                
                                            val masterSearch = masterSearch1 as DashboardCountDto
                                            val stagename = masterSearch.approvalLevel
                                            if (!stagename.equals("", ignoreCase = true)) {
                                                val bundle = Bundle()
                                                bundle.putString(Constant.ARG_PARAM1, stagename)
                                                navController!!.navigate(R.id.action_navigation_home_to_POApprovalTasklFragment2, bundle)
                                            } else {
                                            }
                
                                        }
                                    }, 0)
                                    POrecycleviewsearch!!.adapter = mPOAdapter
                                    mPOAdapter!!.notifyDataSetChanged()
                                } catch (e: NumberFormatException) {
                                } catch (e: JsonIOException) {
                                    Utility.hideOverlay(fragmentManager)
                                }
                            }
                        
                        // Log.d("TAG", "onViewCreated: Response $list")
                    }
                    Utility.hideOverlay(activity!!.supportFragmentManager)
                }
                is Resource1.Error -> {
                    Utility.hideOverlay(activity!!.supportFragmentManager)
                    ErrorResponseCommonFile(activity!!,response.errorData,response.message,activity!!.supportFragmentManager)
                }
                is Resource1.Loading -> {
                   Utility.showOverlay(activity!!.supportFragmentManager)
                }
            }
        })
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        if (savedInstanceState != null) {
        }
    }

    override fun itemClicked(masterSearch1: Any?) {
        val masterSearch = masterSearch1 as DashboardCountDto
        val stagename = masterSearch.approvalLevel
        if (!stagename.equals("", ignoreCase = true)) {
            val bundle = Bundle()
            bundle.putString(Constant.ARG_PARAM1, stagename)
            navController!!.navigate(R.id.action_navigation_home_to_POApprovalTasklFragment2, bundle)
        } else {
        }
    }
    override fun onClick(v: View) {
        when (v.id) {
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
        when (requestCode) {
            ZXING_CAMERA_PERMISSION -> {
                if (grantResults.size > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    if (mClss != null) {
                        val intent = Intent(activity, mClss)
                        startActivity(intent)
                    }
                } else {
                    Toast.makeText(activity, "Please grant camera permission to use the QR Scanner", Toast.LENGTH_SHORT).show()
                }
                return
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 23) {
            if (resultCode == Activity.RESULT_OK) {
                val position = data!!.getIntExtra("result", 0)
                try {
                
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
            if (resultCode == Activity.RESULT_CANCELED) {
                //Write your code if there's no result
            }
        }
    }

    var poTaskCountDto: List<DashboardCountDto> = ArrayList()
    var AssetCountDto: List<DashboardAssetCountDto> = ArrayList()

    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
              /*  ApiRequestReferralCode.GETPOTASKCOUNT -> {
                    onItemsLoadComplete()
                    try {
                        val gson = Gson()
                        val userListType = object : TypeToken<ArrayList<DashboardCountDto?>?>() {}.type
                        poTaskCountDto = gson.fromJson(jsonArray.toString(), userListType)
                        if (poTaskCountDto.size == 0) {
                        } else if (poTaskCountDto.size > 0) {
                            POrecycleviewsearch!!.visibility = View.VISIBLE
                            layout_nodata_found!!.visibility = View.GONE
                        }
                        
                        mPOAdapter = Menudapter(activity, 0, poTaskCountDto, object : ItemClickListener {
                            override fun itemClicked(masterSearch1: Any?) {

                                val masterSearch = masterSearch1 as DashboardCountDto
                                val stagename = masterSearch.approvalLevel
                                if (!stagename.equals("", ignoreCase = true)) {
                                    val bundle = Bundle()
                                    bundle.putString(Constant.ARG_PARAM1, stagename)
                                    navController!!.navigate(R.id.action_navigation_home_to_POApprovalTasklFragment2, bundle)
                                } else {
                                }

                            }
                        }, 0)

                        POrecycleviewsearch!!.adapter = mPOAdapter
                        mPOAdapter!!.notifyDataSetChanged()
                    } catch (e: NumberFormatException) {
                    } catch (e: JsonIOException) {
                        Utility.hideOverlay(fragmentManager)
                    }
                }
                ApiRequestReferralCode.GET_DASHBOARD_COUNT -> {
                    onItemsLoadComplete()
                    try {
                        val gson = Gson()
                        val userListType = object : TypeToken<ArrayList<DashboardAssetCountDto?>?>() {}.type
                        AssetCountDto = gson.fromJson(jsonArray.toString(), userListType)
                        if (AssetCountDto.size == 0) {
                            POrecycleviewsearch!!.visibility = View.GONE
                            layout_nodata_found!!.visibility = View.VISIBLE
                        } else if (AssetCountDto.size > 0) {
                            POrecycleviewsearch!!.visibility = View.VISIBLE
                            layout_nodata_found!!.visibility = View.GONE
                            txttotalpo_approved!!.text = AssetCountDto[0].approvedpo.toString() + ""
                            txttotalpo_pending!!.text = AssetCountDto[0].pendingpo.toString() + ""
                            txttotalrc_approved!!.text = AssetCountDto[0].approvedrc.toString() + ""
                            txttotalrc_pending!!.text = AssetCountDto[0].pendingrc.toString() + ""
                            txttotal_vendor_invoice_approved!!.text = AssetCountDto[0].approvedprs.toString() + ""
                            txttotal_vendor_invoice_pending!!.text = AssetCountDto[0].pendingprs.toString() + ""
                            txttotal_asset_uploaded_approved!!.text = AssetCountDto[0].assets.toString() + ""
                            txttotal_ticket_raises_approved!!.text = AssetCountDto[0].tickets.toString() + ""
                        }
                        
                        mPOAdapter = Menudapter(activity, 0, poTaskCountDto, object : ItemClickListener {
                            override fun itemClicked(masterSearch1: Any?) {

                                val masterSearch = masterSearch1 as DashboardCountDto
                                val stagename = masterSearch.approvalLevel
                                if (!stagename.equals("", ignoreCase = true)) {
                                    val bundle = Bundle()
                                    bundle.putString(Constant.ARG_PARAM1, stagename)
                                    navController!!.navigate(R.id.action_navigation_home_to_POApprovalTasklFragment2, bundle)
                                } else {
                                }

                            }
                        }, 0)
                        POrecycleviewsearch!!.adapter = mPOAdapter
                        mPOAdapter!!.notifyDataSetChanged()
                    } catch (e: NumberFormatException) {
                    } catch (e: JsonIOException) {
                        Utility.hideOverlay(fragmentManager)
                    }
                }*/
				else -> {}
			}
        }

        override fun OnComminicateErrorListner(api: ApiRequestReferralCode?, jsonObject: JSONObject?, error: String?) {
            try {
                if (jsonObject!!.has("status")) {
                    if (jsonObject.getString("status").equals(ApiConstant.NOT_FOUND, ignoreCase = true)) {
                       
                        Utility.showToastOverlay(activity!!.supportFragmentManager, jsonObject.getString("message"), R.mipmap.error_icon)
                    } else {
                        Utility.showToastOverlay(activity!!.supportFragmentManager, jsonObject.getString("message"), R.mipmap.error_icon)
                    }
                } else if (jsonObject.has("statusCode")) {
                    val jsonArray = JSONArray(jsonObject.getString("errorDetail"))
                    if (jsonArray is JSONArray) {
                        var errors = ""
                        for (i in 0 until jsonArray.length()) {
                            errors += jsonArray[i].toString()
                        }
                        Utility.showToastOverlay(activity!!.supportFragmentManager, errors, R.mipmap.error_icon)
                    } else {
                        Utility.showToastOverlay(activity!!.supportFragmentManager, jsonObject.getString("errorDetail"), R.mipmap.error_icon)
                    }
                } else {
                    Utility.showToastOverlay(activity!!.supportFragmentManager, error, R.mipmap.error_icon)
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }
    }

    companion object {
        private const val ZXING_CAMERA_PERMISSION = 1
    }
}