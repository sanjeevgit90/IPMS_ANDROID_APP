package com.aurionpro.gsg_ipms.ui.prs_task.ui

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.os.Handler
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
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.android.volley.Request
import com.aurionpro.gsg_ipms.AttachmentActivity
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.PRSTaskAdapter
import com.aurionpro.gsg_ipms.adapter1.PRSWorkFlowListAdapter
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.database.DatabaseHelper
import com.aurionpro.gsg_ipms.databinding.FragmentPrsTaskBinding
import com.aurionpro.gsg_ipms.databinding.FragmentPsrMasterBinding
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.interfaces.SortAlertEventInterface1
import com.aurionpro.gsg_ipms.model.product.CategoryDto
import com.aurionpro.gsg_ipms.model.prs.*
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.ticket.ViewTicketByIdDto
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.model.viewpo.WorkFlowHistoryDto
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.RestApiJsonArrayCall
import com.aurionpro.gsg_ipms.network.RestApiJsonCall
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.prs_master.data.request.PRSRequest
import com.aurionpro.gsg_ipms.ui.prs_master.repository.AddPRSMasterRepository
import com.aurionpro.gsg_ipms.ui.prs_master.viewmodel.PRSMasterViewModel
import com.aurionpro.gsg_ipms.ui.prs_task.data.request.PRSTaskRequest

import com.aurionpro.gsg_ipms.ui.prs_task.repository.AddPRSTaskRepository
import com.aurionpro.gsg_ipms.ui.prs_task.viewmodel.PRSTaskViewModel
import com.aurionpro.gsg_ipms.ui.prs_task.viewmodel.ViewModelProviderFactory
import com.aurionpro.gsg_ipms.utility.*
import com.aurionpro.gsg_ipms.utility.Utility.addSortToFilter
import com.aurionpro.gsg_ipms.utility.Utility.dialogPRSWorkFlowHistoryList
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

class PRSTaskFragment : Fragment(), View.OnClickListener, ExtendedCategoryItemClickListener /*CategoryItemClickListener*/ {
    // TODO: Rename and change types of parameters
    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var txt_status: TextView? = null
    private var txt_clear: TextView? = null
    private var btnCancel: TextView? = null
    private var txtsort: TextView? = null
    private var edt_search_remark: EditText? = null
    private var edt_search_prs_no: EditText? = null
    private var   /*isticketType,*/ /*isaccountname,*/isStatus /*isPriority, isTicketOwner*/ = false
    private var listView: ListView? = null
    private var hidePopup: LinearLayout? = null
    private var layout_filters: LinearLayout? = null
    private var layout_list: LinearLayout? = null
    private var layout_nodata_found: LinearLayout? = null
    private var btnApply: Button? = null
    private var btnShowHistory: Button? = null
    private var context: MainActivity? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var recycleviewsearch: RecyclerView? = null
    private var mAdapter: PRSTaskAdapter? = null

    // private TicketHistoryAdapter mAdapter1;
    private var prsTaskResultDtos: MutableList<PRSTaskResultDto>? = null

    /*  private List<PRSTaskResultDto> prsTaskResultDtos1;*/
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
    private var scrolloutItem //
            = 0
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
    private val prsViewDto: PRSViewDto? = null
    private val prsViewResultDtos: List<PRSViewResultDto>? = null
    private var radioButton: RadioButton? = null
    private val workFlowHistoryResultDtos: List<PRSWorkFlowHistoryResultDto>? = null
    private var mSwipeRefreshLayout: SwipeRefreshLayout? = null
    private var stop_touch: View? = null
    private var layout_sizeCount: RelativeLayout? = null
    private var sort_linear: RelativeLayout? = null
    var sortArr1 = arrayOf<String>()
    private var selectedRadio = ""
    private var sortBy = ""
    private lateinit var prsTaskviewModel:PRSTaskViewModel
	private lateinit var binding : FragmentPrsTaskBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPrsTaskBinding.inflate(inflater, container, false)
        return binding.root
    }

    /*override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        context = activity as? MainActivity
        database = DatabaseHelper.getInstance(context)
        context?.supportActionBar?.title = Constant.TITLE_PRS_TASK_MASTER
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        initView(view)
    }*/
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView(view)
        val addPRSTaskRepository = AddPRSTaskRepository(requireActivity())
        val viewmodelproviderfactory = ViewModelProviderFactory(requireActivity(),addPRSTaskRepository)
        prsTaskviewModel = ViewModelProvider(this,viewmodelproviderfactory).get(PRSTaskViewModel::class.java)
    
        requiredApiResponse
        prsTaskviewModel.common.observe(viewLifecycleOwner, androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                
                    if (response.data?.api == ApiRequestReferralCode.GETPRSVIEW) {
                        val poobj = response.data?.prsViewResultDto
                        if (poobj != null) {
                            if (poobj != null) {
                                try {
                                     prsbyidList =poobj// gson.fromJson(jsonArray.toString(), userListType)
                                
                                    //
                                    //  prsViewResultDtos = prsViewDto.getSearchResults();
                                    //if (prsbyidList.size > 0) {
                                    dialogTicketView()
                                    // }
                                    /* } else {
			
											}*/
                                } catch (e: JsonIOException) {
                                    hideOverlay(fragmentManager)
                                }
                            }
                        }
                        // Log.d("TAG", "onViewCreated: Response $list")
                    }
                    else if (response.data?.api == ApiRequestReferralCode.GETPRSHISTORYBYID) {
                        val poobj = response.data?.prsWorkFlowHistoryResultDto
                        if (poobj != null) {
                            if (poobj != null) {
                                try {
                                   
                                   // val gson = Gson()
                                   // val userListType = object : TypeToken<ArrayList<PRSWorkFlowHistoryResultDto?>?>() {}.type
                                  WorkFlowHistoryList = poobj//gson.fromJson(jsonArray.toString(), userListType)
                                    
                                    if (isWorkflowShowInsideActionDialon) {
                                        if (WorkFlowHistoryList.size > 0) {
                                            val listAdapter = PRSWorkFlowListAdapter(requireContext(), WorkFlowHistoryList!!)
                                            @SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
                                            recycleviewsearch1!!.layoutManager = manager
                                            recycleviewsearch1!!.adapter = listAdapter
                                        } else {
                                            recycleviewsearch1!!.visibility = View.GONE
                                            txt_nodata!!.text = "No PRS History Found!"
                                        }
                                    } else {
                                        dialogPRSWorkFlowHistoryList(requireContext(), WorkFlowHistoryList)
                                    }
        
                                    /* } else {
			
									}*/
                                } catch (e: JsonIOException) {
                                    hideOverlay(fragmentManager)
                                }
                            }
                        }
                        // Log.d("TAG", "onViewCreated: Response $list")
                    }
                    else if (response.data?.api == ApiRequestReferralCode.GETALLPRSTASK) {
                        val poobj = response.data?.prsTaskdto
                        if (poobj != null) {
                           
                                try {
                                    try {
                                      //  val gson = Gson()
                                      //  prsTaskDto = gson.fromJson(jobject.toString(), PRSTaskDto::class.java)
                                        // prsTaskDto = gson.fromJson(String.valueOf(jsonObject), PRSTaskDto.class);
                                        searchCount = poobj.totalElements
                                        Total_page = if (searchCount % Constant.PAGE_SIZE != 0) {
                                            searchCount / Constant.PAGE_SIZE + 1
                                        } else {
                                            searchCount / Constant.PAGE_SIZE
                                        }
                                        txtsearchresult_size!!.text = Constant.total_count + searchCount
                                        prsTaskList = poobj.content
                                    } catch (e: Exception) {
                                        e.printStackTrace()
                                        searchCount = 0
                                    }
        
                                    if (prsTaskList.size > 0) {
                                        prsTaskResultDtos!!.addAll(prsTaskList)
                                        sort(selectedRadio, sortBy)
                                        mAdapter!!.notifyDataSetChanged()
                                        onItemsLoadComplete()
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
                        }
                        // Log.d("TAG", "onViewCreated: Response $list")
                    }
                    else if (response.data?.api == ApiRequestReferralCode.GETPRSTASKBYID) {
                        val poobj = response.data?.prsTaskByIdDto
                        if (poobj != null) {
                            prsTaskByIdList =poobj// gson.fromJson(jsonArray.toString(), userListType)
                        }
                    }
                    else if (response.data?.api == ApiRequestReferralCode.UPDATEPRSTASK) {
	                    val poobj = response.data?.jsonElement
	                    if (poobj != null) {
		                    dialog!!.dismiss()
		                    dialogAR!!.dismiss()
		                    hideOverlay(context?.supportFragmentManager)
		                    try {
			
			                    //if (jsonArray!!.length() > 0) {
				                    try {
					                    if (radioButton!!.text.toString().equals("APPROVED", ignoreCase = true)) {
						                    showToastOverlay(context?.supportFragmentManager, "PRS is approved successfully.", R.mipmap.completed)
					                    } else {
						                    showToastOverlay(context?.supportFragmentManager, "PRS is Rejected successfully.", R.mipmap.completed)
					                    }
					                    list
					
					                    val prsNo = edt_search_prs_no!!.text.toString()
					                    val remark = edt_search_remark!!.text.toString()
					                    val status = txt_status!!.text.toString()
					                    val jsonObject11 = ApiHandler.getprsTaskInput(PageNo, Constant.PAGE_SIZE, "", prsNo, status, remark)
					                    val gson = Gson()
					                    val prsTaskRequst = gson.fromJson(jsonObject11.toString(), PRSTaskRequest::class.java)
					                    prsTaskviewModel.callPRSTaskAPI(PageNo,Constant.PAGE_SIZE,prsTaskRequst)
					                    //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLPRSTASK, jsonObject11, this, fragmentManager)
					                    layout_filters!!.visibility = View.GONE
					                    layout_list!!.visibility = View.VISIBLE
					                    layout_sizeCount!!.visibility = View.VISIBLE
					
					
				                    } catch (e: Exception) {
					                    e.printStackTrace()
				                    }
			                    /*} else {
			                    }*/
			                    hideOverlay(context?.supportFragmentManager)
		                    } catch (e: JsonIOException) {
		                    }
	                    }
                    }
                    else if(response.data?.api ==ApiRequestReferralCode.GETALLPRS_HISTORYTASK){
                        val poobj = response.data?.prsTaskdto
                        if (poobj != null) {
                            try {
                                try {
                                    val gson = Gson()
                                   // prsTaskDto = gson.fromJson(jobject.toString(), PRSTaskDto::class.java)
                                    searchCount = poobj.totalElements
                                    Total_page = if (searchCount % Constant.PAGE_SIZE != 0) {
                                        searchCount / Constant.PAGE_SIZE + 1
                                    } else {
                                        searchCount / Constant.PAGE_SIZE
                                    }
                                    txtsearchresult_size!!.text = Constant.total_count + searchCount
                                    prsHistoryList = poobj.content
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                    searchCount = 0
                                }
                                if (prsHistoryList.size > 0) {
                                    prsTaskResultDtos!!.addAll(prsHistoryList)
                                    sort(selectedRadio, sortBy)
                                    mAdapter!!.notifyDataSetChanged()
                                    onItemsLoadComplete()
                                } else {
                                    layout_filters!!.visibility = View.GONE
                                    layout_list!!.visibility = View.GONE
                                    layout_sizeCount!!.visibility = View.VISIBLE
                                    recycleviewsearch!!.isEnabled = false
                                    layout_nodata_found!!.visibility = View.VISIBLE
                                }
        
                            } catch (e: JsonIOException) {
                                e.printStackTrace()
                                hideOverlay(fragmentManager)
                            }
                        }
                    }
	                
                    
                }
                is Resource1.Error -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    ErrorResponseCommonFile(requireActivity(),response.errorData,response.message,requireActivity().supportFragmentManager)
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(requireActivity().supportFragmentManager)
                }
            }
        })
    }
    var mCurFilter = ""
    @SuppressLint("WrongConstant")
    private fun initView(view: View?) {
        mSwipeRefreshLayout = view?.findViewById<View>(R.id.swipeRefreshLayout) as SwipeRefreshLayout
        progress = view?.findViewById<View>(R.id.progress) as ProgressBar
        recycleviewsearch = view?.findViewById<View>(R.id.recycleviewsearch) as RecyclerView
        edt_search_prs_no = view?.findViewById<View>(R.id.edt_search_prs_no) as EditText
        // txt_ticket_type = (TextView) view?.findViewById(R.id.txt_ticket_type);
        txt_status = view?.findViewById<View>(R.id.txt_status) as TextView
        //  txt_priority = (TextView) view?.findViewById(R.id.txt_priority);
        // txt_ticket_owner = (TextView) view?.findViewById(R.id.txt_ticket_owner);
        edt_search_remark = view?.findViewById<View>(R.id.edt_search_remark) as EditText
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
        layout_list = view?.findViewById<View>(R.id.layout_list) as LinearLayout
        stop_touch = view?.findViewById(R.id.stop_touch) as View
        layout_sizeCount = view?.findViewById<View>(R.id.layout_sizeCount) as RelativeLayout
        stop_touch = view?.findViewById(R.id.stop_touch) as View
        stop_touch!!.setOnClickListener(this)
        sort_linear = view?.findViewById<View>(R.id.sortLinear) as RelativeLayout
        sortArr1 = arrayOf(getString(R.string.sortby_prsNo), getString(R.string.sortby_po_number),
                getString(R.string.sortby_IssueChequeTo), getString(R.string.sortby_Invoice_No),
                getString(R.string.sortby_aproval_status))
        selectedRadio = sortArr1[0]
        sortBy = Constant.ASC
        stop_touch!!.setOnClickListener(this)

        //txt_asset_name.setOnClickListener(this);
        // txt_ticket_type.setOnClickListener(this);
        txt_status!!.setOnClickListener(this)
        // txt_priority.setOnClickListener(this);
        //  txt_ticket_owner.setOnClickListener(this);
        txt_clear!!.setOnClickListener(this)
        btnCancel!!.setOnClickListener(this)
        btnApply!!.setOnClickListener(this)
        btnShowHistory!!.setOnClickListener(this)
        txtfilter!!.setOnClickListener(this)
        cancel!!.setOnClickListener(this)
        confirm!!.setOnClickListener(this)
        txtsort!!.setOnClickListener(this)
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
            selectedListItem = salutationList[position]
            setEnabled()
            if (isStatus) {
                txt_status!!.text = selectedListItem
            }
            hidePopup!!.startAnimation(bottomDown)
            hidePopup!!.visibility = View.INVISIBLE
        }
        mSwipeRefreshLayout!!.setOnRefreshListener { // Refresh items
            refreshItems()
        }
       // requiredApiResponse
    }

    private fun refreshItems() {
        mSwipeRefreshLayout!!.isRefreshing = true
        mSwipeRefreshLayout!!.isEnabled = false
        val prsNo = edt_search_prs_no!!.text.toString()
        val remark = edt_search_remark!!.text.toString()
        val status = txt_status!!.text.toString()
        if (isHistoryEvent) {
            prsTaskResultDtos = ArrayList()
            val jsonObject1 = ApiHandler.getprsTaskInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, prsNo, status, remark)
            val gson = Gson()
            val prsTaskRequst = gson.fromJson(jsonObject1.toString(), PRSTaskRequest::class.java)
            prsTaskviewModel.callAllprsHistoryTasks(PageNo, Constant.PAGE_SIZE,prsTaskRequst)
           // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLPRS_HISTORYTASK, jsonObject1, onFragmentCommunicator, fragmentManager)
            mAdapter!!.notifyDataSetChanged()
        } else {
            prsTaskResultDtos = ArrayList()
            val jsonObject = ApiHandler.getprsTaskInput(PageNo, Constant.PAGE_SIZE, "", prsNo, status, remark)
            val gson = Gson()
            val prsTaskRequst = gson.fromJson(jsonObject.toString(), PRSTaskRequest::class.java)
            prsTaskviewModel.callPRSTaskAPI(PageNo,Constant.PAGE_SIZE,prsTaskRequst)
            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLPRSTASK, jsonObject, onFragmentCommunicator, fragmentManager)
            mAdapter!!.notifyDataSetChanged()
        }
    }

    fun onItemsLoadComplete() {
        try {
            mSwipeRefreshLayout!!.isEnabled = true
            mSwipeRefreshLayout!!.isRefreshing = false
        } catch (e: Exception) {
        }
    }

    private val list: Unit
        private get() {
            prsTaskResultDtos = ArrayList()
            mAdapter = PRSTaskAdapter(requireActivity(), prsTaskResultDtos!!, this, "PRSTask")
            recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }
    private val listHistory: Unit
        private get() {
            prsTaskResultDtos = ArrayList()
            mAdapter = PRSTaskAdapter(requireActivity(), prsTaskResultDtos!!, this, "PRSHistory")
            recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }
    private val requiredApiResponse: Unit
        private get() {
            val jsonObject = ApiHandler.getprsTaskInput(PageNo, Constant.PAGE_SIZE, "", "", "", "")
            val gson = Gson()
            val prsTaskRequst = gson.fromJson(jsonObject.toString(), PRSTaskRequest::class.java)
            prsTaskviewModel.callPRSTaskAPI(PageNo,Constant.PAGE_SIZE,prsTaskRequst)
            
            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLPRSTASK, jsonObject, onFragmentCommunicator, fragmentManager)
        }

    private fun fetchdeta() {
        progress!!.visibility = View.VISIBLE
        Handler().postDelayed({
            val prsNo = edt_search_prs_no!!.text.toString()
            val remark = edt_search_remark!!.text.toString()
            // String accountName = txt_asset_name.getHint() + "";
            // String ticketType = txt_ticket_type.getText().toString();
            val status = txt_status!!.text.toString()
            // String priority = txt_priority.getText().toString();
            //String ticketowner = txt_ticket_owner.getHint() + "";
            // String ticketowner = txt_ticket_owner.getText().toString();
            if (isHistoryEvent) {
                val jsonObject1 = ApiHandler.getprsTaskInput(PageNo, Constant.PAGE_SIZE,  /*consumerProfile.getId()*/"", prsNo, status, remark)
                val gson = Gson()
                val prsTaskRequst = gson.fromJson(jsonObject1.toString(), PRSTaskRequest::class.java)
                prsTaskviewModel.callAllprsHistoryTasks(PageNo, Constant.PAGE_SIZE,prsTaskRequst)
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLPRS_HISTORYTASK, jsonObject1, onFragmentCommunicator, fragmentManager)
                mAdapter!!.notifyDataSetChanged()
            } else {
                val jsonObject = ApiHandler.getprsTaskInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, prsNo, status, remark)
                val gson = Gson()
                val prsTaskRequst = gson.fromJson(jsonObject.toString(), PRSTaskRequest::class.java)
                prsTaskviewModel.callPRSTaskAPI(PageNo,Constant.PAGE_SIZE,prsTaskRequst)
                
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLPRSTASK, jsonObject, onFragmentCommunicator, fragmentManager)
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

    private fun sortPRSNo(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(prsTaskResultDtos) { lhs, rhs -> lhs.prsNo.compareTo(rhs.prsNo) }
            } else {
                Collections.sort(prsTaskResultDtos) { lhs, rhs -> rhs.prsNo.compareTo(lhs.prsNo) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    /* private void sortPrsApprovalStatus(String sorting) {
        Collections.sort(prsTaskResultDtos, new Comparator<PRSTaskResultDto>() {
            @Override
            public int compare(PRSTaskResultDto lhs, PRSTaskResultDto rhs) {
                if (lhs.getPrsApprovalStatus() == null) {
                    return (rhs.getPrsApprovalStatus() == null) ? 0 : -1;
                }
                if (rhs.getPrsApprovalStatus() == null) {
                    return 1;
                }
                return lhs.getPrsApprovalStatus().compareTo(rhs.getPrsApprovalStatus());
            }
        });
        mAdapter.notifyDataSetChanged();

    }*/
    private fun sortApprovalLevel(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(prsTaskResultDtos, Comparator { lhs, rhs ->
                    if (lhs.approvalStatus == null) {
                        return@Comparator if (rhs.approvalStatus == null) 0 else -1
                    }
                    if (rhs.approvalStatus == null) {
                        1
                    } else lhs.approvalStatus.compareTo(rhs.approvalStatus)
                })
            } else {
                Collections.sort(prsTaskResultDtos, Comparator { lhs, rhs ->
                    if (rhs.approvalStatus == null) {
                        return@Comparator if (lhs.approvalStatus == null) 0 else -1
                    }
                    if (lhs.approvalStatus == null) {
                        1
                    } else rhs.approvalStatus.compareTo(lhs.approvalStatus)
                })
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    /* private void sortStatus(String sorting) {
        Collections.sort(prsTaskResultDtos, new Comparator<PRSTaskResultDto>() {
            @Override
            public int compare(PRSTaskResultDto lhs, PRSTaskResultDto rhs) {
                if (lhs.getTaskStatus() == null) {
                    return (rhs.getTaskStatus() == null) ? 0 : -1;
                }
                if (rhs.getTaskStatus() == null) {
                    return 1;
                }
                return lhs.getTaskStatus().compareTo(rhs.getTaskStatus());
            }
        });
        mAdapter.notifyDataSetChanged();

    }*/
    private fun setTitle(title: String) {
        context?.supportActionBar!!.title = title
    }

    override fun onClick(view: View) {
        val prsNo = edt_search_prs_no!!.text.toString()
        val remark = edt_search_remark!!.text.toString()
        val status = txt_status!!.text.toString()
        when (view.id) {
            R.id.txt_status -> {
                setDisabled()
                //isticketType = false;
                //  isaccountname = false;
                isStatus = true
                //  isPriority = false;
                //  isTicketOwner = false;
                popup_header!!.text = Constant.select_status
                salutationList = ArrayList()
                salutationList.add(Constant.select_status)
                salutationList.add("PENDING")
                salutationList.add("APPROVED")
                salutationList.add("REJECTED")
                setPopupListAdapter(salutationList)
            }
            R.id.txtsort -> {
                sortBy = if (sortBy.equals(Constant.ASC, ignoreCase = true)) Constant.DESC else Constant.ASC
                sort(selectedRadio, sortBy)
            }
            R.id.btnShowHistory -> {
                prsTaskResultDtos = null
                prsTaskResultDtos = ArrayList()
                PageNo = 1
                Total_page = 1
                isHistoryEvent = true
                listHistory
                closeFilter()
                layout_filters!!.visibility = View.GONE
                layout_list!!.visibility = View.VISIBLE
                layout_sizeCount!!.visibility = View.VISIBLE
                recycleviewsearch!!.isEnabled = true
                layout_nodata_found!!.visibility = View.GONE
                val jsonObject1 = ApiHandler.getprsTaskInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, prsNo, status, remark)
                val gson = Gson()
                val prsTaskRequst = gson.fromJson(jsonObject1.toString(), PRSTaskRequest::class.java)
                prsTaskviewModel.callAllprsHistoryTasks(PageNo, Constant.PAGE_SIZE,prsTaskRequst)
               // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLPRS_HISTORYTASK, jsonObject1, onFragmentCommunicator, fragmentManager)
            }
            R.id.btnApply -> {
                prsTaskResultDtos = null
                prsTaskResultDtos = ArrayList()
                PageNo = 1
                Total_page = 1
                isHistoryEvent = false
                list
                closeFilter()
                val jsonObject11 = ApiHandler.getprsTaskInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, prsNo, status, remark)
                //API need to change post
                val gson = Gson()
                val prsTaskRequst = gson.fromJson(jsonObject11.toString(), PRSTaskRequest::class.java)
                prsTaskviewModel.callPRSTaskAPI(PageNo,Constant.PAGE_SIZE,prsTaskRequst)
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLPRSTASK, jsonObject11, onFragmentCommunicator, fragmentManager)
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
                    /* if (isticketType) {
                        txt_ticket_type.setText(selectedListItem);

                    }*/
                    /*else if (isaccountname) {

                        txt_asset_name.setText(selectedListItem1.getShowText().toString());
                        txt_asset_name.setHint(selectedListItem1.getPassText());

                    } else*/
                    if (isStatus) {
                        txt_status!!.text = selectedListItem
                    } /* else if (isPriority) {
                        txt_priority.setText(selectedListItem);
                    } else if (isTicketOwner) {
                        txt_ticket_owner.setText(selectedListItem1.getShowText().toString());
                        txt_ticket_owner.setHint(selectedListItem1.getPassText());
                    }*/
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
                edt_search_prs_no!!.setText("")
                edt_search_remark!!.setText("")
                txt_status!!.text = Constant.select_status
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
        if (radio == getString(R.string.sortby_prsNo)) {
            sortPRSNo(sortingBy)
        } else if (radio == getString(R.string.sortby_ApprovalLevel)) {
            sortApprovalLevel(sortingBy)
        } else if (radio == getString(R.string.sortby_aproval_status)) {
            sortByApprovalStatus(sortingBy)
        }
        selectedRadio = radio
        sortBy = sortingBy
        txtsort!!.text = sortBy
    }

    private fun sortByApprovalStatus(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(prsTaskResultDtos) { lhs, rhs -> rhs.approvalStatus.compareTo(lhs.approvalStatus) }
        } else {
            Collections.sort(prsTaskResultDtos) { lhs, rhs -> lhs.approvalStatus.compareTo(rhs.approvalStatus) }
        }
        mAdapter!!.notifyDataSetChanged()
    }

    //ProjectnameParentDto projectnameParentDto;
    lateinit var prsTaskDto: PRSTaskDto
    var prsTaskList: List<PRSTaskResultDto> = ArrayList()
    var prsHistoryList: List<PRSTaskResultDto> = ArrayList()
    lateinit var prsbyidList: PRSViewResultDto
    var WorkFlowHistoryList: List<PRSWorkFlowHistoryResultDto> = ArrayList()
    lateinit var prsTaskByIdList: PRSTaskByIdDto

    // List<ViewTicketByIdResultDto> viewTicketByIdResultDtos = null;
    var workFlowHistoryDto: WorkFlowHistoryDto? = null
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
               /* ApiRequestReferralCode.GETPRSVIEW -> {
                    hideOverlay(fragmentManager)
                    try {
    
                        val gson = Gson()
                        val userListType = object : TypeToken<ArrayList<PRSViewResultDto?>?>() {}.type
                        prsbyidList = gson.fromJson(jsonArray.toString(), userListType)
    
                        if (prsbyidList.size > 0) {
                            dialogTicketView()
        
                        }
                    
                    } catch (e: JsonIOException) {
                        hideOverlay(fragmentManager)
                    }
                }
                ApiRequestReferralCode.UPDATEPRSTASK -> {
                    val strStatus2: String? = null
                    dialog!!.dismiss()
                    dialogAR!!.dismiss()
                    hideOverlay(context!!.supportFragmentManager)
                    try {
                    	
                        if (jsonArray!!.length() > 0) {
                            try {
                                if (radioButton!!.text.toString().equals("APPROVED", ignoreCase = true)) {
                                    showToastOverlay(context!!.supportFragmentManager, "PRS is approved successfully.", R.mipmap.completed)
                                } else {
                                    showToastOverlay(context!!.supportFragmentManager, "PRS is Rejected successfully.", R.mipmap.completed)
                                }
                                list

                                val prsNo = edt_search_prs_no!!.text.toString()
                                val remark = edt_search_remark!!.text.toString()
                                val status = txt_status!!.text.toString()
                                val jsonObject11 = ApiHandler.getprsTaskInput(PageNo, Constant.PAGE_SIZE, "", prsNo, status, remark)
                                val gson = Gson()
                                val prsTaskRequst = gson.fromJson(jsonObject11.toString(), PRSTaskRequest::class.java)
                                prsTaskviewModel.callPRSTaskAPI(PageNo,Constant.PAGE_SIZE,prsTaskRequst)
                              //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLPRSTASK, jsonObject11, this, fragmentManager)
                                layout_filters!!.visibility = View.GONE
                                layout_list!!.visibility = View.VISIBLE
                                layout_sizeCount!!.visibility = View.VISIBLE

                                
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        } else {
                        }
                        hideOverlay(context!!.supportFragmentManager)
                    } catch (e: JsonIOException) {
                    }
                    hideOverlay(context!!.supportFragmentManager)
                }
                ApiRequestReferralCode.GETALLPRSTASK -> {
                    try {
                        try {
                            try {
                                val gson = Gson()
                                prsTaskDto = gson.fromJson(jobject.toString(), PRSTaskDto::class.java)
                                // prsTaskDto = gson.fromJson(String.valueOf(jsonObject), PRSTaskDto.class);
                                searchCount = prsTaskDto.totalElements
                                Total_page = if (searchCount % Constant.PAGE_SIZE != 0) {
                                    searchCount / Constant.PAGE_SIZE + 1
                                } else {
                                    searchCount / Constant.PAGE_SIZE
                                }
                                txtsearchresult_size!!.text = Constant.total_count + searchCount
                                prsTaskList = prsTaskDto.content
                            } catch (e: Exception) {
                                e.printStackTrace()
                                searchCount = 0
                            }
                            if (prsTaskList.size > 0) {
                                prsTaskResultDtos!!.addAll(prsTaskList)
                                sort(selectedRadio, sortBy)
                                mAdapter!!.notifyDataSetChanged()
                                onItemsLoadComplete()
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
                ApiRequestReferralCode.GETALLPRS_HISTORYTASK -> {
				   try {
					   try {
						   val gson = Gson()
						   prsTaskDto = gson.fromJson(jobject.toString(), PRSTaskDto::class.java)
						   searchCount = prsTaskDto.totalElements
						   Total_page = if (searchCount % Constant.PAGE_SIZE != 0) {
							   searchCount / Constant.PAGE_SIZE + 1
						   } else {
							   searchCount / Constant.PAGE_SIZE
						   }
						   txtsearchresult_size!!.text = Constant.total_count + searchCount
						   prsHistoryList = prsTaskDto.content
					   } catch (e: Exception) {
						   e.printStackTrace()
						   searchCount = 0
					   }
					   if (prsHistoryList.size > 0) {
						   prsTaskResultDtos!!.addAll(prsHistoryList)
						   mAdapter!!.notifyDataSetChanged()
						   onItemsLoadComplete()
					   } else {
						   layout_filters!!.visibility = View.GONE
						   layout_list!!.visibility = View.GONE
						   layout_sizeCount!!.visibility = View.VISIBLE
						   recycleviewsearch!!.isEnabled = false
						   layout_nodata_found!!.visibility = View.VISIBLE
					   }
					   
				   } catch (e: JsonIOException) {
					   e.printStackTrace()
					   hideOverlay(fragmentManager)
				   }
				   hideOverlay(context!!.supportFragmentManager)
			   }
			  ApiRequestReferralCode.GETPRSHISTORYBYID -> {
					hideOverlay(fragmentManager)
					try {
						val gson = Gson()
						val userListType = object : TypeToken<ArrayList<PRSWorkFlowHistoryResultDto?>?>() {}.type
						WorkFlowHistoryList = gson.fromJson(jsonArray.toString(), userListType)
						
						if (isWorkflowShowInsideActionDialon) {
							if (WorkFlowHistoryList.size > 0) {
								val listAdapter = PRSWorkFlowListAdapter(context!!, WorkFlowHistoryList!!)
								@SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
								recycleviewsearch1!!.layoutManager = manager
								recycleviewsearch1!!.adapter = listAdapter
							} else {
								recycleviewsearch1!!.visibility = View.GONE
								txt_nodata!!.text = "No PRS History Found!"
							}
						} else {
							dialogPRSWorkFlowHistoryList(context!!, WorkFlowHistoryList)
						}

					 
					} catch (e: JsonIOException) {
						hideOverlay(fragmentManager)
					}
				}
				ApiRequestReferralCode.GETPRSTASKBYID -> try {
					//if (jobject.has("entityId")) {
					if (jsonArray!!.length() > 0) {
						val gson = Gson()
						val userListType = object : TypeToken<ArrayList<PRSTaskByIdDto?>?>() {}.type
						prsTaskByIdList = gson.fromJson(jsonArray.toString(), userListType)
					}
				} catch (e: Exception) {
				}*/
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
        }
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

    private fun setEnabled() {
        edt_search_remark!!.isEnabled = true
        edt_search_prs_no!!.isEnabled = true
        txt_status!!.isEnabled = true
    }

    private fun setDisabled() {
        edt_search_remark!!.isEnabled = false
        edt_search_prs_no!!.isEnabled = false
        txt_status!!.isEnabled = false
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

    private fun dialogTicketView() {
        dialog = Dialog(requireContext(), R.style.Theme_Dialog)

        // dialog.setTitle("Title...");
        dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = requireContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.prs_view, null)
        dialog!!.setContentView(v)

        // set the custom dialog components - text, image and button
        val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as Button
        val txtTitle = dialog!!.findViewById<View>(R.id.txtTitle) as TextView
	    txtTitle.setText("PRS View")
        val btn_prsworkflowhistory = dialog!!.findViewById<View>(R.id.btn_prsworkflowhistory) as Button
        val btn_approve_reject = dialog!!.findViewById<View>(R.id.btn_approve_reject) as Button
       // val edt_remarks = dialog!!.findViewById<View>(R.id.edt_remarks) as EditText
        val webView = dialog!!.findViewById<View>(R.id.webview) as WebView
	    val layout_attachment = dialog!!.findViewById<View>(R.id.layout_attachment) as LinearLayout
        val viewTicketByIdResultDtos = prsbyidList /*.getSearchResults()*/
        btn_prsworkflowhistory.setOnClickListener {
            //if (!(viewTicketByIdResultDtos.get(0).getId() .equals("")) && (viewTicketByIdResultDtos.get(0).getId() != null)) {
            if (viewTicketByIdResultDtos?.entityId != null) {
                val jsonObject1 = JSONObject()
                try {
                    isWorkflowShowInsideActionDialon = false
                    jsonObject1.put("body", viewTicketByIdResultDtos?.entityId) //project or supplier
                    prsTaskviewModel.callPRSTaskHisotyById(""+viewTicketByIdResultDtos?.entityId)
                    //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETPRSHISTORYBYID, "", jsonObject1, onFragmentCommunicator, fragmentManager)
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            }
        }
       /* btn_approve_reject.setOnClickListener {
            if (viewTicketByIdResultDtos?.entityId != null) {
                dialogApprovReject(prsTaskResultDto)
            }
        }*/
	    val attachments = viewTicketByIdResultDtos?.attachments
	    if (attachments != null) {
		    if (attachments.size > 0) {
			    for (i in attachments.indices) {
				    val index = attachments[0].toString().lastIndexOf("/")
				    val filename = attachments[0].toString().substring(index + 1)
				    val tv = TextView(context)
				    tv.text = filename
				    tv.setPadding(5, 5, 5, 5)
				    tv.setTextColor(Color.BLUE)
				    layout_attachment.addView(tv)
				    val finalI = i
				    tv.setOnClickListener {
					    if (tv.text != "") {
						    val urtArr = ApiConstant.uRL.split(":").toTypedArray()
						    val fullurl = urtArr[0] + ":" + urtArr[1] + attachments[finalI]
						    val i = Intent(context, AttachmentActivity::class.java)
						    i.putExtra("URL", fullurl)
						    startActivity(i)
						    // eventListner.onAttachmentEvent(attachments.get(finalI).getSrc(), "");
					    }
				    }
			    }
		    } else {
			    val tv = TextView(context)
			    tv.text = "NO Attachment Found!"
			    tv.setPadding(5, 5, 5, 5)
			    tv.setTextColor(Color.BLUE)
			    layout_attachment.addView(tv)
		    }
	    }
        if (viewTicketByIdResultDtos !=null) {
           // for (i in viewTicketByIdResultDtos.indices) {
                val myHtmlString = """<html><body><h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;padding:4px">PAYMENT REQUEST SLIP</h3>
<table style="width:100%;font-size: 13px;"><tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">PRS No</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.prsNo}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Date</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${longToString(viewTicketByIdResultDtos?.prsDate)}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Issue check To.</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.partyName}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Invoice No</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.invoiceNo}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Invoice Date</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${longToString(viewTicketByIdResultDtos?.invoiceDate)}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Invoice Amount </td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.invoiceAmount}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">PO No</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.purchaseOrderNo}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Description</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.description}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Note</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.note}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Department</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.department}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Project Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.project}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Location</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.location}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Requested By</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.requestedBy}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Approved By</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.approvedBy}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Signature</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.signature}</td>
  </tr>
  </table>
<h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;;padding:4px">Check List</h3>
<table style="width:100%;font-size: 13px; ">  <tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Quatation</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${if (viewTicketByIdResultDtos?.quotation == true) "YES" else "NO"}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">PO copy</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${if(viewTicketByIdResultDtos?.poCopy == true)"YES" else "NO"}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Checked invoice copy</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${if(viewTicketByIdResultDtos?.checkedInvoiceCopy == true)"YES" else "NO"}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Approval</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${if(viewTicketByIdResultDtos?.approval == true)"YES" else "NO"}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Supporting Document</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${if(viewTicketByIdResultDtos?.supportingDocuments == true)"YES" else "NO"}</td>
  </tr>
 </table>
</body></html>"""
                webView.loadData(myHtmlString, "text/html", "UTF-8")
             //   break
           // }
        }
        txtCross.setOnClickListener { dialog!!.dismiss() }
        dialog!!.show()
    }

    override fun onCategoryClicked(id: String?, param: String?) {}
    var recycleviewsearch1: RecyclerView? = null
    var txt_nodata: TextView? = null
    var isWorkflowShowInsideActionDialon = false
    override fun onItemAction(ticketSearchresultdto: Any?) {
        dialog = Dialog(requireContext(), R.style.Theme_Dialog)
        dialogAR = Dialog(requireContext(), R.style.Theme_Dialog)
        val masterSearch1 = ticketSearchresultdto as PRSTaskResultDto?
        dialog!!.setTitle("Title...")
        //RadioButton radioButton;
        dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.prs_approve_dialog, null)
        dialog!!.setContentView(v)
        // set the custom dialog components - text, image and button
        val rdioGroup = dialog!!.findViewById<View>(R.id.rdioGroup) as RadioGroup
        val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as Button
        val txtCross1 = dialog!!.findViewById<View>(R.id.txtCross1) as TextView
        val edt_remarks = dialog!!.findViewById<View>(R.id.edt_remarks) as EditText
        val btnSubmit = dialog!!.findViewById<View>(R.id.btnSubmit) as Button
        recycleviewsearch1 = dialog!!.findViewById<View>(R.id.recycleviewsearch1) as RecyclerView
        txt_nodata = dialog!!.findViewById<View>(R.id.txt_nodata) as TextView
        if (masterSearch1!!.prsId != 0) {
            val jsonObject = JSONObject()
            try {
                isWorkflowShowInsideActionDialon = true
                //jsonObject.put("body", masterSearch1.prsId)
                prsTaskviewModel.callPRSTaskHisotyById(""+masterSearch1!!.prsId)
               // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETPRSHISTORYBYID, "", jsonObject, onFragmentCommunicator, fragmentManager)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        val jsonObject1 = JSONObject()
        try {
            jsonObject1.put("body", masterSearch1.taskid)
            prsTaskviewModel.callPRSTaskById(""+masterSearch1.taskid)
           // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETPRSTASKBYID, "", jsonObject1, onFragmentCommunicator, fragmentManager)
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        btnSubmit.setOnClickListener {
            if (!edt_remarks.text.toString().equals("", ignoreCase = true)) {
                val selectedId = rdioGroup.checkedRadioButtonId
                radioButton = dialog!!.findViewById<View>(selectedId) as RadioButton
                if (prsTaskByIdList!=null) {
                    prsTaskByIdList.approvalStatus = radioButton!!.text.toString()
                    prsTaskByIdList.remark = edt_remarks.text.toString()
                    val gson1 = Gson()
                    val json = gson1.toJson(prsTaskByIdList)
                    var jsonObject1: JSONObject? = null
                    try {
                        jsonObject1 = JSONObject(json)
                        val gson = Gson()
                        val pRSTaskByIdDto  =gson.fromJson(jsonObject1.toString(),PRSTaskByIdDto::class.java)
                        prsTaskviewModel.callupdatePRSTask(pRSTaskByIdDto)
                       // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPDATEPRSTASK, "", jsonObject1, onFragmentCommunicator, fragmentManager)
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                }
            } else {
                edt_remarks.error = "Enter Remarks"
            }
        }
        txtCross.setOnClickListener { dialog!!.dismiss() }
        txtCross1.setOnClickListener { dialog!!.dismiss() }
        dialog!!.show()
    }

    var dialogAR: Dialog? = null
    fun dialogApprovReject(ticketSearchresultdto: Any?) {
        dialogAR = Dialog(requireContext(), R.style.Theme_Dialog)
        val masterSearch1 = ticketSearchresultdto as PRSTaskResultDto?
        dialogAR!!.setTitle("Title...")
        //RadioButton radioButton;
        dialogAR!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.prs_approve_dialog, null)
        dialogAR!!.setContentView(v)
        // set the custom dialog components - text, image and button
        val rdioGroup = dialogAR!!.findViewById<View>(R.id.rdioGroup) as RadioGroup
        val txtCross = dialogAR!!.findViewById<View>(R.id.txtCross) as Button
        val edt_remarks = dialogAR!!.findViewById<View>(R.id.edt_remarks) as EditText
        val btnSubmit = dialogAR!!.findViewById<View>(R.id.btnSubmit) as Button
        btnSubmit.setOnClickListener {
            if (!edt_remarks.text.toString().equals("", ignoreCase = true)) {
                val selectedId = rdioGroup.checkedRadioButtonId
                radioButton = dialogAR!!.findViewById<View>(selectedId) as RadioButton
                prsTaskByIdList.approvalStatus = radioButton!!.text.toString()
                prsTaskByIdList.remark = edt_remarks.text.toString()
	           
	            prsTaskviewModel.callupdatePRSTask(prsTaskByIdList)
               // val jsonObject = ApiHandler.updateprsTaskInput(prsTaskByIdList /*masterSearch1.getTaskid(), radioButton.getText().toString(), edt_remarks.getText().toString()*/)
            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPDATEPRSTASK, "", jsonObject, onFragmentCommunicator, fragmentManager)
            } else {
                edt_remarks.error = "Enter Remarks"
            }
        }
        txtCross.setOnClickListener { dialogAR!!.dismiss() }
        dialogAR!!.show()
    }

    var prsTaskResultDto: PRSTaskResultDto? = null
    override fun onCategoryClicked(o: Any?) {
        prsTaskResultDto = o as PRSTaskResultDto?
        if (prsTaskResultDto!!.prsId != null) {
            val jsonObject1 = JSONObject()
            try {
               // jsonObject1.put("body", prsTaskResultDto!!.prsId)
    
                prsTaskviewModel.callPRSView(""+prsTaskResultDto!!.prsId)
               // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETPRSVIEW, "", jsonObject1, onFragmentCommunicator, fragmentManager)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }
    }

    interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        fun onFragmentInteraction(uri: Uri?)
    }

    companion object {
        // TODO: Rename parameter arguments, choose names that match
        // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"

        // TODO: Rename and change types and number of parameters
        fun newInstance(param1: String?, param2: String?): PRSTaskFragment {
            val fragment = PRSTaskFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}