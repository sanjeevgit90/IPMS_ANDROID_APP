package com.aurionpro.gsg_ipms.ui.reports.po_status_report.ui

import android.annotation.SuppressLint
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
import com.aurionpro.gsg_ipms.adapter1.TaskPoorderAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentAprovalstatusreportDetailsBinding
import com.aurionpro.gsg_ipms.databinding.FragmentPoPeriodicReportBinding
import com.aurionpro.gsg_ipms.excel_export.WriteExcel
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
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
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.POStatusReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.POStatusReportRepository
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.POStatusReportViewModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.POStatusReportViewModelProviderFactory
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.dialogFilter1
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.showOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken
import jxl.write.WriteException

import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import org.w3c.dom.Text
import java.io.File
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.*

class POAprovalStatusReportDetailsFragment : BaseFragment(), View.OnClickListener, ExtendedCategoryItemClickListener {

    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var mAdapter: TaskPoorderAdapter? = null
    private var taskmasterdatas: MutableList<SearchPOListdto>? = null
    private var manager: LinearLayoutManager? = null
    private var isScrolling = false
    private var currentItem = 0
    private var TotalItem = 0
    private var scrolloutItem = 0
    private var PageNo = 1
    private var searchCount = 1
    private val Total_page = 0
    private var selectedListItem = ""
    private var selectedListItem1: spinnerDto? = null
    var consumerProfile: ConsumerProfile? = null
    var bottomDown: Animation? = null
    var viewPodtoresponse1: SearchResult? = null
    private val dialog: Dialog? = null
    private var mListener: OnFragmentInteractionListener? = null

    private lateinit var poStatusReportViewModel: POStatusReportViewModel
	private lateinit var binding: FragmentAprovalstatusreportDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            mParam1 = requireArguments().getString(ARG_PARAM1)
            mParam2 = requireArguments().getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
      binding = FragmentAprovalstatusreportDetailsBinding.inflate(layoutInflater,container,false)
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
    requireActivity().findViewById<TextView>(R.id.txtfilter)!!.setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.cancel)!!.setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.confirm)!!.setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtfilter)!!.visibility = View.GONE
		requireActivity().findViewById<TextView>(R.id.txtsort)!!.setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtexport)!!.setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtexportpdf)!!.setOnClickListener(this)
        initLayout()
        manager = LinearLayoutManager(activity, LinearLayout.VERTICAL, false)
       binding.recycleviewsearch!!.layoutManager = manager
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
                    }
                }
            }
        })
		requireActivity().findViewById<ListView>(R.id.popup_list) !!.onItemClickListener = OnItemClickListener { parent, view, position, id ->
        }

        val poStatusReportRepository = POStatusReportRepository(requireActivity())
        val poStatusReportViewModelProviderFactory = POStatusReportViewModelProviderFactory(requireActivity(), poStatusReportRepository)
        poStatusReportViewModel = ViewModelProvider(this, poStatusReportViewModelProviderFactory).get(POStatusReportViewModel::class.java)

        val jsonObject = ApiHandler.reportApprovalstatusdetailsInput(PageNo, Constant.PAGE_SIZE, mParam1, mParam2)
        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.REPORT_GETALLAPPROVAL_REPORT, "", jsonObject, onFragmentCommunicator, fragmentManager)
        val obj = Gson().fromJson(jsonObject.toString(), POStatusReportRequest::class.java)
        poStatusReportViewModel.callApprovalReportApi(PageNo, Constant.PAGE_SIZE, obj)

        poStatusReportViewModel.getCommon().observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.GETPURCHASEORDERINFO) {

                        val list = response.data?.purchaseOrder
                        if (list != null) {
                            viewPodtoresponse1 = list
                            GeneratePdf()
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.REPORT_GETALLAPPROVAL_REPORT) {
                        val list = response.data?.approvalReport
                        if (list != null) {
                            try {

                                try {
                                    poReportList = list
									requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + poReportList.size
                                    poReportList = searchPOdto!!.content
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                    searchCount = 0
                                }

                                if (poReportList.size > 0) {
                                    taskmasterdatas!!.addAll(poReportList)
                                    mAdapter!!.notifyDataSetChanged()
                               requireActivity().findViewById<RelativeLayout>(R.id.layout_export)!!.visibility = View.VISIBLE
                                } else {
									requireActivity().findViewById<LinearLayout>(R.id.layout_list)   !!.visibility = View.GONE
                                 	binding.layoutSizeCount!!.visibility = View.VISIBLE
									binding.recycleviewsearch!!.isEnabled = false
									binding.layoutSizeCount!!.visibility = View.VISIBLE
                                }

                            } catch (e: JsonIOException) {
                                e.printStackTrace()
                                hideOverlay(fragmentManager)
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
            mAdapter = TaskPoorderAdapter(requireActivity(), taskmasterdatas!!, this, 1)
			binding.recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }

//    private fun fetchdeta() {
//        progress!!.visibility = View.VISIBLE
//        Handler().postDelayed({
//            val jsonObject = ApiHandler.reportApprovalstatusdetailsInput(PageNo, Constant.PAGE_SIZE, mParam1, mParam2)
//            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.REPORT_GETALLAPPROVAL_REPORT, jsonObject, onFragmentCommunicator, fragmentManager)
//            val obj = Gson().fromJson(jsonObject.toString(), POStatusReportRequest::class.java)
//            poStatusReportViewModel.callApprovalReportApi(PageNo, Constant.PAGE_SIZE, obj)
//
//            mAdapter!!.notifyDataSetChanged()
//            progress!!.visibility = View.GONE
//        }, 500)
//    }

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
            Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.approvalStatus.compareTo(lhs.approvalStatus) }
        } else {
            Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.approvalStatus.compareTo(rhs.approvalStatus) }
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByCreatedate(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                val dateFormat = SimpleDateFormat("dd/MM/yyyy")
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
                    if (lhs.createdDate == null) {
                        return@Comparator if (rhs.createdDate == null) 0 else -1
                    }
                    if (rhs.createdDate == null) {
                        return@Comparator 1
                    }
                    val d1 = lhs.orderDate
                    val d2 = rhs.orderDate
                    return@Comparator if (d1 < d2) -1 else if (d1 < d2) 1 else 0 //-1 d2-d1,1 d1-d2, 0 d1 =d2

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
            Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.purchaseOrderNo.compareTo(lhs.purchaseOrderNo) }
        } else {
            Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.purchaseOrderNo.compareTo(rhs.purchaseOrderNo) }
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByDept(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.departmentName.compareTo(lhs.departmentName) }
        } else {
            Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.departmentName.compareTo(rhs.departmentName) }
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByProjectName(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.accName.compareTo(lhs.accName) }
        } else {
            Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.accName.compareTo(rhs.accName) }
        }
        mAdapter!!.notifyDataSetChanged()
    }

    override fun onClick(view: View) {
        when (view.id) {
            R.id.txtsort -> {
                val sortArr = arrayOf(getString(R.string.sortby_po_number), getString(R.string.sortby_create_date), getString(R.string.sortby_Department_Name), getString(R.string.sortby_project), getString(R.string.sortby_aproval_status))
                //arr[0] =getString(R.string.sortby_supp_name);
                dialogFilter1(context, sortArr, object : SortAlertEventInterface1 {
                    override fun onCheckedSortListner(txt: String, asc: String) {
                        if (txt == getString(R.string.sortby_po_number)) {
                            if (asc.equals(Constant.ASC, ignoreCase = true)) {
                                sortPONumber(Constant.ASC)
                            } else {
                                sortPONumber(Constant.DESC)
                            }
                        } else if (txt == getString(R.string.sortby_create_date)) {
                            if (asc.equals(Constant.ASC, ignoreCase = true)) {
                                sortByCreatedate(Constant.ASC)
                            } else {
                                sortByCreatedate(Constant.DESC)
                            }
                        } else if (txt == getString(R.string.sortby_Department_Name)) {
                            if (asc.equals(Constant.ASC, ignoreCase = true)) {
                                sortByDept(Constant.ASC)
                            } else {
                                sortByDept(Constant.DESC)
                            }
                        } else if (txt == getString(R.string.sortby_project)) {
                            if (asc.equals(Constant.ASC, ignoreCase = true)) {
                                sortByProjectName(Constant.ASC)
                            } else {
                                sortByProjectName(Constant.DESC)
                            }
                        } else if (txt == getString(R.string.sortby_aproval_status)) {
                            if (asc.equals(Constant.ASC, ignoreCase = true)) {
                                sortByApprovalStatus(Constant.ASC)
                            } else {
                                sortByApprovalStatus(Constant.DESC)
                            }
                        }
                    }
                })
            }
            R.id.txtfilter -> {
                //  layout_filters.setVisibility(View.VISIBLE);
                requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.GONE
				binding.layoutSizeCount!!.visibility = View.GONE
				binding.recycleviewsearch!!.isEnabled = false
				binding.layoutNodataFound!!.visibility = View.GONE
            }
            R.id.cancel -> {
                setEnabled()
                selectedListItem = ""
                selectedListItem1 = null
				requireActivity().findViewById<LinearLayout>(R.id.hidePopup)!!.startAnimation(bottomDown)
				requireActivity().findViewById<LinearLayout>(R.id.hidePopup)!!.visibility = View.INVISIBLE
            }
            R.id.txtexportpdf -> Utility.dialogcomon(context, "Alert", getString(R.string.pdfmsg), false, "", object : AlertEventInterface {
                override fun yesListner() {
                    GeneratePdf11()
                }

                override fun nesListner() {}
            })
            R.id.txtexport -> Utility.dialogcomon(context, "Alert", getString(R.string.excelmsg), false, "", object : AlertEventInterface {
                override fun yesListner() {
                    if (poReportList.size > 0) {
                        val filename = "status_wise_po_report.xls"
                        val headerArray = arrayOf("Purchase Order No.", "Order Date", "Department", "Project", "Status")
                        val contents = Array(poReportList.size) { arrayOfNulls<String>(5) }
                        var i = 0
                        while (i < poReportList.size) {
                            var j = 0
                            while (j < 5) {
                                if (j == 0) {
                                    contents[i][j] = poReportList[i].purchaseOrderNo
                                } else if (j == 1) {
                                    contents[i][j] = longToString(poReportList[i].orderDate)
                                } else if (j == 2) {
                                    contents[i][j] = poReportList[i].departmentName
                                } else if (j == 3) {
                                    contents[i][j] = poReportList[i].accName
                                } else if (j == 4) {
                                    contents[i][j] = poReportList[i].approvalStatus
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

    private fun GeneratePdf11() {
        if (poReportList.size > 0) {
            val filename = "status_wise_po_report"
            var headerArray: Array<String?>? = null
            headerArray = arrayOf("Purchase Order No.", "Order Date", "Department", "Project", "Status")
            val contents = Array(poReportList.size) { arrayOfNulls<String>(5) }
            for (i in poReportList.indices) {
                for (j in 0..4) {
                    if (j == 0) {
                        contents[i][j] = poReportList[i].purchaseOrderNo
                    } else if (j == 1) {
                        contents[i][j] = Utility.longToString(poReportList[i].orderDate)
                    } else if (j == 2) {
                        contents[i][j] = poReportList[i].departmentName
                    } else if (j == 3) {
                        contents[i][j] = poReportList[i].accName
                    } else if (j == 4) {
                        contents[i][j] = poReportList[i].approvalStatus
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

            /*WriteExcel writeExcel = new WriteExcel(context, filename, headerArray,contents);
                try {
                    writeExcel.write();
                    File dir = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss");
                    File file = new File(dir, filename);
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    Uri apkURI = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider", file);
                    intent.setDataAndType(apkURI, "application/vnd.ms-excel");

                    intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
                    context.startActivity(intent);

                } catch (IOException e) {
                    e.printStackTrace();
                } catch (WriteException e) {
                    e.printStackTrace();
                }*/
        } else {
            Toast.makeText(context, "No data found!", Toast.LENGTH_SHORT).show()
        }
    }

    var projectnameParentDto: ProjectnameParentDto? = null
    var allpartyvenderDto: AllpartyvenderDto? = null
    var searchPOdto: SearchPOdto? = null
    var departmentdto: Departmentdto? = null
    var poReportList: List<SearchPOListdto> = ArrayList()
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                ApiRequestReferralCode.REPORT_GETALLAPPROVAL_REPORT -> {
                    try {
                        /* if (jobject.getString(ApiConstant.STATUS).equalsIgnoreCase("SUCCESS")) {
                            Gson gson = new Gson();
                            searchPOdto= gson.fromJson(String.valueOf(jobject), SearchPOdto.class);
                            searchCount = searchPOdto.getSearchCount();*/
                        try {
                            val gson = Gson()
                            val userListType = object : TypeToken<ArrayList<SearchPOListdto?>?>() {}.type
                            poReportList = gson.fromJson(jsonArray.toString(), userListType)


                            /*Gson gson = new Gson();
                            searchPOdto = gson.fromJson(String.valueOf(jobject), SearchPOdto.class);
                            searchCount = searchPOdto.getTotalElements();

                            if ((searchCount % Constant.PAGE_SIZE) != 0) {
                                Total_page = ((searchCount / Constant.PAGE_SIZE) + 1);
                            } else {
                                Total_page = ((searchCount / Constant.PAGE_SIZE));
                            }*/
							requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + poReportList.size
                            poReportList = searchPOdto!!.content
                        } catch (e: Exception) {
                            e.printStackTrace()
                            searchCount = 0
                        }
                        if (poReportList.size > 0) {
                            // txtsearchresult_size.setText(Constant.total_count + poReportList.size());
                            taskmasterdatas!!.addAll(poReportList)
                            mAdapter!!.notifyDataSetChanged()
                      requireActivity().findViewById<LinearLayout>(R.id.layout_export)!!.visibility = View.VISIBLE
                        } else {
                            // txtsearchresult_size.setText(Constant.total_count + poReportList.size());
                            //layout_filters.setVisibility(View.GONE);
							requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.GONE
                          binding.layoutSizeCount!!.visibility = View.VISIBLE
                           binding.recycleviewsearch!!.isEnabled = false
                          binding.layoutNodataFound!!.visibility = View.VISIBLE
                        }

                        //  Log.i("Project name", viewPodtoresponse1.toString());
                        /* } else {

                        }*/
                    } catch (e: JsonIOException) {
                        e.printStackTrace()
                        hideOverlay(fragmentManager)
                    }
                    hideOverlay(requireActivity().supportFragmentManager)
                }
                ApiRequestReferralCode.GETPURCHASEORDERINFO -> {
                    Log.i("Dashboard Activity", "Dashboard Activity Response::>>> $jobject")
                    hideOverlay(requireActivity().supportFragmentManager)
                    val isCreates = BooleanArray(1)
                    try {
                        //  JSONObject jsonObject = new JSONObject(response_info);
                        //if (jsonObject.has("status")) {
                        if (jobject!!.has("entityId")) {
                            val gson = Gson()
                            viewPodtoresponse1 = gson.fromJson(jobject.toString(), SearchResult::class.java)
                            GeneratePdf()
                        }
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
        }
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
        //txt_workflow.setEnabled(true);
        //  txt_dept.setEnabled(true);
        // txt_project_Name.setEnabled(true);
        // txt_Vender.setEnabled(true);
        //  edt_purchase_order_no.setEnabled(true);
    }

    private fun setDisabled() {
        //  txt_workflow.setEnabled(false);
        // txt_dept.setEnabled(false);
        //  txt_project_Name.setEnabled(false);
        // txt_Vender.setEnabled(false);
        //edt_purchase_order_no.setEnabled(false);
    }

    private fun GeneratePdf() {

        showOverlay(requireActivity().supportFragmentManager)
        val isCreates1 = ProductListAllPDF.instance.createPDF(requireContext(), "pdfname", viewPodtoresponse1)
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
        }
    }

    override fun onCategoryClicked(poid: String?, param: String?) {}
    override fun onItemAction(masterSearch1: Any?) {}
    override fun onCategoryClicked(o: Any?) {
        val masterSearch1 = o as SearchPOListdto?
        val poid = masterSearch1!!.entityId
        if (poid == 0) {
            return
        }

        val jsonObject = JSONObject()
        try {
            jsonObject.put("body", poid.toString() + "")
            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETPURCHASEORDERINFO, jsonObject, onFragmentCommunicator, fragmentManager)
            poStatusReportViewModel.callPurchaseOrderApi(poid.toString())
        } catch (e: JSONException) {
            e.printStackTrace()
        }
    }

    interface OnFragmentInteractionListener {
        fun onFragmentInteraction(uri: Uri?)
    }

    companion object {
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"

        fun newInstance(param1: String?, param2: String?): POAprovalStatusReportDetailsFragment {
            val fragment = POAprovalStatusReportDetailsFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}