package com.aurionpro.gsg_ipms.ui.po_rc_details.ui

import android.Manifest
import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.content.*
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.provider.MediaStore
import android.provider.MediaStore.Files.FileColumns
import android.text.Spanned
import android.util.Base64
import android.util.Log
import android.view.*
import android.view.animation.*
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.AttachmentActivity
import com.aurionpro.gsg_ipms.BuildConfig.APPLICATION_ID
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.POProductListAdapter
import com.aurionpro.gsg_ipms.camera.CameraUtils.GALLERY_IMAGE_REQUEST_CODE
import com.aurionpro.gsg_ipms.camera.CameraUtils.openSettings
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.ActivityPodetailBinding
import com.aurionpro.gsg_ipms.interfaces.AttachmentEventListner
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.TaskMasterSearch1
import com.aurionpro.gsg_ipms.model.view_rc.RCViewSearchResult2
import com.aurionpro.gsg_ipms.model.view_rc.RcProductDetailsList1
import com.aurionpro.gsg_ipms.model.viewpo.*
import com.aurionpro.gsg_ipms.network.*
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.pdf_task.ProductListAllPDF
import com.aurionpro.gsg_ipms.permission.DangerousPermResponseCallBack
import com.aurionpro.gsg_ipms.permission.DangerousPermissionResponse
import com.aurionpro.gsg_ipms.permission.DangerousPermissionUtils
import com.aurionpro.gsg_ipms.ui.po_rc_details.repository.AddPODetailsRepository
import com.aurionpro.gsg_ipms.ui.po_rc_details.viewmodel.PODetailsViewModel
import com.aurionpro.gsg_ipms.ui.po_rc_details.viewmodel.ViewModelProvideFactory
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.dialogAnaxtureAttachment_new
import com.aurionpro.gsg_ipms.utility.Utility.dialogVenderComparisionList
import com.aurionpro.gsg_ipms.utility.Utility.dialogWorkFlowHistoryList
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.showOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.aurionpro.gsg_ipms.utility.Utility.uniqueTag
import com.aurionpro.gsg_ipms.utility.Utility.valueSeparater
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener
import com.google.android.material.appbar.CollapsingToolbarLayout
import com.google.gson.Gson
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.*
import java.math.BigDecimal
import java.text.DecimalFormat
import java.text.SimpleDateFormat
import java.util.*

class PODetailActivity : AppCompatActivity(), RestApiStringCall.VolleyCallback, RestApiJsonCall.VolleyCallback, RestApiJsonArrayCall.VolleyCallback {
	private var context: Context? = null
	private var PoRcFlag: String? = null
	private var taskId: String? = null
	private var approvalLevel: String? = null
	private var taskCount = 0
	private var poid = 0
	private var collapsingToolbarLayout: CollapsingToolbarLayout? = null
	private var recycleProductList: RecyclerView? = null
	private var btn_ship_toaddr: Button? = null
	private var btn_billtoAddr: Button? = null
	private var btn_supplierAddr: Button? = null
	private var btn_invoice_toAddr: Button? = null
	private var order_no: TextView? = null
	private var txtOrderDate: TextView? = null
	private var txt_ordertype: TextView? = null
	private var txt_modeoftermpay: TextView? = null
	private var txt_deliveryTerm: TextView? = null
	private var txt_dispatchthrough: TextView? = null
	private var txt_currency: TextView? = null
	private var txt_supply_ref: TextView? = null
	private var txt_other_ref: TextView? = null
	private var lbl_order_date: TextView? = null
	private var lbl_order_type: TextView? = null
	private var lblGrandTotal: TextView? = null
	private var txt_term_condition: TextView? = null
	private var mAdapter: POProductListAdapter? = null
	private var manager: LinearLayoutManager? = null
	private var productDetailsLists: List<ProductDetailsList>? = null
	private val rcProductDetailsLists: ArrayList<RcProductDetailsList1>? = null
	private var layoutDetails: LinearLayout? = null
	private var layoutbtnVenderComparision: LinearLayout? = null
	private var layoutApr_rej: LinearLayout? = null
	private var layout_excudingTaxes: RelativeLayout? = null
	private var layout_totalTaxes: RelativeLayout? = null
	private var txtTotalExcluding: TextView? = null
	private var txtTotalTaxes: TextView? = null
	private var txtGrandTotal: TextView? = null
	private var dialog: Dialog? = null
	private var imgPdfdownload: ImageView? = null
	private var btnworkflow: Button? = null
	private var btnannex_attachment: Button? = null
	private var btnVenderComp: Button? = null
	private var btn_approve_reject: Button? = null
	private val checkType = false
	private val getId: String? = null
	private lateinit var workFlowHistoryResultDtos: List<WorkFlowHistoryResultDto>
	private var venderComparisionResultDtos: List<VenderComparisionResultDto>? = null
	private var selectuploadedFile // PO approved/Reject->Attachment
			: TextView? = null
	private var imgRemove: ImageView? = null

	// private CircleImageView setImageFile;// PO approved/Reject->Attachment
	private var setImageFile // PO approved/Reject->Attachment
			: ImageView? = null
	private var radioButton // PO approved/Reject->Attachment
			: RadioButton? = null
	private var uploadedFile: String? = "" // PO approved/Reject->Attachment
	private var uploadedFilename = "" // PO approved/Reject->Attachment
	private var uploadedFlag = false // PO approved/Reject->Attachment
	private var mCapturedImageFile // PO approved/Reject->Attachment
			: File? = null
	private var capturedImage: Bitmap? = null

	//=========takephoto
	private var userChoosenTask: String? = null
	var isCameraClicked = false
	var isCameraPermissionRequested = false
	private val isBroadCastCalled = false
	private val REQUEST_CAMERA = 0
	private val SELECT_FILE = 1
	private val SELECT_DOC_FILE = 2
	var taskMasterSearch1: TaskMasterSearch1? = null
	private lateinit var poDetailsViewModel: PODetailsViewModel

	private lateinit var binding: ActivityPodetailBinding

	private var pendingCameraAction = false

	private val mediaPermissionLauncher =
		registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { _ ->
			val granted = if (pendingCameraAction) {
				hasCameraPermission(this)
			} else {
				hasGalleryPermission(this)
			}

			if (granted) {
				if (pendingCameraAction) {
					userChoosenTask = "Take Photo"
					startCameraIntentForResult()
				} else {
					userChoosenTask = "Choose from Library"
					openGalleryPicker()
				}
			} else {
				showPermissionsAlert()
			}
		}

	@RequiresApi(Build.VERSION_CODES.N)
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		binding = ActivityPodetailBinding.inflate(layoutInflater)
		setContentView(binding.root)
		val toolbar = findViewById<View>(R.id.toolbar) as Toolbar
		setSupportActionBar(toolbar)
		collapsingToolbarLayout = findViewById<View>(R.id.toolbar_layout) as CollapsingToolbarLayout
		context = this
		val appBarLayout: AppBarLayout = findViewById<View>(R.id.app_bar) as AppBarLayout
		//intent = getIntent()
		taskMasterSearch1 = intent?.getSerializableExtra("taskobj") as? TaskMasterSearch1
		poid = intent.getIntExtra("poid", 0)
		PoRcFlag = intent.getStringExtra("PoRcFlag")
		taskId = intent.getStringExtra("taskId")
		approvalLevel = intent.getStringExtra("ApprovalLevel")
		taskCount = intent.getIntExtra("taskCount", 0)

		if (taskCount != 0) {
			if (taskCount > 1) {
				collapsingToolbarLayout!!.setBackgroundColor(resources.getColor(R.color.header_orange))
				collapsingToolbarLayout!!.setStatusBarScrimColor(resources.getColor(R.color.orange_dark))
				collapsingToolbarLayout!!.setContentScrimColor(resources.getColor(R.color.menu_orange))
			}
			if (PoRcFlag.equals("AMENDED", ignoreCase = true)) {
				collapsingToolbarLayout!!.setBackgroundColor(resources.getColor(R.color.header_orange))
				collapsingToolbarLayout!!.setStatusBarScrimColor(resources.getColor(R.color.orange_dark))
				collapsingToolbarLayout!!.setContentScrimColor(resources.getColor(R.color.menu_orange))
			}
		}
		initView()
		appBarLayout.addOnOffsetChangedListener(object : OnOffsetChangedListener {
			var isShow = true
			var scrollRange = -1
			override fun onOffsetChanged(appBarLayout: AppBarLayout, verticalOffset: Int) {
				if (scrollRange == -1) {
					scrollRange = appBarLayout.totalScrollRange
				}
				if (scrollRange + verticalOffset == 0) {
					try {
						val contractno = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.purchaseOrderNo else viewRCDto!!.rateContractNo
						collapsingToolbarLayout!!.title = contractno
					} catch (e: Exception) {
						e.printStackTrace()
						collapsingToolbarLayout!!.title = "PO Details"
					}
					isShow = true
				} else if (isShow) {
					collapsingToolbarLayout!!.title = " " //carefull there should a space between double quote otherwise it wont work
					isShow = false
				}
			}
		})
		supportActionBar!!.setDisplayHomeAsUpEnabled(true)
		val addPODetailsRepository = AddPODetailsRepository(this!!)
		val viewModelFactory1 = ViewModelProvideFactory(this, addPODetailsRepository)
		poDetailsViewModel = ViewModelProvider(this, viewModelFactory1).get(PODetailsViewModel::class.java)

		// if (!(poid.equals("")) && (poid != null)) {
		if (poid != 0) {
			//Utility.showOverlay(context.getSupportFragmentManager());
			if (PoRcFlag == "RC") {
				val jsonObject = JSONObject()
				try {
					jsonObject.put("body", poid.toString() + "")
					poDetailsViewModel.callRateContractInfo(poid.toString() + "")
					// RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GET_RCPURCHASEORDERINFO, jsonObject, null, null)
				} catch (e: JSONException) {
					e.printStackTrace()
				}
			} else {
				val jsonObject = JSONObject()
				try {
					jsonObject.put("body", poid.toString() + "")
					poDetailsViewModel.callPurchaseOrderInfo(poid.toString() + "")
					// RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETPURCHASEORDERINFO, jsonObject, null, null)
				} catch (e: JSONException) {
					e.printStackTrace()
				}
			}
		}

		poDetailsViewModel.common.observe(this, androidx.lifecycle.Observer { response ->
			when (response) {
				is Resource1.Success -> {
					hideOverlay(this!!.supportFragmentManager)

					if (response.data?.api == ApiRequestReferralCode.GETPURCHASEORDERINFO) {
						val obj = response.data?.searchpo
						if (obj != null) {
							val gson = Gson()
							// viewPodtoresponse1 = gson.fromJson(jobject.toString()/*response_info*/, ViewPodto.class);
							viewPodtoresponse1 = obj as SearchResult//gson.fromJson(obj.toString() /*response_info*/, SearchResult::class.java)
							setDataTofield()

						}
						Log.d("TAG", "onViewCreated: Response $obj")
					} else if (response.data?.api == ApiRequestReferralCode.GET_RCPURCHASEORDERINFO) {
						val obj = response.data?.rcView
						if (obj != null) {
							val gson = Gson()
							viewRCDto = obj as RCViewSearchResult2
							setDataTofield()

						}
						Log.d("TAG", "onViewCreated: Response $obj")
					} else if (response.data?.api == ApiRequestReferralCode.RC_GETPOHISTORYBYID || response.data?.api == ApiRequestReferralCode.GETPOHISTORYBYID) {
						val objarr = response.data?.workflowHistory
						if (objarr != null && objarr.size > 0) {
							workFlowHistoryResultDtos = objarr
							dialogWorkFlowHistoryList(context, workFlowHistoryResultDtos)
						} else {
							showToastOverlay(supportFragmentManager, "No History Available!", R.mipmap.error_icon)
						}
					} else if (response.data?.api == ApiRequestReferralCode.GETVENDERCOMPARISIONFROMPO) {
						val objarr = response.data?.vendorComparision
						if (objarr != null && objarr.size > 0) {
							venderComparisionResultDtos = objarr
							dialogVenderComparisionList(context!!, venderComparisionResultDtos!!)
						}

					} else if (response.data?.api == ApiRequestReferralCode.UPDATE_TASKMASTER) {
						val objarr = response.data?.taskRequest
						if (objarr != null) {

							try {
								uploadedFlag = false
								if (radioButton!!.text.toString().equals("APPROVED", ignoreCase = true)) {
									showToastOverlay(supportFragmentManager, "Purchase order is approved successfully.", R.mipmap.completed)
								} else if (radioButton!!.text.toString().equals("REJECTED FOR CANCEL", ignoreCase = true)) {
									showToastOverlay(supportFragmentManager, "Purchase order is Cancelled successfully.", R.mipmap.completed)
								} else {
									showToastOverlay(supportFragmentManager, "Purchase order is Rejected successfully.", R.mipmap.completed)
								}
								passResponseToFragment()
							} catch (e: Exception) {
								e.printStackTrace()
							}
						}

					} else if (response.data?.api == ApiRequestReferralCode.RC_Task_UPDATE_TASKMASTER) {
						val objarr = response.data?.taskRequest
						if (objarr != null) {

							try {
								uploadedFlag = false
								if (radioButton!!.text.toString().equals("APPROVED", ignoreCase = true)) {
									showToastOverlay(supportFragmentManager, "Rate Contract is approved successfully.", R.mipmap.completed)
								} else if (radioButton!!.text.toString().equals("REJECTED FOR CANCEL", ignoreCase = true)) {
									showToastOverlay(supportFragmentManager, "Rate Contract is Cancelled successfully.", R.mipmap.completed)
								} else {
									showToastOverlay(supportFragmentManager, "Rate Contract is Rejected successfully.", R.mipmap.completed)
								}
								passResponseToFragment()
							} catch (e: Exception) {
								e.printStackTrace()
							}
						}

					} else if (response.data?.api == ApiRequestReferralCode.UPLOAD_PO_IMAGE) {
						val obj = response.data?.fileuploadResponse
						// hideOverlay(this!!.supportFragmentManager)
						Utility.hideImageToastOverlay(this!!.supportFragmentManager)
						if (obj != null) {
							if (obj!!.status.equals("SUCCESS", ignoreCase = true)) {
								Log.d("fileresponse", "fileresponse: Response $obj")
								imgRemove!!.visibility = View.VISIBLE
								Log.d("response", obj.toString())
								taskMasterSearch1!!.uploadFile = obj.filePath

							}

						}

					}
					if (response.data?.api == ApiRequestReferralCode.DELETE_IMAGE) {
						val list = response.data?.boolValue
						var ss = response.data
						Toast.makeText(context, ss.toString(), Toast.LENGTH_SHORT).show()
						taskMasterSearch1!!.uploadFile = ""
						setImageFile!!.setImageResource(R.drawable.no_img_fnd)
						imgRemove!!.visibility = View.GONE

						Log.d("TAG", "isDeleted $list")
					}
				}
				is Resource1.Error -> {
					hideOverlay(this!!.supportFragmentManager)
					ErrorResponseCommonFile(this!!, response.errorData, response.message, this!!.supportFragmentManager)
				}
				is Resource1.Loading -> {
					showOverlay(this!!.supportFragmentManager)
				}
			}
		})
	}

	@SuppressLint("WrongConstant")
	private fun initView() {
		txtTotalExcluding = findViewById<View>(R.id.txtTotalExcluding) as TextView
		txtTotalTaxes = findViewById<View>(R.id.txtTotalTaxes) as TextView
		txtGrandTotal = findViewById<View>(R.id.txtGrandTotal) as TextView
		lblGrandTotal = findViewById<View>(R.id.lblGrandTotal) as TextView
		lbl_order_date = findViewById<View>(R.id.lbl_order_date) as TextView
		lbl_order_type = findViewById<View>(R.id.lbl_order_type) as TextView
		order_no = findViewById<View>(R.id.order_no) as TextView
		txtOrderDate = findViewById<View>(R.id.txtOrderDate) as TextView
		txt_ordertype = findViewById<View>(R.id.txt_ordertype) as TextView
		txt_modeoftermpay = findViewById<View>(R.id.txt_modeoftermpay) as TextView
		txt_deliveryTerm = findViewById<View>(R.id.txt_deliveryTerm) as TextView
		txt_dispatchthrough = findViewById<View>(R.id.txt_dispatchthrough) as TextView
		txt_currency = findViewById<View>(R.id.txt_currency) as TextView
		txt_supply_ref = findViewById<View>(R.id.txt_supply_ref) as TextView
		txt_other_ref = findViewById<View>(R.id.txt_other_ref) as TextView
		txt_term_condition = findViewById<View>(R.id.txt_term_condition) as TextView
		layoutDetails = findViewById<View>(R.id.layoutDetails) as LinearLayout
		layoutbtnVenderComparision = findViewById<View>(R.id.layoutbtnVenderComparision) as LinearLayout
		layoutApr_rej = findViewById<View>(R.id.layoutApr_rej) as LinearLayout
		layout_excudingTaxes = findViewById<View>(R.id.layout_excudingTaxes) as RelativeLayout
		layout_totalTaxes = findViewById<View>(R.id.layout_totalTaxes) as RelativeLayout
		imgPdfdownload = findViewById<View>(R.id.imgPdfdownload) as ImageView
		btn_ship_toaddr = findViewById<View>(R.id.btn_ship_toaddr) as Button
		btn_billtoAddr = findViewById<View>(R.id.btn_billtoAddr) as Button
		btn_supplierAddr = findViewById<View>(R.id.btn_supplierAddr) as Button
		btn_invoice_toAddr = findViewById<View>(R.id.btn_invoice_toAddr) as Button
		btnworkflow = findViewById<View>(R.id.btnworkflow) as Button
		btnannex_attachment = findViewById<View>(R.id.btnannex_attachment) as Button
		btnVenderComp = findViewById<View>(R.id.btnVenderComp) as Button
		btn_approve_reject = findViewById<View>(R.id.btn_approve_reject) as Button
		recycleProductList = findViewById<View>(R.id.recycleProductList) as RecyclerView
		if (approvalLevel == "PO TEAM") {
			layoutApr_rej!!.visibility = View.GONE
		} else {
			layoutApr_rej!!.visibility = View.VISIBLE
		}
		val bounce = AnimationUtils.loadAnimation(context, R.anim.grow_from_top)
		btn_ship_toaddr!!.startAnimation(bounce)
		btn_billtoAddr!!.startAnimation(bounce)
		btn_supplierAddr!!.startAnimation(bounce)
		btn_invoice_toAddr!!.startAnimation(bounce)
		val taskmasterdatas = ArrayList<TaskMasterSearch1>()
		manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
		recycleProductList!!.layoutManager = manager
		setListner1()
		initLayout()
		// getList();
	}

	private fun setListner1() {
		btnworkflow!!.setOnClickListener {
			//final String getId = (viewPodtoresponse1 != null) ? viewPodtoresponse1.getId() : viewRCDto.getId();
			// final boolean checkType = (viewPodtoresponse1 != null) ? true : false;
			//if (!(poid.equals("")) && (poid != null)) {
			if (poid != 0) {
				//  val jsonObject1 = JSONObject()
				try {
					// jsonObject1.put("body", poid)
					if (PoRcFlag == "PO") {
						poDetailsViewModel.callPOHistoryById("" + poid)
						//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, context!!, ApiRequestReferralCode.GETPOHISTORYBYID, "", jsonObject1, null, null)
					} else {
						// RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, context!!, ApiRequestReferralCode.RC_GETPOHISTORYBYID, "", jsonObject1, null, null)
						poDetailsViewModel.callRcHistoryById("" + poid)
					}
				} catch (e: JSONException) {
					e.printStackTrace()
				}
			}
		}
		btnannex_attachment!!.setOnClickListener {
			try {
				if (PoRcFlag == "RC") {
					callAttachmentDialog(null, viewRCDto)
				} else {
					callAttachmentDialog(viewPodtoresponse1, null)
				}
			} catch (e: Exception) {
				e.printStackTrace()
			}
		}
		btnVenderComp!!.setOnClickListener {
			//if (!(poid.equals("")) && (poid != null)) {
			if (poid != 0) {
				val jsonObject1 = JSONObject()
				try {
					jsonObject1.put("body", poid)
					poDetailsViewModel.callVendorComparision("" + poid)
					//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, context!!, ApiRequestReferralCode.GETVENDERCOMPARISIONFROMPO, "", jsonObject1, null, null)
				} catch (e: JSONException) {
					e.printStackTrace()
				}
			}
		}
		btn_approve_reject!!.setOnClickListener { dialogApprovalReject() }
		btn_ship_toaddr!!.setOnClickListener {
			try {
				var Shiptoname = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.shiptoname else viewRCDto!!.shiptoname
				var Shiptoaddressforhistory = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.shiptoaddressforhistory else viewRCDto!!.shiptoaddressforhistory
				var Shiptocontact = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.shiptocontact else viewRCDto!!.shiptocontact
				var Shiptophone = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.shiptophone else viewRCDto!!.shiptophone
				var Shiptoemail = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.shiptoemail else viewRCDto!!.shiptoemail
				Shiptoname = Shiptoname ?: ""
				Shiptoaddressforhistory = Shiptoaddressforhistory ?: ""
				Shiptocontact = Shiptocontact ?: ""
				Shiptophone = Shiptophone ?: ""
				Shiptoemail = Shiptoemail ?: ""
				var contact: Spanned
				val address = """
                    $Shiptoname
                    $Shiptoaddressforhistory
                    Contact Name: $Shiptocontact
                    Phone No: $Shiptophone
                    Email: $Shiptoemail
                    
                    """.trimIndent()
				dialogShowAddress("SHIP TO ADDRESS", address, false)
			} catch (e: Exception) {
				e.printStackTrace()
			}
		}
		btn_billtoAddr!!.setOnClickListener {
			try {
				var Billtoname = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.billtoname else viewRCDto!!.billtoname
				var getBilltoaddressforhistory = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.billtoaddressforhistory else viewRCDto!!.billtoaddressforhistory
				var Billtocontact = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.billtocontact else viewRCDto!!.billtocontact
				var Billtoemail = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.billtoemail else viewRCDto!!.billtoemail
				var Billtophone = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.billtophone else viewRCDto!!.billtophone
				var getBilltogstin = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.billtogstin else viewRCDto!!.billtogstin
				Billtoname = Billtoname ?: ""
				getBilltoaddressforhistory = getBilltoaddressforhistory ?: ""
				Billtocontact = Billtocontact ?: ""
				Billtoemail = Billtoemail ?: ""
				Billtophone = Billtophone ?: ""
				getBilltogstin = getBilltogstin ?: ""
				val address = """
                    $Billtoname
                    $getBilltoaddressforhistory
                    Contact Name: $Billtocontact
                    Phone No: $Billtophone
                    Email: $Billtoemail
                    GST No: $getBilltogstin
                    
                    """.trimIndent()
				dialogShowAddress("BILL TO ADDRESS", address, false)
			} catch (e: Exception) {
				e.printStackTrace()
			}
		}
		btn_supplierAddr!!.setOnClickListener {
			try {
				var Suppliernameforhistory = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.suppliernameforhistory else viewRCDto!!.suppliernameforhistory
				var Supplieraddress = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.supplieraddress else viewRCDto!!.supplieraddress
				var suppContactPerson = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.suppliercontact else viewRCDto!!.suppliercontact
				var suppEmail = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.supplieremail else viewRCDto!!.supplieremail
				var billFromGstNo = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.billFromGstNo else viewRCDto!!.billFromGstNo
				var suppPhoneNo = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.supplierphone else viewRCDto!!.supplierphone
				Suppliernameforhistory = Suppliernameforhistory ?: ""
				Supplieraddress = Supplieraddress ?: ""
				//                    suppLandmark =  (suppLandmark!= null) ? suppLandmark : "";
				suppContactPerson = suppContactPerson ?: ""
				suppEmail = suppEmail ?: ""
				suppPhoneNo = suppPhoneNo ?: ""
				billFromGstNo = billFromGstNo ?: ""
				val address = """
                    $Suppliernameforhistory
                    $Supplieraddress
                    Phone No: $suppPhoneNo
                    Contact Name: $suppContactPerson
                    Email: $suppEmail
                    GST No: $billFromGstNo
                    
                    """.trimIndent()
				dialogShowAddress("SUPPLIER ADDRESS", address, false)
			} catch (e: Exception) {
				e.printStackTrace()
			}
		}
		btn_invoice_toAddr!!.setOnClickListener {
			try {
				val invoiceName = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.invoicetoname else viewRCDto!!.invoicetoname
				val Invoicetoaddressforhistory = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.invoicetoaddressforhistory else viewRCDto!!.invoicetoaddressforhistory
				var buyContactPerson = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.buyContactPerson else viewRCDto!!.buyContactPerson
				var buyMobNo = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.buyMobNo else viewRCDto!!.buyMobNo
				var buyEmail = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.buyEmail else viewRCDto!!.buyEmail
				buyContactPerson = buyContactPerson ?: ""
				buyMobNo = buyMobNo ?: ""
				buyEmail = buyEmail ?: ""
				val address = """
                    $invoiceName
                    $Invoicetoaddressforhistory
                    Contact Name: $buyContactPerson
                    Phone No: $buyMobNo
                    Email: $buyEmail
                    
                    """.trimIndent()
				dialogShowAddress("INVOICE ADDRESS", address, false)
			} catch (e: Exception) {
				e.printStackTrace()
			}
		}
		imgPdfdownload!!.setOnClickListener {
			try {
				dialogShowAddress("Alert", "Do you want to View the PDF ?", true)
			} catch (e: Exception) {
				e.printStackTrace()
			}
		}
	}

	private fun dialogApprovalReject() {
		dialog = Dialog(context!!, R.style.Theme_Dialog)
		//final TaskMasterSearch1 masterSearch1 = (TaskMasterSearch1) masterSearch;
		dialog!!.setTitle("Title...")
		dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
		val inflater = getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
		val v = inflater.inflate(R.layout.custom_dialog1, null)
		dialog!!.setContentView(v)
		// set the custom dialog components - text, image and button
		val rdioGroup = dialog!!.findViewById<View>(R.id.rdioGroup) as RadioGroup
		val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as TextView
		val txttitleapprovalstatus = dialog!!.findViewById<View>(R.id.txttitleapprovalstatus) as TextView
		val txt_nodata = dialog!!.findViewById<View>(R.id.txt_nodata) as TextView
		val edt_remarks = dialog!!.findViewById<View>(R.id.edt_remarks) as EditText
		selectuploadedFile = dialog!!.findViewById<View>(R.id.selectuploadedFile) as TextView
		imgRemove = dialog!!.findViewById<View>(R.id.imgRemove) as ImageView
		setImageFile = dialog!!.findViewById<View>(R.id.setuploadedFile) as ImageView
		txt_nodata.text = "APPROVAL STATUS"
		txttitleapprovalstatus.visibility = View.GONE
		val btnSubmit = dialog!!.findViewById<View>(R.id.btnSubmit) as Button
		val btnCancel = dialog!!.findViewById<View>(R.id.btnCancel) as Button
		btnSubmit.setOnClickListener {
			if (!edt_remarks.text.toString().equals("", ignoreCase = true)) {
				val selectedId = rdioGroup.checkedRadioButtonId
				radioButton = dialog!!.findViewById<View>(selectedId) as RadioButton
				if (taskMasterSearch1!!.poRcFlag != null) {
					taskMasterSearch1!!.remark = edt_remarks.text.toString()
					var status = ""
					if (radioButton!!.text.toString().equals("APPROVED", ignoreCase = true)) {
						status = "APPROVED"
					} else if (radioButton!!.text.toString().equals("REJECTED FOR AMENDMENT", ignoreCase = true)) {
						status = "REJECTED"
					} else if (radioButton!!.text.toString().equals("REJECTED FOR CANCEL", ignoreCase = true)) {
						status = "CANCELLED"
					}
					taskMasterSearch1!!.approvalStatus = status
					val gson = Gson()
					try {
						if (PoRcFlag == "RC") {
							taskMasterSearch1!!.rcId = taskMasterSearch1!!.poId!!
							taskMasterSearch1!!.poId = null
							taskMasterSearch1!!.purchaseOrderNo = null
							poDetailsViewModel.callUpdateRCTask(taskMasterSearch1!!)
							//val json = gson.toJson(taskMasterSearch1)
							//val jsonObject = JSONObject(json)
							//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.RC_Task_UPDATE_TASKMASTER, "", jsonObject, null, null)
						} else { //PO and amend
							//val json = gson.toJson(taskMasterSearch1)
							//val jsonObject = JSONObject(json)
							poDetailsViewModel.callUpdatePoTask(taskMasterSearch1!!)
							//RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.POST, context!!, ApiRequestReferralCode.UPDATE_TASKMASTER, "", jsonObject, null, null)

						}
					} catch (e: Exception) {
						e.printStackTrace()
					}
				}
			} else {
				edt_remarks.error = "Enter Remarks"
			}
		}
		imgRemove!!.setOnClickListener {
			if (taskMasterSearch1!!.uploadFile != null && !taskMasterSearch1!!.uploadFile.equals("", ignoreCase = true)) {
				//val urtArr = ApiConstant.uRL.split(":").toTypedArray()
				//val fullurl = urtArr[0] + ":" + urtArr[1] + taskMasterSearch1!!.uploadFile
				//poDetailsViewModel.DeleteFile(fullurl.trim { it <= ' ' })
				Toast.makeText(context, "File Removed", Toast.LENGTH_SHORT).show()
				taskMasterSearch1!!.uploadFile = ""
				setImageFile!!.setImageResource(R.drawable.no_img_fnd)
				imgRemove!!.visibility = View.GONE

			}
		}
		txtCross.setOnClickListener { dialog!!.dismiss() }
		setImageFile!!.setOnClickListener { selectImage() }
		selectuploadedFile!!.setOnClickListener {
			handleTaskWithUserPermission(CAMERA_REQUES_CODE)
			//selectImage();
		}
		btnCancel.setOnClickListener { dialog!!.dismiss() }
		dialog!!.show()
	}

	@RequiresApi(api = Build.VERSION_CODES.N)
	fun setDataTofield() {
		//lblTotalExcluding layout_grand_totoal,layout_totalTaxes
		//List<ProductDetailsList> productDetailsLists;
		val rcproductDetailsLists: List<RcProductDetailsList1>
		val bottom_up = AnimationUtils.loadAnimation(context, R.anim.slide_up_layout)
		val getId = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.entityId.toString() + "" else viewRCDto!!.entityId.toString() + ""
		val totalWithoutTaxes = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.totalWithoutTaxes else viewRCDto!!.totalWithoutTaxes
		val totalTaxes = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.totalTaxes else viewRCDto!!.totalTaxes
		val trandTotal = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.grandTotal else viewRCDto!!.maxLimit
		val purchaseOrderNo = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.purchaseOrderNo else viewRCDto!!.rateContractNo
		val orderDate = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.orderDate else viewRCDto!!.contractDate
		val orderType = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.orderType else viewRCDto!!.contractType
		val modeOfPayment = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.modeOfPayment else viewRCDto!!.modeOfPayment
		val deliveryTerm = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.deliveryTerm else viewRCDto!!.deliveryTerm
		val dispatchThrough = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.dispatchThrough else viewRCDto!!.dispatchThrough
		val currency = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.currency else viewRCDto!!.currency
		val suppliersReference = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.suppliersReference else viewRCDto!!.suppliersReference
		val otherReference = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.currency else viewRCDto!!.otherReference
		val suppState = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.suppState else viewRCDto!!.suppState
		val buyBillToState = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.buyBillToState else viewRCDto!!.buyBillToState
		val term_condition = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.termsConditions else viewRCDto!!.termsConditions
		val currencySymbol = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.currencySymbol else viewRCDto!!.currencySymbol
		if (PoRcFlag == "RC") {
			lblGrandTotal!!.text = "Max Limit"
			layout_excudingTaxes!!.visibility = View.GONE
			layout_totalTaxes!!.visibility = View.GONE
			layoutbtnVenderComparision!!.visibility = View.GONE //vender comapision happen only in PO
			lbl_order_type!!.text = "Contract Type"
			lbl_order_date!!.text = "Contract Date"
		} else {
			lblGrandTotal!!.text = "Grand Total"
			layout_excudingTaxes!!.visibility = View.VISIBLE
			layout_totalTaxes!!.visibility = View.VISIBLE
			layoutbtnVenderComparision!!.visibility = View.VISIBLE
			lbl_order_type!!.text = "Order Type"
			lbl_order_date!!.text = "Order date"
		}
		layoutDetails!!.startAnimation(bottom_up)
		if (currencySymbol != null) {
			/*if (currency.equalsIgnoreCase("INR") || currency.equalsIgnoreCase("USD")) {*/
			txtTotalExcluding!!.text = currencySymbol + " " + valueSeparater(BigDecimal(String.format("%.2f", totalWithoutTaxes)))
			txtTotalTaxes!!.text = currencySymbol + " " + valueSeparater(BigDecimal(String.format("%.2f", totalTaxes)))
			//txtGrandTotal.setText(currencySymbol + " " + new BigDecimal(String.format("%.2f", trandTotal)));
			txtGrandTotal!!.text = currencySymbol + " " + valueSeparater(BigDecimal(String.format("%.2f", trandTotal))) + ""
			val formatter = DecimalFormat("#,###,###")
			val yourFormattedString = formatter.format(100000)
			/* } else if (currency.contains("EUR")) {
				 txtTotalExcluding.setText("€ " + String.valueOf(new BigDecimal(String.format("%.2f", totalWithoutTaxes))));
				 txtTotalTaxes.setText("€ " + String.valueOf(new BigDecimal(String.format("%.2f", totalTaxes))));
				 txtGrandTotal.setText("€ " + new BigDecimal(String.format("%.2f", trandTotal)));
			 }*/
		} else {
			txtTotalExcluding!!.text = "" + valueSeparater(BigDecimal(String.format("%.2f", totalWithoutTaxes)))
			txtTotalTaxes!!.text = "" + valueSeparater(BigDecimal(String.format("%.2f", totalTaxes)))
			txtGrandTotal!!.text = "" + valueSeparater(BigDecimal(String.format("%.2f", trandTotal)))
		}
		order_no!!.text = purchaseOrderNo
		txtOrderDate!!.text = longToString(orderDate) //need to change lable in RC view
		txt_ordertype!!.text = orderType //need to change lable in RC view
		txt_modeoftermpay!!.text = modeOfPayment
		txt_deliveryTerm!!.text = deliveryTerm
		txt_dispatchthrough!!.text = dispatchThrough
		txt_currency!!.text = currency
		txt_supply_ref!!.text = suppliersReference
		txt_other_ref!!.text = otherReference
		txt_term_condition!!.text = term_condition
		if (viewPodtoresponse1 != null) {
			productDetailsLists = viewPodtoresponse1!!.productDetailsList
			mAdapter = POProductListAdapter(context!!, productDetailsLists!!, 0, suppState, buyBillToState)
		} else {
			rcproductDetailsLists = viewRCDto!!.rcproductDetailsList
			mAdapter = POProductListAdapter(context!!, rcproductDetailsLists, suppState, buyBillToState)
		}
		recycleProductList!!.adapter = mAdapter
		mAdapter!!.notifyDataSetChanged()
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
		recycleProductList!!.layoutAnimation = controller
	}

	override fun onOptionsItemSelected(item: MenuItem): Boolean {
		when (item.itemId) {
			android.R.id.home -> {
				finish()
				return true
			}
		}
		return super.onOptionsItemSelected(item)
	}

	//ViewRCDto viewRCDto;
	var viewRCDto: RCViewSearchResult2? = null

	// ViewPodto viewPodtoresponse1;
	var viewPodtoresponse1: SearchResult? = null
	var workFlowHistoryDto: WorkFlowHistoryDto? = null
	var venderComparisionDto: VenderComparisionDto? = null
	var venderComparisionList: List<VenderComparisionResultDto> = ArrayList()

	@RequiresApi(api = Build.VERSION_CODES.N)
	override fun onSuccessResponse(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?) {
		when (api) {
			ApiRequestReferralCode.DELETE_IMAGE -> {
				val ss = response_info
				Toast.makeText(context, response_info, Toast.LENGTH_SHORT).show()
				taskMasterSearch1!!.uploadFile = ""
				setImageFile!!.setImageResource(R.drawable.no_img_fnd)
				imgRemove!!.visibility = View.GONE
			}
			ApiRequestReferralCode.UPLOAD_PO_IMAGE -> try {
				if (jobject!!.getString("status").equals("SUCCESS", ignoreCase = true)) {
					imgRemove!!.visibility = View.VISIBLE
					Log.d("response", jobject.toString())
					taskMasterSearch1!!.uploadFile = jobject.getString("filePath")
					//   {"fileName":"5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","filePath":"\/uploadFile\/ticktaskupload\/5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","status":"SUCCESS"}
				}
			} catch (e: JSONException) {
				e.printStackTrace()
			}
			else -> {}
		}
	}

	private fun passResponseToFragment() {
		Handler().postDelayed({
			intent!!.putExtra("result", "ok")
			setResult(RESULT_OK, intent)
			finish()
		}, 2000)
	}

	override fun onErrorResponse(api: ApiRequestReferralCode?, error: String?, fragmentCommunicator: OnFragmentCommunicator?) {
		when (api) {
			ApiRequestReferralCode.GET_RCPURCHASEORDERINFO -> showToastOverlay(supportFragmentManager, error, R.mipmap.error_icon)
			ApiRequestReferralCode.GETPURCHASEORDERINFO -> showToastOverlay(supportFragmentManager, error, R.mipmap.error_icon)
			else -> showToastOverlay(supportFragmentManager, error, R.mipmap.error_icon)
		}
	}

	private fun dialogShowAddress(address_title: String, address: String, isInfopopup: Boolean) { //this pop up use for show address and inform user before download pdf
		// custom dialog
		dialog = Dialog(context!!, R.style.Theme_Dialog)
		// dialog.setTitle("Title...");
		dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
		val inflater = getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
		val v = inflater.inflate(R.layout.dialog_show_address, null)
		dialog!!.setContentView(v)
		val title = dialog!!.findViewById<View>(R.id.title) as TextView
		val txtAddress = dialog!!.findViewById<View>(R.id.txtAddress) as TextView
		val btnSubmit = dialog!!.findViewById<View>(R.id.btnSubmit) as Button
		val btnCancel = dialog!!.findViewById<View>(R.id.btnCancel) as Button
		title.text = address_title
		txtAddress.text = address
		if (!isInfopopup) {
			btnSubmit.visibility = View.GONE
		} else {
			btnSubmit.visibility = View.VISIBLE
		}
		btnSubmit.setOnClickListener {
			try {
				val getId = if (viewPodtoresponse1 != null) viewPodtoresponse1!!.entityId.toString() + "" else viewRCDto!!.entityId.toString() + ""
				if (PoRcFlag == "RC") {
					GeneratePdf_RC()
				} else {
					GeneratePdf()
				}
			} catch (e: Exception) {
				e.printStackTrace()
			}
			dialog!!.dismiss()
		}
		btnCancel.setOnClickListener { dialog!!.dismiss() }
		dialog!!.show()
	}

	private fun GeneratePdf() {

		showOverlay(supportFragmentManager)
		val isCreates1 = ProductListAllPDF.instance.createPDF(context!!, "pdfname", viewPodtoresponse1!!)
		Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
		hideOverlay(supportFragmentManager)
		Thread {
			if (isCreates1) {
				viewPdf()
			}
		}.start()
	}

	private fun GeneratePdf_RC() {
		Thread {
			showOverlay(supportFragmentManager)
			val isCreates1 = ProductListAllPDF.instance.createPDFRC(context!!, "pdfname", viewRCDto)
			Log.i("POApprovalTasklFragment", "pdf is Created $isCreates1")
			hideOverlay(supportFragmentManager)
			if (isCreates1) {
				viewPdf()
			}
		}.start()
	}

	private fun viewPdf() {
		try {

			// String dir = Environment.getExternalStorageDirectory().getAbsolutePath()+"/ss";
			val dir = File(context!!.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss")
			//File dir = new File(context.getDir(Environment.DIRECTORY_DOCUMENTS , Context.MODE_PRIVATE), "ss");
			val myFile = File(dir, "pdfname.pdf")
			val intent = Intent(Intent.ACTION_VIEW)
			val apkURI = FileProvider.getUriForFile(context!!, context!!.applicationContext.packageName + ".provider", myFile /*myFile*/)
			intent.setDataAndType(apkURI, "application/pdf")
			intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
			intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
			try {
				startActivity(intent)
			} catch (e: ActivityNotFoundException) {
				Toast.makeText(context, "No Application Available to View PDF", Toast.LENGTH_SHORT).show()
			}

			/*String url  ="/storage/emulated/0/Android/data/com.aurionpro.gsg_ipms/files/Documents/ss/pdfname.pdf";
                        Intent i = new Intent(context, PODetailActivity.class);
                        i.putExtra("URL", url);
                        startActivity(i);*/
		} catch (e: Exception) {
			Log.v("error", e.message.toString())
			//java.lang.IllegalArgumentException: Failed to find configured root that contains /data/data/com.aurionpro.gsg_ipms/app_Pictures/SIAS/REPORT_PRODUCT/myname1.pdf
		}
	}

	private fun callAttachmentDialog(viewPodto: SearchResult?, viewRCDto: RCViewSearchResult2?) {
		dialogAnaxtureAttachment_new(context!!, viewPodto, viewRCDto, object : AttachmentEventListner {
			override fun onAttachmentEvent(url: String?, attachmentName: String?) {
				Log.e("URL ATTACH",url.toString());
				val i = Intent(context, AttachmentActivity::class.java)
				i.putExtra("URL", url)
				startActivity(i)
			}

			override fun onViewWorkFlow(id: String?, type: String?) {}
			override fun onVenderComparision(id: String?, type: String?) {}
		})
	}

	// ==================== UPDATED ANDROID 13–16 PERMISSIONS ====================

	private fun hasCameraPermission(ctx: Context): Boolean {
		val cam = ContextCompat.checkSelfPermission(ctx, Manifest.permission.CAMERA) ==
				PackageManager.PERMISSION_GRANTED
		return if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {
			cam && ContextCompat.checkSelfPermission(ctx, Manifest.permission.WRITE_EXTERNAL_STORAGE) ==
					PackageManager.PERMISSION_GRANTED
		} else {
			cam
		}
	}

	private fun hasGalleryPermission(ctx: Context): Boolean {
		return when {
			Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE -> { // Android 14–16
				ContextCompat.checkSelfPermission(ctx, Manifest.permission.READ_MEDIA_IMAGES) ==
						PackageManager.PERMISSION_GRANTED ||
						ContextCompat.checkSelfPermission(ctx, Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED) ==
						PackageManager.PERMISSION_GRANTED
			}
			Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU -> { // Android 13
				ContextCompat.checkSelfPermission(ctx, Manifest.permission.READ_MEDIA_IMAGES) ==
						PackageManager.PERMISSION_GRANTED
			}
			else -> {
				ContextCompat.checkSelfPermission(ctx, Manifest.permission.READ_EXTERNAL_STORAGE) ==
						PackageManager.PERMISSION_GRANTED
			}
		}
	}

	private fun openGalleryPicker() {
		try {
			val i = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
			startActivityForResult(i, GALLERY_IMAGE_REQUEST_CODE)
		} catch (e: Exception) {
			e.printStackTrace()
		}
	}

	private fun copyUriToCacheFile(uri: Uri, fileName: String): File? {
		return try {
			val tempFile = File(cacheDir, fileName)
			contentResolver.openInputStream(uri)?.use { input ->
				FileOutputStream(tempFile).use { output ->
					input.copyTo(output)
				}
			}
			tempFile
		} catch (e: Exception) {
			e.printStackTrace()
			null
		}
	}

	private fun selectImage() {
		val items = arrayOf<CharSequence>("Take Photo", "Choose from Library", "Cancel")
		val builder = AlertDialog.Builder(this)
		builder.setTitle("Add Photo!")
		builder.setItems(items) { dialog, item ->
			when (items[item]) {
				"Take Photo" -> {
					pendingCameraAction = true
					if (hasCameraPermission(this)) {
						userChoosenTask = "Take Photo"
						startCameraIntentForResult()
					} else {
						val perms = if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {
							arrayOf(Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE)
						} else {
							arrayOf(Manifest.permission.CAMERA)
						}
						mediaPermissionLauncher.launch(perms)
					}
				}
				"Choose from Library" -> {
					pendingCameraAction = false
					if (hasGalleryPermission(this)) {
						userChoosenTask = "Choose from Library"
						openGalleryPicker()
					} else {
						val perms = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
							arrayOf(Manifest.permission.READ_MEDIA_IMAGES)
						} else {
							arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
						}
						mediaPermissionLauncher.launch(perms)
					}
				}
				else -> dialog.dismiss()
			}
		}
		builder.show()
	}

	private fun showPermissionsAlert() {
		val builder = androidx.appcompat.app.AlertDialog.Builder(this)
		builder.setTitle("Permissions required!")
			.setMessage("Camera needs few permissions to work properly. Grant them in settings.")
			.setPositiveButton("GOTO SETTINGS") { dialog, which -> openSettings(this) }
			.setNegativeButton("CANCEL") { dialog, which -> }.show()
	}

	///=======================================start===============================================================>
	private fun startCameraIntentForResult() {
		// Clean up last time's image
		imageUri = null
		val takePictureIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
		try {
			val values = ContentValues()
			values.put(MediaStore.Images.Media.TITLE, "New Picture")
			values.put(MediaStore.Images.Media.DESCRIPTION, "From Camera")
			imageUri = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
			if (imageUri != null) {
				imageStoragePath = imageUri!!.path
			}
			takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri)
			takePictureIntent.putExtra("android.intent.extras.CAMERA_FACING", 1)
			takePictureIntent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION or Intent.FLAG_GRANT_READ_URI_PERMISSION)
			startActivityForResult(takePictureIntent, CAMERA_CAPTURE_IMAGE_REQUEST_CODE)
		} catch (e: ActivityNotFoundException) {
			Toast.makeText(this, "No Camera App Found", Toast.LENGTH_SHORT).show()
		} catch (e: Exception) {
			e.printStackTrace()
		}
	}

	private fun captureImage() {
		mCapturedImageFile = getOutputMediaFile(FileColumns.MEDIA_TYPE_IMAGE)
		val fileUri = getOutputMediaFileUri(mCapturedImageFile)
		if (fileUri != null) {
			val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
			val resInfoList = context!!.packageManager.queryIntentActivities(
				intent,
				PackageManager.MATCH_DEFAULT_ONLY
			)
			for (resolveInfo in resInfoList) {
				val packageName = resolveInfo.activityInfo.packageName
				context!!.grantUriPermission(
					packageName, fileUri,
					Intent.FLAG_GRANT_WRITE_URI_PERMISSION or Intent.FLAG_GRANT_READ_URI_PERMISSION
				)
			}
			intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri)
			startActivityForResult(intent, CAMERA_CAPTURE_IMAGE_REQUEST_CODE)
		}
	}

	fun getOutputMediaFileUri(mediaFile: File?): Uri? {
		//		return Uri.fromFile(getOutputMediaFile(type));
		return if (mediaFile != null) {
			FileProvider.getUriForFile(context!!, APPLICATION_ID + ".provider", mediaFile)
		} else null
	}

	private fun openDocPicker() {
		try {
			val intent = Intent()
			intent.type = "*/*"
			intent.action = Intent.ACTION_GET_CONTENT
			startActivityForResult(Intent.createChooser(intent, "Select File"), SELECT_DOC_FILE)
		} catch (e: Exception) {
			e.printStackTrace()
		}
	}

	private fun handleTaskWithUserPermission(requestCode: Int) {
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
			openDocPicker()
			return
		}
		DangerousPermissionUtils.getPermission(context!!, arrayOf(Manifest.permission.CAMERA, Manifest.permission.READ_EXTERNAL_STORAGE), requestCode)
			.enqueue(object : DangerousPermResponseCallBack {
				override fun onComplete(permissionResponse: DangerousPermissionResponse?) {
					if (permissionResponse != null) {
						if (permissionResponse.isGranted) {
							if (permissionResponse.requestCode == CAMERA_REQUES_CODE) {
								if (ActivityCompat.checkSelfPermission(
										context!!,
										Manifest.permission.CAMERA
									) != PackageManager.PERMISSION_GRANTED
									&& ActivityCompat.checkSelfPermission(
										context!!,
										Manifest.permission.READ_EXTERNAL_STORAGE
									) != PackageManager.PERMISSION_GRANTED
								) {
									return
								}
								openDocPicker()
							}
						}
					}
				}
			})
	}

	override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
		super.onActivityResult(requestCode, resultCode, data)
		if (requestCode == SELECT_DOC_FILE && resultCode == RESULT_OK && null != data) {
			try {
				val docUri = data.data ?: return
				val byteArray1 = contentResolver.openInputStream(docUri)?.use { it.readBytes() } ?: ByteArray(0)
				uploadedFile = Base64.encodeToString(byteArray1, Base64.DEFAULT)
				if (uploadedFile !== "" && uploadedFile != null) {
					uploadedFilename = getImgFname(docUri.path.toString(), "unknow_file.pdf") //Utility.getUniqueTag() + ".pdf";
					uploadedFlag = true
					selectuploadedFile!!.text = ""
					selectuploadedFile!!.text = uploadedFilename
					setImageFile!!.setImageResource(R.mipmap.ic_launcher)
				}
			} catch (e: Exception) {
				e.printStackTrace()
			}
		} else if (requestCode == GALLERY_IMAGE_REQUEST_CODE /*RESULT_LOAD_IMAGE*/ && resultCode == RESULT_OK && null != data) {
			try {
				val selectedImage = data.data ?: return
				val file = copyUriToCacheFile(selectedImage, "gallery_${System.currentTimeMillis()}.jpg") ?: return
				val options = BitmapFactory.Options()
				options.inSampleSize = 8
				capturedImage = BitmapFactory.decodeFile(file.absolutePath, options)
				try {
					val ei = ExifInterface(file.absolutePath)
					val orientation = ei.getAttributeInt(
						ExifInterface.TAG_ORIENTATION,
						ExifInterface.ORIENTATION_NORMAL
					)
					when (orientation) {
						ExifInterface.ORIENTATION_ROTATE_90 -> capturedImage = rotateImageIfRequired(context, capturedImage, selectedImage)
						ExifInterface.ORIENTATION_ROTATE_180 -> capturedImage = rotateImageIfRequired(context, capturedImage, selectedImage)
					}
				} catch (e: Exception) {
				}
				if (capturedImage != null) {
					poDetailsViewModel.FileUploadAPI1("poimage", file)
					//UploadImageVolleyRequest.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.UPLOAD_PO_IMAGE, capturedImage!!, null, null)
					profileImageSetting(capturedImage!!, file.name)
				}
			} catch (e: Exception) {
				e.printStackTrace()
			}
		} else if (requestCode == CAMERA_CAPTURE_IMAGE_REQUEST_CODE) {
			if (resultCode == RESULT_OK) {
				tryReloadAndDetectInImage()
				//  previewCapturedImage();
			} else if (resultCode == RESULT_CANCELED) {
				Toast.makeText(context, "User cancelled image capture", Toast.LENGTH_SHORT).show()
			} else {
				Toast.makeText(context, "Sorry! Failed to capture image", Toast.LENGTH_SHORT).show()
			}
		}
	}

	private var imageUri: Uri? = null
	private val newFile: File? = null
	var isLandScape = false
	private fun tryReloadAndDetectInImage() {
		try {
			val uri = imageUri ?: return
			val oldfile = copyUriToCacheFile(uri, "camera_${System.currentTimeMillis()}.jpg") ?: return
			val imageBitmap: Bitmap = if (Build.VERSION.SDK_INT < 29) {
				MediaStore.Images.Media.getBitmap(contentResolver, uri)
			} else {
				val source = ImageDecoder.createSource(contentResolver, uri)
				ImageDecoder.decodeBitmap(source) { decoder, _, _ ->
					decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
				}
			}

			// Get the dimensions of the View
			val targetWidth = if (isLandScape) 640 else 480
			val maxHeight = if (isLandScape) 480 else 640

			// Determine how much to scale down the image
			val scaleFactor = Math.max(
				imageBitmap.width.toFloat() / targetWidth.toFloat(),
				imageBitmap.height.toFloat() / maxHeight.toFloat()
			)
			val resizedBitmap = Bitmap.createScaledBitmap(
				imageBitmap,
				(imageBitmap.width / scaleFactor).toInt().coerceAtLeast(1),
				(imageBitmap.height / scaleFactor).toInt().coerceAtLeast(1),
				true
			)
			poDetailsViewModel.FileUploadAPI1("poimage", oldfile)
			//UploadImageVolleyRequest.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.UPLOAD_PO_IMAGE, resizedBitmap, null, null)
			setImageFile!!.setImageBitmap(null)
			setImageFile!!.setImageBitmap(resizedBitmap)
		} catch (e: IOException) {
			Log.e("ERROR", "Error retrieving saved image")
		}
	}

	private fun profileImageSetting(captured_img_bitMap: Bitmap, path: String) {
		uploadedFile = BitMapToString(captured_img_bitMap)
		if (uploadedFile !== "" && uploadedFile != null) {
			uploadedFlag = true
			uploadedFilename = if (userChoosenTask.equals("Choose from Library", ignoreCase = true)) {
				uniqueTag + ".jpg"
			} else {
				getImgFname(path, "unknow_file.jpg")
			}
			setImageFile!!.setImageBitmap(null)
			setImageFile!!.setImageBitmap(captured_img_bitMap)
			selectuploadedFile!!.text = "select Doc file"
		}
	}

	fun BitMapToString(bitmap: Bitmap): String {
		try {
			val baos = ByteArrayOutputStream()
			bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos)
			//bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos);
			val b = baos.toByteArray()
			return Base64.encodeToString(b, Base64.DEFAULT)
		} catch (e: Exception) {
		}
		return "null"
	}

	private fun getImgFname(url: String, defaultFileName: String): String {
		var filename = defaultFileName
		try {
			//|  /storage/emulated/0/Documents/catch22.pdf
			val strArr = url.split("/").toTypedArray()
			filename = strArr[strArr.size - 1]
		} catch (e: Exception) {
			e.printStackTrace()
		}
		return filename
	} ///======================================================================================================>

	companion object {
		private const val CAMERA_REQUES_CODE = 101
		private const val RESULT_LOAD_IMAGE = 1
		private const val CAMERA_CAPTURE_IMAGE_REQUEST_CODE = 100
		private var imageStoragePath: String? = null
		private fun getOutputMediaFile(type: Int): File? {
			val mediaStorageDir = File(
				Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES),
				Constant.IMAGE_DIRECTORY_NAME
			)
			if (!mediaStorageDir.exists()) {
				if (!mediaStorageDir.mkdirs()) {
					Log.d(Constant.IMAGE_DIRECTORY_NAME, "Oops! Failed create " + Constant.IMAGE_DIRECTORY_NAME + " directory")
					return null
				}
			}
			val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
			val mediaFile: File
			mediaFile = if (type == FileColumns.MEDIA_TYPE_IMAGE) {
				File(mediaStorageDir.path + File.separator + "IMG_" + timeStamp + ".jpg")
			} else {
				return null
			}
			return mediaFile
		}

		private fun rotateImageIfRequired(context: Context?, img: Bitmap?, selectedImage: Uri?): Bitmap? {
			val rotation = getRotation(context, selectedImage)
			return if (rotation != 0 && img != null) {
				val matrix = Matrix()
				matrix.postRotate(rotation.toFloat())
				val rotatedImg = Bitmap.createBitmap(img, 0, 0, img.width, img.height, matrix, true)
				img.recycle()
				rotatedImg
			} else {
				img
			}
		}

		@Throws(Exception::class)
		fun loadFileAsBytesArray(fileName: String?): ByteArray {
			val file = File(fileName)
			val length = file.length().toInt()
			val reader = BufferedInputStream(FileInputStream(file))
			val bytes = ByteArray(length)
			reader.read(bytes, 0, length)
			reader.close()
			return bytes
		}

		private fun getRotation(context: Context?, selectedImage: Uri?): Int {
			var rotation = 0
			try {
				val content = context?.contentResolver ?: return 0
				val mediaCursor = content.query(
					MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
					arrayOf("orientation", "date_added"),
					null,
					null,
					"date_added desc"
				)
				mediaCursor?.use {
					if (it.moveToFirst()) {
						rotation = it.getInt(0)
					}
				}
			} catch (e: Exception) {
				e.printStackTrace()
			}
			return rotation
		}
	}
}