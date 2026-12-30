package com.aurionpro.gsg_ipms.ui.reports.asset_report.ui

import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.media.Image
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
import android.widget.AdapterView.OnItemSelectedListener
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.AssetsReportAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentAssetsReportBinding
import com.aurionpro.gsg_ipms.excel_export.WriteExcel
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.model.assets.AssetCountDto
import com.aurionpro.gsg_ipms.model.periodic.PeriodicReportDto
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.pdf_task.ReportPDF
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.AssetReportRepository
import com.aurionpro.gsg_ipms.ui.reports.asset_report.viewmodel.AssetReportViewModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.AssetReportViewModelProviderFactory
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.google.gson.JsonIOException
import jxl.write.WriteException
import java.io.File
import java.io.IOException
import java.util.*

class AssetReportFragment : BaseFragment(), View.OnClickListener, CategoryItemClickListener {
    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var mAdapter: AssetsReportAdapter? = null
    private var postatusCountResultDtoList: MutableList<AssetCountDto>? = null
    private var manager: LinearLayoutManager? = null
    private var isScrolling = false
    private var currentItem = 0
    private var TotalItem = 0
    private var scrolloutItem = 0
    private var PageNo = 1
    private var searchCount = 1
    private var Total_page = 0
    var consumerProfile: ConsumerProfile? = null
    var bottomDown: Animation? = null
    var selectedDistrict = ""
    var selectedState = ""
    
    private val radioButton: RadioButton? = null
    private var wiseReport = "PROJECT"
    private var mListener: OnFragmentInteractionListener? = null
    private val isChecking = true
    
    var Spinarr = arrayOf<String?>("Select Category", "1.City Wise Count", "2.Category Wise Count", "3.Sub-Category Wise Count","4.Account Wise Count", "5.Unique SiteID Wise Count", "6.City &Sub-Category Wise Count", "7.Unique Site ID & SubCategoy Wise Count")
    var wisearr = arrayOf("", "CITY", "CATEGORY", "SUBCATEGORY", "PROJECT", "LOCATION", "CITYSUBCATEGORY", "LOCATIONSUBCATEGORY")
    private lateinit var assetReportViewModel: AssetReportViewModel
	private lateinit var binding : FragmentAssetsReportBinding
    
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
		binding = FragmentAssetsReportBinding.inflate(layoutInflater,container,false)
		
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
        
       requireActivity().findViewById<ImageView>(R.id.cancel).setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.confirm).setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtsort).setOnClickListener(this)
        
        val popupLstItems = ArrayList<spinnerDto>()
        val dto1 = spinnerDto("City Wise Count", "CITY")
        val dto2 = spinnerDto("Categoty Wise Count", "CATEGOTY")
        popupLstItems.add(dto1)
        popupLstItems.add(dto2)
        val aa: ArrayAdapter<*> = ArrayAdapter<Any?>(requireActivity(), android.R.layout.simple_spinner_item, Spinarr)
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
       binding.spinner!!.adapter = aa
		
		binding.spinner!!.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View?, i: Int, l: Long) {
                if (i > 0) {
                    wiseReport = wisearr[i]
                    postatusCountResultDtoList = null
                    postatusCountResultDtoList = ArrayList()
                    PageNo = 1
                    Total_page = 1
                    if (wiseReport == "CITY" || wiseReport == "LOCATION" || wiseReport == "CATEGORY" || wiseReport == "PROJECT") {
						binding.lblsecond!!.visibility = View.INVISIBLE
                        if (wiseReport == "CITY") {
							binding.lblfirst!!.text = "CityName"
                        } else if (wiseReport == "CATEGORY") {
							binding.lblfirst!!.text = "Category Name"
                        } else if (wiseReport == "PROJECT") {
							binding.lblfirst!!.text = "Account Name"
                        } else if (wiseReport == "LOCATION") {
							binding.lblfirst!!.text = "Unique SiteID Name"
                        }
                    } else if (wiseReport == "SUBCATEGORY") {
						binding.lblsecond!!.visibility = View.INVISIBLE
						binding.lblfirst!!.text = "Category Name"
                    } else if (wiseReport == "LOCATION") {
						binding.lblsecond!!.visibility = View.INVISIBLE
						binding.lblfirst!!.text = "Unique SiteID Name"
                    } else if (wiseReport == "CITYSUBCATEGORY") {
						binding.lblsecond!!.visibility = View.VISIBLE
						binding.lblfirst!!.text = "City Name"
						binding.lblsecond!!.text = "Sub-Category Name"
                    } else if (wiseReport == "LOCATIONSUBCATEGORY") {
						binding.lblsecond!!.visibility = View.VISIBLE
						binding.lblfirst!!.text = "Unique SiteID Name"
						binding.lblsecond!!.text = "Sub-Category Name"
                    } else {
						binding.lblsecond!!.visibility = View.VISIBLE
                    }
                    list
                    val jobrole = sharedPreferenceManager!!.getStringValue(Constant.ROLEJOB, "")
                    if (jobrole!!.contains(Constant.ROLE_TEAMLEADER)) {
                        try {
                            selectedDistrict = sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")!!.split("@@").toTypedArray()[0]
                            selectedState = sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")!!.split("@@").toTypedArray()[1]
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                    val jsonObject = ApiHandler.getAssetCountInput(PageNo, Constant.PAGE_SIZE, wiseReport, selectedDistrict, selectedState)
                    //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETASSETSCOUNT, "", jsonObject, onFragmentCommunicator, fragmentManager)
                    
                    assetReportViewModel.callAssetReportApi(wiseReport, selectedDistrict, selectedState)
                }
            }
            
            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }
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
                        fetchdeta()
                    }
                }
            }
        })
        
        val assetReportRepository = AssetReportRepository(requireActivity())
        val assetReportViewModelProviderFactory = AssetReportViewModelProviderFactory(requireActivity(), assetReportRepository)
        assetReportViewModel = ViewModelProvider(this, assetReportViewModelProviderFactory).get(AssetReportViewModel::class.java)
        
        assetReportViewModel.getCommon().observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.GETASSETSCOUNT) {
                        val list = response.data?.list
                        if (list != null) {
                            try {
								binding.layoutSizeCount!!.visibility = View.VISIBLE
								binding.layoutNodataFound!!.visibility = View.GONE
                                
                                assetCountDtoList = list
                                searchCount = assetCountDtoList.size
								binding.txtsearchresultSize!!.text = Constant.total_count + searchCount
                                val periodicReportResultDtos = assetCountDtoList
                                
                                if (periodicReportResultDtos.size > 0) {
                                    postatusCountResultDtoList!!.addAll(periodicReportResultDtos)
                                    mAdapter!!.notifyDataSetChanged()
									binding.txtexport!!.visibility = View.VISIBLE
                                } else {
									binding.layoutFilters!!.visibility = View.VISIBLE
									binding.layoutSizeCount!!.visibility = View.GONE
									binding.recycleviewsearch!!.isEnabled = false
									binding.layoutNodataFound!!.visibility = View.VISIBLE
                                }
                                
                            } catch (e: JsonIOException) {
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
            postatusCountResultDtoList = ArrayList()
            mAdapter = AssetsReportAdapter(requireActivity(), postatusCountResultDtoList!!, this)
			binding.recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }
    
    private fun fetchdeta() {
        Handler().postDelayed({
            val jobrole = sharedPreferenceManager!!.getStringValue(Constant.ROLEJOB, "")
            if (jobrole!!.contains(Constant.ROLE_TEAMLEADER)) {
                selectedDistrict = sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")!!.split("@@").toTypedArray()[0]
                selectedState = sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")!!.split("@@").toTypedArray()[1]
            }
            val jsonObject = ApiHandler.getAssetCountInput(PageNo, Constant.PAGE_SIZE, wiseReport, selectedDistrict, selectedState)
            
            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETASSETSCOUNT, jsonObject, onFragmentCommunicator, fragmentManager)
            assetReportViewModel.callAssetReportApi(wiseReport, selectedDistrict, selectedState)
            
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
    
    override fun onClick(view: View) {
        when (view.id) {
            R.id.txtexportpdf -> Utility.dialogcomon(context, "Alert", getString(R.string.pdfmsg), false, "", object : AlertEventInterface {
                override fun yesListner() {
                    GeneratePdf11()
                }
                
                override fun nesListner() {}
            })
            R.id.txtexport -> Utility.dialogcomon(context, "Alert", getString(R.string.excelmsg), false, "", object : AlertEventInterface {
                override fun yesListner() {
                    if (postatusCountResultDtoList!!.size > 0) {
                        val filename = "Asset_report.xls"
                        lateinit var headerArray: Array<String>
                        var contents: Array<Array<String?>>? = null
                        if (wiseReport == "CITY" || wiseReport == "LOCATION" || wiseReport == "SUBCATEGORY" || wiseReport == "CATEGORY" || wiseReport == "PROJECT") {
                            val header_size = 2
                            headerArray = arrayOf("City Name","Count")
                            contents = Array(postatusCountResultDtoList!!.size) { arrayOfNulls(header_size) }
                            var i = 0
                            while (i < postatusCountResultDtoList!!.size) {
                                var j = 0
                                while (j < header_size) {
                                    if (j == 0) {
                                        if (wiseReport == "CITY" || wiseReport == "LOCATION" || wiseReport == "CATEGORY" || wiseReport == "SUBCATEGORY" || wiseReport == "PROJECT") {
											binding.lblsecond!!.visibility = View.INVISIBLE
                                            if (wiseReport == "CITY") {
                                                contents[i][j] = postatusCountResultDtoList!![i].parent //"CityName";
                                                headerArray[j] = "City Name"
                                            } else if (wiseReport == "SUBCATEGORY") {
                                                contents[i][j] = postatusCountResultDtoList!![i].parent //"Sub Category Name";
                                                headerArray[j] = "Sub Category Name"
                                            } else if (wiseReport == "CATEGORY") {
                                                contents[i][j] = postatusCountResultDtoList!![i].parent //"Category Name";
                                                headerArray[j] = "Categoty Name"
                                            } else if (wiseReport == "PROJECT") {
                                                contents[i][j] = postatusCountResultDtoList!![i].parent //"Account Name";
                                                headerArray[j] = "Project Name"
                                            } else if (wiseReport == "LOCATION") {
                                                contents[i][j] = postatusCountResultDtoList!![i].parent //"Unique SiteID Name";
                                                headerArray[j] = "Unique SiteID Name"
                                            }
                                        }
                                    } else if (j == 1) {
                                        contents[i][j] = postatusCountResultDtoList!![i].count.toString()
                                        headerArray[j] = "Count"
                                    }
                                    j++
                                }
                                i++
                            }
                        } else if (wiseReport == "PROJECT" || wiseReport == "CITYSUBCATEGORY" || wiseReport == "LOCATIONSUBCATEGORY") {
                            // headerArray = new String[]{"City Name", "SUBCATEGORY","Count"};
                            val header_size = 3
                            headerArray = arrayOf("Project Name","Search Count","Count")
                            contents = Array(postatusCountResultDtoList!!.size) { arrayOfNulls(header_size) }
                            var i = 0
                            while (i < postatusCountResultDtoList!!.size) {
                                var j = 0
                                while (j < header_size) {
                                    if (j == 0) {
                                        if (wiseReport == "PROJECT") {
                                            contents[i][j] = postatusCountResultDtoList!![i].parent
                                            headerArray[j] = "Project Name"
                                        } else if (wiseReport == "CITYSUBCATEGORY") {
                                            contents[i][j] = postatusCountResultDtoList!![i].parent
                                            headerArray[j] = "City Name"
                                        } else if (wiseReport == "LOCATIONSUBCATEGORY") {
                                            contents[i][j] = postatusCountResultDtoList!![i].parent
                                            headerArray[j] = "Unique SiteID Name"
                                        }
                                    } else if (j == 1) {
                                        if (wiseReport == "PROJECT") {
                                            contents[i][j] = if (postatusCountResultDtoList!![i].child != null) postatusCountResultDtoList!![i].child.toString() + "" else ""
                                            headerArray[j] = "Search Count"
                                        } else if (wiseReport == "CITYSUBCATEGORY") {
                                            contents[i][j] = if (postatusCountResultDtoList!![i].child != null) postatusCountResultDtoList!![i].child.toString() + "" else ""
                                            headerArray[j] = "Category-Name"
                                        } else if (wiseReport == "LOCATIONSUBCATEGORY") {
                                            contents[i][j] = if (postatusCountResultDtoList!![i].child != null) postatusCountResultDtoList!![i].child.toString() + "" else ""
                                            headerArray[j] = "Sub-Category-Name"
                                        }
                                    } else if (j == 2) {
                                        if (wiseReport == "PROJECT") {
                                            contents[i][j] = postatusCountResultDtoList!![i].count.toString() + ""
                                            headerArray[j] = "Count"
                                        } else if (wiseReport == "CITYSUBCATEGORY") {
                                            contents[i][j] = postatusCountResultDtoList!![i].count.toString() + ""
                                            headerArray[j] = "Count"
                                        } else if (wiseReport == "LOCATIONSUBCATEGORY") {
                                            contents[i][j] = postatusCountResultDtoList!![i].count.toString() + ""
                                            headerArray[j] = "Count"
                                        }
                                    }
                                    j++
                                }
                                i++
                            }
                        }
                        val writeExcel = WriteExcel(context!!, filename, headerArray, contents!!)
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
    var assetCountDtoList: List<AssetCountDto> = ArrayList()
    
    private fun viewReportPdf(filename: String) {
        try {
            val dir = File(context?.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss")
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
        Thread {
            if (postatusCountResultDtoList!!.size > 0) {
                val filename = "Asset_report"
                var headerArray: Array<String?>? = null
                var contents: Array<Array<String?>>? = null
                if (wiseReport == "CITY" || wiseReport == "LOCATION" || wiseReport == "CATEGORY" || wiseReport == "PROJECT") {
                    val header_size = 2
                    headerArray = arrayOfNulls(header_size)
                    contents = Array(postatusCountResultDtoList!!.size) { arrayOfNulls(header_size) }
                    for (i in postatusCountResultDtoList!!.indices) {
                        for (j in 0 until header_size) {
                            if (j == 0) {
                                if (wiseReport == "CITY" || wiseReport == "LOCATION" || wiseReport == "CATEGORY" || wiseReport == "PROJECT") {
									binding.lblsecond!!.visibility = View.INVISIBLE
                                    if (wiseReport == "CITY") {
                                        contents[i][j] = postatusCountResultDtoList!![i].parent //"CityName";
                                        headerArray[j] = "City Name"
                                    } else if (wiseReport == "CATEGORY") {
                                        contents[i][j] = postatusCountResultDtoList!![i].parent //"Category Name";
                                        headerArray[j] = "Categoty Name"
                                    } else if (wiseReport == "PROJECT") {
                                        contents[i][j] = postatusCountResultDtoList!![i].parent //"Account Name";
                                        headerArray[j] = "Project Name"
                                    } else if (wiseReport == "LOCATION") {
                                        contents[i][j] = postatusCountResultDtoList!![i].parent //"Unique SiteID Name";
                                        headerArray[j] = "Unique SiteID Name"
                                    }
                                }
                            } else if (j == 1) {
                                contents[i][j] = postatusCountResultDtoList!![i].count.toString()
                                headerArray[j] = "Count"
                            }
                        }
                    }
                } else if (wiseReport == "PROJECT" || wiseReport == "CITYSUBCATEGORY" || wiseReport == "LOCATIONSUBCATEGORY") {
                    // headerArray = new String[]{"City Name", "SUBCATEGORY","Count"};
                    val header_size = 3
                    headerArray = arrayOfNulls(header_size)
                    contents = Array(postatusCountResultDtoList!!.size) { arrayOfNulls(header_size) }
                    for (i in postatusCountResultDtoList!!.indices) {
                        for (j in 0 until header_size) {
                            if (j == 0) {
                                if (wiseReport == "PROJECT") {
                                    contents[i][j] = postatusCountResultDtoList!![i].parent
                                    headerArray[j] = "Project Name"
                                } else if (wiseReport == "CITYSUBCATEGORY") {
                                    contents[i][j] = postatusCountResultDtoList!![i].parent
                                    headerArray[j] = "City Name"
                                } else if (wiseReport == "LOCATIONSUBCATEGORY") {
                                    contents[i][j] = postatusCountResultDtoList!![i].parent
                                    headerArray[j] = "Unique SiteID Name"
                                }
                            } else if (j == 1) {
                                if (wiseReport == "PROJECT") {
                                    contents[i][j] = if (postatusCountResultDtoList!![i].child != null) postatusCountResultDtoList!![i].child.toString() + "" else ""
                                    headerArray[j] = "Search Count"
                                } else if (wiseReport == "CITYSUBCATEGORY") {
                                    contents[i][j] = if (postatusCountResultDtoList!![i].child != null) postatusCountResultDtoList!![i].child.toString() + "" else ""
                                    headerArray[j] = "Sub-Category-Name"
                                } else if (wiseReport == "LOCATIONSUBCATEGORY") {
                                    contents[i][j] = if (postatusCountResultDtoList!![i].child != null) postatusCountResultDtoList!![i].child.toString() + "" else ""
                                    headerArray[j] = "Sub-Category-Name"
                                }
                            } else if (j == 2) {
                                if (wiseReport == "PROJECT") {
                                    contents[i][j] = postatusCountResultDtoList!![i].count.toString() + ""
                                    headerArray[j] = "Count"
                                } else if (wiseReport == "CITYSUBCATEGORY") {
                                    contents[i][j] = postatusCountResultDtoList!![i].count.toString() + ""
                                    headerArray[j] = "Count"
                                } else if (wiseReport == "LOCATIONSUBCATEGORY") {
                                    contents[i][j] = postatusCountResultDtoList!![i].count.toString() + ""
                                    headerArray[j] = "Count"
                                }
                            }
                        }
                    }
                }
                Utility.showOverlay(requireActivity().supportFragmentManager)
                val isCreates1 = ReportPDF.instance.createPDF(requireActivity(), filename, headerArray!!, contents!!)
                Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
                Utility.hideOverlay(requireActivity().supportFragmentManager)
                if (isCreates1) {
                    viewReportPdf(filename)
                }
            } else {
                Toast.makeText(context, "No data found!", Toast.LENGTH_SHORT).show()
            }
        }.start()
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
            val imm = context?.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }
    
    override fun onCategoryClicked(status: String?, param: String?) {}
    override fun onItemAction(masterSearch: Any?) {
        // custom dialog
    }
    
    interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        fun onFragmentInteraction(uri: Uri?)
    }
    
    companion object {
        // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"
        private const val REQUEST_ID_MULTIPLE_PERMISSIONS = 201
        fun newInstance(param1: String?, param2: String?): AssetReportFragment {
            val fragment = AssetReportFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}