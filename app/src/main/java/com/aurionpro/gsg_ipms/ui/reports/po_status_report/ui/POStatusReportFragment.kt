package com.aurionpro.gsg_ipms.ui.reports.po_status_report.ui

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import android.os.Bundle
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
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.POReportStatusCountAdapter
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentPoStatusReportBinding
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.model.report.POstatusReportCountDto
import com.aurionpro.gsg_ipms.model.report.PostatusReportCountResultDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.model.viewpo.ViewPodto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.RestApiJsonArrayCall.Companion.instance
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.POStatusReportRepository
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.TicketMisRepository
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.POStatusReportViewModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.POStatusReportViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.TicketMisViewModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.TicketMisViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.aurionpro.gsg_ipms.utility.Validate
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken

import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

class POStatusReportFragment : BaseFragment(), View.OnClickListener, CategoryItemClickListener {
    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var isProjectname = false
    private var isVender = false
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var mAdapter: POReportStatusCountAdapter? = null
    private var postatusCountResultDtoList: MutableList<PostatusReportCountResultDto>? = null
    private var manager: LinearLayoutManager? = null
    private var isScrolling = false
    private var currentItem = 0
    private var TotalItem = 0
    private var scrolloutItem = 0
    private var PageNo = 1
    private val searchCount = 1
    private var Total_page = 0
    private var selectedListItem = ""
    private var selectedListItem1: spinnerDto? = null
    var consumerProfile: ConsumerProfile? = null
    var bottomDown: Animation? = null
    private var navController: NavController? = null

    private var mListener: OnFragmentInteractionListener? = null
    private lateinit var poStatusReportViewModel: POStatusReportViewModel
	private lateinit var binding : FragmentPoStatusReportBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            mParam1 = requireArguments().getString(ARG_PARAM1)
            mParam2 = requireArguments().getString(ARG_PARAM2)
        }

        val poStatusReportRepository = POStatusReportRepository(requireActivity())
        val poStatusReportViewModelProviderFactory = POStatusReportViewModelProviderFactory(requireActivity(), poStatusReportRepository)
        poStatusReportViewModel = ViewModelProvider(this, poStatusReportViewModelProviderFactory).get(POStatusReportViewModel::class.java)

        requiredApiResponse
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        navController = Navigation.findNavController(view)
        initView()
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        binding = FragmentPoStatusReportBinding.inflate(layoutInflater, container, false)
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        return binding.root
    }

    @SuppressLint("WrongConstant")
    private fun initView() {

      binding.txtProjectname!!.setOnClickListener(this)
      binding.btnCancel!!.setOnClickListener(this)
      binding.btnApply!!.setOnClickListener(this)
     	binding.txtfilter!!.setOnClickListener(this)
    requireActivity().findViewById<ImageView>(R.id.cancel)!!.setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.confirm)!!.setOnClickListener(this)
        initLayout()
        manager = LinearLayoutManager(activity, LinearLayout.VERTICAL, false)
       binding.recycleviewsearch!!.layoutManager = manager

        // getList();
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
                }
            }
         binding.hidePopup!!.startAnimation(bottomDown)
         binding.hidePopup!!.visibility = View.INVISIBLE
        }

        poStatusReportViewModel.getCommon().observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.PROJECTSNAME) {

                        val list = response.data?.list
                        if (list != null) {
                            projectnameList = list
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.REPORT_GETAPPROVAL_COUNT) {
                        val list = response.data?.approvalCount
                        if (list != null) {
                            poApprovalCountList = list

                            if (poApprovalCountList.isNotEmpty()) {
                             binding.layoutSizeCount!!.visibility = View.VISIBLE
                              binding.layoutNodataFound!!.visibility = View.GONE
                              requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.VISIBLE
                                postatusCountResultDtoList!!.addAll(poApprovalCountList)
                                mAdapter!!.notifyDataSetChanged()
                               binding.recycleviewsearch!!.isEnabled = true
                            } else {
								requireActivity().findViewById<LinearLayout>(R.id.layout_filters)!!.visibility = View.VISIBLE
								requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.GONE
								binding.layoutNodataFound!!.visibility = View.VISIBLE
                                binding.recycleviewsearch!!.isEnabled = false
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
            mAdapter = POReportStatusCountAdapter(requireActivity(), postatusCountResultDtoList!!, this)
            binding.recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }

    private val requiredApiResponse: Unit
        private get() {
//            val jsonObject1 = JSONObject()
            //instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.PROJECTSNAME, "", null, onFragmentCommunicator, fragmentManager)
            poStatusReportViewModel.callProjectNameApi()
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
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.btnApply -> {

                postatusCountResultDtoList = ArrayList()
                PageNo = 1
                Total_page = 1
                list
                val jsonObject1 = JSONObject()
                try {
                    if (!binding.txtProjectname!!.text.toString().equals(Constant.hint_Search_by_project, ignoreCase = true)) {
                        jsonObject1.put("body", binding.txtProjectname!!.hint)
                        //instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.REPORT_GETAPPROVAL_COUNT, "", jsonObject1, onFragmentCommunicator, fragmentManager)
                        poStatusReportViewModel.callApprovalCountApi(binding.txtProjectname!!.hint.toString())
                    } else {
                        Toast.makeText(context, "Select Project!", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                }
            }
            R.id.btnCancel -> {
              binding.txtProjectname!!.text = Constant.hint_Search_by_project
             binding.layoutSizeCount!!.visibility = View.GONE
            }
            R.id.cancel -> {
                setEnabled()
                selectedListItem = ""
                selectedListItem1 = null
                binding.hidePopup!!.startAnimation(bottomDown)
                binding.hidePopup!!.visibility = View.INVISIBLE
            }
        }
    }

    var projectnameParentDto: ProjectnameParentDto? = null
    var pOstatusReportCountDto: POstatusReportCountDto? = null

    var projectnameList: List<Common> = ArrayList()
    var poApprovalCountList: List<PostatusReportCountResultDto> = ArrayList()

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

    override fun onCategoryClicked(status: String?, param: String?) {
        if (status != "" && status != null) {
            val bundle = Bundle()
            bundle.putString(Constant.ARG_PARAM1, status)
            bundle.putString(Constant.ARG_PARAM2, binding.txtProjectname!!.hint.toString() + "")
            navController!!.navigate(R.id.action_POStatusReportFragment_to_POAprovalStatusReportDetailsFragment, bundle)
        }
    }

    override fun onItemAction(masterSearch: Any?) {

    }

    interface OnFragmentInteractionListener {
        fun onFragmentInteraction(uri: Uri?)
    }

    companion object {
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"
        private const val REQUEST_ID_MULTIPLE_PERMISSIONS = 201

        fun newInstance(param1: String?, param2: String?): POStatusReportFragment {
            val fragment = POStatusReportFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}