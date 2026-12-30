package com.aurionpro.gsg_ipms.ui.reports.city_wise_report.ui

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
import android.view.Window
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.webkit.WebView
import android.widget.AbsListView
import android.widget.AdapterView.OnItemClickListener
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.AssetByLocationAdapter
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentCityWiseAssetsBinding
import com.aurionpro.gsg_ipms.excel_export.WriteExcel
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.FragmentRefreshListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.assets.AssetLocationDetailsDto
import com.aurionpro.gsg_ipms.model.assets.AssetLocationDetailsResultDto
import com.aurionpro.gsg_ipms.model.assets.AssetViewByIDDto
import com.aurionpro.gsg_ipms.model.assets.AssetViewByIDResultDto
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.model.report.LocationByCityDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.pdf_task.ReportPDF
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.CityWiseReportRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.CityWiseReportRepository
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.CityWiseReportViewModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.CityWiseReportViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.aurionpro.gsg_ipms.utility.Validate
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

class CityWiseReportFragment : BaseFragment(), View.OnClickListener, CategoryItemClickListener {
	private var mParam1: String? = null
	private var mParam2: String? = null
	var salutationList = ArrayList<String>()
	var spinnerList: ArrayList<spinnerDto>? = null
	private var isCityName = false
	private var isUniqueId = false
	private var sharedPreferenceManager: SharedPreferenceManager? = null
	private var mAdapter: AssetByLocationAdapter? = null
	private var postatusCountResultDtoList: MutableList<AssetLocationDetailsResultDto>? = null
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
	private var mListener: OnFragmentInteractionListener? = null
	private lateinit var cityWiseReportViewModel: CityWiseReportViewModel
	private lateinit var binding: FragmentCityWiseAssetsBinding
	
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		if (arguments != null) {
			mParam1 = requireArguments().getString(ARG_PARAM1)
			mParam2 = requireArguments().getString(ARG_PARAM2)
		}
	}
	
	override fun onCreateView(
		inflater: LayoutInflater, container: ViewGroup?,
		savedInstanceState: Bundle?,
	): View {
		binding = FragmentCityWiseAssetsBinding.inflate(layoutInflater, container, false)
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
		
		binding.txtCityName.setOnClickListener(this)
		binding.txtUniqueId.setOnClickListener(this)
		binding.txtexport.setOnClickListener(this)
		binding.txtexportpdf.setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.cancel).setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.confirm).setOnClickListener(this)
		initLayout()
		
		manager = LinearLayoutManager(activity, LinearLayout.VERTICAL, false)
		binding.recycleviewsearch.layoutManager = manager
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
		(activity as MainActivity?)!!.fragmentRefreshListener = object : FragmentRefreshListener {
			override fun onRefresh() {
				
				// Refresh Your Fragment
				val getDistrict =
					sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")
				if (getDistrict != null && !getDistrict.equals("", ignoreCase = true)) {
					val jsonObject2 = JSONObject()
					try {
						// List<DistrictParentDto> districtList = sharedPreferenceManager.getDistrictList();
						jsonObject2.put("body", getDistrict.split("@@").toTypedArray()[0])
						//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT, "", jsonObject2, onFragmentCommunicator, fragmentManager)
						cityWiseReportViewModel.callActiveCityApi(
							getDistrict.split("@@").toTypedArray()[0]
						)
						binding.txtCityName.text = Constant.hint_Search_by_select_city
						binding.txtCityName.hint = ""
					} catch (e: JSONException) {
						e.printStackTrace()
					}
				}
			}
		}
		requireActivity().findViewById<ListView>(R.id.popup_list).onItemClickListener =
			OnItemClickListener { parent, view, position, id ->
				if (isCityName || isUniqueId) {
					selectedListItem1 = spinnerList!![position]
				} else {
					selectedListItem = salutationList[position]
				}
				setEnabled()
				if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
					if (isCityName) {
						binding.txtCityName.text = selectedListItem1!!.showText.toString()
						binding.txtCityName.hint = selectedListItem1!!.passText
						if (position != 0) {
							val jsonObject = JSONObject()
							try {
								jsonObject.put("body", selectedListItem1!!.passText)
								//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETLOCATIONBYCITY, "", jsonObject, onFragmentCommunicator, fragmentManager)
								cityWiseReportViewModel.callLocationByCityApi(selectedListItem1!!.passText)
							} catch (e: JSONException) {
								e.printStackTrace()
							}
						}
					} else if (isUniqueId) {
						binding.txtUniqueId.text = selectedListItem1!!.showText.toString()
						binding.txtUniqueId.hint = selectedListItem1!!.passText
						postatusCountResultDtoList = null
						postatusCountResultDtoList = ArrayList()
						PageNo = 1
						Total_page = 1
						list
						if (position != 0) {
							val jsonObject = JSONObject()
							try {
								jsonObject.put("locationid", selectedListItem1!!.passText)
								jsonObject.put("pageNumber", PageNo)
								jsonObject.put("pageSize", Constant.PAGE_SIZE)
								// jsonObject.put("location",selectedListItem1.getPassText());
//                            RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETASSETBYLOCALTION, jsonObject, onFragmentCommunicator, fragmentManager)
								val obj = Gson().fromJson(
									jsonObject.toString(),
									CityWiseReportRequest::class.java
								)
								cityWiseReportViewModel.callAssetByLocationApi(
									PageNo,
									Constant.PAGE_SIZE,
									obj
								)
								
							} catch (e: JSONException) {
								e.printStackTrace()
							}
						}
					}
				}
				binding.hidePopup.startAnimation(bottomDown)
				binding.hidePopup.visibility = View.INVISIBLE
			}
		
		val cityWiseReportRepository = CityWiseReportRepository(requireActivity())
		val cityWiseReportViewModelProviderFactory =
			CityWiseReportViewModelProviderFactory(requireActivity(), cityWiseReportRepository)
		cityWiseReportViewModel =
			ViewModelProvider(this, cityWiseReportViewModelProviderFactory).get(
				CityWiseReportViewModel::class.java
			)
		
		requiredApiResponse()
		
		cityWiseReportViewModel.getCommon().observe(viewLifecycleOwner) { response ->
			when (response) {
				is Resource1.Success -> {
					if (response.data?.api == ApiRequestReferralCode.GETASSETBYLOCALTION) {
						val list = response.data?.assetLocationDetails
						if (list != null) {
							
							binding.layoutSizeCount.visibility = View.VISIBLE
							binding.layoutNodataFound.visibility = View.GONE
							try {
								
								assetLocationDetailsDto = list
								searchCount = assetLocationDetailsDto.totalElements
								Total_page = searchCount / Constant.PAGE_SIZE + 1
								binding.txtsearchresultSize.text =
									Constant.total_count + searchCount
								assetByLocationList = list.content
								
							} catch (e: Exception) {
								e.printStackTrace()
								searchCount = 0
							}
							
							if (assetByLocationList.size > 0) {
								postatusCountResultDtoList!!.addAll(assetByLocationList)
								mAdapter!!.notifyDataSetChanged()
								binding.txtexport.visibility = View.VISIBLE
								binding.txtexportpdf.visibility = View.VISIBLE
							} else {
								binding.layoutFilters.visibility = View.VISIBLE
								binding.layoutSizeCount.visibility = View.GONE
								binding.recycleviewsearch.isEnabled = false
								binding.layoutNodataFound.visibility = View.VISIBLE
							}
							
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETASSETBYID) {
						val list = response.data?.locationById
						if (list != null) {
							assetList.clear()
							assetList.add(list)
							dialogAssetView()
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT) {
						val list = response.data?.list
						if (list != null && list.size > 0) {
							allcityResultDtoList = list
						} else {
							allcityResultDtoList = ArrayList()
							Snackbar.make(requireView(), "No cities found!", Snackbar.LENGTH_LONG)
								.setAction("Action", null).show()
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETALLCITYLIST) {
						val list = response.data?.list
						if (list != null) {
							allcityResultDtoList = list
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETLOCATIONBYCITY) {
						val list = response.data?.list
						if (list != null) {
							try {
								
								locationByCityDtoList = list
							binding.txtUniqueId!!.text = Constant.hint_Search_by_select_location
							binding.layoutSizeCount!!.visibility = View.GONE
								if (locationByCityDtoList.size <= 0) {
									Toast.makeText(context, "No data Found!", Toast.LENGTH_SHORT)
										.show()
								}
								
							} catch (e: NumberFormatException) {
							} catch (e: JsonIOException) {
								hideOverlay(fragmentManager)
							}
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
	
	private fun fetchdeta() {
		Handler().postDelayed({
			val jsonObject = JSONObject()
			try {
				jsonObject.put("locationid", selectedListItem1!!.passText)
				jsonObject.put("pageNumber", PageNo)
				jsonObject.put("pageSize", Constant.PAGE_SIZE)
				// jsonObject.put("location",selectedListItem1.getPassText());
//                RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETASSETBYLOCALTION, jsonObject, onFragmentCommunicator, fragmentManager)
				
				val obj = Gson().fromJson(jsonObject.toString(), CityWiseReportRequest::class.java)
				cityWiseReportViewModel.callAssetByLocationApi(PageNo, Constant.PAGE_SIZE, obj)
				
			} catch (e: JSONException) {
				e.printStackTrace()
			}
			//
			mAdapter!!.notifyDataSetChanged()
//            progress!!.visibility = View.GONE
		}, 500)
	}
	
	private val list: Unit
		private get() {
			postatusCountResultDtoList = ArrayList()
			mAdapter = AssetByLocationAdapter(requireActivity(), postatusCountResultDtoList!!, this)
			binding.recycleviewsearch!!.adapter = mAdapter
			mAdapter!!.notifyDataSetChanged()
		}// jsonObject.put("body", selecteddistrict.split("@@")[0]);
	
	private fun requiredApiResponse() {
		val jsonObject = JSONObject()
		try {
			val selecteddistrict =
				sharedPreferenceManager!!.getStringValue(Constant.SELECTEDDISTRICT, "")
			if (selecteddistrict != null && !selecteddistrict.equals("", ignoreCase = true)) {
				jsonObject.put("body", selecteddistrict.split("@@").toTypedArray()[0])
//                    RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETACTIVE_CITY_FROM_DISTRICT, "", jsonObject, onFragmentCommunicator, fragmentManager)
				cityWiseReportViewModel.callActiveCityApi(
					selecteddistrict.split("@@").toTypedArray()[0]
				)
			} else {
				cityWiseReportViewModel.callAllCityApi()
//                    RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLCITYLIST, "", jsonObject, onFragmentCommunicator, fragmentManager)
			}
		} catch (e: JSONException) {
			e.printStackTrace()
		}
	}
	
	override fun onDetach() {
		super.onDetach()
		mListener = null
	}
	
	override fun onClick(view: View) {
		when (view.id) {
			R.id.txt_city_name -> {
				setDisabled()
				// isworkFlow = false;
				isCityName = true
				isUniqueId = false
				// isDept = false;
			requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "City Name"
				//salutationList = new ArrayList<String>();
				spinnerList = ArrayList()
				try {
					if (allcityResultDtoList.size > 0) {
						
						//List<ProjectnameChildDto> searchResults = projectnameParentDto.getSearchResults();
						val dto1 = spinnerDto()
						dto1.showText = "City Name"
						dto1.passText = ""
						spinnerList!!.add(dto1)
						var i = 0
						while (i < allcityResultDtoList.size) {
							val dto = spinnerDto()
							dto.showText = allcityResultDtoList[i].selectionvalue
							dto.passText = allcityResultDtoList[i].selectionid
							
							/* spinnerDto dto = new spinnerDto();
							dto.setShowText(projectnameList.get(i).getAccountName() + "(" + searchResults.get(i).getProjectPin() + ")");
							dto.setPassText(searchResults.get(i).getId());*/spinnerList!!.add(dto)
							i++
						}
						setPopupListAdapterProject(spinnerList!!)
					}
				} catch (e: Exception) {
				}
			}
			
			R.id.txt_unique_id -> if (binding.txtCityName!!.text != Constant.hint_Search_by_select_city) {
				setDisabled()
				isCityName = false
				isUniqueId = true
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.hint_Search_by_project
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Location"
				spinnerList = ArrayList()
				try {
					if (locationByCityDtoList.size > 0) {
						// List<LocationByCityResultDto> searchResults = locationByCityDto.getSearchResults();
						val dto1 = spinnerDto()
						dto1.showText = Constant.hint_Search_by_select_location
						dto1.passText = ""
						spinnerList!!.add(dto1)
						var i = 0
						while (i < locationByCityDtoList.size) {
							val dto = spinnerDto()
							dto.showText = locationByCityDtoList[i].selectionvalue
							dto.passText = locationByCityDtoList[i].selectionid
							spinnerList!!.add(dto)
							i++
						}
						setPopupListAdapterProject(spinnerList!!)
					} else {
						val snackbar1 =
							Snackbar.make(view, "No City Data Found!", Snackbar.LENGTH_SHORT)
						snackbar1.show()
						//  Toast.makeText(context, "Location not found for selected city!", Toast.LENGTH_SHORT).show();
					}
				} catch (e: Exception) {
				}
			} else {
				val snackbar1 = Snackbar.make(view, "Select City First!", Snackbar.LENGTH_SHORT)
				snackbar1.show()
			}
			
			R.id.cancel -> {
				setEnabled()
				selectedListItem = ""
				selectedListItem1 = null
				binding.hidePopup!!.startAnimation(bottomDown)
				binding.hidePopup!!.visibility = View.INVISIBLE
			}
			
			R.id.txtexportpdf -> Utility.dialogcomon(
				context,
				"Alert",
				getString(R.string.pdfmsg),
				false,
				"",
				object : AlertEventInterface {
					override fun yesListner() {
						GeneratePdf11()
					}
					
					override fun nesListner() {}
				})
			
			R.id.txtexport -> Utility.dialogcomon(
				context,
				"Alert",
				getString(R.string.excelmsg),
				false,
				"",
				object : AlertEventInterface {
					override fun yesListner() {
						if (postatusCountResultDtoList!!.size > 0) {
							val filename = "city_wise_asset_report.xls"
							val headerArray = arrayOf("Asset Name", "Category", "Sub-category")
							val header_size = 3
							val contents = Array(postatusCountResultDtoList!!.size) {
								arrayOfNulls<String>(header_size)
							}
							var i = 0
							while (i < postatusCountResultDtoList!!.size) {
								var j = 0
								while (j < header_size) {
									if (j == 0) {
										contents[i][j] = postatusCountResultDtoList!![i].assetname
									} else if (j == 1) {
										contents[i][j] = postatusCountResultDtoList!![i].category
									} else if (j == 2) {
										contents[i][j] = postatusCountResultDtoList!![i].subcategory
									}
									j++
								}
								i++
							}
							val writeExcel = WriteExcel(context!!, filename, headerArray, contents)
							try {
								writeExcel.write()
								val dir = File(
									context!!.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS),
									"ss"
								)
								val file = File(dir, filename)
								val intent = Intent(Intent.ACTION_VIEW)
								val apkURI = FileProvider.getUriForFile(
									context!!,
									context!!.applicationContext.packageName + ".provider",
									file
								)
								intent.setDataAndType(apkURI, "application/vnd.ms-excel")
								intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
								intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
								try {
									context!!.startActivity(intent)
								} catch (e: ActivityNotFoundException) {
									Toast.makeText(
										context,
										"No Application Available to View Excel",
										Toast.LENGTH_SHORT
									).show()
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
	var locationByCityDto: LocationByCityDto? = null
	var locationByCityDtoList: List<Common> = ArrayList()
	var allcityResultDtoList: List<Common> = ArrayList()
	lateinit var assetLocationDetailsDto: AssetLocationDetailsDto
	var assetViewByIDDto: AssetViewByIDDto? = null
	var assetByLocationList: List<AssetLocationDetailsResultDto> = ArrayList()
	var assetList: MutableList<AssetViewByIDResultDto> = ArrayList()
	
	private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {/* setDisabled();
        setError();
       */
		selectedListItem = ""
		selectedListItem1 = null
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
			Animation.RELATIVE_TO_SELF,
			0.0f,
			Animation.RELATIVE_TO_SELF,
			0.0f,
			Animation.RELATIVE_TO_SELF,
			1.0f,
			Animation.RELATIVE_TO_SELF,
			0.0f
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
	
	override fun onCategoryClicked(id: String?, param: String?) {
		if (id != "" && id != null) {
			val jsonObject1 = JSONObject()
			try {
				jsonObject1.put("body", id)
//                RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETASSETBYID, "", jsonObject1, onFragmentCommunicator, fragmentManager)
				cityWiseReportViewModel.callAssetByIdApi(id)
				
			} catch (e: JSONException) {
				e.printStackTrace()
			}
		}
	}
	
	var dialog: Dialog? = null
	private fun dialogAssetView() {
		// custom dialog
		dialog = Dialog(requireContext(), R.style.Theme_Dialog)
		
		// dialog.setTitle("Title...");
		dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
		val inflater = requireContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
		val v = inflater.inflate(R.layout.asset_view, null)
		dialog!!.setContentView(v)
		
		// set the custom dialog components - text, image and button
		val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as TextView
		//assetViewByIDDto
//        val edt_remarks = dialog!!.findViewById<View>(R.id.edt_remarks) as EditText
		val webView = dialog!!.findViewById<View>(R.id.webview) as WebView
		val assetViewByIDResultDtos =
			assetList //new ArrayList<AssetViewByIDResultDto>();//assetViewByIDDto.getSearchResults();
		//assetViewByIDResultDtos.add(assetViewByIDResultDto);
		if (assetViewByIDResultDtos.size > 0) {
			for (i in assetViewByIDResultDtos.indices) {
				val myHtmlString = """<html><body><table style="width:100%;font-size: 13px;"><tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Asset Tag</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].assettag}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Asset Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].assetname}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Serial No.</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].serialno}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Category </td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].category}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Sub Category</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].subcategory}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Product Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].productname}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Project Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].projectname}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Vender Name</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].vendorname}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Order No.</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].orderno}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Delivery Challan No(DC)</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].deliverychallanno}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Purchase Date</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${
					longToString(
						assetViewByIDResultDtos[i].purchasedate
					)
				}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Warranty Till date</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${
					longToString(
						assetViewByIDResultDtos[i].warrantytilldate
					)
				}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">End of Life(EOL)</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].eol}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Depreciation</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].depreciation}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Asset Status</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].assetstatus}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Common</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].state}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">District</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].district}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">City</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].city}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Police Station</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].policestation}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">Location</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${assetViewByIDResultDtos[i].location}</td>
  </tr>
  </table>
</body></html>"""
				webView.loadData(myHtmlString, "text/html", null)
				break
			}
		}
		txtCross.setOnClickListener { dialog!!.dismiss() }
		dialog!!.show()
	}
	
	private fun viewReportPdf(filename: String) {
		try {
			val dir = File(requireContext().getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss")
			val myFile = File(dir, "$filename.pdf")
			val intent = Intent(Intent.ACTION_VIEW)
			val apkURI = FileProvider.getUriForFile(
				requireContext(),
				requireContext().applicationContext.packageName + ".provider",
				myFile /*myFile*/
			)
			intent.setDataAndType(apkURI, "application/pdf")
			intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
			intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
			startActivity(intent)
		} catch (e: Exception) {
			Log.v("error", e.message.toString())
		}
	}
	
	private fun GeneratePdf11() {
		
		if (postatusCountResultDtoList!!.size > 0) {
			val filename = "city_wise_asset_report"
			var headerArray: Array<String?>? = null
			headerArray = arrayOf("Asset Name", "Category", "Sub-category")
			val header_size = 3
			val contents =
				Array(postatusCountResultDtoList!!.size) { arrayOfNulls<String>(header_size) }
			for (i in postatusCountResultDtoList!!.indices) {
				for (j in 0 until header_size) {
					if (j == 0) {
						contents[i][j] = postatusCountResultDtoList!![i].assetname
					} else if (j == 1) {
						contents[i][j] = postatusCountResultDtoList!![i].category
					} else if (j == 2) {
						contents[i][j] = postatusCountResultDtoList!![i].subcategory
					}
				}
			}
			Utility.showOverlay(requireActivity().supportFragmentManager)
			val isCreates1 =
				ReportPDF.instance.createPDF(requireContext(), filename, headerArray, contents)
			Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
			hideOverlay(requireActivity().supportFragmentManager)
			Thread {
				if (isCreates1) {
					viewReportPdf(filename)
				}
			}.start()
		} else {
			Toast.makeText(context, "No data found!", Toast.LENGTH_SHORT).show()
		}
		
	}
	
	override fun onItemAction(masterSearch: Any?) {
		// custom dialog
	}
	///======================================================================================================>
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
		// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
		private const val ARG_PARAM1 = "param1"
		private const val ARG_PARAM2 = "param2"
		private const val REQUEST_ID_MULTIPLE_PERMISSIONS = 201
		
		/**
		 * Use this factory method to create a new instance of
		 * this fragment using the provided parameters.
		 *
		 * @param param1 Parameter 1.
		 * @param param2 Parameter 2.
		 * @return A new instance of fragment PurchaseOrderFragment.
		 */
		// TODO: Rename and change types and number of parameters
		fun newInstance(param1: String?, param2: String?): CityWiseReportFragment {
			val fragment = CityWiseReportFragment()
			val args = Bundle()
			args.putString(ARG_PARAM1, param1)
			args.putString(ARG_PARAM2, param2)
			fragment.arguments = args
			return fragment
		}
	}
}