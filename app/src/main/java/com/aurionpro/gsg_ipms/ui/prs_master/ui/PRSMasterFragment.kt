package com.aurionpro.gsg_ipms.ui.prs_master.ui

import android.annotation.SuppressLint
import android.app.DatePickerDialog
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
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.aurionpro.gsg_ipms.AttachmentActivity
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.PRSMasterAdapter
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentPsrMasterBinding
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.interfaces.SortAlertEventInterface1
import com.aurionpro.gsg_ipms.model.prs.*
import com.aurionpro.gsg_ipms.model.spinnerDto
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
import com.aurionpro.gsg_ipms.ui.prs_master.viewmodel.ViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.purchase_order.data.request.PoRequest
import com.aurionpro.gsg_ipms.utility.Resource
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.addSortToFilter
import com.aurionpro.gsg_ipms.utility.Utility.dialogPRSWorkFlowHistoryList
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

class PRSMasterFragment : Fragment(), View.OnClickListener, CategoryItemClickListener {
    // TODO: Rename and change types of parameters
    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private val workFlowHistoryResultDtos: List<PRSWorkFlowHistoryResultDto>? = null
    private var txt_fromdate: TextView? = null
    private var txt_todate: TextView? = null
    private var btnCancel: TextView? = null
    private var txtsort: TextView? = null
    private var txt_clear: TextView? = null
    private var hidePopup: LinearLayout? = null
    private var layout_filters: LinearLayout? = null
    private var layout_list: LinearLayout? = null
    private var layout_nodata_found: LinearLayout? = null
    private var btnApply: Button? = null
    private var context: MainActivity? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var recycleviewsearch: RecyclerView? = null
    private var mAdapter: PRSMasterAdapter? = null
    private var prsSearchResultDtos: MutableList<PRSSearchResultDto>? = null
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
    private var edt_search_prs_no /*, edt_search_by_asset*/: EditText? = null
    private var PageNo = 1
    private var searchCount = 1
    private var Total_page = 0

    /* private String selectedListItem = "";
     private spinnerDto selectedListItem1;*/
    var consumerProfile: ConsumerProfile? = null
    var bottomDown: Animation? = null
    private var dialog: Dialog? = null
    private val prsViewDto: PRSViewDto? = null

    /* private CategoryDto categoryDto, subcategoryDto;*/
    private var mListener: OnFragmentInteractionListener? = null

    /* private String CategoryName, subCategoryName;*/
    private var stop_touch: View? = null
    private var layout_sizeCount: RelativeLayout? = null
    private var sort_linear: RelativeLayout? = null
    var sortArr1 = arrayOf<String>()
    private var selectedRadio = ""
    private var sortBy = ""
    private  lateinit var prsviewModel: PRSMasterViewModel
	private lateinit var binding : FragmentPsrMasterBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPsrMasterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        context = activity as? MainActivity
        context?.supportActionBar?.title = Constant.TITLE_PRS_MASTER
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        initView(view)
    }
    @SuppressLint("WrongConstant")
    private fun initView(view: View?) {
        progress = view?.findViewById<View>(R.id.progress) as ProgressBar
        recycleviewsearch =  view?.findViewById<View>(R.id.recycleviewsearch) as RecyclerView

         txt_clear =  view?.findViewById<View>(R.id.txt_clear) as TextView
        txt_fromdate =  view?.findViewById<View>(R.id.txt_fromdate) as TextView
        txt_todate =  view?.findViewById<View>(R.id.txt_todate) as TextView
        txtsort =  view?.findViewById<View>(R.id.txtsort) as TextView
        popup_header =  view?.findViewById<View>(R.id.popup_header) as TextView
        cancel =  view?.findViewById<View>(R.id.cancel) as ImageView
        confirm =  view?.findViewById<View>(R.id.confirm) as ImageView
        // listView = (ListView)  view?.findViewById(R.id.popup_list);
        hidePopup =  view?.findViewById<View>(R.id.hidePopup) as LinearLayout
        layout_nodata_found =  view?.findViewById<View>(R.id.layout_nodata_found) as LinearLayout
        btnApply =  view?.findViewById<View>(R.id.btnApply) as Button
        btnCancel =  view?.findViewById<View>(R.id.btnCancel) as TextView
        txtsearchresult_size =  view?.findViewById<View>(R.id.txtsearchresult_size) as TextView
        txtfilter =  view?.findViewById<View>(R.id.txtfilter) as TextView
        layout_filters =  view?.findViewById<View>(R.id.layout_filters) as LinearLayout
        layout_list =  view?.findViewById<View>(R.id.layout_list) as LinearLayout
        stop_touch =  view?.findViewById(R.id.stop_touch) as View
        layout_sizeCount =  view?.findViewById<View>(R.id.layout_sizeCount) as RelativeLayout
        stop_touch =  view?.findViewById(R.id.stop_touch) as View
        stop_touch!!.setOnClickListener(this)
        sort_linear =  view?.findViewById<View>(R.id.sortLinear) as RelativeLayout
        sortArr1 = arrayOf(getString(R.string.sortby_prsNo), getString(R.string.sortby_po_number),
                getString(R.string.sortby_IssueChequeTo), getString(R.string.sortby_Invoice_No),
                getString(R.string.sortby_aproval_status))
        selectedRadio = sortArr1[0]
        sortBy = Constant.ASC
        stop_touch!!.setOnClickListener(this)
       txt_clear!!.setOnClickListener(this)
        txt_fromdate!!.setOnClickListener(this)
        txt_todate!!.setOnClickListener(this)
        btnCancel!!.setOnClickListener(this)
        btnApply!!.setOnClickListener(this)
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
        val addPRSMasterRepository = AddPRSMasterRepository(requireActivity())
        val viewmodelproviderfactory = ViewModelProviderFactory(requireActivity(),addPRSMasterRepository)
        prsviewModel = ViewModelProvider(this,viewmodelproviderfactory).get(PRSMasterViewModel::class.java)
        
        requiredApiResponse
    
        prsviewModel.common.observe(viewLifecycleOwner, androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                
                    if (response.data?.api == ApiRequestReferralCode.GETPRSVIEW) {
                        val poobj = response.data?.prsViewResultDto
                        if (poobj != null) {
                            if (poobj != null) {
                                try {
                                    // val gson = Gson()
                                    //val userListType = object : TypeToken<ArrayList<PRSViewResultDto?>?>() {}.type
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
                                    //val gson = Gson()
                                    //val userListType = object : TypeToken<ArrayList<PRSWorkFlowHistoryResultDto?>?>() {}.type
                                    WorkFlowHistoryList = poobj//gson.fromJson(jsonArray.toString(), userListType)
                                    dialogPRSWorkFlowHistoryList(requireContext(), WorkFlowHistoryList!!)
                                } catch (e: JsonIOException) {
                                    hideOverlay(fragmentManager)
                                }
                            }
                        }
                        // Log.d("TAG", "onViewCreated: Response $list")
                    }
                    else if (response.data?.api == ApiRequestReferralCode.GETALL_PRSSEARCH) {
                        val poobj = response.data?.prssearchdto
                        if (poobj != null) {
                            if (poobj != null) {
                                try {
                                    try {
                                        Log.d("Observer","GETALL_SEARCH")
                                        //val gson = Gson()
                                        //PrsSearchDto1 = gson.fromJson(jobject.toString(), PRSSearchDto::class.java)
                                        searchCount = poobj.totalElements
                                        Total_page = if (searchCount % Constant.PAGE_SIZE != 0) {
                                            searchCount / Constant.PAGE_SIZE + 1
                                        } else {
                                            searchCount / Constant.PAGE_SIZE
                                        }
                                        txtsearchresult_size!!.text = Constant.total_count + searchCount
                                        PrsSearchDto = poobj.content
                                    } catch (e: Exception) {
                                        e.printStackTrace()
                                        searchCount = 0
                                    }
                                    if (PrsSearchDto.size > 0) {
                                        prsSearchResultDtos!!.addAll(PrsSearchDto)
                                        sort(selectedRadio, sortBy)
                                        mAdapter!!.notifyDataSetChanged()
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
                                    hideOverlay(fragmentManager)
                                }
                            }
                        }
                        // Log.d("TAG", "onViewCreated: Response $list")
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

    private val list: Unit
        private get() {
            prsSearchResultDtos = ArrayList()
            mAdapter = PRSMasterAdapter(requireActivity(), prsSearchResultDtos!!, this, Constant.F_TAG_TICKET_DETAILS)
            recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }
    private val requiredApiResponse: Unit
        private get() {
            val jsonObject = ApiHandler.PRSSearchInput(PageNo, Constant.PAGE_SIZE, "", "", "")
            val gson = Gson()
            val prsRequst = gson.fromJson(jsonObject.toString(), PRSRequest::class.java)
            prsviewModel.callPRSSearchAPI(PageNo,Constant.PAGE_SIZE,prsRequst)
           // val jsonObject = ApiHandler.PRSSearchInput(PageNo, Constant.PAGE_SIZE, "", "", "")
          //  RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALL_PRSSEARCH, jsonObject, onFragmentCommunicator, fragmentManager)
        }
 private fun fetchdeta() {
        progress!!.visibility = View.VISIBLE
        Handler().postDelayed({
            try {
                val prsNo = edt_search_prs_no?.text.toString()
                val fromdate = txt_fromdate!!.text.toString()
                val todate = txt_todate!!.text.toString()
                //  Utility.showOverlay(context.getSupportFragmentManager());
                val jsonObject = ApiHandler.PRSSearchInput(PageNo, Constant.PAGE_SIZE, prsNo, fromdate, todate)
                val gson = Gson()
                val prsRequst = gson.fromJson(jsonObject.toString(), PRSRequest::class.java)
                prsviewModel.callPRSSearchAPI(PageNo, Constant.PAGE_SIZE, prsRequst)
    
                // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALL_PRSSEARCH, jsonObject, onFragmentCommunicator, fragmentManager)
                mAdapter!!.notifyDataSetChanged()
                progress!!.visibility = View.GONE
            }
            catch (e :Exception){
                e.printStackTrace()
            }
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

    private fun sortByPONo(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(prsSearchResultDtos, Comparator { lhs, rhs ->
                if (lhs.purchaseOrderNumber == null) {
                    return@Comparator if (rhs.purchaseOrderNumber == null) 0 else -1
                }
                if (rhs.purchaseOrderNumber == null) {
                    1
                } else lhs.purchaseOrderNumber.compareTo(rhs.purchaseOrderNumber)
            })
        } else {
            Collections.sort(prsSearchResultDtos, Comparator { lhs, rhs ->
                if (rhs.purchaseOrderNumber == null) {
                    return@Comparator if (lhs.purchaseOrderNumber == null) 0 else -1
                }
                if (lhs.purchaseOrderNumber == null) {
                    1
                } else rhs.purchaseOrderNumber.compareTo(lhs.purchaseOrderNumber)
            })
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortIssueCheckTo(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(prsSearchResultDtos, Comparator { lhs, rhs ->
                if (lhs.issueChequeTo == null) {
                    return@Comparator if (rhs.issueChequeTo == null) 0 else -1
                }
                if (rhs.issueChequeTo == null) {
                    1
                } else lhs.issueChequeTo.compareTo(rhs.issueChequeTo)
            })
        } else {
            Collections.sort(prsSearchResultDtos, Comparator { lhs, rhs ->
                if (rhs.issueChequeTo == null) {
                    return@Comparator if (lhs.issueChequeTo == null) 0 else -1
                }
                if (lhs.issueChequeTo == null) {
                    1
                } else rhs.issueChequeTo.compareTo(lhs.issueChequeTo)
            })
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByInvoiceNo(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(prsSearchResultDtos, Comparator { lhs, rhs ->
                if (lhs.invoiceNo == null) {
                    return@Comparator if (rhs.invoiceNo == null) 0 else -1
                }
                if (rhs.invoiceNo == null) {
                    1
                } else lhs.invoiceNo.compareTo(rhs.invoiceNo)
            })
        } else {
            Collections.sort(prsSearchResultDtos, Comparator { lhs, rhs ->
                if (rhs.invoiceNo == null) {
                    return@Comparator if (lhs.invoiceNo == null) 0 else -1
                }
                if (lhs.invoiceNo == null) {
                    1
                } else rhs.invoiceNo.compareTo(lhs.invoiceNo)
            })
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByApprovalStatus(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(prsSearchResultDtos) { lhs, rhs -> rhs.approvalStatus.compareTo(lhs.approvalStatus) }
        } else {
            Collections.sort(prsSearchResultDtos) { lhs, rhs -> lhs.approvalStatus.compareTo(rhs.approvalStatus) }
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortPRSNo(sorting: String) {
        /*  Collections.sort(prsSearchResultDtos, new Comparator<PRSSearchResultDto>() {
            @Override
            public int compare(PRSSearchResultDto lhs, PRSSearchResultDto rhs) {
                return lhs.getPrsNo().compareTo(rhs.getPrsNo());
            }
        });*/
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(prsSearchResultDtos) { lhs, rhs -> rhs.prsNo.compareTo(lhs.prsNo) }
        } else if (sorting.equals(Constant.ASC, ignoreCase = true)) {
            Collections.sort(prsSearchResultDtos) { lhs, rhs -> lhs.prsNo.compareTo(rhs.prsNo) }
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun setTitle(title: String) {
        context?.supportActionBar!!.title = title
    }

    /* @Override
     public boolean onBackPressed() {
         setTitle("My Walk");
         return true;
     }
       */
    override fun onClick(view: View) {
        when (view.id) {
            R.id.txtsort -> {
                sortBy = if (sortBy.equals(Constant.ASC, ignoreCase = true)) Constant.DESC else Constant.ASC
                sort(selectedRadio, sortBy)
            }
            R.id.btnApply -> {
                prsSearchResultDtos = null
                prsSearchResultDtos = ArrayList()
                PageNo = 1
                Total_page = 1
                list
                val prsNo = edt_search_prs_no?.text.toString()
                val fromdate = txt_fromdate!!.text.toString()
                val todate = txt_todate!!.text.toString()
                if (fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true) || !fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && !todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true)) {
                    closeFilter()
                    val jsonObject = ApiHandler.PRSSearchInput(PageNo, Constant.PAGE_SIZE, prsNo, fromdate, todate)
                    val gson = Gson()
                    val prsRequst = gson.fromJson(jsonObject.toString(), PRSRequest::class.java)
                    prsviewModel.callPRSSearchAPI(PageNo,Constant.PAGE_SIZE,prsRequst)
                // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALL_PRSSEARCH, jsonObject, onFragmentCommunicator, fragmentManager)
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
                txt_fromdate!!.text = ""
                txt_todate!!.text = ""
            }
            R.id.txt_fromdate -> {
                ////////////////////////////////////////////////////
                hideKeyboard()
                val mYear: Int
                val mMonth: Int
                val mDay: Int
                val mHH: Int
                val mMM: Int
                val mSS: Int

                // Get Current Date
                val c = Calendar.getInstance()
                mYear = c[Calendar.YEAR]
                mMonth = c[Calendar.MONTH]
                mDay = c[Calendar.DAY_OF_MONTH]
                mHH = c[Calendar.HOUR_OF_DAY]
                mMM = c[Calendar.MINUTE]
                mSS = c[Calendar.SECOND]
                //////
                val datePickerDialog1 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth -> //  String entereddob = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year + " " + mHH + ":" + mMM + ":" + mSS;
                    val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year
                    txt_fromdate!!.text = entereddob
                }, mYear, mMonth, mDay)
                datePickerDialog1.show()
            }
            R.id.txt_todate -> {
                hideKeyboard()
                val mYear1: Int
                val mMonth1: Int
                val mDay1: Int
                val mHH1: Int
                val mMM1: Int
                val mSS1: Int
                // Get Current Date
                val c1 = Calendar.getInstance()
                mYear1 = c1[Calendar.YEAR]
                mMonth1 = c1[Calendar.MONTH]
                mDay1 = c1[Calendar.DAY_OF_MONTH]
                mHH1 = c1[Calendar.HOUR_OF_DAY]
                mMM1 = c1[Calendar.MINUTE]
                mSS1 = c1[Calendar.SECOND]
                //////
                val datePickerDialog2 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth -> // String entereddob = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year + " " + mHH1 + ":" + mMM1 + ":" + mSS1;
                    val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year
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
        if (radio == getString(R.string.sortby_prsNo)) {
            sortPRSNo(sortingBy)
        } else if (radio == getString(R.string.sortby_po_number)) {
            sortByPONo(sortingBy)
        } else if (radio == getString(R.string.sortby_IssueChequeTo)) {
            sortIssueCheckTo(sortingBy)
        } else if (radio == getString(R.string.sortby_Invoice_No)) {
            sortByInvoiceNo(sortingBy)
        } else if (radio == getString(R.string.sortby_aproval_status)) {
            sortByApprovalStatus(sortingBy)
        }
        selectedRadio = radio
        sortBy = sortingBy
        txtsort!!.text = sortBy
    }

    var prsbyidList: PRSViewResultDto? = null
    lateinit var PrsSearchDto1: PRSSearchDto
    var prsViewResultDtos: List<PRSViewResultDto>? = null
    var PrsSearchDto: List<PRSSearchResultDto> = ArrayList()
    var workFlowHistoryDto: WorkFlowHistoryDto? = null
    var WorkFlowHistoryList: List<PRSWorkFlowHistoryResultDto> = ArrayList()
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            /*when (api) {
                ApiRequestReferralCode.GETALL_PRSSEARCH -> {
                    try {
                        // if(jsonArray.length()>0){
                        try {
                            try {
                                val gson = Gson()
                                PrsSearchDto1 = gson.fromJson(jobject.toString(), PRSSearchDto::class.java)
                                searchCount = PrsSearchDto1.totalElements
                                Total_page = if (searchCount % Constant.PAGE_SIZE != 0) {
                                    searchCount / Constant.PAGE_SIZE + 1
                                } else {
                                    searchCount / Constant.PAGE_SIZE
                                }
                                txtsearchresult_size!!.text = Constant.total_count + searchCount
                                PrsSearchDto = PrsSearchDto1.content
                            } catch (e: Exception) {
                                e.printStackTrace()
                                searchCount = 0
                            }
                            if (PrsSearchDto.size > 0) {
                                prsSearchResultDtos!!.addAll(PrsSearchDto)
                                sort(selectedRadio, sortBy)
                                mAdapter!!.notifyDataSetChanged()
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
                            hideOverlay(fragmentManager)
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
                        dialogPRSWorkFlowHistoryList(context!!, WorkFlowHistoryList!!)
                    } catch (e: JsonIOException) {
                        hideOverlay(fragmentManager)
                    }
                }
                ApiRequestReferralCode.GETPRSVIEW -> {
                    hideOverlay(fragmentManager)
                    
                    try {
                        val gson = Gson()
                        val userListType = object : TypeToken<ArrayList<PRSViewResultDto?>?>() {}.type
                        prsbyidList = gson.fromJson(jsonArray.toString(), userListType)

                        //
                        //  prsViewResultDtos = prsViewDto.getSearchResults();
                        if (prsbyidList.size > 0) {
                            dialogTicketView()
                        }
                        *//* } else {

                                }*//*
                    } catch (e: JsonIOException) {
                        hideOverlay(fragmentManager)
                    }
                }
            }*/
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
        } /*  @Override
        public void OnComminicateErrorListner(ApiRequestReferralCode api, String error) {
            switch (api) {
                case GETPRSBYID:
                    Utility.hideOverlay(context.getSupportFragmentManager());
                    Utility.showToastOverlay(context.getSupportFragmentManager(), error, R.mipmap.error_icon);
                    break;
                case GETALL_PRSSEARCH:
                    Utility.hideOverlay(context.getSupportFragmentManager());
                    Utility.showToastOverlay(context.getSupportFragmentManager(), error, R.mipmap.error_icon);
                    break;
                case ERROR:
                    Utility.showToastOverlay(context.getSupportFragmentManager(), error, R.mipmap.error_icon);
                    break;

            }
        }*/
    }

    /* private void setPopupListAdapter(ArrayList<String> popupLstItems) {
     */
    /* setDisabled();
        setError();*/
    /*
        selectedListItem = "";
        selectedListItem1 = null;
        ArrayAdapter<String> ad = new ArrayAdapter<String>(getActivity(), R.layout.textcenter, R.id.textItem, salutationList);
        listView.setAdapter(ad);

        Animation bottomUp = AnimationUtils.loadAnimation(getActivity(), R.anim.bottom_up);

        hidePopup.startAnimation(bottomUp);
        hidePopup.setVisibility(View.VISIBLE);
    }*/
    /* private void setPopupListAdapterProject(ArrayList<spinnerDto> popupLstItems) {
     */
    /* setDisabled();
        setError();
       */
    /*
        selectedListItem = "";
        selectedListItem1 = null;
        //ArrayAdapter<String> ad = new ArrayAdapter<String>(getActivity(), R.layout.textcenter, R.id.textItem, salutationList);
        SpinnerAdapter spinnerAdapter = new SpinnerAdapter(getActivity(), R.layout.textcenter, popupLstItems);
        listView.setAdapter(spinnerAdapter);

        Animation bottomUp = AnimationUtils.loadAnimation(getActivity(), R.anim.bottom_up);

        hidePopup.startAnimation(bottomUp);
        hidePopup.setVisibility(View.VISIBLE);
    }*/
    private fun setEnabled() {
        /*txt_account_name.setEnabled(true);
        txt_ticket_type.setEnabled(true);
        txt_status.setEnabled(true);
        txt_priority.setEnabled(true);
        txt_ticket_owner.setEnabled(true);
        edt_search_by_asset.setEnabled(true);
        edt_search_by_ticket.setEnabled(true);*/
    }

    private fun setDisabled() {
        /*txt_account_name.setEnabled(false);
        txt_ticket_type.setEnabled(false);
        txt_status.setEnabled(false);
        txt_priority.setEnabled(false);
        txt_ticket_owner.setEnabled(false);
        edt_search_by_asset.setEnabled(false);
        edt_search_by_ticket.setEnabled(false);*/
    }

    /* private void GeneratePdf() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                Utility.showOverlay(context.getSupportFragmentManager());
                boolean isCreates1 = ProductListAllPDF.getInstance().createPDF(getActivity(), "pdfname", viewPodtoresponse1);

                Log.i("POApprovalTasklFragment", "pdf is Created " + isCreates1);

                Utility.hideOverlay(context.getSupportFragmentManager());
                if (isCreates1) {
                    viewPdf();
                }

            }
        }).start();
    }*/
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
        val inflater = context?.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.prs_view, null)
        dialog!!.setContentView(v)

        // set the custom dialog components - text, image and button
        val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as Button
//        val txtTitle = dialog!!.findViewById<View>(R.id.txtTitle) as TextView
        val btn_prsworkflowhistory = dialog!!.findViewById<View>(R.id.btn_prsworkflowhistory) as Button
        //txtTitle.setText("View Ticket");
        //assetViewByIDDto
        //btn_prsworkflowhistory.setVisibility(View.GONE);
//        val edt_remarks = dialog!!.findViewById<View>(R.id.edt_remarks) as EditText
        val layout_attachment = dialog!!.findViewById<View>(R.id.layout_attachment) as LinearLayout
        val webView = dialog!!.findViewById<View>(R.id.webview) as WebView
        val viewTicketByIdResultDtos = prsbyidList // prsViewResultDtos/*.getSearchResults()*/;
        btn_prsworkflowhistory.setOnClickListener {
            if (viewTicketByIdResultDtos?.entityId != null) {
                val jsonObject1 = JSONObject()
                try {
                    
                   
                    prsviewModel.callPRSTaskHisotyById(""+viewTicketByIdResultDtos?.entityId)
                   // jsonObject1.put("body", viewTicketByIdResultDtos[0].entityId) //project or supplier
                // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETPRSHISTORYBYID, "", jsonObject1, onFragmentCommunicator, fragmentManager)
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            }
        }
        //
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
        if (viewTicketByIdResultDtos!=null) {
           // for (i in viewTicketByIdResultDtos.indices) {
                val myHtmlString = """<html><body><h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;padding:4px">PAYMENT REQUEST SLIP</h3>
<table style="width:100%;font-size: 13px;"><tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">PRS No</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.prsNo}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Date</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${longToString(viewTicketByIdResultDtos?.prsDate)}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Issue check To.</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.partyName}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Invoice No</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.invoiceNo}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Invoice Date</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${longToString(viewTicketByIdResultDtos?.invoiceDate)}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Invoice Amount </td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.invoiceAmount}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">PO No</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.purchaseOrderNo}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Description</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.description}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Note</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.note}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Department</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.department}</td>
  </tr>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Project Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.project}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Location</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.location}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Requested By</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.requestedBy}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Approved By</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.approvedBy}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Signature</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos?.signature}</td>
  </tr>
  </table>
<h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;;padding:4px">Check List</h3>
<table style="width:100%;font-size: 13px; ">  <tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Quatation</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${if(viewTicketByIdResultDtos?.quotation!!)"YES" else "NO"}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">PO copy</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${if(viewTicketByIdResultDtos?.poCopy!!)"YES" else "NO"}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Checked invoice copy</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${if(viewTicketByIdResultDtos?.checkedInvoiceCopy!!)"YES" else "NO"}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Approval</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${if(viewTicketByIdResultDtos?.approval == true)"YES" else "NO"}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold;">Supporting Document</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${if(viewTicketByIdResultDtos?.supportingDocuments == true)"YES" else "NO"}</td>
  </tr>
 </table>
</body></html>"""
                webView.loadData(myHtmlString, "text/html", "UTF-8")
               // break
           // }
        }
        txtCross.setOnClickListener { dialog!!.dismiss() }
        dialog!!.show()
    }

    override fun onCategoryClicked(id: String?, param: String?) {
        if (id != "" && id != null) {
            val jsonObject1 = JSONObject()
            try {
                //jsonObject1.put("body", id.toInt())
                prsviewModel.callPRSView(id)
                //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETPRSVIEW, "", jsonObject1, onFragmentCommunicator, fragmentManager)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }
    }

    override fun onItemAction(masterSearch1: Any?) {}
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
        fun newInstance(param1: String?, param2: String?): PRSMasterFragment {
            val fragment = PRSMasterFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}