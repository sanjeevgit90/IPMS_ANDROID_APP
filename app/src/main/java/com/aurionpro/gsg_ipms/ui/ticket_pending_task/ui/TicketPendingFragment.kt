package com.aurionpro.gsg_ipms.ui.ticket_pending_task.ui

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.media.ExifInterface
import android.net.Uri
import android.os.*
import android.provider.MediaStore
import android.text.TextUtils
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.webkit.WebView
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import android.widget.AdapterView.OnItemSelectedListener
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.adapter1.TicketHistoryAdapter
import com.aurionpro.gsg_ipms.adapter1.TicketNoHistoryAdapter
import com.aurionpro.gsg_ipms.adapter1.TicketTaskAdapter
import com.aurionpro.gsg_ipms.camera.CameraUtils
import com.aurionpro.gsg_ipms.camera.CameraUtils.BITMAP_SAMPLE_SIZE
import com.aurionpro.gsg_ipms.camera.CameraUtils.CAMERA_CAPTURE_IMAGE_REQUEST_CODE
import com.aurionpro.gsg_ipms.camera.CameraUtils.CAMERA_CAPTURE_VIDEO_REQUEST_CODE
import com.aurionpro.gsg_ipms.camera.CameraUtils.GALLERY_IMAGE_REQUEST_CODE
import com.aurionpro.gsg_ipms.camera.CameraUtils.IMAGE_EXTENSION
import com.aurionpro.gsg_ipms.camera.CameraUtils.KEY_IMAGE_STORAGE_PATH
import com.aurionpro.gsg_ipms.camera.CameraUtils.MEDIA_TYPE_IMAGE
import com.aurionpro.gsg_ipms.camera.CameraUtils.MEDIA_TYPE_VIDEO
import com.aurionpro.gsg_ipms.camera.CameraUtils.VIDEO_EXTENSION
import com.aurionpro.gsg_ipms.camera.CameraUtils.checkPermissions
import com.aurionpro.gsg_ipms.camera.CameraUtils.getOutputMediaFile
import com.aurionpro.gsg_ipms.camera.CameraUtils.getOutputMediaFileUri
import com.aurionpro.gsg_ipms.camera.CameraUtils.optimizeBitmap
import com.aurionpro.gsg_ipms.camera.CameraUtils.refreshGallery
import com.aurionpro.gsg_ipms.camera.CameraUtils.rotateImage
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.database.DatabaseHelper
import com.aurionpro.gsg_ipms.databinding.FragmentTicketPendingBinding
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.interfaces.SortAlertEventInterface1
import com.aurionpro.gsg_ipms.location.LocationHandler
import com.aurionpro.gsg_ipms.model.classification.ClassificationsDto
import com.aurionpro.gsg_ipms.model.product.CategoryDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.model.ticket.*
import com.aurionpro.gsg_ipms.model.ticketcategory.TicketCategoryDto
import com.aurionpro.gsg_ipms.model.tripsearch.SeachRecord
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.model.user.UserProfileDto
import com.aurionpro.gsg_ipms.model.vendorparty.AllpartyvenderDto
import com.aurionpro.gsg_ipms.network.*
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.PendingTicketRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.PendingTicketVieModelProviderFactory
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.PendingTicketViewModel
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.SaveTripRequest
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.TicketPendingSearchRequest
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.UpdateTicketTaskRequest
import com.aurionpro.gsg_ipms.ui.ticket_pending_task.data.request.UpdateTripRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.util.BitmapUtilsCitizenN
import com.aurionpro.gsg_ipms.utility.*
import com.aurionpro.gsg_ipms.utility.Utility.addSortToFilter
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.JsonObject
import com.google.gson.reflect.TypeToken
import com.karumi.dexter.Dexter
import com.karumi.dexter.MultiplePermissionsReport
import com.karumi.dexter.PermissionToken
import com.karumi.dexter.listener.PermissionRequest
import com.karumi.dexter.listener.multi.MultiplePermissionsListener

import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.IOException
import java.util.*


class TicketPendingFragment : BaseFragment(), View.OnClickListener, CategoryItemClickListener {
    // TODO: Rename and change types of parameters
    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var txt_ticket_type: TextView? = null
    private var txt_status: TextView? = null
    private var txt_priority: TextView? = null
    private var txt_ticket_owner: TextView? = null
    private var txt_clear: TextView? = null
    private var btnCancel: TextView? = null
    private var txtsort: TextView? = null
    private var edt_search_by_asset: EditText? = null
    private var isticketType = false

    /*accouterments,*/
    private var isStatus = false
    private var isPriority = false
    private var isTicketOwner = false
    private var listView: ListView? = null
    private var popup_list_classic: ListView? = null
    private var hidePopup: LinearLayout? = null
    private var layout_filters: LinearLayout? = null
    private var layout_list: LinearLayout? = null
    private var layout_nodata_found: LinearLayout? = null
    private var hidePopup_classic: LinearLayout? = null
    private var btnApply: Button? = null
    private var btnShowHistory: Button? = null
    private var context: MainActivity? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var recycleviewsearch: RecyclerView? = null
    private var mAdapter: TicketTaskAdapter? = null
    private var mAdapter1: TicketHistoryAdapter? = null
    private var taskmasterdatas: MutableList<TicketTaskResultDto>? = null
    private var taskmasterdatas1: MutableList<TicketHistoryResultDto>? = null
    private var manager: LinearLayoutManager? = null
    private var progress: ProgressBar? = null
    private var isScrolling = false
    private var txtsearchresult_size: TextView? = null
    private var txtfilter: TextView? = null
    private var popup_header: TextView? = null
    private var cancel: ImageView? = null
    private var confirm: ImageView? = null
    private var currentItem = 0
    private var TotalItem = 0
    private var scrolloutItem = 0
    private var edt_search_by_ticket: EditText? = null
    private var PageNo = 1
    private var searchCount = 1
    private var Total_page = 0
    private var selectedListItem = ""
    private var selectedListItem1: spinnerDto? = null
    var consumerProfile: ConsumerProfile? = null
    var bottomDown: Animation? = null
    private var dialog: Dialog? = null
    private val viewTicketByIdDto: ViewTicketByIdDto? = null
    private val categoryDto: CategoryDto? = null
    private val subcategoryDto: CategoryDto? = null
    private var mListener: OnFragmentInteractionListener? = null
    private val CategoryName: String? = null
    private val subCategoryName: String? = null
    private var database: DatabaseHelper? = null
    private var isHistoryEvent = false
    private var userChoosenTask: String? = null
    private var handler: Handler? = null
    private var stop_touch: View? = null
    private var layout_sizeCount: RelativeLayout? = null
    private var sort_linear: RelativeLayout? = null
    var sortArr1 = arrayOf<String>()
    private var selectedRadio = ""
    private var sortBy = ""
    private lateinit var subCategoryAdapter: ArrayAdapter<String>
    private var load_defaultCategory = false
    private lateinit var pendingTicketViewModel: PendingTicketViewModel
	private lateinit var binding:FragmentTicketPendingBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            mParam1 = requireArguments().getString(Constant.NOTICFICATION_TICKETNO)
            mParam2 = requireArguments().getString(ARG_PARAM2)
        }
        restoreFromBundle(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTicketPendingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        handler = Handler(requireActivity().mainLooper)
        context = activity as? MainActivity
        database = DatabaseHelper.getInstance(context)
        context?.supportActionBar?.title = Constant.TITLE_PENDING_TICKET
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        initView(view)
    }
    /**
     * Restoring store image path from saved instance state
     */
    private fun restoreFromBundle(savedInstanceState: Bundle?) {
        if (savedInstanceState != null) {
            if (savedInstanceState.containsKey(KEY_IMAGE_STORAGE_PATH)) {
                imageStoragePath = savedInstanceState.getString(KEY_IMAGE_STORAGE_PATH)
                if (!TextUtils.isEmpty(imageStoragePath)) {
                    if (imageStoragePath!!.substring(imageStoragePath!!.lastIndexOf(".")) == ".$IMAGE_EXTENSION") {
                        previewCapturedImage()
                    } else if (imageStoragePath!!.substring(imageStoragePath!!.lastIndexOf(".")) == ".$VIDEO_EXTENSION") {
                        previewVideo()
                    }
                }
            }
        }
    }

    var mCurFilter = ""

    @SuppressLint("WrongConstant")
    private fun initView(view: View?) {
        progress = view?.findViewById<View>(R.id.progress) as ProgressBar
        recycleviewsearch = view?.findViewById<View>(R.id.recycleviewsearch) as RecyclerView
        edt_search_by_asset = view?.findViewById<View>(R.id.edt_search_by_asset) as EditText
        txt_ticket_type = view?.findViewById<View>(R.id.txt_ticket_type) as TextView
        txt_status = view?.findViewById<View>(R.id.txt_status) as TextView //this is not required
        txt_priority = view?.findViewById<View>(R.id.txt_priority) as TextView
        txt_ticket_owner = view?.findViewById<View>(R.id.txt_ticket_owner) as TextView
        edt_search_by_ticket = view?.findViewById<View>(R.id.edt_search_by_ticket) as EditText
        txt_clear = view?.findViewById<View>(R.id.txt_clear) as TextView
        txtsort = view?.findViewById<View>(R.id.txtsort) as TextView
        popup_header = view?.findViewById<View>(R.id.popup_header) as TextView
        cancel = view?.findViewById<View>(R.id.cancel) as ImageView
        confirm = view?.findViewById<View>(R.id.confirm) as ImageView
        listView = view?.findViewById<View>(R.id.popup_list) as ListView
        hidePopup = view?.findViewById<View>(R.id.hidePopup) as LinearLayout
        layout_nodata_found = view?.findViewById<View>(R.id.layout_nodata_found) as LinearLayout
        btnApply = view?.findViewById<View>(R.id.btnApply) as Button
        btnShowHistory = view?.findViewById<View>(R.id.btnShowHistory) as Button
        btnCancel = view?.findViewById<View>(R.id.btnCancel) as TextView
        txtsearchresult_size = view?.findViewById<View>(R.id.txtsearchresult_size) as TextView
        txtfilter = view?.findViewById<View>(R.id.txtfilter) as TextView
        layout_filters = view?.findViewById<View>(R.id.layout_filters) as LinearLayout
        stop_touch = view?.findViewById(R.id.stop_touch) as View
        stop_touch!!.setOnClickListener(this)
        layout_list = view?.findViewById<View>(R.id.layout_list) as LinearLayout
        //txt_asset_name.setOnClickListener(this);
        txt_ticket_type!!.setOnClickListener(this)
        txt_status!!.setOnClickListener(this)
        txt_priority!!.setOnClickListener(this)
        txt_ticket_owner!!.setOnClickListener(this)
        txt_clear!!.setOnClickListener(this)
        btnCancel!!.setOnClickListener(this)
        btnApply!!.setOnClickListener(this)
        btnShowHistory!!.setOnClickListener(this)
        txtfilter!!.setOnClickListener(this)
        cancel!!.setOnClickListener(this)
        confirm!!.setOnClickListener(this)
        txtsort!!.setOnClickListener(this)
        layout_sizeCount = view?.findViewById<View>(R.id.layout_sizeCount) as RelativeLayout
        stop_touch = view?.findViewById(R.id.stop_touch) as View
        stop_touch!!.setOnClickListener(this)
        sort_linear = view?.findViewById<View>(R.id.sortLinear) as RelativeLayout
        sortArr1 = arrayOf(getString(R.string.sortby_TicketNo), getString(R.string.sortby_ticket_title),
                getString(R.string.sortby_assetName), getString(R.string.sortby_ticket_type),
                getString(R.string.sortby_status), getString(R.string.sortby_ticket_owner))
        selectedRadio = sortArr1[0]
        sortBy = Constant.ASC
        initLayout()
        startLocationActivity(null) //get current location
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
            if ( /*isaccountname ||*/isTicketOwner) {
                selectedListItem1 = spinnerList[position]
            } else {
                selectedListItem = salutationList[position]
            }
            setEnabled()
            if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
                if (isticketType) {
                    txt_ticket_type!!.text = selectedListItem
                } else if (isStatus) {
                    txt_status!!.text = selectedListItem
                } else if (isPriority) {
                    txt_priority!!.text = selectedListItem
                } else if (isTicketOwner) {
                    txt_ticket_owner!!.text = selectedListItem1!!.showText.toString()
                    txt_ticket_owner!!.hint = selectedListItem1!!.passText
                }
            }
            hidePopup!!.startAnimation(bottomDown)
            hidePopup!!.visibility = View.INVISIBLE
        }
        if (mParam1 != null) {
            list
            val jsonObject2 = ApiHandler.getOpenTicketInput(PageNo, Constant.PAGE_SIZE, mParam1, "", "", "", "", "" /*ticketType, status, priority, ticketowner*/)
            val gson = Gson()
            val ticketPendingSearchRequest = gson.fromJson(jsonObject2.toString(), TicketPendingSearchRequest::class.java)
            pendingTicketViewModel.callgetticketTaskByFilter(ticketPendingSearchRequest)
           // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALL_OPEN_TICKET, jsonObject2, onFragmentCommunicator, fragmentManager)
            layout_filters!!.visibility = View.GONE
            stop_touch!!.visibility = View.GONE
            layout_list!!.visibility = View.VISIBLE
            layout_sizeCount!!.visibility = View.VISIBLE
        } else {
            layout_filters!!.visibility = View.GONE
            stop_touch!!.visibility = View.GONE
            layout_list!!.visibility = View.GONE
            layout_sizeCount!!.visibility = View.VISIBLE
        }
        val pendingTicketRepository = PendingTicketRepository(requireActivity())
        val viewModelProviderFactory = PendingTicketVieModelProviderFactory(requireActivity(), pendingTicketRepository)
        pendingTicketViewModel = ViewModelProvider(this, viewModelProviderFactory).get(PendingTicketViewModel::class.java)
       
        requiredApiResponse
        pendingTicketViewModel.common.observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.GETMANAGER) {
                        val list = response.data?.list
                        if (list != null && list.size > 0) {
                            try {
                                userProfileList = list// gson.fromJson(jsonArray.toString(), userListType)
                            } catch (e: Exception) {
                            }
                
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLCATEGORY) {
                        val list = response.data?.list
                        if (list != null && list.size > 0) {
                            try {
                                categoryList = list//gson.fromJson(jsonArray.toString(), userListType)
                    
                            } catch (e: Exception) {
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETALL_OPEN_TICKET) {
                        val ticketTaskdto = response.data?.TicketTaskdto
                        if (ticketTaskdto != null) {
                            try {
                                try {
                                    try {
                                        // val gson = Gson()
                                        // ticketTaskdto = gson.fromJson(jobject.toString(), TicketTaskdto::class.java)
                                        searchCount = ticketTaskdto.totalElements
                                        Total_page = searchCount / Constant.PAGE_SIZE + 1
                                        txtsearchresult_size!!.text = Constant.total_count + searchCount
                                        pendingticketList = ticketTaskdto.content
                                    } catch (e: Exception) {
                                        e.printStackTrace()
                                        searchCount = 0
                                    }
                                    if (pendingticketList.size > 0) {
                                        layout_list!!.visibility = View.VISIBLE
                                        taskmasterdatas!!.addAll(pendingticketList)
                                        sort(selectedRadio, sortBy)
                                        mAdapter!!.notifyDataSetChanged()
                            
                                    } else {
                                        txtsearchresult_size!!.text = Constant.total_count + searchCount
                                        layout_filters!!.visibility = View.GONE
                                        stop_touch!!.visibility = View.GONE
                                        layout_list!!.visibility = View.GONE
                                        layout_sizeCount!!.visibility = View.VISIBLE
                                        recycleviewsearch!!.isEnabled = false
                                        layout_nodata_found!!.visibility = View.VISIBLE
                                    }
                                } catch (e: NumberFormatException) {
                                } catch (e: JsonIOException) {
                                    hideOverlay(fragmentManager)
                                }
                    
                            } catch (e: JsonIOException) {
                                e.printStackTrace()
                                hideOverlay(fragmentManager)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLCLASSIFICATIONS) {
                        val list = response.data?.list
                        if (list != null && list.size > 0) {
                            try {
                                classifiedlist = list
                    
                            } catch (e: java.lang.Exception) {
                                hideOverlay(fragmentManager)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETHISTORY_TICKET_LIST) {
                        val ticketHistoryDto = response.data?.ticketHistoryDto
                        if (ticketHistoryDto != null) {
                            try {
                                try {
                                    // val gson = Gson()
                                    // ticketHistoryDto = gson.fromJson(jobject.toString(), TicketHistoryDto::class.java)
                                    searchCount = ticketHistoryDto.totalElements
                                    Total_page = searchCount / Constant.PAGE_SIZE + 1
                                    txtsearchresult_size!!.text = Constant.total_count + searchCount
                                    ticketHistoryList = ticketHistoryDto.content
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                    searchCount = 0
                                }
                                if (!isWorkflowShowInsideActionDialon) {
                                    if (ticketHistoryList.size > 0) {
                                        taskmasterdatas1!!.addAll(ticketHistoryList)
                                        mAdapter1!!.notifyDataSetChanged()
                                    } else {
                                        txtsearchresult_size!!.text = Constant.total_count + searchCount
                                        layout_filters!!.visibility = View.GONE
                                        layout_list!!.visibility = View.GONE
                                        layout_sizeCount!!.visibility = View.VISIBLE
                                        recycleviewsearch!!.isEnabled = false
                                        layout_nodata_found!!.visibility = View.VISIBLE
                                    }
                                } else {
                                    if (ticketHistoryList.size > 0) {
                                        taskmasterdatas1 = ArrayList()
                                        mAdapter1 = TicketHistoryAdapter(requireActivity(), ticketHistoryList, this@TicketPendingFragment, Constant.F_TAG_HISTORY_DETAILS)
                                        @SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
                                        recycleviewsearch1!!.layoutManager = manager
                                        recycleviewsearch1!!.adapter = mAdapter1
                                        mAdapter1!!.notifyDataSetChanged()
                            
                                    } else {
                                        recycleviewsearch1!!.visibility = View.GONE
                                        txt_nodata!!.text = "No Ticket History Data!"
                                    }
                                }
                            } catch (e: JsonIOException) {
                                e.printStackTrace()
                                hideOverlay(fragmentManager)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETTICKETVIEW) {
                        val viewTicketByIdResultDto = response.data?.viewTicketByIdResultDto
                        if (viewTicketByIdResultDto != null) {
                            hideOverlay(fragmentManager)
                            try {
                                val gson = Gson()
                                if (viewTicketByIdResultDto.entityId != null) {
                                    ticketbyIDobj = viewTicketByIdResultDto// gson.fromJson(jobject.toString(), ViewTicketByIdResultDto::class.java)
                                    dialogTicketView()
                                }
                            } catch (e: JsonIOException) {
                                hideOverlay(fragmentManager)
                            }
                
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETFIND_TICKET_TASK_BYID) {
                        val ticketDataByIdDto = response.data?.ticketTaskByIdDto
                        if (ticketDataByIdDto != null) {
                            hideOverlay(fragmentManager)
                            try {
                                val gson = Gson()
                                if (ticketDataByIdDto.entityId != null) {
                                    taskByIdDto = ticketDataByIdDto// gson.fromJson(jobject.toString(), TicketTaskByIdDto::class.java)
                                }
                            } catch (e: JsonIOException) {
                                Utility.hideOverlay(fragmentManager)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.TICKET_DATA_BYID) {
                        val ticketDataByIdDto1 = response.data?.ticketDataByIdDto
                        if (ticketDataByIdDto1 != null) {
                            try {
                                val gson = Gson()
                                if (ticketDataByIdDto1.entityId != null) {
                                    ticketDataByIdDto = ticketDataByIdDto1//gson.fromJson(jobject.toString(), TicketDataByIdDto::class.java)
                                    if (ticketDataByIdDto?.ticketCategory != null) {
                                        try {
                                            val pos = categoryAdapter!!.getPosition(ticketDataByIdDto?.ticketCategory)
                                            spinnerticketcategoty!!.setSelection(pos)
                                            load_defaultCategory = true
                                        } catch (e: NullPointerException) {
                                            e.printStackTrace()
                                        }
                                    }
                                }
                            } catch (e: JsonIOException) {
                                Utility.hideOverlay(fragmentManager)
                            }
                
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GET_TICKET_TASK_HISTORY) {
                        val ticketHistoryDto = response.data?.ticketTaskArr
                        if (ticketHistoryDto!!.size > 0) {
                            try {
                    
                                ticketNoHistoryList = ticketHistoryDto//gson.fromJson(jsonArray.toString(), userListType)
                                val mAdapter2 = TicketNoHistoryAdapter(requireActivity(), ticketNoHistoryList!!, this@TicketPendingFragment)
                                @SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
                                recycleviewsearch1!!.layoutManager = manager
                                recycleviewsearch1!!.adapter = mAdapter2
                                mAdapter2.notifyDataSetChanged()
                    
                            } catch (e: NumberFormatException) {
                            } catch (e: JsonIOException) {
                                hideOverlay(fragmentManager)
                            }
                        } else {
                            showToastOverlay(requireActivity().supportFragmentManager, "No Histoty Found!", R.mipmap.error_icon)
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.UPDATE_TICKET_HISTORYDATA) {
                        val jsonElement = response.data?.jsonElement
                        if (jsonElement != null) {
                            dialog!!.dismiss()
                            hideOverlay(context?.supportFragmentManager)
                            try {
                                val jsonObject: JsonObject = jsonElement.getAsJsonObject()
                                if (jsonObject!!.has("entityId")) {
                                    try {
                                        showToastOverlay(context?.supportFragmentManager, "Record Update successfully.", R.mipmap.completed)
                                        list
                                        val ticketNo = edt_search_by_ticket!!.text.toString()
                            
                                        //String accountName = txt_asset_name.getHint() + "";
                                        val asset = edt_search_by_asset!!.text.toString()
                                        val ticketType = txt_ticket_type!!.text.toString()
                                        val status = txt_status!!.text.toString()
                                        val priority = txt_priority!!.text.toString()
                                        val ticketowner = txt_ticket_owner!!.hint.toString() + ""
                                        layout_filters!!.visibility = View.GONE
                                        stop_touch!!.visibility = View.GONE
                                        layout_list!!.visibility = View.VISIBLE
                                        layout_sizeCount!!.visibility = View.VISIBLE
                                        recycleviewsearch!!.isEnabled = true
                                        layout_nodata_found!!.visibility = View.GONE
                                        val jsonObject = ApiHandler.getOpenTicketInput(PageNo, Constant.PAGE_SIZE, ticketNo, asset, ticketType, status, priority, ticketowner)
                                        val gson = Gson()
                                        val ticketPendingSearchRequest = gson.fromJson(jsonObject.toString(), TicketPendingSearchRequest::class.java)
                                        pendingTicketViewModel.callgetticketTaskByFilter(ticketPendingSearchRequest)
                                        // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALL_OPEN_TICKET, jsonObject, this, fragmentManager)
                                    } catch (e: Exception) {
                                        e.printStackTrace()
                                    }
                                } else {
                                }
                                hideOverlay(context?.supportFragmentManager)
                            } catch (e: JsonIOException) {
                            }
                
                        }
                    }
                    else if(response.data?.api == ApiRequestReferralCode.UPLOAD_IMAGE){
                        val fileuploadResponse = response.data?.fileuploadResponse
                        if (fileuploadResponse != null) {
                            try {
                                if (fileuploadResponse.status.equals("SUCCESS", ignoreCase = true)) {
                                    imgRemove!!.visibility = View.VISIBLE
                                    taskByIdDto!!.captureImg = fileuploadResponse.filePath
                                    //   {"fileName":"5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","filePath":"\/uploadFile\/ticktaskupload\/5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","status":"SUCCESS"}
                                }
                            } catch (e: JSONException) {
                                e.printStackTrace()
                            }
                        }
                    }
                    else if(response.data?.api == ApiRequestReferralCode.GETSUBALLCATEGORY){
                        val list = response.data?.list
                        if (list != null && list.size>0) {
                            try {
                               // if (jsonArray!!.length() > 0) {
                                 
                                    subCategoriList = list//gson.fromJson(jsonArray.toString(), userListType)
                                    if (subCategoriList.size > 0) {
                                        ticketsubcategoryId_1.clear()
                                        var ticketsubcategoryName = ArrayList<String>()
                                        val ticketsubcategoryId = ArrayList<String>() //
                                        val categoryresult = subCategoriList //ticketsubCategoryDto.getSearchResults();
                                        ticketsubcategoryName.add(Constant.select_ticket_subcategory)
                                        ticketsubcategoryId.add("")
                                        var i = 0
                                        while (i < categoryresult.size) {
                                            ticketsubcategoryName.add(categoryresult[i].selectionvalue)
                                            ticketsubcategoryId.add(categoryresult[i].selectionid)
                                            i++
                                        }
                                        ticketsubcategoryId_1.addAll(ticketsubcategoryId) //this id set global to select category
                                        subCategoryAdapter = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, ticketsubcategoryName)
                                        subCategoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                                        spinnerticketsubcategoty!!.adapter = subCategoryAdapter
                
                                        if (ticketDataByIdDto != null && ticketDataByIdDto?.ticketSubcategory != null) {
                                            val pos = subCategoryAdapter.getPosition(ticketDataByIdDto?.ticketSubcategory!!)
                                            spinnerticketsubcategoty!!.setSelection(pos)
                                            //  }
                                            load_defaultCategory = false
                                        }
                                        edit_resolution!!.setText((if (ticketDataByIdDto!!.resolution != null) ticketDataByIdDto!!.resolution else "") + "")
                
                
                                    } else {
                                        val ticketsubcategoryName = ArrayList<String?>()
                                        val ticketsubcategoryId = ArrayList<String>() //
                                        ticketsubcategoryName.add(Constant.select_ticket_subcategory)
                                        ticketsubcategoryId.add("")
                                        val aa3: ArrayAdapter<String> = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, ticketsubcategoryName)
                                        aa3.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                                        spinnerticketsubcategoty!!.adapter = aa3
                                    }
                               // }
                            } catch (e: NumberFormatException) {
                            } catch (e: JsonIOException) {
                                hideOverlay(fragmentManager)
                            }
                        }
                    }
                    else if(response.data?.api == ApiRequestReferralCode.UPDATEATRIP ||response.data?.api == ApiRequestReferralCode.SAVETRIPFROMTHIRDPARTY){
                        val jsonElement = response.data?.jsonElement
                        if (jsonElement != null) {
                            try {
                                jsonObjecttrips = null
                            } catch (e: JsonIOException) {
                                Utility.hideOverlay(context?.supportFragmentManager)
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    }
        
                    hideOverlay(requireActivity().supportFragmentManager)
                }
                is Resource1.Error -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    ErrorResponseCommonFile(requireActivity(), response.errorData, response.message, requireActivity().supportFragmentManager)
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(requireActivity().supportFragmentManager)
                }
            }
        }
    }

    private val list: Unit
        private get() {
            taskmasterdatas = ArrayList()
            mAdapter = TicketTaskAdapter(requireActivity(), taskmasterdatas!!, this, Constant.F_TAG_TICKET_PENDING)
            recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }
    private val listHistory: Unit
        private get() {
            taskmasterdatas1 = ArrayList()
            mAdapter1 = TicketHistoryAdapter(requireActivity(), taskmasterdatas1!!, this, Constant.F_TAG_HISTORY_DETAILS)
            recycleviewsearch!!.adapter = mAdapter1
            mAdapter1!!.notifyDataSetChanged()
        }

    /* RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETAAL_ACTIVE_CONSUMERPROFILE, jsonObject1, onFragmentCommunicator, getFragmentManager());
        RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETALLCATEGORY, jsonObject1, onFragmentCommunicator, getFragmentManager());
        RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETPARENTTICKET, jsonObject1, onFragmentCommunicator, getFragmentManager());
        RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLCLASSIFICATIONS, jsonObject1, onFragmentCommunicator, getFragmentManager());
   */
    private val requiredApiResponse: Unit
        private get() {
            val jsonObject1 = JSONObject()
            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETMANAGER, "", null, onFragmentCommunicator, fragmentManager)
           // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLCATEGORY, "", null, onFragmentCommunicator, fragmentManager)
           // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLCLASSIFICATIONS, "", null, onFragmentCommunicator, fragmentManager)
	        pendingTicketViewModel.callAllManager()
	        pendingTicketViewModel.callgetAllCategoryList()
	        pendingTicketViewModel.callgetAllClassificationList()
	        val jsonObject = ApiHandler.getOpenTicketInput(PageNo, Constant.PAGE_SIZE, "", "", "", "", "", "")
	        val gson = Gson()
	        val ticketPendingSearchRequest = gson.fromJson(jsonObject.toString(), TicketPendingSearchRequest::class.java)
	        pendingTicketViewModel.callgetticketTaskByFilter(ticketPendingSearchRequest)
           // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALL_OPEN_TICKET, jsonObject, onFragmentCommunicator, fragmentManager)


            /* RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETAAL_ACTIVE_CONSUMERPROFILE, jsonObject1, onFragmentCommunicator, getFragmentManager());
        RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETALLCATEGORY, jsonObject1, onFragmentCommunicator, getFragmentManager());
        RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETPARENTTICKET, jsonObject1, onFragmentCommunicator, getFragmentManager());
        RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLCLASSIFICATIONS, jsonObject1, onFragmentCommunicator, getFragmentManager());
   */
        }

    private fun fetchdeta() {
        progress!!.visibility = View.VISIBLE
        Handler().postDelayed({
            val ticketNo = edt_search_by_ticket!!.text.toString()
            val assets = edt_search_by_asset!!.text.toString()
            // String accountName = txt_asset_name.getHint() + "";
            val ticketType = txt_ticket_type!!.text.toString()
            val status = txt_status!!.text.toString()
            val priority = txt_priority!!.text.toString()
            //String ticketowner = txt_ticket_owner.getHint() + "";
            var ticketowner = txt_ticket_owner!!.text.toString()
            ticketowner = ticketowner.split("@").toTypedArray()[0].replace(".", " ")
            if (isHistoryEvent) {
                val jsonObject1 = ApiHandler.getOpenTicketInput(PageNo, Constant.PAGE_SIZE, ticketNo, assets, ticketType, status, priority, ticketowner)
                val gson = Gson()
                val ticketPendingSearchRequest = gson.fromJson(jsonObject1.toString(), TicketPendingSearchRequest::class.java)
                pendingTicketViewModel.getticketHistoryByFilter(PageNo, Constant.PAGE_SIZE, ticketPendingSearchRequest)
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETHISTORY_TICKET_LIST, jsonObject1, onFragmentCommunicator, fragmentManager)
                mAdapter1!!.notifyDataSetChanged()
            } else {
                val jsonObject = ApiHandler.getOpenTicketInput(PageNo, Constant.PAGE_SIZE, ticketNo, assets, ticketType, status, priority, ticketowner)
                val gson = Gson()
                val ticketPendingSearchRequest = gson.fromJson(jsonObject.toString(), TicketPendingSearchRequest::class.java)
                pendingTicketViewModel.callgetticketTaskByFilter(ticketPendingSearchRequest)
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALL_OPEN_TICKET, jsonObject, onFragmentCommunicator, fragmentManager)
                mAdapter!!.notifyDataSetChanged()
            }
            progress!!.visibility = View.GONE
        }, 500)
    }

    // TODO: Rename method, update argument and hook method into UI event
    fun onButtonPressed(uri: Uri?) {
        if (mListener != null) {
            mListener!!.onFragmentInteraction(uri)
        }
    }

    override fun onDetach() {
        super.onDetach()
        mListener = null
    }

    private fun sortByTicketTitle(sorting: String) {
        if (isHistoryEvent) {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas1) { lhs, rhs -> lhs.ticketTitle.compareTo(rhs.ticketTitle) }
                } else {
                    Collections.sort(taskmasterdatas1) { lhs, rhs -> rhs.ticketTitle.compareTo(lhs.ticketTitle) }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter1!!.notifyDataSetChanged()
        } else {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.ticketTitle.compareTo(rhs.ticketTitle) }
                } else {
                    Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.ticketTitle.compareTo(lhs.ticketTitle) }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter!!.notifyDataSetChanged()
        }
    }

    private fun sortByAssetName(sorting: String) {
        if (isHistoryEvent) {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas1, Comparator { lhs, rhs ->
                        if (lhs.assetName == null) {
                            return@Comparator if (rhs.assetName == null) 0 else -1
                        }
                        if (rhs.assetName == null) {
                            1
                        } else lhs.assetName.compareTo(rhs.assetName)
                    })
                } else {
                    Collections.sort(taskmasterdatas1, Comparator { lhs, rhs ->
                        if (lhs.assetName == null) {
                            return@Comparator if (rhs.assetName == null) 0 else -1
                        }
                        if (rhs.assetName == null) {
                            1
                        } else rhs.assetName.compareTo(lhs.assetName)
                    })
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter1!!.notifyDataSetChanged()
        } else {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                        if (lhs.assetName == null) {
                            return@Comparator if (rhs.assetName == null) 0 else -1
                        }
                        if (rhs.assetName == null) {
                            1
                        } else lhs.assetName.compareTo(rhs.assetName)
                    })
                } else {
                    Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                        if (lhs.assetName == null) {
                            return@Comparator if (rhs.assetName == null) 0 else -1
                        }
                        if (rhs.assetName == null) {
                            1
                        } else rhs.assetName.compareTo(lhs.assetName)
                    })
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter!!.notifyDataSetChanged()
        }
    }

    //
    private fun sortByTicketType(sorting: String) {
        if (isHistoryEvent) {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas1, Comparator { lhs, rhs ->
                        if (lhs.ticketType == null) {
                            return@Comparator if (rhs.ticketType == null) 0 else -1
                        }
                        if (rhs.ticketType == null) {
                            1
                        } else lhs.ticketType.compareTo(rhs.ticketType)
                    })
                } else {
                    Collections.sort(taskmasterdatas1, Comparator { lhs, rhs ->
                        if (lhs.ticketType == null) {
                            return@Comparator if (rhs.ticketType == null) 0 else -1
                        }
                        if (rhs.ticketType == null) {
                            1
                        } else rhs.ticketType.compareTo(lhs.ticketType)
                    })
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter1!!.notifyDataSetChanged()
        } else {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                        if (lhs.ticketType == null) {
                            return@Comparator if (rhs.ticketType == null) 0 else -1
                        }
                        if (rhs.ticketType == null) {
                            1
                        } else lhs.ticketType.compareTo(rhs.ticketType)
                    })
                } else {
                    Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                        if (lhs.ticketType == null) {
                            return@Comparator if (rhs.ticketType == null) 0 else -1
                        }
                        if (rhs.ticketType == null) {
                            1
                        } else rhs.ticketType.compareTo(lhs.ticketType)
                    })
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter!!.notifyDataSetChanged()
        }
    }

    private fun sortByStatus(sorting: String) {
        if (isHistoryEvent) {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas1) { lhs, rhs -> lhs.approvalStatus.compareTo(rhs.approvalStatus) }
                } else {
                    Collections.sort(taskmasterdatas1) { lhs, rhs -> rhs.approvalStatus.compareTo(lhs.approvalStatus) }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter1!!.notifyDataSetChanged()
        } else {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.approvalStatus.compareTo(rhs.approvalStatus) }
                } else {
                    Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.approvalStatus.compareTo(lhs.approvalStatus) }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter!!.notifyDataSetChanged()
        }
    }

    /*private void sortByPriority(String sorting) {
        if(isHistoryEvent){
            try {
                Collections.sort(taskmasterdatas1, new Comparator<TicketHistoryResultDto>() {
                    @Override
                    public int compare(TicketHistoryResultDto lhs, TicketHistoryResultDto rhs) {
                        if (lhs.getPriority() == null) {
                            return (rhs.getPriority() == null) ? 0 : -1;
                        }
                        if (rhs.getPriority() == null) {
                            return 1;
                        }
                        return lhs.getPriority().compareTo(rhs.getPriority());
                    }
                });
            }catch (Exception e){
                e.printStackTrace();
            }
            mAdapter1.notifyDataSetChanged();
        }
        else {
          */
    /*  Collections.sort(taskmasterdatas, new Comparator<TicketSearchresultDto>() {
                @Override
                public int compare(TicketSearchresultDto lhs, TicketSearchresultDto rhs) {
                    if (lhs.getPriority() == null) {
                        return (rhs.getPriority() == null) ? 0 : -1;
                    }
                    if (rhs.getPriority() == null) {
                        return 1;
                    }
                    return lhs.getPriority().compareTo(rhs.getPriority());
                }
            });*/
    /*
            mAdapter.notifyDataSetChanged();
        }
    }*/
    private fun sortByTicketOwner(sorting: String) {
        if (isHistoryEvent) {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas1, Comparator { lhs, rhs ->
                        if (lhs.ticketOwnerName == null) {
                            return@Comparator if (rhs.ticketOwnerName == null) 0 else -1
                        }
                        if (rhs.ticketOwnerName == null) {
                            1
                        } else lhs.ticketOwnerName.compareTo(rhs.ticketOwnerName)
                    })
                } else {
                    Collections.sort(taskmasterdatas1, Comparator { lhs, rhs ->
                        if (lhs.ticketOwnerName == null) {
                            return@Comparator if (rhs.ticketOwnerName == null) 0 else -1
                        }
                        if (rhs.ticketOwnerName == null) {
                            1
                        } else rhs.ticketOwnerName.compareTo(lhs.ticketOwnerName)
                    })
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter1!!.notifyDataSetChanged()
        } else {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                        if (lhs.ticketOwnerName == null) {
                            return@Comparator if (rhs.ticketOwnerName == null) 0 else -1
                        }
                        if (rhs.ticketOwnerName == null) {
                            1
                        } else lhs.ticketOwnerName.compareTo(rhs.ticketOwnerName)
                    })
                } else {
                    Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                        if (lhs.ticketOwnerName == null) {
                            return@Comparator if (rhs.ticketOwnerName == null) 0 else -1
                        }
                        if (rhs.ticketOwnerName == null) {
                            1
                        } else rhs.ticketOwnerName.compareTo(lhs.ticketOwnerName)
                    })
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter!!.notifyDataSetChanged()
        }
    }

    private fun sortByAssignedto(sorting: String) {
        if (isHistoryEvent) {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas1, Comparator { lhs, rhs ->
                        if (lhs.assignToUser == null) {
                            return@Comparator if (rhs.assignToUser == null) 0 else -1
                        }
                        if (rhs.assignToUser == null) {
                            1
                        } else lhs.assignToUser.compareTo(rhs.assignToUser)
                    })
                } else {
                    Collections.sort(taskmasterdatas1, Comparator { lhs, rhs ->
                        if (lhs.assignToUser == null) {
                            return@Comparator if (rhs.assignToUser == null) 0 else -1
                        }
                        if (rhs.assignToUser == null) {
                            1
                        } else rhs.assignToUser.compareTo(lhs.assignToUser)
                    })
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter1!!.notifyDataSetChanged()
        } else {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                        if (lhs.assignToUser == null) {
                            return@Comparator if (rhs.assignToUser == null) 0 else -1
                        }
                        if (rhs.assignToUser == null) {
                            1
                        } else lhs.assignToUser.compareTo(rhs.assignToUser)
                    })
                } else {
                    Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                        if (lhs.assignToUser == null) {
                            return@Comparator if (rhs.assignToUser == null) 0 else -1
                        }
                        if (rhs.assignToUser == null) {
                            1
                        } else rhs.assignToUser.compareTo(lhs.assignToUser)
                    })
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter!!.notifyDataSetChanged()
        }
    }

    private fun sortTicketNo(sorting: String) {
        if (isHistoryEvent) {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas1) { lhs, rhs -> lhs.ticketNo.compareTo(rhs.ticketNo) }
                } else {
                    Collections.sort(taskmasterdatas1) { lhs, rhs -> rhs.ticketNo.compareTo(lhs.ticketNo) }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter1!!.notifyDataSetChanged()
        } else {
            try {
                if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                    Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.ticketNo.compareTo(rhs.ticketNo) }
                } else {
                    Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.ticketNo.compareTo(lhs.ticketNo) }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            mAdapter!!.notifyDataSetChanged()
        }
    }

    private fun setTitle(title: String) {
        context?.supportActionBar!!.title = title
    }

    override fun onClick(view: View) {
        val ticketNo = edt_search_by_ticket!!.text.toString()
        val assets = edt_search_by_asset!!.text.toString()
        // String accountName = txt_asset_name.getHint() + "";
        val ticketType = txt_ticket_type!!.text.toString()
        val status = txt_status!!.text.toString()
        val priority = txt_priority!!.text.toString()
        //String ticketowner = txt_ticket_owner.getHint() + "";
        var ticketowner = txt_ticket_owner!!.text.toString()
        ticketowner = ticketowner.split("@").toTypedArray()[0].replace(".", " ")
        when (view.id) {
            R.id.txt_ticket_type -> {
                setDisabled()
                isticketType = true
                //isaccountname = false;
                isStatus = false
                isPriority = false
                isTicketOwner = false
                popup_header!!.text = Constant.select_ticket_type
                salutationList = ArrayList()
                salutationList.add(Constant.select_ticket_type)
                salutationList.add("Incident")
                salutationList.add("Service")
                salutationList.add("Inquiry")
                salutationList.add("Security")
                setPopupListAdapter(salutationList)
            }
            R.id.txt_status -> {
                setDisabled()
                isticketType = false
                //  isaccountname = false;
                isStatus = true
                isPriority = false
                isTicketOwner = false
                popup_header!!.text = Constant.select_status
                salutationList = ArrayList()
                salutationList.add(Constant.select_status)
                salutationList.add("OPEN")
                salutationList.add("RESOLVED")
                salutationList.add("ESCALATED")
                salutationList.add("FORWARDED")
                salutationList.add("RE-ASSIGNED")
                salutationList.add("CLOSED")
                salutationList.add("ONHOLD")
                salutationList.add("PENDING")
                setPopupListAdapter(salutationList)
            }
            R.id.txt_priority -> {
                setDisabled()
                isticketType = false
                // isaccountname = false;
                isStatus = false
                isPriority = true
                isTicketOwner = false
                popup_header!!.text = Constant.select_priority
                salutationList = ArrayList()
                salutationList.add(Constant.select_status)
                salutationList.add("High")
                salutationList.add("Medium")
                salutationList.add("Low")
                setPopupListAdapter(salutationList)
            }
            R.id.txtsort -> {
                sortBy = if (sortBy.equals(Constant.ASC, ignoreCase = true)) Constant.DESC else Constant.ASC
                sort(selectedRadio, sortBy)
            }
            R.id.txt_ticket_owner -> {
                Log.i("txt_dept ", "txt_dept$userProfileDto")
                setDisabled()
                isticketType = false
                // isaccountname = false;
                isStatus = false
                isPriority = false
                isTicketOwner = true
                popup_header!!.text = "Select owner"
                spinnerList = ArrayList()
                try {
                    if (userProfileList.size > 0) {
                        val dto1 = spinnerDto()
                        dto1.showText = "Select owner"
                        dto1.passText = ""
                        spinnerList.add(dto1)
                        var i = 0
                        while (i < userProfileList.size) {
                            val dto = spinnerDto()
                            dto.showText = userProfileList[i].selectionvalue
                            dto.passText = userProfileList[i].selectionid
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.btnShowHistory -> {
                taskmasterdatas = null
                taskmasterdatas1 = ArrayList()
                PageNo = 1
                Total_page = 1
                isHistoryEvent = true
                listHistory
                context?.supportActionBar!!.title = Constant.TITLE_TICKETS_HISTORY
                closeFilter()
                val jsonObject1 = ApiHandler.getOpenTicketInput(PageNo, Constant.PAGE_SIZE, ticketNo, assets, ticketType, status, priority, ticketowner)
                val gson = Gson()
                val ticketPendingSearchRequest = gson.fromJson(jsonObject1.toString(), TicketPendingSearchRequest::class.java)
                pendingTicketViewModel.getticketHistoryByFilter(PageNo, Constant.PAGE_SIZE, ticketPendingSearchRequest)
                // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETHISTORY_TICKET_LIST, jsonObject1, onFragmentCommunicator, fragmentManager)
        
            }
            R.id.btnApply -> {
                context?.supportActionBar!!.title = Constant.TITLE_PENDING_TICKET
                taskmasterdatas = null
                taskmasterdatas = ArrayList()
                PageNo = 1
                Total_page = 1
                isHistoryEvent = false
                list
                closeFilter()
                val jsonObject = ApiHandler.getOpenTicketInput(PageNo, Constant.PAGE_SIZE, ticketNo, assets, ticketType, status, priority, ticketowner)
                val gson = Gson()
                val ticketPendingSearchRequest = gson.fromJson(jsonObject.toString(), TicketPendingSearchRequest::class.java)
                pendingTicketViewModel.callgetticketTaskByFilter(ticketPendingSearchRequest)
                // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALL_OPEN_TICKET, jsonObject, onFragmentCommunicator, fragmentManager)
            }
            R.id.btnCancel, R.id.stop_touch ->                 //Stop the touch or close filter
                closeFilter()
            R.id.txtfilter -> {
                txtsort!!.isEnabled = false
                txtfilter!!.isEnabled = false
                sort_linear!!.removeAllViews()
                val sortLay = addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1 {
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
                layout_filters!!.startAnimation(AnimationUtils.loadAnimation(context, R.anim.slide_in_right))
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
                    if (isticketType) {
                        txt_ticket_type!!.text = selectedListItem
                    } /*else if (isaccountname) {

                        txt_asset_name.setText(selectedListItem1.getShowText().toString());
                        txt_asset_name.setHint(selectedListItem1.getPassText());

                    } */ else if (isStatus) {
                        txt_status!!.text = selectedListItem
                    } else if (isPriority) {
                        txt_priority!!.text = selectedListItem
                    } else if (isTicketOwner) {
                        txt_ticket_owner!!.text = selectedListItem1!!.showText.toString()
                        txt_ticket_owner!!.hint = selectedListItem1!!.passText
                    }
                }
                hidePopup!!.startAnimation(bottomDown)
                hidePopup!!.visibility = View.INVISIBLE
            }
            R.id.txt_clear -> {
                sort_linear!!.removeAllViews()
                sortBy = Constant.ASC
                selectedRadio = sortArr1[0]
                val sortLay1 = addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1 {
                    override fun onCheckedSortListner(txt: String, asc: String) {
                        sort(txt, asc)
                        closeFilter()
                    }
                })
                if (sortLay1.parent != null) {
                    (sortLay1.parent as ViewGroup).removeView(sortLay1)
                }
                sort_linear!!.addView(sortLay1)
                sort_linear!!.visibility = View.VISIBLE
                sort(selectedRadio, sortBy)
                edt_search_by_ticket!!.setText("")
                edt_search_by_asset!!.setText("")
                txt_ticket_type!!.text = Constant.select_ticket_type
                txt_status!!.text = Constant.select_status
                txt_priority!!.text = Constant.select_priority
                txt_ticket_owner!!.text = Constant.select_ticket_owner
                txt_ticket_owner!!.hint = ""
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
        if (radio == getString(R.string.sortby_TicketNo)) {
            sortTicketNo(sortingBy)
        } else if (radio == getString(R.string.sortby_ticket_title)) {
            sortByTicketTitle(sortingBy)
        } else if (radio == getString(R.string.sortby_assetName)) {
            sortByAssetName(sortingBy)
        } else if (radio == getString(R.string.sortby_ticket_type)) {
            sortByTicketType(sortingBy)
        } else if (radio == getString(R.string.sortby_status)) {
            sortByStatus(sortingBy)
        } else if (radio == getString(R.string.sortby_ticket_owner)) {
            sortByTicketOwner(sortingBy)
        }
        selectedRadio = radio
        sortBy = sortingBy
        txtsort!!.text = sortBy
    }

    var ticketsubcategoryId_1 = ArrayList<String>() //
    var allpartyvenderDto: AllpartyvenderDto? = null
    lateinit var ticketTaskdto: TicketTaskdto
    var userProfileDto: UserProfileDto? = null
    var ticketCategoryDto: TicketCategoryDto? = null
    lateinit var ticketsubCategoryDto: TicketCategoryDto
    lateinit var ticketHistoryDto: TicketHistoryDto
    var classificationsDto: ClassificationsDto? = null
    var viewTicketByIdResultDtos: List<ViewTicketByIdResultDto>? = null
    var classifiedlist: List<Common> = ArrayList()
    var categoryList: List<Common> = ArrayList()
    var subCategoriList: List<Common> = ArrayList()
    var userProfileList: List<Common> = ArrayList()
    var ticketNoHistoryList: List<TicketTaskByIdDto> = ArrayList()
    var ticketVendorDtos: List<TicketVendorDto> = ArrayList<TicketVendorDto>()
    var pendingticketList: List<TicketTaskResultDto> = ArrayList()

    //List<ViewTicketByIdResultDto> ticketbyIDList= new ArrayList<ViewTicketByIdResultDto>();
    var ticketHistoryList: List<TicketHistoryResultDto> = ArrayList()
    var ticketbyIDobj: ViewTicketByIdResultDto? = null
    var taskByIdDto: TicketTaskByIdDto? = null
    var ticketDataByIdDto: TicketDataByIdDto?=null
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                ApiRequestReferralCode.UPLOAD_IMAGE -> try {
                    if (jobject!!.getString("status").equals("SUCCESS", ignoreCase = true)) {
                        imgRemove!!.visibility = View.VISIBLE
                        Log.d("response", jobject.toString())
                        taskByIdDto!!.captureImg = jobject.getString("filePath")
                        //   {"fileName":"5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","filePath":"\/uploadFile\/ticktaskupload\/5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","status":"SUCCESS"}
                    }
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
                ApiRequestReferralCode.DELETE_IMAGE -> {
                    val ss = response_info
                    Toast.makeText(activity, response_info, Toast.LENGTH_SHORT).show()
                    taskByIdDto!!.captureImg = ""
                    imgPreview!!.setImageResource(R.drawable.no_img_fnd)
                    imgRemove!!.visibility = View.GONE
                }
                ApiRequestReferralCode.GETALLCATEGORY -> try {
                    if (jsonArray!!.length() > 0) {
                        val gson = Gson()
                        val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                        categoryList = gson.fromJson(jsonArray.toString(), userListType)
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.VENDORLIST -> try {
                    if (jsonArray!!.length() > 0) {
                        val gson = Gson()
                        val userListType = object : TypeToken<ArrayList<TicketVendorDto?>?>() {}.type
                        ticketVendorDtos = gson.fromJson(jsonArray.toString(), userListType)
                        if (ticketVendorDtos.size > 0) {
                            vendorname!!.add(Constant.select_vendor_name)
                            // ticketcategoryId.add("");
                            var i = 0
                            while (i < ticketVendorDtos.size) {
                                vendorname!!.add(ticketVendorDtos[i].vendorName)
                                i++
                            }
                            vendorAdapter = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, vendorname!!)
                            vendorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                            spinnervendorname!!.adapter = vendorAdapter
                        } else {
                        }
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    Utility.hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETALLCLASSIFICATIONS -> try {
                    if (jsonArray!!.length() > 0) {
                        val gson = Gson()
                        val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                        classifiedlist = gson.fromJson(jsonArray.toString(), userListType)
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETMANAGER -> try {
                    if (jsonArray!!.length() > 0) {
                        val gson = Gson()
                        val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                        userProfileList = gson.fromJson(jsonArray.toString(), userListType)
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GET_TICKET_TASK_HISTORY -> try {
                    if (jsonArray!!.length() > 0) {
                        val gson = Gson()
                        val userListType = object : TypeToken<ArrayList<TicketTaskByIdDto?>?>() {}.type
                        ticketNoHistoryList = gson.fromJson(jsonArray.toString(), userListType)
                        val mAdapter2 = TicketNoHistoryAdapter(requireActivity(), ticketNoHistoryList!!, this@TicketPendingFragment)
                        @SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
                        recycleviewsearch1!!.layoutManager = manager
                        recycleviewsearch1!!.adapter = mAdapter2
                        mAdapter2.notifyDataSetChanged()
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETSUBALLCATEGORY -> try {
                    if (jsonArray!!.length() > 0) {
                        val gson = Gson()
                        val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                        subCategoriList = gson.fromJson(jsonArray.toString(), userListType)
                        if (subCategoriList.size > 0) {
                            ticketsubcategoryId_1.clear()
                            var ticketsubcategoryName = ArrayList<String>()
                            val ticketsubcategoryId = ArrayList<String>() //
                            val categoryresult = subCategoriList //ticketsubCategoryDto.getSearchResults();
                            ticketsubcategoryName.add(Constant.select_ticket_subcategory)
                            ticketsubcategoryId.add("")
                            var i = 0
                            while (i < categoryresult.size) {
                                ticketsubcategoryName.add(categoryresult[i].selectionvalue)
                                ticketsubcategoryId.add(categoryresult[i].selectionid)
                                i++
                            }
                            ticketsubcategoryId_1.addAll(ticketsubcategoryId) //this id set global to select category
                            subCategoryAdapter = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, ticketsubcategoryName)
                            subCategoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                            spinnerticketsubcategoty!!.adapter = subCategoryAdapter
                
                            if (ticketDataByIdDto != null && ticketDataByIdDto?.ticketSubcategory != null) {
                                val pos = subCategoryAdapter.getPosition(ticketDataByIdDto?.ticketSubcategory!!)
                                spinnerticketsubcategoty!!.setSelection(pos)
                                //  }
                                load_defaultCategory = false
                            }
                            edit_resolution!!.setText((if (ticketDataByIdDto!!.resolution != null) ticketDataByIdDto!!.resolution else "") + "")
                
                
                        } else {
                            val ticketsubcategoryName = ArrayList<String?>()
                            val ticketsubcategoryId = ArrayList<String>() //
                            ticketsubcategoryName.add(Constant.select_ticket_subcategory)
                            ticketsubcategoryId.add("")
                            val aa3: ArrayAdapter<String> = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, ticketsubcategoryName)
                            aa3.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                            spinnerticketsubcategoty!!.adapter = aa3
                        }
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETPARENTTICKET -> try {
                    Log.i("getDepartment data ", "" + jobject)
                    if (jobject!!.getString(ApiConstant.STATUS).equals("SUCCESS", ignoreCase = true)) {
                        val gson = Gson()
                        ticketCategoryDto = gson.fromJson(jobject.toString(), TicketCategoryDto::class.java)
                    }
                } catch (e: Exception) {
                }
                ApiRequestReferralCode.GETSUBCATEGORYBYTICKETID -> try {
                    Log.i("getDepartment data ", "" + response_info)
                    val jsonObject = JSONObject(response_info)
                    if (jsonObject.getString(ApiConstant.STATUS).equals("SUCCESS", ignoreCase = true)) {
                        val gson = Gson()
                        ticketsubCategoryDto = gson.fromJson(jsonObject.toString(), TicketCategoryDto::class.java)
                        if (ticketsubCategoryDto.searchResults.size > 0) {
                            ticketsubcategoryId_1.clear()
                            val ticketsubcategoryName = ArrayList<String?>()
                            val ticketsubcategoryId = ArrayList<String>() //
                            val categoryresult = ticketsubCategoryDto.searchResults
                            ticketsubcategoryName.add(Constant.select_ticket_subcategory)
                            ticketsubcategoryId.add("")
                            var i = 0
                            while (i < categoryresult.size) {
                                ticketsubcategoryName.add(categoryresult[i].categoryName)
                                ticketsubcategoryId.add(categoryresult[i].id)
                                i++
                            }
                            ticketsubcategoryId_1.addAll(ticketsubcategoryId) //this id set global to select category
                            val aa3: ArrayAdapter<String> = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, ticketsubcategoryName)
                            aa3.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                            spinnerticketsubcategoty!!.adapter = aa3
                        } else {
                            val ticketsubcategoryName = ArrayList<String?>()
                            val ticketsubcategoryId = ArrayList<String>() //
                            ticketsubcategoryName.add(Constant.select_ticket_subcategory)
                            ticketsubcategoryId.add("")
                            val aa3: ArrayAdapter<String> = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, ticketsubcategoryName)
                            aa3.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                            spinnerticketsubcategoty!!.adapter = aa3
                        }
                    }
                } catch (e: Exception) {
                }
                ApiRequestReferralCode.GETHISTORY_TICKET_LIST -> {
                    try {
                        try {
                            val gson = Gson()
                            ticketHistoryDto = gson.fromJson(jobject.toString(), TicketHistoryDto::class.java)
                            searchCount = ticketHistoryDto.totalElements
                            Total_page = searchCount / Constant.PAGE_SIZE + 1
                            txtsearchresult_size!!.text = Constant.total_count + searchCount
                            ticketHistoryList = ticketHistoryDto.content
                        } catch (e: Exception) {
                            e.printStackTrace()
                            searchCount = 0
                        }
                        if (!isWorkflowShowInsideActionDialon) {
                            if (ticketHistoryList.size > 0) {
                                taskmasterdatas1!!.addAll(ticketHistoryList)
                                mAdapter1!!.notifyDataSetChanged()
                            } else {
                                txtsearchresult_size!!.text = Constant.total_count + searchCount
                                layout_filters!!.visibility = View.GONE
                                layout_list!!.visibility = View.GONE
                                layout_sizeCount!!.visibility = View.VISIBLE
                                recycleviewsearch!!.isEnabled = false
                                layout_nodata_found!!.visibility = View.VISIBLE
                            }
                        } else {
                            if (ticketHistoryList.size > 0) {
                                taskmasterdatas1 = ArrayList()
                                mAdapter1 = TicketHistoryAdapter(requireActivity(), ticketHistoryList, this@TicketPendingFragment, Constant.F_TAG_HISTORY_DETAILS)
                                @SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
                                recycleviewsearch1!!.layoutManager = manager
                                recycleviewsearch1!!.adapter = mAdapter1
                                mAdapter1!!.notifyDataSetChanged()
                    
                            } else {
                                recycleviewsearch1!!.visibility = View.GONE
                                txt_nodata!!.text = "No Ticket History Data!"
                            }
                        }
                    } catch (e: JsonIOException) {
                        e.printStackTrace()
                        hideOverlay(fragmentManager)
                    }
                    hideOverlay(context!!.supportFragmentManager)
                }
                ApiRequestReferralCode.GETALL_OPEN_TICKET -> {
                    try {
                        try {
                            try {
                                val gson = Gson()
                                ticketTaskdto = gson.fromJson(jobject.toString(), TicketTaskdto::class.java)
                                searchCount = ticketTaskdto.totalElements
                                Total_page = searchCount / Constant.PAGE_SIZE + 1
                                txtsearchresult_size!!.text = Constant.total_count + searchCount
                                pendingticketList = ticketTaskdto.content
                            } catch (e: Exception) {
                                e.printStackTrace()
                                searchCount = 0
                            }
                            if (pendingticketList.size > 0) {
                                layout_list!!.visibility = View.VISIBLE
                                taskmasterdatas!!.addAll(pendingticketList)
                                sort(selectedRadio, sortBy)
                                mAdapter!!.notifyDataSetChanged()
                    
                            } else {
                                txtsearchresult_size!!.text = Constant.total_count + searchCount
                                layout_filters!!.visibility = View.GONE
                                stop_touch!!.visibility = View.GONE
                                layout_list!!.visibility = View.GONE
                                layout_sizeCount!!.visibility = View.VISIBLE
                                recycleviewsearch!!.isEnabled = false
                                layout_nodata_found!!.visibility = View.VISIBLE
                            }
                        } catch (e: NumberFormatException) {
                        } catch (e: JsonIOException) {
                            hideOverlay(fragmentManager)
                        }
            
                    } catch (e: JsonIOException) {
                        e.printStackTrace()
                        hideOverlay(fragmentManager)
                    }
                    hideOverlay(context!!.supportFragmentManager)
                }
                ApiRequestReferralCode.GETFIND_TICKET_TASK_BYID -> {
                    hideOverlay(fragmentManager)
                    try {
                        val gson = Gson()
                        if (jobject!!.has("entityId")) {
                            taskByIdDto = gson.fromJson(jobject.toString(), TicketTaskByIdDto::class.java)
                        }
                    } catch (e: JsonIOException) {
                        Utility.hideOverlay(fragmentManager)
                    }
                }
                ApiRequestReferralCode.TICKET_DATA_BYID -> {
                    Utility.hideOverlay(fragmentManager)
                    try {
                        val gson = Gson()
                        if (jobject!!.has("entityId")) {
                            ticketDataByIdDto = gson.fromJson(jobject.toString(), TicketDataByIdDto::class.java)
                            if (ticketDataByIdDto?.ticketCategory != null) {
                                try {
                                    val pos = categoryAdapter!!.getPosition(ticketDataByIdDto?.ticketCategory)
                                    spinnerticketcategoty!!.setSelection(pos)
                                    load_defaultCategory = true
                                } catch (e: NullPointerException) {
                                    e.printStackTrace()
                                }
                            }
                        }
                    } catch (e: JsonIOException) {
                        Utility.hideOverlay(fragmentManager)
                    }
                }
                ApiRequestReferralCode.GETTICKETVIEW -> {
                    hideOverlay(fragmentManager)
                    try {
                        val gson = Gson()
                        if (jobject!!.has("entityId")) {
                            ticketbyIDobj = gson.fromJson(jobject.toString(), ViewTicketByIdResultDto::class.java)
                            dialogTicketView()
                        }
                    } catch (e: JsonIOException) {
                        hideOverlay(fragmentManager)
                    }
                }
                ApiRequestReferralCode.UPDATE_TICKET_HISTORYDATA -> {
                    val strStatus1: String? = null
                    dialog!!.dismiss()
                    hideOverlay(context!!.supportFragmentManager)
                    try {
                        if (jobject!!.has("entityId")) {
                            try {
                                showToastOverlay(context!!.supportFragmentManager, "Record Update successfully.", R.mipmap.completed)
                                list
                                val ticketNo = edt_search_by_ticket!!.text.toString()
                    
                                //String accountName = txt_asset_name.getHint() + "";
                                val asset = edt_search_by_asset!!.text.toString()
                                val ticketType = txt_ticket_type!!.text.toString()
                                val status = txt_status!!.text.toString()
                                val priority = txt_priority!!.text.toString()
                                val ticketowner = txt_ticket_owner!!.hint.toString() + ""
                                layout_filters!!.visibility = View.GONE
                                stop_touch!!.visibility = View.GONE
                                layout_list!!.visibility = View.VISIBLE
                                layout_sizeCount!!.visibility = View.VISIBLE
                                recycleviewsearch!!.isEnabled = true
                                layout_nodata_found!!.visibility = View.GONE
                                val jsonObject = ApiHandler.getOpenTicketInput(PageNo, Constant.PAGE_SIZE, ticketNo, asset, ticketType, status, priority, ticketowner)
                                val gson = Gson()
                                val ticketPendingSearchRequest = gson.fromJson(jsonObject.toString(), TicketPendingSearchRequest::class.java)
                                pendingTicketViewModel.callgetticketTaskByFilter(ticketPendingSearchRequest)
                                // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALL_OPEN_TICKET, jsonObject, this, fragmentManager)
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        } else {
                        }
                        hideOverlay(context!!.supportFragmentManager)
                    } catch (e: JsonIOException) {
                    }
                    Utility.hideOverlay(context!!.supportFragmentManager)
                }
                ApiRequestReferralCode.UPDATEATRIP -> {
                    Utility.hideOverlay(context!!.supportFragmentManager)
                    try {
                        // Toast.makeText(context, "Trips Added", Toast.LENGTH_SHORT).show();
                        jsonObjecttrips = null
                    } catch (e: JsonIOException) {
                        Utility.hideOverlay(context!!.supportFragmentManager)
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                ApiRequestReferralCode.SAVETRIPFROMTHIRDPARTY -> {
                    Utility.hideOverlay(context!!.supportFragmentManager)
                    try {
                        jsonObjecttrips = null
                        //  Toast.makeText(context, "Trips Added", Toast.LENGTH_SHORT).show();
                    } catch (e: JsonIOException) {
                        Utility.hideOverlay(context!!.supportFragmentManager)
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
				
				else -> {}
			}
        }

        ///Error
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
        } /*@Override
        public void OnComminicateErrorListner(ApiRequestReferralCode api, String error) {
            switch (api) {
                case PROJECTSNAME:

                    break;

                case GETALLPARTY:


                case SEARCHPO:
                    Utility.hideOverlay(context.getSupportFragmentManager());
                    Utility.showToastOverlay(context.getSupportFragmentManager(), error, R.mipmap.error_icon);

                    break;
                case GETPURCHASEORDERINFO:
                    Utility.hideOverlay(context.getSupportFragmentManager());
                    Utility.showToastOverlay(context.getSupportFragmentManager(), error, R.mipmap.error_icon);
                    break;
                case UPDATE_TICKET_HISTORYDATA:
                    Utility.hideOverlay(context.getSupportFragmentManager());
                    Utility.showToastOverlay(context.getSupportFragmentManager(), error, R.mipmap.error_icon);
                    break;
                case ERROR:
                    Utility.showToastOverlay(context.getSupportFragmentManager(), error, R.mipmap.error_icon);
                    break;

            }
        }*/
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

    private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
        /* setDisabled();
        setError();
       */
        selectedListItem = ""
        selectedListItem1 = null
        //ArrayAdapter<String> ad = new ArrayAdapter<String>(getActivity(), R.layout.textcenter, R.id.textItem, salutationList);
        val spinnerAdapter = SpinnerAdapter(activity, R.layout.textcenter, popupLstItems)
        listView!!.adapter = spinnerAdapter
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        hidePopup!!.startAnimation(bottomUp)
        hidePopup!!.visibility = View.VISIBLE
    }

    var ad_classic: ArrayAdapter<String>? = null
    private fun setPopupListAdapterClassification(popupLstItems: ArrayList<String>) {
        /* setDisabled();
        setError();*/
        selectedListItem = ""
        selectedListItem1 = null
        ad_classic = ArrayAdapter(requireActivity(), android.R.layout.simple_list_item_multiple_choice, popupLstItems)
        popup_list_classic!!.choiceMode = ListView.CHOICE_MODE_MULTIPLE
        popup_list_classic!!.adapter = ad_classic
        //popup_list_classic.setItemChecked(1, true);
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        hidePopup_classic!!.startAnimation(bottomUp)
        hidePopup_classic!!.visibility = View.VISIBLE
    }

    private fun setEnabled() {
        edt_search_by_asset!!.isEnabled = true
        txt_ticket_type!!.isEnabled = true
        txt_status!!.isEnabled = true
        txt_priority!!.isEnabled = true
        txt_ticket_owner!!.isEnabled = true
        edt_search_by_ticket!!.isEnabled = true
    }

    private fun setDisabled() {
        edt_search_by_asset!!.isEnabled = false
        txt_ticket_type!!.isEnabled = false
        txt_status!!.isEnabled = false
        txt_priority!!.isEnabled = false
        txt_ticket_owner!!.isEnabled = false
        edt_search_by_ticket!!.isEnabled = false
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

    fun hideKeyboard() {
        val view = context?.currentFocus
        if (view != null) {
            val imm = context?.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    override fun onStop() {
        super.onStop()
        /*   if (dialog != null) {
            dialog.dismiss();
            dialog = null;
        }*/
    }

    private fun dialogTicketView() {
        // custom dialog
        dialog = Dialog(requireContext(), R.style.Theme_Dialog)

        // dialog.setTitle("Title...");
        dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = requireContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.asset_view, null)
        dialog!!.setContentView(v)

        // set the custom dialog components - text, image and button
        val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as TextView
        val txtTitle = dialog!!.findViewById<View>(R.id.txtTitle) as TextView
        txtTitle.text = "View Ticket"
        //assetViewByIDDto
//        val edt_remarks = dialog!!.findViewById<View>(R.id.edt_remarks) as EditText
        val webView = dialog!!.findViewById<View>(R.id.webview) as WebView
        val viewTicketByIdResultDtos: MutableList<ViewTicketByIdResultDto?> = ArrayList() //viewTicketByIdDto.getSearchResults();
        viewTicketByIdResultDtos.add(ticketbyIDobj)
        if (viewTicketByIdResultDtos.size > 0) {
            for (i in viewTicketByIdResultDtos.indices) {
                var myHtmlString = """<html><body><h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;padding:4px">Ticket No.</h3>
<table style="width:100%;font-size: 13px;"><tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Ticket No</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketNo}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Asset Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.assetName}</td>
  </tr>
  </table>
<h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;;padding:4px">Basic Details</h3>
<table style="width:100%;font-size: 13px; ">  <tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Account Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.accountName}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Contact Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.contactName}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Email Id</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.email}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Phone No</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.phone}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Category</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.category}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Sub-Category</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.subCategory}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Ticket Title</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketTitle}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Problem Description</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.description}</td>
 </tr>
 </table>
<h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;;padding:4px">Ticket Classifications</h3>
<table style="width:100%;font-size: 13px; ">  <tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Ticket Owner</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketOwnerName}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Ticket Type</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketType}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Priority</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.priority}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Create Date Time</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${longToString(viewTicketByIdResultDtos[i]!!.createddate)}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">SLA Resolution Date Time</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${longToString(viewTicketByIdResultDtos[i]!!.resolutionDate)}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Channel</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.channel}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Classification</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.classifications}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Resolution</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.resolution}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Status</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketStatus}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Ticket Closed Date Time</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${longToString(viewTicketByIdResultDtos[i]!!.ticketClosedTime)}</td>
  </tr>
  </table>
<h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;;padding:4px">Ticket Assignment</h3>
<table style="width:100%;font-size: 13px; ">  <tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;;font-weight:bold">Assigned To</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.assignName}</td>
  </tr>
  </table>
</body></html>"""
                /* List<TicketHistoryResultDto> ticketHistoryResultDtos = viewTicketByIdResultDtos.get(i).getTicketHistory();

                if(ticketHistoryResultDtos.size()>0) {
                    myHtmlString += "<h3 style=\"background-color:rgb(137, 10, 83);color:white;font-size: 14px;;padding:4px\">HelpDesk/IT Comments</h3>\n" +
                            "<table style=\"width:100%;font-size: 13px; \">" +
                            "  <tr style=\"background-color:Aquamarine;width:100%\">\n" +
                            "<td style=\"padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:20%\">Date " + "</td>\n" +
                            "<td style=\"padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:20%\">Assigned To" + "</td>\n" +
                            "<td style=\"padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:20%\">Status" + "</td>\n" +
                            "<td style=\"padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:20%\">Remark" + "</td>\n" +
                            "<td style=\"padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:20%\">Actioned By" + "</td>\n" +
                            "  </tr>\n";
                    for (int k = 0; k < ticketHistoryResultDtos.size(); k++) {
                        myHtmlString += "  <tr style=\"background-color:Azure ;width:100%\">\n" +
                                "<td style=\"padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:20%\">" + ticketHistoryResultDtos.get(k).getActionedOn() + "</td>\n" +
                                "<td style=\"padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:20%\">" + ticketHistoryResultDtos.get(k).getAssignName() + "</td>\n" +
                                "<td style=\"padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:20%\">" + ticketHistoryResultDtos.get(k).getTicketStatus() + "</td>\n" +
                                "<td style=\"padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:20%\">" + ticketHistoryResultDtos.get(k).getRemark() + "</td>\n" +
                                "<td style=\"padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:20%\">" + ticketHistoryResultDtos.get(k).getActionedBy() + "</td>\n" +
                                "  </tr>\n";
                    }
                    myHtmlString += "  </table>\n";
                }*/myHtmlString += " </body></html>"
                webView.loadData(myHtmlString, "text/html", "UTF-8")
                break
            }
        }
        txtCross.setOnClickListener { dialog!!.dismiss() }
        dialog!!.show()
    }

    override fun onCategoryClicked(id: String?, param: String?) {
        if (id != "" && id != null) {
            val jsonObject1 = JSONObject()
            try {
                jsonObject1.put("body", id)
                pendingTicketViewModel.callticketView(id)
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETTICKETVIEW, jsonObject1, onFragmentCommunicator, fragmentManager)
            } catch (e: JSONException) {
                e.printStackTrace()
            }

            
        }
    }

    var recycleviewsearch1: RecyclerView? = null
    var txt_nodata: TextView? = null
    var isWorkflowShowInsideActionDialon = false
    var spinnerticketcategoty: Spinner? = null
    var spinnerticketsubcategoty: Spinner? = null
    var spinnervendorname: Spinner? = null
    var imgPreview: ImageView? = null
    var imgRemove: ImageView? = null
    var masterSearch1: TicketTaskResultDto? = null
    lateinit var categoryAdapter: ArrayAdapter<String>
    lateinit var vendorAdapter: ArrayAdapter<String>
    lateinit var ticketcategoryName: ArrayList<String>
    var vendorname: ArrayList<String?>? = null
    var edit_resolution: EditText? = null
    val selectedTrip = arrayOfNulls<String>(1)
    override fun onItemAction(ticketSearchresultdto: Any?): Unit {
        uploadedFilename = ""
        uploadedFile = ""
        uploadedFlag = false
        val assignName = ArrayList<String>()
        val assignToId = ArrayList<String>() //
        ticketcategoryName = ArrayList()
        vendorname = ArrayList()
        val ticketcategoryId = ArrayList<String>() //
        startLocationActivity(null) //get current location
        val tripArr = ArrayList<String?>()
        tripArr.add(Constant.select_trip)
        tripArr.add("VEHICLES USED")
        tripArr.add("NO VEHICLES USED")
        val StatusArr = ArrayList<String?>()
        StatusArr.add(Constant.select_Action)
        StatusArr.add("Resolved")
        // StatusArr.add("Escalated"); //not present in web
        StatusArr.add("Forwarded")
        StatusArr.add("Re-assigned")
        StatusArr.add("Onhold")
        StatusArr.add("Closed")
        val StatusIdArr = ArrayList<String>() //
        StatusIdArr.add("")
        StatusIdArr.add("RESOLVED")
        //StatusIdArr.add("ESCALATED");
        StatusIdArr.add("FORWARDED")
        StatusIdArr.add("REASSIGNED")
        StatusIdArr.add("ONHOLD")
        StatusIdArr.add("CLOSED")
        dialog = Dialog(requireContext(), R.style.Theme_Dialog)
        masterSearch1 = ticketSearchresultdto as TicketTaskResultDto?
        dialog!!.setTitle("Title...")
        dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_ticket_action, null)
        dialog!!.setContentView(v)
        val jsonObject = JSONObject()
        try {
            jsonObject.put("body", masterSearch1!!.ticketNo)
            pendingTicketViewModel.callgetTicketTaskHistory(masterSearch1!!.ticketNo)
           // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GET_TICKET_TASK_HISTORY, "", jsonObject, onFragmentCommunicator, fragmentManager)
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        val jsonObject1 = JSONObject()
        try {
            jsonObject1.put("body", masterSearch1!!.entityId)
            pendingTicketViewModel.callgetFindTicketById(""+masterSearch1!!.entityId)
          //  RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETFIND_TICKET_TASK_BYID, jsonObject1, onFragmentCommunicator, fragmentManager)
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        val jsonObject2 = JSONObject()
        try {
            jsonObject2.put("body", masterSearch1!!.ticketId)
            pendingTicketViewModel.callgetTicketdataById(""+masterSearch1!!.ticketId)
            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.TICKET_DATA_BYID, jsonObject2, onFragmentCommunicator, fragmentManager)
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        recycleviewsearch1 = dialog!!.findViewById<View>(R.id.recycleviewsearch1) as RecyclerView
        txt_nodata = dialog!!.findViewById<View>(R.id.txt_nodata) as TextView
        // set the custom dialog components - text, image and button
        imgPreview = dialog!!.findViewById<View>(R.id.imgPreview) as ImageView
        imgRemove = dialog!!.findViewById<View>(R.id.imgRemove) as ImageView
        hidePopup_classic = dialog!!.findViewById<View>(R.id.hidePopup_classic) as LinearLayout
        val cancel_classic = dialog!!.findViewById<View>(R.id.cancel_classic) as ImageView
        val confirm_classic = dialog!!.findViewById<View>(R.id.confirm_classic) as ImageView
//        val rdioGroup = dialog!!.findViewById<View>(R.id.rdioGroup) as RadioGroup
        val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as TextView
        val spinner = dialog!!.findViewById<View>(R.id.spinner) as Spinner
        spinnerticketcategoty = dialog!!.findViewById<View>(R.id.spinnerTicketcategory) as Spinner
        imgPreview!!.setImageResource(R.drawable.ic_image_black_24dp)
        val spinnerTicketOwner = dialog!!.findViewById<View>(R.id.spinnerTicketOwner) as Spinner
        val spinnerTicketClassification = dialog!!.findViewById<View>(R.id.spinnerTicketClassification) as TextView
        spinnerticketsubcategoty = dialog!!.findViewById<View>(R.id.spinnerTickeSubtcategory) as Spinner
        val layout_assignto = dialog!!.findViewById<View>(R.id.layout_assignto) as FrameLayout
        val layout_resoved_Date = dialog!!.findViewById<View>(R.id.layout_resoved_Date) as LinearLayout
        val layout_vendor = dialog!!.findViewById<View>(R.id.layout_vendor) as FrameLayout
        val layout_close_Date = dialog!!.findViewById<View>(R.id.layout_close_Date) as LinearLayout
        val layout_trip = dialog!!.findViewById<View>(R.id.layout_trip) as FrameLayout
        popup_list_classic = dialog!!.findViewById<View>(R.id.popup_list_classic) as ListView
        val edt_remarks = dialog!!.findViewById<View>(R.id.edt_remarks) as EditText
        edit_resolution = dialog!!.findViewById<View>(R.id.edit_resolution) as EditText
        val btnSubmit = dialog!!.findViewById<View>(R.id.btnSubmit) as Button
        val txt_resolvedDate = dialog!!.findViewById<View>(R.id.txt_resolvedDate) as TextView
        val txt_close_Date = dialog!!.findViewById<View>(R.id.txt_close_Date) as TextView
        spinnervendorname = dialog!!.findViewById<View>(R.id.spinnervendorname) as Spinner
        val spinnertrip = dialog!!.findViewById<View>(R.id.spinnertrip) as Spinner
        val jsonArray = JSONArray()
        val aa: ArrayAdapter<String> = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, StatusArr)
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = aa
        val trip: ArrayAdapter<String> = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, tripArr)
        trip.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnertrip.adapter = trip
        try {

            //  if (userProfileDto.getSearchResults().size() > 0) {
            if (userProfileList.size > 0) {
                //List<UserProfileResultDto> searchResults = userProfileDto.getSearchResults();

                // if (searchResults.size() > 0) {
                assignName.add(Constant.select_Assignedto)
                assignToId.add("")
                for (i in userProfileList.indices) {
                    assignName.add(userProfileList[i].selectionvalue)
                    assignToId.add(userProfileList[i].selectionid)
                }
                val aa1: ArrayAdapter<String> = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, assignName)
                aa1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                spinnerTicketOwner.adapter = aa1
                // }
            } else {
	            pendingTicketViewModel.callAllManager()
	            
                //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETMANAGER, "", null, onFragmentCommunicator, fragmentManager)
            }
            ////...................................
            imgRemove!!.setOnClickListener {
                if (taskByIdDto!!.captureImg != null && !taskByIdDto!!.captureImg.equals("", ignoreCase = true)) {
	                Toast.makeText(activity, "Image Removed!", Toast.LENGTH_SHORT).show()
	                taskByIdDto!!.captureImg = ""
	                imgPreview!!.setImageResource(R.drawable.no_img_fnd)
	                imgRemove!!.visibility = View.GONE
	                
                    /*val urtArr = ApiConstant.uRL.split(":").toTypedArray()
                    val fullurl = urtArr[0] + ":" + urtArr[1] + taskByIdDto!!.captureImg
                    RestApiStringCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.DELETE_IMAGE, fullurl.trim { it <= ' ' }, onFragmentCommunicator)
               */ }
            }
            /// ticket classification
            spinnerTicketClassification.setOnClickListener {
                //if (classificationsDto.getSearchResults().size() > 0) {
                if (classifiedlist.size > 0) {
                    val classificationsResult = classifiedlist
                    val classificationname = ArrayList<String>()
                    for (i in classificationsResult.indices) {
                        classificationname.add(classificationsResult[i].selectionvalue)
                        //classificationId.add(classificationsResult.get(i).getId());
                    }
                    spinnerTicketClassification.isEnabled = false
                    setPopupListAdapterClassification(classificationname)
                }
            }

           
            //if (ticketCategoryDto.getSearchResults().size() > 0) {
            if (categoryList.size > 0) {
                val categoryresult = categoryList //ticketCategoryDto.getSearchResults();
                if (categoryresult.size > 0) {
                    ticketcategoryName.add(Constant.select_ticket_category)
                    ticketcategoryId.add("")
                    for (i in categoryresult.indices) {
                        ticketcategoryName.add(categoryresult[i].selectionvalue)
                        ticketcategoryId.add(categoryresult[i].selectionid)
                    }
                    categoryAdapter = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, ticketcategoryName!!)
                    categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                    spinnerticketcategoty!!.adapter = categoryAdapter
                } else {
                    categoryAdapter = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, ticketcategoryName!!)
                    categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                    spinnerticketcategoty!!.adapter = categoryAdapter
                }
            }
            /// ticket sub category
            val ticketsubcategoryName = ArrayList<String?>()
            val ticketsubcategoryId = ArrayList<String>() //
            ticketsubcategoryName.add(Constant.select_ticket_subcategory)
            ticketsubcategoryId.add("")
            val aa3: ArrayAdapter<String> = ArrayAdapter<String>(requireActivity(), android.R.layout.simple_spinner_item, ticketsubcategoryName)
            aa3.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerticketsubcategoty!!.adapter = aa3
        } catch (e: Exception) {
            e.printStackTrace()
        }
        val actionId = arrayOfNulls<String>(1)
        spinner.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                //  if (i > 0) {
                actionId[0] = StatusIdArr[i]
                if (actionId[0] == "RESOLVED") {
                    layout_assignto.visibility = View.GONE
                    layout_resoved_Date.visibility = View.VISIBLE
                    layout_close_Date.visibility = View.GONE
                    layout_vendor.visibility = View.GONE
                    layout_trip.visibility = View.GONE
                } else if (actionId[0] == "FORWARDED" || actionId[0] == "REASSIGNED") {
                    layout_assignto.visibility = View.VISIBLE
                    layout_resoved_Date.visibility = View.GONE
                    layout_close_Date.visibility = View.GONE
                    layout_vendor.visibility = View.GONE
                    txt_resolvedDate.text = Constant.select_resolvedDate
                } else if (actionId[0] == "ESCALATED") {
                    layout_assignto.visibility = View.GONE
                    layout_resoved_Date.visibility = View.GONE
                    layout_close_Date.visibility = View.GONE
                    layout_vendor.visibility = View.VISIBLE
                    layout_trip.visibility = View.GONE
                } else if (actionId[0] == "CLOSED") {
                    layout_assignto.visibility = View.GONE
                    layout_resoved_Date.visibility = View.GONE
                    layout_close_Date.visibility = View.VISIBLE
                    layout_vendor.visibility = View.GONE
                    layout_trip.visibility = View.VISIBLE
                    txt_close_Date.text = Constant.select_closeDate
                } else {
                    layout_assignto.visibility = View.GONE
                    layout_resoved_Date.visibility = View.GONE
                    layout_close_Date.visibility = View.GONE
                    layout_vendor.visibility = View.GONE
                    layout_trip.visibility = View.GONE
                    txt_resolvedDate.text = Constant.select_resolvedDate
                }
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }
        val selectedAssignId = arrayOfNulls<String>(1)
        val selectedAssignname = arrayOfNulls<String>(1)
        val selectedTicketCategoryId = arrayOfNulls<String>(1)
        val selectedTicketSUbCategoryId = arrayOfNulls<String>(1)
        val selectedclasificationId = arrayOfNulls<String>(1)
        val selectedVendorName = arrayOfNulls<String>(1)
        selectedAssignId[0] = ""
        selectedAssignname[0] = ""
        selectedTicketCategoryId[0] = ""
        selectedTicketSUbCategoryId[0] = ""
        selectedVendorName[0] = ""
        selectedTrip[0] = ""
        spinnerTicketOwner.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                //  if (i > 0) {
                selectedAssignId[0] = assignToId[i]
                selectedAssignname[0] = assignName[i]

                //resolved & reassign assign ane jayega
                //  }
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }
        spinnervendorname!!.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                if (i > 0) {
                    selectedVendorName[0] = vendorname!![i]
                    // selectedAssignname[0] = assignName.get(i);

                    //resolved & reassign assign ane jayega
                }
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }
        spinnertrip.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                if (i > 0) {
                    selectedTrip[0] = tripArr[i]
                    if (selectedTrip[0].equals("VEHICLES USED", ignoreCase = true)) {
                        val intent = Intent(context, VehicleDetailActivity::class.java)
                        intent.putExtra("ticketId", masterSearch1!!.ticketId)
                        intent.putExtra("ticketNo", masterSearch1!!.ticketNo)
                        startActivityForResult(intent, CameraUtils.VEHICLE_PAGE_REQUEST_CODE) // Activity is started with requestCode 2
                    }
                }
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }
        spinnerticketcategoty!!.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                if (i > 0) {
                    selectedTicketCategoryId[0] = ticketcategoryId[i]
                    //val jsonObject1 = JSONObject()
                    try {
                        //jsonObject1.put("body", selectedTicketCategoryId[0])
                        pendingTicketViewModel.callTicketSubCategory(selectedTicketCategoryId[0]!!)
                      //  RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETSUBALLCATEGORY, "", jsonObject1, onFragmentCommunicator, fragmentManager)
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }
        spinnerticketsubcategoty!!.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                if (i > 0) {
                    selectedTicketSUbCategoryId[0] = ticketsubcategoryId_1[i]
                }
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }
        imgPreview!!.setOnClickListener {
            selectImage()
            /* if (CameraUtils.checkPermissions(getActivity().getApplicationContext())) {
                    captureImage();
                } else {
                    requestCameraPermission(MEDIA_TYPE_IMAGE);
                }*/
        }
        cancel_classic.setOnClickListener {
            spinnerTicketClassification.isEnabled = true
            hidePopup_classic!!.startAnimation(bottomDown)
            hidePopup_classic!!.visibility = View.INVISIBLE
        }
        confirm_classic.setOnClickListener {
            spinnerTicketClassification.isEnabled = true
            val checked = popup_list_classic!!.checkedItemPositions
            val selectedItems = ArrayList<String?>()
            for (i in 0 until checked.size()) {
                // Item position in adapter
                val position1 = checked.keyAt(i)
                // Add sport if it is checked i.e.) == TRUE!
                if (checked.valueAt(i)) selectedItems.add(ad_classic!!.getItem(position1))
            }

            // String[] outputStrArr = new String[selectedItems.size()];
            var mulClassification = ""
            for (i in selectedItems.indices) {
                //   outputStrArr[i] = selectedItems.get(i);
                jsonArray.put(selectedItems[i])
                mulClassification = if (i == selectedItems.size - 1) {
                    mulClassification + selectedItems[i]
                } else {
                    mulClassification + selectedItems[i] + ","
                }
            }
            spinnerTicketClassification.text = mulClassification
            hidePopup_classic!!.startAnimation(bottomDown)
            hidePopup_classic!!.visibility = View.INVISIBLE
        }
        val mLastClickTime = longArrayOf(System.currentTimeMillis())
        btnSubmit.setOnClickListener(View.OnClickListener {
            if (actionId[0] == Constant.select_Action || actionId[0] == "") {
                Toast.makeText(context, "Select Action!", Toast.LENGTH_SHORT).show()
                return@OnClickListener
            }
            /* if(!(actionId[0].equals("RESOLVED"))){
                    if(selectedAssignId[0].equals(Constant.select_Assignedto)||selectedAssignId[0].equals("")){
                        Toast.makeText(context, "Select Assigned To!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    }*/if (actionId[0] == "FORWARDED" || actionId[0] == "REASSIGNED") {
            selectedVendorName[0] = ""
            txt_resolvedDate.text = Constant.select_resolvedDate
            txt_resolvedDate.hint = ""
            txt_close_Date.text = ""
            txt_close_Date.hint = null
            if (selectedAssignId[0] == Constant.select_Assignedto || selectedAssignId[0] == "") {
                Toast.makeText(context, "Select Assigned To!", Toast.LENGTH_SHORT).show()
                return@OnClickListener
            }
        }
            if (actionId[0] == "RESOLVED") {
                selectedAssignId[0] = ""
                selectedVendorName[0] = ""
                txt_close_Date.text = ""
                txt_close_Date.hint = ""
                if (txt_resolvedDate.text.toString() == Constant.select_resolvedDate || txt_resolvedDate.text.toString() == "") {
                    Toast.makeText(context, "Select Resolved Date!", Toast.LENGTH_SHORT).show()
                    return@OnClickListener
                }
            }
            if (actionId[0] == "ESCALATED") {
                selectedAssignId[0] = ""
                txt_resolvedDate.text = Constant.select_resolvedDate
                txt_resolvedDate.hint = ""
                txt_close_Date.text = ""
                txt_close_Date.hint = ""
                if (spinnervendorname!!.selectedItem == Constant.select_vendor_name) {
                    Toast.makeText(context, "Select Vendor Name!", Toast.LENGTH_SHORT).show()
                    selectedVendorName[0] = ""
                    return@OnClickListener
                }
            }
            if (actionId[0] == "CLOSED") {
                selectedAssignId[0] = ""
                selectedVendorName[0] = ""
                txt_resolvedDate.text = Constant.select_resolvedDate
                txt_resolvedDate.hint = ""
                if (txt_close_Date.text.toString() == Constant.select_closeDate || txt_close_Date.text.toString() == "") {
                    Toast.makeText(context, "Select Close Time!", Toast.LENGTH_SHORT).show()
                    return@OnClickListener
                }
                if (spinnertrip.selectedItem == Constant.select_trip) {
                    Toast.makeText(context, "Select Trip Name!", Toast.LENGTH_SHORT).show()
                    return@OnClickListener
                }
            }
            if (!edt_remarks.text.toString().equals("", ignoreCase = true)) {
                //uploadedFile,uploadedFlag,uploadedFilename
                val CLICK_TIME_INTERVAL: Long = 800
        
                // to avoid double click
                val now = System.currentTimeMillis()
                if (now - mLastClickTime[0] < CLICK_TIME_INTERVAL) {
                    return@OnClickListener
                }
                mLastClickTime[0] = now
                if (Constant.sLatitude == 0.0 || Constant.sLongitude == 0.0) {
            
                    locationHandler = LocationHandler(requireContext(), object : LocationHandler.onLocationResponseListener {
                        override fun onResponse(success: Boolean) {
                            if (success) {
                                val location = LocationHandler.location
                                if (location != null) {
                                    Log.v("getLocation ", location.longitude.toString() + "--" + location.latitude)
                                    Constant.sLatitude = location.latitude
                                    Constant.sLongitude = location.longitude
                                }
                        
                                //user task ticket master
                                if (selectedAssignname[0].equals("Select Assigned To", ignoreCase = true)) {
                                    selectedAssignname[0] = null
                                }
                                taskByIdDto!!.approvalStatus = actionId[0].toString()
                                //  taskByIdDto.setAssignToUser(selectedAssignname[0]);
                                taskByIdDto!!.remark = edt_remarks.text.toString()
                                //taskByIdDto.setCaptureImg("");
                                taskByIdDto!!.latitude = Constant.sLatitude
                                taskByIdDto!!.longitude = Constant.sLongitude
                                if (selectedTrip[0] != null && selectedTrip[0] === "ADD TRIPS") {
                                    saveTrip()
                                }
                                try {
                                    val resolution_date = if (Utility.stringTimeTolong(txt_resolvedDate.text.toString()) == 0L) "" else Utility.stringTimeTolong(txt_resolvedDate.text.toString() + "").toString()
                                    val close_Date = if (Utility.stringTimeTolong(txt_close_Date.text.toString()) == 0L) "" else Utility.stringTimeTolong(txt_close_Date.text.toString() + "").toString()
                                    val jsonObject = ApiHandler.updatetTicketHistoryData2(taskByIdDto!!, selectedAssignId[0]!!, "", resolution_date, jsonArray, selectedTicketCategoryId[0], selectedTicketSUbCategoryId[0], edit_resolution!!.text.toString(), selectedTrip[0], selectedVendorName[0], close_Date + "")
                                    val gson = Gson()
                                    val updateTicketTaskRequest = gson.fromJson(jsonObject.toString(), UpdateTicketTaskRequest::class.java)
                                    pendingTicketViewModel.callupdateTicketTask(selectedAssignId[0]!!, updateTicketTaskRequest)
                                    // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPDATE_TICKET_HISTORYDATA, jsonObject, onFragmentCommunicator, fragmentManager)
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            }
                        }
                    })
            
                    locationHandler!!.checkWithLastLocation()
                } else {
                    if (selectedAssignname[0].equals("Select Assigned To", ignoreCase = true)) {
                        selectedAssignname[0] = null
                    }
                    taskByIdDto!!.approvalStatus = actionId[0].toString()
                    //  taskByIdDto.setAssignToUser(selectedAssignname[0]);
                    taskByIdDto!!.remark = edt_remarks.text.toString()
                    //taskByIdDto.setCaptureImg("");
                    taskByIdDto!!.latitude = Constant.sLatitude
                    taskByIdDto!!.longitude = Constant.sLongitude
                    if (selectedTrip[0] != null && selectedTrip[0] === "ADD TRIPS") {
                        saveTrip()
                    }
                    val resolution_date = if (Utility.stringTimeTolong(txt_resolvedDate.text.toString()) == 0L) "" else Utility.stringTimeTolong(txt_resolvedDate.text.toString() + "").toString()
                    val close_Date = if (Utility.stringTimeTolong(txt_close_Date.text.toString()) == 0L) "" else Utility.stringTimeTolong(txt_close_Date.text.toString() + "").toString()
                    val jsonObject = ApiHandler.updatetTicketHistoryData2(taskByIdDto!!, selectedAssignId[0]!!, "", resolution_date, jsonArray, selectedTicketCategoryId[0], selectedTicketSUbCategoryId[0], edit_resolution!!.text.toString(), selectedTrip[0], selectedVendorName[0], close_Date)
                    val gson = Gson()
                    val updateTicketTaskRequest = gson.fromJson(jsonObject.toString(), UpdateTicketTaskRequest::class.java)
                    pendingTicketViewModel.callupdateTicketTask(selectedAssignId[0]!!, updateTicketTaskRequest)
                    //  RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPDATE_TICKET_HISTORYDATA, jsonObject, onFragmentCommunicator, fragmentManager)
                }
            } else {
                edt_remarks.error = "Enter Remarks"
            }
        })
        txt_resolvedDate.setOnClickListener { ////////////////////////////////////////////////////
            hideKeyboard()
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
            val datePickerDialog1 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year + " " + mhh + ":" + mMM + ":" + mss
                txt_resolvedDate.text = entereddob
                txt_resolvedDate.hint = c.timeInMillis.toString() + ""
            }, mYear, mMonth, mDay)
            datePickerDialog1.show()
        }
        txt_close_Date.setOnClickListener { ////////////////////////////////////////////////////
            hideKeyboard()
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
            val datePickerDialog1 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year + " " + mhh + ":" + mMM + ":" + mss
                txt_close_Date.text = entereddob
                txt_close_Date.hint = c.timeInMillis.toString() + ""
            }, mYear, mMonth, mDay)
            datePickerDialog1.show()
        }
        txtCross.setOnClickListener { dialog!!.dismiss() }
        dialog!!.show()
    }

    var locationHandler: LocationHandler? = null
    private fun startLocationActivity(cls: Class<*>?) {
        locationHandler = LocationHandler(requireContext(), object : LocationHandler.onLocationResponseListener {
            override fun onResponse(success: Boolean) {
                if (success) {
                    val location = LocationHandler.location
                    if (location != null) {
                        Log.v("getLocation ", location.longitude.toString() + "--" + location.latitude)
                        Constant.sLatitude = location.latitude
                        Constant.sLongitude = location.longitude
                    }
                }
            }
        })
        locationHandler!!.checkWithLastLocation()
    }

    private fun saveTrip() {
        if (!currentdate) {
            val gson = Gson()
            val updateTripRequest = gson.fromJson(jsonObjecttrips.toString(), UpdateTripRequest::class.java)
            pendingTicketViewModel.callupdateTrip(updateTripRequest)
          //  RestApiJsonCall.instance.postServerJsonResponse(Request.Method.PUT, context, ApiRequestReferralCode.UPDATEATRIP, jsonObjecttrips!!, onFragmentCommunicator, fragmentManager)
        } else {
            val gson = Gson()
            val saveTripRequest = gson.fromJson(jsonObjecttrips.toString(), SaveTripRequest::class.java)
            pendingTicketViewModel.callaveTripFromThirdParty(saveTripRequest)
            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.SAVETRIPFROMTHIRDPARTY, jsonObjecttrips!!, onFragmentCommunicator, fragmentManager)
        }
    }

    private fun selectImage() {
        val items = arrayOf<CharSequence>("Take Photo", "Choose from Library", "Cancel")
        val builder = AlertDialog.Builder(context)
        builder.setTitle("Add Photo!")
        builder.setItems(items) { dialog, item ->
            if (checkPermissions(context)) {
                if (items[item] == "Take Photo") {
                    userChoosenTask = "Take Photo"
                    //  captureImage();
                    startCameraIntentForResult()
                } else if (items[item] == "Choose from Library") {
                    userChoosenTask = "Choose from Library"
                    try {
                        val i = Intent(Intent.ACTION_PICK,
                                MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                        startActivityForResult(i, GALLERY_IMAGE_REQUEST_CODE)
                    } catch (e: Exception) {
                    }
                }
            } else {
                Dexter.withActivity(activity)
                        .withPermissions(Manifest.permission.CAMERA,
                                Manifest.permission.READ_EXTERNAL_STORAGE,
                                Manifest.permission.WRITE_EXTERNAL_STORAGE)
                        .withListener(object : MultiplePermissionsListener {
                            override fun onPermissionsChecked(report: MultiplePermissionsReport) {
                                if (report.areAllPermissionsGranted()) {
                                    if (items[item] == "Take Photo") {
                                        userChoosenTask = "Take Photo"
                                        //captureImage();
                                        startCameraIntentForResult()
                                    } else if (items[item] == "Choose from Library") {
                                        userChoosenTask = "Choose from Library"
                                        try {
                                            val i = Intent(Intent.ACTION_PICK,
                                                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                                            startActivityForResult(i, GALLERY_IMAGE_REQUEST_CODE)
                                        } catch (e: Exception) {
                                        }
                                    } else if (items[item] == "Cancel") {
                                        dialog.dismiss()
                                    }
                                } else if (report.isAnyPermissionPermanentlyDenied) {
                                    showPermissionsAlert()
                                }
                            }
    
                            override fun onPermissionRationaleShouldBeShown(permissions: List<PermissionRequest>, token: PermissionToken) {
                                token.continuePermissionRequest()
                            }
                        })
                        .check()
            }
        }
        builder.show()
    }

    private fun showPermissionsAlert() {
        val builder = androidx.appcompat.app.AlertDialog.Builder(requireActivity())
        builder.setTitle("Permissions required!")
                .setMessage("Camera needs few permissions to work properly. Grant them in settings.")
                .setPositiveButton("GOTO SETTINGS") { dialog, which -> CameraUtils.openSettings(activity) }
                .setNegativeButton("CANCEL") { dialog, which -> }.show()
    }

    /**
     * Capturing Camera Image will launch camera app requested image capture
     */
    private fun captureImage1() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        val file = getOutputMediaFile(MEDIA_TYPE_IMAGE)
        if (file != null) {
            imageStoragePath = file.absolutePath
        }
    }

    private fun startCameraIntentForResult() {
        // Clean up last time's image
        imageUri = null
        val takePictureIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (takePictureIntent.resolveActivity(requireContext().packageManager) != null) {
            val values = ContentValues()
            values.put(MediaStore.Images.Media.TITLE, "New Picture")
            values.put(MediaStore.Images.Media.DESCRIPTION, "From Camera")
            imageUri = requireContext().contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
            if (imageUri != null) {
                imageStoragePath = imageUri!!.path
            }
            takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri)
            takePictureIntent.putExtra("android.intent.extras.CAMERA_FACING", 1)
            startActivityForResult(takePictureIntent, CAMERA_CAPTURE_IMAGE_REQUEST_CODE)
        }
    }

    private fun captureImage() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        val file = getOutputMediaFile(MEDIA_TYPE_IMAGE)
        if (file != null) {
            imageStoragePath = file.absolutePath
        }
        val fileUri = getOutputMediaFileUri(requireActivity().applicationContext, file)
        intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri)
        Log.i("captureImage method ", "captureImage method: " + Thread.currentThread().id + "")
        // start the image capture Intent
        startActivityForResult(intent, CAMERA_CAPTURE_IMAGE_REQUEST_CODE)
    }

    /**
     * Display image from gallery
     */
    private var imageUri: Uri? = null
    private val newFile: File? = null
    var isLandScape = false
    private fun tryReloadAndDetectInImage() {
        try {
            if (imageUri == null) {
                return
            }
            val oldfile = File(BitmapUtilsCitizenN.getPathFromURI(context, imageUri))
            val imageBitmap: Bitmap
            imageBitmap = if (Build.VERSION.SDK_INT < 29) {
                MediaStore.Images.Media.getBitmap(requireActivity().contentResolver, imageUri)
            } else {
                val source = ImageDecoder.createSource(requireActivity().contentResolver, imageUri!!)
                ImageDecoder.decodeBitmap(source)
            }

            // Get the dimensions of the View
            val targetWidth = if (isLandScape) 640 else 480
            val maxHeight = if (isLandScape) 480 else 640
            /*Pair<Integer, Integer> targetedSize = new Pair<>(targetWidth,targetHeight);

            int targetWidth = targetedSize.first;
            int maxHeight = targetedSize.second;
*/
            // Determine how much to scale down the image
            val scaleFactor = Math.max(
                    imageBitmap.width.toFloat() / targetWidth.toFloat(),
                    imageBitmap.height.toFloat() / maxHeight.toFloat())
            val resizedBitmap = Bitmap.createScaledBitmap(
                    imageBitmap,
                    (imageBitmap.width / scaleFactor).toInt(),
                    (imageBitmap.height / scaleFactor).toInt(),
                    true)
            pendingTicketViewModel.callFileUploadAPI(oldfile)
           // UploadImageVolleyRequest.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPLOAD_IMAGE, resizedBitmap, onFragmentCommunicator, fragmentManager)
            imgPreview!!.setImageBitmap(null)
            imgPreview!!.setImageBitmap(resizedBitmap)
        } catch (e: IOException) {
            Log.e("ERROR", "Error retrieving saved image")
        }
    }

    var rotatedBitmap: Bitmap? = null
    private fun previewCapturedImage() {
        imgPreview!!.visibility = View.VISIBLE
        Thread {
            var ei: ExifInterface? = null
            Log.i("captureImage method ", "previewCapturedImage method: " + Thread.currentThread().id + "")
            try {
                ei = ExifInterface(imageStoragePath.toString())
                //imgPreview.setVisibility(View.VISIBLE);
                val bitmap = optimizeBitmap(BITMAP_SAMPLE_SIZE, imageStoragePath)
                val orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION,
                        ExifInterface.ORIENTATION_UNDEFINED)
                rotatedBitmap = when (orientation) {
                    ExifInterface.ORIENTATION_ROTATE_90 -> rotateImage(bitmap, 90f)
                    ExifInterface.ORIENTATION_ROTATE_180 -> rotateImage(bitmap, 180f)
                    ExifInterface.ORIENTATION_ROTATE_270 -> rotateImage(bitmap, 270f)
                    ExifInterface.ORIENTATION_NORMAL -> bitmap
                    else -> bitmap
                }
                // byte[] byteArray1 = new byte[0];
                val stream = ByteArrayOutputStream()
                rotatedBitmap!!.compress(Bitmap.CompressFormat.JPEG, 100, stream)
                val file =File(imageStoragePath.toString())
                pendingTicketViewModel.callFileUploadAPI(file)
               // UploadImageVolleyRequest.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPLOAD_IMAGE, rotatedBitmap!!, onFragmentCommunicator, fragmentManager)

                /* byte[] byteArray = stream.toByteArray();
                    try {
                        uploadedFile = Base64.encodeToString(byteArray, Base64.DEFAULT);
                        if (uploadedFile != "" && uploadedFile != null) {
                            uploadedFlag = true;
                            uploadedFilename = Utility.getUniqueTag() + ".jpg";
                        }
                    }
                    catch (Exception e) {
                        e.printStackTrace();
                    }*/
            } catch (e: NullPointerException) {
                e.printStackTrace()
            } catch (e: IOException) {
                e.printStackTrace()
            } catch (e: RuntimeException) {
                e.printStackTrace()
            } catch (e: Exception) {
                e.printStackTrace()
            }
            handler!!.post {
                imgPreview!!.setImageBitmap(rotatedBitmap)
                rotatedBitmap = null

                /* if (userChoosenTask.equalsIgnoreCase("Choose from Library")) {
                                    uploadedFilename = Utility.getUniqueTag() + ".jpg";
                                } else {
                                    uploadedFilename = Utility.getImgFname(imageStoragePath, "unknow_file.jpg");
                                }*/
                //imgPreview.setImageResource(R.drawable.nok);
            }
        }.start()
    }

    /**
     * Displaying video in VideoView
     */
    private fun previewVideo() {
        try {
            // hide image preview
            //  txtDescription.setVisibility(View.GONE);
            //   imgPreview.setVisibility(View.GONE);

            //   videoPreview.setVisibility(View.VISIBLE);
            //  videoPreview.setVideoPath(imageStoragePath);
            // start playing
            //   videoPreview.start();
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /**
     * Launching camera app to record video
     */
    private fun captureVideo() {
        val intent = Intent(MediaStore.ACTION_VIDEO_CAPTURE)
        val file = getOutputMediaFile(MEDIA_TYPE_VIDEO)
        if (file != null) {
            imageStoragePath = file.absolutePath
        }
        val fileUri = getOutputMediaFileUri(requireActivity().applicationContext, file)

        // set video quality
        intent.putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 1)
        intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri) // set the image file

        // start the video capture Intent
        startActivityForResult(intent, CAMERA_CAPTURE_VIDEO_REQUEST_CODE)
    }

    /**
     * Activity result method will be called after closing the camera
     */
    var uploadedFile = ""
    var uploadedFilename = ""
    var uploadedFlag = false
    var jsonObjecttrips: JSONObject? = null
    var currentdate = false
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        // if the result is capturing Image
        if (requestCode == CAMERA_CAPTURE_IMAGE_REQUEST_CODE) {
            if (resultCode == Activity.RESULT_OK) {
                // Refreshing the gallery
                tryReloadAndDetectInImage()
                //previewCapturedImage();
            } else if (resultCode == Activity.RESULT_CANCELED) {
                // user cancelled Image capture
                Toast.makeText(requireActivity().applicationContext,
                        "User cancelled image capture", Toast.LENGTH_SHORT)
                        .show()
            } else {
                // failed to capture image
                Toast.makeText(requireActivity().applicationContext,
                        "Sorry! Failed to capture image", Toast.LENGTH_SHORT)
                        .show()
            }
        } else if (requestCode == GALLERY_IMAGE_REQUEST_CODE && resultCode == Activity.RESULT_OK && null != data) {
            try {
                val selectedImage = data.data
                val filePathColumn = arrayOf(MediaStore.MediaColumns.DATA)
                val cursor = requireContext().contentResolver.query(selectedImage!!, filePathColumn, null, null, null)
                cursor!!.moveToFirst()
                val columnIndex = cursor.getColumnIndex(filePathColumn[0])
                val picturePath = cursor.getString(columnIndex)
                cursor.close()
                imageStoragePath = picturePath
                previewCapturedImage()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        } else if (requestCode == CAMERA_CAPTURE_VIDEO_REQUEST_CODE) {
            if (resultCode == Activity.RESULT_OK) {
                // Refreshing the gallery
                refreshGallery(requireActivity().applicationContext, imageStoragePath!!)
                // video successfully recorded
                // preview the recorded video
                previewVideo()
            } else if (resultCode == Activity.RESULT_CANCELED) {
                // user cancelled recording
                Toast.makeText(requireActivity().applicationContext,
                        "User cancelled video recording", Toast.LENGTH_SHORT)
                        .show()
            } else {
                // failed to record video
                Toast.makeText(requireActivity().applicationContext,
                        "Sorry! Failed to record video", Toast.LENGTH_SHORT)
                        .show()
            }
        } else if (requestCode == CameraUtils.VEHICLE_PAGE_REQUEST_CODE) {
            //if (resultCode == RESULT_OK) {
            if (data != null) {
                if (data.hasExtra("CURRENTDATE")) {
                    selectedTrip[0] = "ADD TRIPS"
                    currentdate = data.getBooleanExtra("CURRENTDATE", false)
                    if (!currentdate) {
                        val IDs = data.getIntegerArrayListExtra("IDs")
                        val TICKETS = data.getStringArrayListExtra("TICKETS")
                        val ticketId = data.getIntExtra("TICKETNID", 0)
                        val list = JSONArray(IDs)
                        val tickets = JSONArray(TICKETS)
                        jsonObjecttrips = JSONObject()
                        try {
                            jsonObjecttrips!!.put("idList", list)
                            jsonObjecttrips!!.put("ticketNo", tickets)
                            jsonObjecttrips!!.put("ticketId", ticketId)
                            Toast.makeText(context, "Trips Updated", Toast.LENGTH_SHORT).show()
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                    } else {
                        val records = data.getSerializableExtra("IDs") as ArrayList<SeachRecord>
                        val VEHICLENO = data.getStringExtra("VEHICLENO")
                        jsonObjecttrips = JSONObject()
                        try {
                            val gson = Gson()
                            val userListType = object : TypeToken<ArrayList<SeachRecord?>?>() {}.type
                            val jsonArray = gson.toJson(records, userListType)
                            val jsonArray1 = JSONArray(jsonArray)
                            jsonObjecttrips!!.put("records", jsonArray1)
                            jsonObjecttrips!!.put("vehicleNo", VEHICLENO)
                            Toast.makeText(context, "Trips Added", Toast.LENGTH_SHORT).show()
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                    }
                }

                /* String message="";
                Intent intent=new Intent();
                intent.putExtra("IDs",selectedIdkArr);
                intent.putExtra("TICKETS",ticketArr);
                intent.putExtra("TICKETNID",ticketId);
                intent.putExtra("CURRENTDATE",false);
                setResult(CameraUtils.VEHICLE_PAGE_REQUEST_CODE,intent);
                finish();//finishing activity*/
            }
        }
    }

    /**
     * This interface must be implemented by activities that contain this
     * fragment to allow an interaction in this fragment to be communicated
     * to the activity and potentially other fragments contained in that
     * activity.
     *
     *
     * See the Android Training lesson [Communicating with Other Fragments](http://developer.android.com/training/basics/fragments/communicating.html) for more information.
     */
    interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        fun onFragmentInteraction(uri: Uri?)
    }

    companion object {
        // TODO: Rename parameter arguments, choose names that match
        // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"
        private var imageStoragePath: String? = null

        // TODO: Rename and change types and number of parameters
        fun newInstance(param1: String?, param2: String?): TicketPendingFragment {
            val fragment = TicketPendingFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}