package com.aurionpro.gsg_ipms.ui.reports.po_periodic_report.ui

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.widget.AbsListView
import android.widget.AdapterView.OnItemClickListener
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.POPeriodicReportAdapter
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentPoPeriodicReportBinding
import com.aurionpro.gsg_ipms.excel_export.WriteExcel
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.periodic.PeriodicReportDto
import com.aurionpro.gsg_ipms.model.periodic.PeriodicReportResultDto
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.RestApiJsonArrayCall.Companion.instance
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.pdf_task.ReportPDF
import com.aurionpro.gsg_ipms.reports.po_summary_report.data.request.CategoryWiseRequest
import com.aurionpro.gsg_ipms.reports.po_summary_report.repository.POSummaryReportRepository
import com.aurionpro.gsg_ipms.reports.po_summary_report.viewmodel.POSummaryReportViewModel
import com.aurionpro.gsg_ipms.reports.po_summary_report.viewmodel.POSummaryViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.reports.asset_report.viewmodel.POPeriodicReportViewModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.POPeriodicReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.POPeriodicReportRepository
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.POPeriodicReportViewModelProviderFactory
import com.aurionpro.gsg_ipms.utility.*
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken
import jxl.write.WriteException
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.File
import java.io.IOException
import java.util.*

class POPeriodicReportFragment() : BaseFragment(), View.OnClickListener, CategoryItemClickListener {
    
    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var isProjectname = false
    private var isVender = false
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var mAdapter: POPeriodicReportAdapter? = null
    private var postatusCountResultDtoList: MutableList<PeriodicReportResultDto>? = null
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
    private var radioButton: RadioButton? = null
    private var wiseReport = "PROJECT"
    private var mListener: OnFragmentInteractionListener? = null
    private lateinit var poPeriodicReportViewModel: POPeriodicReportViewModel
	private lateinit var binding:FragmentPoPeriodicReportBinding
    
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
      	binding = FragmentPoPeriodicReportBinding.inflate(layoutInflater,container,false)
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
		
		binding.txtFromdate!!.setOnClickListener(this)
		binding.txtTodate!!.setOnClickListener(this)
		binding.btnCancel!!.setOnClickListener(this)
		binding.btnApply!!.setOnClickListener(this)
        requireActivity().findViewById<ImageView>(R.id.cancel)!!.setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.confirm)!!.setOnClickListener(this)
		binding.txtexport!!.setOnClickListener(this)
		binding.txtexportpdf!!.setOnClickListener(this)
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
                if (isScrolling && (currentItem + scrolloutItem) == TotalItem) {
                    isScrolling = false
                    if (PageNo < Total_page) {
                        PageNo = PageNo + 1
                        ///  fetchdeta();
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
        }
        
        val poPeriodicReportRepository = POPeriodicReportRepository(requireActivity())
        val poPeriodicReportViewModelProviderFactory = POPeriodicReportViewModelProviderFactory(requireActivity(), poPeriodicReportRepository)
        poPeriodicReportViewModel = ViewModelProvider(this, poPeriodicReportViewModelProviderFactory).get(POPeriodicReportViewModel::class.java)
        
        val jsonObject = ApiHandler.periodicReportInput(PageNo, Constant.PAGE_SIZE, wiseReport, binding.txtFromdate!!.text.toString(), binding.txtTodate!!.text.toString())
//        instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.GETPROJECT_VENDOR_WISEREPORT, "", jsonObject, onFragmentCommunicator, fragmentManager)
        val obj = Gson().fromJson(jsonObject.toString(), POPeriodicReportRequest::class.java)
        poPeriodicReportViewModel.callProjectVendorReportApi(PageNo, Constant.PAGE_SIZE, obj)
        
        poPeriodicReportViewModel.getCommon().observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.GETPROJECT_VENDOR_WISEREPORT) {
                        val list = response.data?.list
                        if (list != null) {
                            
                            periodicReportList = list
                            searchCount = periodicReportList.size
                            Total_page = searchCount / Constant.PAGE_SIZE + 1
                        binding.txtsearchresultSize!!.text = Constant.total_count + searchCount
                            
                            if (periodicReportList.isNotEmpty()) {
                                postatusCountResultDtoList!!.addAll(periodicReportList)
                                searchCount = postatusCountResultDtoList!!.size
                                Total_page = searchCount / Constant.PAGE_SIZE + 1
								binding.txtsearchresultSize!!.text = Constant.total_count + searchCount
                                mAdapter!!.notifyDataSetChanged()
                            } else {
								binding.txtsearchresultSize!!.text = Constant.total_count + searchCount
                              	binding.layoutFilters!!.visibility = View.VISIBLE
                              	binding.layoutSizeCount!!.visibility = View.GONE
                              	binding.recycleviewsearch!!.isEnabled = false
                                binding.layoutNodataFound!!.visibility = View.VISIBLE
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
            postatusCountResultDtoList = ArrayList()
            mAdapter = POPeriodicReportAdapter(requireActivity(), postatusCountResultDtoList!!, this)
           binding.recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }
    
    override fun onDetach() {
        super.onDetach()
        mListener = null
    }
    
    override fun onClick(view: View) {
        when (view.id) {
            R.id.txt_projectname -> {
                setDisabled()
                // isworkFlow = false;
                isProjectname = true
                isVender = false
             	requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.hint_Search_by_project
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Project Name"
                spinnerList = ArrayList()
                try {
                    if (projectnameParentDto!!.searchResults.size > 0) {
                        val searchResults = projectnameParentDto!!.searchResults
                        var i = 0
                        while (i < searchResults.size) {
                            val dto = spinnerDto()
                            dto.showText = searchResults[i].accountName + "(" + searchResults[i].projectPin + ")"
                            dto.passText = searchResults[i].id
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.btnApply -> {
                postatusCountResultDtoList = null
                postatusCountResultDtoList = ArrayList()
                PageNo = 1
                Total_page = 1
                list
                val selectedId = binding.rdioGroupProjVen!!.checkedRadioButtonId
                radioButton = binding.rdioGroupProjVen!!.findViewById<View>(selectedId) as RadioButton
                if (radioButton!!.text == "Project wise Count") {
                    wiseReport = "PROJECT"
                 binding.lblprojectVendor!!.text = "Project Name"
                } else if (radioButton!!.text == "Vender wise Count") {
                    wiseReport = "SUPPLIER"
					binding.lblprojectVendor!!.text = "Vendor Name"
                } else {
                    wiseReport = ""
                }
           binding.layoutSizeCount!!.visibility = View.VISIBLE
                if (binding.txtFromdate!!.text.toString().equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && binding.txtTodate!!.text.toString().equals(Constant.hint_Search_by_To_Date, ignoreCase = true) || !binding.txtFromdate!!.text.toString().equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && !binding.txtTodate!!.text.toString().equals(Constant.hint_Search_by_To_Date, ignoreCase = true)) {
                    val jsonObject = ApiHandler.periodicReportInput(PageNo, Constant.PAGE_SIZE, wiseReport, binding.txtFromdate!!.text.toString(), binding.txtTodate!!.text.toString())
//                    instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.GETPROJECT_VENDOR_WISEREPORT, "", jsonObject, onFragmentCommunicator, fragmentManager)
                    val obj = Gson().fromJson(jsonObject.toString(), POPeriodicReportRequest::class.java)
                    poPeriodicReportViewModel.callProjectVendorReportApi(PageNo, Constant.PAGE_SIZE, obj)
                    
                } else {
                    val snackbar1 = Snackbar.make(view, Constant.hint_select_date_range, Snackbar.LENGTH_SHORT)
                    snackbar1.show()
					binding.layoutSizeCount!!.visibility = View.GONE
                }
            }
            R.id.btnCancel -> {
				binding.txtFromdate!!.text = Constant.hint_Search_by_From_Date
				binding.txtTodate!!.text = Constant.hint_Search_by_To_Date
				binding.layoutSizeCount!!.visibility = View.GONE
                wiseReport = "PROJECT"
                radioButton =  binding.rdioGroupProjVen!!.findViewById<View>(R.id.rbtn_cat_wise) as RadioButton
                radioButton!!.isChecked = true
            }
            R.id.cancel -> {
                setEnabled()
                selectedListItem = ""
                selectedListItem1 = null
               binding.hidePopup!!.startAnimation(bottomDown)
				binding.hidePopup!!.visibility = View.INVISIBLE
            }
            R.id.confirm -> {
                setEnabled()
                if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
                }
				binding.hidePopup!!.startAnimation(bottomDown)
				binding.hidePopup!!.visibility = View.INVISIBLE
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
            R.id.txtexportpdf -> Utility.dialogcomon(context, "Alert", getString(R.string.pdfmsg), false, "", object : AlertEventInterface {
                override fun yesListner() {
                    GeneratePdf11()
                }
                
                override fun nesListner() {}
            })
            R.id.txtexport -> Utility.dialogcomon(context, "Alert", getString(R.string.excelmsg), false, "", object : AlertEventInterface {
                override fun yesListner() {
                    if (postatusCountResultDtoList!!.size > 0) {
                        val filename = "project_vendor_wise_report.xls"
                        val headerArray = arrayOf("Project Name", "Count", "Total")
                        val header_size = 3
                        val contents = Array(postatusCountResultDtoList!!.size) { arrayOfNulls<String>(header_size) }
                        var i = 0
                        while (i < postatusCountResultDtoList!!.size) {
                            var j = 0
                            while (j < header_size) {
                                if (j == 0) {
                                    if (wiseReport !== "PROJECT") {
                                        headerArray[j] = "Vendor Name"
                                    }
                                    contents[i][j] = postatusCountResultDtoList!![i].name
                                } else if (j == 1) {
                                    contents[i][j] = postatusCountResultDtoList!![i].count.toString()
                                } else if (j == 2) {
                                    contents[i][j] = String.format("%.2f", postatusCountResultDtoList!![i].allTotalOfPo)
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
        }
    }
    
    var projectnameParentDto: ProjectnameParentDto? = null
    var periodicReportDto: PeriodicReportDto? = null
    var periodicReportList: List<PeriodicReportResultDto> = ArrayList()
    
    private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
        selectedListItem = ""
        selectedListItem1 = null
        //ArrayAdapter<String> ad = new ArrayAdapter<String>(getActivity(), R.layout.textcenter, R.id.textItem, salutationList);
        val spinnerAdapter = SpinnerAdapter(activity, R.layout.textcenter, popupLstItems)
        requireActivity().findViewById<ListView>(R.id.popup_list)!!.adapter = spinnerAdapter
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
		binding.hidePopup!!.startAnimation(bottomUp)
		binding. hidePopup!!.visibility = View.VISIBLE
    }
    
    private fun setEnabled() {
        //txt_workflow.setEnabled(true);
    }
    
    private fun setDisabled() {
        //  txt_workflow.setEnabled(false);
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
    
    override fun onCategoryClicked(status: String?, param: String?) {}
    override fun onItemAction(masterSearch: Any?) {
        // custom dialog
    }
    
    private fun viewReportPdf(filename: String) {
        try {
            val dir = File(requireContext().getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss")
            val myFile = File(dir, "$filename.pdf")
            val intent = Intent(Intent.ACTION_VIEW)
            val apkURI = FileProvider.getUriForFile(requireContext(), context?.applicationContext?.packageName + ".provider", myFile /*myFile*/)
            intent.setDataAndType(apkURI, "application/pdf")
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
            startActivity(intent)
        } catch (e: Exception) {
            Log.v("error", e.message.toString())
        }
    }
    
    private fun GeneratePdf11() {
        Thread(object : Runnable {
            override fun run() {
                if (postatusCountResultDtoList!!.size > 0) {
                    val filename = "project_vendor_wise_report"
                    var headerArray: Array<String?>? = null
                    headerArray = arrayOf("Project Name", "Count", "Total")
                    val header_size = 3
                    val contents = Array(postatusCountResultDtoList!!.size) { arrayOfNulls<String>(header_size) }
                    for (i in postatusCountResultDtoList!!.indices) {
                        for (j in 0 until header_size) {
                            if (j == 0) {
                                if (wiseReport !== "PROJECT") {
                                    headerArray[j] = "Vendor Name"
                                }
                                contents[i][j] = postatusCountResultDtoList!![i].name
                            } else if (j == 1) {
                                contents[i][j] = postatusCountResultDtoList!![i].count.toString()
                            } else if (j == 2) {
                                contents[i][j] = String.format("%.2f", postatusCountResultDtoList!![i].allTotalOfPo)
                            }
                        }
                    }
                    Utility.showOverlay(requireActivity().supportFragmentManager)
                    val isCreates1 = ReportPDF.instance.createPDF(context!!, filename, headerArray, contents)
                    Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                    if (isCreates1) {
                        viewReportPdf(filename)
                    }
                } else {
                    Toast.makeText(context, "No data found!", Toast.LENGTH_SHORT).show()
                }
            }
        }).start()
    }
    
    interface OnFragmentInteractionListener {
        fun onFragmentInteraction(uri: Uri?)
    }
    
    companion object {
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"
        private const val REQUEST_ID_MULTIPLE_PERMISSIONS = 201
        fun newInstance(param1: String?, param2: String?): POPeriodicReportFragment {
            val fragment = POPeriodicReportFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}