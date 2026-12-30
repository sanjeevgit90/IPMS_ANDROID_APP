package com.aurionpro.gsg_ipms.ui.munu_mngmt.ui

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.DialogInterface
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.android.volley.Request
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.MenuMasterAdapter
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentBasicInfoBinding
import com.aurionpro.gsg_ipms.databinding.MenuMasterFragmentBinding
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.interfaces.SortAlertEventInterface1
import com.aurionpro.gsg_ipms.model.menu.MenuDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.RestApiJsonArrayCall
import com.aurionpro.gsg_ipms.network.RestApiJsonCall
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.MenuRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.RoleManagementRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.MenuProviderFactory
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.MenuViewModel
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.RoleManagementProviderFactory
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.RoleManagementViewModel
import com.aurionpro.gsg_ipms.ui.munu_mngmt.data.request.MenuFilterRequest
import com.aurionpro.gsg_ipms.ui.munu_mngmt.data.request.SaveUpdateMenuRequest
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.JsonObject
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

class MenuMasterFragment : BaseFragment(), View.OnClickListener, ExtendedCategoryItemClickListener {
    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()
    private var txt_clear: TextView? = null
    private var txtsort: TextView? = null
    private var listView: ListView? = null
    private var popup_list_classic: ListView? = null
    private var hidePopup: LinearLayout? = null
    private var layout_filters: LinearLayout? = null
    private var layout_list: LinearLayout? = null
    private var layout_nodata_found: LinearLayout? = null
    private var hidePopup_classic: LinearLayout? = null
    private var state_layout: LinearLayout? = null
    private var edt_displayname: EditText? = null
    private var edt_menuname: EditText? = null
    private var btnApply: Button? = null
    private var btnCancel: TextView? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var recycleviewsearch: RecyclerView? = null
    private var mAdapter: MenuMasterAdapter? = null
    private lateinit var menulistdatas: MutableList<MenuDto>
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
    private var scrolloutItem = 0
    private var PageNo = 1
    private val searchCount = 1
    private var Total_page = 0
    private var selectedListItem1: spinnerDto? = null
    private var context: MainActivity? = null

    private var stop_touch: View? = null
    private var layout_sizeCount: RelativeLayout? = null
    private var sort_linear: RelativeLayout? = null
    var sortArr1 = arrayOf<String>()
    private var selectedRadio = ""
    private var sortBy = ""

    //ConsumerProfile consumerProfile;
    var bottomDown: Animation? = null
    private var dialog: Dialog? = null
    private var mListener: OnFragmentInteractionListener? = null
    private var btnaddmenu: Button? = null
    var selectedMenuname = ""
    var txt_parent_menu: TextView? = null
    private var swipeRefreshLayout: SwipeRefreshLayout? = null
    private lateinit var menuViewModel: MenuViewModel
	private lateinit var binding: MenuMasterFragmentBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = MenuMasterFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        context = activity as? MainActivity
        Utility.hideSoftKeyboard(context)
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(context, R.anim.bottom_down)
        initView(view)
    }

    @SuppressLint("WrongConstant")
    private fun initView(view: View?) {
        progress = view?.findViewById<View>(R.id.progress) as ProgressBar
        recycleviewsearch = view?.findViewById<View>(R.id.recycleviewsearch) as RecyclerView
        swipeRefreshLayout = view?.findViewById<View>(R.id.swipeRefreshLayout) as SwipeRefreshLayout
        txt_clear = view?.findViewById<View>(R.id.txt_clear) as TextView
        txtsort = view?.findViewById<View>(R.id.txtsort) as TextView
        popup_header = view?.findViewById<View>(R.id.popup_header) as TextView
        cancel = view?.findViewById<View>(R.id.cancel) as ImageView
        confirm = view?.findViewById<View>(R.id.confirm) as ImageView
        listView = view?.findViewById<View>(R.id.popup_list) as ListView
        hidePopup = view?.findViewById<View>(R.id.hidePopup) as LinearLayout
        layout_nodata_found = view?.findViewById<View>(R.id.layout_nodata_found) as LinearLayout
        btnApply = view?.findViewById<View>(R.id.btnApply) as Button
        btnCancel = view?.findViewById<View>(R.id.btnCancel) as TextView
        txtsearchresult_size = view?.findViewById<View>(R.id.txtsearchresult_size) as TextView
        txtfilter = view?.findViewById<View>(R.id.txtfilter) as TextView
        layout_filters = view?.findViewById<View>(R.id.layout_filters) as LinearLayout
        layout_sizeCount = view?.findViewById<View>(R.id.layout_sizeCount) as RelativeLayout
        layout_list = view?.findViewById<View>(R.id.layout_list) as LinearLayout
        btnaddmenu = view?.findViewById<View>(R.id.btnaddmenu) as Button
        edt_displayname = view?.findViewById<View>(R.id.edt_displayname) as EditText
        edt_menuname = view?.findViewById<View>(R.id.edt_menuname) as EditText
        // state_layout = view?.findViewById<View>(R.id.state_layout) as LinearLayout

        txt_clear = view?.findViewById<View>(R.id.txt_clear) as TextView
        stop_touch = view?.findViewById(R.id.stop_touch) as View
        layout_sizeCount = view?.findViewById<View>(R.id.layout_sizeCount) as RelativeLayout
        stop_touch = view?.findViewById(R.id.stop_touch) as View
        stop_touch!!.setOnClickListener(this)
        sort_linear = view?.findViewById<View>(R.id.sortLinear) as RelativeLayout
        sortArr1 = arrayOf(getString(R.string.sortby_displayname), getString(R.string.sortby_menuname))
        selectedRadio = sortArr1[0]
        sortBy = Constant.ASC
        stop_touch!!.setOnClickListener(this)

        btnCancel!!.setOnClickListener(this)
        txt_clear!!.setOnClickListener(this)
        btnApply!!.setOnClickListener(this)
        txtfilter!!.setOnClickListener(this)
        cancel!!.setOnClickListener(this)
        confirm!!.setOnClickListener(this)
        txtsort!!.setOnClickListener(this)
        btnaddmenu!!.setOnClickListener(this)

        initLayout()
        manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
        recycleviewsearch!!.layoutManager = manager
        val districtList = sharedPreferenceManager!!.districtList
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
        listView!!.onItemClickListener = OnItemClickListener { parent, view, position, id -> /*  if (isProjectname || isCategory || isSubCategory || isDistrict || iscity || isPoloceStation || isUniqueId || isState) {
                    selectedListItem1 = spinnerList.get(position);
                } else {
                    selectedListItem = salutationList.get(position);
                }*/
            hidePopup!!.startAnimation(bottomDown)
            hidePopup!!.visibility = View.INVISIBLE
        }
        val menuRepository = MenuRepository(requireActivity())
        val viewmodelproviderfactory = MenuProviderFactory(requireActivity(),menuRepository)
        menuViewModel = ViewModelProvider(this,viewmodelproviderfactory).get(MenuViewModel::class.java)
    
    
        requiredApiResponse
        swipeRefreshLayout!!.setOnRefreshListener { // Refresh itemsoo
            refreshItems()
        }
    
        menuViewModel.common.observe(viewLifecycleOwner, androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                    if (response.data?.api == ApiRequestReferralCode.GETMENUBYFILTER) {
                        var menuListArr =response.data?.MenuArr
                        if(menuListArr !=null && menuListArr.size>0) {
                            try {
                                onItemsLoadComplete()
                                //val gson = Gson()
                               // val userListType = object : TypeToken<ArrayList<MenuDto?>?>() {}.type
                                menuList =menuListArr// gson.fromJson(jsonArray.toString(), userListType)
                                txtsearchresult_size!!.text = Constant.total_count + menuList?.size
                                if (menuList!!.size > 0) {
                                    menulistdatas!!.addAll(menuList!!)
                                    sort(selectedRadio, sortBy)
                                    mAdapter!!.notifyDataSetChanged()
                                } else {
                                    layout_filters!!.visibility = View.GONE
                                    layout_list!!.visibility = View.GONE
                                    layout_sizeCount!!.visibility = View.VISIBLE
                                    recycleviewsearch!!.isEnabled = false
                                    layout_nodata_found!!.visibility = View.VISIBLE
                                }
                            } catch (e: NumberFormatException) {
                            } catch (e: JsonIOException) {
                                Utility.hideOverlay(fragmentManager)
                            }
                        }
                    }
                     else if(response.data?.api == ApiRequestReferralCode.GETMENUSELECTIONLIST){
                        var list =response.data?.list
                        if(list !=null && list.size>0) {
                             try {
                                // if (jsonArray!!.length() > 0) {
                                     //val gson = Gson()
                                    // val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                                     allmenuList = list//gson.fromJson(jsonArray.toString(), userListType)
                                     if (!selectedMenuname.equals("", ignoreCase = true)) {
                                         var i = 0
                                         while (i < allmenuList.size) {
                                             if (selectedMenuname.equals(allmenuList[i].selectionid, ignoreCase = true)) {
                                                 txt_parent_menu!!.text = allmenuList[i].selectionvalue
                                                 txt_parent_menu!!.hint = allmenuList[i].selectionid
                                                 // txt1_addressState.setHint(patientResponseDto.getSelectionid());
                                             }
                                             i++
                                         }
                                     }
                                 /*} else {
                                 }*/
                             } catch (e: NumberFormatException) {
                             } catch (e: JsonIOException) {
                                 Utility.hideOverlay(fragmentManager)
                             }
                         }
                     }
                    else if(response.data?.api == ApiRequestReferralCode.MENUCRUD){
                        var jsonElement =response.data?.jsonElement
                        if(jsonElement !=null ) {
                            val jsonObject: JsonObject? = jsonElement.getAsJsonObject()
                            try {
                                if (jsonObject!!.has("menuname")) {
                                    dialog!!.dismiss()
                                    if (Constant.isMenuUpdate) {
                                        open("Menu Updated Successfully!")
                                        //  Utility.showToastOverlay(getFragmentManager(), "Menu Updated Successfully!", R.mipmap.completed);
                                    } else {
                                        open("Menu Added Successfully!")
                                        // Utility.showToastOverlay(getFragmentManager(), "Menu Added Successfully!", R.mipmap.completed);
                                    }
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    }
                    else if(response.data?.api == ApiRequestReferralCode.MENUDELETE){
                        var jsonElement =response.data?.jsonElement
                        if(jsonElement !=null ) {
                            val jsonObject: JsonObject? = jsonElement.getAsJsonObject()
                            try {
                                if (jsonObject!!.has("menuname")) {
                                    Utility.showToastOverlay(fragmentManager, "Menu Deleted Successfully!", R.mipmap.completed)
                                    dialog!!.dismiss()
                                    list
                                    val jsonObject = ApiHandler.getMenuFilterInput(PageNo, Constant.PAGE_SIZE, edt_displayname!!.text.toString(), edt_menuname!!.text.toString())
                                   val gson =Gson()
                                    val menuFilterRequest= gson.fromJson(jsonObject.toString(),MenuFilterRequest::class.java)
                                   menuViewModel.callmenuByFilter(menuFilterRequest)
                                   // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETMENUBYFILTER, "", jsonObject, this, fragmentManager)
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

    private fun refreshItems() {
        swipeRefreshLayout!!.isRefreshing = true
        swipeRefreshLayout!!.isEnabled = false
        list
        val jsonObject = ApiHandler.getMenuFilterInput(PageNo, Constant.PAGE_SIZE, edt_displayname!!.text.toString(), edt_menuname!!.text.toString())
        val gson =Gson()
        val menuFilterRequest= gson.fromJson(jsonObject.toString(),MenuFilterRequest::class.java)
        menuViewModel.callmenuByFilter(menuFilterRequest)
      //  RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETMENUBYFILTER, "", jsonObject, onFragmentCommunicator, fragmentManager)
    }

    fun onItemsLoadComplete() {
        try {
            swipeRefreshLayout!!.isEnabled = true
            swipeRefreshLayout!!.isRefreshing = false
        } catch (e: Exception) {
        }
    }

    private val list: Unit
        private get() {
            menulistdatas = ArrayList()
            mAdapter = MenuMasterAdapter(requireActivity(), menulistdatas!!, this)
            recycleviewsearch!!.adapter = mAdapter
            mAdapter!!.notifyDataSetChanged()
        }

    private val requiredApiResponse: Unit
        private get() {
            val jsonObject = ApiHandler.getMenuFilterInput(PageNo, Constant.PAGE_SIZE, edt_displayname!!.text.toString(), edt_menuname!!.text.toString())
            val gson =Gson()
            val menuFilterRequest= gson.fromJson(jsonObject.toString(),MenuFilterRequest::class.java)
            menuViewModel.callmenuByFilter(menuFilterRequest)
            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETMENUBYFILTER, "", jsonObject, onFragmentCommunicator, fragmentManager)

        }

    private fun fetchdeta() {
        progress!!.visibility = View.VISIBLE
        Handler().postDelayed({ }, 500)
    }

    override fun onDetach() {
        super.onDetach()
        mListener = null
    }

    private fun sortByDisplayname(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(menulistdatas) { lhs, rhs -> lhs!!.displayname.compareTo(rhs!!.displayname) }
            } else {
                Collections.sort(menulistdatas) { lhs, rhs -> rhs!!.displayname.compareTo(lhs!!.displayname) }
            }
        } catch (e: Exception) {
        }
        mAdapter!!.notifyDataSetChanged()
    }

    private fun sortMenuname(sorting: String) {
        try {
            if (sorting.equals(Constant.ASC, ignoreCase = true)) {
                Collections.sort(menulistdatas) { lhs, rhs -> lhs!!.menuname.compareTo(rhs!!.menuname) }
            } else {
                Collections.sort(menulistdatas) { lhs, rhs -> rhs!!.menuname.compareTo(lhs!!.menuname) }
            }
        } catch (e: Exception) {
        }
        mAdapter!!.notifyDataSetChanged()
    }

    override fun onClick(view: View) {
        when (view.id) {
            R.id.txtsort -> {
                sortBy = if (sortBy.equals(Constant.ASC, ignoreCase = true)) Constant.DESC else Constant.ASC
                sort(selectedRadio, sortBy)
            }
            R.id.btnApply -> {
                menulistdatas.clear()
                menulistdatas = ArrayList()
                PageNo = 1
                Total_page = 1
                list
                val assetname = edt_displayname!!.text.toString()
                val serialno = edt_menuname!!.text.toString()

                closeFilter()
                val jsonObject = ApiHandler.getMenuFilterInput(PageNo, Constant.PAGE_SIZE, edt_displayname!!.text.toString(), edt_menuname!!.text.toString())
                val gson =Gson()
                val menuFilterRequest= gson.fromJson(jsonObject.toString(),MenuFilterRequest::class.java)
                menuViewModel.callmenuByFilter(menuFilterRequest)
            // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETMENUBYFILTER, "", jsonObject, onFragmentCommunicator, fragmentManager)
            }
            R.id.btnCancel, R.id.stop_touch ->                 //Stop the touch or close filter
                closeFilter()
            R.id.txtfilter -> {
                txtsort!!.isEnabled = false
                txtfilter!!.isEnabled = false
                sort_linear!!.removeAllViews()
                val sortLay = Utility.addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1{
                    override fun onCheckedSortListner(txt: String, asc: String) {
                        sort(txt, asc)
                        closeFilter()
                    }
                })
                if (sortLay.parent != null) {
                    (sortLay.parent as ViewGroup).removeView(sortLay)
                }
                layout_filters!!.startAnimation(AnimationUtils.loadAnimation(context, R.anim.slide_in_right))
                sort_linear!!.addView(sortLay)
                sort_linear!!.visibility = View.VISIBLE
                layout_filters!!.visibility = View.VISIBLE
                layout_list!!.visibility = View.VISIBLE
                layout_sizeCount!!.visibility = View.VISIBLE
                stop_touch!!.visibility = View.VISIBLE
                recycleviewsearch!!.isEnabled = false
                layout_nodata_found!!.visibility = View.GONE
            }
            R.id.cancel -> {
                setEnabled()
                selectedListItem1 = null
                hidePopup!!.startAnimation(bottomDown)
                hidePopup!!.visibility = View.INVISIBLE
            }
            R.id.txt_clear -> {
                sort_linear!!.removeAllViews()
                sortBy = Constant.ASC
                selectedRadio = sortArr1[0]
                val sortLay = Utility.addSortToFilter(context, sortArr1, selectedRadio, object : SortAlertEventInterface1{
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
                sort(selectedRadio, sortBy)

                edt_displayname!!.setText("")
                edt_menuname!!.setText("")
                setEnabled()
            }
            R.id.btnaddmenu -> {
                Constant.isMenuUpdate = false
                onItemAction(null)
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
        if (radio == getString(R.string.sortby_displayname)) {
            sortByDisplayname(sortingBy)
        } else if (radio == getString(R.string.sortby_menuname)) {
            sortMenuname(sortingBy)
        }

        selectedRadio = radio
        sortBy = sortingBy
        txtsort!!.text = sortBy
    }

    var menuList: List<MenuDto> = ArrayList()
    var allmenuList: List<Common> = ArrayList()
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                /*ApiRequestReferralCode.GETMENUBYFILTER -> try {
                    onItemsLoadComplete()
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<MenuDto?>?>() {}.type
                    menuList = gson.fromJson(jsonArray.toString(), userListType)
                    txtsearchresult_size!!.text = Constant.total_count + menuList.size
                    if (menuList.size > 0) {
                        menulistdatas!!.addAll(menuList)
                        sort(selectedRadio, sortBy)
                        mAdapter!!.notifyDataSetChanged()
                    } else {
                        layout_filters!!.visibility = View.GONE
                        layout_list!!.visibility = View.GONE
                        layout_sizeCount!!.visibility = View.VISIBLE
                        recycleviewsearch!!.isEnabled = false
                        layout_nodata_found!!.visibility = View.VISIBLE
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    Utility.hideOverlay(fragmentManager)
                }*/
                ApiRequestReferralCode.GETMENUSELECTIONLIST -> try {
                    // activeCityList = new ArrayList<StateDto>();
                    if (jsonArray!!.length() > 0) {
                        val gson = Gson()
                        val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                        allmenuList = gson.fromJson(jsonArray.toString(), userListType)
                        if (!selectedMenuname.equals("", ignoreCase = true)) {
                            var i = 0
                            while (i < allmenuList.size) {
                                if (selectedMenuname.equals(allmenuList[i].selectionid, ignoreCase = true)) {
                                    txt_parent_menu!!.text = allmenuList[i].selectionvalue
                                    txt_parent_menu!!.hint = allmenuList[i].selectionid
                                    // txt1_addressState.setHint(patientResponseDto.getSelectionid());
                                }
                                i++
                            }
                        }
                    } else {
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    Utility.hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.MENUCRUD -> try {
                    if (jobject!!.has("menuname")) {
                        dialog!!.dismiss()
                        if (Constant.isMenuUpdate) {
                            open("Menu Updated Successfully!")
                            //  Utility.showToastOverlay(getFragmentManager(), "Menu Updated Successfully!", R.mipmap.completed);
                        } else {
                            open("Menu Added Successfully!")
                            // Utility.showToastOverlay(getFragmentManager(), "Menu Added Successfully!", R.mipmap.completed);
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
               /* ApiRequestReferralCode.MENUDELETE -> try {
                    if (jobject!!.has("menuname")) {
                        Utility.showToastOverlay(fragmentManager, "Menu Deleted Successfully!", R.mipmap.completed)
                        dialog!!.dismiss()
                        list
                        val jsonObject = ApiHandler.getMenuFilterInput(PageNo, Constant.PAGE_SIZE, edt_displayname!!.text.toString(), edt_menuname!!.text.toString())
                        RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETMENUBYFILTER, "", jsonObject, this, fragmentManager)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }*/
				else -> {}
			}
        }

        override fun OnComminicateErrorListner(api: ApiRequestReferralCode?, jsonObject: JSONObject?, error: String?) {
            try {
                if (jsonObject!!.has("status")) {
                    if (jsonObject.has("message")) {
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
    private var mProgressDialog: ProgressDialog? = null
    fun showProgressDialog(context: Context?) {
        try {
            hideProgressDialog()
            mProgressDialog = ProgressDialog(context, AlertDialog.THEME_HOLO_LIGHT)
            mProgressDialog!!.setMessage("Please Wait...")
            mProgressDialog!!.isIndeterminate = false
            mProgressDialog!!.setCancelable(false)
            mProgressDialog!!.setButton(DialogInterface.BUTTON_NEGATIVE, "Cancel") { dialog, which -> /* try {
                        if (requestMenuList != null) {
                            requestMenuList.cancel();
                        }
                    } catch (Exception e) {
                    }*/
                hideProgressDialog()
            }
            mProgressDialog!!.show()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun hideProgressDialog() {
        try {
            if (mProgressDialog != null && mProgressDialog!!.isShowing) {
                mProgressDialog!!.dismiss()
            }
            mProgressDialog = null
        } catch (e: Exception) {
        }
    }

    private fun setPopupListAdapterUpdateAsset(popupLstItems: ArrayList<spinnerDto>) {
        selectedListItem1 = null
        //ArrayAdapter<String> ad = new ArrayAdapter<String>(getActivity(), R.layout.textcenter, R.id.textItem, salutationList);
        val spinnerAdapter = SpinnerAdapter(activity, R.layout.textcenter, popupLstItems)
        popup_list_classic!!.adapter = spinnerAdapter
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        hidePopup_classic!!.startAnimation(bottomUp)
        hidePopup_classic!!.visibility = View.VISIBLE
    }

    private fun setEnabled() {
        edt_displayname!!.isEnabled = true
        edt_menuname!!.isEnabled = true
    }

    private fun setDisabled() {
        edt_displayname!!.isEnabled = false
        edt_menuname!!.isEnabled = false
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
        recycleviewsearch!!.layoutAnimation = controller
    }

    fun hideKeyboard() {
        val view = context?.currentFocus
        if (view != null) {
            val imm = context?.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    override fun onCategoryClicked(menuname: String?, PoRcFlag: String?) {}

    override fun onItemAction(obj: Any?) {
        var assetLocationDetailsResultDto: MenuDto? = null
        menuViewModel.callmenuList()
        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.GETMENUSELECTIONLIST, "", null, onFragmentCommunicator, fragmentManager)
        if (obj != null && Constant.isMenuUpdate) {
            assetLocationDetailsResultDto = obj as MenuDto
            selectedMenuname = if (assetLocationDetailsResultDto!!.parent == null) "" else assetLocationDetailsResultDto.parent!!.menuname
        }
        dialog = Dialog(requireContext(), R.style.Theme_Dialog)
        val isParentmenu = BooleanArray(1)
        dialog!!.setTitle("Title...")
        dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_menu_master, null)
        dialog!!.setContentView(v)
        val cancel_classic = dialog!!.findViewById<View>(R.id.cancel_classic) as ImageView
        val popup_header = dialog!!.findViewById<View>(R.id.popup_header) as TextView
        popup_list_classic = dialog!!.findViewById<View>(R.id.popup_list_classic) as ListView
        txt_parent_menu = dialog!!.findViewById<View>(R.id.txt_parent_menu) as TextView
        val edt_displayname = dialog!!.findViewById<View>(R.id.edt_displayname) as TextView
        val edt_menuname = dialog!!.findViewById<View>(R.id.edt_menuname) as TextView
        val edt_pageurl = dialog!!.findViewById<View>(R.id.edt_pageurl) as TextView
        val edt_menuorder = dialog!!.findViewById<View>(R.id.edt_menuorder) as TextView
        if (obj != null && Constant.isMenuUpdate) {
            txt_parent_menu!!.text = if (assetLocationDetailsResultDto!!.parent == null) "" else assetLocationDetailsResultDto.parent!!.displayname
            edt_displayname.text = assetLocationDetailsResultDto.displayname + ""
            edt_menuname.text = assetLocationDetailsResultDto.menuname + ""
            edt_pageurl.text = assetLocationDetailsResultDto.urlpath + ""
            edt_menuorder.text = assetLocationDetailsResultDto.menuorder.toString() + ""
            //final MenuDto assetLocationDetailsResultDto = (MenuDto) obj;
            edt_menuname.isEnabled = false
        }
        val btnSubmit = dialog!!.findViewById<View>(R.id.btnSubmit) as Button
        val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as Button
        hidePopup_classic = dialog!!.findViewById<View>(R.id.hidePopup_classic) as LinearLayout
        txt_parent_menu!!.setOnClickListener {
            isParentmenu[0] = true
            popup_header.text = "Select Menu"
            spinnerList = ArrayList()
            try {
                try {
                    if (allmenuList.size > 0) {
                        val dto1 = spinnerDto()
                        dto1.showText = Constant.search_by_parent_menu
                        dto1.passText = Constant.search_by_parent_menu
                        spinnerList.add(dto1)
                        for (i in allmenuList.indices) {
                            val dto = spinnerDto()
                            dto.showText = allmenuList[i].selectionvalue
                            dto.passText = allmenuList[i].selectionid
                            spinnerList.add(dto)
                        }
                        setPopupListAdapterUpdateAsset(spinnerList)
                        // setDisabled();
                    }
                } catch (e: Exception) {
                }
            } catch (e: Exception) {
            }
        }
        cancel_classic.setOnClickListener {
            selectedListItem1 = null
            hidePopup_classic!!.startAnimation(bottomDown)
            hidePopup_classic!!.visibility = View.INVISIBLE
        }

//clikc event
        popup_list_classic!!.onItemClickListener = OnItemClickListener { parent, view, position, id -> // if (isCity1 || isPolicestation1 || isLocation1) {
            selectedListItem1 = spinnerList[position]
            if (selectedListItem1 != null) {
                if (isParentmenu[0]) {
                    txt_parent_menu!!.text = selectedListItem1!!.showText.toString()
                    txt_parent_menu!!.hint = selectedListItem1!!.passText.toString()
                    val jsonObject1 = JSONObject()
                }
            }
            hidePopup_classic!!.startAnimation(bottomDown)
            hidePopup_classic!!.visibility = View.INVISIBLE
        }
        btnSubmit.setOnClickListener {
            /*  if (txt_AssetStatus.getText().toString().equalsIgnoreCase(Constant.search_by_parent_menu)) {
                    Toast.makeText(getActivity(), "Select Asset Status!", Toast.LENGTH_SHORT).show();
                    return;
                }*/
            edt_displayname.error = null
            edt_menuname.error = null
            edt_pageurl.error = null
            edt_menuorder.error = null
            if (TextUtils.isEmpty(edt_displayname.text.toString())) {
                edt_displayname.error = getString(R.string.error_displayname)
                edt_displayname.requestFocus()
            } else if (TextUtils.isEmpty(edt_menuname.text.toString())) {
                edt_menuname.error = getString(R.string.error_menuname)
                edt_menuname.requestFocus()
            } else if (TextUtils.isEmpty(edt_menuorder.text.toString())) {
                edt_menuorder.error = getString(R.string.error_menuorder)
                edt_menuorder.requestFocus()
            } else if (TextUtils.isEmpty(edt_pageurl.text.toString())) {
                edt_pageurl.error = getString(R.string.error_pageurl)
                edt_pageurl.requestFocus()
            } else {
                var jsonObject1: JSONObject? = JSONObject()
                try {
                    if (obj != null && Constant.isMenuUpdate) {
                        //if(!(txt_parent_menu.getHint().equalsIgnoreCase(Constant.search_by_parent_menu))){
                        if (txt_parent_menu!!.text.toString().equals("", ignoreCase = true)) {
                            jsonObject1 = null
                        } else if (txt_parent_menu!!.text.toString().equals(Constant.search_by_parent_menu, ignoreCase = true)) {
                            jsonObject1 = null
                        } else {
                            jsonObject1!!.put("menuname", txt_parent_menu!!.hint.toString() + "")
                        }
                        val jsonObject = ApiHandler.getMenuAddUpdate(edt_displayname.text.toString(), edt_menuname.text.toString(), edt_menuorder.text.toString(), edt_pageurl.text.toString(), jsonObject1, null)
                       val gson =Gson()
                        val saveUpdateMenuRequest = gson.fromJson(jsonObject.toString(),SaveUpdateMenuRequest::class.java)
                        menuViewModel.callupdateMenu(saveUpdateMenuRequest)
                       // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.PUT, requireActivity(), ApiRequestReferralCode.MENUCRUD, jsonObject, onFragmentCommunicator, fragmentManager)
                    } else {
                        if (txt_parent_menu!!.text.toString().equals("", ignoreCase = true)) {
                            jsonObject1 = null
                        } else if (txt_parent_menu!!.text.toString().equals(Constant.search_by_parent_menu, ignoreCase = true)) {
                            jsonObject1 = null
                        } else {
                            jsonObject1!!.put("menuname", txt_parent_menu!!.hint.toString() + "")
                        }
                        val jsonObject = ApiHandler.getMenuAddUpdate(edt_displayname.text.toString(), edt_menuname.text.toString(), edt_menuorder.text.toString(), edt_pageurl.text.toString(), jsonObject1, null)
                        val gson =Gson()
                        val saveUpdateMenuRequest = gson.fromJson(jsonObject.toString(),SaveUpdateMenuRequest::class.java)
                        menuViewModel.calladdMenu(saveUpdateMenuRequest)
                        //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.MENUCRUD, jsonObject, onFragmentCommunicator, fragmentManager)
                    }
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            }
        }
        txtCross.setOnClickListener { dialog!!.dismiss() }
        dialog!!.show()
    }

    override fun onCategoryClicked(o: Any?) {
        Utility.dialogcomon(context, "Alert", "Are you sure you Want to Delete Menu ?", false, "", object : AlertEventInterface {
            override fun yesListner() {
                val menuDto = o as MenuDto
                //val jsonObject = ApiHandler.getMenuAddUpdate("", assetLocationDetailsResultDto.menuname, "", "", null, null)
                menuViewModel.calldeleteMenu(menuDto.menuname)
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.DELETE, requireActivity(), ApiRequestReferralCode.MENUDELETE, jsonObject, onFragmentCommunicator, fragmentManager)
            }

            override fun nesListner() {}
        })
    }

    fun open(msg: String?) {
        Utility.dialogcomon(context, "Alert", msg, true, "OK", object : AlertEventInterface {
            override fun yesListner() {
                list
                val jsonObject = ApiHandler.getMenuFilterInput(PageNo, Constant.PAGE_SIZE, edt_displayname!!.text.toString(), edt_menuname!!.text.toString())
                val gson =Gson()
                val menuFilterRequest= gson.fromJson(jsonObject.toString(),MenuFilterRequest::class.java)
                menuViewModel.callmenuByFilter(menuFilterRequest)
               // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, requireActivity(), ApiRequestReferralCode.GETMENUBYFILTER, "", jsonObject, onFragmentCommunicator, fragmentManager)
            }

            override fun nesListner() {}
        })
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

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment PurchaseOrderFragment.
         */
        // TODO: Rename and change types and number of parameters
        fun newInstance(param1: String?, param2: String?): MenuMasterFragment {
            val fragment = MenuMasterFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}