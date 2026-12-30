package com.aurionpro.gsg_ipms.ui.rate_contract.ui

import android.annotation.SuppressLint
import android.app.Activity
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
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
import androidx.fragment.app.Fragment
import android.widget.AdapterView.OnItemClickListener
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.android.volley.Request
import com.aurionpro.gsg_ipms.AttachmentActivity
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.RateContractAdapter
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentRateContractBinding
import com.aurionpro.gsg_ipms.interfaces.AttachmentEventListner
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.interfaces.SortAlertEventInterface1
import com.aurionpro.gsg_ipms.model.detartment.Departmentdto
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.model.rc.RCResultdto
import com.aurionpro.gsg_ipms.model.rc.RContractdto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.model.vendorparty.AllpartyvenderDto
import com.aurionpro.gsg_ipms.model.view_rc.ViewRCDto
import com.aurionpro.gsg_ipms.model.viewpo.ViewPodto
import com.aurionpro.gsg_ipms.model.viewpo.WorkFlowHistoryDto
import com.aurionpro.gsg_ipms.model.viewpo.WorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.network.*
import com.aurionpro.gsg_ipms.network.RestApiJsonCall.Companion.instance
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.pdf_task.ProductListAllPDF
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.po_rc_details.ui.PODetailActivity
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.ui.rate_contract.data.request.RCRequest
import com.aurionpro.gsg_ipms.ui.rate_contract.repository.AddRateContractRepository
import com.aurionpro.gsg_ipms.ui.rate_contract.viewmodel.RateContractViewModel
import com.aurionpro.gsg_ipms.ui.rate_contract.viewmodel.ViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.utility.*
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

class RateContractFragment : BaseFragment(), View.OnClickListener, ExtendedCategoryItemClickListener {

    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var txt_dept: TextView? = null
    private var txt_projectname: TextView? = null
    private var txt_vender: TextView? = null
    private var txt_fromdate: TextView? = null
    private var txt_todate: TextView? = null
    private var btnCancel: TextView? = null
    private var txtsort: TextView? = null
    private var txt_clear: TextView? = null
    private var isProjectname = false
    private var isVender = false
    private var isDept = false
    private var listView: ListView? = null
    private var hidePopup: LinearLayout? = null
    private var layout_filters: LinearLayout? = null
    private var layout_list: LinearLayout? = null
    private var layout_nodata_found: LinearLayout? = null
    private var btnApply: Button? = null
    private var context: MainActivity? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var recycleviewsearch: RecyclerView? = null
    private var mAdapter: RateContractAdapter? = null
    private var taskmasterdatas: MutableList<RCResultdto>? = null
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

    //ConsumerProfile consumerProfile;
    var bottomDown: Animation? = null
    private val productListAllPDF: ProductListAllPDF? = null
    private val radioButton: RadioButton? = null
    private val invoiceToAddress = false
    private val billToAddress = false
    private val shipToAddress = false
    private var viewPodtoresponse1: ViewRCDto? = null
    private val dialog: Dialog? = null
    private lateinit var workFlowHistoryResultDtos: List<WorkFlowHistoryResultDto>
    private var mListener: OnFragmentInteractionListener? = null
    private var mSwipeRefreshLayout: SwipeRefreshLayout? = null
    private var stop_touch: View? = null
    private var layout_sizeCount: RelativeLayout? = null
    private var sort_linear: RelativeLayout? = null
    var sortArr1 = arrayOf<String>()
    private var selectedRadio = ""
    private var sortBy = ""
    private lateinit var rateContractViewModel: RateContractViewModel
	private lateinit var binding : FragmentRateContractBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRateContractBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        context = activity as? MainActivity
        context?.supportActionBar?.title = Constant.TITLE_RATE_CONTRACT
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        initView(view)
    }

    @SuppressLint("WrongConstant")
    private fun initView(view: View?) {
        mSwipeRefreshLayout = view?.findViewById<View>(R.id.swipeRefreshLayout) as SwipeRefreshLayout
        progress = view?.findViewById<View>(R.id.progress) as ProgressBar
        recycleviewsearch = view?.findViewById<View>(R.id.recycleviewsearch) as RecyclerView
        txt_dept = view?.findViewById<View>(R.id.txt_dept) as TextView
        //  txt_workflow = (TextView) view?.findViewById(R.id.txt_workflow);
        txt_projectname = view?.findViewById<View>(R.id.txt_projectname) as TextView
        txt_vender = view?.findViewById<View>(R.id.txt_vender) as TextView
        txt_clear = view?.findViewById<View>(R.id.txt_clear) as TextView
        txt_fromdate = view?.findViewById<View>(R.id.txt_fromdate) as TextView
        txt_todate = view?.findViewById<View>(R.id.txt_todate) as TextView
        txtsort = view?.findViewById<View>(R.id.txtsort) as TextView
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
        stop_touch = view?.findViewById(R.id.stop_touch) as View
        layout_sizeCount = view?.findViewById<View>(R.id.layout_sizeCount) as RelativeLayout
        stop_touch = view?.findViewById(R.id.stop_touch) as View
        stop_touch!!.setOnClickListener(this)
        sort_linear = view?.findViewById<View>(R.id.sortLinear) as RelativeLayout
        sortArr1 = arrayOf(getString(R.string.sortby_rc_number), getString(R.string.sortby_contract_date),
                getString(R.string.sortby_Department_Name), getString(R.string.sortby_project),
                getString(R.string.sortby_workflow), getString(R.string.sortby_aproval_status))
        selectedRadio = sortArr1[0]
        sortBy = Constant.ASC
        stop_touch!!.setOnClickListener(this)
        txt_dept!!.setOnClickListener(this)
        txtsort!!.setOnClickListener(this)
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
            if (isVender || isProjectname || isDept) {
                selectedListItem1 = spinnerList[position]
            } else {
                selectedListItem = salutationList[position]
            }
            setEnabled()
            if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
                if (isDept) {
                    txt_dept!!.text = selectedListItem1!!.showText.toString()
                    txt_dept!!.hint = selectedListItem1!!.passText
                } else if (isProjectname) {
                    txt_projectname!!.text = selectedListItem1!!.showText.toString()
                    txt_projectname!!.hint = selectedListItem1!!.passText
                } else if (isVender) {
                    txt_vender!!.text = selectedListItem1!!.showText.toString()
                    // if (Validate.notEmpty(selectedListItem1.getPassText())) {
                    txt_vender!!.hint = selectedListItem1!!.passText
                }
            }
            hidePopup!!.startAnimation(bottomDown)
            hidePopup!!.visibility = View.INVISIBLE
        }
        mSwipeRefreshLayout!!.setOnRefreshListener { // Refresh items
            refreshItems()
        }
        val addRatecontractRepository=AddRateContractRepository(requireActivity())
        val viewmodelproviderfactory =ViewModelProviderFactory(requireActivity(),addRatecontractRepository)
        rateContractViewModel = ViewModelProvider(this,viewmodelproviderfactory).get(RateContractViewModel::class.java)
        
        requiredApiResponse
        
    
        rateContractViewModel.common.observe(viewLifecycleOwner, androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                
                    if (response.data?.api == ApiRequestReferralCode.PROJECTSNAME) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                projectnameList.clear()
                                projectnameList.addAll(list)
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
                    } else if (response.data?.api == ApiRequestReferralCode.GEALLRATECONTRACT) {
                        val rContractdto = response.data?.rcontractdto
                        if (rContractdto != null) {
                            if (rContractdto != null) {
    
                                try {
                                    try {
                                       // val gson = Gson()
                                       // rContractdto = gson.fromJson(jobject.toString(), RContractdto::class.java)
                                        searchCount = rContractdto.totalElements
                                        Total_page = if (searchCount % Constant.PAGE_SIZE != 0) {
                                            searchCount / Constant.PAGE_SIZE + 1
                                        } else {
                                            searchCount / Constant.PAGE_SIZE
                                        }
                                        txtsearchresult_size!!.text = Constant.total_count + searchCount
                                        rcResultdtoArrayList = rContractdto.content
                                    } catch (e: Exception) {
                                        e.printStackTrace()
                                        searchCount = 0
                                    }
                                    if (rcResultdtoArrayList.size > 0) {
                                        taskmasterdatas!!.addAll(rcResultdtoArrayList)
                                        sort(selectedRadio, sortBy)
                                        mAdapter!!.notifyDataSetChanged()
                                        onItemsLoadComplete()
                                    } else {
                                        txtsearchresult_size!!.text = Constant.total_count + searchCount
                                        layout_filters!!.visibility = View.GONE
                                        layout_list!!.visibility = View.GONE
                                        layout_sizeCount!!.visibility = View.VISIBLE
                                        recycleviewsearch!!.isEnabled = false
                                        layout_nodata_found!!.visibility = View.VISIBLE
                                    }
                                } catch (e: NumberFormatException) {
                                } catch (e: JsonIOException) {
                                    Utility.hideOverlay(fragmentManager)
                                }
                               
                            }
                        }
                        
                    }
                }
                is Resource1.Error -> {
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                    ErrorResponseCommonFile(requireActivity(),response.errorData,response.message,requireActivity().supportFragmentManager)
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(requireActivity().supportFragmentManager)
                }
            }
        })
    }

    private fun refreshItems() {
        mSwipeRefreshLayout!!.isRefreshing = true
        mSwipeRefreshLayout!!.isEnabled = false
        taskmasterdatas = ArrayList()
        val jsonObject = ApiHandler.allRateContractInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, edt_purchase_order_no!!.text.toString(), txt_dept!!.hint.toString() + "", txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "", txt_fromdate!!.text.toString(), txt_todate!!.text.toString())
       //  instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GEALLRATECONTRACT, jsonObject, onFragmentCommunicator, fragmentManager)
        val gson = Gson()
        var rcRequst = RCRequest()
        rcRequst = gson.fromJson(jsonObject.toString(), RCRequest::class.java)
        rateContractViewModel.callRCSearchAPI(PageNo, Constant.PAGE_SIZE,rcRequst)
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
            taskmasterdatas = ArrayList()
            mAdapter = RateContractAdapter(requireActivity(), taskmasterdatas!!, this)
            recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }
    /*consumerProfile.getId()*/

    private val requiredApiResponse: Unit
        private get() {
            rateContractViewModel.callRCCreationAPIs()
            /*val jsonObject1 = JSONObject()
            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETDEPARTMENT, "", null, onFragmentCommunicator, fragmentManager)
            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETALLPARTY, "", null, onFragmentCommunicator, fragmentManager)
            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.PROJECTSNAME, "", null, onFragmentCommunicator, fragmentManager)
            val jsonObject = ApiHandler.allRateContractInput(PageNo, Constant.PAGE_SIZE, "" *//*consumerProfile.getId()*//*, "", "", "", "", "", "")
            RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GEALLRATECONTRACT, jsonObject, onFragmentCommunicator, fragmentManager)
*/
        
        }

    private fun fetchdeta() {
        progress!!.visibility = View.VISIBLE
        Handler().postDelayed({ //  Utility.showOverlay(context.getSupportFragmentManager());
            val jsonObject = ApiHandler.allRateContractInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, edt_purchase_order_no!!.text.toString(), txt_dept!!.hint.toString() + "", txt_projectname!!.hint.toString() + "", txt_vender!!.hint.toString() + "", txt_fromdate!!.text.toString(), txt_todate!!.text.toString())
          //  instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GEALLRATECONTRACT, jsonObject, onFragmentCommunicator, fragmentManager)
            val gson = Gson()
            var rcRequst = RCRequest()
            rcRequst = gson.fromJson(jsonObject.toString(), RCRequest::class.java)
            rateContractViewModel.callRCSearchAPI(PageNo, Constant.PAGE_SIZE,rcRequst)
            progress!!.visibility = View.GONE
        }, 500)
    }

    // TODO: Rename method, update argument and hook method into UI event
    fun onButtonPressed(uri: Uri?) {
        if (mListener != null) {
            mListener!!.onFragmentInteraction(uri)
        }
    }

    /*@Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnFragmentInteractionListener) {
            mListener = (OnFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnFragmentInteractionListener");
        }
    }*/
    override fun onDetach() {
        super.onDetach()
        mListener = null
    }

    private fun sortRCNo(sorting: String) {
        try {
            if (sorting.equals(Constant.DESC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    if (rhs.rateContractNo == null) {
                        return@Comparator if (lhs.rateContractNo == null) 0 else -1
                    }
                    if (lhs.rateContractNo == null) {
                        1
                    } else rhs.rateContractNo.compareTo(lhs.rateContractNo)
                    // return lhs.getRateContractNo().compareTo(rhs.getRateContractNo());
                })
            } else {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    if (lhs.rateContractNo == null) {
                        return@Comparator if (rhs.rateContractNo == null) 0 else -1
                    }
                    if (rhs.rateContractNo == null) {
                        1
                    } else lhs.rateContractNo.compareTo(rhs.rateContractNo)
                })
            }
        } catch (e: Exception) {
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByDept(sorting: String) {
        try {
            if (sorting.equals(Constant.DESC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    if (rhs.departmentName == null) {
                        return@Comparator if (lhs.departmentName == null) 0 else -1
                    }
                    if (lhs.departmentName == null) {
                        1
                    } else rhs.departmentName.compareTo(lhs.departmentName)
                })
                mAdapter!!.notifyDataSetChanged()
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
        } catch (e: Exception) {
        }
    }

    private fun sortByProjectName(sorting: String) {
        try {
            if (sorting.equals(Constant.DESC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    if (rhs.accName == null) {
                        return@Comparator if (lhs.accName == null) 0 else -1
                    }
                    if (lhs.accName == null) {
                        1
                    } else rhs.accName.compareTo(lhs.accName)
                    // return lhs.getAccName().compareTo(rhs.getAccName());
                })
            } else {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs -> //  return rhs.getAccName().compareTo(lhs.getAccName());
                    if (lhs.accName == null) {
                        return@Comparator if (rhs.accName == null) 0 else -1
                    }
                    if (rhs.accName == null) {
                        1
                    } else lhs.accName.compareTo(rhs.accName)
                })
            }
        } catch (e: Exception) {
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByApprovalStatus(sorting: String) {
        try {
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
                    //return rhs.getApprovalStatus().compareTo(lhs.getApprovalStatus());
                })
            }
        } catch (e: Exception) {
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortBycontractDate(sorting: String) {
        try {
            if (sorting.equals(Constant.DESC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    val dateFormat = SimpleDateFormat("dd/MM/yyyy")
                    try {
                        val d1 = lhs.contractDate
                        val d2 = rhs.contractDate
                        return@Comparator if (d1 > d2) -1 else if (d1 > d2) 1 else 0 //-1 d2-d1,1 d1-d2, 0 d1 =d2
                        /*Return 0 means o1 equals to o2.
                                      Return negative int means o1 less than o2.
                                      Return positive int means o1 greater than o2.*/
                        // return dateFormat.parse(lhs.getContractDate()).compareTo(dateFormat.parse(rhs.getContractDate()));
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                    0
                })
            } else {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    val dateFormat = SimpleDateFormat("dd/MM/yyyy")
                    try {
                        val d1 = lhs.contractDate
                        val d2 = rhs.contractDate
                        return@Comparator if (d1 < d2) -1 else if (d1 < d2) 1 else 0 //-1 d2-d1,1 d1-d2, 0 d1 =d2
                        /*Return 0 means o1 equals to o2.
                                      Return negative int means o1 less than o2.
                                      Return positive int means o1 greater than o2.*/
                        // return dateFormat.parse(lhs.getContractDate()).compareTo(dateFormat.parse(rhs.getContractDate()));
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                    0
                })
            }
        } catch (e: Exception) {
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByWorkFlow(sorting: String) {
        try {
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
                    // return rhs.getWorkflowName().compareTo(lhs.getWorkflowName());
                })
            }
        } catch (e: Exception) {
        }
        mAdapter!!.notifyDataSetChanged()
    }

    override fun onClick(view: View) {
        when (view.id) {
            R.id.txtsort -> {
                sortBy = if (sortBy.equals(Constant.ASC, ignoreCase = true)) Constant.DESC else Constant.ASC
                sort(selectedRadio, sortBy)
            }
            R.id.txt_dept -> {
                Log.i("txt_dept ", "txt_dept$departmentdto")
                setDisabled()
                isProjectname = false
                isVender = false
                isDept = true
                popup_header!!.text = Constant.hint_serach_by_po_status
                popup_header!!.text = "Department"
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
                     //   Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                     //   RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.PROJECTSNAME, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.txt_projectname -> {
                setDisabled()
                isProjectname = true
                isVender = false
                isDept = false
                popup_header!!.text = Constant.hint_Search_by_project
                popup_header!!.text = "Project Name"
                spinnerList = ArrayList()
                try {
                    if (projectnameList.size > 0) {
                        var i = 0
                        while (i < projectnameList.size) {
                            val dto = spinnerDto()
                            dto.showText = projectnameList[i].selectionvalue
                            dto.passText = projectnameList[i].selectionid
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    } else {
                      //  Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                       // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.PROJECTSNAME, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.txt_vender -> {
                setDisabled()
                isProjectname = false
                isVender = true
                isDept = false
                popup_header!!.text = Constant.hint_Search_by_vender
                popup_header!!.text = "Vender Name"
                spinnerList = ArrayList()
                try {
                    if (partyList.size > 0) {
                        var i = 0
                        while (i < partyList.size) {
                            val dto = spinnerDto()
                            dto.showText = partyList[i].selectionvalue
                            dto.passText = partyList[i].selectionid
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    } else {
                      //  Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETALLPARTY, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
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
                if (fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true) || !fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && !todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true)) {
                    closeFilter()
                    val jsonObject = ApiHandler.allRateContractInput(PageNo, Constant.PAGE_SIZE, "" /*consumerProfile.getId()*/, purchaseOrderNo, dept, projectName, vendorName, fromdate, todate)
                    val gson = Gson()
                    var rcRequst = RCRequest()
                    rcRequst = gson.fromJson(jsonObject.toString(), RCRequest::class.java)
                    rateContractViewModel.callRCSearchAPI(PageNo, Constant.PAGE_SIZE,rcRequst)
                     //instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.GEALLRATECONTRACT, jsonObject, onFragmentCommunicator, fragmentManager)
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

                val sortLay = Utility.addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1{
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
            R.id.txt_clear -> {
                sort_linear!!.removeAllViews()
                sortBy = Constant.ASC
                selectedRadio = sortArr1[0]
                val sortLay = Utility.addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1{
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
                txt_fromdate!!.text = ""
                txt_todate!!.text = ""
                txt_dept!!.hint = Constant.hint_Search_by_Department
                txt_projectname!!.hint = Constant.hint_Search_by_project
                txt_vender!!.hint = Constant.hint_Search_by_vender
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
        when (radio) {
            getString(R.string.sortby_rc_number) -> {
                sortRCNo(sortingBy)
            }
            getString(R.string.sortby_contract_date) -> {
                sortBycontractDate(sortingBy)
            }
            getString(R.string.sortby_Department_Name) -> {
                sortByDept(sortingBy)
            }
            getString(R.string.sortby_project) -> {
                sortByProjectName(sortingBy)
            }
            getString(R.string.sortby_workflow) -> {
                sortByWorkFlow(sortingBy)
            }
            getString(R.string.sortby_aproval_status) -> {
                sortByApprovalStatus(sortingBy)
            }
        }
        selectedRadio = radio
        sortBy = sortingBy
        txtsort!!.text = sortBy
    }

    var projectnameParentDto: ProjectnameParentDto? = null
    var allpartyvenderDto: AllpartyvenderDto? = null
    lateinit var rContractdto: RContractdto
    var departmentdto: Departmentdto? = null
    lateinit var workFlowHistoryDto: WorkFlowHistoryDto
    //var DeptList: MutableList<Common> = ArrayList()
    private var partyList: MutableList<Common> = ArrayList()
    private var DeptList: MutableList<Common> = ArrayList()
    var projectnameList: MutableList<Common> = ArrayList()
    var rcResultdtoArrayList: List<RCResultdto> = ArrayList()
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
           /* when (api) {
                ApiRequestReferralCode.PROJECTSNAME -> try {
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    projectnameList = gson.fromJson(jsonArray.toString(), userListType)
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    Utility.hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETDEPARTMENT -> try {
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    DeptList = gson.fromJson(jsonArray.toString(), userListType)
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    Utility.hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETALLPARTY -> try {
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    partyList = gson.fromJson(jsonArray.toString(), userListType)
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    Utility.hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GEALLRATECONTRACT -> {
                    try {
                        // if (jobject.getString(ApiConstant.STATUS).equalsIgnoreCase("SUCCESS")) {
                        *//* Gson gson = new Gson();
                            rContractdto = gson.fromJson(String.valueOf(jobject), RContractdto.class);*//*
                        try {
                            try {
                                val gson = Gson()
                                rContractdto = gson.fromJson(jobject.toString(), RContractdto::class.java)
                                searchCount = rContractdto.totalElements
                                Total_page = if (searchCount % Constant.PAGE_SIZE != 0) {
                                    searchCount / Constant.PAGE_SIZE + 1
                                } else {
                                    searchCount / Constant.PAGE_SIZE
                                }
                                txtsearchresult_size!!.text = Constant.total_count + searchCount
                                rcResultdtoArrayList = rContractdto.content
                            } catch (e: Exception) {
                                e.printStackTrace()
                                searchCount = 0
                            }
                           if (rcResultdtoArrayList.size > 0) {
                                taskmasterdatas!!.addAll(rcResultdtoArrayList)
                                sort(selectedRadio, sortBy)
                                mAdapter!!.notifyDataSetChanged()
                                onItemsLoadComplete()
                            } else {
                                txtsearchresult_size!!.text = Constant.total_count + searchCount
                                layout_filters!!.visibility = View.GONE
                                layout_list!!.visibility = View.GONE
                                layout_sizeCount!!.visibility = View.VISIBLE
                                recycleviewsearch!!.isEnabled = false
                                layout_nodata_found!!.visibility = View.VISIBLE
                            }
                        } catch (e: NumberFormatException) {
                        } catch (e: JsonIOException) {
                            Utility.hideOverlay(fragmentManager)
                        }
                        
                    } catch (e: JsonIOException) {
                        e.printStackTrace()
                        Utility.hideOverlay(fragmentManager)
                    }
                    Utility.hideOverlay(context!!.supportFragmentManager)
                }
                ApiRequestReferralCode.GET_RCPURCHASEORDERINFO -> {
                    Log.i("Dashboard Activity", "Dashboard Activity Response::>>> $jobject")
                    Utility.hideOverlay(context!!.supportFragmentManager)
                    val isCreates = BooleanArray(1)
                    try {
                        val jsonObject = JSONObject(response_info)
                        if (jsonObject.has("status")) {
                            val gson = Gson()
                            viewPodtoresponse1 = gson.fromJson(response_info, ViewRCDto::class.java)
                            if (Constant.clickevent == 1) {
                               // callAttachmentDialog(null, viewPodtoresponse1)
                            } else {
                                GeneratePdf()
                            }
                        }
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                }
                ApiRequestReferralCode.RC_GETPOHISTORYBYID -> {
                    Utility.hideOverlay(fragmentManager)
                    try {
                        ///json response is same as GETPOHISTORYBYID only instead of poId replace rcId
                        val jsonObject = JSONObject(response_info)
                        if (jsonObject.getString(ApiConstant.STATUS).equals("SUCCESS", ignoreCase = true)) {
                            val gson = Gson()
                            workFlowHistoryDto = gson.fromJson(jsonObject.toString(), WorkFlowHistoryDto::class.java)
                            //
                            workFlowHistoryResultDtos = workFlowHistoryDto.searchResults
                            Utility.dialogWorkFlowHistoryList(context,  workFlowHistoryResultDtos)
                        } else {
                        }
                    } catch (e: JsonIOException) {
                        Utility.hideOverlay(fragmentManager)
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                }
            }*/
        }

        override fun OnComminicateErrorListner(api: ApiRequestReferralCode?, jsonObject: JSONObject?, response_info: String?) {
            try {
                if (jsonObject!!.has("status")) {
                    if (jsonObject.has("message")) {
                        Utility.showToastOverlay(requireActivity().supportFragmentManager, jsonObject.getString("message"), R.mipmap.error_icon)
                    }
                } else if (jsonObject.has("statusCode")) {
                    val jsonArray = JSONArray(jsonObject.getString("errorDetail"))
                    if (jsonArray is JSONArray) {
                        var errors = ""
                        for (i in 0 until jsonArray.length()) {
                            errors += jsonArray[i].toString()
                        }
                        Utility.showToastOverlay(requireActivity().supportFragmentManager, errors, R.mipmap.error_icon)
                    } else {
                        Utility.showToastOverlay(requireActivity().supportFragmentManager, jsonObject.getString("errorDetail"), R.mipmap.error_icon)
                    }
                } else {
                    Utility.showToastOverlay(requireActivity().supportFragmentManager, response_info, R.mipmap.error_icon)
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }
    }

   /* private fun callAttachmentDialog(viewPodto: ViewPodto?, viewRCDto: ViewRCDto?) {
        Utility.dialogAnaxtureAttachment(context, viewPodto, viewRCDto, object : AttachmentEventListner {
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
                //vender comparision is not for RC
                *//*if (!(id.equals("")) && (id != null)) {
                    RestApiStringCall.getInstance().postServerJsonResponse(Request.Method.POST, context, LOGOUT, id, null);
                }*//*
            }
        })
    }*/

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

    private fun setEnabled() {
        // txt_workflow.setEnabled(true);
        txt_dept!!.isEnabled = true
        // txt_project_Name.setEnabled(true);
        // txt_Vender.setEnabled(true);
        edt_purchase_order_no!!.isEnabled = true
    }

    private fun setDisabled() {
        //  txt_workflow.setEnabled(false);
        txt_dept!!.isEnabled = false
        //  txt_project_Name.setEnabled(false);
        // txt_Vender.setEnabled(false);
        edt_purchase_order_no!!.isEnabled = false
    }

    private fun GeneratePdf() {
        Thread {
            Utility.showOverlay(context?.supportFragmentManager)
            val isCreates1 = ProductListAllPDF.instance.createPDFRC(requireActivity(), "pdfname", viewPodtoresponse1!!)
            Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
            Utility.hideOverlay(context?.supportFragmentManager)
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
            val dir = File(context?.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss")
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
            //RestApiStringCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GET_RCPURCHASEORDERINFO, poid, onFragmentCommunicator)
        }
    }

    override fun onItemAction(masterSearch1: Any?) {}
    override fun onCategoryClicked(o: Any?) {
        val masterSearch1 = o as RCResultdto

        // String poid =masterSearch1.getEntityId()+"";
        val poid = masterSearch1.entityId
        val PoRcFlag = "RC"
        val taskId = ""
        val ApprovalLevel = "PO TEAM" // it show PO TEAM because in PO module does not show Approved/Reject button
        val taskCount = "" //masterSearch1.getTaskCount();
        if (poid == 0) {
            return
        }
        //if (!(poid.equals("")) && (poid != null)) {
        val i = Intent(context, PODetailActivity::class.java)
        i.putExtra("poid", poid)
        i.putExtra("PoRcFlag", PoRcFlag)
        i.putExtra("taskId", taskId)
        i.putExtra("ApprovalLevel", ApprovalLevel)
        i.putExtra("taskCount", taskCount)
        startActivityForResult(i, 0)
        //startActivity(i);

        //  }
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

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment PurchaseOrderFragment.
         */
        // TODO: Rename and change types and number of parameters
        fun newInstance(param1: String?, param2: String?): RateContractFragment {
            val fragment = RateContractFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }

        private const val Attach = "Attachment"
    }
}