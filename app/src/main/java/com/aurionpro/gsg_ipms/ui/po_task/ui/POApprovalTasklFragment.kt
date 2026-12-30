package com.aurionpro.gsg_ipms.ui.po_task.ui

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.app.Dialog
import android.content.*
import android.content.pm.PackageManager
import android.database.Cursor
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.provider.MediaStore
import android.provider.MediaStore.Files.FileColumns
import android.util.Base64
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.view.animation.*
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.android.volley.Response
import com.aurionpro.gsg_ipms.BuildConfig.APPLICATION_ID
import com.aurionpro.gsg_ipms.*
import com.aurionpro.gsg_ipms.adapter1.POApprovalTaskAdapter
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.adapter1.WorkFlowListAdapter
import com.aurionpro.gsg_ipms.camera.CameraUtils
import com.aurionpro.gsg_ipms.camera.CameraUtils.GALLERY_IMAGE_REQUEST_CODE
import com.aurionpro.gsg_ipms.camera.CameraUtils.openSettings
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.database.DatabaseHelper
import com.aurionpro.gsg_ipms.databinding.FragmentBasicDetailBinding
import com.aurionpro.gsg_ipms.interfaces.*
import com.aurionpro.gsg_ipms.model.TaskMasterSearch1
import com.aurionpro.gsg_ipms.model.po.SearchTaskPOdto
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.vendorparty.AllpartyvenderDto
import com.aurionpro.gsg_ipms.model.view_rc.ViewRCDto
import com.aurionpro.gsg_ipms.model.viewpo.*
import com.aurionpro.gsg_ipms.network.*
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.pdf_task.ProductListAllPDF
import com.aurionpro.gsg_ipms.permission.DangerousPermResponseCallBack
import com.aurionpro.gsg_ipms.permission.DangerousPermissionResponse
import com.aurionpro.gsg_ipms.permission.DangerousPermissionUtils
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.ui.po_rc_details.ui.PODetailActivity
import com.aurionpro.gsg_ipms.ui.po_task.data.request.PoTaskRequest
import com.aurionpro.gsg_ipms.ui.po_task.repository.AddPOTaskRepository
import com.aurionpro.gsg_ipms.ui.po_task.viewmodel.POTaskViewModel
import com.aurionpro.gsg_ipms.ui.po_task.viewmodel.ViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.utility.*
import com.aurionpro.gsg_ipms.utility.Utility.callLogin
import com.aurionpro.gsg_ipms.utility.Utility.dialogWorkFlowHistoryList
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.outputMediaFile
import com.aurionpro.gsg_ipms.utility.Utility.showOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.aurionpro.gsg_ipms.utility.Utility.uniqueTag
import com.google.gson.Gson
import com.google.gson.JsonIOException
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.*
import java.text.SimpleDateFormat
import java.util.*

/**
- A simple [Fragment] subclass.
- Activities that contain this fragment must implement the
 *
 *
- to handle interaction events.
- Use the [POApprovalTasklFragment.newInstance] factory method to
- create an instance of this fragment.
 */
class POApprovalTasklFragment : Fragment(), View.OnClickListener, ExtendedCategoryItemClickListener {
    //public static final int RESULT_OK = -1;
    private val mCapturedImageFile: File? = null
    private var imageStoragePath: String? = null
    private var capturedImage: Bitmap? = null
    private var context: MainActivity? = null

    // TODO: Rename and change types of parameters
    private var mParam1: String? = null
    private var mParam2: String? = null
    private val mParam3: String? = null

    ///
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var txt_aproval_po_status: TextView? = null
    private var txt_approval_level: TextView? = null
    private var txt_projectname: TextView? = null
    private var txt_vender: TextView? = null
    private var txtsort: TextView? = null
    private var btnCancel: TextView? = null
    private var txt_clear: TextView? = null
    private var ispostatus = false
    private var isProjectname = false
    private var isVender = false
    private var ispoaprovallevel = false
    private var listView: ListView? = null
    private var hidePopup: LinearLayout? = null
    private var layout_filters: LinearLayout? = null
    private var layout_list: LinearLayout? = null
    private var layout_nodata_found: LinearLayout? = null
    private var btnApply: Button? = null
    private var mSwipeRefreshLayout: SwipeRefreshLayout? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var recycleviewsearch: RecyclerView? = null
    private var mAdapter: POApprovalTaskAdapter? = null
    private var taskmasterdatas: MutableList<TaskMasterSearch1>? = null
    private var manager: LinearLayoutManager? = null
    private var progress: ProgressBar? = null
    private var isScrolling = false
    private var txtsearchresult_size: TextView? = null
    private var txtfilter: TextView? = null
    private var popup_header: TextView? = null
    private var selectuploadedFile: TextView? = null

    // private CircleImageView setImageFile;
    private var setImageFile: ImageView? = null
    private var imgRemove: ImageView? = null
    private var cancel: ImageView? = null
    private var confirm: ImageView? = null
    private var currentItem = 0
    private var TotalItem = 0
    private var scrolloutItem //
            = 0
    private var edt_purchase_order_no: EditText? = null
    private var PageNo = 1
    private var searchCount = 1
    private var Total_page = 0
    private var selectedListItem = ""
    private var selectedListItem1: spinnerDto? = null

    //   private ConsumerProfile consumerProfile;
    private var bottomDown: Animation? = null
    private val productListAllPDF: ProductListAllPDF? = null
    private var radioButton: RadioButton? = null
    private val invoiceToAddress = false
    private val billToAddress = false
    private val shipToAddress = false
    private var viewPodtoresponse1: ViewPodto? = null
    private var viewRCDto: ViewRCDto? = null
    private var dialog: Dialog? = null
    private var uploadedFile: String? = "" // PO approved/Reject->Attachment
    private var uploadedFilename: String? = "" // PO approved/Reject->Attachment
    private var uploadedFlag = false // PO approved/Reject->Attachment

    //=========takephoto
    private var userChoosenTask: String? = null
    var isCameraClicked = false
    var isCameraPermissionRequested = false
    private var isBroadCastCalled = false
    private val REQUEST_CAMERA = 0
    private val SELECT_FILE = 1
    private val SELECT_DOC_FILE = 2
    private val RC_PO_APPROVAL_RESPONSE = 3
    private var mListener: NotificationCountEventListner? = null
    private var database: DatabaseHelper? = null
    private var isReadNotification: Long = 0
    var Notification_pono //get from notification
            : String? = null
    private lateinit var workFlowHistoryResultDtos: List<WorkFlowHistoryResultDto>
    private lateinit var venderComparisionResultDtos: List<VenderComparisionResultDto>
    var searchview: SearchView? = null

    private var stop_touch: View? = null
    private var layout_sizeCount: RelativeLayout? = null
    private var sort_linear: RelativeLayout? = null
    var sortArr1 = arrayOf<String>()
    private var selectedRadio = ""
    private var sortBy = ""
    private lateinit var potaskViewModel: POTaskViewModel
    private lateinit var binding: FragmentBasicDetailBinding

    private var pendingCameraAction = false

    private val mediaPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { _ ->
            val ctx = requireContext()
            val granted = if (pendingCameraAction) {
                hasCameraPermission(ctx)
            } else {
                hasGalleryPermission(ctx)
            }

            if (granted) {
                if (pendingCameraAction) {
                    userChoosenTask = "Take Photo"
                    startCameraIntentForResult()
                } else {
                    userChoosenTask = "Choose from Library"
                    openGalleryPicker()
                }
            } else {
                showPermissionsAlert()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            mParam1 = requireArguments().getString(Constant.ARG_PARAM1)
            mParam2 = requireArguments().getString(Constant.ARG_PARAM2)
        }
    }

    /*  override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
          super.onViewCreated(view, savedInstanceState)
          if (arguments != null) {
              mParam1 = requireArguments().getString(ARG_PARAM1)
              Notification_pono = requireArguments().getString(Constant.NOTIFICATION_PONO)
          }
      }

      override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                                savedInstanceState: Bundle?): View? {

          binding = FragmentBasicDetailBinding.inflate(layoutInflater, container, false)

          context = activity as MainActivity?
          database = DatabaseHelper.getInstance(context)
          context?.supportActionBar!!.title = Constant.TITLE_PO_APPROVAL_TASK
          sharedPreferenceManager = SharedPreferenceManager.instance
          // consumerProfile = sharedPreferenceManager.getConsumerProfile();
          bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
          initView(view)
          return binding.root
      }*/

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentBasicDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.let {
            mParam1 = it.getString(ARG_PARAM1) ?: it.getString(Constant.ARG_PARAM1)
            Notification_pono = it.getString(Constant.NOTIFICATION_PONO)
        }

        context = activity as? MainActivity
        database = DatabaseHelper.getInstance(context)
        context?.supportActionBar?.title = Constant.TITLE_PO_APPROVAL_TASK
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)

        initView(view)
    }

    override fun onResume() {
        super.onResume()
        val intentFilter = IntentFilter("CameraActivityIsFinished")
        LocalBroadcastManager.getInstance(requireContext()).registerReceiver(cameraClosedReceiver, intentFilter)
    }

    @SuppressLint("WrongConstant")
    private fun initView(view: View?) {
        mSwipeRefreshLayout = view?.findViewById<View>(R.id.swipeRefreshLayout) as SwipeRefreshLayout
        progress = view?.findViewById<View>(R.id.progress) as ProgressBar
        recycleviewsearch = view?.findViewById<View>(R.id.recycleviewsearch) as RecyclerView
        txt_approval_level = view?.findViewById<View>(R.id.txt_approval_level) as TextView
        txt_aproval_po_status = view?.findViewById<View>(R.id.txt_postatus) as TextView
        txt_projectname = view?.findViewById<View>(R.id.txt_projectname) as TextView
        txt_vender = view?.findViewById<View>(R.id.txt_vender) as TextView
        popup_header = view?.findViewById<View>(R.id.popup_header) as TextView
        cancel = view?.findViewById<View>(R.id.cancel) as ImageView
        confirm = view?.findViewById<View>(R.id.confirm) as ImageView
        listView = view?.findViewById<View>(R.id.popup_list) as ListView
        hidePopup = view?.findViewById<View>(R.id.hidePopup) as LinearLayout
        layout_nodata_found = view?.findViewById<View>(R.id.layout_nodata_found) as LinearLayout
        btnApply = view?.findViewById<View>(R.id.btnApply) as Button
        btnCancel = view?.findViewById<View>(R.id.btnCancel) as TextView
        txtsearchresult_size = view?.findViewById<View>(R.id.txtsearchresult_size) as TextView
        txtfilter = view?.findViewById<View>(R.id.txtfilter) as TextView
        layout_filters = view?.findViewById<View>(R.id.layout_filters) as LinearLayout
        layout_list = view?.findViewById<View>(R.id.layout_list) as LinearLayout
        edt_purchase_order_no = view?.findViewById<View>(R.id.edt_purchase_order_no) as EditText
        txtsort = view?.findViewById<View>(R.id.txtsort) as TextView
        searchview = view?.findViewById<View>(R.id.search_view) as SearchView
        txt_clear = view?.findViewById<View>(R.id.txt_clear) as TextView
        stop_touch = view?.findViewById(R.id.stop_touch) as View
        layout_sizeCount = view?.findViewById<View>(R.id.layout_sizeCount) as RelativeLayout
        stop_touch = view?.findViewById(R.id.stop_touch) as View
        stop_touch!!.setOnClickListener(this)
        sort_linear = view?.findViewById<View>(R.id.sortLinear) as RelativeLayout
        sortArr1 = arrayOf(getString(R.string.sortby_po_number),
            getString(R.string.sortby_aproval_status),
            getString(R.string.sortby_Task_status), getString(R.string.sortby_PO_amend))
        selectedRadio = sortArr1[0]
        sortBy = Constant.ASC
        stop_touch!!.setOnClickListener(this)
        txt_approval_level!!.setOnClickListener(this)
        txt_aproval_po_status!!.setOnClickListener(this)
        txt_projectname!!.setOnClickListener(this)
        txt_vender!!.setOnClickListener(this)
        btnCancel!!.setOnClickListener(this)
        btnApply!!.setOnClickListener(this)
        txtfilter!!.setOnClickListener(this)
        cancel!!.setOnClickListener(this)
        confirm!!.setOnClickListener(this)
        txtsort!!.setOnClickListener(this)
        txt_clear!!.setOnClickListener(this)
        initLayout()
        manager = LinearLayoutManager(activity, LinearLayout.VERTICAL, false)
        recycleviewsearch!!.layoutManager = manager
        list
        recycleviewsearch!!.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                if (newState == AbsListView.OnScrollListener.SCROLL_STATE_TOUCH_SCROLL) {
                    isScrolling = true
                }
            }
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                currentItem = manager!!.childCount //visible item
                //  mAdapter.getItemCount();
                TotalItem = manager!!.itemCount //total item
                scrolloutItem = manager!!.findFirstVisibleItemPosition() //scrolled out item
                if (isScrolling && currentItem + scrolloutItem == TotalItem) {
                    isScrolling = false
                    if (PageNo < Total_page) {
                        PageNo = PageNo + 1
                        fetchdeta()
                    }
                }
            }
        })
        listView!!.onItemClickListener = OnItemClickListener { parent, view, position, id ->
            if (isVender || isProjectname) {
                selectedListItem1 = spinnerList[position]
            } else {
                selectedListItem = salutationList[position]
            }
            setEnabled()
            if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
                if (ispostatus) {
                    txt_aproval_po_status!!.text = selectedListItem
                } else if (ispoaprovallevel) {
                    txt_approval_level!!.text = selectedListItem
                } else if (isProjectname) {
                    txt_projectname!!.text = selectedListItem1!!.showText.toString()

                    // if (Validate.notEmpty(selectedListItem1.getPassText())) {
                    txt_projectname!!.hint = selectedListItem1!!.passText
                    /* } else {
                            txt_projectname.setHint(Constant.hint_Search_by_project);
                        }*/
                } else if (isVender) {
                    txt_vender!!.text = selectedListItem1!!.showText.toString()
                    // if (Validate.notEmpty(selectedListItem1.getPassText())) {
                    txt_vender!!.hint = selectedListItem1!!.passText
                }
            }
            hidePopup!!.startAnimation(bottomDown)
            hidePopup!!.visibility = View.INVISIBLE
        }
        val addPOTaskRepository = AddPOTaskRepository(requireActivity())
        val viewmodelProviderFactory = ViewModelProviderFactory(requireActivity(), addPOTaskRepository)
        potaskViewModel = ViewModelProvider(this, viewmodelProviderFactory).get(POTaskViewModel::class.java)

        if (mParam1 != null) { //
            if (mParam1.equals("", ignoreCase = true)) {
                layout_list!!.visibility = View.GONE
                layout_sizeCount!!.visibility = View.VISIBLE
            } else {
                val jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), edt_purchase_order_no!!.text.toString(), mParam1, txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                val gson = Gson()
                val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                potaskViewModel.callAllPoTask(poTaskRequst)
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, onFragmentCommunicator, fragmentManager)
                layout_filters!!.visibility = View.GONE
                stop_touch!!.visibility = View.GONE
                layout_list!!.visibility = View.VISIBLE
                layout_sizeCount!!.visibility = View.VISIBLE
            }
        } else {
            val bundle = this.arguments
            if (bundle != null) { //from notification landing
                Notification_pono = bundle.getString(Constant.NOTIFICATION_PONO)
                if (Notification_pono != null) {
                    val jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), Notification_pono, txt_approval_level!!.text.toString(), txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                    val gson = Gson()
                    val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                    potaskViewModel.callAllPoTask(poTaskRequst)
                    // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, onFragmentCommunicator, fragmentManager)
                    layout_filters?.visibility = View.GONE
                    stop_touch!!.visibility = View.GONE
                    layout_list?.visibility = View.VISIBLE
                    layout_sizeCount?.visibility = View.VISIBLE
                } else {
                    val jsonObject: JSONObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, "", "", "", "", "")
                    val gson = Gson()
                    val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                    potaskViewModel.callAllPoTask(poTaskRequst)
                    //  RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, onFragmentCommunicator, fragmentManager)
                    layout_filters?.setVisibility(View.GONE)
                    stop_touch!!.visibility = View.GONE
                    layout_list?.setVisibility(View.VISIBLE)
                    layout_sizeCount?.setVisibility(View.VISIBLE)
                }
            }
        }
        mSwipeRefreshLayout!!.setOnRefreshListener { // Refresh items
            refreshItems()
        }
        requiredApiResponse

        potaskViewModel.common.observe(viewLifecycleOwner, androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.PROJECTSNAME) {
                        //hideOverlay(requireActivity().supportFragmentManager) //hide because task loading progress bar is not visible
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                try {
                                    //val gson = Gson()
                                    //val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                                    projectnameList.clear()
                                    projectnameList.addAll(list)//gson.fromJson(jsonArray.toString(), userListType)
                                } catch (e: NumberFormatException) {
                                } catch (e: JsonIOException) {
                                    hideOverlay(fragmentManager)
                                }
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLPARTY) {
                        //hideOverlay(requireActivity().supportFragmentManager) //hide because task loading progress bar is not visible
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                partyList.clear()
                                partyList.addAll(list)
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLTASKMASTER) {
                        val poobj = response.data?.searchTaskPOdto
                        if (poobj != null) {
                            Log.d("TAG", "GETALLTASKMASTER: GETALLTASKMASTER")
                            if (!sharedPreferenceManager!!.getStringValue(Constant.NOTIFICATION_PONO, "").equals("", ignoreCase = true)) {
                                sharedPreferenceManager!!.setStringValue(Constant.NOTIFICATION_PONO, "") //clear notification po number
                                //MAKE NOTIFICATION UNREAD
                                isReadNotification = sharedPreferenceManager!!.getLongValue(Constant.ISNOTIFICATION_READ, 0)
                                database!!.updateNotificationFlag(isReadNotification)
                            }
                            try {
                                try {
                                    val gson = Gson()
                                    // searchTaskPOdto = gson.fromJson(jobject.toString(), SearchTaskPOdto::class.java)
                                    searchCount = poobj.totalElements
                                    Total_page = if (searchCount % Constant.PAGE_SIZE != 0) {
                                        searchCount / Constant.PAGE_SIZE + 1
                                    } else {
                                        searchCount / Constant.PAGE_SIZE
                                    }
                                    txtsearchresult_size!!.text = "Total Count : $searchCount"
                                    taskList = poobj.content
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                    searchCount = 0
                                }

                                if (taskList.size > 0) {
                                    taskmasterdatas!!.addAll(taskList)
                                    sort(selectedRadio, sortBy)
                                    mAdapter!!.notifyDataSetChanged()
                                    onItemsLoadComplete()
                                } else {
                                    txtsearchresult_size!!.text = "Total Count : $searchCount"
                                    layout_filters!!.visibility = View.GONE
                                    stop_touch!!.visibility = View.GONE
                                    layout_list!!.visibility = View.GONE
                                    layout_sizeCount!!.visibility = View.VISIBLE
                                    recycleviewsearch!!.isEnabled = false
                                    layout_nodata_found!!.visibility = View.VISIBLE
                                }
                            } catch (e: NumberFormatException) {

                            } catch (e: JsonIOException) {

                            }
                            hideOverlay(requireActivity().supportFragmentManager)

                        }

                        // Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.RC_GETPOHISTORYBYID || response.data?.api == ApiRequestReferralCode.GETPOHISTORYBYID) {
                        hideOverlay(requireActivity().supportFragmentManager)
                        val objarr = response.data?.workflowHistory
                        if (objarr != null && objarr.size > 0) {
                            workFlowHistoryResultDtos = objarr
                            if (isWorkflowShowInsideActionDialon) {
                                if (workFlowHistoryResultDtos.size > 0) {
                                    val listAdapter = WorkFlowListAdapter(requireContext(), workFlowHistoryResultDtos!!)
                                    @SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
                                    recycleviewsearch1!!.layoutManager = manager
                                    recycleviewsearch1!!.adapter = listAdapter
                                } else {
                                    recycleviewsearch1!!.visibility = View.GONE
                                    txt_nodata!!.text = "Not Send for Approval"
                                }
                            } else {
                                dialogWorkFlowHistoryList(context, workFlowHistoryResultDtos)
                            }

                        } else {
                            showToastOverlay(requireActivity().supportFragmentManager, "No History Available!", R.mipmap.error_icon)
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.UPDATE_TASKMASTER) {
                        hideOverlay(requireActivity().supportFragmentManager)
                        val objarr = response.data?.jsonElement
                        dialog!!.dismiss()
                        if (objarr != null) {
                            // need to test and verity with  pending ticket update
                            hideOverlay(context?.supportFragmentManager)
                            try {
                                //if (jsonArray!!.length() > 0) {
                                try {
                                    uploadedFlag = false

                                    //searchCount = Integer.parseInt(response.getString("searchCount"));
                                    if (radioButton!!.text.toString().equals("APPROVED", ignoreCase = true)) {
                                        showToastOverlay(context?.supportFragmentManager, "Purchase order is approved successfully.", R.mipmap.completed)
                                    } else if (radioButton?.text.toString().equals("REJECTED FOR CANCEL", ignoreCase = true)) {
                                        showToastOverlay(context?.supportFragmentManager, "Purchase order is Cancelled successfully.", R.mipmap.completed)
                                    } else {
                                        showToastOverlay(context?.supportFragmentManager, "Purchase order is Rejected successfully.", R.mipmap.completed)
                                    }
                                    list

                                    /////////////////////
                                    if (mParam1 != null) { //
                                        if (mParam1.equals("", ignoreCase = true)) {
                                            val jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), edt_purchase_order_no!!.text.toString(), txt_approval_level!!.text.toString(), txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                                            val gson = Gson()
                                            val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                                            potaskViewModel.callAllPoTask(poTaskRequst)
                                            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, this, fragmentManager)
                                        } else {
                                            val jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), edt_purchase_order_no!!.text.toString(), mParam1, txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                                            val gson = Gson()
                                            val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                                            potaskViewModel.callAllPoTask(poTaskRequst)
                                            // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, this, fragmentManager)
                                            layout_filters!!.visibility = View.GONE
                                            stop_touch!!.visibility = View.GONE
                                            layout_list!!.visibility = View.VISIBLE
                                            layout_sizeCount!!.visibility = View.VISIBLE
                                        }
                                    } else {
                                        // Bundle bundle = this.getArguments();
                                        if (Notification_pono != null) { //from notification landing
                                            val jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), Notification_pono, txt_approval_level!!.text.toString(), txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                                            val gson = Gson()
                                            val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                                            potaskViewModel.callAllPoTask(poTaskRequst)
                                            //  RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, this, fragmentManager)
                                        }
                                    }
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                                /* } else {
                                }*/

                            } catch (e: JsonIOException) {
                                hideOverlay(context?.supportFragmentManager)
                            }
                        }

                    } else if (response.data?.api == ApiRequestReferralCode.RC_Task_UPDATE_TASKMASTER) {
                        hideOverlay(requireActivity().supportFragmentManager)
                        val objarr = response.data?.jsonElement
                        dialog!!.dismiss()
                        if (objarr != null) {


                            hideOverlay(context?.supportFragmentManager)
                            try {
                                // if (jsonArray!!.length() > 0) {
                                try {
                                    uploadedFlag = false
                                    if (radioButton!!.text.toString().equals("APPROVED", ignoreCase = true)) {
                                        showToastOverlay(context?.supportFragmentManager, "Rate Contract is approved successfully.", R.mipmap.completed)
                                    } else if (radioButton!!.text.toString().equals("CANCELLED", ignoreCase = true)) {
                                        showToastOverlay(context?.supportFragmentManager, "Rate Contract is Cancelled successfully.", R.mipmap.completed)
                                    } else {
                                        showToastOverlay(context?.supportFragmentManager, "Rate Contract is Rejected successfully.", R.mipmap.completed)
                                    }
                                    list

                                    /////////////////////
                                    if (mParam1 != null) { //
                                        if (mParam1.equals("", ignoreCase = true)) {
                                            val jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), edt_purchase_order_no!!.text.toString(), txt_approval_level!!.text.toString(), txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                                            val gson = Gson()
                                            val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                                            potaskViewModel.callAllPoTask(poTaskRequst)
                                            // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, this, fragmentManager)
                                        } else {
                                            val jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), edt_purchase_order_no!!.text.toString(), mParam1, txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                                            val gson = Gson()
                                            val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                                            potaskViewModel.callAllPoTask(poTaskRequst)
                                            // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, this, fragmentManager)
                                            layout_filters!!.visibility = View.GONE
                                            stop_touch!!.visibility = View.GONE
                                            layout_list!!.visibility = View.VISIBLE
                                            layout_sizeCount!!.visibility = View.VISIBLE
                                        }
                                    } else {
                                        // Bundle bundle = this.getArguments();
                                        if (Notification_pono != null) { //from notification landing
                                            //  String pono = bundle.getString(Constant.NOTIFICATION_PONO);
                                            val jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), Notification_pono, txt_approval_level!!.text.toString(), txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                                            val gson = Gson()
                                            val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                                            potaskViewModel.callAllPoTask(poTaskRequst)
                                            // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, this, fragmentManager)
                                        }
                                    }

                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                                /* } else {
                                }*/

                            } catch (e: JsonIOException) {
                                hideOverlay(context?.supportFragmentManager)
                            }
                        }


                    } else if (response.data?.api == ApiRequestReferralCode.UPLOAD_PO_IMAGE) {
                        hideOverlay(requireActivity().supportFragmentManager)
                        val obj = response.data?.fileuploadResponse
                        Utility.hideImageToastOverlay(fragmentManager)
                        if (obj != null) {
                            if (obj!!.status.equals("SUCCESS", ignoreCase = true)) {
                                Log.d("fileresponse", "fileresponse: Response $obj")
                                imgRemove!!.visibility = View.VISIBLE
                                Log.d("response", obj.toString())
                                masterSearch1!!.uploadFile = obj.filePath
                            }

                        }

                    }
                    if (response.data?.api == ApiRequestReferralCode.DELETE_IMAGE) {
                        hideOverlay(requireActivity().supportFragmentManager)
                        val list = response.data?.boolValue
                        var ss = response.data
                        Toast.makeText(activity, ss.toString(), Toast.LENGTH_SHORT).show()
                        masterSearch1!!.uploadFile = ""
                        setImageFile!!.setImageResource(R.drawable.no_img_fnd)
                        imgRemove!!.visibility = View.GONE

                        /*if (list != null) {
                            if (list.isNotEmpty()) {
                                projectResultDto.clear()
                                projectResultDto.addAll(list)
                            }
                        }*/
                        Log.d("TAG", "isDeleted $list")
                    }
                }
                is Resource1.Error -> {
                    Log.d("TAG", "isDeleted ${response.message}")
                    hideOverlay(requireActivity().supportFragmentManager)
                    ErrorResponseCommonFile(requireActivity(), response.errorData, response.message, requireActivity().supportFragmentManager)
                }
                is Resource1.Loading -> {
                    showOverlay(requireActivity().supportFragmentManager)
                }
            }
        })
    }

    private fun refreshItems() {
        mSwipeRefreshLayout!!.isRefreshing = true
        mSwipeRefreshLayout!!.isEnabled = false
        list
        //////////////
        var jsonObject: JSONObject? = null
        if (mParam1 != null) { //
            if (mParam1.equals("", ignoreCase = true)) {
                jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), edt_purchase_order_no!!.text.toString(), txt_approval_level!!.text.toString(), txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                val gson = Gson()
                val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                potaskViewModel.callAllPoTask(poTaskRequst)
                // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, onFragmentCommunicator, fragmentManager)
            } else {
                jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), edt_purchase_order_no!!.text.toString(), mParam1, txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                val gson = Gson()
                val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                potaskViewModel.callAllPoTask(poTaskRequst)
                // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, onFragmentCommunicator, fragmentManager)
            }
        } else {
            if (Notification_pono != null) { //from notification landing
                //Notification_pono = bundle.getString(Constant.NOTIFICATION_PONO);
                jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), Notification_pono, txt_approval_level!!.text.toString(), txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                val gson = Gson()
                val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                potaskViewModel.callAllPoTask(poTaskRequst)
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, onFragmentCommunicator, fragmentManager)
            }
        }
        /////////////////
    }

    fun onItemsLoadComplete() {
        try {
            mSwipeRefreshLayout!!.isEnabled = true
            mSwipeRefreshLayout!!.isRefreshing = false
        } catch (e: Exception) {
        }
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        mListener = if (context is NotificationCountEventListner) {
            context
        } else {
            throw RuntimeException(
                context.toString()
                        + " must implement OnFragmentInteractionListener"
            )
        }
    }

    override fun onDetach() {
        super.onDetach()
        mListener = null
    }

    private val list: Unit
        private get() {
            taskmasterdatas = ArrayList()
            mAdapter = POApprovalTaskAdapter(requireActivity(), taskmasterdatas!!, this)
            recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }

    /*consumerProfile.getId()*/
    private val requiredApiResponse: Unit
        private get() {
            // val jsonObject1 = JSONObject()
            /* RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETALLPARTY, "", null, onFragmentCommunicator, fragmentManager)
            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.PROJECTSNAME, "", null, onFragmentCommunicator, fragmentManager)
          */
            potaskViewModel.callProjectName()
            potaskViewModel.callPartyNmae()
        }

    private fun fetchdeta() {
        progress!!.visibility = View.VISIBLE
        Handler().postDelayed({ //////////////
            var jsonObject: JSONObject? = null
            if (mParam1 != null) { //
                if (mParam1.equals("", ignoreCase = true)) {
                    jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), edt_purchase_order_no!!.text.toString(), txt_approval_level!!.text.toString(), txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                    val gson = Gson()
                    val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                    potaskViewModel.callAllPoTask(poTaskRequst)
                    // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, onFragmentCommunicator, fragmentManager)
                } else {
                    jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), edt_purchase_order_no!!.text.toString(), mParam1, txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                    val gson = Gson()
                    val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                    potaskViewModel.callAllPoTask(poTaskRequst)
                    // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, onFragmentCommunicator, fragmentManager)
                }
            } else {
                if (Notification_pono != null) { //from notification landing
                    jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, txt_aproval_po_status!!.text.toString(), Notification_pono, txt_approval_level!!.text.toString(), txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "")
                    val gson = Gson()
                    val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                    potaskViewModel.callAllPoTask(poTaskRequst)
                    //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, onFragmentCommunicator, fragmentManager)
                }
            }

            mAdapter!!.notifyDataSetChanged()
            progress!!.visibility = View.GONE
        }, 500)
    }

    private fun sortPONumber(sorting: String) {
        try {
            if (sorting.equals(Constant.DESC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.poId!!.compareTo(lhs!!.poId!!) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.poId!!.compareTo(rhs!!.poId!!) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "something went wrong!", Toast.LENGTH_SHORT).show()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByApprovalStatus(sorting: String) {
        try {
            if (sorting.equals(Constant.DESC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.stageName.compareTo(lhs.stageName) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.poId!!.compareTo(rhs.poId!!) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "something went wrong!", Toast.LENGTH_SHORT).show()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    /* private void sortByPOStatus() {
        Collections.sort(taskmasterdatas, new Comparator<TaskMasterSearch1>() {
            @Override
            public int compare(TaskMasterSearch1 lhs, TaskMasterSearch1 rhs) {
                return lhs.getApprovalStatus().compareTo(rhs.getApprovalStatus());
            }
        });
        mAdapter.notifyDataSetChanged();
    }*/
    private fun sortByTaskStatus(sorting: String) {
        try {
            if (sorting.equals(Constant.DESC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.approvalStatus.compareTo(lhs.approvalStatus) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.poId!!.compareTo(rhs.poId!!) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "something went wrong!", Toast.LENGTH_SHORT).show()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByPORC_ASC(sorting: String) {
        try {
            if (sorting.equals(Constant.DESC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.poRcFlag.compareTo(lhs.poRcFlag) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.poId!!.compareTo(rhs.poId!!) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "something went wrong!", Toast.LENGTH_SHORT).show()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByPORC_DESC(sorting: String) {
        try {
            if (sorting.equals(Constant.DESC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.poRcFlag.compareTo(lhs.poRcFlag) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.poId!!.compareTo(rhs.poId!!) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "something went wrong!", Toast.LENGTH_SHORT).show()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    override fun onClick(view: View) {
        when (view.id) {
            R.id.txtsort -> {
                sortBy = if (sortBy.equals(Constant.ASC, ignoreCase = true)) Constant.DESC else Constant.ASC
                sort(selectedRadio, sortBy)
            }
            R.id.txt_postatus -> {
                setDisabled()
                ispostatus = true
                isProjectname = false
                isVender = false
                ispoaprovallevel = false
                popup_header!!.text = Constant.hint_serach_by_po_status
                salutationList = ArrayList()
                salutationList.add(Constant.hint_serach_by_po_status)
                salutationList.add("APPROVED")
                salutationList.add("APPROVED")
                salutationList.add("CANCELLED")
                salutationList.add("DELIVERY_HEAD_PENDING")
                salutationList.add("PO_HEAD_PENDING")
                salutationList.add("FINANCE_HEAD_PENDING")
                salutationList.add("BU_HEAD_PENDING")
                salutationList.add("DELIVERY_HEAD_REJECTED")
                salutationList.add("PRE_SALE_HEAD_REJECTED")
                salutationList.add("PO_HEAD_REJECTED")
                salutationList.add("FINANCE_HEAD_REJECTED")
                salutationList.add("BU_HEAD_REJECTED")
                salutationList.add("CANCEL_APPROVAL_PENDING")
                salutationList.add("CANCEL_REJECTED")
                setPopupListAdapter(salutationList)
            }
            R.id.txt_approval_level -> {
                setDisabled()
                ispostatus = false
                isProjectname = false
                isVender = false
                ispoaprovallevel = true
                popup_header!!.text = Constant.hint_serach_by_po_status
                popup_header!!.text = "PO Approval"
                salutationList = ArrayList()
                salutationList.add(Constant.hint_Search_by_aprroval_level)
                salutationList.add("PO HEAD")
                salutationList.add("BU HEAD")
                salutationList.add("DELIVERY HEAD")
                salutationList.add("PRE SALE HEAD")
                salutationList.add("FINANCE HEAD")
                salutationList.add("SERVICE HEAD")
                salutationList.add("PO TEAM")
                setPopupListAdapter(salutationList)
            }
            R.id.txt_projectname -> {
                setDisabled()
                ispostatus = false
                isProjectname = true
                isVender = false
                ispoaprovallevel = false
                popup_header!!.text = Constant.hint_Search_by_project
                popup_header!!.text = "Project Name"
                spinnerList = ArrayList()
                try {
                    if (projectnameList.size > 0) {

                        //List<ProjectnameChildDto> searchResults = projectnameParentDto.getSearchResults();
                        val dto1 = spinnerDto()
                        dto1.showText = Constant.hint_Search_by_project
                        dto1.passText = ""
                        spinnerList.add(dto1)
                        var i = 0
                        while (i < projectnameList.size) {
                            val dto = spinnerDto()
                            dto.showText = projectnameList[i].selectionvalue
                            dto.passText = projectnameList[i].selectionid

                            /* spinnerDto dto = new spinnerDto();
                            dto.setShowText(projectnameList.get(i).getAccountName() + "(" + searchResults.get(i).getProjectPin() + ")");
                            dto.setPassText(searchResults.get(i).getId());*/
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.txt_vender -> {
                setDisabled()
                ispostatus = false
                isProjectname = false
                isVender = true
                ispoaprovallevel = false
                popup_header!!.text = Constant.hint_Search_by_vender
                popup_header!!.text = "Vender Name"
                spinnerList = ArrayList()
                try {
                    if (partyList.size > 0) {
                        val dto1 = spinnerDto()
                        dto1.showText = Constant.hint_Search_by_vender
                        dto1.passText = ""
                        spinnerList.add(dto1)
                        var i = 0
                        while (i < partyList.size) {
                            val dto = spinnerDto()
                            dto.showText = partyList[i].selectionvalue
                            dto.passText = partyList[i].selectionid
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.btnApply -> {
                closeFilter()
                taskmasterdatas = null
                taskmasterdatas = ArrayList()
                // Utility.showOverlay(context.getSupportFragmentManager());
                PageNo = 1
                Total_page = 1
                list
                val approvalStatus = txt_aproval_po_status!!.text.toString()
                val purchaseOrderNo = edt_purchase_order_no!!.text.toString()
                val approvalLevel = txt_approval_level!!.text.toString()
                val projectName = txt_projectname!!.hint.toString() + ""
                val vendorName = txt_vender!!.hint.toString() + ""
                val jsonObject = ApiHandler.allTaskMasterInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, approvalStatus, purchaseOrderNo, approvalLevel, projectName, vendorName)
                val gson = Gson()
                val poTaskRequst = gson.fromJson(jsonObject.toString(), PoTaskRequest::class.java)
                potaskViewModel.callAllPoTask(poTaskRequst)
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GETALLTASKMASTER, jsonObject, onFragmentCommunicator, fragmentManager)
            }
            R.id.btnCancel, R.id.stop_touch -> //Stop the touch or close filter
                closeFilter()
            R.id.txtfilter -> {
                txtsort!!.isEnabled = false
                txtfilter!!.isEnabled = false
                sort_linear!!.removeAllViews()
                val sortLay = Utility.addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1 {
                    override fun onCheckedSortListner(txt: String, asc: String) {
                        sort(txt, asc)
                        closeFilter()
                    }
                })
                if (sortLay.parent != null) {
                    (sortLay.parent as ViewGroup).removeView(sortLay)
                }
                layout_filters!!.startAnimation(AnimationUtils.loadAnimation(context, R.anim.slide_in_right))
                sort_linear!!.addView(sortLay)
                sort_linear!!.visibility = View.VISIBLE
                layout_filters!!.visibility = View.VISIBLE
                layout_list!!.visibility = View.VISIBLE
                layout_sizeCount!!.visibility = View.VISIBLE
                stop_touch!!.visibility = View.VISIBLE
                recycleviewsearch!!.isEnabled = false
                layout_nodata_found!!.visibility = View.GONE
            }
            R.id.cancel -> {
                setEnabled()
                selectedListItem = ""
                selectedListItem1 = null
                hidePopup!!.startAnimation(bottomDown)
                hidePopup!!.visibility = View.INVISIBLE
            }
            R.id.confirm -> {
                setEnabled()
                if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
                    if (ispostatus) {
                        txt_aproval_po_status!!.text = selectedListItem
                    } else if (ispoaprovallevel) {
                        txt_approval_level!!.text = selectedListItem
                    } else if (isProjectname) {
                        txt_projectname!!.text = selectedListItem1!!.showText.toString()

                        // if (Validate.notEmpty(selectedListItem1.getPassText())) {
                        txt_projectname!!.hint = selectedListItem1!!.passText
                        /* } else {
                            txt_projectname.setHint(Constant.hint_Search_by_project);
                        }*/
                    } else if (isVender) {
                        txt_vender!!.text = selectedListItem1!!.showText.toString()
                        // if (Validate.notEmpty(selectedListItem1.getPassText())) {
                        txt_vender!!.hint = selectedListItem1!!.passText
                    }
                }
                hidePopup!!.startAnimation(bottomDown)
                hidePopup!!.visibility = View.INVISIBLE
            }
            R.id.txt_clear -> {
                sort_linear!!.removeAllViews()
                sortBy = Constant.ASC
                selectedRadio = sortArr1[0]
                val sortLay = Utility.addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1 {
                    override fun onCheckedSortListner(txt: String, asc: String) {
                        sort(txt, asc)
                        closeFilter()
                    }
                })
                if (sortLay.parent != null) {
                    (sortLay.parent as ViewGroup).removeView(sortLay)
                }
                sort_linear!!.addView(sortLay)
                sort_linear!!.visibility = View.VISIBLE
                sort(selectedRadio, sortBy)
                edt_purchase_order_no!!.setText("")
                //                txt_approval_level.setText(Constant.hint_Search_by_aprroval_level);
//                txt_aproval_po_status.setText(Constant.hint_serach_by_po_status);
                txt_projectname!!.text = Constant.hint_Search_by_project
                txt_vender!!.text = Constant.hint_Search_by_vender
                txt_projectname!!.hint = ""
                txt_vender!!.hint = ""
            }
        }
    }

    private fun closeFilter() {
        layout_filters!!.startAnimation(AnimationUtils.loadAnimation(context, R.anim.slide_out_right))
        txtsort!!.isEnabled = true
        txtfilter!!.isEnabled = true
        layout_filters!!.visibility = View.GONE
        layout_list!!.visibility = View.VISIBLE
        layout_sizeCount!!.visibility = View.VISIBLE
        recycleviewsearch!!.isEnabled = true
        recycleviewsearch!!.isClickable = true
        stop_touch!!.visibility = View.GONE
        layout_nodata_found!!.visibility = View.GONE
    }

    private fun sort(radio: String, sortingBy: String) {
        if (radio == getString(R.string.sortby_po_number)) {
            sortPONumber(sortingBy)
        } else if (radio == getString(R.string.sortby_aproval_status)) {
            sortByApprovalStatus(sortingBy)
        } else if (radio == getString(R.string.sortby_Task_status)) {
            sortByTaskStatus(sortingBy)
        } else if (radio == getString(R.string.sortby_PO_amend)) {
            sortByPORC_ASC(sortingBy)
        }
        selectedRadio = radio
        sortBy = sortingBy
        txtsort!!.text = sortBy
    }

    private fun setEnabled() {
        txt_aproval_po_status!!.isEnabled = true
        txt_approval_level!!.isEnabled = true
        // txt_project_Name.setEnabled(true);
        // txt_Vender.setEnabled(true);
        edt_purchase_order_no!!.isEnabled = true
    }

    private fun setDisabled() {
        txt_aproval_po_status!!.isEnabled = false
        txt_approval_level!!.isEnabled = false
        //  txt_project_Name.setEnabled(false);
        // txt_Vender.setEnabled(false);
        edt_purchase_order_no!!.isEnabled = false
    }

    private fun GeneratePdf_RC() {
        Thread {
            showOverlay(context?.supportFragmentManager)
            val isCreates1 = ProductListAllPDF.instance.createPDFRC(requireContext(), "pdfname", viewRCDto!!)
            Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
            hideOverlay(context?.supportFragmentManager)
            if (isCreates1) {
                viewPdf()
            }
        }.start()
    }

    private fun GeneratePdf() {
        Thread {
            showOverlay(context?.supportFragmentManager)
            val isCreates1 = ProductListAllPDF.instance.createPDF(requireActivity(), "pdfname", viewPodtoresponse1!!)
            Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
            hideOverlay(context?.supportFragmentManager)
            if (isCreates1) {
                viewPdf()
            }
        }.start()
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
        recycleviewsearch!!.layoutAnimation = controller
    }

    private fun viewPdf() {
        try {

            // String dir = Environment.getExternalStorageDirectory().getAbsolutePath()+"/ss";
            val dir = File(requireContext().getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss")
            //File dir = new File(context.getDir(Environment.DIRECTORY_DOCUMENTS , Context.MODE_PRIVATE), "ss");
            val myFile = File(dir, "pdfname.pdf")
            val intent = Intent(Intent.ACTION_VIEW)
            val apkURI = FileProvider.getUriForFile(requireContext(), context?.applicationContext?.packageName + ".provider", myFile /*myFile*/)
            intent.setDataAndType(apkURI, "application/pdf")
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
            try {
                startActivity(intent)
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(context, "No Application Available to View PDF", Toast.LENGTH_SHORT).show()
            }

            /*String url  ="/storage/emulated/0/Android/data/com.aurionpro.gsg_ipms/files/Documents/ss/pdfname.pdf";
            Intent i = new Intent(context, PODetailActivity.class);
            i.putExtra("URL", url);
            startActivity(i);*/
        } catch (e: Exception) {
            Log.v("error", e.message.toString())
            //java.lang.IllegalArgumentException: Failed to find configured root that contains /data/data/com.aurionpro.gsg_ipms/app_Pictures/SIAS/REPORT_PRODUCT/myname1.pdf
        }
    }

    private val errorViewPOActivityListener = Response.ErrorListener { error ->
        // TODO Auto-generated method stub
        hideOverlay(context?.supportFragmentManager)
        val networkResponse = error.networkResponse
        if (networkResponse != null && networkResponse.data != null) {
            val jsonError = String(networkResponse.data)
            // Print Error!
            try {
                val jsonObject = JSONObject(jsonError)
                val statusCode = jsonObject.getString("statusCode")
                val status = jsonObject.getString("status")
                val statusMessage = jsonObject.getString("statusMessage")
                val additionalStatusMessage = jsonObject.getString("additionalStatusMessage")
                showToastOverlay(
                    context?.supportFragmentManager, """
     $status
     $additionalStatusMessage
     """.trimIndent(), R.mipmap.error_icon
                )
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }
    }
    private val errorActivityListener = Response.ErrorListener { error -> // TODO Auto-generated method stub
        hideOverlay(context?.supportFragmentManager)
        Log.i("Dashboard Activity", " Dashboard ActivityError Response============$error")
        sharedPreferenceManager!!.setStringValue(Constant.USERTOKEN, "")
        callLogin(requireContext() as Activity)
    }

    private fun setPopupListAdapter(popupLstItems: ArrayList<String>) {
        /* setDisabled();
        setError();*/
        selectedListItem = ""
        selectedListItem1 = null
        val ad = ArrayAdapter(requireActivity(), R.layout.textcenter, R.id.textItem, salutationList)
        listView!!.adapter = ad
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        hidePopup!!.startAnimation(bottomUp)
        hidePopup!!.visibility = View.VISIBLE
    }

    var spinnerAdapter: SpinnerAdapter? = null
    private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
        selectedListItem = ""
        selectedListItem1 = null
        spinnerAdapter = SpinnerAdapter(activity, R.layout.textcenter, popupLstItems)
        listView!!.adapter = spinnerAdapter
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        hidePopup!!.startAnimation(bottomUp)
        hidePopup!!.visibility = View.VISIBLE
    }

    override fun onCategoryClicked(poid: String?, PoRcFlag: String?) {
        if (poid != "" && poid != null) {
            showOverlay(context?.supportFragmentManager)
            /*if (PoRcFlag == "RC") {
                RestApiStringCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GET_RCPURCHASEORDERINFO, poid, onFragmentCommunicator)
            } else {
                ApiHandler.instance.getViewPO(context, successViewPOActivityListener, errorViewPOActivityListener, poid)
            }*/
        }
    }

    var recycleviewsearch1: RecyclerView? = null
    var txt_nodata: TextView? = null
    var isWorkflowShowInsideActionDialon = false
    var masterSearch1: TaskMasterSearch1? = null
    override fun onItemAction(masterSearch: Any?) {
        // custom dialog
        uploadedFilename = ""
        uploadedFile = ""
        uploadedFlag = false
        dialog = Dialog(requireContext(), R.style.Theme_Dialog)
        masterSearch1 = masterSearch as TaskMasterSearch1?
        dialog!!.setTitle("Title...")
        dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.custom_dialog, null)
        dialog!!.setContentView(v)
        // set the custom dialog components - text, image and button
        val rdioGroup = dialog!!.findViewById<View>(R.id.rdioGroup) as RadioGroup
        val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as TextView
        val edt_remarks = dialog!!.findViewById<View>(R.id.edt_remarks) as EditText
        selectuploadedFile = dialog!!.findViewById<View>(R.id.selectuploadedFile) as TextView
        setImageFile = dialog!!.findViewById<View>(R.id.setuploadedFile) as ImageView
        imgRemove = dialog!!.findViewById<View>(R.id.imgRemove) as ImageView
        val btnSubmit = dialog!!.findViewById<View>(R.id.btnSubmit) as Button
        val btnCancel = dialog!!.findViewById<View>(R.id.btnCancel) as Button
        recycleviewsearch1 = dialog!!.findViewById<View>(R.id.recycleviewsearch1) as RecyclerView
        txt_nodata = dialog!!.findViewById<View>(R.id.txt_nodata) as TextView
        //workflow history details
        if (masterSearch1!!.poId != null) {
            isWorkflowShowInsideActionDialon = true
            if (masterSearch1!!.poRcFlag != null) {
                val jsonObject1 = JSONObject()
                try {
                    jsonObject1.put("body", masterSearch1!!.poId)
                    if (masterSearch1!!.poRcFlag == "PO") {
                        potaskViewModel.callPOHistoryById("" + masterSearch1!!.poId)
                        //  RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, context!!, ApiRequestReferralCode.GETPOHISTORYBYID, "", jsonObject1, onFragmentCommunicator, fragmentManager)
                    } else {
                        potaskViewModel.callRcHistoryById("" + masterSearch1!!.poId)
                        //  RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, context!!, ApiRequestReferralCode.RC_GETPOHISTORYBYID, "", jsonObject1, onFragmentCommunicator, fragmentManager)
                    }
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            }
        }
        imgRemove!!.setOnClickListener {
            if (masterSearch1!!.uploadFile != null && !masterSearch1!!.uploadFile.equals("", ignoreCase = true)) {

                //  val list = response.data?.boolValue
                //var ss = response.data
                Toast.makeText(activity, "File Removed", Toast.LENGTH_SHORT).show()
                masterSearch1!!.uploadFile = ""
                setImageFile!!.setImageResource(R.drawable.no_img_fnd)
                imgRemove!!.visibility = View.GONE

                /*val urtArr = ApiConstant.uRL.split(":").toTypedArray()
                val fullurl = urtArr[0] + ":" + urtArr[1] + masterSearch1!!.uploadFile
                potaskViewModel.DeleteFile(fullurl.trim { it <= ' ' })*/
                //  RestApiStringCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.DELETE_IMAGE, fullurl.trim { it <= ' ' }, onFragmentCommunicator)
            }
        }
        ///
        btnSubmit.setOnClickListener {
            if (!edt_remarks.text.toString().equals("", ignoreCase = true)) {
                val selectedId = rdioGroup.checkedRadioButtonId
                radioButton = dialog!!.findViewById<View>(selectedId) as RadioButton
                if (masterSearch1!!.poRcFlag != null) {
                    masterSearch1!!.remark = edt_remarks.text.toString()
                    var status = ""
                    if (radioButton!!.text.toString().equals("APPROVED", ignoreCase = true)) {
                        status = "APPROVED"
                    } else if (radioButton!!.text.toString().equals("REJECTED FOR AMENDMENT", ignoreCase = true)) {
                        status = "REJECTED"
                    } else if (radioButton!!.text.toString().equals("REJECTED FOR CANCEL", ignoreCase = true)) {
                        status = "CANCELLED"
                    }
                    masterSearch1!!.approvalStatus = status
                    val gson = Gson()
                    try {
                        if (masterSearch1!!.poRcFlag == "RC") {
                            masterSearch1!!.rcId = masterSearch1!!.poId!!
                            masterSearch1!!.poId = null
                            masterSearch1!!.purchaseOrderNo = null
                            //val json = gson.toJson(masterSearch1)
                            // val jsonObject = JSONObject(json)
                            potaskViewModel.callUpdateRCTask(masterSearch1!!)
                            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.RC_Task_UPDATE_TASKMASTER, "", jsonObject, onFragmentCommunicator, fragmentManager)
                        } else { //PO and amend
                            // val json = gson.toJson(masterSearch1)
                            //val jsonObject = JSONObject(json)
                            potaskViewModel.callUpdatePoTask(masterSearch1!!)
                            // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.UPDATE_TASKMASTER, "", jsonObject, onFragmentCommunicator, fragmentManager)
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            } else {
                edt_remarks.error = "Enter Remarks"
            }
        }
        btnCancel.setOnClickListener { dialog!!.dismiss() }
        txtCross.setOnClickListener { dialog!!.dismiss() }
        setImageFile!!.setOnClickListener { selectImage() }
        selectuploadedFile!!.setOnClickListener {
            handleTaskWithUserPermission(CAMERA_REQUES_CODE)
            //selectImage();
        }
        dialog!!.show()
    }

    var projectnameParentDto: ProjectnameParentDto? = null
    var allpartyvenderDto: AllpartyvenderDto? = null
    var workFlowHistoryDto: WorkFlowHistoryDto? = null
    lateinit var venderComparisionDto: VenderComparisionDto
    private var projectnameList: MutableList<Common> = ArrayList()
    private var partyList: MutableList<Common> = ArrayList()
    var taskList: List<TaskMasterSearch1> = ArrayList()
    lateinit var searchTaskPOdto: SearchTaskPOdto
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        @SuppressLint("WrongConstant")
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                ApiRequestReferralCode.DELETE_IMAGE -> {
                    val ss = response_info
                    Toast.makeText(activity, response_info, Toast.LENGTH_SHORT).show()
                    masterSearch1!!.uploadFile = ""
                    setImageFile!!.setImageResource(R.drawable.no_img_fnd)
                    imgRemove!!.visibility = View.GONE
                }
                ApiRequestReferralCode.UPLOAD_PO_IMAGE -> try {
                    if (jobject!!.getString("status").equals("SUCCESS", ignoreCase = true)) {
                        imgRemove!!.visibility = View.VISIBLE
                        Log.d("response", jobject.toString())
                        masterSearch1!!.uploadFile = jobject.getString("filePath")
                        //   {"fileName":"5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","filePath":"\/uploadFile\/ticktaskupload\/5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","status":"SUCCESS"}
                    }
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
                else -> {}
            }
        }

        override fun OnComminicateErrorListner(api: ApiRequestReferralCode?, jsonObject: JSONObject?, error: String?) {
            try {
                if (jsonObject!!.has("status")) {
                    if (jsonObject.has("message")) {
                        showToastOverlay(requireActivity().supportFragmentManager, jsonObject.getString("message"), R.mipmap.error_icon)
                    }
                } else if (jsonObject.has("statusCode")) {
                    val jsonArray = JSONArray(jsonObject.getString("errorDetail"))
                    if (jsonArray is JSONArray) {
                        var errors = ""
                        for (i in 0 until jsonArray.length()) {
                            errors += jsonArray[i].toString()
                        }
                        showToastOverlay(requireActivity().supportFragmentManager, errors, R.mipmap.error_icon)
                    } else {
                        showToastOverlay(requireActivity().supportFragmentManager, jsonObject.getString("errorDetail"), R.mipmap.error_icon)
                    }
                } else {
                    showToastOverlay(requireActivity().supportFragmentManager, error, R.mipmap.error_icon)
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }
    }

    // ==================== UPDATED ANDROID 13–16 PERMISSIONS ====================

    private fun hasCameraPermission(ctx: Context): Boolean {
        val cam = ContextCompat.checkSelfPermission(ctx, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        return if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {
            cam && ContextCompat.checkSelfPermission(ctx, Manifest.permission.WRITE_EXTERNAL_STORAGE) ==
                    PackageManager.PERMISSION_GRANTED
        } else {
            cam
        }
    }

    private fun hasGalleryPermission(ctx: Context): Boolean {
        return when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE -> { // Android 14–16
                ContextCompat.checkSelfPermission(ctx, Manifest.permission.READ_MEDIA_IMAGES) ==
                        PackageManager.PERMISSION_GRANTED ||
                        ContextCompat.checkSelfPermission(ctx, Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED) ==
                        PackageManager.PERMISSION_GRANTED
            }
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU -> { // Android 13
                ContextCompat.checkSelfPermission(ctx, Manifest.permission.READ_MEDIA_IMAGES) ==
                        PackageManager.PERMISSION_GRANTED
            }
            else -> {
                ContextCompat.checkSelfPermission(ctx, Manifest.permission.READ_EXTERNAL_STORAGE) ==
                        PackageManager.PERMISSION_GRANTED
            }
        }
    }

    private fun openGalleryPicker() {
        try {
            val i = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            startActivityForResult(i, GALLERY_IMAGE_REQUEST_CODE)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun copyUriToCacheFile(uri: Uri, fileName: String): File? {
        return try {
            val tempFile = File(requireContext().cacheDir, fileName)
            requireContext().contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(tempFile).use { output ->
                    input.copyTo(output)
                }
            }
            tempFile
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun selectImage() {
        val items = arrayOf<CharSequence>("Take Photo", "Choose from Library", "Cancel")
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Add Photo!")
        builder.setItems(items) { dialog, item ->
            when (items[item]) {
                "Take Photo" -> {
                    pendingCameraAction = true
                    if (hasCameraPermission(requireContext())) {
                        userChoosenTask = "Take Photo"
                        startCameraIntentForResult()
                    } else {
                        val perms = if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {
                            arrayOf(Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                        } else {
                            arrayOf(Manifest.permission.CAMERA)
                        }
                        mediaPermissionLauncher.launch(perms)
                    }
                }
                "Choose from Library" -> {
                    pendingCameraAction = false
                    if (hasGalleryPermission(requireContext())) {
                        userChoosenTask = "Choose from Library"
                        openGalleryPicker()
                    } else {
                        val perms = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            arrayOf(Manifest.permission.READ_MEDIA_IMAGES)
                        } else {
                            arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                        }
                        mediaPermissionLauncher.launch(perms)
                    }
                }
                else -> dialog.dismiss()
            }
        }
        builder.show()
    }

    private fun showPermissionsAlert() {
        val builder = androidx.appcompat.app.AlertDialog.Builder(requireActivity())
        builder.setTitle("Permissions required!")
            .setMessage("Camera needs few permissions to work properly. Grant them in settings.")
            .setPositiveButton("GOTO SETTINGS") { dialog, which -> openSettings(requireActivity()) }
            .setNegativeButton("CANCEL") { dialog, which -> }.show()
    }

    ///=======================================start===============================================================>
    private fun captureImage1() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        val file = CameraUtils.getOutputMediaFile(CameraUtils.MEDIA_TYPE_IMAGE)
        val fileUri = getOutputMediaFileUri(file)
        if (file != null) {
            imageStoragePath = file.absolutePath
        }
        //getRealPathFromURI(context,fileUri);
        //  Uri fileUri = CameraUtils.getOutputMediaFileUri(getActivity().getApplicationContext(), file);
        intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri)

        // start the image capture Intent
        startActivityForResult(intent, CAMERA_CAPTURE_IMAGE_REQUEST_CODE)
    }

    private fun startCameraIntentForResult() {
        // Clean up last time's image
        imageUri = null
        val takePictureIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        try {
            val values = ContentValues()
            values.put(MediaStore.Images.Media.TITLE, "New Picture")
            values.put(MediaStore.Images.Media.DESCRIPTION, "From Camera")
            imageUri = requireContext().contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
            if (imageUri != null) {
                imageStoragePath = imageUri!!.path
            }
            takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri)
            takePictureIntent.putExtra("android.intent.extras.CAMERA_FACING", 1)
            takePictureIntent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION or Intent.FLAG_GRANT_READ_URI_PERMISSION)
            startActivityForResult(takePictureIntent, CAMERA_CAPTURE_IMAGE_REQUEST_CODE)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(requireContext(), "No Camera App Found", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getOutputMediaFileUri(mediaFile: File?): Uri? {
        //		return Uri.fromFile(getOutputMediaFile(type));
        return if (mediaFile != null) {
            FileProvider.getUriForFile(requireContext(), APPLICATION_ID + ".provider", mediaFile)
        } else null
    }

    private fun openDocPicker() {
        try {
            val intent = Intent()
            intent.type = "*/*"
            intent.action = Intent.ACTION_GET_CONTENT
            startActivityForResult(Intent.createChooser(intent, "Select File"), SELECT_DOC_FILE)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun handleTaskWithUserPermission(requestCode: Int) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            openDocPicker()
            return
        }
        DangerousPermissionUtils.getPermission(requireContext(), arrayOf(Manifest.permission.CAMERA, Manifest.permission.READ_EXTERNAL_STORAGE), requestCode)
            .enqueue(object : DangerousPermResponseCallBack {
                override fun onComplete(permissionResponse: DangerousPermissionResponse?) {
                    if (permissionResponse != null) {
                        if (permissionResponse.isGranted) {
                            if (permissionResponse.requestCode == CAMERA_REQUES_CODE) {
                                if (ActivityCompat.checkSelfPermission(
                                        context!!,
                                        Manifest.permission.CAMERA
                                    ) != PackageManager.PERMISSION_GRANTED
                                    && ActivityCompat.checkSelfPermission(
                                        context!!,
                                        Manifest.permission.READ_EXTERNAL_STORAGE
                                    ) != PackageManager.PERMISSION_GRANTED
                                ) {
                                    return
                                }
                                openDocPicker()
                            }
                        }
                    }
                }
            })
    }

    private fun getOutputMediaFile(type: Int): File? {
        val mediaStorageDir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES),
            Constant.IMAGE_DIRECTORY_NAME
        )
        //File mediaStorageDir = new File(getActivity().getDir(Environment.DIRECTORY_PICTURES, Context.MODE_PRIVATE), Constant.IMAGE_DIRECTORY_NAME);
        if (!mediaStorageDir.exists()) {
            if (!mediaStorageDir.mkdirs()) {
                Log.d(Constant.IMAGE_DIRECTORY_NAME, "Oops! Failed create " + Constant.IMAGE_DIRECTORY_NAME + " directory")
                return null
            }
        }
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val mediaFile: File
        mediaFile = if (type == FileColumns.MEDIA_TYPE_IMAGE) {
            File(mediaStorageDir.path + File.separator + "IMG_" + timeStamp + ".jpg")
        } else {
            return null
        }
        return mediaFile
    }

    private fun getImgFname(url: String, defaultFileName: String): String {
        var filename = defaultFileName
        try {
            //|  /storage/emulated/0/Documents/catch22.pdf
            val strArr = url.split("/").toTypedArray()
            filename = strArr[strArr.size - 1]
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return filename
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode == SELECT_DOC_FILE && resultCode == Activity.RESULT_OK && null != data) {
            try {
                val docUri = data.data ?: return
                val byteArray1 = requireContext().contentResolver.openInputStream(docUri)?.use { it.readBytes() } ?: ByteArray(0)
                uploadedFile = Base64.encodeToString(byteArray1, Base64.DEFAULT)
                if (uploadedFile !== "" && uploadedFile != null) {
                    uploadedFilename = getImgFname(docUri.path.toString(), "unknow_file.pdf") //Utility.getUniqueTag() + ".pdf";
                    uploadedFlag = true
                    selectuploadedFile!!.text = ""
                    selectuploadedFile!!.text = uploadedFilename
                    setImageFile!!.setImageResource(R.mipmap.ic_launcher)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        } else if (requestCode == GALLERY_IMAGE_REQUEST_CODE /*RESULT_LOAD_IMAGE*/ && resultCode == Activity.RESULT_OK && null != data) {
            try {
                Log.v("GALLERY_IMAGE", "GALLERY_IMAGE_REQUEST_CODE")
                val selectedImage = data.data ?: return
                val file = copyUriToCacheFile(selectedImage, "gallery_${System.currentTimeMillis()}.jpg") ?: return
                Log.v("GALLERY_IMAGE", file.absolutePath)
                val options = BitmapFactory.Options()
                options.inSampleSize = 8
                capturedImage = BitmapFactory.decodeFile(file.absolutePath, options)
                try {
                    val ei = ExifInterface(file.absolutePath)
                    val orientation = ei.getAttributeInt(
                        ExifInterface.TAG_ORIENTATION,
                        ExifInterface.ORIENTATION_NORMAL
                    )
                    when (orientation) {
                        ExifInterface.ORIENTATION_ROTATE_90 -> capturedImage = rotateImageIfRequired(context, capturedImage, selectedImage)
                        ExifInterface.ORIENTATION_ROTATE_180 -> capturedImage = rotateImageIfRequired(context, capturedImage, selectedImage)
                    }
                } catch (e: Exception) {
                }
                if (capturedImage != null) {
                    potaskViewModel.FileUploadAPI1("poimage", file)
                    // UploadImageVolleyRequest.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPLOAD_PO_IMAGE, capturedImage!!, onFragmentCommunicator, fragmentManager)
                    profileImageSetting(capturedImage!!, file.name)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        } else if (requestCode == CAMERA_CAPTURE_IMAGE_REQUEST_CODE) {
            if (resultCode == Activity.RESULT_OK) {
                tryReloadAndDetectInImage()
            } else if (resultCode == Activity.RESULT_CANCELED) {
                // user cancelled Image capture
                Toast.makeText(
                    requireActivity().applicationContext,
                    "User cancelled image capture", Toast.LENGTH_SHORT
                )
                    .show()
            } else {
                // failed to capture image
                Toast.makeText(
                    requireActivity().applicationContext,
                    "Sorry! Failed to capture image", Toast.LENGTH_SHORT
                )
                    .show()
            }
        } else if (requestCode == RC_PO_APPROVAL_RESPONSE) {
            if (resultCode == Activity.RESULT_OK) {
                refreshItems()
            }
        }
    }

    private fun previewCapturedImage() {
        try {
            val filePath = mCapturedImageFile!!.absolutePath
            // mCapturedimage_Imageview.setVisibility(View.VISIBLE);
            val options = BitmapFactory.Options()
            options.inSampleSize = 8
            capturedImage = BitmapFactory.decodeFile(filePath, options)
            try {
                val fileUri = getOutputMediaFileUri(mCapturedImageFile)
                val ei = ExifInterface(filePath)
                val orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)
                when (orientation) {
                    ExifInterface.ORIENTATION_ROTATE_90 -> capturedImage = rotateImageIfRequired(context, capturedImage, fileUri)
                    ExifInterface.ORIENTATION_ROTATE_180 -> capturedImage = rotateImageIfRequired(context, capturedImage, fileUri)
                }
            } catch (e: Exception) {
            }
            if (capturedImage != null) {
                profileImageSetting(capturedImage!!, filePath)
            }
        } catch (e: NullPointerException) {
            e.printStackTrace()
        }
    }

    fun getRealPathFromURI(context: Context, contentUri: Uri?): String {
        var cursor: Cursor? = null
        return try {
            val proj = arrayOf(MediaStore.Images.Media.DATA)
            cursor = context.contentResolver.query(contentUri!!, proj, null, null, null)
            val column_index = cursor!!.getColumnIndexOrThrow(MediaStore.Images.Media.DATA)
            cursor.moveToFirst()
            cursor.getString(column_index)
        } finally {
            cursor?.close()
        }
    }

    private var imageUri: Uri? = null
    private val newFile: File? = null
    var isLandScape = false
    @SuppressLint("LongLogTag")
    private fun tryReloadAndDetectInImage() {
        try {
            val uri = imageUri ?: return
            Log.v("CAMERA_CAPTURE", "tryReloadAndDetectInImage")
            val oldfile = copyUriToCacheFile(uri, "camera_${System.currentTimeMillis()}.jpg") ?: return
            val imageBitmap: Bitmap = if (Build.VERSION.SDK_INT < 29) {
                MediaStore.Images.Media.getBitmap(requireActivity().contentResolver, uri)
            } else {
                val source = ImageDecoder.createSource(requireActivity().contentResolver, uri)
                ImageDecoder.decodeBitmap(source) { decoder, _, _ ->
                    decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                }
            }

            // Get the dimensions of the View
            val targetWidth = if (isLandScape) 640 else 480
            val maxHeight = if (isLandScape) 480 else 640

            // Determine how much to scale down the image
            val scaleFactor = Math.max(
                imageBitmap.width.toFloat() / targetWidth.toFloat(),
                imageBitmap.height.toFloat() / maxHeight.toFloat()
            )
            val resizedBitmap = Bitmap.createScaledBitmap(
                imageBitmap,
                (imageBitmap.width / scaleFactor).toInt().coerceAtLeast(1),
                (imageBitmap.height / scaleFactor).toInt().coerceAtLeast(1),
                true
            )
            potaskViewModel.FileUploadAPI1("poimage", oldfile)
            // UploadImageVolleyRequest.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPLOAD_PO_IMAGE, resizedBitmap, onFragmentCommunicator, fragmentManager)
            setImageFile!!.setImageBitmap(null)
            setImageFile!!.setImageBitmap(resizedBitmap)
        } catch (e: IOException) {
            Log.e("ERROR", "Error retrieving saved image")
        }
    }

    private fun profileImageSetting(captured_img_bitMap: Bitmap, path: String) {
        uploadedFile = BitMapToString(captured_img_bitMap)
        if (uploadedFile !== "" && uploadedFile != null) {
            uploadedFlag = true
            uploadedFilename = if (userChoosenTask.equals("Choose from Library", ignoreCase = true)) {
                uniqueTag + ".jpg"
            } else {
                Utility.getImgFname(path, "unknow_file.jpg")
            }
            setImageFile!!.setImageBitmap(null)
            setImageFile!!.setImageBitmap(captured_img_bitMap)
            selectuploadedFile!!.text = "select Doc file"
        }
    }

    fun BitMapToString(bitmap: Bitmap): String {
        try {
            val baos = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos)
            //bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos);
            val b = baos.toByteArray()
            return Base64.encodeToString(b, Base64.DEFAULT)
        } catch (e: Exception) {
        }
        return "null"
    }

    ///======================================================================================================>
    private fun galleryIntent() {
        val intent = Intent()
        intent.type = "image/*"
        intent.action = Intent.ACTION_GET_CONTENT //
        startActivityForResult(Intent.createChooser(intent, "Select File"), SELECT_FILE)
    }

    private fun galleryIntent1() {
        val intent = Intent()
        //  intent.setType("application/pdf");
        intent.type = "image/*"
        intent.action = Intent.ACTION_GET_CONTENT //
        startActivityForResult(Intent.createChooser(intent, "Select File"), SELECT_DOC_FILE)
    }

    private fun callCamera() {
        isBroadCastCalled = false
        val intent = Intent(context, ActivityCamera::class.java)
        startActivity(intent)
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private fun checkAndRequestPermissions(isCamera: Boolean): Boolean {
        isCameraClicked = isCamera
        isCameraPermissionRequested = false
        val writepermission = ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.WRITE_EXTERNAL_STORAGE)
        val readpermission = ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.READ_EXTERNAL_STORAGE)
        val camerapermission = ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
        val listPermissionsNeeded: MutableList<String> = ArrayList()
        if (writepermission != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(Manifest.permission.WRITE_EXTERNAL_STORAGE)
        }
        if (readpermission != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
        if (camerapermission != PackageManager.PERMISSION_GRANTED && isCameraClicked) {
            listPermissionsNeeded.add(Manifest.permission.CAMERA)
            isCameraPermissionRequested = true
        }
        if (!listPermissionsNeeded.isEmpty()) {
            requestPermissions(listPermissionsNeeded.toTypedArray(), REQUEST_ID_MULTIPLE_PERMISSIONS)
            return false
        }
        return true
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_ID_MULTIPLE_PERMISSIONS) {
            if (grantResults.size > 0) {
                for (i in permissions.indices) {
                    if (permissions[i] == Manifest.permission.CAMERA) {
                        if (grantResults[i] == PackageManager.PERMISSION_GRANTED) {
                            Log.e("msg", "camera granted")
                            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                                callCamera()
                            }
                        } else {
                            Log.e("msg", "camera not granted")
                        }
                    } else if (permissions[i] == Manifest.permission.WRITE_EXTERNAL_STORAGE) {
                        if (grantResults[i] == PackageManager.PERMISSION_GRANTED) {
                            Log.e("msg", "storage granted")
                            if (isCameraClicked && ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                                if (!isCameraPermissionRequested) callCamera()
                            } else if (!isCameraClicked) {
                                galleryIntent()
                            }
                        } else {
                            Log.e("msg", "storage not granted")
                        }
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        LocalBroadcastManager.getInstance(requireContext()).unregisterReceiver(cameraClosedReceiver)
    }

    private val cameraClosedReceiver: BroadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val imageBitmap: Bitmap
            if (!isBroadCastCalled) {
                isBroadCastCalled = true
                val cameraPath = intent.getStringExtra("ImagePath")
                val isPermissionDenied = intent.getBooleanExtra(Constant.IS_PERMISSION_DENIED, false)
                Log.i("", "cameraPath=== > $cameraPath")
                val imgFile = File(cameraPath)
                // uploadImage(cameraPath);
                if (imgFile.exists()) {
                    imageBitmap = BitmapFactory.decodeFile(imgFile.absolutePath)
                    val byteArrayOutputStream = ByteArrayOutputStream()
                    // imageBitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
                    val byteArray = byteArrayOutputStream.toByteArray()
                    uploadedFile = Base64.encodeToString(byteArray, Base64.DEFAULT)
                    if (uploadedFile !== "" && uploadedFile != null) {
                        uploadedFilename = uniqueTag + ".jpg"
                        uploadedFlag = true
                    }
                    setImageFile!!.setImageBitmap(imageBitmap)
                }
            }
        }
    }
    var mHandlerThread: Handler? = null
    private fun onSelectFromGalleryResult(data: Intent?) {
        try {
            if (data != null) {
                try {
                    var imageBitmap = MediaStore.Images.Media.getBitmap(requireContext().contentResolver, data.data)
                    try {
                        val byteArrayOutputStream = ByteArrayOutputStream()
                        imageBitmap!!.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream)
                        val byteArray = byteArrayOutputStream.toByteArray()
                        uploadedFile = Base64.encodeToString(byteArray, Base64.DEFAULT)
                        if (uploadedFile !== "" && uploadedFile != null) {
                            uploadedFilename = uniqueTag + ".jpg"
                            uploadedFlag = true
                        }
                        setImageFile!!.setImageBitmap(imageBitmap)
                        imageBitmap = null
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                } catch (e: IOException) {
                    e.printStackTrace()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun saveInDir(bmp: Bitmap): String? {
        //make a new picture file
        val pictureFile = outputMediaFile ?: return null
        var out: FileOutputStream? = null
        try {
            out = FileOutputStream(pictureFile)
            bmp.compress(Bitmap.CompressFormat.JPEG, 100, out)
            out.flush()
            out.close()
        } catch (e: IOException) {
            e.printStackTrace()
            return null
        }
        return pictureFile.toString()
    }

    /*@Override
    public void onCategoryClicked(String poid, String PoRcFlag, String taskId) {
        if (!(poid.equals("")) && (poid != null)) {
            Intent i = new Intent(context, PODetailActivity.class);
            i.putExtra("poid", poid);
            i.putExtra("PoRcFlag", PoRcFlag);
            i.putExtra("taskId", taskId);
            startActivity(i);

        }
    }*/
    override fun onCategoryClicked(o: Any?) {
        val masterSearch1 = o as TaskMasterSearch1?
        val poid = if (masterSearch1!!.poId == null) 0 else masterSearch1.poId
        val PoRcFlag = if (masterSearch1.poRcFlag == null) "" else masterSearch1.poRcFlag
        val taskId = if (masterSearch1.entityId == null) "" else masterSearch1.entityId.toString() + ""
        val ApprovalLevel = if (masterSearch1.stageName == null) "" else masterSearch1.stageName
        val taskCount = masterSearch1.taskCount //sachin new ipms

        // if (!(poid.equals("")) && (poid != null)) {
        if (poid == 0) {
            return
        }
        val i = Intent(context, PODetailActivity::class.java)
        i.putExtra("taskobj", masterSearch1)
        i.putExtra("poid", poid)
        i.putExtra("PoRcFlag", PoRcFlag)
        i.putExtra("taskId", taskId)
        i.putExtra("ApprovalLevel", ApprovalLevel)
        i.putExtra("taskCount", taskCount)
        startActivityForResult(i, RC_PO_APPROVAL_RESPONSE)
        //startActivity(i);

        // }
    } /* @Override
    public boolean onQueryTextSubmit(String s) {
        return false;
    }

    @Override
    public boolean onQueryTextChange(String s) {
        spinnerAdapter.getFilter().filter(s);
        return false;
    }*/

    companion object {
        // TODO: Rename parameter arguments, choose names that match
        private const val CAMERA_REQUES_CODE = 101
        private const val RESULT_LOAD_IMAGE = 1
        private const val CAMERA_CAPTURE_IMAGE_REQUEST_CODE = 100

        // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
        private const val REQUEST_ID_MULTIPLE_PERMISSIONS = 201
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"

        /**
        - Use this factory method to create a new instance of
        - this fragment using the provided parameters.
         *
        - @param param1 Parameter 1.
        - @param param2 Parameter 2.
        - @return A new instance of fragment POApprovalTasklFragment.
         */
        // TODO: Rename and change types and number of parameters
        fun newInstance(param1: String?, param2: String?): POApprovalTasklFragment { //aprove level, pono
            val fragment = POApprovalTasklFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }

        private const val Attach = "Attachment"
        private fun rotateImageIfRequired(context: Context?, img: Bitmap?, selectedImage: Uri?): Bitmap? {
            val rotation = getRotation(context, selectedImage)
            return if (rotation != 0 && img != null) {
                val matrix = Matrix()
                matrix.postRotate(rotation.toFloat())
                val rotatedImg = Bitmap.createBitmap(img, 0, 0, img.width, img.height, matrix, true)
                img.recycle()
                rotatedImg
            } else {
                img
            }
        }

        private fun getRotation(context: Context?, selectedImage: Uri?): Int {
            var rotation = 0
            try {
                val content = context?.contentResolver ?: return 0
                val mediaCursor = content.query(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                    arrayOf("orientation", "date_added"),
                    null,
                    null,
                    "date_added desc"
                )
                mediaCursor?.use {
                    if (it.moveToFirst()) {
                        rotation = it.getInt(0)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            return rotation
        }

        @Throws(Exception::class)
        fun loadFileAsBytesArray(fileName: String?): ByteArray {
            val file = File(fileName)
            val length = file.length().toInt()
            val reader = BufferedInputStream(FileInputStream(file))
            val bytes = ByteArray(length)
            reader.read(bytes, 0, length)
            reader.close()
            return bytes
        }
    }
}