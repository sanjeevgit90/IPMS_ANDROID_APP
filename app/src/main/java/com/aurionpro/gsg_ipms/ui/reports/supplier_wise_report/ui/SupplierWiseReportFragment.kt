package com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.ui

import android.annotation.SuppressLint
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
import android.widget.AdapterView.OnItemClickListener
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.adapter1.SupplierWiseReportAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.constant.Constant.PAGE_SIZE
import com.aurionpro.gsg_ipms.databinding.FragmentSupplierwiseReportBinding
import com.aurionpro.gsg_ipms.excel_export.WriteExcel
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.SortAlertEventInterface1
import com.aurionpro.gsg_ipms.model.detartment.Departmentdto
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.model.vendorparty.AllpartyvenderDto
import com.aurionpro.gsg_ipms.model.viewpo.SearchResult
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.pdf_task.ProductListAllPDF
import com.aurionpro.gsg_ipms.pdf_task.ReportPDF
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOListdto
import com.aurionpro.gsg_ipms.ui.purchase_order.data.response.SearchPOdto
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.data.request.SupplierWiseRequest
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.data.response.PartyResponse
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.repository.SupplierWiseReportRepository
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.viewmodel.SupplierWiseReportViewModel
import com.aurionpro.gsg_ipms.ui.reports.supplier_wise_report.viewmodel.SupplierWiseViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.addSortToFilter
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.showOverlay
import com.aurionpro.gsg_ipms.utility.Validate
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import jxl.write.WriteException

import org.json.JSONException
import org.json.JSONObject
import java.io.File
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.*

class SupplierWiseReportFragment : BaseFragment(), View.OnClickListener, CategoryItemClickListener {
    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var isProjectname = false
    private var isVender = false
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var mAdapter: SupplierWiseReportAdapter? = null
    private var taskmasterdatas: MutableList<SearchPOListdto>? = null
    private var manager: LinearLayoutManager? = null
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
    private val radioButton: RadioButton? = null
    private val invoiceToAddress = false
    private val billToAddress = false
    private val shipToAddress = false

    private var viewPodtoresponse1: SearchResult? = null
    private val dialog: Dialog? = null
    private var mListener: OnFragmentInteractionListener? = null

    var sortArr1 = arrayOf<String>()
    private var selectedRadio = ""
    private var sortBy = ""

    private lateinit var supplierWiseViewModel: SupplierWiseReportViewModel
	private lateinit var binding:FragmentSupplierwiseReportBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            mParam1 = requireArguments().getString(ARG_PARAM1)
            mParam2 = requireArguments().getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
       binding= FragmentSupplierwiseReportBinding.inflate(layoutInflater,container,false)
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
    }

    @SuppressLint("WrongConstant")
    private fun initView() {
		binding.txtProjectname.setOnClickListener(this)
		binding.txtVender.setOnClickListener(this)
		binding.txtClear.setOnClickListener(this)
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
        sortArr1 = arrayOf(getString(R.string.sortby_po_number), getString(R.string.sortby_supp_name), getString(R.string.sortby_Department_Name), getString(R.string.sortby_project), getString(R.string.sortby_aproval_status), getString(R.string.sortby_create_date))
        selectedRadio = sortArr1[0]
        sortBy = Constant.ASC
        initLayout()
        manager = LinearLayoutManager(activity, LinearLayout.VERTICAL, false)
        binding.recycleviewsearch!!.layoutManager = manager

        list

        binding.recycleviewsearch!!.addOnScrollListener(object : RecyclerView.OnScrollListener() {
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

        requireActivity().findViewById<ListView>(R.id.popup_list)!!.onItemClickListener = OnItemClickListener { parent, view, position, id ->
            if (isVender || isProjectname) {
                selectedListItem1 = spinnerList[position]
            } else {
                selectedListItem = salutationList[position]
            }
            setEnabled()
            if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
                if (isProjectname) {
                  binding.txtProjectname!!.text = selectedListItem1!!.showText.toString()
					binding.txtProjectname!!.hint = selectedListItem1!!.passText
                } else if (isVender) {
					binding.txtVender!!.text = selectedListItem1!!.showText.toString()
                    // if (Validate.notEmpty(selectedListItem1.getPassText())) {
                    binding.txtVender!!.hint = selectedListItem1!!.passText
                }
            }
           binding.hidePopup!!.startAnimation(bottomDown)
			binding.hidePopup!!.visibility = View.INVISIBLE
        }

        val supplierWiseReportRepository = SupplierWiseReportRepository(requireActivity())
        val supplierWiseViewModelProviderFactory = SupplierWiseViewModelProviderFactory(requireActivity(), supplierWiseReportRepository)
        supplierWiseViewModel = ViewModelProvider(this, supplierWiseViewModelProviderFactory).get(SupplierWiseReportViewModel::class.java)

        requiredApiResponse

        supplierWiseViewModel.getCommon().observe(requireActivity()) { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.PROJECTSNAME) {
                        val list = response.data?.list
                        if (list != null) {
                            projectnameList = list
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLPARTY) {
                        val list = response.data?.partyRes
                        if (list != null) {
                            partyList = list
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETDEPARTMENT) {
                        val list = response.data?.department
                        if (list != null) {
                            departmentdto = list
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETALL_SUPPLIER_REPORT) {
                        val list = response.data?.supRes
                        if (list != null) {
                            supplierPOList = list

                            searchCount = supplierPOList.size
                            Total_page = searchCount / Constant.PAGE_SIZE + 1
                           requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + searchCount

                            if (supplierPOList.isNotEmpty()) {
                                taskmasterdatas!!.addAll(supplierPOList)
                                searchCount = taskmasterdatas!!.size
                                Total_page = searchCount / Constant.PAGE_SIZE + 1
                                requireActivity().findViewById<TextView>(R.id.txtsearchresult_size).text = Constant.total_count + searchCount
                                sort(selectedRadio, sortBy)
                                mAdapter!!.notifyDataSetChanged()
								requireActivity().findViewById<RelativeLayout>(R.id.layout_export).visibility = View.VISIBLE
                            } else {
                                requireActivity().findViewById<TextView>(R.id.txtsearchresult_size).text = Constant.total_count + searchCount
                              binding.layoutFilters.visibility = View.GONE
                             binding.stopTouch.visibility = View.GONE
								requireActivity().findViewById<LinearLayout>(R.id.layout_list)       .visibility = View.GONE
                             binding.layoutSizeCount.visibility = View.VISIBLE
								binding.recycleviewsearch.isEnabled = false
								binding.layoutNodataFound.visibility = View.VISIBLE
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETPURCHASEORDERINFO) {
                        val data = response.data?.purchaseData
                        if (data != null) {
                            viewPodtoresponse1 = data
                            GeneratePdf()
                        }
                    }
                    hideOverlay(requireActivity().supportFragmentManager)
                }
                is Resource1.Error -> {
                    if (activity != null) {
                        hideOverlay(requireActivity().supportFragmentManager)
                        ErrorResponseCommonFile(requireActivity(), response.errorData, response.message, requireActivity().supportFragmentManager)
                    }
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
            mAdapter = SupplierWiseReportAdapter(requireActivity(), taskmasterdatas!!, this)
            binding.recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }

    private val requiredApiResponse: Unit
        private get() {
            val jsonObject1 = JSONObject()

            val jsonObject = ApiHandler.supplierWiseReportInput(PageNo, Constant.PAGE_SIZE, binding.txtProjectname!!.hint.toString() + "", binding.txtVender!!.hint.toString() + "",  binding.txtFromdate!!.text.toString(),  binding.txtTodate!!.text.toString())
            val obj = Gson().fromJson(jsonObject.toString(), SupplierWiseRequest::class.java)

            supplierWiseViewModel.callAllServices(PageNo, Constant.PAGE_SIZE, obj)

        }

    private fun fetchdeta() {
//        progress!!.visibility = View.VISIBLE
        Handler().postDelayed({ //  Utility.showOverlay(context.getSupportFragmentManager());
            val jsonObject = ApiHandler.supplierWiseReportInput(PageNo, PAGE_SIZE, binding.txtProjectname!!.hint.toString() + "", binding.txtVender!!.hint.toString() + "",  binding.txtFromdate!!.text.toString(),  binding.txtTodate!!.text.toString())
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.GETALL_SUPPLIER_REPORT, "", jsonObject, onFragmentCommunicator, fragmentManager)
            val obj = Gson().fromJson(jsonObject.toString(), SupplierWiseRequest::class.java)
            supplierWiseViewModel.callSupplier(PageNo, PAGE_SIZE, obj)
            // RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALL_SUPPLIER_REPORT, jsonObject, onFragmentCommunicator, getFragmentManager());
            mAdapter!!.notifyDataSetChanged()
//            progress!!.visibility = View.GONE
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
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortBySuppName(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.suppName.compareTo(rhs.suppName) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.suppName.compareTo(lhs.suppName) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByProjectName(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.accName.compareTo(rhs.accName) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.accName.compareTo(lhs.accName) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByDept(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.departmentName.compareTo(rhs.departmentName) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.departmentName.compareTo(lhs.departmentName) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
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
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByCreateDate(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    val dateFormat = SimpleDateFormat("dd/MM/yyyy")
                    try {
                        val d1 = lhs.createdDate
                        val d2 = rhs.createdDate
                        return@Comparator if (d1 < d2) -1 else if (d1 < d2) 1 else 0 //-1 d2-d1,1 d1-d2, 0 d1 =d2

                        // return dateFormat.parse(lhs.getCreatedDate()).compareTo(dateFormat.parse(rhs.getCreatedDate()));
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                    0
                })
            } else {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    val dateFormat = SimpleDateFormat("dd/MM/yyyy")
                    try {
                        val d1 = lhs.createdDate
                        val d2 = rhs.createdDate
                        return@Comparator if (d1 > d2) -1 else if (d1 > d2) 1 else 0 //-1 d2-d1,1 d1-d2, 0 d1 =d2

                        // return dateFormat.parse(lhs.getCreatedDate()).compareTo(dateFormat.parse(rhs.getCreatedDate()));
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                    0
                })
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    override fun onClick(view: View) {
        when (view.id) {
            R.id.txtsort -> {
                sortBy = if (sortBy.equals(Constant.ASC, ignoreCase = true)) Constant.DESC else Constant.ASC
                sort(selectedRadio, sortBy)
            }
            R.id.txt_projectname -> {
                setDisabled()
                // isworkFlow = false;
                isProjectname = true
                isVender = false
                // isDept = false;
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
            R.id.txt_vender -> {
                setDisabled()
                isProjectname = false
                isVender = true
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.hint_Search_by_vender
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Vender Name"
                spinnerList = ArrayList()
                try {
                    if (partyList.size > 0) {

                        //List<ProjectnameChildDto> searchResults = projectnameParentDto.getSearchResults();
                        val dto1 = spinnerDto()
                        dto1.showText = Constant.hint_Search_by_project
                        dto1.passText = ""
                        spinnerList.add(dto1)
                        var i = 0
                        while (i < partyList.size) {
                            val dto = spinnerDto()
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.btnCancel, R.id.stop_touch ->                 //Stop the touch or close filter
                closeFilter()
            R.id.btnApply -> {
                taskmasterdatas = null
                taskmasterdatas = ArrayList()
                PageNo = 1
                Total_page = 1
                list
                val projectName = binding.txtProjectname!!.hint.toString() + ""
                val vendorName = binding.txtVender!!.hint.toString() + ""
                val fromdate =  binding.txtFromdate!!.text.toString()
                val todate =  binding.txtTodate!!.text.toString()
                if (fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true) || !fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && !todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true)) {
                    closeFilter()

                    val jsonObject = ApiHandler.supplierWiseReportInput(PageNo, Constant.PAGE_SIZE, projectName, vendorName, fromdate, todate)
//                    RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.GETALL_SUPPLIER_REPORT, "", jsonObject, onFragmentCommunicator, fragmentManager)
                    val obj = Gson().fromJson(jsonObject.toString(), SupplierWiseRequest::class.java)
                    supplierWiseViewModel.callSupplier(PageNo, PAGE_SIZE, obj)

                    // RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALL_SUPPLIER_REPORT, jsonObject, onFragmentCommunicator, getFragmentManager());
                } else {
                    val snackbar1 = Snackbar.make(view, Constant.hint_select_date_range, Snackbar.LENGTH_SHORT)
                    snackbar1.show()
                }
            }
            R.id.txtfilter -> {
           requireActivity().findViewById<TextView>(R.id.txtsort)!!.isEnabled = false
				requireActivity().findViewById<TextView>(R.id.txtfilter) !!.isEnabled = false
           binding.sortLinear!!.removeAllViews()
                val sortLay = addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1 {
                    override fun onCheckedSortListner(txt: String, asc: String) {
                        sort(txt, asc)
                        closeFilter()
                    }
                })
                if (sortLay.parent != null) {
                    (sortLay.parent as ViewGroup).removeView(sortLay)
                }
				binding.sortLinear!!.addView(sortLay)
				binding.sortLinear!!.visibility = View.VISIBLE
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
                        val filename = "Po_supplier_wise_report.xls"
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
               binding.sortLinear!!.removeAllViews()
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
                binding.sortLinear!!.addView(sortLay1)
                binding.sortLinear!!.visibility = View.VISIBLE
                sort(selectedRadio, sortBy)
                binding.txtProjectname!!.text = Constant.hint_Search_by_project
                binding.txtProjectname!!.hint = ""
                binding.txtVender!!.text = Constant.hint_Search_by_vender
                binding.txtVender!!.hint = ""
                 binding.txtFromdate!!.text = ""
                 binding.txtTodate!!.text = ""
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

    private fun closeFilter() {
         binding.layoutFilters!!.startAnimation(AnimationUtils.loadAnimation(context, R.anim.slide_out_right))
     requireActivity().findViewById<TextView>(R.id.txtsort)!!.isEnabled = true
		requireActivity().findViewById<TextView>(R.id.txtfilter)!!.isEnabled = true
         binding.layoutFilters!!.visibility = View.GONE
		requireActivity().findViewById<LinearLayout>(R.id.layout_list)   !!.visibility = View.VISIBLE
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
        } else if (radio == getString(R.string.sortby_Department_Name)) {
            sortByDept(sortingBy)
        } else if (radio == getString(R.string.sortby_project)) {
            sortByProjectName(sortingBy)
        } else if (radio == getString(R.string.sortby_aproval_status)) {
            sortByApprovalStatus(sortingBy)
        } else if (radio == getString(R.string.sortby_create_date)) {
            sortByCreateDate(sortingBy)
        }
        selectedRadio = radio
        sortBy = sortingBy
		requireActivity().findViewById<TextView>(R.id.txtsort)!!.text = sortBy
    }

    var projectnameParentDto: ProjectnameParentDto? = null
    var allpartyvenderDto: AllpartyvenderDto? = null
    var searchPOdto: SearchPOdto? = null
    var departmentdto: Departmentdto? = null
    var supplierPOList: List<SearchPOListdto> = ArrayList()
    var projectnameList: List<Common> = ArrayList()
    var partyList: List<PartyResponse> = ArrayList()

    private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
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
        binding.txtProjectname!!.isEnabled = true
        binding.txtVender!!.isEnabled = true
    }

    private fun setDisabled() {
        binding.txtProjectname!!.isEnabled = false
        binding.txtVender!!.isEnabled = false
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
            val filename = "Po_supplier_wise_report"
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
            Utility.showOverlay(requireActivity().supportFragmentManager)
            val isCreates1 = ReportPDF.instance.createPDF(requireContext(), filename, headerArray, contents)
            Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
            Utility.hideOverlay(requireActivity().supportFragmentManager)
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

        showOverlay(requireActivity().supportFragmentManager)
        val isCreates1 = ProductListAllPDF.instance.createPDF(requireActivity(), "pdfname", viewPodtoresponse1!!)
        Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
        hideOverlay(requireActivity().supportFragmentManager)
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
        val view = requireActivity().currentFocus
        if (view != null) {
            val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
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
            val apkURI = FileProvider.getUriForFile(requireContext(), requireContext().applicationContext.packageName + ".provider", myFile /*myFile*/)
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
//                RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETPURCHASEORDERINFO, jsonObject, onFragmentCommunicator, fragmentManager)
                supplierWiseViewModel.callPOInfo(poid)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            //  RestApiStringCall.getInstance().postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETPURCHASEORDERINFO, poid, onFragmentCommunicator);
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

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment PurchaseOrderFragment.
         */
        // TODO: Rename and change types and number of parameters
        fun newInstance(param1: String?, param2: String?): SupplierWiseReportFragment {
            val fragment = SupplierWiseReportFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}