package com.aurionpro.gsg_ipms.ui.asset_management.ui

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.DialogInterface
import android.graphics.Color
import android.media.Image
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.webkit.WebView
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.R.*
import com.aurionpro.gsg_ipms.adapter1.AssetAuditListAdapter
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.AssetManagementFragmentBinding
import com.aurionpro.gsg_ipms.databinding.DialogUpdateAssetsBinding
import com.aurionpro.gsg_ipms.interfaces.ExtendedCategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.FragmentRefreshListener
import com.aurionpro.gsg_ipms.interfaces.SortAlertEventInterface1
import com.aurionpro.gsg_ipms.model.assets.AssetAuditResultDto
import com.aurionpro.gsg_ipms.model.assets.AssetLocationDetailsDto
import com.aurionpro.gsg_ipms.model.assets.AssetLocationDetailsResultDto
import com.aurionpro.gsg_ipms.model.product.CategoryDto
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.asset_management.adapter.AssetLocationDetailsAdapter
import com.aurionpro.gsg_ipms.ui.asset_management.data.request.AssetManagementRequest
import com.aurionpro.gsg_ipms.ui.asset_management.data.request.AssetUpdateRequest
import com.aurionpro.gsg_ipms.ui.asset_management.repository.AssetManagementRepository
import com.aurionpro.gsg_ipms.ui.asset_management.viewmodel.AssetManagementViewModel
import com.aurionpro.gsg_ipms.ui.asset_management.viewmodel.AssetManagementViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.addSortToFilter
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.aurionpro.gsg_ipms.utility.Validate
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import com.google.gson.JsonIOException
import org.json.JSONException
import org.json.JSONObject
import org.w3c.dom.Text
import java.util.Collections

class AssetManagementFragment : BaseFragment(), View.OnClickListener,
	ExtendedCategoryItemClickListener {
	
	private var mParam1: String? = null
	private var mParam2: String? = null
	var salutationList = ArrayList<String>()
	var spinnerList = ArrayList<spinnerDto>()
	
	private var isProjectname = false
	private var isCategory = false
	private var isSubCategory = false
	private var isDistrict = false
	private var iscity = false
	private var isPoloceStation = false
	private var isUniqueId = false
	private var isState = false
	
	private var popup_list_classic: ListView? = null
	private var hidePopup_classic: LinearLayout? = null
	private var sharedPreferenceManager: SharedPreferenceManager? = null
	
	private var mAdapter: AssetLocationDetailsAdapter? = null
	private var taskmasterdatas: MutableList<AssetLocationDetailsResultDto>? = null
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
	private lateinit var dialogBinding: DialogUpdateAssetsBinding
	
	var bottomDown: Animation? = null
	private var dialog: Dialog? = null
	private var mListener: OnFragmentInteractionListener? = null
	
	var sortArr1 = arrayOf<String>()
	private var selectedRadio = ""
	private var sortBy = ""
	private lateinit var assetManagementViewModel: AssetManagementViewModel
	
	private lateinit var binding: AssetManagementFragmentBinding
	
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
		savedInstanceState: Bundle?,
	): View? {
		binding = AssetManagementFragmentBinding.inflate(layoutInflater, container, false)
		sharedPreferenceManager = SharedPreferenceManager.instance
		bottomDown = AnimationUtils.loadAnimation(activity, anim.bottom_down)
		return binding.root
	}
	
	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		super.onViewCreated(view, savedInstanceState)
		initView()
	}
	
	@SuppressLint("WrongConstant")
	private fun initView() {
		
		binding.txtDistict!!.setOnClickListener(this)
		binding.txtCity!!.setOnClickListener(this)
		binding.txtPoliceStation!!.setOnClickListener(this)
		binding.txtUniqueId!!.setOnClickListener(this)
		binding.txtState!!.setOnClickListener(this)
		binding.txtProjectname!!.setOnClickListener(this)
		binding.txtCategoty!!.setOnClickListener(this)
		binding.txtDistict!!.setOnClickListener(this)
		binding.txtSubCategoty!!.setOnClickListener(this)
		binding.txtClear!!.setOnClickListener(this)
		binding.btnCancel!!.setOnClickListener(this)
		binding.btnApply!!.setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtfilter).setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.cancel).setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.confirm).setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtsort).setOnClickListener(this)
		requireActivity().findViewById<View>(R.id.stop_touch).setOnClickListener(this)
		
		sortArr1 = arrayOf(
			getString(string.sortby_assetName), getString(string.sortby_unique_site_id), getString(
				string.sortby_district
			), getString(string.sortby_sub_category)
		)
		selectedRadio = sortArr1[0]
		sortBy = Constant.ASC
		initLayout()
		
		manager = LinearLayoutManager(activity, LinearLayout.VERTICAL, false)
		binding.recycleviewsearch!!.layoutManager = manager
		val districtList = sharedPreferenceManager!!.districtList
		
		getList()
		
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
		
		requireActivity().findViewById<ListView>(R.id.popup_list).onItemClickListener =
			OnItemClickListener { parent, view, position, id ->
				if (isProjectname || isCategory || isSubCategory || isDistrict || iscity || isPoloceStation || isUniqueId || isState) {
					selectedListItem1 = spinnerList[position]
				} else {
					selectedListItem = salutationList[position]
				}
				setEnabled()
				if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
					if (isProjectname) {
						binding.txtProjectname!!.text = selectedListItem1!!.showText.toString()
						binding.txtProjectname!!.hint = selectedListItem1!!.passText
					} else if (isCategory) {
						binding.txtCategoty!!.text = selectedListItem1!!.showText.toString()
						binding.txtCategoty!!.hint = selectedListItem1!!.passText
						if (position != 0) {
							val jsonObject1 = JSONObject()
							try {
								jsonObject1.put("body", selectedListItem1!!.passText)
								//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETSUBALLCATEGORY, "", jsonObject1, onFragmentCommunicator, fragmentManager)
								assetManagementViewModel.callSubCategoryApi(selectedListItem1!!.passText)
							} catch (e: JSONException) {
								e.printStackTrace()
							}
						}
						
					} else if (isSubCategory) {
						binding.txtSubCategoty!!.text = selectedListItem1!!.showText.toString()
						binding.txtSubCategoty!!.hint = selectedListItem1!!.passText
					} else if (isState) {
						binding.txtState!!.text = selectedListItem1!!.showText.toString()
						binding.txtState!!.hint = selectedListItem1!!.passText
						val jsonObject1 = JSONObject()
						try {
							jsonObject1.put("body", selectedListItem1!!.passText)
							//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject1, onFragmentCommunicator, fragmentManager)
							assetManagementViewModel.callDistrictApi(selectedListItem1!!.passText)
						} catch (e: JSONException) {
							e.printStackTrace()
						}
					} else if (isDistrict) {
						val selecteddistrict =
							sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")
						if (!selecteddistrict.equals("", ignoreCase = true)) {
							if (position != 0) {
								sharedPreferenceManager!!.setStringValue(
									Constant.SELECTEDDISTRICT,
									selectedListItem1!!.showText.toString() + "@@" + selectedListItem1!!.passText
								)
							}
						}
						binding.txtDistict!!.text = selectedListItem1!!.showText.toString()
						binding.txtDistict!!.hint = selectedListItem1!!.passText
						binding.txtCity!!.text = Constant.hint_Search_by_select_city
						binding.txtCity!!.hint = "null"
						binding.txtPoliceStation!!.text =
							Constant.hint_Search_by_select_policeStation
						binding.txtPoliceStation!!.hint = "null"
						binding.txtUniqueId!!.text = Constant.hint_Search_by_select_location
						binding.txtUniqueId!!.hint = "null"
						val jsonObject2 = JSONObject()
						try {
							jsonObject2.put("body", selectedListItem1!!.showText)
							//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT, "", jsonObject2, onFragmentCommunicator, fragmentManager)
							assetManagementViewModel.callActiveCityApi(selectedListItem1!!.showText)
						} catch (e: JSONException) {
							e.printStackTrace()
						}
					} else if (iscity) {
						binding.txtCity!!.text = selectedListItem1!!.showText.toString()
						binding.txtCity!!.hint = selectedListItem1!!.passText
						binding.txtPoliceStation!!.text =
							Constant.hint_Search_by_select_policeStation
						binding.txtPoliceStation!!.hint = "null"
						binding.txtUniqueId!!.text = Constant.hint_Search_by_select_location
						binding.txtUniqueId!!.hint = "null"
						val jsonObject2 = JSONObject()
						try {
							if (position != 0) {
								jsonObject2.put("body", selectedListItem1!!.showText)
								//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_POLICESTATION_FROM_CITY, "", jsonObject2, onFragmentCommunicator, fragmentManager)
								assetManagementViewModel.callPoliceStationFromCityApi(
									selectedListItem1!!.showText
								)
							}
						} catch (e: JSONException) {
							e.printStackTrace()
						}
					} else if (isPoloceStation) {
						binding.txtPoliceStation!!.text = selectedListItem1!!.showText.toString()
						binding.txtPoliceStation!!.hint = selectedListItem1!!.passText
						binding.txtUniqueId!!.text = Constant.hint_Search_by_select_location
						binding.txtUniqueId!!.hint = "null"
						val jsonObject2 = JSONObject()
						try {
							if (position != 0) {
								jsonObject2.put("body", selectedListItem1!!.showText)
								//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_LOCATION_FROM_POLICESTATION, "", jsonObject2, onFragmentCommunicator, fragmentManager)
								assetManagementViewModel.callLocationFromPoliceStationApi(
									selectedListItem1!!.showText
								)
							}
						} catch (e: JSONException) {
							e.printStackTrace()
						}
					} else if (isUniqueId) {
						binding.txtUniqueId!!.text = selectedListItem1!!.showText.toString()
						binding.txtUniqueId!!.hint = selectedListItem1!!.passText
					}
				}
				binding.hidePopup!!.startAnimation(bottomDown)
				binding.hidePopup!!.visibility = View.INVISIBLE
			}
		
		(activity as MainActivity?)!!.fragmentRefreshListener = object : FragmentRefreshListener {
			override fun onRefresh() {
				
				// Refresh Your Fragment
				var getDistrict =
					sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")
				if (!getDistrict.equals("", ignoreCase = true)) {
					if (getDistrict != null) {
						binding.txtDistict!!.text = getDistrict.split("@@").toTypedArray()[0]
						binding.txtDistict!!.hint = getDistrict.split("@@").toTypedArray()[1]
						
						val jsonObject2 = JSONObject()
						try {
							// List<DistrictParentDto> districtList = sharedPreferenceManager.getDistrictList();
							jsonObject2.put("body", getDistrict.split("@@").toTypedArray()[0])
							//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT, "", jsonObject2, onFragmentCommunicator, fragmentManager)
							assetManagementViewModel.callActiveCityApi(
								getDistrict.split("@@").toTypedArray()[0]
							)
							
						} catch (e: JSONException) {
							e.printStackTrace()
						}
					}
				}
			}
		}
		
		val assetManagementRepository = AssetManagementRepository(requireActivity())
		val assetManagementViewModelProviderFactory =
			AssetManagementViewModelProviderFactory(requireActivity(), assetManagementRepository)
		assetManagementViewModel =
			ViewModelProvider(this, assetManagementViewModelProviderFactory).get(
				AssetManagementViewModel::class.java
			)
		
		requiredApiResponse
		
		assetManagementViewModel.getCommon().observe(viewLifecycleOwner) { response ->
			when (response) {
				is Resource1.Success -> {
					if (response.data?.api == ApiRequestReferralCode.GETALLASSETDATA) {
						val list = response.data?.assetLocation
						if (list != null) {
							
							try {
								assetLocationDetailsDto = list
								searchCount = assetLocationDetailsDto.totalElements
								Total_page = searchCount / Constant.PAGE_SIZE + 1
								requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text =
									Constant.total_count + searchCount
								allassetList = assetLocationDetailsDto.content
								
							} catch (e: Exception) {
								e.printStackTrace()
								searchCount = 0
							}
							
							if (allassetList.isNotEmpty()) {
								taskmasterdatas!!.addAll(allassetList)
								sort(selectedRadio, sortBy)
								mAdapter!!.notifyDataSetChanged()
							} else {
								requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text =
									Constant.total_count + searchCount
								requireActivity().findViewById<LinearLayout>(R.id.layout_filters)!!.visibility =
									View.GONE
								requireActivity().findViewById<View>(R.id.stop_touch)!!.visibility =
									View.GONE
								requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility =
									View.GONE
								requireActivity().findViewById<LinearLayout>(R.id.layout_sizeCount)!!.visibility =
									View.VISIBLE
								binding.recycleviewsearch!!.isEnabled = false
								binding.layoutNodataFound!!.visibility = View.VISIBLE
							}
							
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT) {
						val list = response.data?.list
						if (list != null) {
							if (list.isNotEmpty()) {
								activeCityList = list
							} else {
								Toast.makeText(context, "No Cities found!", Toast.LENGTH_SHORT)
									.show()
							}
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETALLCATEGORY) {
						val list = response.data?.list
						if (list != null) {
							categoryList = list
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETALL_STATE) {
						val list = response.data?.list
						if (list != null) {
							if (list.isNotEmpty()) {
								allstateList = list
							} else {
								binding.txtDistict.text = Constant.hint_Search_by_district
								binding.txtDistict!!.hint = ""
								activeCityList = ArrayList()
								Toast.makeText(context, "No Cities found!", Toast.LENGTH_SHORT)
									.show()
							}
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETALLDISTRICT) {
						val list = response.data?.list
						if (list != null) {
							if (list.isNotEmpty()) {
								alldistrictList = list
							} else {
								Toast.makeText(context, "No Cities found!", Toast.LENGTH_SHORT)
									.show()
							}
						}
					} else if (response.data?.api == ApiRequestReferralCode.PROJECTSNAME) {
						val list = response.data?.list
						if (list != null) {
							projectnameList = list
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETSUBALLCATEGORY) {
						val list = response.data?.list
						if (list != null) {
							subCategoriList = list
							binding.txtSubCategoty!!.text =
								Constant.hint_Search_by_select_sub_category
							if (subCategoriList.isEmpty()) {
								Toast.makeText(context, "No data Found!", Toast.LENGTH_SHORT).show()
							}
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETALLLOCATIONFORDROPDOWN) {
						val list = response.data?.list
						if (list != null) {
							if (list.isNotEmpty()) {
								allLocationList = list
							}
							Constant.isgetAssetLocationList = false
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETACTIVE_LOCATION_FROM_POLICESTATION) {
						val list = response.data?.list
						if (list != null) {
							if (list.isNotEmpty()) {
								activelocationList = list
							} else {
								Toast.makeText(context, "No Location found!", Toast.LENGTH_SHORT)
									.show()
							}
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETACTIVE_POLICESTATION_FROM_CITY) {
						val list = response.data?.list
						if (list != null) {
							if (list.isNotEmpty()) {
								activepolocestationList = list
							} else {
								Toast.makeText(
									context,
									"No Police station found!",
									Toast.LENGTH_SHORT
								).show()
							}
						}
					}
					hideOverlay(requireActivity().supportFragmentManager)
				}
				
				is Resource1.Error -> {
					if (activity != null) {
						hideOverlay(requireActivity().supportFragmentManager)
						ErrorResponseCommonFile(
							requireActivity(),
							response.errorData,
							response.message,
							requireActivity().supportFragmentManager
						)
					}
				}
				
				is Resource1.Loading -> {
					Utility.showOverlay(requireActivity().supportFragmentManager)
				}
			}
		}
		
		assetManagementViewModel.getAudit().observe(viewLifecycleOwner) { response ->
			when (response) {
				is Resource1.Success -> {
					if (response.data?.api == ApiRequestReferralCode.GETASSETAUDITBYID) {
						val list = response.data?.audit
						if (list != null) {
							try {
								if (list.isNotEmpty()) {
									assetLocationDetailsList = list
									dialogWorkFlowHistoryList(
										requireActivity(),
										assetLocationDetailsList
									)
								} else {
									Toast.makeText(context, "No Data Found!", Toast.LENGTH_SHORT)
										.show()
								}
							} catch (e: NumberFormatException) {
							} catch (e: JsonIOException) {
								//hideOverlay(fragmentManager)
							}
						} else {
							Toast.makeText(context, "No Data Found!", Toast.LENGTH_SHORT).show()
						}
					} else if (response.data?.api == ApiRequestReferralCode.UPDATEASSETDATA) {
						dialog!!.dismiss()
						
						try {
							showToastOverlay(
								requireActivity().supportFragmentManager,
								"Record Update successfully.",
								mipmap.completed
							)
							getList()
							
							val assetname = binding.edtAssetname1!!.text.toString()
							val serialno = binding.edtSerialno!!.text.toString()
							val assetTag = binding.edtAssetTag!!.text.toString()
							val projectName = binding.txtProjectname!!.hint.toString() + ""
							val categoty = binding.txtCategoty!!.hint.toString() + ""
							val subcategoty = binding.txtSubCategoty!!.hint.toString() + ""
							val city = binding.txtCity!!.hint.toString() + ""
							val policeStation = binding.txtPoliceStation!!.hint.toString() + ""
							val locationID = binding.txtUniqueId!!.hint.toString() + ""
							
							val selecteddistrict = sharedPreferenceManager!!.getStringValue(
								Constant.SELECTEDDISTRICT,
								""
							)
							if (selecteddistrict != null && !selecteddistrict.equals(
									"",
									ignoreCase = true
								)
							) {
								val jsonObject = ApiHandler.getAssetLocationInput(
									PageNo,
									Constant.PAGE_SIZE,
									assetname,
									serialno,
									assetTag,
									projectName,
									categoty,
									subcategoty,
									selecteddistrict.split("@@").toTypedArray()[0],
									city,
									policeStation,
									locationID,
									""
								)
								//RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLASSETDATA, jsonObject, this, fragmentManager)
								
								val obj = Gson().fromJson(
									jsonObject.toString(),
									AssetManagementRequest::class.java
								)
								assetManagementViewModel.callAssetByFilterApi(
									PageNo,
									Constant.PAGE_SIZE,
									obj
								)
								
							} else {
								val jsonObject = ApiHandler.getAssetLocationInput(
									PageNo,
									Constant.PAGE_SIZE,
									assetname,
									serialno,
									assetTag,
									projectName,
									categoty,
									subcategoty,
									binding.txtDistict!!.hint.toString() + "",
									city,
									policeStation,
									locationID,
									binding.txtState!!.hint.toString() + ""
								)
								//RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLASSETDATA, jsonObject, this, fragmentManager)
								val obj = Gson().fromJson(
									jsonObject.toString(),
									AssetManagementRequest::class.java
								)
								assetManagementViewModel.callAssetByFilterApi(
									PageNo,
									Constant.PAGE_SIZE,
									obj
								)
								
							}
							
						} catch (e: Exception) {
							e.printStackTrace()
						}
						
					}
					hideOverlay(requireActivity().supportFragmentManager)
				}
				
				is Resource1.Error -> {
					hideOverlay(requireActivity().supportFragmentManager)
					ErrorResponseCommonFile(
						requireActivity(),
						response.errorData,
						response.message,
						requireActivity().supportFragmentManager
					)
				}
				
				is Resource1.Loading -> {
					Utility.showOverlay(requireActivity().supportFragmentManager)
				}
			}
		}
		
	}
	
	private fun getList() {
		taskmasterdatas = ArrayList()
		mAdapter = AssetLocationDetailsAdapter(requireActivity(), taskmasterdatas!!, this)
		binding.recycleviewsearch!!.adapter = mAdapter
		mAdapter!!.notifyDataSetChanged()
	}
	
	private val requiredApiResponse: Unit
		private get() {
			val jsonObject1 = JSONObject()
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.PROJECTSNAME, "", null, onFragmentCommunicator, fragmentManager)
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLCATEGORY, "", null, onFragmentCommunicator, fragmentManager)
			val jsonObject2 = JSONObject()
			try {
				val selected_district =
					sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")
				if (selected_district != null && !selected_district.equals("", ignoreCase = true)) {
					binding.stateLayout!!.visibility = View.GONE
					binding.txtDistict!!.isEnabled = false
					binding.txtDistict!!.text = Constant.hint_Search_by_district
					binding.txtDistict!!.hint = ""
					binding.txtDistict!!.text = selected_district.split("@@").toTypedArray()[0]
					
					binding.txtDistict!!.hint = selected_district.split("@@").toTypedArray()[1]
					
					//List<DistrictParentDto> districtList = sharedPreferenceManager.getDistrictList();
					jsonObject2.put("body", selected_district.split("@@").toTypedArray()[0])
					//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT, "", jsonObject2, onFragmentCommunicator, fragmentManager)
					assetManagementViewModel.callActiveCityApi(
						selected_district.split("@@").toTypedArray()[0]
					)
				} else {
					binding.stateLayout!!.visibility = View.VISIBLE
					//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALL_STATE, "", null, onFragmentCommunicator, fragmentManager)
					assetManagementViewModel.callStateApi()
					binding.txtDistict!!.isEnabled = true
					binding.txtDistict!!.setTextColor(Color.BLACK)
					binding.txtDistict!!.text = Constant.hint_Search_by_district
					binding.txtDistict!!.hint = ""
				}
			} catch (e: JSONException) {
				e.printStackTrace()
			}
			val jsonObject = ApiHandler.getAssetLocationInput(
				PageNo,
				Constant.PAGE_SIZE,
				"",
				"",
				"",
				"",
				"",
				"",
				"",
				"",
				"",
				"",
				""
			)
			// RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLASSETDATA, jsonObject, onFragmentCommunicator, fragmentManager)
			val obj = Gson().fromJson(jsonObject.toString(), AssetManagementRequest::class.java)
			assetManagementViewModel.callAllAssetApi(PageNo, Constant.PAGE_SIZE, obj)
			
			if (Constant.isgetAssetLocationList) {
				assetManagementViewModel.callLocationApi()
			}
		}
	
	private fun fetchdeta() {
		binding.progress!!.visibility = View.VISIBLE
		Handler().postDelayed({
			val assetname = binding.edtAssetname1!!.text.toString()
			val serialno = binding.edtSerialno!!.text.toString()
			val assetTag = binding.edtAssetTag!!.text.toString()
			val projectName = binding.txtProjectname!!.hint.toString() + ""
			val categoty = binding.txtCategoty!!.hint.toString() + ""
			val subcategoty = binding.txtSubCategoty!!.hint.toString() + ""
			val district = binding.txtDistict!!.hint.toString() + ""
			val city = binding.txtCity!!.hint.toString() + ""
			val policeStation = binding.txtPoliceStation!!.hint.toString() + ""
			val locationID = binding.txtUniqueId!!.hint.toString() + ""
			val selecteddistrict =
				sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")
			if (selecteddistrict != null && selecteddistrict.equals("", ignoreCase = true)) {
				val jsonObject = ApiHandler.getAssetLocationInput(
					PageNo,
					Constant.PAGE_SIZE,
					assetname,
					serialno,
					assetTag,
					projectName,
					categoty,
					subcategoty,
					selecteddistrict.split("@@").toTypedArray()[0],
					city,
					policeStation,
					locationID,
					""
				)
//                RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLASSETDATA, jsonObject, onFragmentCommunicator, fragmentManager)
				
				val obj = Gson().fromJson(jsonObject.toString(), AssetManagementRequest::class.java)
				assetManagementViewModel.callAssetByFilterApi(PageNo, Constant.PAGE_SIZE, obj)
				
			} else {
				val jsonObject = ApiHandler.getAssetLocationInput(
					PageNo,
					Constant.PAGE_SIZE,
					assetname,
					serialno,
					assetTag,
					projectName,
					categoty,
					subcategoty,
					district,
					city,
					policeStation,
					locationID,
					binding.txtState!!.hint.toString() + ""
				)
//                RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLASSETDATA, jsonObject, onFragmentCommunicator, fragmentManager)
				
				val obj = Gson().fromJson(jsonObject.toString(), AssetManagementRequest::class.java)
				assetManagementViewModel.callAssetByFilterApi(PageNo, Constant.PAGE_SIZE, obj)
				
			}
			//
			mAdapter!!.notifyDataSetChanged()
			binding.progress!!.visibility = View.GONE
		}, 500)
	}
	
	fun onButtonPressed(uri: Uri?) {
		if (mListener != null) {
			mListener!!.onFragmentInteraction(uri)
		}
	}
	
	override fun onDetach() {
		super.onDetach()
		mListener = null
	}
	
	private fun sortByAssetName(sorting: String) {
		try {
			if (sorting.equals(Constant.ASC, ignoreCase = true)) {
				Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.assetname.compareTo(rhs.assetname) }
			} else {
				Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.assetname.compareTo(lhs.assetname) }
			}
		} catch (e: Exception) {
		}
		mAdapter!!.notifyDataSetChanged()
	}
	
	private fun sortUniqueSiteid(sorting: String) {
		try {
			if (sorting.equals(Constant.ASC, ignoreCase = true)) {
				Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.location.compareTo(rhs.location) }
			} else {
				Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.location.compareTo(lhs.location) }
			}
		} catch (e: Exception) {
		}
		mAdapter!!.notifyDataSetChanged()
	}
	
	private fun sortDistrict(sorting: String) {
		try {
			if (sorting.equals(Constant.ASC, ignoreCase = true)) {
				Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.district.compareTo(rhs.district) }
			} else {
				Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.district.compareTo(lhs.district) }
			}
		} catch (e: Exception) {
		}
		mAdapter!!.notifyDataSetChanged()
	}
	
	private fun sortSubCategory(sorting: String) {
		try {
			if (sorting.equals(Constant.ASC, ignoreCase = true)) {
				Collections.sort(taskmasterdatas) { lhs, rhs -> lhs.subcategory.compareTo(rhs.subcategory) }
			} else {
				Collections.sort(taskmasterdatas) { lhs, rhs -> rhs.subcategory.compareTo(lhs.subcategory) }
			}
		} catch (e: Exception) {
		}
		mAdapter!!.notifyDataSetChanged()
	}
	
	override fun onClick(view: View) {
		when (view.id) {
			R.id.txtsort -> {
				sortBy = if (sortBy.equals(
						Constant.ASC,
						ignoreCase = true
					)
				) Constant.DESC else Constant.ASC
				sort(selectedRadio, sortBy)
			}
			
			R.id.txt_projectname -> {
				isCategory = false
				isSubCategory = false
				isProjectname = true
				isDistrict = false
				isState = false
				isPoloceStation = false
				iscity = false
				isUniqueId = false
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text =
					Constant.hint_Search_by_project
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Project Name"
				//salutationList = new ArrayList<String>();
				spinnerList = ArrayList()
				try {
					if (projectnameList.size > 0) {
						val dto1 = spinnerDto()
						dto1.showText = "Project Name"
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
			
			R.id.txt_sub_categoty -> if (binding.txtCategoty!!.text != Constant.hint_Search_by_select_city) {
				isCategory = false
				isSubCategory = true
				isProjectname = false
				isDistrict = false
				isPoloceStation = false
				isState = false
				iscity = false
				isUniqueId = false
				// isProd_name = false;
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Sub-Categoty"
				spinnerList = ArrayList()
				try {
					if (subCategoriList.size > 0) {
						val dto1 = spinnerDto()
						dto1.showText = Constant.hint_Search_by_select_sub_category
						dto1.passText = ""
						spinnerList.add(dto1)
						var i = 0
						while (i < subCategoriList.size) {
							val dto = spinnerDto()
							dto.showText = subCategoriList[i].selectionvalue
							dto.passText = subCategoriList[i].selectionid
							spinnerList.add(dto)
							i++
						}
						setPopupListAdapterProject(spinnerList)
					} else {
						val snackbar1 =
							Snackbar.make(view, "Sub-Categoty not found!", Snackbar.LENGTH_SHORT)
						snackbar1.show()
					}
				} catch (e: Exception) {
				}
			} else {
				val snackbar1 = Snackbar.make(view, "Select Category First!", Snackbar.LENGTH_SHORT)
				snackbar1.show()
			}
			
			R.id.txt_categoty -> {
				isCategory = true
				isSubCategory = false
				isProjectname = false
				isDistrict = false
				isPoloceStation = false
				isState = false
				iscity = false
				isUniqueId = false
				
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text =
					"Select Category"
				spinnerList = ArrayList()
				try {
					if (categoryList.size > 0) {
						val dto1 = spinnerDto()
						dto1.showText = Constant.hint_Search_by_select_category
						dto1.passText = ""
						spinnerList.add(dto1)
						var i = 0
						while (i < categoryList.size) {
							val dto = spinnerDto()
							dto.showText = categoryList[i].selectionvalue
							dto.passText = categoryList[i].selectionid
							spinnerList.add(dto)
							i++
						}
						setPopupListAdapterProject(spinnerList)
					}
				} catch (e: Exception) {
				}
			}
			
			R.id.txt_state -> {
				
				isCategory = false
				isState = true
				isSubCategory = false
				isProjectname = false
				isDistrict = false
				isPoloceStation = false
				iscity = false
				isUniqueId = false
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text =
					Constant.hint_Search_by_project
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Common"
				
				spinnerList = ArrayList()
				try {
					if (allstateList.size > 0) {
						val dto1 = spinnerDto()
						dto1.showText = Constant.hint_Search_by_state
						dto1.passText = ""
						spinnerList.add(dto1)
						var i = 0
						while (i < allstateList.size) {
							val dto = spinnerDto()
							dto.showText = allstateList[i].selectionvalue
							dto.passText = allstateList[i].selectionid
							spinnerList.add(dto)
							i++
						}
						setPopupListAdapterProject(spinnerList)
					}
				} catch (e: Exception) {
				}
			}
			
			R.id.txt_distict -> {
				isCategory = false
				isSubCategory = false
				isProjectname = false
				isDistrict = true
				isState = false
				isPoloceStation = false
				iscity = false
				isUniqueId = false
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text =
					Constant.hint_Search_District
				//salutationList = new ArrayList<String>();
				val selecteddistrict =
					sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")
				if (!selecteddistrict.equals("", ignoreCase = true)) {
					val districtList = sharedPreferenceManager!!.districtList
					spinnerList = ArrayList()
					try {
						if (districtList.size > 0) {
							val dto1 = spinnerDto()
							dto1.showText = Constant.hint_Search_by_district
							dto1.passText = ""
							spinnerList.add(dto1)
							// List<ProjectnameChildDto> searchResults = projectnameParentDto.getSearchResults();
							var i = 0
							while (i < districtList.size) {
								val dto = spinnerDto()
								dto.showText = districtList[i]!!.id.geographyname
								dto.passText = districtList[i]!!.id.geographyname
								spinnerList.add(dto)
								i++
							}
							setPopupListAdapterProject(spinnerList)
						}
					} catch (e: Exception) {
					}
				} else {
					if (binding.txtState!!.text != Constant.hint_Search_by_state) {
						spinnerList = ArrayList()
						try {
							if (alldistrictList.size > 0) {
								val dto1 = spinnerDto()
								dto1.showText = Constant.hint_Search_by_district
								dto1.passText = ""
								spinnerList.add(dto1)
								//List<ProjectnameChildDto> searchResults = projectnameParentDto.getSearchResults();
								var i = 0
								while (i < alldistrictList.size) {
									val dto = spinnerDto()
									dto.showText = alldistrictList[i].selectionvalue
									dto.passText = alldistrictList[i].selectionid
									spinnerList.add(dto)
									i++
								}
								setPopupListAdapterProject(spinnerList)
							}
						} catch (e: Exception) {
						}
					} else {
						val snackbar1 =
							Snackbar.make(view, "Select Common First!", Snackbar.LENGTH_SHORT)
						snackbar1.show()
					}
				}
			}
			
			R.id.txt_unique_id -> {
				isCategory = false
				isSubCategory = false
				isProjectname = false
				isDistrict = false
				isState = false
				isPoloceStation = false
				iscity = false
				isUniqueId = true
				//isProd_name = false;
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text =
					Constant.hint_Search_by_select_location
				spinnerList = ArrayList()
				try {
					if (activelocationList.size > 0) {
						val dto1 = spinnerDto()
						dto1.showText = Constant.hint_Search_by_select_location
						dto1.passText = ""
						spinnerList.add(dto1)
						var i = 0
						while (i < activelocationList.size) {
							val dto = spinnerDto()
							dto.showText = activelocationList[i].selectionvalue
							dto.passText = activelocationList[i].selectionid
							spinnerList.add(dto)
							i++
						}
						setPopupListAdapterProject(spinnerList)
						// setDisabled();
					}
				} catch (e: Exception) {
				}
			}
			
			R.id.txt_police_station -> {
				isCategory = false
				isSubCategory = false
				isProjectname = false
				isDistrict = false
				isState = false
				isPoloceStation = true
				iscity = false
				isUniqueId = false
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text =
					Constant.hint_Search_by_select_policeStation
				spinnerList = ArrayList()
				try {
					if (activepolocestationList.size > 0) {
						val dto1 = spinnerDto()
						dto1.showText = Constant.hint_Search_by_select_policeStation
						dto1.passText = ""
						spinnerList.add(dto1)
						var i = 0
						while (i < activepolocestationList.size) {
							val dto = spinnerDto()
							dto.showText = activepolocestationList[i].selectionvalue
							dto.passText = activepolocestationList[i].selectionid
							spinnerList.add(dto)
							i++
						}
						setPopupListAdapterProject(spinnerList)
						setDisabled()
					}
				} catch (e: Exception) {
				}
			}
			
			R.id.txt_city -> {
				isCategory = false
				isSubCategory = false
				isProjectname = false
				isDistrict = false
				iscity = true
				isState = false
				isPoloceStation = false
				isUniqueId = false
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text =
					Constant.hint_Search_by_City
				spinnerList = ArrayList()
				try {
					if (activeCityList.size > 0) {
						val dto1 = spinnerDto()
						dto1.showText = Constant.hint_Search_by_City
						dto1.passText = ""
						spinnerList.add(dto1)
						var i = 0
						while (i < activeCityList.size) {
							val dto = spinnerDto()
							dto.showText = activeCityList[i].selectionvalue
							dto.passText = activeCityList[i].selectionid
							spinnerList.add(dto)
							i++
						}
						setPopupListAdapterProject(spinnerList)
						setDisabled()
					}
				} catch (e: Exception) {
				}
			}
			
			R.id.btnApply -> {
				taskmasterdatas = null
				taskmasterdatas = ArrayList()
				PageNo = 1
				Total_page = 1
				getList()
				val assetname = binding.edtAssetname1!!.text.toString()
				val serialno = binding.edtSerialno!!.text.toString()
				val assetTag = binding.edtAssetTag!!.text.toString()
				val projectName = binding.txtProjectname!!.hint.toString() + ""
				val categoty = binding.txtCategoty!!.hint.toString() + ""
				val subcategoty = binding.txtSubCategoty!!.hint.toString() + ""
				//  String district = txt_distict.getHint() + "";
				val city = binding.txtCity!!.hint.toString() + ""
				val policeStation = binding.txtPoliceStation!!.hint.toString() + ""
				val locationID = binding.txtUniqueId!!.hint.toString() + ""
				closeFilter()
				val selecteddistrict1 =
					sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")
				if (selecteddistrict1 != null && !selecteddistrict1.equals("", ignoreCase = true)) {
					val jsonObject = ApiHandler.getAssetLocationInput(
						PageNo,
						Constant.PAGE_SIZE,
						assetname,
						serialno,
						assetTag,
						projectName,
						categoty,
						subcategoty,
						selecteddistrict1.split("@@").toTypedArray()[0],
						city,
						policeStation,
						locationID,
						""
					)
					//RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLASSETDATA, jsonObject, onFragmentCommunicator, fragmentManager)
					val obj =
						Gson().fromJson(jsonObject.toString(), AssetManagementRequest::class.java)
					assetManagementViewModel.callAssetByFilterApi(PageNo, Constant.PAGE_SIZE, obj)
				} else {
					val jsonObject = ApiHandler.getAssetLocationInput(
						PageNo,
						Constant.PAGE_SIZE,
						assetname,
						serialno,
						assetTag,
						projectName,
						categoty,
						subcategoty,
						binding.txtDistict!!.hint.toString() + "",
						city,
						policeStation,
						locationID,
						binding.txtState!!.hint.toString() + ""
					)
					//RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETALLASSETDATA, jsonObject, onFragmentCommunicator, fragmentManager)
					val obj =
						Gson().fromJson(jsonObject.toString(), AssetManagementRequest::class.java)
					assetManagementViewModel.callAssetByFilterApi(PageNo, Constant.PAGE_SIZE, obj)
				}
			}
			
			R.id.btnCancel, R.id.stop_touch ->                 //Stop the touch or close filter
				closeFilter()
			
			R.id.txtfilter -> {
				requireActivity().findViewById<TextView>(R.id.txtsort)!!.isEnabled = false
				requireActivity().findViewById<TextView>(R.id.txtfilter)!!.isEnabled = false
				requireActivity().findViewById<RelativeLayout>(R.id.sortLinear)!!.removeAllViews()
				val sortLay = addSortToFilter(
					context,
					sortArr1,
					selectedRadio,
					object : SortAlertEventInterface1 {
						override fun onCheckedSortListner(txt: String, asc: String) {
							sort(txt, asc)
							closeFilter()
						}
					})
				if (sortLay.parent != null) {
					(sortLay.parent as ViewGroup).removeView(sortLay)
				}
				requireActivity().findViewById<RelativeLayout>(R.id.sortLinear)!!.addView(sortLay)
				requireActivity().findViewById<RelativeLayout>(R.id.sortLinear)!!.visibility =
					View.VISIBLE
				requireActivity().findViewById<LinearLayout>(R.id.layout_filters)!!
					.startAnimation(AnimationUtils.loadAnimation(context, anim.slide_in_right))
				requireActivity().findViewById<LinearLayout>(R.id.layout_filters)!!.visibility =
					View.VISIBLE
				requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility =
					View.VISIBLE
				requireActivity().findViewById<LinearLayout>(R.id.layout_sizeCount)!!.visibility =
					View.VISIBLE
				requireActivity().findViewById<View>(R.id.stop_touch)!!.visibility = View.VISIBLE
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
			
			R.id.txt_clear -> {
				binding.sortLinear!!.removeAllViews()
				sortBy = Constant.ASC
				selectedRadio = sortArr1[0]
				val sortLay1 = addSortToFilter(
					context,
					sortArr1,
					selectedRadio,
					object : SortAlertEventInterface1 {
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
				binding.txtProjectname.text = Constant.hint_Search_by_project
				binding.txtProjectname.hint = ""
				binding.txtCategoty.text = Constant.hint_Search_by_select_category
				binding.txtCategoty.hint = ""
				binding.txtSubCategoty.text = Constant.hint_Search_by_select_sub_category
				binding.txtSubCategoty.hint = ""
				binding.txtCity.text = getString(string.search_by_city1)
				binding.txtCity.hint = ""
				binding.txtState.text = getString(string.search_by_state)
				binding.txtState.hint = ""
				binding.txtPoliceStation.text = getString(string.search_by_policestation)
				binding.txtPoliceStation.hint = ""
				binding.txtUniqueId.text = getString(string.search_by_uniqueId)
				binding.txtUniqueId.hint = ""
				val selecteddistrict2 =
					sharedPreferenceManager?.getStringValue(Constant.SELECTEDDISTRICT, "")
				if (selecteddistrict2.equals("", ignoreCase = true)) {
					binding.txtDistict.text = Constant.hint_Search_by_district
					binding.txtDistict.hint = ""
				}
				binding.edtAssetname1.setText("")
				binding.edtSerialno.setText("")
				binding.edtAssetTag.setText("")
			}
		}
	}
	
	private fun closeFilter() {
		requireActivity().findViewById<LinearLayout>(R.id.layout_filters)
			.startAnimation(AnimationUtils.loadAnimation(context, anim.slide_out_right))
		requireActivity().findViewById<TextView>(R.id.txtsort).isEnabled = true
		requireActivity().findViewById<TextView>(R.id.txtfilter).isEnabled = true
		requireActivity().findViewById<LinearLayout>(R.id.layout_filters).visibility = View.GONE
		requireActivity().findViewById<LinearLayout>(R.id.layout_list).visibility = View.VISIBLE
		requireActivity().findViewById<LinearLayout>(R.id.layout_sizeCount).visibility =
			View.VISIBLE
		binding.recycleviewsearch.isEnabled = true
		binding.recycleviewsearch.isClickable = true
		requireActivity().findViewById<View>(R.id.stop_touch).visibility = View.GONE
		binding.layoutNodataFound.visibility = View.GONE
	}
	
	private fun sort(radio: String, sortingBy: String) {
		if (radio == getString(string.sortby_assetName)) {
			sortByAssetName(sortingBy)
		} else if (radio == getString(string.sortby_unique_site_id)) {
			sortUniqueSiteid(sortingBy)
		} else if (radio == getString(string.sortby_district)) {
			sortDistrict(sortingBy)
		} else if (radio == getString(string.sortby_sub_category)) {
			sortSubCategory(sortingBy)
		}
		selectedRadio = radio
		sortBy = sortingBy
		requireActivity().findViewById<TextView>(R.id.txtsort).text = sortBy
	}
	
	var projectnameParentDto: ProjectnameParentDto? = null
	var categoryDto: CategoryDto? = null
	var subcategoryDto: CategoryDto? = null
	lateinit var assetLocationDetailsDto: AssetLocationDetailsDto
	var projectnameList: List<Common> = ArrayList()
	var categoryList: List<Common> = ArrayList()
	var subCategoriList: List<Common> = ArrayList()
	var allLocationList: List<Common> = ArrayList()
	var activeCityList: List<Common> = ArrayList()
	var activepolocestationList: List<Common> = ArrayList()
	var activelocationList: List<Common> = ArrayList()
	var allstateList: List<Common> = ArrayList()
	var alldistrictList: List<Common> = ArrayList()
	var allassetList: List<AssetLocationDetailsResultDto> = ArrayList()
	var assetLocationDetailsList: List<AssetAuditResultDto> = ArrayList()
	
	private var mProgressDialog: ProgressDialog? = null
	
	fun showProgressDialog(context: Context?) {
		try {
			hideProgressDialog()
			mProgressDialog = ProgressDialog(context, AlertDialog.THEME_HOLO_LIGHT)
			mProgressDialog!!.setMessage("Please Wait...")
			mProgressDialog!!.isIndeterminate = false
			mProgressDialog!!.setCancelable(false)
			mProgressDialog!!.setButton(
				DialogInterface.BUTTON_NEGATIVE,
				"Cancel"
			) { dialog, which ->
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
	
	private fun setPopupListAdapter(popupLstItems: ArrayList<String>) {
		selectedListItem = ""
		selectedListItem1 = null
		val ad = ArrayAdapter(requireActivity(), layout.textcenter, R.id.textItem, salutationList)
		requireActivity().findViewById<ListView>(R.id.popup_list).adapter = ad
		val bottomUp = AnimationUtils.loadAnimation(activity, anim.bottom_up)
		binding.hidePopup.startAnimation(bottomUp)
		binding.hidePopup.visibility = View.VISIBLE
	}
	
	private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
		selectedListItem = ""
		selectedListItem1 = null
		//ArrayAdapter<String> ad = new ArrayAdapter<String>(getActivity(), R.layout.textcenter, R.id.textItem, salutationList);
		val spinnerAdapter = SpinnerAdapter(activity, layout.textcenter, popupLstItems)
		requireActivity().findViewById<ListView>(R.id.popup_list).adapter = spinnerAdapter
		val bottomUp = AnimationUtils.loadAnimation(activity, anim.bottom_up)
		binding.hidePopup.startAnimation(bottomUp)
		binding.hidePopup.visibility = View.VISIBLE
	}
	
	private fun setPopupListAdapterUpdateAsset(popupLstItems: ArrayList<spinnerDto>) {
		selectedListItem = ""
		selectedListItem1 = null
		//ArrayAdapter<String> ad = new ArrayAdapter<String>(getActivity(), R.layout.textcenter, R.id.textItem, salutationList);
		val spinnerAdapter = SpinnerAdapter(activity, layout.textcenter, popupLstItems)
		popup_list_classic!!.adapter = spinnerAdapter
		val bottomUp = AnimationUtils.loadAnimation(activity, anim.bottom_up)
		hidePopup_classic!!.startAnimation(bottomUp)
		hidePopup_classic!!.visibility = View.VISIBLE
	}
	
	private fun setEnabled() {
		binding.txtProjectname.isEnabled = true
		binding.txtCategoty.isEnabled = true
		binding.txtSubCategoty.isEnabled = true
		binding.txtDistict.isEnabled = true
		binding.txtCity.isEnabled = true
		binding.txtPoliceStation.isEnabled = true
		binding.txtUniqueId.isEnabled = true
	}
	
	private fun setDisabled() {
		binding.txtPoliceStation.isEnabled = false
		binding.txtCategoty.isEnabled = false
		binding.txtSubCategoty.isEnabled = false
		//  txt_distict.setEnabled(false);
		binding.txtCity.isEnabled = false
		binding.txtPoliceStation.isEnabled = false
		binding.txtUniqueId.isEnabled = false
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
		binding.recycleviewsearch.layoutAnimation = controller
	}
	
	fun hideKeyboard() {
		val view = requireActivity().currentFocus
		if (view != null) {
			val imm =
				requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
			imm.hideSoftInputFromWindow(view.windowToken, 0)
		}
	}
	
	override fun onCategoryClicked(menuname: String?, PoRcFlag: String?) {}
	override fun onItemAction(obj: Any?) {
		var assetLocationDetailsResultDto = obj as AssetLocationDetailsResultDto?
		
		dialog = Dialog(requireActivity(), style.Theme_Dialog)
		dialogBinding = DialogUpdateAssetsBinding.inflate(layoutInflater)
		val isState1 = BooleanArray(1)
		val isDistrict1 = BooleanArray(1)
		val isCity1 = BooleanArray(1)
		val isPolicestation1 = BooleanArray(1)
		val isLocation1 = BooleanArray(1)
		val isAssetStatus = BooleanArray(1)
		dialog!!.setTitle("Title...")
		dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
		dialog!!.setContentView(dialogBinding.root)
		/*val cancel_classic = dialog.findViewById<View>(R.id.cancel_classic) as ImageView
		val confirm_classic = dialog.findViewById<View>(R.id.confirm_classic) as ImageView
		val popup_header = dialog.findViewById<View>(R.id.popup_header) as TextView
		popup_list_classic = dialog.findViewById<View>(R.id.popup_list_classic) as ListView
		val txt_police_station1 = dialog.findViewById<View>(R.id.txt_police_station1) as TextView
		val webview = dialog.findViewById<View>(R.id.webview) as WebView
		val layout_state1 = dialog.findViewById<View>(R.id.layout_state1) as LinearLayout
		val txt_state1 = dialog.findViewById<View>(R.id.txt_state1) as TextView
		val txt_district1 = dialog.findViewById<View>(R.id.txt_district1) as TextView
		val txt_City1 = dialog.findViewById<View>(R.id.txt_City1) as TextView
		val txt_location1 = dialog.findViewById<View>(R.id.txt_location1) as TextView
		val txt_AssetStatus = dialog.findViewById<View>(R.id.txt_AssetStatus) as TextView
		val edt_notes = dialog.findViewById<View>(R.id.edt_notes) as EditText*/
		val myHtmlString = """<html><body><table style="width:100%;font-size: 13px;"><tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Asset Tag</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.assettag}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Asset Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.assetname}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Serial No.</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.serialno}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Category </td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.category}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Sub Category</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.subcategory}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Product Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.productname}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Vender Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.vendorname}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Order No.</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.orderno}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Delivery Challan No(DC)</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.deliverychallanno}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Purchase Date</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.purchasedate}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Warranty Till date</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.warrantytilldate}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">End of Life(EOL)</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.eol}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Depreciation</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.depreciation}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Asset Status</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.assetstatus}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Common</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.state}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">District</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto?.district}</td>
  </tr>
  </table>
</body></html>"""
		dialogBinding.webview.loadData(myHtmlString, "text/html", null)
		val btnSubmit = dialog!!.findViewById<View>(R.id.btnSubmit) as Button
		val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as TextView
		hidePopup_classic = dialog!!.findViewById<View>(R.id.hidePopup_classic) as LinearLayout
		val selectedCity = assetLocationDetailsResultDto?.city
		val selecteddistrict =
			sharedPreferenceManager?.getStringValue(Constant.SELECTEDDISTRICT, "")
		
		if (assetLocationDetailsResultDto != null) {
			dialogBinding.txtState1.text = assetLocationDetailsResultDto.state
		}
		if (assetLocationDetailsResultDto != null) {
			dialogBinding.txtState1.hint = assetLocationDetailsResultDto.state + ""
		}
		if (assetLocationDetailsResultDto != null) {
			dialogBinding.txtDistrict1.text = assetLocationDetailsResultDto.district
		}
		if (assetLocationDetailsResultDto != null) {
			dialogBinding.txtDistrict1.hint = assetLocationDetailsResultDto.district + ""
		}
		if (assetLocationDetailsResultDto != null) {
			dialogBinding.txtCity1.text = assetLocationDetailsResultDto.city
		}
		if (assetLocationDetailsResultDto != null) {
			dialogBinding.txtCity1.hint = assetLocationDetailsResultDto.city
		}
		if (assetLocationDetailsResultDto != null) {
			dialogBinding.txtPoliceStation1.text = assetLocationDetailsResultDto.policestation
		}
		if (assetLocationDetailsResultDto != null) {
			dialogBinding.txtPoliceStation1.hint = assetLocationDetailsResultDto.policestation
		}
		if (assetLocationDetailsResultDto != null) {
			dialogBinding.txtLocation1.text = assetLocationDetailsResultDto.location
		}
		if (assetLocationDetailsResultDto != null) {
			dialogBinding.txtLocation1.hint = assetLocationDetailsResultDto.entityId.toString() + ""
		}
		if (assetLocationDetailsResultDto != null) {
			dialogBinding.txtAssetStatus.text = assetLocationDetailsResultDto.assetstatus
		}
		///get selected district
		val selectedDistrict =
			sharedPreferenceManager?.getStringValue(Constant.SELECTEDDISTRICT, "")
		val selected_district =
			sharedPreferenceManager?.getStringValue(Constant.SELECTEDDISTRICT, "")
		if (!selected_district.equals("", ignoreCase = true)) {
			dialogBinding.layoutState1.visibility = View.GONE
			//layout_district1.setVisibility(View.GONE);
		} else {
			dialogBinding.layoutState1.visibility = View.VISIBLE
			//layout_district1.setVisibility(View.VISIBLE);
			val jsonObject1 = JSONObject()
			try {
				if (assetLocationDetailsResultDto != null) {
					jsonObject1.put("body", assetLocationDetailsResultDto.state)
				}
				//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject1, onFragmentCommunicator, fragmentManager)
				if (assetLocationDetailsResultDto != null) {
					assetManagementViewModel.callDistrictApi(assetLocationDetailsResultDto.state)
				}
			} catch (e: JSONException) {
				e.printStackTrace()
			}
		}
		
		val jsonObject1 = JSONObject()
		try {
			if (assetLocationDetailsResultDto != null) {
				jsonObject1.put("body", assetLocationDetailsResultDto.state)
			}
			//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject1, onFragmentCommunicator, fragmentManager)
			if (assetLocationDetailsResultDto != null) {
				assetManagementViewModel.callDistrictApi(assetLocationDetailsResultDto.state)
			}
			if (assetLocationDetailsResultDto != null) {
				jsonObject1.put("body", assetLocationDetailsResultDto.district)
			}
			//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT, "", jsonObject1, onFragmentCommunicator, fragmentManager)
			if (assetLocationDetailsResultDto != null) {
				assetManagementViewModel.callActiveCityApi(assetLocationDetailsResultDto.district)
			}
			if (assetLocationDetailsResultDto != null) {
				jsonObject1.put("body", assetLocationDetailsResultDto.city)
			}
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_POLICESTATION_FROM_CITY, "", jsonObject1, onFragmentCommunicator, fragmentManager)
			if (assetLocationDetailsResultDto != null) {
				assetManagementViewModel.callPoliceStationFromCityApi(assetLocationDetailsResultDto.city)
			}
			if (assetLocationDetailsResultDto != null) {
				jsonObject1.put("body", assetLocationDetailsResultDto.policestation)
			}
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_LOCATION_FROM_POLICESTATION, "", jsonObject1, onFragmentCommunicator, fragmentManager)
			if (assetLocationDetailsResultDto != null) {
				assetManagementViewModel.callLocationFromPoliceStationApi(
					assetLocationDetailsResultDto.policestation
				)
			}
		} catch (e: JSONException) {
			e.printStackTrace()
		}
		
		dialogBinding.txtState1.setOnClickListener {
			isState1[0] = true
			isDistrict1[0] = false
			isCity1[0] = false
			isPolicestation1[0] = false
			isLocation1[0] = false
			isAssetStatus[0] = false
			requireActivity().findViewById<TextView>(R.id.popup_header).text =
				Constant.hint_Search_by_project
			requireActivity().findViewById<TextView>(R.id.popup_header).text = "Select Common"
			//salutationList = new ArrayList<String>();
			spinnerList = ArrayList()
			try {
				if (selectedDistrict.equals("", ignoreCase = true)) {
					// final List<AssetLocationResultDto> cityResultDtos = DatabaseHelper.getInstance(context).getCity(selectedDistrict.split("@@")[1]+"");//assetLocationDto.getSearchResults();
					try {
						if (allstateList.size > 0) {
							val dto1 = spinnerDto()
							/*dto1.setShowText(Constant.hint_Search_by_select_policeStation);
									 dto1.setPassText("");*/spinnerList.add(dto1)
							for (i in allstateList.indices) {
								val dto = spinnerDto()
								dto.showText = allstateList[i].selectionvalue
								dto.passText = allstateList[i].selectionid
								spinnerList.add(dto)
							}
							setPopupListAdapterUpdateAsset(spinnerList)
							// setDisabled();
						}
					} catch (e: Exception) {
					}
				}
			} catch (e: Exception) {
			}
		}
		dialogBinding.txtDistrict1.setOnClickListener { v ->
			val selecteddistrict =
				sharedPreferenceManager?.getStringValue(Constant.SELECTEDDISTRICT, "")
			isState1[0] = false
			isDistrict1[0] = true
			isCity1[0] = false
			isPolicestation1[0] = false
			isLocation1[0] = false
			isAssetStatus[0] = false
			requireActivity().findViewById<TextView>(R.id.popup_header).text = "Select District"
			//salutationList = new ArrayList<String>();
			spinnerList = ArrayList()
			if (!selecteddistrict.equals("", ignoreCase = true)) {
				val districtList = sharedPreferenceManager?.districtList
				try {
					if (districtList != null) {
						if (districtList.size > 0) {
							val dto1 = spinnerDto()
							dto1.showText = Constant.hint_Search_by_district
							dto1.passText = ""
							spinnerList.add(dto1)
							// List<ProjectnameChildDto> searchResults = projectnameParentDto.getSearchResults();
							for (i in districtList.indices) {
								val dto = spinnerDto()
								dto.showText = districtList[i]!!.id.geographyname
								dto.passText = districtList[i]!!.id.geographyname
								spinnerList.add(dto)
							}
							setPopupListAdapterUpdateAsset(spinnerList)
						}
					}
				} catch (e: Exception) {
				}
			} else {
				if (dialogBinding.txtState1.text != Constant.hint_Search_by_state) {
					try {
						if (alldistrictList.size > 0) {
							val dto1 = spinnerDto()
							dto1.showText = Constant.hint_Search_by_district
							dto1.passText = ""
							spinnerList.add(dto1)
							//List<ProjectnameChildDto> searchResults = projectnameParentDto.getSearchResults();
							for (i in alldistrictList.indices) {
								val dto = spinnerDto()
								dto.showText = alldistrictList[i].selectionvalue
								dto.passText = alldistrictList[i].selectionid
								spinnerList.add(dto)
							}
							setPopupListAdapterUpdateAsset(spinnerList)
						}
					} catch (e: Exception) {
					}
				} else {
					val snackbar1 = Snackbar.make(v, "Select Common First!", Snackbar.LENGTH_SHORT)
					snackbar1.show()
				}
			}
		}
		dialogBinding.txtCity1.setOnClickListener {
			isState1[0] = false
			isDistrict1[0] = false
			isCity1[0] = true
			isPolicestation1[0] = false
			isLocation1[0] = false
			isAssetStatus[0] = false
			requireActivity().findViewById<TextView>(R.id.popup_header).text =
				Constant.hint_Search_by_project
			requireActivity().findViewById<TextView>(R.id.popup_header).text = "Select City"
			//salutationList = new ArrayList<String>();
			spinnerList = ArrayList()
			val selecteddistrict =
				sharedPreferenceManager?.getStringValue(Constant.SELECTEDDISTRICT, "")
			try {
				// if (!selecteddistrict.equalsIgnoreCase("")) {
				// final List<AssetLocationResultDto> cityResultDtos = DatabaseHelper.getInstance(context).getCity(selectedDistrict.split("@@")[1]+"");//assetLocationDto.getSearchResults();
				try {
					if (activeCityList.size > 0) {
						val dto1 = spinnerDto()
						dto1.showText = Constant.hint_Search_by_City
						dto1.passText = ""
						spinnerList.add(dto1)
						for (i in activeCityList.indices) {
							val dto = spinnerDto()
							dto.showText = activeCityList[i].selectionvalue
							dto.passText = activeCityList[i].selectionid
							spinnerList.add(dto)
						}
						setPopupListAdapterUpdateAsset(spinnerList)
						// setDisabled();
					}
				} catch (e: Exception) {
				}
				
				//  }
			} catch (e: Exception) {
			}
		}
		//police station click
		binding.txtPoliceStation.setOnClickListener {
			isState1[0] = false
			isDistrict1[0] = false
			isCity1[0] = false
			isPolicestation1[0] = true
			isLocation1[0] = false
			isAssetStatus[0] = false
			requireActivity().findViewById<TextView>(R.id.popup_header).text =
				"Select Police Staion"
			//salutationList = new ArrayList<String>();
			spinnerList = ArrayList()
			try {
				//  if (!selectedDistrict.equalsIgnoreCase("")) {
				// final List<AssetLocationResultDto> policestationResults = DatabaseHelper.getInstance(context).getPoliceStation(txt_City1.getHint()+"",selectedDistrict.split("@@")[1]+"");//assetLocationDto.getSearchResults();
				try {
					if (activepolocestationList.size > 0) {
						val dto1 = spinnerDto()
						dto1.showText = Constant.hint_Search_by_select_policeStation
						dto1.passText = ""
						spinnerList.add(dto1)
						for (i in activepolocestationList.indices) {
							val dto = spinnerDto()
							dto.showText = activepolocestationList[i].selectionvalue
							dto.passText = activepolocestationList[i].selectionid
							spinnerList.add(dto)
						}
						setPopupListAdapterUpdateAsset(spinnerList)
						// setDisabled();
					}
				} catch (e: Exception) {
				}
				
				// }
			} catch (e: Exception) {
			}
		}
		//police station click
		dialogBinding.txtLocation1.setOnClickListener {
			isState1[0] = false
			isDistrict1[0] = false
			isCity1[0] = false
			isPolicestation1[0] = false
			isLocation1[0] = true
			isAssetStatus[0] = false
			requireActivity().findViewById<TextView>(R.id.popup_header).text = "Select Location"
			//salutationList = new ArrayList<String>();
			spinnerList = ArrayList()
			try {
				// if (!selectedDistrict.equalsIgnoreCase("")) {
				try {
					if (activelocationList.size > 0) {
						val dto1 = spinnerDto()
						dto1.showText = Constant.hint_Search_by_select_location
						dto1.passText = ""
						spinnerList.add(dto1)
						for (i in activelocationList.indices) {
							val dto = spinnerDto()
							dto.showText = activelocationList[i].selectionvalue
							dto.passText = activelocationList[i].selectionid
							spinnerList.add(dto)
						}
						setPopupListAdapterUpdateAsset(spinnerList)
						// setDisabled();
					}
				} catch (e: Exception) {
				}
				//  }
			} catch (e: Exception) {
			}
		}
		//txt_AssetStatus click
		dialogBinding.txtAssetStatus.setOnClickListener {
			isState1[0] = false
			isDistrict1[0] = false
			isCity1[0] = false
			isPolicestation1[0] = false
			isLocation1[0] = false
			isAssetStatus[0] = true
			requireActivity().findViewById<TextView>(R.id.popup_header).text = "Select Asset Status"
			//salutationList = new ArrayList<String>();
			spinnerList = ArrayList()
			val assetStatusList = arrayOf(
				"Under Repair", "Ready For Use", "Defective", "Scrapped", "Reserved/Spare",
				"OK", "Damaged", "Stolen", "WareHouse"
			)
			try {
				//if(!selectedDistrict.equalsIgnoreCase("")){
				//List<AssetLocationResultDto> LocationResults = DatabaseHelper.getInstance(context).getAssetLocation(txt_police_station1.getHint()+"",txt_City1.getHint()+"",selectedDistrict.split("@@")[1]+"");//assetLocationDto.getSearchResults();
				if (assetStatusList.size > 0) {
					val dto1 = spinnerDto()
					dto1.showText = Constant.hint_Asset_Status
					dto1.passText = ""
					spinnerList.add(dto1)
					for (i in assetStatusList.indices) {
						val dto = spinnerDto()
						dto.showText = assetStatusList[i]
						dto.passText = assetStatusList[i]
						spinnerList.add(dto)
					}
					setPopupListAdapterUpdateAsset(spinnerList)
					// setDisabled();
				}
				//}
			} catch (e: Exception) {
			}
		}
		//clikc event
		popup_list_classic?.onItemClickListener =
			OnItemClickListener { parent, view, position, id -> // if (isCity1 || isPolicestation1 || isLocation1) {
				selectedListItem1 = spinnerList[position]
				if (selectedListItem1 != null) {
					if (isState1[0]) {
						val jsonObject1 = JSONObject()
						try {
							dialogBinding.txtState1.text = selectedListItem1!!.showText.toString()
							dialogBinding.txtState1.hint = selectedListItem1!!.passText
							dialogBinding.txtDistrict1.text = Constant.hint_Search_by_district
							dialogBinding.txtDistrict1.hint = "null"
							
							jsonObject1.put("body", selectedListItem1!!.passText)
							//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject1, onFragmentCommunicator, fragmentManager)
							assetManagementViewModel.callDistrictApi(selectedListItem1!!.passText)
						} catch (e: JSONException) {
							e.printStackTrace()
						}
					} else if (isDistrict1[0]) {
						val selecteddistrict =
							sharedPreferenceManager?.getStringValue(Constant.SELECTEDDISTRICT, "")
						if (!selecteddistrict.equals("", ignoreCase = true)) {
							if (position != 0) {
								//   sharedPreferenceManager.setStringValue(Constant.SELECTEDDISTRICT, selectedListItem1.getShowText().toString() + "@@" + selectedListItem1.getPassText());
							}
						}
						dialogBinding.txtDistrict1.text = selectedListItem1!!.showText.toString()
						dialogBinding.txtDistrict1.hint = selectedListItem1!!.passText
						dialogBinding.txtCity1.text = Constant.hint_Search_by_select_city
						dialogBinding.txtCity1.hint = "null"
						/* txt_police_station1.setText(Constant.hint_Search_by_select_policeStation);
							txt_police_station1.setHint("null");
							txt_location1.setText(Constant.hint_Search_by_select_location);
							txt_location1.setHint("null");*/
						val jsonObject2 = JSONObject()
						try {
							jsonObject2.put("body", selectedListItem1!!.showText)
//                        RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT, "", jsonObject2, onFragmentCommunicator, fragmentManager)
							assetManagementViewModel.callActiveCityApi(selectedListItem1!!.showText)
						} catch (e: JSONException) {
							e.printStackTrace()
						}
					} else if (isCity1[0]) {
						dialogBinding.txtCity1.text = selectedListItem1!!.showText.toString()
						dialogBinding.txtCity1.hint = selectedListItem1!!.passText
						val jsonObject2 = JSONObject()
						try {
							jsonObject2.put("body", selectedListItem1!!.showText)
//                        RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_POLICESTATION_FROM_CITY, "", jsonObject2, onFragmentCommunicator, fragmentManager)
							assetManagementViewModel.callPoliceStationFromCityApi(selectedListItem1!!.showText)
						} catch (e: JSONException) {
							e.printStackTrace()
						}
					} else if (isPolicestation1[0]) {
						dialogBinding.txtPoliceStation1.text =
							selectedListItem1!!.showText.toString()
						dialogBinding.txtPoliceStation1.hint = selectedListItem1!!.passText
						val jsonObject2 = JSONObject()
						try {
							jsonObject2.put("body", selectedListItem1!!.showText)
//                        RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_LOCATION_FROM_POLICESTATION, "", jsonObject2, onFragmentCommunicator, fragmentManager)
							assetManagementViewModel.callLocationFromPoliceStationApi(
								selectedListItem1!!.showText
							)
						} catch (e: JSONException) {
							e.printStackTrace()
						}
					} else if (isLocation1[0]) {
						dialogBinding.txtLocation1.text = selectedListItem1!!.showText.toString()
						dialogBinding.txtLocation1.hint = selectedListItem1!!.passText
					} else if (isAssetStatus[0]) {
						dialogBinding.txtAssetStatus.text = selectedListItem1!!.showText.toString()
						dialogBinding.txtAssetStatus.hint = selectedListItem1!!.passText
					}
				}
				hidePopup_classic!!.startAnimation(bottomDown)
				hidePopup_classic!!.visibility = View.INVISIBLE
			}
		requireActivity().findViewById<ImageView>(R.id.cancel_classic).setOnClickListener {
			selectedListItem1 = null
			hidePopup_classic!!.startAnimation(bottomDown)
			hidePopup_classic!!.visibility = View.INVISIBLE
		}
		
		btnSubmit.setOnClickListener(View.OnClickListener {
			if (dialogBinding.txtAssetStatus.text.toString()
					.equals(Constant.hint_Asset_Status, ignoreCase = true)
			) {
				Toast.makeText(activity, "Select Asset Status!", Toast.LENGTH_SHORT).show()
				return@OnClickListener
			}
			if (dialogBinding.txtCity1.text.toString()
					.equals(Constant.hint_Search_by_City, ignoreCase = true)
			) {
				Toast.makeText(activity, "Select City!", Toast.LENGTH_SHORT).show()
				return@OnClickListener
			}
			if (dialogBinding.txtPoliceStation1.text.toString()
					.equals(Constant.hint_Search_by_select_policeStation, ignoreCase = true)
			) {
				Toast.makeText(activity, "Select Police Station!", Toast.LENGTH_SHORT).show()
				return@OnClickListener
			}
			if (dialogBinding.txtLocation1.text.toString()
					.equals(Constant.hint_Search_by_select_location, ignoreCase = true)
			) {
				Toast.makeText(activity, "Select Location!", Toast.LENGTH_SHORT).show()
				return@OnClickListener
			}
			// assetLocationDetailsResultDto.setCity(txt_City1.getHint()+"");
			if (assetLocationDetailsResultDto != null) {
				assetLocationDetailsResultDto.city = dialogBinding.txtCity1.text.toString()
			}
			//assetLocationDetailsResultDto.setPolicestation(txt_police_station1.getHint()+"");
			if (assetLocationDetailsResultDto != null) {
				assetLocationDetailsResultDto.policestation =
					dialogBinding.txtPoliceStation1.text.toString()
			}
			
			// assetLocationDetailsResultDto.setLocation(txt_location1.getHint()+"");
			if (assetLocationDetailsResultDto != null) {
				assetLocationDetailsResultDto.location = dialogBinding.txtLocation1.text.toString()
			}
			if (assetLocationDetailsResultDto != null) {
				assetLocationDetailsResultDto.notes = dialogBinding.edtNotes.text.toString() + ""
			}
			if (assetLocationDetailsResultDto != null) {
				assetLocationDetailsResultDto.assetstatus =
					dialogBinding.txtAssetStatus.text.toString()
			}
			val jsonObject = ApiHandler.updatetAssetLocationData(assetLocationDetailsResultDto!!)
			//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.PUT, activity, ApiRequestReferralCode.UPDATEASSETDATA, "", jsonObject, onFragmentCommunicator, fragmentManager)
			
			val obj = Gson().fromJson(jsonObject.toString(), AssetUpdateRequest::class.java)
			assetManagementViewModel.callUpdateAssetApi(obj)
		})
		txtCross.setOnClickListener { dialog!!.dismiss() }
		dialog!!.show()
	}
	
	override fun onCategoryClicked(o: Any?) {
		val assetLocationDetailsResultDto = o as AssetLocationDetailsResultDto?
		dialogAssetView(assetLocationDetailsResultDto)
	}
	
	private fun dialogAssetView(assetLocationDetailsResultDto: AssetLocationDetailsResultDto?) {
		// custom dialog
		val dialog = Dialog(requireActivity(), style.Theme_Dialog)
		
		// dialog.setTitle("Title...");
		dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
		val inflater =
			requireContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
		val v = inflater.inflate(layout.asset_view_mngmt, null)
		dialog.setContentView(v)
		
		// set the custom dialog components - text, image and button
		val txtCross = dialog.findViewById<View>(R.id.txtCross) as TextView
		//assetViewByIDDto
		//final EditText edt_remarks = (EditText) dialog.findViewById(R.id.edt_remarks);
		val btnaudit = dialog.findViewById<View>(R.id.btnaudit) as Button
		val webView = dialog.findViewById<View>(R.id.webview) as WebView
		// List <AssetViewByIDResultDto> assetViewByIDResultDtos =assetViewByIDDto.getSearchResults();
		if (assetLocationDetailsResultDto != null) {
			// for(int i=0;i<assetViewByIDResultDtos.size();i++) {
			val myHtmlString = """<html><body><table style="width:100%;font-size: 13px;"><tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Asset Tag</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.assettag}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Asset Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.assetname}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Serial No.</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.serialno}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Category </td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.category}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Sub Category</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.subcategory}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Product Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.productname}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Project Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.projectname}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Vender Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.vendorname}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Order No.</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.orderno}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Delivery Challan No(DC)</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.deliverychallanno}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Purchase Date</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${
				longToString(
					assetLocationDetailsResultDto.purchasedate
				)
			}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Warranty Till date</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${
				longToString(
					assetLocationDetailsResultDto.warrantytilldate
				)
			}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">End of Life(EOL)</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.eol}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Depreciation</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.depreciation}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Asset Status</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.assetstatus}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Common</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.state}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">District</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.district}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">City</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.city}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Police Station</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.policestation}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Location</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetLocationDetailsResultDto.location}</td>
  </tr>
  </table>
</body></html>"""
			webView.loadData(myHtmlString, "text/html", null)
			btnaudit.setOnClickListener {
				val jsonObject1 = JSONObject()
//                try {
				jsonObject1.put("body", assetLocationDetailsResultDto.entityId)
//                    RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETASSETAUDITBYID, "", jsonObject1, onFragmentCommunicator, fragmentManager)
				assetManagementViewModel.callAuditTrailApi(assetLocationDetailsResultDto.entityId.toString())
//                } catch (e: JSONException) {
//                    e.printStackTrace()
//                }
			}
		}
		txtCross.setOnClickListener { dialog.dismiss() }
		dialog.show()
	}
	
	interface OnFragmentInteractionListener {
		fun onFragmentInteraction(uri: Uri?)
	}
	
	companion object {
		private const val ARG_PARAM1 = "param1"
		private const val ARG_PARAM2 = "param2"
		
		fun newInstance(param1: String?, param2: String?): AssetManagementFragment {
			val fragment = AssetManagementFragment()
			val args = Bundle()
			args.putString(ARG_PARAM1, param1)
			args.putString(ARG_PARAM2, param2)
			fragment.arguments = args
			return fragment
		}
		
		fun dialogWorkFlowHistoryList(
			context: Context,
			historyResultDtos: List<AssetAuditResultDto>,
		) {
			// custom dialog
			val dialog = Dialog(context, style.Theme_Dialog)
			
			// dialog.setTitle("Title...");
			dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
			val inflater =
				context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
			val v = inflater.inflate(layout.dialog_asset_auditby_id, null)
			dialog.setContentView(v)
			val recycleviewsearch = dialog.findViewById<View>(id.recycleviewsearch) as RecyclerView
			val txttitle = dialog.findViewById<View>(id.txttitle) as TextView
			val txtCross = dialog.findViewById<View>(id.txtCross) as TextView
			if (historyResultDtos.size > 0) {
				val listAdapter = AssetAuditListAdapter(historyResultDtos)
				@SuppressLint("WrongConstant") val manager =
					LinearLayoutManager(context, LinearLayout.VERTICAL, false)
				recycleviewsearch.layoutManager = manager
				recycleviewsearch.adapter = listAdapter
			} else {
				recycleviewsearch.visibility = View.GONE
				txttitle.text = "No Records Found!"
			}
			txtCross.setOnClickListener { dialog.dismiss() }
			dialog.show()
		}
	}
}