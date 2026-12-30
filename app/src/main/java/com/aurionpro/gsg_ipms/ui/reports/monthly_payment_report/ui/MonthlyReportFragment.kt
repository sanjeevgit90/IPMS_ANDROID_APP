package com.aurionpro.gsg_ipms.ui.reports.monthly_payment_report.ui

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
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.PendingPaymentReportAdapter
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentMonthlyPaymentReportBinding
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.report.POstatusReportCountDto
import com.aurionpro.gsg_ipms.model.report.PendingPaymentReportDto
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.response.PendingPaymentReportResultDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.reports.monthly_payment_report.data.request.MonthlyPaymentReportRequest
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.repository.MonthlyPaymentReportRepository
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.viewmodel.MonthlyPaymentReportViewModel
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.viewmodel.MonthlyPaymentReportViewModelProviderFactory
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.aurionpro.gsg_ipms.utility.Validate
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

class MonthlyReportFragment : BaseFragment(), View.OnClickListener, CategoryItemClickListener {
	private var mParam1: String? = null
	private var mParam2: String? = null
	var salutationList = ArrayList<String>()
	var spinnerList = ArrayList<spinnerDto>()
	private var isMonth = false
	private var isYear = false
	private var sharedPreferenceManager: SharedPreferenceManager? = null
	private var mAdapter: PendingPaymentReportAdapter? = null
	private var postatusCountResultDtoList: MutableList<PendingPaymentReportResultDto>? = null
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
	private lateinit var monthlyPaymentReportViewModel: MonthlyPaymentReportViewModel
	private lateinit var binding: FragmentMonthlyPaymentReportBinding
	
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
		// Inflate the layout for this fragment
		binding = FragmentMonthlyPaymentReportBinding.inflate(layoutInflater, container, false)
//        context = activity as MainActivity?
//        context!!.supportActionBar!!.title = Constant.TITLE_MONTHLY_PAYMENT__REPORT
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
		
		//txt_dept.setOnClickListener(this);
		//txt_workflow.setOnClickListener(this);
		// txt_projectname.setOnClickListener(this);
		// txt_vender.setOnClickListener(this);
		// txt_clear.setOnClickListener(this);
		// txt_fromdate.setOnClickListener(this);
		binding.txtYear.setOnClickListener(this)
		binding.txtMonth.setOnClickListener(this)
		//btnCancel.setOnClickListener(this);
		binding.btnApply.setOnClickListener(this)
		// btnShowHistory.setOnClickListener(this);
		//txtfilter.setOnClickListener(this);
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
						///  fetchdeta();
					}
				}
			}
		})
		
		requireActivity().findViewById<ListView>(R.id.popup_list)!!.onItemClickListener = OnItemClickListener { parent, view, position, id ->
			if (isMonth) {
				selectedListItem1 = spinnerList[position]
			} else {
				selectedListItem = salutationList[position]
			}
			setEnabled()
			if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
				if (isMonth) {
				binding.txtMonth!!.text = selectedListItem1!!.showText
					binding.txtMonth!!.hint = selectedListItem1!!.passText
					binding.txtMonth!!.error = null
				} else if (isYear) {
					binding.txtYear!!.text = selectedListItem
					binding.txtYear!!.error = null
				}
			}
			binding.hidePopup!!.startAnimation(bottomDown)
			binding.hidePopup!!.visibility = View.INVISIBLE
		}
		
		val monthlyPaymentReportRepository = MonthlyPaymentReportRepository(requireActivity())
		val monthlyPaymentReportViewModelProviderFactory =
			MonthlyPaymentReportViewModelProviderFactory(requireActivity(), monthlyPaymentReportRepository)
		monthlyPaymentReportViewModel =
			ViewModelProvider(this, monthlyPaymentReportViewModelProviderFactory).get(
				MonthlyPaymentReportViewModel::class.java
			)
		
		monthlyPaymentReportViewModel.getCommon().observe(viewLifecycleOwner) { response ->
			when (response) {
				is Resource1.Success -> {
					if (response.data?.api == ApiRequestReferralCode.GETMONTHLTY_WISE_PAYMENT_REPORT) {
						val list = response.data?.response
						if (list != null) {
							
							binding.layoutSizeCount!!.visibility = View.VISIBLE
							binding.layoutNodataFound!!.visibility = View.GONE
							
							monthlyPaymentReportList = list.content
							searchCount = monthlyPaymentReportList.size
							Total_page = searchCount / Constant.PAGE_SIZE + 1
							binding.txtsearchresultSize!!.text = Constant.total_count + searchCount
							
							if (monthlyPaymentReportList.size > 0) {
								postatusCountResultDtoList!!.addAll(monthlyPaymentReportList)
							}
							if (postatusCountResultDtoList!!.size > 0) {
								searchCount = postatusCountResultDtoList!!.size
								Total_page = searchCount / Constant.PAGE_SIZE + 1
							binding.txtsearchresultSize!!.text = Constant.total_count + searchCount
								mAdapter!!.notifyDataSetChanged()
							} else {
								binding.layoutFilters!!.visibility = View.VISIBLE
								binding.layoutSizeCount!!.visibility = View.GONE
								binding.recycleviewsearch!!.isEnabled = false
								binding.layoutNodataFound!!.visibility = View.VISIBLE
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
	
	private val list: Unit
		private get() {
			postatusCountResultDtoList = ArrayList()
			mAdapter = PendingPaymentReportAdapter(requireActivity(), postatusCountResultDtoList!!, this)
			binding.recycleviewsearch!!.adapter = mAdapter
			mAdapter!!.notifyDataSetChanged()
		}
	
	override fun onDetach() {
		super.onDetach()
		mListener = null
	}
	
	override fun onClick(view: View) {
		when (view.id) {
			R.id.txt_year -> {
				isMonth = false
				isYear = true
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Year"
				salutationList = ArrayList()
				salutationList.add("2018")
				salutationList.add("2019")
				salutationList.add("2020")
				salutationList.add("2021")
				salutationList.add("2022")
				salutationList.add("2023")
				salutationList.add("2024")
				salutationList.add("2025")
				setPopupListAdapter(salutationList)
			}
			
			R.id.txt_month -> {
				isMonth = true
				isYear = false
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Month"
				spinnerList = ArrayList()
				try {
					val dto1 = spinnerDto()
					dto1.showText = "January"
					dto1.passText = "1"
					spinnerList.add(dto1)
					val dto2 = spinnerDto()
					dto2.showText = "February"
					dto2.passText = "2"
					spinnerList.add(dto2)
					val dto3 = spinnerDto()
					dto3.showText = "March"
					dto3.passText = "3"
					spinnerList.add(dto3)
					val dto4 = spinnerDto()
					dto4.showText = "April"
					dto4.passText = "4"
					spinnerList.add(dto4)
					val dto5 = spinnerDto()
					dto5.showText = "May"
					dto5.passText = "5"
					spinnerList.add(dto5)
					val dto6 = spinnerDto()
					dto6.showText = "June"
					dto6.passText = "6"
					spinnerList.add(dto6)
					val dto7 = spinnerDto()
					dto7.showText = "July"
					dto7.passText = "7"
					spinnerList.add(dto7)
					val dto8 = spinnerDto()
					dto8.showText = "August"
					dto8.passText = "8"
					spinnerList.add(dto8)
					val dto9 = spinnerDto()
					dto9.showText = "September"
					dto9.passText = "9"
					spinnerList.add(dto9)
					val dto10 = spinnerDto()
					dto10.showText = "October"
					dto10.passText = "10"
					spinnerList.add(dto10)
					val dto11 = spinnerDto()
					dto11.showText = "November"
					dto11.passText = "11"
					spinnerList.add(dto11)
					val dto12 = spinnerDto()
					dto12.showText = "December"
					dto12.passText = "12"
					spinnerList.add(dto12)
					setPopupListAdapterProject(spinnerList)
					// }
				} catch (e: Exception) {
				}
			}
			
			R.id.btnApply -> {/* layout_filters.setVisibility(View.GONE);
                layout_list.setVisibility(View.VISIBLE);
                layout_sizeCount.setVisibility(View.VISIBLE);
                recycleviewsearch.setEnabled(true);
                layout_nodata_found.setVisibility(View.GONE);*/postatusCountResultDtoList = null
				postatusCountResultDtoList = ArrayList()
				PageNo = 1
				Total_page = 1
				list
				if (binding.txtYear!!.text.toString()
						.equals(Constant.hint_Search_by_year, ignoreCase = true)
				) {
					binding.txtYear!!.error = "Select Year"
					val snackbar1 = Snackbar.make(view, "Select Year", Snackbar.LENGTH_SHORT)
					snackbar1.show()
					return
				}
				if (binding.txtMonth!!.text.toString()
						.equals(Constant.hint_Search_by_Month, ignoreCase = true)
				) {
					binding.txtMonth!!.error = "Select Month"
					val snackbar1 = Snackbar.make(view, "Select Month", Snackbar.LENGTH_SHORT)
					snackbar1.show()
					return
				}
				if (!binding.txtYear!!.text.toString().equals(
						Constant.hint_Search_by_year,
						ignoreCase = true
					) && !binding.txtMonth!!.text.toString()
						.equals(Constant.hint_Search_by_Month, ignoreCase = true)
				) {
					val jsonObject = ApiHandler.monthlyPaymentReportInput(
						PageNo,
						Constant.PAGE_SIZE,
						binding.txtMonth!!.hint.toString() + "",
						binding.txtYear!!.text.toString()
					)
//                    instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.GETMONTHLTY_WISE_PAYMENT_REPORT, "", jsonObject, onFragmentCommunicator, fragmentManager)
					
					val obj = Gson().fromJson(
						jsonObject.toString(),
						MonthlyPaymentReportRequest::class.java
					)
					monthlyPaymentReportViewModel.callMonthlyPaymentApi(
						PageNo,
						Constant.PAGE_SIZE,
						obj
					)
					
				}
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
	
	var pOstatusReportCountDto: POstatusReportCountDto? = null
	var pendingPaymentReportDto: PendingPaymentReportDto? = null
	var monthlyPaymentReportList: List<PendingPaymentReportResultDto> = ArrayList()
	var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
		override fun OnCommunicator(
			api: ApiRequestReferralCode?,
			response_info: String?,
			jsonArray: JSONArray?,
			jobject: JSONObject?,
		) {
			when (api) {
				ApiRequestReferralCode.GETMONTHLTY_WISE_PAYMENT_REPORT -> try {
				binding.layoutSizeCount!!.visibility = View.VISIBLE
				binding.layoutNodataFound!!.visibility = View.GONE
					val gson = Gson()
					val userListType =
						object : TypeToken<ArrayList<PendingPaymentReportResultDto?>?>() {}.type
					monthlyPaymentReportList = gson.fromJson(jsonArray.toString(), userListType)
					searchCount = monthlyPaymentReportList.size
					Total_page = searchCount / Constant.PAGE_SIZE + 1
					binding.txtsearchresultSize!!.text = Constant.total_count + searchCount
					
					if (monthlyPaymentReportList.size > 0) {
						postatusCountResultDtoList!!.addAll(monthlyPaymentReportList)
					}
					if (postatusCountResultDtoList!!.size > 0) {
						searchCount = postatusCountResultDtoList!!.size
						Total_page = searchCount / Constant.PAGE_SIZE + 1
						binding.txtsearchresultSize!!.text = Constant.total_count + searchCount
						mAdapter!!.notifyDataSetChanged()
					} else {
						binding.layoutFilters!!.visibility = View.VISIBLE
						binding.layoutSizeCount!!.visibility = View.GONE
						binding.recycleviewsearch!!.isEnabled = false
						binding.layoutNodataFound!!.visibility = View.VISIBLE
					}
				} catch (e: JsonIOException) {
					hideOverlay(fragmentManager)
				} catch (e: Exception) {
					e.printStackTrace()
				}
				
				else -> {}
			}
		}
		
		///Error
		override fun OnComminicateErrorListner(
			api: ApiRequestReferralCode?,
			jsonObject: JSONObject?,
			error: String?,
		) {
			try {
				if (jsonObject!!.has("status")) {
					if (jsonObject.has("message")) {
						showToastOverlay(
							requireActivity().supportFragmentManager,
							jsonObject.getString("message"),
							R.mipmap.error_icon
						)
					}
				} else if (jsonObject.has("statusCode")) {
					val jsonArray = JSONArray(jsonObject.getString("errorDetail"))
					if (jsonArray is JSONArray) {
						var errors = ""
						for (i in 0 until jsonArray.length()) {
							errors += jsonArray[i].toString()
						}
						showToastOverlay(
							requireActivity().supportFragmentManager,
							errors,
							R.mipmap.error_icon
						)
					} else {
						showToastOverlay(
							requireActivity().supportFragmentManager,
							jsonObject.getString("errorDetail"),
							R.mipmap.error_icon
						)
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
		setDisabled()
		// setError();
		selectedListItem = ""
		selectedListItem1 = null
		val ad = ArrayAdapter(requireActivity(), R.layout.textcenter, R.id.textItem, salutationList)
	requireActivity().findViewById<ListView>(R.id.popup_list)!!.adapter = ad
		val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
	binding.hidePopup!!.startAnimation(bottomUp)
		binding.hidePopup!!.visibility = View.VISIBLE
	}
	
	private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {/* setDisabled();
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
		// edt_purchase_order_no.setEnabled(true);
	}
	
	private fun setDisabled() {
		//  txt_workflow.setEnabled(false);
		// txt_dept.setEnabled(false);
		//  txt_project_Name.setEnabled(false);
		// txt_Vender.setEnabled(false);
		//  edt_purchase_order_no.setEnabled(false);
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
	
	/*private void viewPdf() {
		try {

			// String dir = Environment.getExternalStorageDirectory().getAbsolutePath()+"/ss";
			File dir = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss");
			//File dir = new File(context.getDir(Environment.DIRECTORY_DOCUMENTS , Context.MODE_PRIVATE), "ss");
			File myFile = new File(dir, "pdfname.pdf");


			Intent intent = new Intent(Intent.ACTION_VIEW);
			Uri apkURI = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider", myFile *//*myFile*/ /*);
            intent.setDataAndType(apkURI, "application/pdf");

            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
            startActivity(intent);
        } catch (Exception e) {
            Log.v("error", e.getMessage());
            //java.lang.IllegalArgumentException: Failed to find configured root that contains /data/data/com.aurionpro.gsg_ipms/app_Pictures/SIAS/REPORT_PRODUCT/myname1.pdf
        }

    }*/
	override fun onCategoryClicked(status: String?, param: String?) {/* if (!(status.equals("")) && (status != null)) {
            POAprovalStatusReportDetailsFragment poAprovalStatusReportDetailsFragment = POAprovalStatusReportDetailsFragment.newInstance(status, "");
            FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
            FragmentTransaction ft = fragmentManager.beginTransaction();
            ft.add(R.id.container, poAprovalStatusReportDetailsFragment, poAprovalStatusReportDetailsFragment.getTagText());
            ft.addToBackStack(poAprovalStatusReportDetailsFragment.getTagText());
            ft.commit();
          //  RestApiStringCall.getInstance().postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETPURCHASEORDERINFO, poid, onFragmentCommunicator);

        }*/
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
		fun newInstance(param1: String?, param2: String?): MonthlyReportFragment {
			val fragment = MonthlyReportFragment()
			val args = Bundle()
			args.putString(ARG_PARAM1, param1)
			args.putString(ARG_PARAM2, param2)
			fragment.arguments = args
			return fragment
		}
	}
}