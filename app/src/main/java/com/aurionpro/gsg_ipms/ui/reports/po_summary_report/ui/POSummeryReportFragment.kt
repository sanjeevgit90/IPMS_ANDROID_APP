package com.aurionpro.gsg_ipms.reports.po_summary_report.ui

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.media.Image
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.provider.MediaStore.Audio.Radio
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.core.content.FileProvider
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.PoSummeryReportAdapter
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentPoSummaryBinding
import com.aurionpro.gsg_ipms.excel_export.WriteExcel
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.SortAlertEventInterface1
import com.aurionpro.gsg_ipms.model.product.CategoryDto
import com.aurionpro.gsg_ipms.model.product.ProductNameDto
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.model.viewpo.SearchResult
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.pdf_task.ProductListAllPDF
import com.aurionpro.gsg_ipms.pdf_task.ReportPDF
import com.aurionpro.gsg_ipms.reports.po_summary_report.data.request.CategoryWiseRequest
import com.aurionpro.gsg_ipms.reports.po_summary_report.repository.POSummaryReportRepository
import com.aurionpro.gsg_ipms.reports.po_summary_report.viewmodel.POSummaryReportViewModel
import com.aurionpro.gsg_ipms.reports.po_summary_report.viewmodel.POSummaryViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOListdto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.utility.*
import com.aurionpro.gsg_ipms.utility.Utility.addSortToFilter
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.showOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import jxl.write.WriteException

import org.json.JSONException
import org.json.JSONObject
import org.w3c.dom.Text
import java.io.File
import java.io.IOException
import java.util.*

class POSummeryReportFragment : BaseFragment(), View.OnClickListener, CategoryItemClickListener, RelativeRadioGroup.OnCheckedChangeListener {

    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()

    private var isProjectname = false
    private var isCategory = false
    private var isSubCategory = false
    private var isProd_name = false

    private var context: MainActivity? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null

    private lateinit var mAdapter: PoSummeryReportAdapter
    private var taskmasterdatas: MutableList<SearchPOListdto>? = null
    private lateinit var manager: LinearLayoutManager

    //    private var progress: ProgressBar? = null
    private var isScrolling = false

    private var currentItem = 0
    private var TotalItem = 0
    private var scrolloutItem = 0
    private var PageNo = 1
    private var searchCount = 1
    private var Total_page = 0
    private var selectedListItem = ""
    private var selectedListItem1: spinnerDto? = null
    var consumerProfile: ConsumerProfile? = null
    var bottomDown: Animation? = null
    private val productListAllPDF: ProductListAllPDF? = null

    //    private var radioButton: RadioButton? = null
    private val invoiceToAddress = false
    private val billToAddress = false
    private val shipToAddress = false

    //private ViewPodto viewPodtoresponse1;
    private var viewPodtoresponse1: SearchResult? = null
    private val dialog: Dialog? = null

    //    private var binding.rdioGroupCatProd: RelativeRadioGroup? = null
    private var mListener: OnFragmentInteractionListener? = null
    private var wiseReport = "Category"

    var sortArr1 = arrayOf<String>()
    private var selectedRadio = ""
    private var sortBy = ""

    lateinit var poSummaryReportViewModel: POSummaryReportViewModel
    var reportList: MutableList<SearchPOListdto> = ArrayList()

    var productList: MutableList<Common> = ArrayList()
    var projectnameList: MutableList<Common> = ArrayList()
    var categoryList: MutableList<Common>? = ArrayList()
    var subCategoryList: MutableList<Common> = ArrayList()
	
	private lateinit var binding : FragmentPoSummaryBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPoSummaryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        context = activity as? MainActivity
        context?.supportActionBar?.title = Constant.TITLE_PO_SUMMARY_REPORT
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        initView(view)
    }


    @SuppressLint("WrongConstant")
    private fun initView(view: View?) {

       binding.txtProjectname.setOnClickListener(this)
		binding.txtProdName.setOnClickListener(this)
		binding.txtCategoty.setOnClickListener(this)
		binding.txtSubCategoty.setOnClickListener(this)
		binding.txtClear.setOnClickListener(this)
		binding.fromDate.setOnClickListener(this)
		binding.toDate.setOnClickListener(this)
		binding.btnCancel.setOnClickListener(this)
		binding.btnApply.setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtfilter).setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.cancel).setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.confirm).setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtsort).setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtexport).setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtexportpdf).setOnClickListener(this)
		requireActivity().findViewById<View>(R.id.stop_touch).setOnClickListener(this)
       binding.rdioGroupCatProd.setOnCheckedChangeListener(this)

        sortArr1 = arrayOf(getString(R.string.sortby_po_number), getString(R.string.sortby_supp_name), getString(R.string.sortby_purchaser_name), getString(R.string.sortby_total_value), getString(R.string.sortby_aproval_status), getString(R.string.sortby_create_date))
        selectedRadio = sortArr1[0]
        sortBy = Constant.ASC
        initLayout()
        getList()

        requireActivity().findViewById<ListView>(R.id.popup_list).onItemClickListener = OnItemClickListener { parent, view, position, id ->
            if (isProjectname || isCategory || isSubCategory || isProd_name) {
                selectedListItem1 = spinnerList[position]
            } else {
                selectedListItem = salutationList[position]
            }
            setEnabled()
            if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
                if (isProjectname) {
                   binding.txtProjectname!!.text = selectedListItem1!!.showText.toString()
                    binding.txtProjectname.hint = selectedListItem1!!.passText
                } else if (isProd_name) {
                    binding.txtProdName!!.text = selectedListItem1!!.showText.toString()
                     binding.txtProdName!!.hint = selectedListItem1!!.passText
                } else if (isCategory) {
					binding.txtCategoty!!.text = selectedListItem1!!.showText.toString()
                    binding.txtCategoty!!.hint = selectedListItem1!!.passText
                    val jsonObject = JSONObject()
                    try {
//                        jsonObject.put("body", selectedListItem1!!.passText)
//                        RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.PO_GETALLSUBCATEGORY, "", jsonObject, onFragmentCommunicator, fragmentManager)
                        poSummaryReportViewModel.callSubCategoryAPI(selectedListItem1!!.passText)
                        //RestApiStringCall.getInstance().postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETSUBALLCATEGORY, selectedListItem1.getPassText(), onFragmentCommunicator);
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                } else if (isSubCategory) {
                    binding.txtSubCategoty!!.text = selectedListItem1!!.showText.toString()
                    binding.txtSubCategoty!!.hint = selectedListItem1!!.passText
                }
            }
            binding.hidePopup!!.startAnimation(bottomDown)
            binding.hidePopup!!.visibility = View.INVISIBLE
        }
//        requiredApiResponse

        val poSummaryReportRepository = POSummaryReportRepository(requireActivity())
        val poSummaryViewModelProviderFactory = POSummaryViewModelProviderFactory(requireActivity(), poSummaryReportRepository)
        poSummaryReportViewModel = ViewModelProvider(this, poSummaryViewModelProviderFactory).get(POSummaryReportViewModel::class.java)

        poSummaryReportViewModel.callServices()

        poSummaryReportViewModel.common.observe(viewLifecycleOwner, Observer { response ->
            when (response) {
                is Resource.Success -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    if (response.data?.api == ApiRequestReferralCode.PROJECTSNAME) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                projectnameList.clear()
                                projectnameList.addAll(list)
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.PO_GETALLCATEGORY) {
                        val data = response.data?.list
                        if (data != null) {
                            if (data.isNotEmpty()) {
                                categoryList?.clear()
                                categoryList?.addAll(data)

                                if (categoryList != null && categoryList!!.size > 0) {
                                    val jsonObject = ApiHandler.getPOsummaryReportInput(PageNo, Constant.PAGE_SIZE, binding.txtProjectname.hint.toString() + "", binding.txtFromdate!!.text.toString(), binding.txtTodate!!.text.toString(), wiseReport, categoryList!![0].selectionvalue + "", binding.txtSubCategoty!!.text.toString() + "",  binding.txtProdName!!.text.toString() + "")
//                                    RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.REPORT_GET_CAT_WISE_REPORT, "", jsonObject, this, fragmentManager)
                                    //poSummaryReportViewModel.callCategoryWiseAPI(CategoryWiseRequest(null, categoryList!![0].selectionvalue, null, null, null, null, null))
                                    val cat = Gson().fromJson(jsonObject.toString(), CategoryWiseRequest::class.java)
                                    poSummaryReportViewModel.callCategoryWiseAPI(cat)
                                }
                            }
                        }
                        //Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.PO_GETALLSUBCATEGORY) {
                        val data = response.data?.list
                        if (data != null) {
                            if (data.isNotEmpty()) {

                                subCategoryList.clear()
                                subCategoryList.addAll(data)
                            } else {
                                binding.txtSubCategoty!!.text = Constant.hint_Search_by_select_sub_category
                                Toast.makeText(context, "No data Found!", Toast.LENGTH_SHORT).show()
                            }
                        }
                        //Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLPRODUCTDATA) {
                        val data = response.data?.list
                        if (data != null) {
                            if (data.isNotEmpty()) {
                                productList.clear()
                                productList.addAll(data)
                            }
                        }
                        // Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.REPORT_GET_CAT_WISE_REPORT) {
                        val data = response.data?.catRes
                        if (data != null) {
                            if (data.isNotEmpty()) {
                                reportList.clear()
                                reportList.addAll(data)

                                searchCount = reportList.size
                                Total_page = searchCount / Constant.PAGE_SIZE + 1

                                // List<SearchPOListdto> searchPOListdtos = searchPOdto.getSearchResults();
                                if (reportList.size > 0) {
                                    taskmasterdatas!!.addAll(reportList)
                                    searchCount = taskmasterdatas!!.size
                                binding.txtsearchresultSize.text = Constant.total_count + searchCount
                               requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.VISIBLE
                                    sort(selectedRadio, sortBy)
									requireActivity().findViewById<RelativeLayout>(R.id.layout_export)!!.visibility = View.VISIBLE
                                } else {
									binding.txtsearchresultSize.text = Constant.total_count + searchCount
                                binding.layoutFilters!!.visibility = View.GONE
                                  binding.stopTouch!!.visibility = View.GONE
									requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.GONE
									binding.layoutSizeCount!!.visibility = View.VISIBLE
									binding.recycleviewsearch!!.isEnabled = false
									binding.layoutNodataFound!!.visibility = View.VISIBLE
                                }
                            }
                        }
                        // Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETPURCHASEORDERINFO) {
                        val data = response.data?.purchaseData
                        if (data != null) {
                            viewPodtoresponse1 = data
                            GeneratePdf()
                        }
                        //Log.d("TAG", "onViewCreated: Response $list")
                    }
                }
                is Resource.Error -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    response.message?.let { message ->
                        showToastOverlay(requireActivity().supportFragmentManager, message, R.mipmap.error_icon)
                    }
                }
                is Resource.Loading -> {
                    showOverlay(requireActivity().supportFragmentManager)
                }
            }
        })
    }

    private fun getList() {
        taskmasterdatas = ArrayList()
        mAdapter = PoSummeryReportAdapter(this)

        binding.recycleviewsearch.apply {
            adapter = mAdapter
            manager = LinearLayoutManager(activity)
            layoutManager = manager
        }
		
		binding.recycleviewsearch.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                if (newState == AbsListView.OnScrollListener.SCROLL_STATE_TOUCH_SCROLL) {
                    isScrolling = true
                }
            }

            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                currentItem = manager.childCount //visible item
                mAdapter.itemCount
                TotalItem = manager.itemCount //total item
                scrolloutItem = manager.findFirstVisibleItemPosition() //scrolled out item
                if (isScrolling && currentItem + scrolloutItem == TotalItem) {
                    isScrolling = false
                    if (PageNo < Total_page) {
                        PageNo += 1
                        fetchdeta()
                    }
                }
            }
        })
    }

    private val requiredApiResponse: Unit
        private get() {
            val jsonObject1 = JSONObject()
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.PROJECTSNAME, "", null, onFragmentCommunicator, fragmentManager)
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.PO_GETALLCATEGORY, "", null, onFragmentCommunicator, fragmentManager)
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLPRODUCTDATA, "", null, onFragmentCommunicator, fragmentManager)
        }

    private fun fetchdeta() {
		binding.progress!!.visibility = View.VISIBLE
        Handler().postDelayed({ //  Utility.showOverlay(context.getSupportFragmentManager());
            val jsonObject = ApiHandler.getPOsummaryReportInput(PageNo, Constant.PAGE_SIZE, binding.txtProjectname.hint.toString() + "", binding.txtFromdate!!.text.toString(), binding.txtTodate!!.text.toString(), wiseReport, binding.txtCategoty!!.hint.toString() + "", binding.txtSubCategoty!!.hint.toString() + "",  binding.txtProdName!!.hint.toString() + "")
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.REPORT_GET_CAT_WISE_REPORT, "", jsonObject, onFragmentCommunicator, fragmentManager)

            //poSummaryReportViewModel.callCategoryWiseAPI(jsonObject)
            //poSummaryReportViewModel.callCategoryWiseAPI(CategoryWiseRequest(PageNo.toString(), Constant.PAGE_SIZE.toString(),binding.txtProjectname.hint.toString(), binding.txtCategoty.hint.toString(), stringTolong(binding.txtFromdate.text.toString()), binding.txtProdName.hint.toString(), binding.txtSubCategoty.hint.toString(), stringTolong(binding.txtTodate.text.toString()), wiseReport))
            val cat = Gson().fromJson(jsonObject.toString(), CategoryWiseRequest::class.java)
            poSummaryReportViewModel.callCategoryWiseAPI(cat)

            // RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.REPORT_GET_CAT_WISE_REPORT, jsonObject, onFragmentCommunicator, getFragmentManager());
            //  mAdapter!!.notifyDataSetChanged()
			binding.progress!!.visibility = View.GONE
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

    private fun sortBySuppName(sorting: String) {
        try {
            Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.suppName.compareTo(rhs.suppName) }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun sortPONumber(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.purchaseOrderNo.compareTo(rhs.purchaseOrderNo) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.purchaseOrderNo.compareTo(lhs.purchaseOrderNo) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun sortByTotalValue(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs ->
                    val d1 = lhs.grandTotal
                    val d2 = rhs.grandTotal

                    // return (d1 > d2) ? -1 : (d1 > d2) ? 1 : 0; //Desc
                    if (d1 < d2) -1 else if (d1 < d2) 1 else 0 //Asc
                    //  return lhs.getGrandTotal().compareTo(rhs.getGrandTotal());
                }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs ->
                    val d1 = lhs.grandTotal
                    val d2 = rhs.grandTotal

                    // return (d1 > d2) ? -1 : (d1 > d2) ? 1 : 0; //Desc
                    if (d1 > d2) -1 else if (d1 > d2) 1 else 0 //Asc
                    //  return lhs.getGrandTotal().compareTo(rhs.getGrandTotal());
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun sortByPurchaserName(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.buyName.compareTo(rhs.buyName) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.buyName.compareTo(lhs.buyName) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun sortByApprovalStatus(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.approvalStatus.compareTo(rhs.approvalStatus) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.approvalStatus.compareTo(lhs.approvalStatus) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun sortByCreateDate(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs -> // SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                    try {
                        if (lhs.createdDate == null) {
                            return@Comparator if (rhs.createdDate == null) 0 else -1
                        }
                        if (rhs.createdDate == null) {
                            return@Comparator 1
                        }
                        val d1 = lhs.createdDate
                        val d2 = rhs.createdDate
                        return@Comparator if (d1 < d2) -1 else if (d1 < d2) 1 else 0 //-1 d2-d1,1 d1-d2, 0 d1 =d2

                        //return dateFormat.parse(lhs.getCreatedDate()).compareTo(dateFormat.parse(rhs.getCreatedDate()));
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                    0
                })
            } else {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs -> // SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                    try {
                        if (lhs.createdDate == null) {
                            return@Comparator if (rhs.createdDate == null) 0 else -1
                        }
                        if (rhs.createdDate == null) {
                            return@Comparator 1
                        }
                        val d1 = lhs.createdDate
                        val d2 = rhs.createdDate
                        return@Comparator if (d1 > d2) -1 else if (d1 > d2) 1 else 0 //-1 d2-d1,1 d1-d2, 0 d1 =d2

                        //return dateFormat.parse(lhs.getCreatedDate()).compareTo(dateFormat.parse(rhs.getCreatedDate()));
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                    0
                })
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onClick(view: View) {
        when (view.id) {
            R.id.txtsort -> {
                sortBy = if (sortBy.equals(Constant.ASC, ignoreCase = true)) Constant.DESC else Constant.ASC
                sort(selectedRadio, sortBy)
            }
            R.id.txt_projectname -> {
                setDisabled()
                //isworkFlow = false;
                isCategory = false
                isSubCategory = false
                isProjectname = true
                isProd_name = false
                // isVender = false;
                //isDept = false;
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.hint_Search_by_project
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Project Name"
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
                            dto.passText = projectnameList[i].selectionid //as discussed with kshitij need to pass getSelectionvalue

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
            R.id.txtSub_categoty -> if (binding.txtCategoty!!.text != Constant.hint_Search_by_select_city) {
                setDisabled()
                isCategory = false
                isSubCategory = true
                isProjectname = false
                isProd_name = false
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.hint_Search_by_select_category
                //salutationList = new ArrayList<String>();
                spinnerList = ArrayList()
                try {
                    if (subCategoryList.size > 0) {
                        val dto1 = spinnerDto()
                        dto1.showText = Constant.hint_Search_by_select_sub_category
                        dto1.passText = ""
                        spinnerList.add(dto1)
                        var i = 0
                        while (i < subCategoryList.size) {
                            val dto = spinnerDto()
                            dto.showText = subCategoryList[i].selectionvalue
                            dto.passText = subCategoryList[i].selectionid
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    }
                } catch (e: Exception) {
                }
                /*try {
                        if (subcategoryDto.getSearchResults().size() > 0) {
                            List<CategoryResultDto> searchResults = subcategoryDto.getSearchResults();
                            spinnerDto dto1 = new spinnerDto();
                            dto1.setShowText(Constant.hint_Search_by_select_sub_category);
                            dto1.setPassText("");
                            spinnerList.add(dto1);
                            for (int i = 0; i < searchResults.size(); i++) {
                                spinnerDto dto = new spinnerDto();
                                dto.setShowText(searchResults.get(i).getCategoryName());
                                dto.setPassText(searchResults.get(i).getId());
                                spinnerList.add(dto);
                            }
                            setPopupListAdapterProject(spinnerList);
                        }
                    } catch (Exception e) {

                    }*/
            } else {
                Snackbar.make(view, "Select Category First!", Snackbar.LENGTH_SHORT).show()
            }
            R.id.txtCategoty -> {
                setDisabled()
                //isworkFlow = false;
                isCategory = true
                isSubCategory = false
                isProjectname = false
                isProd_name = false
                // isVender = false;
                //isDept = false;
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.hint_Search_by_project
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Category"
                //salutationList = new ArrayList<String>();
                spinnerList = ArrayList()
                try {
                    if (categoryList!!.size > 0) {

                        //List<ProjectnameChildDto> searchResults = projectnameParentDto.getSearchResults();
                        val dto1 = spinnerDto()
                        dto1.showText = Constant.hint_Search_by_project
                        dto1.passText = ""
                        spinnerList.add(dto1)
                        var i = 0
                        while (i < categoryList!!.size) {
                            val dto = spinnerDto()
                            dto.showText = categoryList!![i].selectionvalue
                            dto.passText = categoryList!![i].selectionid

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
            R.id.txt_prod_name -> {
                setDisabled()
                //isworkFlow = false;
                isCategory = false
                isSubCategory = false
                isProjectname = false
                isProd_name = true
                // isVender = false;
                //isDept = false;
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Product Name"
                //salutationList = new ArrayList<String>();
                spinnerList = ArrayList()
                try {
                    if (productList.size > 0) {
                        // List<ProductNameResultDto> searchResults = productNameDto.getSearchResults();
                        val dto1 = spinnerDto()
                        dto1.showText = Constant.hint_Search_by_select_product
                        dto1.passText = ""
                        spinnerList.add(dto1)
                        /* for (int i = 0; i < searchResults.size(); i++) {
                            spinnerDto dto = new spinnerDto();
                            dto.setShowText(searchResults.get(i).getProductName());
                            dto.setPassText(searchResults.get(i).getId());
                            spinnerList.add(dto);
                        }*/
                        var i = 0
                        while (i < productList.size) {
                            val dto = spinnerDto()
                            dto.showText = productList[i].selectionvalue
                            dto.passText = productList[i].selectionid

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
                getList()
                val projectName = binding.txtProjectname.hint.toString() + ""
                val categoty = binding.txtCategoty.text.toString() + ""
                val subcategoty = binding.txtSubCategoty.hint.toString() + ""
                val productname = binding.txtProdName.text.toString() + ""
                val fromdate = binding.txtFromdate.text.toString()
                val todate = binding.txtTodate.text.toString()
                if (fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true) || !fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && !todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true)) {
                    if (binding.rdioGroupCatProd!!.checkedRadioButtonId == R.id.rbtn_cat_wise && binding.txtCategoty!!.text.toString().equals(Constant.hint_Search_by_select_category, ignoreCase = true)) {
                        val snackbar1 = Snackbar.make(view, "Select category", Snackbar.LENGTH_SHORT)
                        snackbar1.show()
                        return
                    } else if (binding.rdioGroupCatProd!!.checkedRadioButtonId == R.id.rbtn_prod_wise &&  binding.txtProdName!!.text.toString().equals(Constant.hint_Search_by_select_product, ignoreCase = true)) {
                        val snackbar1 = Snackbar.make(view, "Select Product!", Snackbar.LENGTH_SHORT)
                        snackbar1.show()
                        return
                    }
                    closeFilter()
                    val jsonObject = ApiHandler.getPOsummaryReportInput(PageNo, Constant.PAGE_SIZE, projectName, fromdate, todate, wiseReport, categoty, subcategoty, productname)
//                    RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.REPORT_GET_CAT_WISE_REPORT, "", jsonObject, onFragmentCommunicator, fragmentManager)
                    //poSummaryReportViewModel.callCategoryWiseAPI(jsonObject)
                    val cat = Gson().fromJson(jsonObject.toString(), CategoryWiseRequest::class.java)
                    poSummaryReportViewModel.callCategoryWiseAPI(cat)

                    // RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.REPORT_GET_CAT_WISE_REPORT, jsonObject, onFragmentCommunicator, getFragmentManager());
                } else {
                    val snackbar1 = Snackbar.make(view, Constant.hint_select_date_range, Snackbar.LENGTH_SHORT)
                    snackbar1.show()
                }
            }
            R.id.btnCancel, R.id.stop_touch ->                 //Stop the touch or close filter
                closeFilter()
            R.id.txtfilter -> {
             requireActivity().findViewById<TextView>(R.id.txtsort)!!.isEnabled = false
				requireActivity().findViewById<TextView>(R.id.txtfilter)!!.isEnabled = false
				requireActivity().findViewById<RelativeLayout>(R.id.sortLinear)!!.removeAllViews()
                val sortLay = addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1 {
                    override fun onCheckedSortListner(txt: String, asc: String) {
                        sort(txt, asc)
                        closeFilter()
                    }
                })
                if (categoryList != null && categoryList!!.size > 0) {
                    binding.txtCategoty!!.text = categoryList!![0].selectionvalue
                }
                if (sortLay.parent != null) {
                    (sortLay.parent as ViewGroup).removeView(sortLay)
                }
                requireActivity().findViewById<RelativeLayout>(R.id.sortLinear)!!.addView(sortLay)
                requireActivity().findViewById<RelativeLayout>(R.id.sortLinear)!!.visibility = View.VISIBLE
               	binding.layoutFilters!!.startAnimation(AnimationUtils.loadAnimation(context, R.anim.slide_in_right))
				binding.layoutFilters!!.visibility = View.VISIBLE
               requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.VISIBLE
               binding.layoutSizeCount!!.visibility = View.VISIBLE
                binding.stopTouch!!.visibility = View.VISIBLE
               binding.recycleviewsearch!!.isEnabled = false
                binding.layoutNodataFound!!.visibility = View.GONE
            }
            R.id.cancel -> {
                setEnabled()
                selectedListItem = ""
                selectedListItem1 = null
               	binding.hidePopup!!.startAnimation(bottomDown)
				binding.hidePopup!!.visibility = View.INVISIBLE
            }
            R.id.txtexportpdf -> Utility.dialogcomon(context, "Alert", getString(R.string.pdfmsg), false, "", object : AlertEventInterface {
                override fun yesListner() {
                    GeneratePdf11()
                }

                override fun nesListner() {}
            })
            R.id.txtexport -> Utility.dialogcomon(context, "Alert", getString(R.string.excelmsg), false, "", object : AlertEventInterface {
                override fun yesListner() {
                    if (taskmasterdatas!!.size > 0) {
                        val filename = "Po_Criteria_report.xls"
                        val headerArray = arrayOf("Po No. ", "Project", "Supplier Name", "Purchaser Name", " Total Value", " Currency", "Approval Status", "Creation Date")
                        val header_size = 8
                        val contents = Array(taskmasterdatas!!.size) { arrayOfNulls<String>(header_size) }
                        var i = 0
                        while (i < taskmasterdatas!!.size) {
                            var j = 0
                            while (j < header_size) {
                                if (j == 0) {
                                    contents[i][j] = taskmasterdatas!![i].purchaseOrderNo
                                } else if (j == 1) {
                                    contents[i][j] = taskmasterdatas!![i].accName
                                } else if (j == 2) {
                                    contents[i][j] = taskmasterdatas!![i].suppName
                                } else if (j == 3) {
                                    contents[i][j] = taskmasterdatas!![i].buyName
                                } else if (j == 4) {
                                    contents[i][j] = String.format("%.2f", taskmasterdatas!![i].grandTotal)
                                } else if (j == 5) {
                                    contents[i][j] = taskmasterdatas!![i].currency
                                } else if (j == 6) {
                                    contents[i][j] = taskmasterdatas!![i].approvalStatus
                                } else if (j == 7) {
                                    contents[i][j] = longToString(taskmasterdatas!![i].createdDate)
                                }
                                j++
                            }
                            i++
                        }
                        val writeExcel = WriteExcel(context!!, filename, headerArray, contents)
                        try {
                            writeExcel.write()
                            val dir = File(context!!.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss")
                            val file = File(dir, filename)
                            val intent = Intent(Intent.ACTION_VIEW)
                            val apkURI = FileProvider.getUriForFile(context!!, context!!.applicationContext.packageName + ".provider", file)
                            intent.setDataAndType(apkURI, "application/vnd.ms-excel")
                            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
                            try {
                                context!!.startActivity(intent)
                            } catch (e: ActivityNotFoundException) {
                                Toast.makeText(context, "No Application Available to View Excel", Toast.LENGTH_SHORT).show()
                            }
                        } catch (e: IOException) {
                            e.printStackTrace()
                        } catch (e: WriteException) {
                            e.printStackTrace()
                        }
                    } else {
                        Toast.makeText(context, "No data found!", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun nesListner() {}
            })
            R.id.txt_clear -> {
                requireActivity().findViewById<RelativeLayout>(R.id.sortLinear)!!.removeAllViews()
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
                requireActivity().findViewById<RelativeLayout>(R.id.sortLinear)!!.addView(sortLay1)
                requireActivity().findViewById<RelativeLayout>(R.id.sortLinear)!!.visibility = View.VISIBLE
                sort(selectedRadio, sortBy)
                binding.txtProjectname.text = Constant.hint_Search_by_project
                binding.txtProjectname.hint = ""
                binding.txtFromdate!!.text = ""
                binding.txtTodate!!.text = ""
                 binding.txtProdName!!.text = Constant.hint_Search_by_select_product //-select-
                if (categoryList != null && categoryList!!.size > 0) {
                    binding.txtCategoty!!.text = categoryList!![0].selectionvalue
                }
                binding.txtSubCategoty!!.text = Constant.hint_Search_by_select_sub_category
                wiseReport = "Category"
              requireActivity().findViewById<LinearLayout>(R.id.layout_prod_wise)!!.visibility = View.GONE
				requireActivity().findViewById<LinearLayout>(R.id.layout_cat_wise)!!.visibility = View.VISIBLE
				requireActivity().findViewById<RadioButton>(R.id.rbtn_cat_wise).isChecked = true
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
                    binding.txtFromdate!!.text = entereddob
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
                    binding.txtTodate!!.text = entereddob
                }, mYear1, mMonth1, mDay1)
                datePickerDialog2.show()
            }
        }
    }

    var projectnameParentDto: ProjectnameParentDto? = null
    var productNameDto: ProductNameDto? = null
    var categoryDto: CategoryDto? = null
    var subcategoryDto: CategoryDto? = null

    // AllpartyvenderDto allpartyvenderDto;
    var searchPOdto: SearchPOdto? = null

    private fun closeFilter() {
     binding.layoutFilters!!.startAnimation(AnimationUtils.loadAnimation(context, R.anim.slide_out_right))
     requireActivity().findViewById<TextView>(R.id.txtsort)!!.isEnabled = true
		requireActivity().findViewById<TextView>(R.id.txtfilter)!!.isEnabled = true
		binding.layoutFilters!!.visibility = View.GONE
        requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.VISIBLE
       binding.layoutSizeCount!!.visibility = View.VISIBLE
      binding.recycleviewsearch!!.isEnabled = true
      binding.recycleviewsearch!!.isClickable = true
       binding.stopTouch!!.visibility = View.GONE
        binding.layoutNodataFound!!.visibility = View.GONE
    }

    private fun sort(radio: String, sortingBy: String) {
        if (radio == getString(R.string.sortby_po_number)) {
            sortPONumber(sortingBy)
        } else if (radio == getString(R.string.sortby_supp_name)) {
            sortBySuppName(sortingBy)
        } else if (radio == getString(R.string.sortby_purchaser_name)) {
            sortByPurchaserName(sortingBy)
        } else if (radio == getString(R.string.sortby_total_value)) {
            sortByTotalValue(sortingBy)
        } else if (radio == getString(R.string.sortby_aproval_status)) {
            sortByApprovalStatus(sortingBy)
        } else if (radio == getString(R.string.sortby_create_date)) {
            sortByCreateDate(sortingBy)
        }
        selectedRadio = radio
        sortBy = sortingBy
     requireActivity().findViewById<TextView>(R.id.txtsort)!!.text = sortBy
        mAdapter.differ.submitList(taskmasterdatas)
    }

    private fun setPopupListAdapter(popupLstItems: ArrayList<String>) {
        /* setDisabled();
        setError();*/
        selectedListItem = ""
        selectedListItem1 = null
        val ad = ArrayAdapter(requireActivity(), R.layout.textcenter, R.id.textItem, salutationList)
		requireActivity().findViewById<ListView>(R.id.popup_list)!!.adapter = ad
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        binding.hidePopup!!.startAnimation(bottomUp)
        binding.hidePopup!!.visibility = View.VISIBLE
    }

    private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
        /* setDisabled();
        setError();
       */
        selectedListItem = ""
        selectedListItem1 = null
        //ArrayAdapter<String> ad = new ArrayAdapter<String>(getActivity(), R.layout.textcenter, R.id.textItem, salutationList);
        val spinnerAdapter = SpinnerAdapter(activity, R.layout.textcenter, popupLstItems)
		requireActivity().findViewById<ListView>(R.id.popup_list)!!.adapter = spinnerAdapter
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
       binding.hidePopup!!.startAnimation(bottomUp)
       binding.hidePopup!!.visibility = View.VISIBLE
    }

    private fun setEnabled() {
        // txt_workflow.setEnabled(true);
        // txt_dept.setEnabled(true);
        // txt_project_Name.setEnabled(true);
        // txt_Vender.setEnabled(true);
        //edt_purchase_order_no.setEnabled(true);
    }

    private fun setDisabled() {
        //txt_workflow.setEnabled(false);
        // txt_dept.setEnabled(false);
        //  txt_project_Name.setEnabled(false);
        // txt_Vender.setEnabled(false);
        //edt_purchase_order_no.setEnabled(false);
    }

    private fun viewReportPdf(filename: String) {
        try {
            val dir = File(requireContext().getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss")
            val myFile = File(dir, "$filename.pdf")
            val intent = Intent(Intent.ACTION_VIEW)
            val apkURI = FileProvider.getUriForFile(requireContext(), requireContext().applicationContext.packageName + ".provider", myFile /*myFile*/)
            intent.setDataAndType(apkURI, "application/pdf")
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
            startActivity(intent)
        } catch (e: Exception) {
            Log.v("error", e.message.toString())
        }
    }

    private fun GeneratePdf11() {

        if (taskmasterdatas!!.size > 0) {
            val filename = "Po_summery_report"
            var headerArray: Array<String?>? = null
            headerArray = arrayOf("Po No. ", "Project", "Supplier Name", "Purchaser Name", " Total Value", " Currency", "Approval Status", "Creation Date")
            val header_size = 8
            val contents = Array(taskmasterdatas!!.size) { arrayOfNulls<String>(header_size) }
            for (i in taskmasterdatas!!.indices) {
                for (j in 0 until header_size) {
                    if (j == 0) {
                        contents[i][j] = taskmasterdatas!![i].purchaseOrderNo
                    } else if (j == 1) {
                        contents[i][j] = taskmasterdatas!![i].accName
                    } else if (j == 2) {
                        contents[i][j] = taskmasterdatas!![i].suppName
                    } else if (j == 3) {
                        contents[i][j] = taskmasterdatas!![i].buyName
                    } else if (j == 4) {
                        contents[i][j] = String.format("%.2f", taskmasterdatas!![i].grandTotal)
                    } else if (j == 5) {
                        contents[i][j] = taskmasterdatas!![i].currency
                    } else if (j == 6) {
                        contents[i][j] = taskmasterdatas!![i].approvalStatus
                    } else if (j == 7) {
                        contents[i][j] = Utility.longToString(taskmasterdatas!![i].createdDate)
                    }
                }
            }
            Utility.showOverlay(context?.supportFragmentManager)
            val isCreates1 = ReportPDF.instance.createPDF(requireContext(), filename, headerArray, contents)
            Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
            Utility.hideOverlay(context?.supportFragmentManager)
            Thread {
                if (isCreates1) {
                    viewReportPdf(filename)
                }
            }.start()
        } else {
            Toast.makeText(context, "No data found!", Toast.LENGTH_SHORT).show()
        }

    }

    private fun GeneratePdf() {
        showOverlay(context?.supportFragmentManager)
        val isCreates1 = ProductListAllPDF.instance.createPDF(requireActivity(), "pdfname", viewPodtoresponse1)
        Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
        hideOverlay(context?.supportFragmentManager)
        Thread {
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
       binding.recycleviewsearch!!.layoutAnimation = controller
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
            val jsonObject = JSONObject()
            try {
                jsonObject.put("body", poid + "")
                //val obj = Gson().fromJson(jsonObject.toString(), CategoryWiseRequest::class.java)
//                RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETPURCHASEORDERINFO, jsonObject, onFragmentCommunicator, fragmentManager)
                poSummaryReportViewModel.callPurchaseInfoAPI(poid)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            // RestApiStringCall.getInstance().postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETPURCHASEORDERINFO, poid, onFragmentCommunicator);
        }
    }

    override fun onItemAction(masterSearch1: Any?) {}
    override fun onCheckedChanged(radioGroup: RelativeRadioGroup?, checkecId: Int) {
        //rd = radioGroup!!.findViewById<View>(checkecId) as RadioButton
        if (requireActivity().findViewById<RadioButton>(R.id.rbtn_cat_wise).text == "Category wise search") {
          binding.layoutCatWise.visibility = View.VISIBLE
         binding.layoutProdWise.visibility = View.GONE
            wiseReport = "Category"
        } else if (requireActivity().findViewById<RadioButton>(R.id.rbtn_cat_wise).text == "Product wise search") {
            wiseReport = "Product"
			binding.layoutCatWise.visibility = View.GONE
			binding.layoutProdWise.visibility = View.VISIBLE
        } else {
            wiseReport = "Category"
			binding.layoutCatWise.visibility = View.VISIBLE
			binding.layoutProdWise.visibility = View.GONE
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
        fun newInstance(param1: String?, param2: String?): POSummeryReportFragment {
            val fragment = POSummeryReportFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}