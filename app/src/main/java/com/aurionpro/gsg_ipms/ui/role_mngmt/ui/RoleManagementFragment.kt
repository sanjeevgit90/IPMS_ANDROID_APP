package com.aurionpro.gsg_ipms.ui.role_mngmt.ui

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.core.util.Pair
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.RoleListAdapter
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentRoleMngmntBinding
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.assginmenu.AssignMenuRightDto
import com.aurionpro.gsg_ipms.model.emp_user_request.MenuRight
import com.aurionpro.gsg_ipms.model.menu.Childmenu
import com.aurionpro.gsg_ipms.model.product.CategoryDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.ticket.ViewTicketByIdDto
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.RestApiJsonArrayCall
import com.aurionpro.gsg_ipms.network.RestApiJsonCall
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.CreateRoleRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.RoleManagementRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.CreateRoleProviderFactory
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.CreateRoleViewModel
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.RoleManagementProviderFactory
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.RoleManagementViewModel
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.dialogcomon
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.JsonObject
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.lang.Long
import java.util.*

class RoleManagementFragment : BaseFragment(), View.OnClickListener, CategoryItemClickListener {
    // TODO: Rename and change types of parameters
    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
//    private var txt_account_name: TextView? = null
//    private var txt_ticket_type: TextView? = null
//    private var txt_status: TextView? = null
//    private var txt_priority: TextView? = null
//    private var txt_ticket_owner: TextView? = null
    private var txt_clear: TextView? = null
//    private val txt_fromdate: TextView? = null
//    private val txt_todate: TextView? = null
    private var btnCancel /*, txtsort*/: TextView? = null
    private var isticketType = false
    private var isaccountname = false
    private var isStatus = false
    private var isPriority = false
    private var isTicketOwner = false
    private var listView: ListView? = null
    private var hidePopup: LinearLayout? = null
    private var layout_filters: LinearLayout? = null
    private var layout_list: LinearLayout? = null
    private var layout_nodata_found: LinearLayout? = null
    private var layout_sizeCount: LinearLayout? = null
    private var btnApply: Button? = null
    private var context: MainActivity? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var recycleviewsearch: RecyclerView? = null
    private var mAdapter: RoleListAdapter? = null
    private var taskmasterdatas: MutableList<AssignMenuRightDto>? = null
    private var manager: LinearLayoutManager? = null
    private var progress: ProgressBar? = null
    private var isScrolling = false
    private var txtsearchresult_size: TextView? = null

    /*txtfilter,*/
    private var popup_header: TextView? = null
    private var cancel: ImageView? = null
    private var confirm: ImageView? = null
    private var currentItem = 0
    private var TotalItem = 0
    private var scrolloutItem //
            = 0
    private var edt_search_by_ticket: EditText? = null
//    private var edt_search_by_asset: EditText? = null
    private var PageNo = 1
    private val searchCount = 1
    private val Total_page = 0
    private var selectedListItem = ""
    private var selectedListItem1: spinnerDto? = null
    var consumerProfile: ConsumerProfile? = null
    var bottomDown: Animation? = null
    private val dialog: Dialog? = null
    private val viewTicketByIdDto: ViewTicketByIdDto? = null
    private val categoryDto: CategoryDto? = null
    private val subcategoryDto: CategoryDto? = null
    private var mListener: OnFragmentInteractionListener? = null
    private val CategoryName: String? = null
    private val subCategoryName: String? = null
    private var btnaddrole: Button? = null
    private var navController: NavController? = null
    private var searchRole: EditText? = null
    private var mCurFilter: String? = null
    private lateinit var roleManagementViewModel: RoleManagementViewModel
	private lateinit var binding:FragmentRoleMngmntBinding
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
    ): View? {
        return inflater.inflate(R.layout.fragment_role_mngmnt, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        navController = Navigation.findNavController(view)
        context = activity as? MainActivity
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        initView(view)
    }

    @SuppressLint("WrongConstant")
    private fun initView(view: View?) {
        progress = view?.findViewById<View>(R.id.progress) as ProgressBar
        recycleviewsearch =  view?.findViewById<View>(R.id.recycleviewsearch) as RecyclerView
        searchRole =  view?.findViewById<View>(R.id.searchRole) as EditText

//        txt_account_name =  view?.findViewById<View>(R.id.txt_account_name) as TextView
//        txt_ticket_type =  view?.findViewById<View>(R.id.txt_ticket_type) as TextView
//        txt_status =  view?.findViewById<View>(R.id.txt_status) as TextView
//        txt_priority =  view?.findViewById<View>(R.id.txt_priority) as TextView
//        txt_ticket_owner =  view?.findViewById<View>(R.id.txt_ticket_owner) as TextView

        edt_search_by_ticket =  view?.findViewById<View>(R.id.edt_search_by_ticket) as EditText
//        edt_search_by_asset =  view?.findViewById<View>(R.id.edt_search_by_asset) as EditText
        txt_clear =  view?.findViewById<View>(R.id.txt_clear) as TextView
        btnaddrole =  view?.findViewById<View>(R.id.btnaddrole) as Button
        /* txt_fromdate = (TextView)  view?.findViewById(R.id.txt_fromdate);
        txt_todate = (TextView)  view?.findViewById(R.id.txt_todate);*/
        // txtsort = (TextView)  view?.findViewById(R.id.txtsort);
        popup_header =  view?.findViewById<View>(R.id.popup_header) as TextView
        cancel =  view?.findViewById<View>(R.id.cancel) as ImageView
        confirm =  view?.findViewById<View>(R.id.confirm) as ImageView
        listView =  view?.findViewById<View>(R.id.popup_list) as ListView
        hidePopup =  view?.findViewById<View>(R.id.hidePopup) as LinearLayout
        layout_nodata_found =  view?.findViewById<View>(R.id.layout_nodata_found) as LinearLayout
        btnApply =  view?.findViewById<View>(R.id.btnApply) as Button
        btnCancel =  view?.findViewById<View>(R.id.btnCancel) as TextView
        txtsearchresult_size =  view?.findViewById<View>(R.id.txtsearchresult_size) as TextView
        // txtfilter = (TextView)  view?.findViewById(R.id.txtfilter);
        layout_filters =  view?.findViewById<View>(R.id.layout_filters) as LinearLayout
        layout_sizeCount =  view?.findViewById<View>(R.id.layout_sizeCount) as LinearLayout
        layout_list =  view?.findViewById<View>(R.id.layout_list) as LinearLayout
        searchRole!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                mCurFilter = if (s != "") s.toString() else ""
                mAdapter!!.filter(mCurFilter!!)
            }

            override fun afterTextChanged(s: Editable) {}
        })
        btnaddrole!!.setOnClickListener(this)
        btnCancel!!.setOnClickListener(this)
        btnApply!!.setOnClickListener(this)
        // txtfilter.setOnClickListener(this);
        cancel!!.setOnClickListener(this)
        confirm!!.setOnClickListener(this)
        //txtsort.setOnClickListener(this);
        initLayout()
        manager = LinearLayoutManager(activity, LinearLayout.VERTICAL, false)
        recycleviewsearch!!.layoutManager = manager

        //getList();
        taskmasterdatas = ArrayList()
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
            if (isaccountname || isTicketOwner) {
                selectedListItem1 = spinnerList[position]
            } else {
                selectedListItem = salutationList[position]
            }
            setEnabled()
            hidePopup!!.startAnimation(bottomDown)
            hidePopup!!.visibility = View.INVISIBLE
        }
        val roleManagementRepository = RoleManagementRepository(requireActivity())
        val viewmodelproviderfactory = RoleManagementProviderFactory(requireActivity(),roleManagementRepository)
        roleManagementViewModel = ViewModelProvider(this,viewmodelproviderfactory).get(RoleManagementViewModel::class.java)
    
        requiredApiResponse
    
       
    }
    
    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        roleManagementViewModel.getCommon().observe(getViewLifecycleOwner(), androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                    if (response.data?.api == ApiRequestReferralCode.GET_ROLELIST) {
                        var assignMenuRightArr =response.data?.assignMenuRightArr
                        if(assignMenuRightArr !=null && assignMenuRightArr.size>0){
                            try {
                                Log.v("Count ROleList",""+aa+1)
                                // if (jsonArray!!.length() > 0) {
                                // val gson = Gson()
                                // val userListType = object : TypeToken<ArrayList<AssignMenuRightDto?>?>() {}.type
                                roleList = assignMenuRightArr//gson.fromJson(jsonArray.toString(), userListType)
                                //get Category by servcie
                                txtsearchresult_size!!.text = Constant.total_count + roleList.size
                                if (roleList.size > 0) {
                                    taskmasterdatas!!.addAll(roleList)
                                    list
                                
                                    // mAdapter.notifyDataSetChanged();
                                } else {
                                    layout_filters!!.visibility = View.GONE
                                    layout_list!!.visibility = View.GONE
                                    layout_sizeCount!!.visibility = View.VISIBLE
                                    recycleviewsearch!!.isEnabled = false
                                    layout_nodata_found!!.visibility = View.VISIBLE
                                }
                                //  }
                            } catch (e: NumberFormatException) {
                            } catch (e: JsonIOException) {
                                hideOverlay(fragmentManager)
                            }
                        }
                    }
                    else  if (response.data?.api == ApiRequestReferralCode.DEACTIVATE_ROLE) {
                        var jsonElement =response.data?.jsonElement
                        if(jsonElement !=null ){
                            try {
                                val jsonObject: JsonObject = jsonElement.getAsJsonObject()
                                if (jsonObject !=null && jsonObject!!.has("deleted")) {
                                    //////////
                                    dialogcomon(activity, "Alert", "Record Deleted Successfully!", true, "OK", object : AlertEventInterface {
                                        override fun yesListner() = try {
                                            yes()
                                        } catch (e: Exception) {
                                            e.printStackTrace()
                                        }
                                        override fun nesListner() {}
                                    })
                                    /////////////
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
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
    
    // taskmasterdatas = new ArrayList<AssignMenuRightDto>();
    // mAdapter.notifyDataSetChanged();
    private val list: Unit
        private get() {
            // taskmasterdatas = new ArrayList<AssignMenuRightDto>();
            mAdapter = RoleListAdapter(requireActivity(), taskmasterdatas!!, this, Constant.F_TAG_TICKET_DETAILS)
            recycleviewsearch!!.adapter = mAdapter
            // mAdapter.notifyDataSetChanged();
        }
    private val requiredApiResponse: Unit
        private get() {
            
            roleManagementViewModel.callRoleList()
            //val jsonObject1 = JSONObject()
        //  RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GET_ROLELIST, "", null, onFragmentCommunicator, fragmentManager)
        }

    private fun fetchdeta() {
        progress!!.visibility = View.VISIBLE
        Handler().postDelayed({
          
            mAdapter!!.notifyDataSetChanged()
            progress!!.visibility = View.GONE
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
            R.id.txt_ticket_type -> {
                setDisabled()
                isticketType = true
                isaccountname = false
                isStatus = false
                isPriority = false
                isTicketOwner = false
                popup_header!!.text = Constant.select_ticket_type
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
                popup_header!!.text = Constant.select_status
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
                popup_header!!.text = Constant.select_priority
                salutationList = ArrayList()
                salutationList.add(Constant.select_status)
                salutationList.add("High")
                salutationList.add("Medium")
                salutationList.add("Low")
                setPopupListAdapter(salutationList)
            }
            R.id.btnCancel -> {
                layout_filters!!.visibility = View.GONE
                layout_list!!.visibility = View.VISIBLE
                layout_sizeCount!!.visibility = View.VISIBLE
                recycleviewsearch!!.isEnabled = true
                layout_nodata_found!!.visibility = View.GONE
            }
            R.id.btnaddrole -> {
                Constant.isRoleCreate = true
                Constant.isRoleEdit = false
                Constant.isRoleView = false
                navController!!.navigate(R.id.action_roleManagementFragment_to_createRoleFragment)
            }
            R.id.cancel -> {
                setEnabled()
                selectedListItem = ""
                selectedListItem1 = null
                hidePopup!!.startAnimation(bottomDown)
                hidePopup!!.visibility = View.INVISIBLE
            }
            R.id.txt_clear -> {
//                edt_search_by_asset!!.setText("")
                edt_search_by_ticket!!.setText("")
//                txt_account_name!!.text = Constant.Search_by_account_name
//                txt_account_name!!.hint = ""
//                txt_ticket_type!!.text = Constant.select_ticket_type
//                txt_ticket_type!!.hint = ""
//                txt_status!!.text = Constant.select_status
//                txt_priority!!.text = Constant.select_priority
//                txt_fromdate!!.text = Constant.hint_Search_by_From_Date
//                txt_todate!!.text = Constant.hint_Search_by_To_Date
//                txt_ticket_owner!!.text = Constant.select_ticket_owner
            }
        }
    }
    var aa =0;
    var roleList: List<AssignMenuRightDto> = ArrayList()
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                ApiRequestReferralCode.GET_ROLELIST -> {
                    try {
                        if (jsonArray!!.length() > 0) {
                            val gson = Gson()
                          
                            val userListType = object : TypeToken<ArrayList<AssignMenuRightDto?>?>() {}.type
                            roleList = gson.fromJson(jsonArray.toString(), userListType)
                            //get Category by servcie
                            txtsearchresult_size!!.text = Constant.total_count + roleList.size
                            if (roleList.size > 0) {
                                taskmasterdatas!!.addAll(roleList)
                                list

                                // mAdapter.notifyDataSetChanged();
                            } else {
                                layout_filters!!.visibility = View.GONE
                                layout_list!!.visibility = View.GONE
                                layout_sizeCount!!.visibility = View.VISIBLE
                                recycleviewsearch!!.isEnabled = false
                                layout_nodata_found!!.visibility = View.VISIBLE
                            }
                        }
                    } catch (e: NumberFormatException) {
                    } catch (e: JsonIOException) {
                        hideOverlay(fragmentManager)
                    }
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.DEACTIVATE_ROLE -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    try {
                        if (jobject!!.has("deleted")) {

                            //////////
                            dialogcomon(activity, "Alert", "Record Deleted Successfully!", true, "OK", object : AlertEventInterface {
                                override fun yesListner() = try {
                                    yes()
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }

                                override fun nesListner() {}
                            })
                            /////////////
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
    private fun yes(){
        taskmasterdatas = ArrayList()
        list
        roleManagementViewModel.callRoleList()
        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GET_ROLELIST, "", null, onFragmentCommunicator, fragmentManager)
    }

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
//        txt_account_name!!.isEnabled = true
//        txt_ticket_type!!.isEnabled = true
//        txt_status!!.isEnabled = true
//        txt_priority!!.isEnabled = true
//        txt_ticket_owner!!.isEnabled = true
//        edt_search_by_asset!!.isEnabled = true
        edt_search_by_ticket!!.isEnabled = true
    }

    private fun setDisabled() {
//        txt_account_name!!.isEnabled = false
//        txt_ticket_type!!.isEnabled = false
//        txt_status!!.isEnabled = false
//        txt_priority!!.isEnabled = false
//        txt_ticket_owner!!.isEnabled = false
//        edt_search_by_asset!!.isEnabled = false
        edt_search_by_ticket!!.isEnabled = false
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
        //recycleviewsearch.setLayoutAnimation(controller);
    }

    fun hideKeyboard() {
        val view = context?.currentFocus
        if (view != null) {
            val imm = context?.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    override fun onCategoryClicked(id: String?, param: String?) {
        dialogcomon(activity, "Alert", "Are you sure you Want to Delete this record ?", false, "", object : AlertEventInterface {
            override fun yesListner() {
                val jsonObject1 = JSONObject()
                try {
                    jsonObject1.put("body", id + "")
                    roleManagementViewModel.callDeactivateRole(id!!)
                  //  RestApiJsonCall.instance.postServerJsonResponse(Request.Method.DELETE, activity, ApiRequestReferralCode.DEACTIVATE_ROLE, jsonObject1, onFragmentCommunicator, fragmentManager)
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            }

            override fun nesListner() {}
        })


        /*if (!(id.equals("")) && (id != null)) {
            JSONObject jsonObject1 = new JSONObject();
            try {
                jsonObject1.put("body",id);
                RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, getActivity(), ApiRequestReferralCode.GETTICKETVIEW,  jsonObject1, onFragmentCommunicator, getFragmentManager());

            } catch (JSONException e) {
                e.printStackTrace();
            }
 }*/
    }

    override fun onItemAction(masterSearch1: Any?) {
        val masterSearch = masterSearch1 as AssignMenuRightDto?
        if (Constant.isRoleEdit == true) {
            val bundle = Bundle()
            bundle.putString(Constant.ARG_PARAM1, masterSearch!!.rolename)
            navController!!.navigate(R.id.action_roleManagementFragment_to_createRoleFragment, bundle)
        } else if (Constant.isRoleView) {
            val bundle = Bundle()
            bundle.putString(Constant.ARG_PARAM1, masterSearch!!.rolename)
            navController!!.navigate(R.id.action_roleManagementFragment_to_createRoleFragment, bundle)
        }
    }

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
        fun newInstance(param1: String?, param2: String?): RoleManagementFragment {
            val fragment = RoleManagementFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}