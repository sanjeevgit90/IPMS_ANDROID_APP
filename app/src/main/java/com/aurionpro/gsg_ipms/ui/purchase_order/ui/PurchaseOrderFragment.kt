package com.aurionpro.gsg_ipms.ui.purchase_order.ui

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.*
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.android.volley.Request
import com.aurionpro.gsg_ipms.AttachmentActivity
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter.SpinnerAdapter1
import com.aurionpro.gsg_ipms.adapter1.TaskPoorderAdapter
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentPurchaseOrderBinding
import com.aurionpro.gsg_ipms.interfaces.AttachmentEventListner
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.interfaces.SortAlertEventInterface1
import com.aurionpro.gsg_ipms.model.detartment.Departmentdto
import com.aurionpro.gsg_ipms.model.organisation.OrgDto
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOListdto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.model.vendorparty.AllpartyvenderDto
import com.aurionpro.gsg_ipms.model.view_rc.ViewRCDto
import com.aurionpro.gsg_ipms.model.viewpo.*
import com.aurionpro.gsg_ipms.network.*
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.pdf_task.ProductListAllPDF
import com.aurionpro.gsg_ipms.ui.po_rc_details.ui.PODetailActivity
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.purchase_order.repository.AddPurchaseOrderRepository
import com.aurionpro.gsg_ipms.ui.purchase_order.viewmodel.PurchaseOrderViewModel
import com.aurionpro.gsg_ipms.ui.purchase_order.viewmodel.ViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.util.Validate
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.dialogAnaxtureAttachment
import com.aurionpro.gsg_ipms.utility.Utility.dialogVenderComparisionList
import com.aurionpro.gsg_ipms.utility.Utility.dialogWorkFlowHistoryList
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.File
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList


class PurchaseOrderFragment : Fragment(), View.OnClickListener, ExtendedCategoryItemClickListener {
    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var txt_workflow: TextView? = null
    private var txt_dept: TextView? = null
    private var txt_projectname: TextView? = null
    private var txt_vender: TextView? = null
    private var txt_clear: TextView? = null
    private var txt_fromdate: TextView? = null
    private var txt_todate: TextView? = null
    private var btnCancel: TextView? = null
    private var txtsort: TextView? = null
    private var txt_organization: TextView? = null
    private var isworkFlow = false
    private var isProjectname = false
    private var isVender = false
    private var isDept = false
    private var isOrg = false
    private var listView: ListView? = null
    private var hidePopup: LinearLayout? = null
    private var layout_filters: LinearLayout? = null
    private var layout_list: LinearLayout? = null
    private var layout_nodata_found: LinearLayout? = null
    private var btnApply: Button? = null
    private var context: MainActivity? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var recycleviewsearch: RecyclerView? = null
    private var mAdapter: TaskPoorderAdapter? = null
    private var taskmasterdatas: ArrayList<SearchPOListdto>? = null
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
    private var edt_purchase_order_no: EditText? = null
    private var PageNo = 1
    private var searchCount = 1
    private var Total_page = 0
    private var selectedListItem = ""
    private var selectedListItem1: spinnerDto? = null
    var bottomDown: Animation? = null
    private val productListAllPDF: ProductListAllPDF? = null
    private val radioButton: RadioButton? = null
    private val invoiceToAddress = false
    private val billToAddress = false
    private val shipToAddress = false
    private val viewPodtoresponse1: ViewPodto? = null

    // private ViewPodto viewPodtoresponse1;
    private val dialog: Dialog? = null
    private lateinit var workFlowHistoryResultDtos: List<WorkFlowHistoryResultDto>
    private var mListener: OnFragmentInteractionListener? = null
    private lateinit var venderComparisionResultDtos: List<VenderComparisionResultDto>
    private var mSwipeRefreshLayout: SwipeRefreshLayout? = null
    private val navController: NavController? = null
    private var stop_touch: View? = null
    private var layout_sizeCount: RelativeLayout? = null
    private var sort_linear: RelativeLayout? = null
    var sortArr1 = arrayOf<String>()
    private var selectedRadio = ""
    private var sortBy = ""
    
    private var projectnameList: MutableList<Common> = ArrayList()
    private var partyList: MutableList<Common> = ArrayList()
    private var orgList: MutableList<Common> = ArrayList()
    private var DeptList: MutableList<Common> = ArrayList()
    private var searchPOdto: List<SearchPOListdto> = ArrayList()
	private lateinit var binding : FragmentPurchaseOrderBinding
   
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            mParam1 = requireArguments().getString(ARG_PARAM1)
            mParam2 = requireArguments().getString(ARG_PARAM2)
        }
    }
    private lateinit var purchaseOrderViewModel : PurchaseOrderViewModel
   /* override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
    	binding = FragmentPurchaseOrderBinding.inflate(layoutInflater,container,false)
        context = activity as MainActivity?
        //context.getSupportActionBar().setTitle(Constant.TITLE_PO_DETAIL);
        sharedPreferenceManager = SharedPreferenceManager.instance
        //consumerProfile = sharedPreferenceManager.getConsumerProfile();
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
          initView(view)
       
        return binding.root
    }*/

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPurchaseOrderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        context = activity as? MainActivity
        //context?.supportActionBar?.title = Constant.TITLE_PO_DETAIL
        sharedPreferenceManager = SharedPreferenceManager.instance
        //consumerProfile = sharedPreferenceManager.getConsumerProfile();
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        initView(view)
    }

    @SuppressLint("WrongConstant")
    private fun initView(view: View?) {
        mSwipeRefreshLayout = view?.findViewById<View>(R.id.swipeRefreshLayout) as SwipeRefreshLayout
        progress =view?.findViewById<View>(R.id.progress) as ProgressBar
        recycleviewsearch =view?.findViewById<View>(R.id.recycleviewsearch) as RecyclerView
        txt_dept =view?.findViewById<View>(R.id.txt_dept) as TextView
        txt_workflow =view?.findViewById<View>(R.id.txt_workflow) as TextView
        txt_projectname =view?.findViewById<View>(R.id.txt_projectname) as TextView
        txt_vender =view?.findViewById<View>(R.id.txt_vender) as TextView
        txt_clear =view?.findViewById<View>(R.id.txt_clear) as TextView
        txt_fromdate =view?.findViewById<View>(R.id.txt_fromdate) as TextView
        txt_todate =view?.findViewById<View>(R.id.txt_todate) as TextView
        txtsort =view?.findViewById<View>(R.id.txtsort) as TextView
        txt_organization =view?.findViewById<View>(R.id.txt_organization) as TextView
        popup_header =view?.findViewById<View>(R.id.popup_header) as TextView
        cancel =view?.findViewById<View>(R.id.cancel) as ImageView
        confirm =view?.findViewById<View>(R.id.confirm) as ImageView
        listView =view?.findViewById<View>(R.id.popup_list) as ListView
        hidePopup =view?.findViewById<View>(R.id.hidePopup) as LinearLayout
        layout_nodata_found =view?.findViewById<View>(R.id.layout_nodata_found) as LinearLayout
        btnApply =view?.findViewById<View>(R.id.btnApply) as Button
        btnCancel =view?.findViewById<View>(R.id.btnCancel) as TextView
        txtsearchresult_size =view?.findViewById<View>(R.id.txtsearchresult_size) as TextView
        txtfilter =view?.findViewById<View>(R.id.txtfilter) as TextView
        layout_filters =view?.findViewById<View>(R.id.layout_filters) as LinearLayout
        layout_list =view?.findViewById<View>(R.id.layout_list) as LinearLayout
        edt_purchase_order_no =view?.findViewById<View>(R.id.edt_purchase_order_no) as EditText
        stop_touch =view?.findViewById(R.id.stop_touch) as View
        layout_sizeCount =view?.findViewById<View>(R.id.layout_sizeCount) as RelativeLayout
        stop_touch =view?.findViewById(R.id.stop_touch) as View
        stop_touch!!.setOnClickListener(this)
        sort_linear =view?.findViewById<View>(R.id.sortLinear) as RelativeLayout
        sortArr1 = arrayOf(getString(R.string.sortby_prsNo), getString(R.string.sortby_po_number),
                getString(R.string.sortby_IssueChequeTo), getString(R.string.sortby_Invoice_No),
                getString(R.string.sortby_aproval_status))
        selectedRadio = sortArr1[0]
        sortBy = Constant.ASC
        stop_touch!!.setOnClickListener(this)
        txt_dept!!.setOnClickListener(this)
        txt_workflow!!.setOnClickListener(this)
        txt_projectname!!.setOnClickListener(this)
        txt_vender!!.setOnClickListener(this)
        txt_clear!!.setOnClickListener(this)
        txt_fromdate!!.setOnClickListener(this)
        txt_todate!!.setOnClickListener(this)
        btnCancel!!.setOnClickListener(this)
        btnApply!!.setOnClickListener(this)
        txtfilter!!.setOnClickListener(this)
        cancel!!.setOnClickListener(this)
        confirm!!.setOnClickListener(this)
        txtsort!!.setOnClickListener(this)
        txt_organization!!.setOnClickListener(this)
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
                mAdapter!!.itemCount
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
            if (isVender || isProjectname || isDept || isworkFlow || isOrg) {
                selectedListItem1 = spinnerList[position]
            } else {
                selectedListItem = salutationList[position]
            }
            setEnabled()
            if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
                if (isworkFlow) {
                    txt_workflow!!.text = selectedListItem1!!.showText.toString()
                    txt_workflow!!.hint = selectedListItem1!!.passText
                } else if (isDept) {
                    txt_dept!!.text = selectedListItem1!!.showText.toString()
                    txt_dept!!.hint = selectedListItem1!!.passText
                } else if (isProjectname) {
                    txt_projectname!!.text = selectedListItem1!!.showText.toString()
                    txt_projectname!!.hint = selectedListItem1!!.passText
                } else if (isVender) {
                    txt_vender!!.text = selectedListItem1!!.showText.toString()
                    // if (Validate.notEmpty(selectedListItem1.getPassText())) {
                    txt_vender!!.hint = selectedListItem1!!.passText
                } else if (isOrg) {
                    txt_organization!!.text = selectedListItem1!!.showText
                    txt_organization!!.hint = selectedListItem1!!.passText
                }
            }
            hidePopup!!.startAnimation(bottomDown)
            hidePopup!!.visibility = View.INVISIBLE
        }
        mSwipeRefreshLayout!!.setOnRefreshListener { // Refresh items
            refreshItems()
        }
    
        val addPurchaseOrderRepository = AddPurchaseOrderRepository(requireActivity())
        val viewmodelProviderFactory = ViewModelProviderFactory(requireActivity(), addPurchaseOrderRepository)
        purchaseOrderViewModel = ViewModelProvider(this, viewmodelProviderFactory).get(PurchaseOrderViewModel::class.java)
        
       purchaseOrderViewModel.callPOCreationAPIs();
       
       // requiredApiResponse
        purchaseOrderViewModel.common.observe(viewLifecycleOwner, androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                    
                    if (response.data?.api == ApiRequestReferralCode.PROJECTSNAME) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                projectnameList.clear()
                                projectnameList.addAll(list)
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETORGANIZATION) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                orgList.clear()
                                orgList.addAll(list)
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLPARTY) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                partyList.clear()
                                partyList.addAll(list)
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETDEPARTMENT) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                DeptList.clear()
                                DeptList.addAll(list)
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.SEARCHPO) {
                        val poobj = response.data?.searchpo
                        if (poobj != null) {
                                try {
                                    try {
                                        val gson = Gson()
                                        Log.d("Observer","GETALL_SEARCH")
                                        searchCount = poobj.totalElements
                                        Total_page = if (searchCount % Constant.PAGE_SIZE != 0) {
                                            searchCount / Constant.PAGE_SIZE + 1
                                        } else {
                                            searchCount / Constant.PAGE_SIZE
                                        }
                                        txtsearchresult_size!!.text = Constant.total_count + searchCount
                                        searchPOdto = poobj.content
                                    } catch (e: Exception) {
                                        e.printStackTrace()
                                        searchCount = 0
                                    }
                                   if (searchPOdto.size > 0) {
                                        taskmasterdatas!!.addAll(searchPOdto)
                                    mAdapter!!.notifyDataSetChanged()
                                    sort(selectedRadio, sortBy)
                                        onItemsLoadComplete()
                                
                                    } else {
                                        layout_filters!!.visibility = View.GONE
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
                       
                    }
                    hideOverlay(requireActivity().supportFragmentManager)
                }
                is Resource1.Error -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    ErrorResponseCommonFile(requireActivity(),response.errorData,response.message,requireActivity().supportFragmentManager)
    
    
                    /*response.errorWithStatus?.let { errorbody ->
                        Log.d("TAG", "errorWithStatus:  ${errorbody.message}")
                        ErrorResponseCommonFile(requireActivity(),response.message,errorbody,null,requireActivity().supportFragmentManager)
                        onItemsLoadComplete()
                        
                    }
                    response.errorWithStatusCode?.let { errorbody ->
                        Log.d("TAG", "errorWithStatusCode:  ${errorbody.errorMessage}")
                        ErrorResponseCommonFile(requireActivity(),response.message,null,errorbody,requireActivity().supportFragmentManager)
                        onItemsLoadComplete()
                    }
                    if(response.errorWithStatus ==null && response.errorWithStatusCode==null){
                        response.message?.let { errorbody ->
                            Log.d("TAG", "message:  ${errorbody}")
                            //ErrorResponseCommonFile(requireActivity(),errorbody,requireActivity().supportFragmentManager)
                            onItemsLoadComplete()
                        }
                    }*/
                }
                is Resource1.Loading -> {
                    showOverlay(requireActivity().supportFragmentManager)
                }
            }
        })
    
        /*val gson =Gson()
        val ss ="{\"statusCode\": \"INTERNAL_SERVER_ERROR\",\"errorMessage\": \"Internal Error\",\"errorDetail\": [\"Illegal char <\\\"> at index 36:\\poimage\\\\dfd4dc6d-a62b-4c5b-809c-ba1ebb38e6d5-1617446096177.jpg\\\"\"],\"pathUrl\": \"uri=/ipms/fileupload/deletefile\",\"errorTimeStamp\": 1617448640398}"
        try {
            ErrorResponseCommonFile(requireActivity(),ss,requireActivity().supportFragmentManager)
            val errorWithStatus = gson.fromJson(ss, ErrorWithStatusCode::class.java)
            val jsonArray = errorWithStatus.errorDetail
            if (!jsonArray.isNullOrEmpty()) {
                var errors = ""
                for (i in jsonArray.indices) {
                    errors += jsonArray[i].toString()
                }
                showToastOverlay(requireActivity().supportFragmentManager, errors, R.mipmap.error_icon)
            } else {
                showToastOverlay(requireActivity().supportFragmentManager, "Status Code: ${errorWithStatus.statusCode}", R.mipmap.error_icon)
            }
        }
        catch ( e: JsonSyntaxException){
        
        }
        catch (e : java.lang.Exception){
            e.printStackTrace()
        }*/
       
    }
    
    private fun refreshItems() {
        Log.v("refreshItems","refreshItems: ${mSwipeRefreshLayout!!.isEnabled}")
        mSwipeRefreshLayout!!.isRefreshing = true
        mSwipeRefreshLayout!!.isEnabled = false
        taskmasterdatas = ArrayList()
       
        val jsonObject = ApiHandler.allPoOrderrInput(PageNo, Constant.PAGE_SIZE, edt_purchase_order_no!!.text.toString(), txt_dept!!.hint.toString() + "", txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "", txt_fromdate!!.text.toString(), txt_todate!!.text.toString(), txt_workflow!!.hint.toString() + "", txt_organization!!.hint.toString() + "")
        val gson = Gson()
        val poRequst = gson.fromJson(jsonObject.toString(), PoRequest::class.java)
        purchaseOrderViewModel.callPOSearchAPI(PageNo, Constant.PAGE_SIZE, poRequst)
       // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.SEARCHPO, jsonObject, onFragmentCommunicator, fragmentManager)
    }

    fun onItemsLoadComplete() {
        try {
            Log.v("onItemsLoadComplete","onItemsLoadComplete ${mSwipeRefreshLayout!!.isEnabled}")
            mSwipeRefreshLayout!!.isEnabled = true
            mSwipeRefreshLayout!!.isRefreshing = false
            Log.v("onItemsLoadComplete1","onItemsLoadComplete1 ${mSwipeRefreshLayout!!.isEnabled}")
        } catch (e: Exception) {
        }
    }

    private val list: Unit
        private get() {
            taskmasterdatas = ArrayList()
            taskmasterdatas!!.clear()
            mAdapter = TaskPoorderAdapter(requireActivity(), taskmasterdatas!!, this, 0)
            recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }
    private val requiredApiResponse: Unit
        private get() {
          /*  val jsonObject1 = JSONObject()
            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETDEPARTMENT, "", null, onFragmentCommunicator, fragmentManager)
            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETORGANIZATION, "", null, onFragmentCommunicator, fragmentManager)
            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETALLPARTY, "", null, onFragmentCommunicator, fragmentManager)
            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.PROJECTSNAME, "", null, onFragmentCommunicator, fragmentManager)
            val jsonObject = ApiHandler.allPoOrderrInput(PageNo, Constant.PAGE_SIZE, "", "", "", "", "", "", "", "")
            RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.SEARCHPO, jsonObject, onFragmentCommunicator, fragmentManager)
       */ }

    private fun fetchdeta() {
        progress!!.visibility = View.VISIBLE
        Handler().postDelayed({
            val jsonObject = ApiHandler.allPoOrderrInput(PageNo, Constant.PAGE_SIZE, edt_purchase_order_no!!.text.toString(), txt_dept!!.hint.toString() + "", txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "", txt_fromdate!!.text.toString(), txt_todate!!.text.toString(), txt_workflow!!.hint.toString() + "", txt_organization!!.hint.toString() + "")
            val gson = Gson()
            val poRequst = gson.fromJson(jsonObject.toString(), PoRequest::class.java)
            purchaseOrderViewModel.callPOSearchAPI(PageNo, Constant.PAGE_SIZE, poRequst)
            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.SEARCHPO, jsonObject, onFragmentCommunicator, fragmentManager)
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

    private fun sortByApprovalStatus(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (rhs.approvalStatus == null) {
                    return@Comparator if (lhs.approvalStatus == null) 0 else -1
                }
                if (lhs.approvalStatus == null) {
                    1
                } else rhs.approvalStatus.compareTo(lhs.approvalStatus)
            })
        } else {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (lhs.approvalStatus == null) {
                    return@Comparator if (rhs.approvalStatus == null) 0 else -1
                }
                if (rhs.approvalStatus == null) {
                    1
                } else lhs.approvalStatus.compareTo(rhs.approvalStatus)
            })
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByOrderDate(sorting: String) {
        if (sorting.equals(Constant.ASC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                val dateFormat = SimpleDateFormat("dd/MM/yyyy")
                try {
                    val d1 = lhs.orderDate
                    val d2 = rhs.orderDate
                    return@Comparator if (d1 < d2) -1 else if (d1 < d2) 1 else 0 //-1 d2-d1,1 d1-d2, 0 d1 =d2
        
                    //return dateFormat.parse(lhs.getOrderDate()).compareTo(dateFormat.parse(rhs.getOrderDate()));
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                0
            })
        } else {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                val dateFormat = SimpleDateFormat("dd/MM/yyyy")
                try {
                    val d1 = lhs.orderDate
                    val d2 = rhs.orderDate
                    return@Comparator if (d1 > d2) -1 else if (d1 > d2) 1 else 0 //-1 d2-d1,1 d1-d2, 0 d1 =d2
        
                    //return dateFormat.parse(lhs.getOrderDate()).compareTo(dateFormat.parse(rhs.getOrderDate()));
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                0
            })
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortPONumber(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (rhs.purchaseOrderNo == null) {
                    return@Comparator if (lhs.purchaseOrderNo == null) 0 else -1
                }
                if (lhs.purchaseOrderNo == null) {
                    1
                } else rhs.purchaseOrderNo.compareTo(lhs.purchaseOrderNo)
            })
        } else {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (lhs.purchaseOrderNo == null) {
                    return@Comparator if (rhs.purchaseOrderNo == null) 0 else -1
                }
                if (rhs.purchaseOrderNo == null) {
                    1
                } else lhs.purchaseOrderNo.compareTo(rhs.purchaseOrderNo)
            })
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByDept(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (rhs.departmentName == null) {
                    return@Comparator if (lhs.departmentName == null) 0 else -1
                }
                if (lhs.departmentName == null) {
                    1
                } else rhs.departmentName.compareTo(lhs.departmentName)
            })
        } else {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (lhs.departmentName == null) {
                    return@Comparator if (rhs.departmentName == null) 0 else -1
                }
                if (rhs.departmentName == null) {
                    1
                } else lhs.departmentName.compareTo(rhs.departmentName)
            })
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByProjectName(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (rhs.accName == null) {
                    return@Comparator if (lhs.accName == null) 0 else -1
                }
                if (lhs.accName == null) {
                    1
                } else rhs.accName.compareTo(lhs.accName)
            })
        } else {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (lhs.accName == null) {
                    return@Comparator if (rhs.accName == null) 0 else -1
                }
                if (rhs.accName == null) {
                    1
                } else lhs.accName.compareTo(rhs.accName)
            })
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByWorkFlow(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (rhs.workflowName == null) {
                    return@Comparator if (lhs.workflowName == null) 0 else -1
                }
                if (lhs.workflowName == null) {
                    1
                } else rhs.workflowName.compareTo(lhs.workflowName)
            })
        } else {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (lhs.workflowName == null) {
                    return@Comparator if (rhs.workflowName == null) 0 else -1
                }
                if (rhs.workflowName == null) {
                    1
                } else lhs.workflowName.compareTo(rhs.workflowName)
            })
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun setTitle(title: String) {
        context?.supportActionBar!!.title = title
    }

    override fun onClick(view: View) {
        when (view.id) {
            R.id.txtsort -> {
                sortBy = if (sortBy.equals(Constant.ASC, ignoreCase = true)) Constant.DESC else Constant.ASC
                sort(selectedRadio, sortBy)
            }
            R.id.txt_workflow -> {
                setDisabled()
                isworkFlow = true
                isProjectname = false
                isVender = false
                isDept = false
                popup_header!!.text = Constant.hint_serach_by_po_status
                popup_header!!.text = "WorkFlow"
                spinnerList = ArrayList()
                try {
                    val dto0 = spinnerDto()
                    dto0.showText = Constant.hint_Search_by_workflow
                    dto0.passText = ""
                    spinnerList.add(dto0)
                    val dto = spinnerDto()
                    dto.showText = "WorkFlow Type A"
                    dto.passText = "WorkFlow Type A"
                    spinnerList.add(dto)
                    val dto1 = spinnerDto()
                    dto1.showText = "WorkFlow Type B"
                    dto1.passText = "WorkFlow Type B"
                    spinnerList.add(dto1)
                    setPopupListAdapterProject(spinnerList)
                    // }
                } catch (e: Exception) {
                }
            }
            R.id.txt_dept -> {
                setDisabled()
                isworkFlow = false
                isProjectname = false
                isVender = false
                isOrg = false
                isDept = true
                spinnerList = ArrayList()
                popup_header!!.text = "Select Department"
                spinnerList = ArrayList()
                try {
                    if (DeptList.size > 0) {
                        var i = 0
                        while (i < DeptList.size) {
                            val dto = spinnerDto()
                            dto.showText = DeptList[i].selectionvalue
                            dto.passText = DeptList[i].selectionid
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    } else {
                       // Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                       // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETDEPARTMENT, "", null, onFragmentCommunicator, fragmentManager)
                
                     }
                } catch (e: Exception) {
                }
            }
            R.id.txt_projectname -> {
                setDisabled()
                isworkFlow = false
                isProjectname = true
                isVender = false
                isDept = false
                isOrg = false
                popup_header!!.text = Constant.hint_Search_by_project
                popup_header!!.text = "Project Name"
                //salutationList = new ArrayList<String>();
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
                            dto.setPassText(searchResults.get(i).getId());*/spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.txt_organization -> try {
                if (orgList.size > 0) {
                    setDisabled()
                    isworkFlow = false
                    isProjectname = false
                    isVender = false
                    isDept = false
                    isOrg = true
                    popup_header!!.text = "Organisation Name"
                    spinnerList = ArrayList()
                    var i = 0
                    while (i < orgList.size) {
                        val dto = spinnerDto()
                        dto.showText = orgList[i].selectionvalue
                        dto.passText = orgList[i].selectionid
                        spinnerList.add(dto)
                        i++
                    }
                    setPopupListAdapterProject(spinnerList)
                } else {
                    //Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                   // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETORGANIZATION, "", null, onFragmentCommunicator, fragmentManager)
            
                     }
        
                // }
            } catch (e: Exception) {
            }
            R.id.txt_vender -> {
                setDisabled()
                isworkFlow = false
                isProjectname = false
                isVender = true
                isDept = false
                isOrg = false
                popup_header!!.text = Constant.hint_Search_by_vender
                popup_header!!.text = "Vender Name"
                spinnerList = ArrayList()
                try {
                    if (partyList.size > 0) {
                
                        //List<ProjectnameChildDto> searchResults = projectnameParentDto.getSearchResults();
                        val dto1 = spinnerDto()
                        dto1.showText = Constant.hint_Search_by_vender
                        dto1.passText = ""
                        spinnerList.add(dto1)
                        var i = 0
                        while (i < partyList.size) {
                            val dto = spinnerDto()
                            dto.showText = partyList[i].selectionvalue
                            dto.passText = partyList[i].selectionid
                    
                            /* spinnerDto dto = new spinnerDto();
                            dto.setShowText(projectnameList.get(i).getAccountName() + "(" + searchResults.get(i).getProjectPin() + ")");
                            dto.setPassText(searchResults.get(i).getId());*/spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.btnApply -> {
                taskmasterdatas = null
                taskmasterdatas = ArrayList()
                PageNo = 1
                Total_page = 1
                list
                val purchaseOrderNo = edt_purchase_order_no!!.text.toString()
                val dept = txt_dept!!.hint.toString() + ""
                val projectName = txt_projectname!!.hint.toString() + ""
                val vendorName = txt_vender!!.hint.toString() + ""
                val fromdate = txt_fromdate!!.text.toString()
                val todate = txt_todate!!.text.toString()
                val workflow = txt_workflow!!.hint.toString() + ""
                val orgId = txt_organization!!.hint.toString() + ""
                if (fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true) || !fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && !todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true)) {
                    closeFilter()
                    var poRequst = PoRequest()
                    
                    val jsonObject = ApiHandler.allPoOrderrInput(PageNo, Constant.PAGE_SIZE, purchaseOrderNo, dept, projectName, vendorName, fromdate, todate, workflow, orgId)
                    val gson = Gson()
                    poRequst = gson.fromJson(jsonObject.toString(), PoRequest::class.java)
                    purchaseOrderViewModel.callPOSearchAPI(PageNo, Constant.PAGE_SIZE, poRequst)
                    /*
                    RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.SEARCHPO, jsonObject, onFragmentCommunicator, fragmentManager)
              */
                } else {
                    val snackbar1 = Snackbar.make(view, Constant.hint_select_date_range, Snackbar.LENGTH_SHORT)
                    snackbar1.show()
                }
            }
            R.id.btnCancel, R.id.stop_touch ->                 //Stop the touch or close filter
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
                    if (isworkFlow) {
                        txt_workflow!!.text = selectedListItem1!!.showText.toString()
                        txt_workflow!!.hint = selectedListItem1!!.passText
                    } else if (isDept) {
                        txt_dept!!.text = selectedListItem1!!.showText.toString()
                        txt_dept!!.hint = selectedListItem1!!.passText
                    } else if (isProjectname) {
                        txt_projectname!!.text = selectedListItem1!!.showText.toString()
                        txt_projectname!!.hint = selectedListItem1!!.passText
                    } else if (isVender) {
                        txt_vender!!.text = selectedListItem1!!.showText.toString()
                        // if (Validate.notEmpty(selectedListItem1.getPassText())) {
                        txt_vender!!.hint = selectedListItem1!!.passText
                    } else if (isOrg) {
                        txt_organization!!.text = selectedListItem1!!.showText
                        txt_organization!!.hint = selectedListItem1!!.passText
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
                txt_dept!!.text = Constant.hint_Search_by_Department
                txt_projectname!!.text = Constant.hint_Search_by_project
                txt_vender!!.text = Constant.hint_Search_by_vender
                txt_workflow!!.text = Constant.hint_Search_by_workflow
                txt_organization!!.text = Constant.hint_Search_by_org
                txt_dept!!.hint = Constant.hint_Search_by_Department
                txt_projectname!!.hint = Constant.hint_Search_by_project
                txt_vender!!.hint = Constant.hint_Search_by_vender
                txt_workflow!!.hint = Constant.hint_Search_by_workflow
                txt_organization!!.hint = Constant.hint_Search_by_org
                txt_fromdate!!.text = ""
                txt_todate!!.text = ""
            }
            R.id.txt_fromdate -> {
                ////////////////////////////////////////////////////
                hideKeyboard()
                val mYear: Int
                val mMonth: Int
                val mDay: Int
        
                // Get Current Date
                val c = Calendar.getInstance()
                mYear = c[Calendar.YEAR]
                mMonth = c[Calendar.MONTH]
                mDay = c[Calendar.DAY_OF_MONTH]
                //////
                val datePickerDialog1 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                    val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year /*format2LenStr(dayOfMonth)*/
                    txt_fromdate!!.text = entereddob
                }, mYear, mMonth, mDay)
                datePickerDialog1.show()
            }
            R.id.txt_todate -> {
                hideKeyboard()
                val mYear1: Int
                val mMonth1: Int
                val mDay1: Int
        
                // Get Current Date
                val c1 = Calendar.getInstance()
                mYear1 = c1[Calendar.YEAR]
                mMonth1 = c1[Calendar.MONTH]
                mDay1 = c1[Calendar.DAY_OF_MONTH]
                //////
                val datePickerDialog2 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                    val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year /*format2LenStr(dayOfMonth)*/
                    txt_todate!!.text = entereddob
                }, mYear1, mMonth1, mDay1)
                datePickerDialog2.show()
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
        } else if (radio == getString(R.string.sortby_order_date)) {
            sortByOrderDate(sortingBy)
        } else if (radio == getString(R.string.sortby_Department_Name)) {
            sortByDept(sortingBy)
        } else if (radio == getString(R.string.sortby_project)) {
            sortByProjectName(sortingBy)
        } else if (radio == getString(R.string.sortby_workflow)) {
            sortByWorkFlow(sortingBy)
        } else if (radio == getString(R.string.sortby_aproval_status)) {
            sortByApprovalStatus(sortingBy)
        }
        selectedRadio = radio
        sortBy = sortingBy
        txtsort!!.text = sortBy
    }

    var projectnameParentDto: ProjectnameParentDto? = null
    var allpartyvenderDto: AllpartyvenderDto? = null

    //SearchPOdto searchPOdto;
   
    lateinit var searchPOdto1: SearchPOdto
    var departmentdto: Departmentdto? = null
    lateinit var workFlowHistoryDto: WorkFlowHistoryDto
    lateinit var venderComparisionDto: VenderComparisionDto
    var orgDto: OrgDto? = null
    
    
    var mngrList: List<StateDto> = ArrayList()
    var officeLocationList: List<StateDto> = ArrayList()
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                ApiRequestReferralCode.PROJECTSNAME -> try {
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    projectnameList = gson.fromJson(jsonArray.toString(), userListType)
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETDEPARTMENT -> try {
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    DeptList = gson.fromJson(jsonArray.toString(), userListType)
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETORGANIZATION -> try {
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    orgList = gson.fromJson(jsonArray.toString(), userListType)
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.SEARCHPO -> {
                    try {
            
                        try {
                            try {
                                val gson = Gson()
                                searchPOdto1 = gson.fromJson(jobject.toString(), SearchPOdto::class.java)
                                searchCount = searchPOdto1.totalElements
                                Total_page = if (searchCount % Constant.PAGE_SIZE != 0) {
                                    searchCount / Constant.PAGE_SIZE + 1
                                } else {
                                    searchCount / Constant.PAGE_SIZE
                                }
                                txtsearchresult_size!!.text = Constant.total_count + searchCount
                                searchPOdto = searchPOdto1.content
                            } catch (e: Exception) {
                                e.printStackTrace()
                                searchCount = 0
                            }
                            if (searchPOdto.size > 0) {
                                taskmasterdatas!!.addAll(searchPOdto)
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
                ApiRequestReferralCode.GETPOHISTORYBYID -> {
                    hideOverlay(fragmentManager)
                    try {
                        val jsonObject = JSONObject(response_info)
                        if (jsonObject.getString(ApiConstant.STATUS).equals("SUCCESS", ignoreCase = true)) {
                            val gson = Gson()
                            workFlowHistoryDto = gson.fromJson(jsonObject.toString(), WorkFlowHistoryDto::class.java)
                            //
                            workFlowHistoryResultDtos = workFlowHistoryDto.searchResults
                            dialogWorkFlowHistoryList(context, workFlowHistoryResultDtos)
                        } else {
                        }
                    } catch (e: JsonIOException) {
                        hideOverlay(fragmentManager)
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                }
                ApiRequestReferralCode.GETVENDERCOMPARISIONFROMPO -> {
                    hideOverlay(fragmentManager)
                    try {
                        ///json response is same as GETPOHISTORYBYID only instead of poId replace rcId
                        val jsonObject = JSONObject(response_info)
                        if (jsonObject.getString(ApiConstant.STATUS).equals("SUCCESS", ignoreCase = true)) {
                            val gson = Gson()
                            venderComparisionDto = gson.fromJson(jsonObject.toString(), VenderComparisionDto::class.java)
                            //
                            venderComparisionResultDtos = venderComparisionDto.searchResults
                            dialogVenderComparisionList(context!!, venderComparisionResultDtos)
                        } else {
                        }
                    } catch (e: JsonIOException) {
                        hideOverlay(fragmentManager)
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                }
                ApiRequestReferralCode.GETALLPARTY -> try {
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    partyList = gson.fromJson(jsonArray.toString(), userListType)
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.ALLORGANISATIONDROPDOWN -> {
                    Log.i("Project name", jobject.toString())
                    try {
                        if (jobject!!.has("searchResults")) {
                            val gson = Gson()
                            orgDto = gson.fromJson(jobject.toString(), OrgDto::class.java)
                            //  Log.i("Project name", allpartyvenderDto.toString());
                        }
                    } catch (e: Exception) {
                        Log.e("Error", e.message.toString())
                    }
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

   /* private fun callAttachmentDialog(viewPodto: ViewPodto, viewRCDto: ViewRCDto) {
        dialogAnaxtureAttachment(context, viewPodto, viewRCDto, object : AttachmentEventListner {
            override fun onAttachmentEvent(url: String?, attachmentName: String?) {
                val i = Intent(context, AttachmentActivity::class.java)
                i.putExtra("URL", url)
                startActivity(i)
            }
    
            override fun onViewWorkFlow(id: String?, type: String?) {
                if (id != "" && id != null) {
                    if (type == "PO") {
                        RestApiStringCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETPOHISTORYBYID, id, onFragmentCommunicator)
                        //dialogFilter();
                    } else {
                        RestApiStringCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.RC_GETPOHISTORYBYID, id, onFragmentCommunicator)
                    }
                }
            }
    
            override fun onVenderComparision(id: String?, type: String?) {
                if (id != "" && id != null) {
                    RestApiStringCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETVENDERCOMPARISIONFROMPO, id, onFragmentCommunicator)
                }
            }
        })
    }
*/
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
        val spinnerAdapter = SpinnerAdapter1(activity, R.layout.textcenter, popupLstItems)
        listView!!.adapter = spinnerAdapter
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        hidePopup!!.startAnimation(bottomUp)
        hidePopup!!.visibility = View.VISIBLE
    }

    private fun setEnabled() {
        txt_workflow!!.isEnabled = true
        txt_dept!!.isEnabled = true
        // txt_project_Name.setEnabled(true);
        // txt_Vender.setEnabled(true);
        edt_purchase_order_no!!.isEnabled = true
    }

    private fun setDisabled() {
        txt_workflow!!.isEnabled = false
        txt_dept!!.isEnabled = false
        edt_purchase_order_no!!.isEnabled = false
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

    fun hideKeyboard() {
        val view = context?.currentFocus
        if (view != null) {
            val imm = context?.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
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
        } catch (e: Exception) {
            Log.v("error", e.message.toString())
            //java.lang.IllegalArgumentException: Failed to find configured root that contains /data/data/com.aurionpro.gsg_ipms/app_Pictures/SIAS/REPORT_PRODUCT/myname1.pdf
        }
    }

    override fun onCategoryClicked(poid: String?, param: String?) {
        if (poid != "" && poid != null) {
            // Utility.showOverlay(context.getSupportFragmentManager());
            // RestApiStringCall.getInstance().postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETPURCHASEORDERINFO, poid, onFragmentCommunicator);
        }
    }

    override fun onCategoryClicked(o: Any?) {
        val masterSearch1 = o as SearchPOListdto?
        val poid = masterSearch1!!.entityId
        val PoRcFlag = "PO"
        val taskId = ""
        val ApprovalLevel = "PO TEAM" // it show PO TEAM because in PO module does not show Approved/Reject button
        val taskCount = "" //masterSearch1.getTaskCount();
        if (poid == 0) {
            return
        }
        
        val i = Intent(context, PODetailActivity::class.java)
        i.putExtra("poid", poid)
        i.putExtra("PoRcFlag", PoRcFlag)
        i.putExtra("taskId", taskId)
        i.putExtra("ApprovalLevel", ApprovalLevel)
        i.putExtra("taskCount", taskCount)
        startActivityForResult(i, 0)
    }

    override fun onItemAction(masterSearch1: Any?) {}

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

        // TODO: Rename and change types and number of parameters
        fun newInstance(param1: String?, param2: String?): PurchaseOrderFragment {
            val fragment = PurchaseOrderFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }

        private const val Attach = "Attachment"
    }
}