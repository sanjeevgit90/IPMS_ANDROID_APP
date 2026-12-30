package com.aurionpro.gsg_ipms.ui.ticket_master.ui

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
import android.view.Window
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.webkit.WebView
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentTicketDetailsBinding
import com.aurionpro.gsg_ipms.excel_export.WriteExcel
import com.aurionpro.gsg_ipms.interfaces.*
import com.aurionpro.gsg_ipms.model.product.CategoryDto
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.model.ticket.TicketSearchDto
import com.aurionpro.gsg_ipms.model.ticket.TicketSearchresultDto
import com.aurionpro.gsg_ipms.model.ticket.ViewTicketByIdDto
import com.aurionpro.gsg_ipms.model.ticket.ViewTicketByIdResultDto
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.model.user.UserProfileDto
import com.aurionpro.gsg_ipms.model.vendorparty.AllpartyvenderDto
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.pdf_task.ReportPDF
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.ticket_master.adapter.TicketSearchAdapter
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.request.AllTicketsRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.repository.AddTicketRepository
import com.aurionpro.gsg_ipms.ui.ticket_master.viewmodel.TicketDetailsViewModel
import com.aurionpro.gsg_ipms.ui.ticket_master.viewmodel.TicketDetailsViewModelProviderFactory
import com.aurionpro.gsg_ipms.utility.*
import com.aurionpro.gsg_ipms.utility.Utility.addSortToFilter
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.longToString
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

class TicketDetailsFragment : BaseFragment(), View.OnClickListener, CategoryItemClickEditListener {

    private lateinit var binding:FragmentTicketDetailsBinding

    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var isticketType = false
    private var isaccountname = false
    private var isStatus = false
    private var isPriority = false
    private var isTicketOwner = false
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var mAdapter: TicketSearchAdapter? = null
    private var taskmasterdatas: MutableList<TicketSearchresultDto>? = null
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
    private var dialog: Dialog? = null
    private val viewTicketByIdDto: ViewTicketByIdDto? = null
    private val categoryDto: CategoryDto? = null
    private val subcategoryDto: CategoryDto? = null
    private var mListener: OnFragmentInteractionListener? = null
    private val CategoryName: String? = null
    private var subCategoryName: String? = null
    var sortArr1 = arrayOf<String>()
    private var selectedRadio = ""
    private var sortBy = ""

    private var navController: NavController? = null
    private lateinit var ticketDetailViewModel: TicketDetailsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            mParam1 = requireArguments().getString(ARG_PARAM1)
            mParam2 = requireArguments().getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTicketDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        navController = Navigation.findNavController(view)
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        initView(view)
    }

    @SuppressLint("WrongConstant")
    private fun initView(view: View) {
        binding.txtAccountName!!.setOnClickListener(this)
        binding.txtTicketType!!.setOnClickListener(this)
        binding.txtStatus!!.setOnClickListener(this)
        binding.txtPriority!!.setOnClickListener(this)
        binding.txtTicketOwner!!.setOnClickListener(this)
        binding.txtClear!!.setOnClickListener(this)
        binding.txtFromdate!!.setOnClickListener(this)
        binding.txtTodate!!.setOnClickListener(this)
        binding.btnCancel!!.setOnClickListener(this)
        binding.btnApply!!.setOnClickListener(this)
        requireActivity().findViewById<TextView>(R.id.txtfilter)!!.setOnClickListener(this)
        requireActivity().findViewById<ImageView>(R.id.cancel)!!.setOnClickListener(this)
        requireActivity().findViewById<ImageView>(R.id.confirm)!!.setOnClickListener(this)
        requireActivity().findViewById<TextView>(R.id.txtsort)!!.setOnClickListener(this)
        requireActivity().findViewById<ImageView>(R.id.txtexport)!!.setOnClickListener(this)
        requireActivity().findViewById<ImageView>(R.id.txtexportpdf)!!.setOnClickListener(this)
        binding.btnaddticket!!.setOnClickListener(this)
        binding.stopTouch!!.setOnClickListener(this)

        sortArr1 = arrayOf(getString(R.string.sortby_TicketNo), getString(R.string.sortby_ticket_title),
                getString(R.string.sortby_assetName), getString(R.string.sortby_ticket_type),
                getString(R.string.sortby_status), getString(R.string.sortby_priority), getString(R.string.sortby_ticket_owner),
                getString(R.string.sortby_Assignedto), getString(R.string.sortby_create_date)
        )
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
            if (isaccountname || isTicketOwner) {
                selectedListItem1 = spinnerList[position]
            } else {
                selectedListItem = salutationList[position]
            }
            setEnabled()
            if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
                if (isticketType) {
                    binding.txtTicketType!!.text = selectedListItem
                } else if (isaccountname) {
                    binding.txtAccountName!!.text = selectedListItem1!!.showText.toString()
                    binding.txtAccountName!!.hint = selectedListItem1!!.passText
                } else if (isStatus) {
                    binding.txtStatus!!.text = selectedListItem
                } else if (isPriority) {
                    binding.txtPriority!!.text = selectedListItem
                } else if (isTicketOwner) {
                    binding.txtTicketOwner!!.text = selectedListItem1!!.showText.toString()
                    binding.txtTicketOwner!!.hint = selectedListItem1!!.passText
                }
            }
            binding.hidePopup!!.startAnimation(bottomDown)
            binding.hidePopup!!.visibility = View.INVISIBLE
        }


        val addTicketRepository = AddTicketRepository(requireActivity())
        val viewModelProviderFactory = TicketDetailsViewModelProviderFactory(requireActivity(), addTicketRepository)
        ticketDetailViewModel = ViewModelProvider(this, viewModelProviderFactory).get(TicketDetailsViewModel::class.java)

        requiredApiResponse

        ticketDetailViewModel.getCommon().observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.GETALLTICKETDATA) {

                        val list = response.data?.allTicketDto
                        if (list != null) {
                            searchCount = list.totalElements
                            Total_page = searchCount / Constant.PAGE_SIZE + 1
                            requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + searchCount
                            ticketList = list.content

                            if (ticketList.isNotEmpty()) {
                                taskmasterdatas!!.clear()
                                taskmasterdatas!!.addAll(ticketList)
                                sort(selectedRadio, sortBy)
                                mAdapter!!.notifyDataSetChanged()
                                requireActivity().findViewById<RelativeLayout>(R.id.layout_export)!!.visibility = View.VISIBLE
                            } else {
                                requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + searchCount
                                requireActivity().findViewById<LinearLayout>(R.id.layout_filters)!!.visibility = View.GONE
                                binding.stopTouch!!.visibility = View.GONE
                                requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.GONE
                                requireActivity().findViewById<LinearLayout>(R.id.layout_sizeCount)!!.visibility = View.VISIBLE
                                binding.recycleviewsearch!!.isEnabled = false
                                binding.layoutNodataFound!!.visibility = View.VISIBLE
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETMANAGER) {
                        val list = response.data?.list
                        if (list != null) {
                            getuserList = list
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.PROJECTSNAME) {
                        val list = response.data?.list
                        if (list != null) {
                            projectnameList = list
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLCATEGORY) {
                        val list = response.data?.list
                        if (list != null) {
                            categoryList = list
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETTICKETVIEW) {
                        val data = response.data?.ticketViewData
                        if (data != null) {
                            ticketbyIDobj = data
                        }
                        dialogTicketView()
                    }
                    hideOverlay(requireActivity().supportFragmentManager)
                }
                is Resource1.Error -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    ErrorResponseCommonFile(requireActivity(), response.errorData, response.message, requireActivity().supportFragmentManager)
                }
                is Resource1.Loading -> {
                    //Log.d("Loading..", "initView: ")
                    Utility.showOverlay(requireActivity().supportFragmentManager)
                }
            }
        }
    }

    private val list: Unit
        private get() {
            taskmasterdatas = ArrayList()
            mAdapter = TicketSearchAdapter(requireActivity(), taskmasterdatas!!, this, Constant.F_TAG_TICKET_DETAILS)
            binding.recycleviewsearch.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }

    private val requiredApiResponse: Unit
        private get() {
            val jsonObject1 = JSONObject()

            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETMANAGER, "", null, onFragmentCommunicator, fragmentManager)
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.PROJECTSNAME, "", null, onFragmentCommunicator, fragmentManager)
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLCATEGORY, "", null, onFragmentCommunicator, fragmentManager)

//            ticketDetailViewModel.callManagerApi()
//            ticketDetailViewModel.callProjectsApi()
//            ticketDetailViewModel.callAllCategoryApi()

            val jsonObject = ApiHandler.ticketSearchInput(PageNo, Constant.PAGE_SIZE, "", "", "", "", "", "", "", "", "")
            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.GETALLTICKETDATA, jsonObject, onFragmentCommunicator, fragmentManager)

            val obj = Gson().fromJson(jsonObject.toString(), AllTicketsRequest::class.java)
            ticketDetailViewModel.callTicketsApi(PageNo, Constant.PAGE_SIZE, obj)

        }

    private fun fetchdeta() {
//        progress!!.visibility = View.VISIBLE
        Handler().postDelayed({
            val ticketNo = binding.edtSearchByTicket!!.text.toString()
            val assets = binding.edtSearchByAsset!!.text.toString()
            val accountName = binding.txtAccountName!!.hint.toString() + ""
            val ticketType = binding.txtTicketType!!.text.toString()
            val status = binding.txtStatus!!.text.toString()
            val priority = binding.txtPriority!!.text.toString()
            val ticketowner = binding.txtTicketOwner!!.hint.toString() + ""
            //  String ticketowner = binding.txtTicketOwner.getText().toString() + "";
            val fromdate = binding.txtFromdate!!.text.toString()
            val todate = binding.txtTodate!!.text.toString()
            //  Utility.showOverlay(context.getSupportFragmentManager());
            val jsonObject = ApiHandler.ticketSearchInput(PageNo, Constant.PAGE_SIZE, ticketNo, assets, accountName, ticketType, status, priority, ticketowner, fromdate, todate)

            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLTICKETDATA, jsonObject, onFragmentCommunicator, fragmentManager)

            val obj = Gson().fromJson(jsonObject.toString(), AllTicketsRequest::class.java)
            ticketDetailViewModel.callAllTicketsApi(PageNo, Constant.PAGE_SIZE, obj)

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

    private fun sortByTicketTitle(sorting: String) {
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

    private fun sortByAssetName(sorting: String) {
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
                    if (rhs.assetName == null) {
                        return@Comparator if (rhs.assetName == null) 0 else -1
                    }
                    if (lhs.assetName == null) {
                        1
                    } else rhs.assetName.compareTo(lhs.assetName)
                })
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByTicketType(sorting: String) {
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
                    if (rhs.ticketType == null) {
                        return@Comparator if (rhs.ticketType == null) 0 else -1
                    }
                    if (lhs.ticketType == null) {
                        1
                    } else rhs.ticketType.compareTo(lhs.ticketType)
                })
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByStatus(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.ticketStatus.compareTo(rhs.ticketStatus) }
            } else {
                Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.ticketStatus.compareTo(lhs.ticketStatus) }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByPriority(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    if (lhs.priority == null) {
                        return@Comparator if (rhs.priority == null) 0 else -1
                    }
                    if (rhs.priority == null) {
                        1
                    } else lhs.priority.compareTo(rhs.priority)
                })
            } else {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    if (rhs.priority == null) {
                        return@Comparator if (lhs.priority == null) 0 else -1
                    }
                    if (lhs.priority == null) {
                        1
                    } else rhs.priority.compareTo(lhs.priority)
                })
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByTicketOwner(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    if (lhs.ticketOwner == null) {
                        return@Comparator if (rhs.ticketOwner == null) 0 else -1
                    }
                    if (rhs.ticketOwner == null) {
                        1
                    } else lhs.ticketOwner.compareTo(rhs.ticketOwner)
                })
            } else {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    if (rhs.ticketOwner == null) {
                        return@Comparator if (lhs.ticketOwner == null) 0 else -1
                    }
                    if (lhs.ticketOwner == null) {
                        1
                    } else rhs.ticketOwner.compareTo(lhs.ticketOwner)
                })
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortByAssignedto(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    if (lhs.assignName == null) {
                        return@Comparator if (rhs.assignName == null) 0 else -1
                    }
                    if (rhs.assignName == null) {
                        1
                    } else lhs.assignName.compareTo(rhs.assignName)
                })
            } else {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    if (rhs.assignName == null) {
                        return@Comparator if (lhs.assignName == null) 0 else -1
                    }
                    if (lhs.assignName == null) {
                        1
                    } else rhs.assignName.compareTo(lhs.assignName)
                })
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
                    if (lhs.createdDate == null) {
                        return@Comparator if (rhs.createdDate == null) 0 else -1
                    }
                    if (rhs.createdDate == null) {
                        return@Comparator 1
                    }
                    val d1 = lhs.createdDate
                    val d2 = rhs.createdDate
                    if (d1 < d2) -1 else if (d1 < d2) 1 else 0 //-1 d2-d1,1 d1-d2, 0 d1 =d2
                })
            } else {
                Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                    if (rhs.createdDate == null) {
                        return@Comparator if (lhs.createdDate == null) 0 else -1
                    }
                    if (lhs.createdDate == null) {
                        return@Comparator 1
                    }
                    val d1 = lhs.createdDate
                    val d2 = rhs.createdDate
                    if (d1 > d2) -1 else if (d1 > d2) 1 else 0 //-1 d2-d1,1 d1-d2, 0 d1 =d2
                })
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortTicketNo(sorting: String) {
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

//    private fun setTitle(title: String) {
//        context!!.supportActionBar!!.title = title
//    }

    /* @Override
     public boolean onBackPressed() {
         setTitle("My Walk");
         return true;
     }
       */
    override fun onClick(view: View) {
        when (view.id) {
            R.id.txt_ticket_type -> {
                setDisabled()
                isticketType = true
                isaccountname = false
                isStatus = false
                isPriority = false
                isTicketOwner = false
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.select_ticket_type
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
                isaccountname = false
                isStatus = true
                isPriority = false
                isTicketOwner = false
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.select_status
                salutationList = ArrayList()
                salutationList.add(Constant.select_status)
                salutationList.add("OPEN")
                salutationList.add("RESOLVED")
                salutationList.add("ESCALATED")
                salutationList.add("FORWARDED")
                salutationList.add("RE-ASSIGNED")
                salutationList.add("CLOSE")
                salutationList.add("ONHOLD")
                salutationList.add("PENDING")
                setPopupListAdapter(salutationList)
            }
            R.id.txt_priority -> {
                setDisabled()
                isticketType = false
                isaccountname = false
                isStatus = false
                isPriority = true
                isTicketOwner = false
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.select_priority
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
                isaccountname = false
                isStatus = false
                isPriority = false
                isTicketOwner = true
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.hint_serach_by_po_status
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select owner"
                spinnerList = ArrayList()
                try {
                    if (getuserList.size > 0) {
                        val dto1 = spinnerDto()
                        dto1.showText = Constant.hint_Search_by_vender
                        dto1.passText = ""
                        spinnerList.add(dto1)
                        var i = 0
                        while (i < getuserList.size) {
                            val dto = spinnerDto()
                            dto.showText = getuserList[i].selectionvalue
                            dto.passText = getuserList[i].selectionid
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.txt_account_name -> {
                setDisabled()
                isticketType = false
                isaccountname = true
                isStatus = false
                isPriority = false
                isTicketOwner = false
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.hint_Search_by_project
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Account Name"
                //salutationList = new ArrayList<String>();
                spinnerList = ArrayList()
                try {
                    if (projectnameList.size > 0) {
                        val dto1 = spinnerDto()
                        dto1.showText = Constant.hint_Search_by_vender
                        dto1.passText = ""
                        spinnerList.add(dto1)
                        var i = 0
                        while (i < projectnameList.size) {
                            val dto = spinnerDto()
                            dto.showText = projectnameList[i].selectionvalue
                            dto.passText = projectnameList[i].selectionid
                            spinnerList.add(dto)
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
                val ticketNo = binding.edtSearchByTicket!!.text.toString()
                val assets = binding.edtSearchByTicket.text.toString()
                val accountName = binding.txtAccountName!!.hint.toString() + ""
                val ticketType = binding.txtTicketType!!.text.toString()
                val status = binding.txtStatus!!.text.toString()
                val priority = binding.txtPriority!!.text.toString()
                val ticketowner = binding.txtTicketOwner!!.hint.toString() + ""

                //String ticketowner = binding.txtTicketOwner.getText().toString() + "";
                val fromdate = binding.txtFromdate!!.text.toString()
                val todate = binding.txtTodate!!.text.toString()
                if (fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true) || !fromdate.equals(Constant.hint_Search_by_From_Date, ignoreCase = true) && !todate.equals(Constant.hint_Search_by_To_Date, ignoreCase = true)) {
                    closeFilter()
                    val jsonObject = ApiHandler.ticketSearchInput(PageNo, Constant.PAGE_SIZE, ticketNo, assets, accountName, ticketType, status, priority, ticketowner, fromdate, todate)

                    //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLTICKETDATA, jsonObject, onFragmentCommunicator, fragmentManager)
                    val obj = Gson().fromJson(jsonObject.toString(), AllTicketsRequest::class.java)
                    ticketDetailViewModel.callAllTicketsApi(PageNo, Constant.PAGE_SIZE, obj)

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
                if (sortLay.parent != null) {
                    (sortLay.parent as ViewGroup).removeView(sortLay)
                }
                requireActivity().findViewById<RelativeLayout>(R.id.sortLinear)!!.addView(sortLay)
                requireActivity().findViewById<RelativeLayout>(R.id.sortLinear)!!.visibility = View.VISIBLE
                requireActivity().findViewById<LinearLayout>(R.id.layout_filters)!!.startAnimation(AnimationUtils.loadAnimation(context, R.anim.slide_in_right))
                requireActivity().findViewById<LinearLayout>(R.id.layout_filters)!!.visibility = View.VISIBLE
                requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.VISIBLE
                requireActivity().findViewById<LinearLayout>(R.id.layout_sizeCount)!!.visibility = View.VISIBLE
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
            R.id.confirm -> {
                setEnabled()
                if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
                    if (isticketType) {
                        binding.txtTicketType!!.text = selectedListItem
                    } else if (isaccountname) {
                        binding.txtAccountName!!.text = selectedListItem1!!.showText.toString()
                        binding.txtAccountName!!.hint = selectedListItem1!!.passText
                    } else if (isStatus) {
                        binding.txtStatus!!.text = selectedListItem
                    } else if (isPriority) {
                        binding.txtPriority!!.text = selectedListItem
                    } else if (isTicketOwner) {
                        binding.txtTicketOwner!!.text = selectedListItem1!!.showText.toString()
                        binding.txtTicketOwner!!.hint = selectedListItem1!!.passText
                    }
                }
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
                    if (ticketList.size > 0) {
                        val filename = "ticket_master_report.xls"
                        val headerArray = arrayOf("Ticket No. ", " Unique Site ID", " Serial No", "Priority", " Category", " Sub Category", "Incident Description", " Incident Date", " Closed Date", " Ticket Status", " Ticket Owner Name", " Assign Name", " Created By")
                        val header_size = 13
                        val contents = Array(ticketList.size) { arrayOfNulls<String>(header_size) }
                        var i = 0
                        while (i < ticketList.size) {
                            var j = 0
                            while (j < header_size) {
                                if (j == 0) {
                                    contents[i][j] = ticketList[i].ticketNo
                                } else if (j == 1) {
                                    contents[i][j] = ticketList[i].location
                                } else if (j == 2) {
                                    contents[i][j] = ticketList[i].serialNo
                                } else if (j == 3) {
                                    contents[i][j] = ticketList[i].priority
                                } else if (j == 4) {
                                    contents[i][j] = ticketList[i].ticketCategory
                                } else if (j == 5) {
                                    contents[i][j] = ticketList[i].ticketSubcategory
                                } else if (j == 6) {
                                    contents[i][j] = ticketList[i].description
                                } else if (j == 7) {
                                    contents[i][j] = longToString(ticketList[i].createdDate)
                                } else if (j == 8) {
                                    contents[i][j] = longToString(ticketList[i].ticketClosedTime)
                                } else if (j == 9) {
                                    contents[i][j] = ticketList[i].ticketStatus
                                } else if (j == 10) {
                                    contents[i][j] = ticketList[i].ticketOwnerName
                                } else if (j == 11) {
                                    contents[i][j] = ticketList[i].assignName
                                } else if (j == 12) {
                                    contents[i][j] = ticketList[i].createdBy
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
                binding.edtSearchByTicket.setText("")
                binding.edtSearchByTicket!!.setText("")
                binding.txtAccountName!!.text = Constant.Search_by_account_name
                binding.txtAccountName!!.hint = ""
                binding.txtTicketType!!.text = Constant.select_ticket_type
                binding.txtTicketType!!.hint = ""
                binding.txtStatus!!.text = Constant.select_status
                binding.txtPriority!!.text = Constant.select_priority
                binding.txtFromdate!!.text = ""
                binding.txtTodate!!.text = ""
                binding.txtTicketOwner!!.text = Constant.select_ticket_owner
                binding.txtTicketOwner!!.hint = ""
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
                val datePickerDialog1 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                    val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year + " " + mHH + ":" + mMM + ":" + mSS
                    binding.txtFromdate!!.text = entereddob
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
                val datePickerDialog2 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                    val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year + " " + mHH1 + ":" + mMM1 + ":" + mSS1
                    binding.txtTodate!!.text = entereddob
                }, mYear1, mMonth1, mDay1)
                datePickerDialog2.show()
            }
            R.id.btnaddticket -> {
                val bundle = Bundle()
                bundle.putBoolean(Constant.isActivityEditMode, false)
                navController!!.navigate(R.id.action_ticketDetailsFragment_to_addTicketFragment, bundle)
            }
        }
    }

    private fun closeFilter() {
        requireActivity().findViewById<LinearLayout>(R.id.layout_filters)!!.startAnimation(AnimationUtils.loadAnimation(context, R.anim.slide_out_right))
        requireActivity().findViewById<TextView>(R.id.txtsort)!!.isEnabled = true
        requireActivity().findViewById<TextView>(R.id.txtfilter)!!.isEnabled = true
        requireActivity().findViewById<LinearLayout>(R.id.layout_filters)!!.visibility = View.GONE
        requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.VISIBLE
        requireActivity().findViewById<LinearLayout>(R.id.layout_sizeCount)!!.visibility = View.VISIBLE
        binding.recycleviewsearch!!.isEnabled = true
        binding.recycleviewsearch!!.isClickable = true
        binding.stopTouch!!.visibility = View.GONE
        binding.layoutNodataFound!!.visibility = View.GONE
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
        } else if (radio == getString(R.string.sortby_priority)) {
            sortByPriority(sortingBy)
        } else if (radio == getString(R.string.sortby_ticket_owner)) {
            sortByTicketOwner(sortingBy)
        } else if (radio == getString(R.string.sortby_Assignedto)) {
            sortByAssignedto(sortingBy)
        } else if (radio == getString(R.string.sortby_create_date)) {
            sortByCreateDate(sortingBy)
        }
        selectedRadio = radio
        sortBy = sortingBy
        requireActivity().findViewById<TextView>(R.id.txtsort)!!.text = sortBy
    }

    var projectnameParentDto: ProjectnameParentDto? = null
    var allpartyvenderDto: AllpartyvenderDto? = null
    lateinit var ticketSearchDto: TicketSearchDto
    var userProfileDto: UserProfileDto? = null
    var projectnameList: List<Common> = ArrayList()
    var categoryList: List<Common> = ArrayList()
    var getuserList: List<Common> = ArrayList()
    var ticketList: List<TicketSearchresultDto> = ArrayList()
    var subCategoriList: List<StateDto> = ArrayList()
    var ticketbyIDList: List<ViewTicketByIdResultDto> = ArrayList()
    var ticketbyIDobj: ViewTicketByIdResultDto? = null
    var viewTicketByIdResultDtos: List<ViewTicketByIdResultDto>? = null

    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                ApiRequestReferralCode.GETSUBALLCATEGORY -> {
                    try {
                        if (jsonArray!!.length() > 0) {
                            val gson = Gson()
                            val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                            subCategoriList = gson.fromJson(jsonArray.toString(), userListType)
                            //get Category by servcie
                            if (subCategoriList.size <= 0) {
                                Toast.makeText(context, "No data Found!", Toast.LENGTH_SHORT).show()
                            } else {
                                var j = 0
                                while (j < subCategoriList.size) {
                                    if (subCategoriList[j].selectionid == viewTicketByIdResultDtos!![0].subCategory) {
                                        subCategoryName = subCategoriList[j].selectionvalue
                                    }
                                    j++
                                }
                                dialogTicketView()
                            }
                        }
                    } catch (e: NumberFormatException) {
                    } catch (e: JsonIOException) {
                        hideOverlay(fragmentManager)
                    }
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETALLCATEGORY -> try {
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    categoryList = gson.fromJson(jsonArray.toString(), userListType)
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.PROJECTSNAME -> try {
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    projectnameList = gson.fromJson(jsonArray.toString(), userListType)
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETMANAGER -> try {
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    getuserList = gson.fromJson(jsonArray.toString(), userListType)
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETALLTICKETDATA -> {
                    try {
                        //  if(jsonArray.length()>0){
                        try {
                            try {
                                val gson = Gson()
                                ticketSearchDto = gson.fromJson(jobject.toString(), TicketSearchDto::class.java)
                                searchCount = ticketSearchDto.totalElements
                                Total_page = searchCount / Constant.PAGE_SIZE + 1
                                requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + searchCount
                                ticketList = ticketSearchDto.content
                            } catch (e: Exception) {
                                e.printStackTrace()
                                searchCount = 0
                            }
                            //
                            /*  Gson gson = new Gson();
                                Type userListType = new TypeToken<ArrayList<TicketSearchresultDto>>(){}.getType();
                                ticketList =gson.fromJson(jsonArray.toString(), userListType);

                                searchCount = ticketList.size();*/
                            if (ticketList.size > 0) {
                                taskmasterdatas!!.addAll(ticketList)
                                sort(selectedRadio, sortBy)
                                mAdapter!!.notifyDataSetChanged()
                                requireActivity().findViewById<RelativeLayout>(R.id.layout_export)!!.visibility = View.VISIBLE
                            } else {
                                requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + searchCount
                                requireActivity().findViewById<LinearLayout>(R.id.layout_filters)!!.visibility = View.GONE
                                binding.stopTouch!!.visibility = View.GONE
                                requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.GONE
                                requireActivity().findViewById<LinearLayout>(R.id.layout_sizeCount)!!.visibility = View.VISIBLE
                                binding.recycleviewsearch!!.isEnabled = false
                                binding.layoutNodataFound!!.visibility = View.VISIBLE
                            }
                        } catch (e: NumberFormatException) {
                        } catch (e: JsonIOException) {
                            hideOverlay(fragmentManager)
                        }
                        /* }
                        else{
                            Utility.showToastOverlay(context.getSupportFragmentManager(),"No data found!",R.mipmap.error_icon);
                            return;
                        }*/
                        /*if (jobject.getString(ApiConstant.STATUS).equalsIgnoreCase("SUCCESS")) {
                            Gson gson = new Gson();
                            ticketSearchDto = gson.fromJson(String.valueOf(jobject), TicketSearchDto.class);
                            searchCount = ticketSearchDto.getSearchCount();
                            Total_page = ((searchCount / Constant.PAGE_SIZE) + 1);
                            requireActivity().findViewById<TextView>(R.id.txtsearchresult_size).setText("Total Search Result : " + searchCount);
                            List<TicketSearchresultDto> searchPOListdtos = ticketSearchDto.getSearchResults();
                            if (searchPOListdtos.size() > 0) {
                                taskmasterdatas.addAll(searchPOListdtos);
                                mAdapter.notifyDataSetChanged();
                            } else {
                                requireActivity().findViewById<LinearLayout>(R.id.layout_filters).setVisibility(View.GONE);
                                requireActivity().findViewById<LinearLayout>(R.id.layout_list).setVisibility(View.GONE);
                                requireActivity().findViewById<LinearLayout>(R.id.layout_sizeCount).setVisibility(View.VISIBLE);
                                recycleviewsearch.setEnabled(false);
                                layout_nodata_found.setVisibility(View.VISIBLE);
                            }

                        } else {

                        }*/
                    } catch (e: JsonIOException) {
                        e.printStackTrace()
                        hideOverlay(fragmentManager)
                    }
                    hideOverlay(activity!!.supportFragmentManager)
                }
                ApiRequestReferralCode.GETTICKETVIEW -> {
                    hideOverlay(fragmentManager)
                    val gson = Gson()
                    ticketbyIDobj = gson.fromJson(jobject.toString(), ViewTicketByIdResultDto::class.java)
                    dialogTicketView()
                }

                else -> {}
            }
        }

        ///Error
        override fun OnComminicateErrorListner(api: ApiRequestReferralCode?, jsonObject: JSONObject?, error: String?) {
            try {
                if (jsonObject!!.has("status")) {
                    if (jsonObject.has("message")) {
                        showToastOverlay(activity!!.supportFragmentManager, jsonObject.getString("message"), R.mipmap.error_icon)
                    }
                } else if (jsonObject.has("statusCode")) {
                    val jsonArray = JSONArray(jsonObject.getString("errorDetail"))
                    if (jsonArray is JSONArray) {
                        var errors = ""
                        for (i in 0 until jsonArray.length()) {
                            errors += jsonArray[i].toString()
                        }
                        showToastOverlay(activity!!.supportFragmentManager, errors, R.mipmap.error_icon)
                    } else {
                        showToastOverlay(activity!!.supportFragmentManager, jsonObject.getString("errorDetail"), R.mipmap.error_icon)
                    }
                } else {
                    showToastOverlay(activity!!.supportFragmentManager, error, R.mipmap.error_icon)
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        } /* @Override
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
        binding.txtAccountName!!.isEnabled = true
        binding.txtTicketType!!.isEnabled = true
        binding.txtStatus!!.isEnabled = true
        binding.txtPriority!!.isEnabled = true
        binding.txtTicketOwner!!.isEnabled = true
        binding.edtSearchByTicket.isEnabled = true
        binding.edtSearchByTicket!!.isEnabled = true
    }

    private fun setDisabled() {
        binding.txtAccountName!!.isEnabled = false
        binding.txtTicketType!!.isEnabled = false
        binding.txtStatus!!.isEnabled = false
        binding.txtPriority!!.isEnabled = false
        binding.txtTicketOwner!!.isEnabled = false
        binding.edtSearchByTicket.isEnabled = false
        binding.edtSearchByTicket!!.isEnabled = false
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
        binding.recycleviewsearch!!.layoutAnimation = controller
    }

    fun hideKeyboard() {
        val view = requireActivity().currentFocus
        if (view != null) {
            val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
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
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Ticket No</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketNo}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Asset Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.assetName}</td>
  </tr>
  </table>
<h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;;padding:4px">Basic Details</h3>
<table style="width:100%;font-size: 13px;">  <tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Account Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.accountName}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Contact Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.contactName}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Email Id</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.email}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Phone No</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.phone}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Category</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.category}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Sub-Category</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.subCategory}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Ticket Title</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketTitle}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Problem Description</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.description}</td>
 </tr>
  </table>
<h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;;padding:4px">Ticket Classifications</h3>
<table style="width:100%;font-size: 13px; ">  <tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Ticket Owner</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketOwnerName}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Ticket Type</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketType}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Priority</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.priority}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Create Date Time</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${longToString(viewTicketByIdResultDtos[i]!!.createddate)}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">SLA Resolution Date Time</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${longToString(viewTicketByIdResultDtos[i]!!.resolutionDate)}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Channel</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.channel}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Classification</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.classifications}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Resolution</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.resolution}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Status</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketStatus}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Ticket Closed Date Time</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${longToString(viewTicketByIdResultDtos[i]!!.ticketClosedTime)}</td>
  </tr>
  </table>
<h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;;padding:4px">Ticket Assignment</h3>
<table style="width:100%;font-size: 13px; ">  <tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Assigned To</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.assignName}</td>
  </tr>
  </table>
"""
                // "</body></html>";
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
//                jsonObject1.put("body", id)
//                RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETTICKETVIEW, jsonObject1, onFragmentCommunicator, fragmentManager)
                ticketDetailViewModel.callViewTicketApi(id)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }
    }

    override fun onItemAction(masterSearch1: Any?) {}

    override fun onItemEdit(id: String?) {
        val bundle = Bundle()
        bundle.putBoolean(Constant.isActivityEditMode, true)
        bundle.putString(Constant.ticketID, id.toString())
        navController!!.navigate(R.id.action_ticketDetailsFragment_to_addTicketFragment, bundle)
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
            e.message?.let { Log.v("error", it) }
        }
    }

    private fun GeneratePdf11() {
        if (ticketList.size > 0) {
            val filename = "ticket_master_report"
            var headerArray: Array<String?>? = null
            headerArray = arrayOf("Ticket No. ", " Unique Site ID", " Serial No", "Priority", " Category", " Sub Category", "Incident Description", " Incident Date", " Closed Date", " Ticket Status", " Ticket Owner Name", " Assign Name", " Created By")
            val header_size = 13
            val contents = Array(ticketList.size) { arrayOfNulls<String>(header_size) }
            for (i in ticketList.indices) {
                for (j in 0 until header_size) {
                    if (j == 0) {
                        contents[i][j] = ticketList[i].ticketNo
                    } else if (j == 1) {
                        contents[i][j] = ticketList[i].location
                    } else if (j == 2) {
                        contents[i][j] = ticketList[i].serialNo
                    } else if (j == 3) {
                        contents[i][j] = ticketList[i].priority
                    } else if (j == 4) {
                        contents[i][j] = ticketList[i].ticketCategory
                    } else if (j == 5) {
                        contents[i][j] = ticketList[i].ticketSubcategory
                    } else if (j == 6) {
                        contents[i][j] = ticketList[i].description
                    } else if (j == 7) {
                        contents[i][j] = Utility.longToString(ticketList[i].createdDate)
                    } else if (j == 8) {
                        contents[i][j] = Utility.longToString(ticketList[i].ticketClosedTime)
                    } else if (j == 9) {
                        contents[i][j] = ticketList[i].ticketStatus
                    } else if (j == 10) {
                        contents[i][j] = ticketList[i].ticketOwnerName
                    } else if (j == 11) {
                        contents[i][j] = ticketList[i].assignName
                    } else if (j == 12) {
                        contents[i][j] = ticketList[i].createdBy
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
        fun newInstance(param1: String?, param2: String?): TicketDetailsFragment {
            val fragment = TicketDetailsFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}