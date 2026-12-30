package com.aurionpro.gsg_ipms.ui.reports.ticket_aging.ui

import android.annotation.SuppressLint
import android.app.Dialog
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
import android.view.Window
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.webkit.WebView
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.SpinnerAdapter
import com.aurionpro.gsg_ipms.adapter1.TicketAgingAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentTicketAgingBinding
import com.aurionpro.gsg_ipms.excel_export.WriteExcel
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.SortAlertEventInterface1
import com.aurionpro.gsg_ipms.model.product.CategoryDto
import com.aurionpro.gsg_ipms.model.projectname.ProjectnameParentDto
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.ticket.*
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.pdf_task.ReportPDF
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.data.request.TicketAgingRequest
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.repository.TicketAgingRepository
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.TicketAgingViewModel
import com.aurionpro.gsg_ipms.ui.reports.ticket_aging.viewmodel.TicketAgingViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.addSortToFilter
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Validate
import com.google.gson.Gson
import com.google.gson.JsonIOException
import jxl.write.WriteException
import org.json.JSONException
import org.json.JSONObject
import java.io.File
import java.io.IOException
import java.util.*

class TicketAgingFragment : BaseFragment(), View.OnClickListener, CategoryItemClickListener {
	
	private var mParam1: String? = null
	private var mParam2: String? = null
	var salutationList = ArrayList<String>()
	var spinnerList = ArrayList<spinnerDto>()
	
	private var isVender = false
	private var isaccountname = false
	private var isStatus = false
	private var isPriority = false
	private var sharedPreferenceManager: SharedPreferenceManager? = null
	private var mAdapter: TicketAgingAdapter? = null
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
	
	var bottomDown: Animation? = null
	private var dialog: Dialog? = null
	private lateinit var viewTicketByIdDto: ViewTicketByIdDto
	private val categoryDto: CategoryDto? = null
	private var mListener: OnFragmentInteractionListener? = null
	private var CategoryName: String? = null
	private var subCategoryName: String? = null
	
	var sortArr1 = arrayOf<String>()
	private var selectedRadio = ""
	private var sortBy = ""
	
	private lateinit var ticketAgingViewModel: TicketAgingViewModel
	private lateinit var binding: FragmentTicketAgingBinding
	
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
		binding = FragmentTicketAgingBinding.inflate(layoutInflater, container, false)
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
		
		binding.txtAccountName.setOnClickListener(this)
		binding.txtVender.setOnClickListener(this)
		binding.txtStatus.setOnClickListener(this)
		binding.txtPriority.setOnClickListener(this)
		//   txt_ticket_owner.setOnClickListener(this);
		binding.txtClear.setOnClickListener(this)
		// txt_fromdate.setOnClickListener(this);
		// txt_todate.setOnClickListener(this);
		binding.btnCancel!!.setOnClickListener(this)
		binding.btnApply!!.setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtfilter)!!.setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.cancel)!!.setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.confirm)!!.setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtsort)!!.setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.stop_touch)!!.setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtexport)!!.setOnClickListener(this)
		requireActivity().findViewById<TextView>(R.id.txtexportpdf)!!.setOnClickListener(this)
		binding.stopTouch!!.setOnClickListener(this)
		
		sortArr1 = arrayOf(
			getString(R.string.sortby_TicketNo),
			getString(R.string.sortby_ticket_title),
			getString(R.string.sortby_assetName),
			getString(R.string.sortby_ticket_type),
			getString(R.string.sortby_status),
			getString(R.string.sortby_priority),
			getString(R.string.sortby_ticket_owner),
			getString(R.string.sortby_Assignedto),
			getString(R.string.sortby_create_date)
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
			if (isaccountname || isVender) {
				selectedListItem1 = spinnerList[position]
			} else {
				selectedListItem = salutationList[position]
			}
			setEnabled()
			if (Validate.notEmpty(selectedListItem) || selectedListItem1 != null) {
				if (isaccountname) {
				binding.txtAccountName!!.text = selectedListItem1!!.showText.toString()
					binding.txtAccountName!!.hint = selectedListItem1!!.passText
				}
				if (isVender) {
					binding.txtVender!!.text = selectedListItem1!!.showText.toString()
					binding.txtVender!!.hint = selectedListItem1!!.passText
				} else if (isStatus) {
				binding.txtStatus!!.text = selectedListItem
				} else if (isPriority) {
				binding.txtPriority!!.text = selectedListItem
				}
			}
			binding.hidePopup!!.startAnimation(bottomDown)
			binding.hidePopup!!.visibility = View.INVISIBLE
		}
		
		val ticketAgingRepository = TicketAgingRepository(requireActivity())
		val ticketAgingViewModelProviderFactory =
			TicketAgingViewModelProviderFactory(requireActivity(), ticketAgingRepository)
		ticketAgingViewModel = ViewModelProvider(
			this,
			ticketAgingViewModelProviderFactory
		).get(TicketAgingViewModel::class.java)
		
		requiredApiResponse
		
		ticketAgingViewModel.getCommon().observe(viewLifecycleOwner) { response ->
			when (response) {
				is Resource1.Success -> {
					if (response.data?.api == ApiRequestReferralCode.GETTICKETAGING) {
						
						val list = response.data?.allTicketDto
						if (list != null) {
							ticketSearchDto = list
							searchCount = ticketSearchDto.totalElements
							Total_page = searchCount / Constant.PAGE_SIZE + 1
							requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + searchCount
							ticketList = ticketSearchDto.content
							
							try {
								
								if (ticketList.isNotEmpty()) {
									taskmasterdatas!!.addAll(ticketList)
									//sort(getString(R.string.sortby_TicketNo), sortBy)
									
									selectedRadio = getString(R.string.sortby_TicketNo)
								requireActivity().findViewById<TextView>(R.id.txtsort)!!.text = "ASC"
									
									mAdapter!!.notifyDataSetChanged()
								requireActivity().findViewById<LinearLayout>(R.id.layout_export)!!.visibility = View.VISIBLE
								} else {
									requireActivity().findViewById<TextView>(R.id.txtsearchresult_size)!!.text = Constant.total_count + searchCount
								binding.layoutFilters!!.visibility = View.GONE
								binding.stopTouch!!.visibility = View.GONE
								binding.layoutList!!.visibility = View.GONE
								binding.layoutSizeCount!!.visibility = View.VISIBLE
								binding.recycleviewsearch!!.isEnabled = false
									binding.layoutNodataFound!!.visibility = View.VISIBLE
								}
							} catch (e: JsonIOException) {
								e.printStackTrace()
								hideOverlay(fragmentManager)
							} catch (e: Exception) {
								e.printStackTrace()
							}
							
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETVENDER) {
						val list = response.data?.list
						if (list != null) {
							venderList = list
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
					} else if (response.data?.api == ApiRequestReferralCode.GETSUBALLCATEGORY) {
						val list = response.data?.list
						if (list != null) {
							try {
								subCategoriList = list
								
								if (subCategoriList.size <= 0) {
									Toast.makeText(context, "No data Found!", Toast.LENGTH_SHORT)
										.show()
								} else {
									var j = 0
									while (j < subCategoriList.size) {
										if (subCategoriList[j].selectionid == viewTicketByIdResultDtos[0].subCategory) {
											subCategoryName = subCategoriList[j].selectionvalue
										}
										j++
									}
									dialogTicketView()
								}
								
							} catch (e: NumberFormatException) {
							} catch (e: JsonIOException) {
								hideOverlay(fragmentManager)
							}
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
			taskmasterdatas = ArrayList()
			mAdapter = TicketAgingAdapter(
				requireActivity(),
				taskmasterdatas!!,
				this,
				Constant.F_TAG_TICKET_DETAILS
			)
			binding.recycleviewsearch!!.adapter = mAdapter
			mAdapter!!.notifyDataSetChanged()
		}
	
	private val requiredApiResponse: Unit
		private get() {
			
			val jsonObject1 = JSONObject()
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.PROJECTSNAME, "", null, onFragmentCommunicator, fragmentManager)
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLCATEGORY, "", null, onFragmentCommunicator, fragmentManager)
//            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETVENDER, "", null, onFragmentCommunicator, fragmentManager)
			val jsonObject =
				ApiHandler.ticketAgingInput(PageNo, Constant.PAGE_SIZE, "", "", "", "", "")
			//RestApiJsonArrayCall.Companion.getInstance().postServerJsonResponse(Request.Method.POST, getActivity(), ApiRequestReferralCode.GETTICKETAGING, "", jsonObject, onFragmentCommunicator, getFragmentManager());
//            RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETTICKETAGING, jsonObject, onFragmentCommunicator, fragmentManager)
			
			val obj = Gson().fromJson(jsonObject.toString(), TicketAgingRequest::class.java)
			ticketAgingViewModel.callTicketsApi(PageNo, Constant.PAGE_SIZE, obj)
		}
	
	private fun fetchdeta() {
//        progress!!.visibility = View.VISIBLE
		Handler().postDelayed({
			val ticketNo =binding.edtSearchByTicket!!.text.toString()
			val vender = binding.txtVender!!.text.toString() + ""
			val accountName = binding.txtAccountName!!.hint.toString() + ""
			val status =binding.txtStatus!!.text.toString()
			val priority =binding.txtPriority!!.text.toString()
			
			val jsonObject = ApiHandler.ticketAgingInput(
				PageNo,
				Constant.PAGE_SIZE,
				ticketNo,
				accountName,
				status,
				priority,
				vender
			)
			// RestApiJsonArrayCall.Companion.getInstance().postServerJsonResponse(Request.Method.POST, getActivity(), ApiRequestReferralCode.GETTICKETAGING, "", jsonObject, onFragmentCommunicator, getFragmentManager());
//            RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETTICKETAGING, jsonObject, onFragmentCommunicator, fragmentManager)
			val obj = Gson().fromJson(jsonObject.toString(), TicketAgingRequest::class.java)
			ticketAgingViewModel.callAllTicketsApi(PageNo, Constant.PAGE_SIZE, obj)
			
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
	
	override fun onClick(view: View) {
		when (view.id) {
			R.id.txt_ticket_type -> {
				setDisabled()
				isaccountname = false
				isStatus = false
				isPriority = false
				isVender = false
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
				isaccountname = false
				isStatus = true
				isPriority = false
				isVender = false
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.select_status
				salutationList = ArrayList()
				salutationList.add(Constant.select_status)
				salutationList.add("OPEN")
				salutationList.add("RESOLVED")
				salutationList.add("ESCALATED")
				salutationList.add("FORWARDED")
				salutationList.add("RE-ASSIGNED")
				salutationList.add("CLOSSE")
				salutationList.add("ONHOLD")
				salutationList.add("PENDING")
				setPopupListAdapter(salutationList)
			}
			
			R.id.txt_priority -> {
				setDisabled()
				isaccountname = false
				isStatus = false
				isPriority = true
				isVender = false
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.select_priority
				salutationList = ArrayList()
				salutationList.add(Constant.select_status)
				salutationList.add("High")
				salutationList.add("Medium")
				salutationList.add("Low")
				setPopupListAdapter(salutationList)
			}
			
			R.id.txtsort -> {
				sortBy = if (sortBy.equals(
						Constant.ASC,
						ignoreCase = true
					)
				) Constant.DESC else Constant.ASC
				sort(selectedRadio, sortBy)
			}
			
			R.id.txt_account_name -> {
				setDisabled()
				isaccountname = true
				isStatus = false
				isPriority = false
				isVender = false
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = Constant.hint_Search_by_project
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Account Name"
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
			
			R.id.txt_vender -> {
				setDisabled()
				isaccountname = false
				isStatus = false
				isPriority = false
				isVender = true
				requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Vender Name"
				//salutationList = new ArrayList<String>();
				spinnerList = ArrayList()
				try {
					if (venderList.size > 0) {
						
						//List<ProjectnameChildDto> searchResults = projectnameParentDto.getSearchResults();
						val dto1 = spinnerDto()
						dto1.showText = Constant.hint_Search_by_project
						dto1.passText = ""
						spinnerList.add(dto1)
						var i = 0
						while (i < venderList.size) {
							val dto = spinnerDto()
							dto.showText = venderList[i].selectionvalue
							dto.passText = venderList[i].selectionid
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
				val ticketNo =binding.edtSearchByTicket!!.text.toString()
				val vender = binding.txtVender!!.text.toString()
				//String assets = edt_search_by_asset.getText().toString();
				val accountName = binding.txtAccountName!!.hint.toString() + ""
				//String ticketType = txt_ticket_type.getText().toString();
				val status =binding.txtStatus!!.text.toString()
				val priority =binding.txtPriority!!.text.toString()
				closeFilter()
				
				val jsonObject = ApiHandler.ticketAgingInput(
					PageNo,
					Constant.PAGE_SIZE,
					ticketNo,
					accountName,
					status,
					priority,
					vender
				)
				//RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.GETTICKETAGING, jsonObject, onFragmentCommunicator, fragmentManager)
				val obj = Gson().fromJson(jsonObject.toString(), TicketAgingRequest::class.java)
				ticketAgingViewModel.callTicketsApi(PageNo, Constant.PAGE_SIZE, obj)
			}
			
			R.id.btnCancel, R.id.stop_touch ->                 //Stop the touch or close filter
				closeFilter()
			
			R.id.txtfilter -> {
				requireActivity().findViewById<TextView>(R.id.txtsort)!!.isEnabled = false
				requireActivity().findViewById<TextView>(R.id.txtfilter)!!.isEnabled = false
				binding.sortLinear!!.removeAllViews()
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
				binding.sortLinear!!.addView(sortLay)
				binding.sortLinear!!.visibility = View.VISIBLE
				binding.layoutFilters!!.startAnimation(
					AnimationUtils.loadAnimation(
						context,
						R.anim.slide_in_right
					)
				)
				binding.layoutFilters!!.visibility = View.VISIBLE
				requireActivity().findViewById<LinearLayout>(R.id.layout_list)!!.visibility = View.VISIBLE
				binding.layoutSizeCount!!.visibility = View.VISIBLE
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
						if (taskmasterdatas!!.size > 0) {
							val filename = "ticket_Aging_report.xls"
							val headerArray = arrayOf(
								"Incident ID",
								" Unique Site ID",
								"Priority",
								" Category",
								" Sub Category",
								" District ",
								"Incident Description",
								"Ticket Type ",
								"Assign Name",
								"Due Date",
								"Resolution Date",
								"Closed Date",
								"Time To Resolve",
								"Created By",
								"Ticket Status"
							)
							val header_size = 15
							val contents =
								Array(taskmasterdatas!!.size) { arrayOfNulls<String>(header_size) }
							var i = 0
							while (i < taskmasterdatas!!.size) {
								var j = 0
								while (j < header_size) {
									if (j == 0) {
										contents[i][j] = taskmasterdatas!![i].ticketNo
									} else if (j == 1) {
										contents[i][j] = taskmasterdatas!![i].location
									} else if (j == 2) {
										contents[i][j] = taskmasterdatas!![i].priority
									} else if (j == 3) {
										contents[i][j] = taskmasterdatas!![i].category
									} else if (j == 4) {
										contents[i][j] = taskmasterdatas!![i].subCategory
									} else if (j == 5) {
										contents[i][j] = taskmasterdatas!![i].district
									} else if (j == 6) {
										contents[i][j] = taskmasterdatas!![i].description
									} else if (j == 7) {
										contents[i][j] = taskmasterdatas!![i].ticketType
									} else if (j == 8) {
										contents[i][j] = taskmasterdatas!![i].assignName
									} else if (j == 9) {
										contents[i][j] = longToString(taskmasterdatas!![i].dueDate)
									} else if (j == 10) {
										contents[i][j] =
											longToString(taskmasterdatas!![i].resolutionDate)
									} else if (j == 11) {
										contents[i][j] =
											longToString(taskmasterdatas!![i].ticketClosedTime)
									} else if (j == 12) {
										contents[i][j] = taskmasterdatas!![i].totalCloserTime
									} else if (j == 13) {
										contents[i][j] = taskmasterdatas!![i].createdBy
									} else if (j == 14) {
										contents[i][j] = taskmasterdatas!![i].ticketStatus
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
				binding.edtSearchByTicket!!.setText("")
				binding.txtAccountName!!.text = Constant.Search_by_account_name
				binding.txtAccountName!!.hint = Constant.Search_by_account_name
				binding.txtVender!!.text = Constant.Select_Vender_Name
				binding.txtStatus!!.text = Constant.select_status
				binding.txtPriority!!.text = Constant.select_priority
			}
		}
	}
	
	private fun closeFilter() {
		binding.layoutFilters!!.startAnimation(
			AnimationUtils.loadAnimation(
				context,
				R.anim.slide_out_right
			)
		)
	requireActivity().findViewById<TextView>(R.id.txtsort)!!.isEnabled = true
		requireActivity().findViewById<TextView>(R.id.txtfilter)!!.isEnabled = true
		binding.layoutFilters!!.visibility = View.GONE
		binding.layoutList!!.visibility = View.VISIBLE
		binding.layoutSizeCount!!.visibility = View.VISIBLE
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
	
	// AllpartyvenderDto allpartyvenderDto;
	lateinit var ticketSearchDto: TicketSearchDto
	
	// ProfileDto userProfileDto;
	var ticketVenderNameDto: TicketVenderNameDto? = null
	lateinit var viewTicketByIdResultDtos: List<ViewTicketByIdResultDto>
	var projectnameList: List<Common> = ArrayList()
	var categoryList: List<Common> = ArrayList()
	var venderList: List<Common> = ArrayList()
	var subCategoriList: List<Common> = ArrayList()
	var ticketList: List<TicketSearchresultDto> = ArrayList()
	var ticketbyIDobj: ViewTicketByIdResultDto? = null
	
	private fun setPopupListAdapter(popupLstItems: ArrayList<String>) {/* setDisabled();
        setError();*/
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
		binding.txtAccountName!!.isEnabled = true
		binding.txtVender!!.isEnabled = true
		binding.txtStatus!!.isEnabled = true
		binding.txtPriority	!!.isEnabled = true
		// txt_ticket_owner.setEnabled(true);
		// edt_search_by_asset.setEnabled(true);
		// edt_search_by_ticket.setEnabled(true);
	}
	
	private fun setDisabled() {
		binding.txtAccountName!!.isEnabled = false
		binding.txtVender!!.isEnabled = false
		binding.txtStatus!!.isEnabled = false
		binding.txtPriority!!.isEnabled = false/*txt_ticket_owner.setEnabled(false);
        edt_search_by_asset.setEnabled(false);*/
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
	
	private fun dialogTicketView() {
		// custom dialog
		
		//TicketAgingFragment.TicketMISFragment, TicketPendingFragment,TicketDetailsFragment are same dialog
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
		val viewTicketByIdResultDtos: MutableList<ViewTicketByIdResultDto?> =
			ArrayList() //viewTicketByIdDto.getSearchResults();
		viewTicketByIdResultDtos.add(ticketbyIDobj)
		if (viewTicketByIdResultDtos.size > 0) {
			for (i in viewTicketByIdResultDtos.indices) {
				var myHtmlString =
					"""<html><body><h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;padding:4px">Ticket No.</h3>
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
<table style="width:100%;font-size: 13px; ">  <tr>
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
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketOwner}</td>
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
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${
						longToString(viewTicketByIdResultDtos[i]!!.createddate)
					}</td>
  </tr>
<tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">SLA Resolution Date Time</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${
						longToString(
							viewTicketByIdResultDtos[i]!!.resolutionDate
						)
					}</td>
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
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.ticketClosedTime}</td>
  </tr>
  </table>
<h3 style="background-color:rgb(137, 10, 83);color:white;font-size: 14px;;padding:4px">Ticket Assignment</h3>
<table style="width:100%;font-size: 13px; ">  <tr>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%;font-weight:bold">Assigned To</td>
<td style="padding-left:7px;padding-buttom:4px;padding-top:4px;color:black;width:50%">${viewTicketByIdResultDtos[i]!!.assignName}</td>
  </tr>
  </table>
"""
				//  "</body></html>";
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
		
		if (taskmasterdatas!!.size > 0) {
			val filename = "ticket_Aging_report"
			var headerArray: Array<String?>? = null
			headerArray = arrayOf(
				"Incident ID",
				" Unique Site ID",
				"Priority",
				" Category",
				" Sub Category",
				" District ",
				"Incident Description",
				"Ticket Type ",
				"Assign Name",
				"Due Date",
				"Resolution Date",
				"Closed Date",
				"Time To Resolve",
				"Created By",
				"Ticket Status"
			)
			val header_size = 15
			val contents = Array(taskmasterdatas!!.size) { arrayOfNulls<String>(header_size) }
			for (i in taskmasterdatas!!.indices) {
				for (j in 0 until header_size) {
					if (j == 0) {
						contents[i][j] = taskmasterdatas!![i].ticketNo
					} else if (j == 1) {
						contents[i][j] = taskmasterdatas!![i].location
					} else if (j == 2) {
						contents[i][j] = taskmasterdatas!![i].priority
					} else if (j == 3) {
						contents[i][j] = taskmasterdatas!![i].category
					} else if (j == 4) {
						contents[i][j] = taskmasterdatas!![i].subCategory
					} else if (j == 5) {
						contents[i][j] = taskmasterdatas!![i].district
					} else if (j == 6) {
						contents[i][j] = taskmasterdatas!![i].description
					} else if (j == 7) {
						contents[i][j] = taskmasterdatas!![i].ticketType
					} else if (j == 8) {
						contents[i][j] = taskmasterdatas!![i].assignName
					} else if (j == 9) {
						contents[i][j] = longToString(taskmasterdatas!![i].dueDate)
					} else if (j == 10) {
						contents[i][j] = longToString(taskmasterdatas!![i].resolutionDate)
					} else if (j == 11) {
						contents[i][j] = longToString(taskmasterdatas!![i].ticketClosedTime)
					} else if (j == 12) {
						contents[i][j] = taskmasterdatas!![i].totalCloserTime
					} else if (j == 13) {
						contents[i][j] = taskmasterdatas!![i].createdBy
					} else if (j == 14) {
						contents[i][j] = taskmasterdatas!![i].ticketStatus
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
	
	override fun onCategoryClicked(id: String?, param: String?) {
		if (id != "" && id != null) {
			val jsonObject1 = JSONObject()
			try {
				jsonObject1.put("body", id)
//                RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETTICKETVIEW, jsonObject1, onFragmentCommunicator, fragmentManager)
				ticketAgingViewModel.callViewTicketApi(id)
			} catch (e: JSONException) {
				e.printStackTrace()
			}
		}
	}
	
	override fun onItemAction(masterSearch1: Any?) {}
	
	interface OnFragmentInteractionListener {
		fun onFragmentInteraction(uri: Uri?)
	}
	
	companion object {
		private const val ARG_PARAM1 = "param1"
		private const val ARG_PARAM2 = "param2"
		
		fun newInstance(param1: String?, param2: String?): TicketAgingFragment {
			val fragment = TicketAgingFragment()
			val args = Bundle()
			args.putString(ARG_PARAM1, param1)
			args.putString(ARG_PARAM2, param2)
			fragment.arguments = args
			return fragment
		}
	}
}