package com.aurionpro.gsg_ipms.ui.manage_user.ui

import android.annotation.SuppressLint
import android.media.Image
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter.SpinnerAdapter1
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentOrginfoBinding
import com.aurionpro.gsg_ipms.databinding.FragmentSearchEmpBinding
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.ItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.interfaces.SortAlertEventInterface1
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.manage_user.adapter.SearchEmpAdapter
import com.aurionpro.gsg_ipms.ui.manage_user.data.request.UserManagementRequest
import com.aurionpro.gsg_ipms.ui.manage_user.repository.UserManagementRepository
import com.aurionpro.gsg_ipms.ui.manage_user.viewmodel.UserManagementViewModel
import com.aurionpro.gsg_ipms.ui.manage_user.viewmodel.UserManagementViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.Gson
import com.google.gson.JsonIOException

import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import org.w3c.dom.Text
import java.util.*
import kotlin.collections.ArrayList

class UserManagementFragment : Fragment(), ItemClickListener, View.OnClickListener {

    var mAdapter: SearchEmpAdapter? = null
    private var isDept = false
    private var isRole = false
    private var isOrg = false

    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private lateinit var taskmasterdatas: ArrayList<GetProfileResponse>
    private var manager: LinearLayoutManager? = null
    private var isScrolling = false

    private var currentItem = 0
    private var TotalItem = 0
    private var scrolloutItem = 0
    private var PageNo = 1
    private val searchCount = 1
    private var Total_page = 0
    private var selectedListItem1: spinnerDto? = null
    private var bottomDown: Animation? = null
    private var spinnerList = ArrayList<spinnerDto>()
    private var navController: NavController? = null

    private var DeptList: MutableList<Common> = ArrayList()
    private var OrgList: MutableList<Common> = ArrayList()
    private var RoleList: MutableList<Common> = ArrayList()

    var sortArr1 = arrayOf<String>()
    private var selectedRadio = ""
    private var sortBy = ""

    private lateinit var userManagementViewModel: UserManagementViewModel
	private lateinit var binding: FragmentSearchEmpBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(inflater: LayoutInflater,
                              container: ViewGroup?, savedInstanceState: Bundle?): View? {
		binding= FragmentSearchEmpBinding.inflate(layoutInflater,container,false)
        // context = (MainActivity) getActivity();
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        return binding.root
    }

    private fun requiedApiCall() {
        val jsonObject = ApiHandler.getAllUserProfile(PageNo, Constant.PAGE_SIZE, binding.edtFirstname!!.text.toString(), binding.edtEmpcode!!.text.toString(), binding.edtDesignation!!.text.toString(), binding.txtDept!!.text.toString(), binding.txtRole!!.text.toString() + "", binding.txtOrg!!.hint.toString() + "")
//        RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETALL_USERPROFILE, "", jsonObject, onFragmentCommunicator, fragmentManager)
//        RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETDEPARTMENT, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
//        RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GET_ALL_ROLE_LIST, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
//        RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETORGANIZATION, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)

        val obj = Gson().fromJson(jsonObject.toString(), UserManagementRequest::class.java)
        userManagementViewModel.callAllUserMgntAPI(PageNo, Constant.PAGE_SIZE, obj)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        navController = Navigation.findNavController(view)
        initView()
    }

    private fun getList() {
        taskmasterdatas = ArrayList()
        mAdapter = SearchEmpAdapter(requireActivity(), taskmasterdatas, this)
      binding.recycleviewsearch.adapter = mAdapter
        Utility.initLayout(binding.recycleviewsearch)
        mAdapter!!.notifyDataSetChanged()
    }

    @SuppressLint("WrongConstant")
    private fun initView() {
//        progress = view.findViewById<View>(R.id.progress) as ProgressBar
//        recycleviewsearch = view.findViewById<View>(R.id.recycleviewsearch) as RecyclerView
//        mSwipeRefreshLayout = view.findViewById<View>(R.id.swipeRefreshLayout) as SwipeRefreshLayout
//        cancel = view.findViewById<View>(R.id.cancel) as ImageView
//        confirm = view.findViewById<View>(R.id.confirm) as ImageView
//        listView = view.findViewById<View>(R.id.popup_list) as ListView
//        hidePopup = view.findViewById<View>(R.id.hidePopup) as LinearLayout
//        layout_nodata_found = view.findViewById<View>(R.id.layout_nodata_found) as LinearLayout
//        btnApply = view.findViewById<View>(R.id.btnApply) as Button
//        layout_filter = view.findViewById<View>(R.id.layout_filter) as LinearLayout
//        layout_short = view.findViewById<View>(R.id.layout_short) as LinearLayout
//        txt_dept = view.findViewById<View>(R.id.txt_dept) as TextView
//        txt_org = view.findViewById<View>(R.id.txt_org) as TextView
//        txt_role = view.findViewById<View>(R.id.txt_role) as TextView
//        edt_firstname = view.findViewById<View>(R.id.edt_firstname) as EditText
//        edt_empcode = view.findViewById<View>(R.id.edt_empcode) as EditText
//        edt_designation = view.findViewById<View>(R.id.edt_designation) as EditText
//        btnCancel = view.findViewById<View>(R.id.btnCancel) as TextView
//        txt_clear = view.findViewById<View>(R.id.txt_clear) as TextView
//        popup_header = view.findViewById<View>(R.id.popup_header) as TextView
//        layout_list = view.findViewById<View>(R.id.layout_list) as LinearLayout
//        layout_filters = view.findViewById<View>(R.id.layout_filters) as LinearLayout
//        layout_sizeCount = view.findViewById<View>(R.id.layout_sizeCount) as RelativeLayout
//        btnadduser = view.findViewById<View>(R.id.btnadduser) as Button
//        txtsort = view.findViewById<View>(R.id.txtsort) as TextView
//        txtfilter = view.findViewById<View>(R.id.txtfilter) as TextView
//        txtsearchresult_size = view.findViewById<View>(R.id.txtsearchresult_size) as TextView

       binding.layoutFilters!!.setOnClickListener(this)
		requireActivity().findViewById<LinearLayout>(R.id.layout_short)!!.setOnClickListener(this)
        binding.txtClear!!.setOnClickListener(this)
        binding.btnadduser!!.setOnClickListener(this)
        binding.txtClear!!.setOnClickListener(this)
        requireActivity().findViewById<LinearLayout>(R.id.layout_short)!!.setOnClickListener(this)
       requireActivity().findViewById<TextView>(R.id.txtfilter)!!.setOnClickListener(this)
		requireActivity().findViewById<Button>(R.id.btnCancel)!!.setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.cancel)!!.setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.confirm)!!.setOnClickListener(this)
     binding.txtDept!!.setOnClickListener(this)
        binding.txtOrg!!.setOnClickListener(this)
        binding.txtRole!!.setOnClickListener(this)
       binding.btnApply!!.setOnClickListener(this)

        binding.stopTouch!!.setOnClickListener(this)
        sortArr1 = arrayOf(getString(R.string.sortby_firstname), getString(R.string.sortby_designation))
        selectedRadio = sortArr1[0]
        sortBy = Constant.ASC

        manager = LinearLayoutManager(activity, LinearLayout.VERTICAL, false)
       binding.recycleviewsearch.layoutManager = manager
        Utility.initLayout(binding.recycleviewsearch)
        getList()
        binding.layoutFilters!!.visibility = View.GONE
        binding.layoutList!!.visibility = View.VISIBLE
        binding.layoutSizeCount!!.visibility = View.VISIBLE
		binding.recycleviewsearch.isEnabled = true
		
		binding.recycleviewsearch.addOnScrollListener(object : RecyclerView.OnScrollListener() {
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
            selectedListItem1 = spinnerList[position]
            setEnabled()
            if (selectedListItem1 != null) {
                if (isDept) {
                  binding.txtDept!!.text = selectedListItem1!!.showText.toString()
                } else if (isRole) {
                binding.txtRole!!.text = selectedListItem1!!.showText.toString()
                } else if (isOrg) {
                 binding.txtOrg!!.text = selectedListItem1!!.showText.toString()
                  binding.txtOrg!!.hint = selectedListItem1!!.passText
                }
            }
            binding.hidePopup!!.startAnimation(bottomDown)
           binding.hidePopup!!.visibility = View.INVISIBLE
        }

        val userManagementViewModelProviderFactory = UserManagementViewModelProviderFactory(requireActivity(), UserManagementRepository())
        userManagementViewModel = ViewModelProvider(this, userManagementViewModelProviderFactory).get(UserManagementViewModel::class.java)

        binding.swipeRefreshLayout.setOnRefreshListener {
            refreshItems()
        }

        requiedApiCall()

        userManagementViewModel.getCommon().observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.GETPROFILE_BYID) {
                        val data = response.data?.userProfileByFilter
                        if (data != null) {
                            try {
                                profileResponse = data
                                val gson1 = Gson()
                                val json = gson1.toJson(profileResponse)
                                val jsonObject1: JSONObject
                                try {
                                    jsonObject1 = JSONObject(json)
                                    sharedPreferenceManager!!.setPatientDetails(jsonObject1)
                                } catch (e: JSONException) {
                                    e.printStackTrace()
                                }
                                val bundle = Bundle()
                                bundle.putBoolean(Constant.isActivityEditMode, true)
                                navController!!.navigate(R.id.action_searchEmpFragment_to_userAddEditFragment, bundle)

                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETALL_USERPROFILE) {
                        val list = response.data?.userProfile
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                taskmasterdatas.clear()
                                taskmasterdatas.addAll(list)
                                sort(selectedRadio, sortBy)
                              requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + taskmasterdatas!!.size

                            } else {
                            binding.layoutFilters!!.visibility = View.GONE
                            binding.layoutList!!.visibility = View.GONE
                               binding.layoutSizeCount!!.visibility = View.VISIBLE
                               binding. recycleviewsearch!!.isEnabled = false
                               binding.layoutNodataFound!!.visibility = View.VISIBLE
                              requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + taskmasterdatas!!.size
                            }
                            mAdapter!!.notifyDataSetChanged()
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETDEPARTMENT) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                DeptList.clear()
                                DeptList.addAll(list)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETORGANIZATION) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                OrgList.clear()
                                OrgList.addAll(list)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GET_ALL_ROLE_LIST) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                RoleList.clear()
                                RoleList.addAll(list)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.LOCK_PROFILE) {
                        Utility.hideOverlay(requireActivity().supportFragmentManager)
                        open("User Lock Successfully!")


                    } else if (response.data?.api == ApiRequestReferralCode.UNLOCK_PROFILE) {
                        Utility.hideOverlay(requireActivity().supportFragmentManager)

                        open("User Unlock Successfully!")


                    } else if (response.data?.api == ApiRequestReferralCode.DELETE_PROFILE) {
                        Utility.hideOverlay(requireActivity().supportFragmentManager)
                        open("User Deleted Successfully!")
                    }

                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                }
                is Resource1.Error -> {
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                    response.message?.let { message ->
                        Utility.showToastOverlay(requireActivity().supportFragmentManager, message, R.mipmap.error_icon)
                    }
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(requireActivity().supportFragmentManager)
                }
            }
        }
    }

    private val requiredApiResponse: Unit
        private get() {
            getList()
            val jsonObject = ApiHandler.getAllUserProfile(PageNo, Constant.PAGE_SIZE, "", "", "", "", "" + "", "")
            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETALL_USERPROFILE, "", jsonObject, onFragmentCommunicator, fragmentManager)
            val obj = Gson().fromJson(jsonObject.toString(), UserManagementRequest::class.java)
            userManagementViewModel.callUserProfileByFilterAPI(PageNo, Constant.PAGE_SIZE, obj)
        }

    private fun refreshItems() {
       binding.swipeRefreshLayout!!.isRefreshing = true
		binding.swipeRefreshLayout!!.isEnabled = false
        getList()
        val jsonObject = ApiHandler.getAllUserProfile(PageNo, Constant.PAGE_SIZE, binding.edtFirstname!!.text.toString(), binding.edtEmpcode!!.text.toString(), binding.edtDesignation!!.text.toString(), binding.txtDept!!.text.toString(), binding.txtRole!!.text.toString() + "", binding.txtOrg!!.hint.toString() + "")
        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETALL_USERPROFILE, "", jsonObject, onFragmentCommunicator, fragmentManager)
        val obj = Gson().fromJson(jsonObject.toString(), UserManagementRequest::class.java)
        userManagementViewModel.callUserProfileByFilterAPI(PageNo, Constant.PAGE_SIZE, obj)
    }

    fun onItemsLoadComplete() {
        try {
			binding.swipeRefreshLayout!!.isEnabled = true
			binding.swipeRefreshLayout!!.isRefreshing = false
        } catch (e: Exception) {
        }
    }

    private fun fetchdeta() {
//        progress!!.visibility = View.VISIBLE
        Handler().postDelayed({
            val jsonObject = ApiHandler.getAllUserProfile(PageNo, Constant.PAGE_SIZE,  binding.edtFirstname!!.text.toString(),  binding.edtEmpcode!!.text.toString(),  binding.edtDesignation!!.text.toString(),  binding.txtDept!!.text.toString(),  binding.txtRole!!.text.toString() + "",  binding.txtOrg!!.hint.toString() + "")
            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETALL_USERPROFILE, "", jsonObject, onFragmentCommunicator, fragmentManager)
            val obj = Gson().fromJson(jsonObject.toString(), UserManagementRequest::class.java)
            userManagementViewModel.callUserProfileByFilterAPI(PageNo, Constant.PAGE_SIZE, obj)
//            progress!!.visibility = View.GONE
        }, 500)
    }

    override fun itemClicked(masterSearch1: Any?) {
        val masterSearch = masterSearch1 as GetProfileResponse

        if (Constant.isView) {
            val bundle = Bundle()
            bundle.putBoolean(Constant.isShowProfileByID, true)
            bundle.putString("EntityID", masterSearch.entityId.toString() + "")
            navController!!.navigate(R.id.action_searchEmpFragment_to_profileViewFragment, bundle)
        } else if (Constant.isEdit) {
            val jsonObject1 = JSONObject()
            try {
                jsonObject1.put("body", masterSearch.entityId.toString() + "")
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETPROFILE_BYID, jsonObject1, onFragmentCommunicator, fragmentManager)
                userManagementViewModel.callUserProfileApi(masterSearch.entityId.toString())
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        } else if (Constant.isDelete) {
            Utility.dialogcomon(activity, "Alert", "Are you sure you Want to Delete this user ?", false, "", object : AlertEventInterface {
                override fun yesListner() {
                    val jsonObject1 = JSONObject()
                    try {
                        jsonObject1.put("body", masterSearch.entityId.toString() + "")
                        //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.DELETE, requireActivity(), ApiRequestReferralCode.DELETE_PROFILE, jsonObject1, onFragmentCommunicator, fragmentManager)
                        userManagementViewModel.callDeleteUserProfileAPI(masterSearch.entityId.toString())
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                }

                override fun nesListner() {}
            })
        } else if (Constant.isLock) {
            var msg = ""
            msg = if (masterSearch.isBlocked) {
                "Are you sure you Want to unlock this user ?"
            } else {
                "Are you sure you Want to lock this user ?"
            }
            Utility.dialogcomon(activity, "Alert", msg, false, "", object : AlertEventInterface {
                override fun yesListner() {
                    val jsonObject1 = JSONObject()
                    try {
                        if (masterSearch.isBlocked) {
                            jsonObject1.put("body", masterSearch.entityId.toString() + "")
                            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.UNLOCK_PROFILE, jsonObject1, onFragmentCommunicator, fragmentManager)
                            userManagementViewModel.callUnlockProfileApi(masterSearch.entityId.toString())
                        } else {
                            jsonObject1.put("body", masterSearch.entityId.toString() + "")
                            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.LOCK_PROFILE, jsonObject1, onFragmentCommunicator, fragmentManager)
                            userManagementViewModel.callLockProfileApi(masterSearch.entityId.toString())
                        }
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                }

                override fun nesListner() {}
            })
        }
    }

    override fun onClick(v: View) {
        when (v.id) {
            R.id.btnadduser -> {
                val bundle = Bundle()
                bundle.putBoolean(Constant.isActivityEditMode, false)
                navController!!.navigate(R.id.action_searchEmpFragment_to_userAddEditFragment, bundle)
            }
            R.id.txt_dept -> try {
                Utility.hideSoftKeyboard(activity)
                if (DeptList.size > 0) {
                    isDept = true
                    isOrg = false
                    isRole = false
                    spinnerList = ArrayList()
                   requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "select Department"
                    spinnerList = ArrayList()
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
                    Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                    //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETDEPARTMENT, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                    userManagementViewModel.callDepartmentApi()
                }

                // }
            } catch (e: Exception) {
            }
            R.id.txt_org -> try {
                Utility.hideSoftKeyboard(activity)
                if (OrgList.size > 0) {
                    isDept = false
                    isOrg = true
                    isRole = false
                    spinnerList = ArrayList()
                   requireActivity().findViewById<TextView>(R.id.popup_list)!!.text = "select Organization"
                    spinnerList = ArrayList()
                    var i = 0
                    while (i < OrgList.size) {
                        val dto = spinnerDto()
                        dto.showText = OrgList[i].selectionvalue
                        dto.passText = OrgList[i].selectionid
                        spinnerList.add(dto)
                        i++
                    }
                    setPopupListAdapterProject(spinnerList)
                } else {
                    Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                    //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETORGANIZATION, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                    userManagementViewModel.callOrganizationApi()
                }

                // }
            } catch (e: Exception) {
            }
            R.id.txt_role -> try {
                Utility.hideSoftKeyboard(activity)
                if (RoleList.size > 0) {
                    isDept = false
                    isOrg = false
                    isRole = true
                    spinnerList = ArrayList()
					requireActivity().findViewById<TextView>(R.id.popup_list)!!.text = "select Role"
                    spinnerList = ArrayList()
                    var i = 0
                    while (i < RoleList.size) {
                        val dto = spinnerDto()
                        dto.showText = RoleList[i].selectionvalue
                        dto.passText = RoleList[i].selectionid
                        spinnerList.add(dto)
                        i++
                    }
                    setPopupListAdapterProject(spinnerList)
                } else {
                    Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                    //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GET_ALL_ROLE_LIST, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                    userManagementViewModel.callRoleListAPI()
                }

                // }
            } catch (e: Exception) {
            }
            R.id.btnApply -> {
                PageNo = 1
                Total_page = 1
                closeFilter()
                getList()
                val jsonObject = ApiHandler.getAllUserProfile(PageNo, Constant.PAGE_SIZE, binding.edtFirstname!!.text.toString(), binding.edtEmpcode!!.text.toString(), binding.edtDesignation!!.text.toString(), binding.txtDept!!.text.toString(), binding.txtRole!!.text.toString() + "", binding.txtOrg!!.hint.toString() + "")
                //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETALL_USERPROFILE, "", jsonObject, onFragmentCommunicator, fragmentManager)
                val obj = Gson().fromJson(jsonObject.toString(), UserManagementRequest::class.java)
                userManagementViewModel.callUserProfileByFilterAPI(PageNo, Constant.PAGE_SIZE, obj)
            }
            R.id.cancel -> {
                setEnabled()
                selectedListItem1 = null
               binding.hidePopup!!.startAnimation(bottomDown)
                binding.hidePopup!!.visibility = View.INVISIBLE
            }
            R.id.btnCancel, R.id.stop_touch ->
                closeFilter()
            R.id.txt_clear -> {
            binding.sortLinear!!.removeAllViews()
                sortBy = Constant.ASC
                selectedRadio = sortArr1[0]
                val sortLay1 = Utility.addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1 {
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

                binding.txtDept!!.text = Constant.search_department
				binding.txtDept!!.hint = ""
				binding.txtOrg!!.text = Constant.search_organization
				binding.txtOrg!!.hint = ""
				binding.txtRole!!.text = Constant.search_role
				binding.txtRole!!.hint = ""
				binding.edtFirstname!!.setText("")
				binding.edtEmpcode!!.setText("")
				binding.edtDesignation!!.setText("")
            }
            R.id.txtfilter -> {
                requireActivity().findViewById<TextView>(R.id.txtsort)!!.isEnabled = false
                requireActivity().findViewById<TextView>(R.id.txtfilter)!!.isEnabled = false
				binding.sortLinear!!.removeAllViews()
                val sortLay = Utility.addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1 {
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
                binding.layoutList!!.visibility = View.VISIBLE
                binding.layoutSizeCount!!.visibility = View.VISIBLE
                binding.stopTouch!!.visibility = View.VISIBLE
               binding.recycleviewsearch.isEnabled = false
                binding.layoutNodataFound!!.visibility = View.GONE
            }
            R.id.txtsort -> {
                sortBy = if (sortBy.equals(Constant.ASC, ignoreCase = true)) Constant.DESC else Constant.ASC
                sort(selectedRadio, sortBy)
            }
        }
    }

    private fun closeFilter() {
		binding.layoutFilters!!.startAnimation(AnimationUtils.loadAnimation(context, R.anim.slide_out_right))
        requireActivity().findViewById<TextView>(R.id.txtsort)!!.isEnabled = true
		requireActivity().findViewById<TextView>(R.id.txtfilter)!!.isEnabled = true
		binding.layoutFilters!!.visibility = View.GONE
		binding.layoutList!!.visibility = View.VISIBLE
		binding.layoutSizeCount!!.visibility = View.VISIBLE
        binding.recycleviewsearch.isEnabled = true
        binding.recycleviewsearch.isClickable = true
        binding.stopTouch!!.visibility = View.GONE
        binding.layoutNodataFound!!.visibility = View.GONE
    }

    private fun sort(radio: String, sortingBy: String) {
        if (radio == getString(R.string.sortby_firstname)) {
            sortfirstname(sortingBy)
        } else if (radio == getString(R.string.sortby_designation)) {
            sortDesignation(sortingBy)
        }

        selectedRadio = radio
        sortBy = sortingBy
		requireActivity().findViewById<TextView>(R.id.txtsort)!!.text = sortBy
    }

    private fun sortDept(sorting: String) {
        val arr = arrayOfNulls<String>(1)
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (rhs.department == null) {
                    return@Comparator if (lhs.department == null) 0 else -1
                }
                if (lhs.department == null) {
                    1
                } else rhs.department.compareTo(lhs.department)
                // return rhs.getDepartment().compareTo(lhs.getDepartment());
            })
        } else if (sorting.equals(Constant.ASC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (lhs.department == null) {
                    return@Comparator if (rhs.department == null) 0 else -1
                }
                if (rhs.department == null) {
                    1
                } else lhs.department.compareTo(rhs.department)
            })
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortfirstname(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.firstName.compareTo(lhs.firstName) }
        } else if (sorting.equals(Constant.ASC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.firstName.compareTo(rhs.firstName) }
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortDesignation(sorting: String) {
        if (sorting.equals(Constant.DESC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (rhs.designation == null) {
                    return@Comparator if (lhs.designation == null) 0 else -1
                }
                if (lhs.designation == null) {
                    1
                } else rhs.designation.compareTo(lhs.designation)
            })
        } else if (sorting.equals(Constant.ASC, ignoreCase = true)) {
            Collections.sort(taskmasterdatas, Comparator { lhs, rhs ->
                if (lhs.designation == null) {
                    return@Comparator if (rhs.designation == null) 0 else -1
                }
                if (rhs.designation == null) {
                    1
                } else lhs.designation.compareTo(rhs.designation)
            })
        }
        mAdapter!!.notifyDataSetChanged()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return super.onOptionsItemSelected(item)
    }

    interface OnFragmentInteractionListener {
        fun onFragmentInteraction(uri: Uri?)
    }

    private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
        selectedListItem1 = null
        //ArrayAdapter<String> ad = new ArrayAdapter<String>(getActivity(), R.layout.textcenter, R.id.textItem, salutationList);
        val spinnerAdapter = SpinnerAdapter1(activity, R.layout.textcenter, popupLstItems)
		requireActivity().findViewById<ListView>(R.id.popup_list)!!.adapter = spinnerAdapter
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        binding.hidePopup!!.startAnimation(bottomUp)
        binding.hidePopup!!.visibility = View.VISIBLE
    }

    private fun setEnabled() {
        /* txt_workflow.setEnabled(true);
        txt_dept.setEnabled(true);*/
        // txt_project_Name.setEnabled(true);
        // txt_Vender.setEnabled(true);
        //edt_purchase_order_no.setEnabled(true);
    }

    private fun setDisabled() {
        /*txt_workflow.setEnabled(false);
        txt_dept.setEnabled(false);
        edt_purchase_order_no.setEnabled(false);*/
    }

    var profileResponse: GetProfileResponse? = null
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                ApiRequestReferralCode.GETPROFILE_BYID -> {
                    Log.i("Dashboard Activity", "Dashboard Activity Response::>>> $jobject")
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                    try {
                        if (jobject!!.has("entityId")) {
                            val gson = Gson()
                            profileResponse = gson.fromJson(jobject.toString(), GetProfileResponse::class.java)
                            val gson1 = Gson()
                            val json = gson1.toJson(profileResponse)
                            val jsonObject1: JSONObject
                            try {
                                jsonObject1 = JSONObject(json)
                                sharedPreferenceManager!!.setPatientDetails(jsonObject1)
                            } catch (e: JSONException) {
                                e.printStackTrace()
                            }
                            val bundle = Bundle()
                            bundle.putBoolean(Constant.isActivityEditMode, true)
                            navController!!.navigate(R.id.action_searchEmpFragment_to_userAddEditFragment, bundle)
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                ApiRequestReferralCode.LOCK_PROFILE -> {
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                    try {
                        if (jobject!!.has("username")) {
                            open("User Lock Successfully!")
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                ApiRequestReferralCode.UNLOCK_PROFILE -> {
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                    try {
                        if (jobject!!.has("username")) {
                            open("User Unlock Successfully!")
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                ApiRequestReferralCode.DELETE_PROFILE -> {
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                    open("User Deleted Successfully!")
                }
                ApiRequestReferralCode.GETDEPARTMENT -> try {
                    val gson = Gson()
                    DeptList = ArrayList()
                    var i = 0
                    while (i < jsonArray?.length()!!) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
//                            DeptList.add(patientResponseDto)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                        i++
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    Utility.hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GET_ALL_ROLE_LIST -> try {
                    val gson = Gson()
                    RoleList = ArrayList()
                    var i = 0
                    while (i < jsonArray!!.length()) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
//                            RoleList.add(patientResponseDto)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                        i++
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    Utility.hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETORGANIZATION -> try {
                    val gson = Gson()
                    OrgList = ArrayList()
                    var i = 0
                    while (i < jsonArray!!.length()) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
//                            OrgList.add(patientResponseDto)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                        i++
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    Utility.hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETALL_USERPROFILE -> {
                    val gson1 = Gson()
                    if (jsonArray!!.length() > 0) {
                        var i = 0
                        while (i < jsonArray.length()) {
                            var jsonobject: JSONObject? = null
                            try {
                                jsonobject = jsonArray.getJSONObject(i)
                                val patientResponseDto = gson1.fromJson(jsonobject.toString(), GetProfileResponse::class.java)
                                taskmasterdatas.add(patientResponseDto)
                                sort(selectedRadio, sortBy)
                            } catch (e: JSONException) {
                                e.printStackTrace()
                            }
                            i++
                        }
						requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + taskmasterdatas!!.size
                    } else {
                        binding.layoutFilters!!.visibility = View.GONE
                        binding.layoutList!!.visibility = View.GONE
                        binding.layoutSizeCount!!.visibility = View.VISIBLE
                        binding.recycleviewsearch!!.isEnabled = false
                        binding.layoutNodataFound!!.visibility = View.VISIBLE
						requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + taskmasterdatas!!.size
                    }
                    mAdapter!!.notifyDataSetChanged()
                }
				
				else -> {}
			}
        }

        override fun OnComminicateErrorListner(api: ApiRequestReferralCode?, jsonObject: JSONObject?, error: String?) {
            try {
                if (jsonObject!!.has("status")) {
                    if (jsonObject.getString("status").equals(ApiConstant.NOT_FOUND, ignoreCase = true)) {
                        requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + 0
                        binding.layoutFilters!!.visibility = View.GONE
                        binding.layoutList!!.visibility = View.GONE
                        binding.layoutSizeCount!!.visibility = View.VISIBLE
                        binding.recycleviewsearch.isEnabled = false
                        binding.layoutNodataFound!!.visibility = View.VISIBLE
                    } else {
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
                    Utility.showToastOverlay(requireActivity().supportFragmentManager, error, R.mipmap.error_icon)
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }
    }

    fun open(msg: String?) {
        Utility.dialogcomon(activity, "Alert", msg, true, "OK", object : AlertEventInterface {
            override fun yesListner() {
                getList()
                val jsonObject = ApiHandler.getAllUserProfile(PageNo, Constant.PAGE_SIZE, binding.edtFirstname!!.text.toString(), binding.edtEmpcode!!.text.toString(), binding.edtDesignation!!.text.toString(), binding.txtDept!!.text.toString(), binding.txtRole!!.text.toString() + "", binding.txtOrg!!.hint.toString() + "")
                //RestApiJsonArrayCall.Companion.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETALL_USERPROFILE, "", jsonObject, onFragmentCommunicator, fragmentManager)
                val obj = Gson().fromJson(jsonObject.toString(), UserManagementRequest::class.java)
                userManagementViewModel.callUserProfileByFilterAPI(PageNo, Constant.PAGE_SIZE, obj)
            }

            override fun nesListner() {}
        })
    }
}