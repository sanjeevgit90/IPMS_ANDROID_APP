package com.aurionpro.gsg_ipms.ui.home.ui

import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.app.Dialog
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.text.TextUtils
import android.util.Log
import android.view.*
import android.view.animation.*
import android.widget.*
import android.widget.AdapterView.OnItemSelectedListener
import android.widget.ExpandableListView.OnGroupExpandListener
/*import androidmads.library.qrgenearator.BuildConfig.DEBUG
import androidmads.library.qrgenearator.BuildConfig.VERSION_CODE
import androidmads.library.qrgenearator.BuildConfig.VERSION_NAME*/
import com.aurionpro.gsg_ipms.BuildConfig.DEBUG
import com.aurionpro.gsg_ipms.BuildConfig.VERSION_CODE
import com.aurionpro.gsg_ipms.BuildConfig.VERSION_NAME
import androidx.appcompat.app.ActionBar
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.ViewModelProvider
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.android.volley.Request
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.ui.change_password.ui.ChangePasswordActivity
import com.aurionpro.gsg_ipms.adapter1.DistrictAdapter
import com.aurionpro.gsg_ipms.adapter1.ExpandableListNewAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.database.DatabaseHelper
import com.aurionpro.gsg_ipms.interfaces.FragmentRefreshListener
import com.aurionpro.gsg_ipms.interfaces.NotificationCountEventListner
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.MenuModel
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.network.*
import com.aurionpro.gsg_ipms.network.RestApiJsonCall.Companion.instance
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.service.Config
import com.aurionpro.gsg_ipms.service.NotificationUtils
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.LoginRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.LoginVieModelProviderFactory
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.LoginViewModel
import com.aurionpro.gsg_ipms.ui.home.data.request.MobilekeyRequest
import com.aurionpro.gsg_ipms.ui.home.repository.MainActivityRepository
import com.aurionpro.gsg_ipms.ui.home.viewmodel.MainActivityViewModel
import com.aurionpro.gsg_ipms.ui.home.viewmodel.ManiActivtyProviderFactory
import com.aurionpro.gsg_ipms.ui.login.ui.LoginNewActivity
import com.aurionpro.gsg_ipms.utility.*
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.google.gson.Gson
import com.google.gson.JsonIOException
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity(), RestApiJsonArrayCall.VolleyCallback, RestApiJsonCall.VolleyCallback, RestApiStringCall.VolleyCallback, NotificationCountEventListner {
    private var mAppBarConfiguration: AppBarConfiguration? = null
    private var databaseHelper: DatabaseHelper? = null
    private lateinit var context: Context
    private var RegId: String? = null
    var fragmentRefreshListener: FragmentRefreshListener? = null
    private lateinit var sharedPreferenceManager: SharedPreferenceManager
    private var mRegistrationBroadcastReceiver: BroadcastReceiver? = null

    // Navigation menu
    // SublimeNavigationView snv;
    private var mActionBar: ActionBar? = null
    private val toggle: ActionBarDrawerToggle? = null
    private var layout_sppiner_district: LinearLayout? = null
    private var spinnerDistrict: Spinner? = null
    private var drawer: DrawerLayout? = null
    var isRoot = true
    private val fragmentManager: FragmentManager? = null
    private var toolbar: Toolbar? = null

    //firebase config
    var appUpdateDialog: AppUpdateDialog? = null
    var mFirebaseRemoteConfig: FirebaseRemoteConfig? = null

    //////////////////////////////
    private var expandableListAdapter: ExpandableListAdapter? = null
    private lateinit var expandableListView: ExpandableListView
    private val headerList: MutableList<MenuModel> = ArrayList()
    private val childList = HashMap<MenuModel, List<MenuModel>?>()
    private var txt_useremail: TextView? = null
    private var txt_username: TextView? = null
    private var notification_count: TextView? = null
    private var txt_version: TextView? = null
    private var imageView: ImageView? = null
    private var layout_notification: FrameLayout? = null

    /////////////////////////////
    private var navController: NavController? = null
    private lateinit var mainActivityViewModel: MainActivityViewModel

    @SuppressLint("RestrictedApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        sharedPreferenceManager = SharedPreferenceManager.instance!!
        mActionBar = supportActionBar
        context = this
        databaseHelper = DatabaseHelper.getInstance(context)
        drawer = findViewById(R.id.drawer_layout)
        val navigationView = findViewById<NavigationView>(R.id.nav_view)
        val navigationbottomView = findViewById<BottomNavigationView>(R.id.nav_botton_view)
        val header = navigationView.getHeaderView(0)
        txt_useremail = header.findViewById<View>(R.id.txt_useremail) as TextView
        txt_version = header.findViewById<View>(R.id.txt_version) as TextView
        txt_username = header.findViewById<View>(R.id.txt_username) as TextView
        imageView = header.findViewById<View>(R.id.imageView) as ImageView
        layout_notification = findViewById<View>(R.id.layout_notification) as FrameLayout
        notification_count = findViewById<View>(R.id.notification_count) as TextView
        val fistname = sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_NAME, "")
        val lastname = sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_LASTNAME, "")
        txt_username!!.text = "$fistname $lastname"
        val versionCode = VERSION_CODE
        val versionName = VERSION_NAME
        if (DEBUG) {
            txt_version!!.text = "V-$versionName"
            checkAppUpdate()
            FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true)
            // Set a key to a string.
            //FirebaseCrashlytics.getInstance().setCustomKey("str_key", "hello");
            // Set a key to a string.
            var name = sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_NAME, "")
            name = name + " " + sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_LASTNAME, "")
            FirebaseCrashlytics.getInstance()
            //FirebaseCrashlytics.getInstance().log(name)
            FirebaseCrashlytics.getInstance().setCustomKey("LOGIN_USER", sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_NAME, "") + " " + sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_LASTNAME, ""))
    
            FirebaseCrashlytics.getInstance()
            FirebaseCrashlytics.getInstance().setCustomKey("USER", name)
            FirebaseCrashlytics.getInstance().setUserId(name)
        } else {
            txt_version!!.text = "Dev-V-$versionName"
    
            //need to remove when release
            var name = sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_NAME, "")
            name = name + " " + sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_LASTNAME, "")
            FirebaseCrashlytics.getInstance()
            //FirebaseCrashlytics.getInstance().log(name)
            FirebaseCrashlytics.getInstance().setCustomKey("LOGIN_USER", sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_NAME, "") + " " + sharedPreferenceManager.getStringValue(Constant.EMPLOYEE_LASTNAME, ""))
    
            FirebaseCrashlytics.getInstance()
            FirebaseCrashlytics.getInstance().setCustomKey("USER", name)
            FirebaseCrashlytics.getInstance().setUserId(name)
        }
        getnotificationForeground()
        expandableListView = findViewById(R.id.expandableListView)
        expandableListView.setOnGroupExpandListener(object : OnGroupExpandListener {
            var previousGroup = -1
            override fun onGroupExpand(groupPosition: Int) {
                if (groupPosition != previousGroup) expandableListView?.collapseGroup(previousGroup)
                previousGroup = groupPosition
            }
        })
        initLayout()
        prepareMenuData()
        populateExpandableList()
        mAppBarConfiguration = AppBarConfiguration.Builder(
                R.id.navigation_home, R.id.profileViewFragment)
                .setDrawerLayout(drawer)
                .build()
        navController = Navigation.findNavController(this, R.id.nav_host_fragment)
        NavigationUI.setupActionBarWithNavController(this, navController!!, mAppBarConfiguration!!)
        NavigationUI.setupWithNavController(navigationView, navController!!)
        NavigationUI.setupWithNavController(navigationbottomView, navController!!)

        //startLocationActivity(null);
        teamLeaderDistrict()
        navigateTofragment()
    
        val mainActivityRepository = MainActivityRepository(this!!)
        val viewmodelProviderFactory = ManiActivtyProviderFactory(this!!, mainActivityRepository)
        mainActivityViewModel = ViewModelProvider(this, viewmodelProviderFactory).get(MainActivityViewModel::class.java)
    
        mainActivityViewModel.common.observe(this) { response ->
            when (response) {
                is Resource1.Success -> {
                
                    if (response.data?.api == ApiRequestReferralCode.SAVEMOBILEAPPKEY) {
                        val loginresponse =response.data?.jsonElement
                        if(loginresponse !=null){
                        
                            try {
                                //Toast.makeText(getApplicationContext(), "Mobile Key Uploaded", Toast.LENGTH_LONG).show();
    
                            } catch (e: JsonIOException) {
                                Utility.hideOverlay(supportFragmentManager)
                            }
                        }
                    }
                    
                    Utility.hideOverlay(this.supportFragmentManager)
                }
                is Resource1.Error -> {
                    Utility.hideOverlay(this.supportFragmentManager)
                    ErrorResponseCommonFile(this,response.errorData,response.message,this.supportFragmentManager)
                
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(this.supportFragmentManager)
                }
            }
        }
        updateNotificationkey()
    }

    private fun initLayout() {
        val set = AnimationSet(true)
        var animation: Animation = AlphaAnimation(0.0f, 1.0f)
        animation.duration = 300
        set.addAnimation(animation)
        animation = TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0.0f, Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, 1.0f, Animation.RELATIVE_TO_SELF, 0.0f
        )
        animation.setDuration(500)
        set.addAnimation(animation)
        val controller = LayoutAnimationController(set, 0.5f)
        expandableListView.layoutAnimation = controller
    }

    private fun updateNotificationkey() {
        RegId = sharedPreferenceManager.getStringValue(Constant.NOTIFICATION_Reg_Id, "")
        if (RegId !== "") {
            val jsonObject = ApiHandler.putNotificationRegId("", "MOB:$RegId")
            val gson =Gson()
            val mobilekeyRequest =gson.fromJson(jsonObject.toString(),MobilekeyRequest::class.java)
            mainActivityViewModel.calltsaveMobileAppKey(mobilekeyRequest)
           // instance!!.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.SAVEMOBILEAPPKEY, jsonObject, null, null)
        }
    }

    private fun navigateTofragment() {
        layout_notification!!.setOnClickListener {
            navController!!.navigate(R.id.notificationFragment)
            /* NotificationFragment nf = NotificationFragment.newInstance("", ""); //
                title = Constant.TITLE_NOTIFICATION;
                popBackAllStack();
                replaceFragment(nf, false, false);*/
        }
        if (intent.hasExtra(Constant.NOTIFICATIONTYPE)) {
            val notification_ticket_no = intent.getStringExtra(Constant.NOTICFICATION_TICKETNO)
            sharedPreferenceManager!!.setStringValue(Constant.NOTIFICATION_PONO, "")
            sharedPreferenceManager!!.setStringValue(Constant.NOTICFICATION_TICKETNO, "")
            val bundle = Bundle()
            bundle.putString(Constant.NOTICFICATION_TICKETNO, notification_ticket_no)
            //bundle.putString(Constant.ARG_PARAM1, "");
            navController!!.navigate(R.id.action_navigation_home_to_ticketPendingFragment, bundle)

            /*TicketPendingFragment tpf = TicketPendingFragment.newInstance("", "");
            Bundle bundle = new Bundle();
            bundle.putString(Constant.NOTICFICATION_TICKETNO, notification_ticket_no);
            tpf.setArguments(bundle);
            title = Constant.TITLE_PENDING_TICKET;
            popBackAllStack();
            replaceFragment(tpf, false, false);*/
        } else if (intent.hasExtra(Constant.NOTIFICATION_PONO)) {
            val notification_po = intent.getStringExtra(Constant.NOTIFICATION_PONO)
            sharedPreferenceManager!!.setStringValue(Constant.NOTIFICATION_PONO, "")
            sharedPreferenceManager!!.setStringValue(Constant.NOTICFICATION_TICKETNO, "")
            val bundle = Bundle()
            bundle.putString(Constant.NOTIFICATION_PONO, notification_po)
            navController!!.navigate(R.id.action_navigation_home_to_POApprovalTasklFragment2, bundle)

            /* POApprovalTasklFragment bdf = POApprovalTasklFragment.newInstance("", ""); //
            Bundle bundle = new Bundle();
            bundle.putString(Constant.NOTIFICATION_PONO, notification_po);
            bdf.setArguments(bundle);
            title = Constant.TITLE_PO_APPROVAL_TASK;
            popBackAllStack();
            replaceFragment(bdf, false, false);*/
        } else {
            val jobrole = sharedPreferenceManager.getStringValue(Constant.ROLEJOB, "")
            if (jobrole!!.contains(Constant.ROLE_TEAMLEADER)) {

                /* SubMenuFragment smf = SubMenuFragment.newInstance("Asset Settings", "");
                title = Constant.TITLE_ASSET_SETTING;
                popBackAllStack();
                replaceFragment(smf, false, false);*/
            } else {
                /* DashboardFragment bd = DashboardFragment.newInstance("", "");
                title = Constant.TITLE_DASHBOARD;
                popBackAllStack();
                replaceFragment(bd, false, false);*/
            }
        }
    }

    private fun teamLeaderDistrict() {
        //// district spinner add when team leader login ///
        val rolejob = sharedPreferenceManager.getStringValue(Constant.ROLEJOB, "")
        val selected_district = sharedPreferenceManager.getStringValue(Constant.SELECTEDDISTRICT, "")
        if (rolejob!!.contains(Constant.ROLE_TEAMLEADER)) {
            try {
                layout_sppiner_district = findViewById<View>(R.id.layout_sppiner_district) as LinearLayout
                layout_sppiner_district!!.visibility = View.VISIBLE
                val spinnerList = ArrayList<spinnerDto>()
                val assignDistrictLists = sharedPreferenceManager.districtList
                var selectedPos = 0
                for (i in assignDistrictLists.indices) {
                    val dto = spinnerDto()
                    dto.showText = assignDistrictLists[i]!!.id.geographyname
                    dto.passText = assignDistrictLists[i]!!.id.parentgeography
                    spinnerList.add(dto)
                    if (selected_district!!.split("@@").toTypedArray()[0].equals(assignDistrictLists[i]!!.id.geographyname, ignoreCase = true)) {
                        selectedPos = i
                    }
                }
                spinnerDistrict = findViewById<View>(R.id.spinnerDistrict) as Spinner
                // spinnerDistrict.getBackground().setColorFilter(getResources().getColor(R.color.menu_red), PorterDuff.Mode.SRC_ATOP);
                val districtAdapter = DistrictAdapter(context, spinnerList)
                spinnerDistrict!!.adapter = districtAdapter
                spinnerDistrict!!.setSelection(selectedPos, true)
                sharedPreferenceManager.setStringValue(Constant.SELECTEDDISTRICT, assignDistrictLists[0]!!.id.geographyname + "@@" + assignDistrictLists[0]!!.id.parentgeography)
                spinnerDistrict!!.onItemSelectedListener = object : OnItemSelectedListener {
                    override fun onItemSelected(parent: AdapterView<*>?, view: View, pos: Int, id: Long) {

                        //showtext is associate with District and passtext is associate with state
                        sharedPreferenceManager.setStringValue(Constant.SELECTEDDISTRICT, spinnerList[pos].showText.toString() + "@@" + spinnerList[pos].passText)
                        // Toast.makeText(getApplicationContext(), spinnerList.get(pos).getShowText(), Toast.LENGTH_LONG).show();
                        if (fragmentRefreshListener != null) {
                            fragmentRefreshListener!!.onRefresh()
                        }
                    }

                    override fun onNothingSelected(parent: AdapterView<*>?) {}
                }

                //// district spinner----------------------- ///
            } catch (e: IndexOutOfBoundsException) {
                e.printStackTrace()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = Navigation.findNavController(this, R.id.nav_host_fragment)
        return (NavigationUI.navigateUp(navController, mAppBarConfiguration!!)
                || super.onSupportNavigateUp())
    }

    override fun onResume() {
        super.onResume()
        // register GCM registration complete receiver
        LocalBroadcastManager.getInstance(this).registerReceiver(mRegistrationBroadcastReceiver!!,
                IntentFilter(Config.REGISTRATION_COMPLETE))

        // by doing this, the activity will be notified each time a new message arrives
        val mIntentFilter = IntentFilter()
        mIntentFilter.addAction(Config.PUSH_NOTIFICATION)
        LocalBroadcastManager.getInstance(this).registerReceiver(mRegistrationBroadcastReceiver!!,
                mIntentFilter /*new IntentFilter(Config.PUSH_NOTIFICATION)*/)

        // clear the notification area when the app is opened
        NotificationUtils.clearNotifications(applicationContext)

        //when activity is in background and notification is arrived.
        val getnoti = sharedPreferenceManager!!.getStringValue(Constant.NOTIFICATION_PONO, "")
        val getticket_noti = sharedPreferenceManager!!.getStringValue(Constant.NOTICFICATION_TICKETNO, "")
        if (!getnoti.equals("", ignoreCase = true) && getticket_noti.equals("", ignoreCase = true)) {
            sharedPreferenceManager!!.setStringValue(Constant.NOTIFICATION_PONO, "")
            sharedPreferenceManager!!.setStringValue(Constant.NOTICFICATION_TICKETNO, "")
            val bundle = Bundle()
            bundle.putString(Constant.NOTIFICATION_PONO, getnoti)
            // bundle.putString(Constant.ARG_PARAM1, "");
            navController!!.navigate(R.id.POApprovalTasklFragment, bundle)
        } ///
        else if (!getticket_noti.equals("", ignoreCase = true) && getnoti.equals("", ignoreCase = true)) {
            sharedPreferenceManager!!.setStringValue(Constant.NOTIFICATION_PONO, "")
            sharedPreferenceManager!!.setStringValue(Constant.NOTICFICATION_TICKETNO, "")
            val bundle = Bundle()
            bundle.putString(Constant.NOTICFICATION_TICKETNO, getticket_noti)
            //bundle.putString(Constant.ARG_PARAM1, "");
            navController!!.navigate(R.id.action_navigation_home_to_ticketPendingFragment, bundle)
        }
    }

    fun GetPixelFromDips(pixels: Float): Int {
        // Get the screen's density scale
        val scale = resources.displayMetrics.density
        // Convert the dps to pixels, based on density scale
        return (pixels * scale + 0.5f).toInt()
    }

    override fun onPause() {
        super.onPause()
        LocalBroadcastManager.getInstance(this).unregisterReceiver(mRegistrationBroadcastReceiver!!)
        sharedPreferenceManager.setStringValue(Constant.NOTIFICATION_PONO, "") //
        //unregister location  brodcast
        // unregisterReceiver(mReceiver);
    }

    private fun prepareMenuData() {
        var menuModel: MenuModel? = null
        val menuDtos1 = databaseHelper!!.getMenuList()
        if (menuDtos1.size > 0) {
            for (i in menuDtos1.indices) {
                //    Article article = articles.get(i);
                val chiled = databaseHelper!!.getsubMenuList(menuDtos1[i].menuname)
                var ischild = false
                if (chiled.size > 0) {
                    ischild = true
                }
                // menuModel = new MenuModel(menuDtos1.get(i).getDisplayname(), true, ischild, ""); //Menu of Java Tutorials
                menuModel = MenuModel(menuDtos1[i].menuname, menuDtos1[i].displayname, true, ischild, "") //Menu of Java Tutorials
                headerList.add(menuModel)
                //if article has children, create expandable menu item
                var childModelsList: MutableList<MenuModel>? = null
                if (chiled.size > 0) {
                    childModelsList = ArrayList()
                    for (i1 in chiled.indices) {
                        val childModel = MenuModel(chiled[i1].menuname, chiled[i1].displayname, false, false, "")

                        // MenuModel childModel = new MenuModel(chiled.get(i1).getDisplayname(), false, false, "https://www.journaldev.com/7153/core-java-tutorial");
                        childModelsList.add(childModel)
                    }
                }
                if (menuModel.hasChildren) {
                    Log.d("API123", "here")
                    childList[menuModel] = childModelsList
                }
            }
        }
    }

    private fun populateExpandableList() {
        expandableListAdapter = ExpandableListNewAdapter(this@MainActivity, headerList, childList)
        expandableListView.setAdapter(expandableListAdapter)
        expandableListView.setOnGroupClickListener { parent, v, groupPosition, id ->
            if (headerList[groupPosition].isGroup) {
                if (!headerList[groupPosition].hasChildren) {
                    if (headerList[groupPosition].menuName.equals("MOB_Profile", ignoreCase = true)) {
                        navController!!.navigate(R.id.profileViewFragment)
                        drawer!!.closeDrawer(GravityCompat.START)
                    }
                    if (headerList[groupPosition].menuName.equals("MOB_Asset_MGMT", ignoreCase = true)) {
                        navController!!.navigate(R.id.assetManagementFragment)
                        drawer!!.closeDrawer(GravityCompat.START)
                    }
                } else {
                }
            }
            false
        }
        expandableListView.setOnChildClickListener { parent, v, groupPosition, childPosition, id ->
            val drawer = findViewById<View>(R.id.drawer_layout) as DrawerLayout
            if (childList[headerList[groupPosition]] != null) {
                val model = childList[headerList[groupPosition]]!![childPosition]
                if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_PurchaseOrder", ignoreCase = true)) {
                    navController!!.navigate(R.id.purchaseOrderFragment)
                    drawer.closeDrawer(GravityCompat.START)
                }
                else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_POTask", ignoreCase = true)) {
                    val bundle = Bundle()
                   // bundle.putString(Constant.ARG_PARAM1, "")
                    navController!!.navigate(R.id.POApprovalTasklFragment, bundle)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_pendingTicket", ignoreCase = true)) {
                    navController!!.navigate(R.id.ticketPendingFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Ticketmaster", ignoreCase = true)) {
                    navController!!.navigate(R.id.ticketDetailsFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_RateContract", ignoreCase = true)) {
                    navController!!.navigate(R.id.rateContractFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_PRS_Master", ignoreCase = true)) {
                    navController!!.navigate(R.id.PRSMasterFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_PRS_Approval", ignoreCase = true)) {
                    navController!!.navigate(R.id.PRSTaskFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_POStatusReport", ignoreCase = true)) {
                    navController!!.navigate(R.id.POStatusReportFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_POSummaryReport", ignoreCase = true)) {
                    navController!!.navigate(R.id.POSummeryReportFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_POPeriodic", ignoreCase = true)) {
                    navController!!.navigate(R.id.POPeriodicReportFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Supplier_wise", ignoreCase = true)) {
                    navController!!.navigate(R.id.supplierWiseReportFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Ticket_MIS", ignoreCase = true)) {
                    navController!!.navigate(R.id.ticketMISFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Ticket_Aging", ignoreCase = true)) {
                    navController!!.navigate(R.id.ticketAgingFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Pending_Payment", ignoreCase = true)) {
                    navController!!.navigate(R.id.pendingPaymentReportFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Monthly_Payment", ignoreCase = true)) {
                    navController!!.navigate(R.id.monthlyReportFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Asset_Report", ignoreCase = true)) {
                    navController!!.navigate(R.id.assetReportFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_City_Wise", ignoreCase = true)) {
                    navController!!.navigate(R.id.cityWiseReportFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Manage_User", ignoreCase = true)) {
                    navController!!.navigate(R.id.searchEmpFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Menu_Master", ignoreCase = true)) {
                    navController!!.navigate(R.id.menuMasterFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Asset_MGMT", ignoreCase = true)) {
                    navController!!.navigate(R.id.assetManagementFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Role_Master", ignoreCase = true)) {
                    navController!!.navigate(R.id.roleManagementFragment)
                    drawer.closeDrawer(GravityCompat.START)
                } else if (model.menuName.toString().trim { it <= ' ' }.equals("MOB_Organization_Master", ignoreCase = true)) {
                    navController!!.navigate(R.id.organizationMasterFragment)
                    drawer.closeDrawer(GravityCompat.START)
                }
                drawer.closeDrawer(GravityCompat.START)
            }
            false
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    fun onBackPressed1() {
        super.onBackPressed()
    }

    /*@Override
    public void onBackPressed() {
        final Fragment currentFragment = getSupportFragmentManager().getFragments().get(0);
        int count = getSupportFragmentManager().getFragments().size();
        final NavController controller = Navigation.findNavController(this, R.id.nav_host_fragment);
        if (count< 1) {

            */
    /* confirmation for logout */ /*
            super.onBackPressed();

        } else {
            getSupportFragmentManager().popBackStackImmediate();
        }

        }*/
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        val title = mActionBar!!.title.toString()
        when (item.itemId) {
            R.id.action_logout -> {
                logoutDialog1()
                return true
            }
            R.id.action_change_password -> {
                val intent = Intent(context, ChangePasswordActivity::class.java)
                startActivity(intent)
                //  Toast.makeText(mContext, "Cooming soon!", Toast.LENGTH_SHORT).show();
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onSuccessResponse(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?) {
        when (api) {
            ApiRequestReferralCode.SAVEMOBILEAPPKEY -> {
            }
            else -> fragmentCommunicator?.OnCommunicator(api, response_info, jsonArray, jobject)
        }
    }

    override fun onErrorResponse(api: ApiRequestReferralCode?, error: String?, fragmentCommunicator: OnFragmentCommunicator?) {
        var jsonObject1: JSONObject? = null
        try {
            jsonObject1 = JSONObject(error)
            if (jsonObject1.has("apierror")) {
                jsonObject1 = JSONObject(jsonObject1.getString("apierror"))
                fragmentCommunicator?.OnComminicateErrorListner(api, jsonObject1, "")
            } else if (jsonObject1.has("message")) {
                if (jsonObject1.getString("message").contains("The Token has expired")) {
                    Utility.showToastOverlay(supportFragmentManager, jsonObject1.getString("message") + "!please Login Again!", R.mipmap.error_icon)
                    sharedPreferenceManager.setStringValue(Constant.ROLEJOB, "")
                    Thread.sleep(1000)
                    callLoginActivity()

                    //loginActivity
                } else if (jsonObject1.getString("message").contains("JWT expired at")) {
                    Utility.showToastOverlay(supportFragmentManager, jsonObject1.getString("message") + "!please Login Again!", R.mipmap.error_icon)
                    sharedPreferenceManager.setStringValue(Constant.ROLEJOB, "")
                    Thread.sleep(1000)
                    callLoginActivity()
                } else {
                    fragmentCommunicator?.OnComminicateErrorListner(api, jsonObject1, "")
                }
            } else if (jsonObject1.has("statusCode")) {
                fragmentCommunicator?.OnComminicateErrorListner(api, jsonObject1, "")
            } else {
                fragmentCommunicator?.OnComminicateErrorListner(api, null, error)
            }
        } catch (e: JSONException) {
            e.printStackTrace()
            Utility.showToastOverlay(supportFragmentManager, error, R.mipmap.error_icon)
        } catch (e: InterruptedException) {
            e.printStackTrace()
            Utility.showToastOverlay(supportFragmentManager, error, R.mipmap.error_icon)
        }
    }

    private fun killPref() {
        sharedPreferenceManager.setStringValue(Constant.USERTOKEN, "")
        sharedPreferenceManager.setStringValue(Constant.SELECTEDDISTRICT, "")
    }

    private fun callLoginActivity() {
        killPref()
        val i = Intent(context, LoginNewActivity::class.java)
        i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(i)
        finish()
    }

    var dialog: Dialog? = null
    private fun logoutDialog1() {
        // custom dialog
        dialog = Dialog(context!!, R.style.Theme_Dialog)
        // dialog.setTitle("Title...");
        dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_logout, null)
        dialog!!.setContentView(v)
        val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as TextView
        //final EditText edt_remarks = (EditText) dialog.findViewById(R.id.edt_remarks);
        val btnSubmit = dialog!!.findViewById<View>(R.id.btnSubmit) as Button
        val btnCancel = dialog!!.findViewById<View>(R.id.btnCancel) as Button
        val txt_title = dialog!!.findViewById<View>(R.id.txt_title) as TextView
        val alertmsg = dialog!!.findViewById<View>(R.id.alertmsg) as TextView
        txt_title.text = "LOGOUT"
        btnSubmit.setOnClickListener {
            dialog!!.dismiss()
            callLoginActivity()
        }
        btnCancel.setOnClickListener { dialog!!.dismiss() }
        txtCross.setOnClickListener { dialog!!.dismiss() }
        dialog!!.show()
    }

    override fun countListner() {
        NotificationCount()
    }

    /*Animate arrow to navigation icon */
    fun animateArrowToMenu() {
        val anim = ValueAnimator.ofFloat(1f, 0f)
        anim.addUpdateListener { valueAnimator ->
            val slideOffset = valueAnimator.animatedValue as Float
            toggle!!.onDrawerSlide(drawer!!, slideOffset)
        }
        anim.interpolator = AccelerateDecelerateInterpolator()
        anim.duration = 150
        anim.start()
    }

    /*Animate navigation icon to arrow*/
    fun animateMenuToArrow() {
        val anim = ValueAnimator.ofFloat(0f, 1f)
        anim.addUpdateListener { valueAnimator ->
            val slideOffset = valueAnimator.animatedValue as Float
            toggle!!.onDrawerSlide(drawer!!, slideOffset)
        }
        anim.interpolator = AccelerateDecelerateInterpolator()
        anim.duration = 250
        anim.start()
    }

    private fun NotificationCount() {
        try {
            // ArrayList<NotificationDto> list = new ArrayList<NotificationDto>();
            val notificationList = databaseHelper!!.getNotification(true)
            val CartCount = notificationList.size
            if (CartCount > 0) {
                notification_count!!.visibility = View.VISIBLE
                notification_count!!.text = CartCount.toString()
            } else {
                notification_count!!.visibility = View.INVISIBLE
                notification_count!!.text = CartCount.toString()
            }
        } catch (e: Exception) {
            e.message
        }
        // notification_count.startAnimation(animation2);
    }

    private fun getnotificationForeground() {
        NotificationCount()
        mRegistrationBroadcastReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {

                // checking for type intent filter
                if (intent.action == Config.REGISTRATION_COMPLETE) {
                    // gcm successfully registered
                    // now subscribe to global` topic to receive app wide notifications
                    FirebaseMessaging.getInstance().subscribeToTopic(Config.TOPIC_GLOBAL)
                } else if (intent.action == Config.PUSH_NOTIFICATION) {
                    // new push notification is received
                    val message = intent.getStringExtra("message")
                    //Toast.makeText(getApplicationContext(), "Push notification: " + message, Toast.LENGTH_LONG).show();
                    Log.v("Push notification: ", "Push notification: $message")
                    //  notification_count.startAnimation(animation2);
                    notification_count!!.visibility = View.VISIBLE
                    notification_count!!.text = databaseHelper!!.getNotification(true).size.toString()
                }
            }
        }
    }

    fun checkAppUpdate() {
        val versionCode = VERSION_CODE
        val defaultMap = HashMap<String, Any>()
        defaultMap[FirebaseCondigHelper.FB_RC_KEY_TITLE] = "Update Available"
        defaultMap[FirebaseCondigHelper.FB_RC_KEY_DESCRIPTION] = "A new version of the application is available please click below to update the latest version."
        defaultMap[FirebaseCondigHelper.FB_RC_KEY_FORCE_UPDATE_VERSION] = "" + versionCode
        defaultMap[FirebaseCondigHelper.FB_RC_KEY_LATEST_VERSION] = "" + versionCode
        mFirebaseRemoteConfig = FirebaseRemoteConfig.getInstance()
       // mFirebaseRemoteConfig!!.setConfigSettings(FirebaseRemoteConfigSettings.Builder().setDeveloperModeEnabled(DEBUG).build())
      //  mFirebaseRemoteConfig!!.setDefaults(defaultMap)
        val fetchTask = mFirebaseRemoteConfig!!.fetch(if (DEBUG) 0 else TimeUnit.HOURS.toSeconds(4))
        fetchTask.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                try {
                    // After config data is successfully fetched, it must be activated before newly fetched
                    // values are returned.
                //    mFirebaseRemoteConfig!!.activateFetched()
                    val title = getValue(FirebaseCondigHelper.FB_RC_KEY_TITLE, defaultMap)
                    val description = getValue(FirebaseCondigHelper.FB_RC_KEY_DESCRIPTION, defaultMap)
                    val forceUpdateVersion = getValue(FirebaseCondigHelper.FB_RC_KEY_FORCE_UPDATE_VERSION, defaultMap)!!.toInt()
                    val latestAppVersion = getValue(FirebaseCondigHelper.FB_RC_KEY_LATEST_VERSION, defaultMap)!!.toInt()
                    var isCancelable = true
                    FirebaseCrashlytics.getInstance().log("Android versionCode:$versionCode")
                    FirebaseCrashlytics.getInstance().log("latestAppVersion:$latestAppVersion")
                    if (latestAppVersion > versionCode) {
                        if (forceUpdateVersion > versionCode) isCancelable = false
                        appUpdateDialog = AppUpdateDialog(context, title, description, isCancelable)
                        appUpdateDialog!!.setCancelable(false)
                        appUpdateDialog!!.show()
                        val window = appUpdateDialog!!.window!!
                        window.setLayout(ConstraintLayout.LayoutParams.MATCH_PARENT, ConstraintLayout.LayoutParams.WRAP_CONTENT)
                    }
                } catch (e: Exception) {
                    FirebaseCrashlytics.getInstance().log("versioning Error:$e")
                }
            } else {
                Toast.makeText(context, "Fetch Failed",
                        Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun getValue(parameterKey: String, defaultMap: HashMap<String, Any>): String? {
        var value: String? = mFirebaseRemoteConfig!!.getString(parameterKey)
        if (TextUtils.isEmpty(value)) value = defaultMap[parameterKey] as String?
        return value
    }

    companion object {
        const val TAG = "MainActivity"
        var height = 0
    }
}