package com.aurionpro.gsg_ipms.ui.org_mngmt.ui

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.OrgMasterFragmentBinding
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.organisation.OrganizationDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.org_mngmt.adapter.OrgMasterAdapter
import com.aurionpro.gsg_ipms.ui.org_mngmt.data.request.OrganizationMasterRequest
import com.aurionpro.gsg_ipms.ui.org_mngmt.repository.OrganizationMasterRepository
import com.aurionpro.gsg_ipms.ui.org_mngmt.viewmodel.OrganizationMasterViewModel
import com.aurionpro.gsg_ipms.ui.org_mngmt.viewmodel.OrganizationMasterViewModelProviderFactory
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.dialogcomon
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

class OrganizationMasterFragment : BaseFragment(), View.OnClickListener, ExtendedCategoryItemClickListener {

    private var mParam1: String? = null
    private var mParam2: String? = null
    var salutationList = ArrayList<String>()
    var spinnerList = ArrayList<spinnerDto>()

    private var mAdapter: OrgMasterAdapter? = null
    private var menulistdatas: MutableList<OrganizationDto>? = null
    private var manager: LinearLayoutManager? = null

    private var mCurFilter: String? = null

    var bottomDown: Animation? = null
    private var dialog: Dialog? = null
    private val mListener: OnFragmentInteractionListener? = null

    private lateinit var organizationMasterViewModel: OrganizationMasterViewModel
	
	private lateinit var binding : OrgMasterFragmentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            mParam1 = requireArguments().getString(ARG_PARAM1)
            mParam2 = requireArguments().getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
		binding = OrgMasterFragmentBinding.inflate(layoutInflater, container, false)
		
		bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
		return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
    }

    @SuppressLint("WrongConstant")
    private fun initView() {

      binding.searchorg!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                mCurFilter = if (s != "") s.toString() else ""
                mAdapter!!.filter(mCurFilter!!)
            }

            override fun afterTextChanged(s: Editable) {}
        })

       binding.btnaddmenu!!.setOnClickListener(this)

        initLayout()
        manager = LinearLayoutManager(activity, LinearLayout.VERTICAL, false)
       binding.recycleviewsearch!!.layoutManager = manager
        menulistdatas = ArrayList()

        getList()

        val organizationMasterViewModelProviderFactory = OrganizationMasterViewModelProviderFactory(requireActivity(), OrganizationMasterRepository())
        organizationMasterViewModel = ViewModelProvider(this, organizationMasterViewModelProviderFactory).get(OrganizationMasterViewModel::class.java)

        requiredApiResponse

       binding.swipeRefreshLayout!!.setOnRefreshListener {
            refreshItems()
        }

        organizationMasterViewModel.getCommon().observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource1.Success -> {

                    if (response.data?.api == ApiRequestReferralCode.ORGANIZATION_GETALL) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                onItemsLoadComplete()
                                menuList = list
                               binding.txtsearchresultSize!!.text = Constant.total_count + menuList.size
                                if (menuList.isNotEmpty()) {
                                    menulistdatas!!.addAll(menuList)
                                    getList()
                                } else {
									binding.layoutList!!.visibility = View.GONE
									binding.recycleviewsearch!!.isEnabled = false
									binding.layoutNodataFound!!.visibility = View.VISIBLE
                                }
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.ORGANIZATION_ADD_EDIT) {
                        dialog!!.dismiss()
                        if (Constant.isORGUpdate) {
                            open("Organization Updated Successfully!")
                        } else {
                            open("Organization Added Successfully!")
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.ORGANIZATION_DELETE) {
                        dialog!!.dismiss()
                        open("Organization Deleted Successfully!")
                    }

                    hideOverlay(requireActivity().supportFragmentManager)
                }
                is Resource1.Error -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    response.message?.let { message ->
                        showToastOverlay(requireActivity().supportFragmentManager, message, R.mipmap.error_icon)
                    }
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(requireActivity().supportFragmentManager)
                }
            }
        }
    }

    private fun refreshItems() {
        binding.swipeRefreshLayout!!.isRefreshing = true
		binding.swipeRefreshLayout!!.isEnabled = false
        menulistdatas = ArrayList()
        getList()
        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.ORGANIZATION_GETALL, "", null, onFragmentCommunicator, fragmentManager)
        organizationMasterViewModel.callGetOrganizationMasterApi()
    }

    fun onItemsLoadComplete() {
        try {
			binding.swipeRefreshLayout!!.isEnabled = true
			binding.swipeRefreshLayout!!.isRefreshing = false
        } catch (e: Exception) {
        }
    }

    private fun getList() {
        mAdapter = OrgMasterAdapter(requireActivity(), menulistdatas!!, this)
		binding.recycleviewsearch!!.adapter = mAdapter
        mAdapter!!.notifyDataSetChanged()
    }

    private val requiredApiResponse: Unit
        private get() {
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.ORGANIZATION_GETALL, "", null, onFragmentCommunicator, fragmentManager)
            organizationMasterViewModel.callGetOrganizationMasterApi()
        }

    override fun onClick(view: View) {
        when (view.id) {
            R.id.btnaddmenu -> {
                Constant.isORGUpdate = false
                onItemAction(null)
            }
        }
    }

    var menuList: List<OrganizationDto> = ArrayList()
    var allmenuList: List<StateDto> = ArrayList()
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                ApiRequestReferralCode.ORGANIZATION_GETALL -> try {
                    onItemsLoadComplete()
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<OrganizationDto?>?>() {}.type
                    menuList = gson.fromJson(jsonArray.toString(), userListType)
					binding.txtsearchresultSize!!.text = Constant.total_count + menuList.size
                    if (menuList.size > 0) {
                        menulistdatas!!.addAll(menuList)
                        getList()
                    } else {
						binding.layoutList!!.visibility = View.GONE
						binding.recycleviewsearch!!.isEnabled = false
						binding.layoutNodataFound!!.visibility = View.VISIBLE
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.ORGANIZATION_ADD_EDIT -> try {
                    if (jobject!!.has("entityId")) {
                        dialog!!.dismiss()
                        if (Constant.isORGUpdate) {
                            open("Organization Updated Successfully!")
                        } else {
                            open("Organization Added Successfully!")
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                ApiRequestReferralCode.ORGANIZATION_DELETE -> try {
                    if (jobject!!.has("entityId")) {
                        dialog!!.dismiss()
                        //Utility.showToastOverlay(getFragmentManager(), "Menu Deleted Successfully!", R.mipmap.completed);
                        open("Organization Deleted Successfully!")
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
				
				else -> {}
			}
        }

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
    private val mProgressDialog: ProgressDialog? = null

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
            val imm = requireActivity().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    override fun onCategoryClicked(menuname: String?, PoRcFlag: String?) {}
    override fun onItemAction(obj: Any?) {
        var organizationDto: OrganizationDto? = null
        //  RestApiJsonArrayCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, getActivity(), ApiRequestReferralCode.GETMENUSELECTIONLIST, "", null, onFragmentCommunicator, getFragmentManager());
        if (obj != null && Constant.isORGUpdate) {
            organizationDto = obj as OrganizationDto?
            // selectedMenuname = (assetLocationDetailsResultDto.getParent()==null?"":assetLocationDetailsResultDto.getParent().getMenuname());
        }
        dialog = Dialog(requireContext(), R.style.Theme_Dialog)
        val isParentmenu = BooleanArray(1)
        dialog!!.setTitle("Title...")
        dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_org_master, null)
        dialog!!.setContentView(v)
        val edt_orgname = dialog!!.findViewById<View>(R.id.edt_orgname) as TextView
        val edt_country = dialog!!.findViewById<View>(R.id.edt_country) as TextView
        val edt_directorname = dialog!!.findViewById<View>(R.id.edt_directorname) as TextView
        val edt_panno = dialog!!.findViewById<View>(R.id.edt_panno) as TextView
        val edt_address = dialog!!.findViewById<View>(R.id.edt_address) as TextView
        val edt_tanno = dialog!!.findViewById<View>(R.id.edt_tanno) as TextView
        if (obj != null && Constant.isORGUpdate) {
            edt_orgname.text = if (organizationDto!!.orgName == null) "" else organizationDto.orgName
            edt_country.text = if (organizationDto.orgCountry == null) "" else organizationDto.orgCountry
            edt_address.text = if (organizationDto.orgRegAddress == null) "" else organizationDto.orgRegAddress
            edt_directorname.text = if (organizationDto.orgDirectors == null) "" else organizationDto.orgDirectors
            edt_panno.text = if (organizationDto.orgPan == null) "" else organizationDto.orgPan
            edt_tanno.text = if (organizationDto.orgTan == null) "" else organizationDto.orgTan
            //final MenuDto assetLocationDetailsResultDto = (MenuDto) obj;
        }
        val btnSubmit = dialog!!.findViewById<View>(R.id.btnSubmit) as Button
        val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as Button
        val finalOrganizationDto = organizationDto
        btnSubmit.setOnClickListener {
            edt_orgname.error = null
            edt_country.error = null
            edt_directorname.error = null
            edt_panno.error = null
            edt_address.error = null
            edt_tanno.error = null
            if (TextUtils.isEmpty(edt_orgname.text.toString())) {
                edt_orgname.error = getString(R.string.error_orgname)
                edt_orgname.requestFocus()
            } else if (TextUtils.isEmpty(edt_country.text.toString())) {
                edt_country.error = getString(R.string.error_country)
                edt_country.requestFocus()
            } else if (TextUtils.isEmpty(edt_directorname.text.toString())) {
                edt_directorname.error = getString(R.string.error_directorname)
                edt_directorname.requestFocus()
            } else if (TextUtils.isEmpty(edt_panno.text.toString())) {
                edt_panno.error = getString(R.string.error_panno)
                edt_panno.requestFocus()
            } else if (TextUtils.isEmpty(edt_tanno.text.toString())) {
                edt_tanno.error = getString(R.string.error_tanno)
                edt_tanno.requestFocus()
            } else if (TextUtils.isEmpty(edt_address.text.toString())) {
                edt_address.error = getString(R.string.error_address)
                edt_address.requestFocus()
            } else {
                val jsonObject1 = JSONObject()
                try {
                    if (obj != null && Constant.isORGUpdate) {
                        val jsonObject = ApiHandler.getORGAddUpdate(edt_orgname.text.toString(), edt_country.text.toString(), edt_directorname.text.toString(), edt_panno.text.toString(), edt_tanno.text.toString(), edt_address.text.toString())
                        jsonObject.put("entityId", finalOrganizationDto!!.entityId)
//                        RestApiJsonCall.instance.postServerJsonResponse(Request.Method.PUT, requireActivity(), ApiRequestReferralCode.ORGANIZATION_ADD_EDIT, jsonObject, onFragmentCommunicator, fragmentManager)
                        val obj = Gson().fromJson(jsonObject.toString(), OrganizationMasterRequest::class.java)
                        organizationMasterViewModel.callPutOrganizationApi(obj)
                    } else {
                        //jsonObject1.put("menuname", txt_parent_menu.getHint()+"");
                        val jsonObject = ApiHandler.getORGAddUpdate(edt_orgname.text.toString(), edt_country.text.toString(), edt_directorname.text.toString(), edt_panno.text.toString(), edt_tanno.text.toString(), edt_address.text.toString())
//                        RestApiJsonCall.instance.
//                        (Request.Method.POST, requireActivity(), ApiRequestReferralCode.ORGANIZATION_ADD_EDIT, jsonObject, onFragmentCommunicator, fragmentManager)
                        val obj = Gson().fromJson(jsonObject.toString(), OrganizationMasterRequest::class.java)
                        organizationMasterViewModel.callPostOrganizationApi(obj)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
        txtCross.setOnClickListener { dialog!!.dismiss() }
        dialog!!.show()
    }

    override fun onCategoryClicked(o: Any?) {
        dialogcomon(context, "Alert", "Are you sure you Want to Delete Organization ?", false, "", object : AlertEventInterface {
            override fun yesListner() {
                try {
                    val organizationDto = o as OrganizationDto?
//                    val jsonObject = JSONObject()
//                    jsonObject.put("body", organizationDto!!.entityId.toString() + "")
//                    RestApiJsonCall.instance.postServerJsonResponse(Request.Method.DELETE, requireActivity(), ApiRequestReferralCode.ORGANIZATION_DELETE, jsonObject, onFragmentCommunicator, fragmentManager)
                    organizationMasterViewModel.callDeleteOrganizationApi(organizationDto!!.entityId.toString())
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            override fun nesListner() {}
        })
    }

    fun open(msg: String?) {
        dialogcomon(activity, "Alert", msg, true, "OK", object : AlertEventInterface {
            override fun yesListner() {
                menulistdatas = ArrayList()
                getList()
//                RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, requireActivity(), ApiRequestReferralCode.ORGANIZATION_GETALL, "", null, onFragmentCommunicator, fragmentManager)
                organizationMasterViewModel.callGetOrganizationMasterApi()
            }

            override fun nesListner() {}
        })
    }

    interface OnFragmentInteractionListener {
        fun onFragmentInteraction(uri: Uri?)
    }

    companion object {

        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"
        fun newInstance(param1: String?, param2: String?): OrganizationMasterFragment {
            val fragment = OrganizationMasterFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}