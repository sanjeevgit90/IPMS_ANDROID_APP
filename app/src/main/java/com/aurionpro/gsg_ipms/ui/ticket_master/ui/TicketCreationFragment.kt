package com.aurionpro.gsg_ipms.ui.ticket_master.ui

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.database.Cursor
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.text.TextUtils
import android.util.Log
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.View.*
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.AdapterView.OnItemClickListener
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter.SpinnerAdapter1
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentTicketCreationBinding
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.permission.DangerousPermResponseCallBack
import com.aurionpro.gsg_ipms.permission.DangerousPermissionResponse
import com.aurionpro.gsg_ipms.permission.DangerousPermissionUtils
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.TicketCreationResponse
import com.aurionpro.gsg_ipms.ui.ticket_master.repository.AddTicketRepository
import com.aurionpro.gsg_ipms.ui.ticket_master.viewmodel.TicketCreationViewModel
import com.aurionpro.gsg_ipms.ui.ticket_master.viewmodel.ViewModelProviderFactory
import com.aurionpro.gsg_ipms.util.FontSelection
import com.aurionpro.gsg_ipms.utility.Resource
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.hideSoftKeyboard
import com.aurionpro.gsg_ipms.utility.Utility.setTypeFace
import com.aurionpro.gsg_ipms.utility.Utility.showOverlay
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.gson.Gson
import org.json.JSONException
import org.json.JSONObject
import java.io.File
import java.util.*

class TicketCreationFragment : Fragment(), OnFocusChangeListener {

    private lateinit var ticketCreationResponse: TicketCreationResponse
    private var mParam1: String? = null
    private var mParam2: String? = null
    private lateinit var binding:FragmentTicketCreationBinding

    private var sharedPreferenceManager: SharedPreferenceManager? = null

    var files: String = ""
    var filename: String = ""
    private var isState = false
    private var isDistrict = false
    private var isAccountName = false
    private var isUniqueId = false
    private var isAssetName = false
    private var isProblemReport = false
    private val SELECT_DOC_FILE = 2
    private var filepath: String = ""

    private var selectedListItem1: spinnerDto? = null
    private var bottomDown: Animation? = null
    private var spinnerList = ArrayList<spinnerDto>()

    private val mListener: OnFragmentInteractionListener? = null

    private var projectResultDto: MutableList<Common> = ArrayList()
    private var stateResultDtos: MutableList<Common> = ArrayList()
    private var districtResultDto: MutableList<Common> = ArrayList()
    private var uniqueIdResultDto: MutableList<Common> = ArrayList()
    private var assetResultDto: MutableList<Common> = ArrayList()
    private var problemStResultDto: MutableList<Common> = ArrayList()
    private var classificationResultDto: MutableList<Common> = ArrayList()

    lateinit var ticketCreationViewModel: TicketCreationViewModel

    lateinit var navController: NavController
    
    private var state = ""
    private var district = ""
    private var role = ""
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            mParam1 = requireArguments().getString(ARG_PARAM1)
            mParam2 = requireArguments().getString(ARG_PARAM2)
        }

    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        var view: View? = null
        binding = FragmentTicketCreationBinding.inflate(layoutInflater, container, false)

        hideSoftKeyboard(activity)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()

       requireActivity().findViewById<ListView>(R.id.popup_list)!!.onItemClickListener = OnItemClickListener { parent, view, position, id ->
            selectedListItem1 = spinnerList[position]
            if (selectedListItem1 != null) {
                when {
                    isAccountName -> {
                        binding.edtAccountName!!.setText(selectedListItem1!!.showText)
                        binding.edtAccountName!!.hint = selectedListItem1!!.passText

                        sharedPreferenceManager!!.setStringValue(Constant.ticketCreationProjectID, selectedListItem1!!.passText)
                        ticketCreationViewModel.callProblemStatementAPI(selectedListItem1!!.passText)
                    }
                    isState -> {
                        binding.edtState!!.setText(selectedListItem1!!.showText)
                        binding.edtState!!.hint = selectedListItem1!!.passText
                        binding.edtDistrict!!.setText("")
                        binding.edtDistrict!!.hint = "District"

                        ticketCreationViewModel.callDistrictAPI(selectedListItem1!!.showText)

//                        setNext()
                    }
                    isDistrict -> {
                        binding.edtDistrict!!.setText(selectedListItem1!!.showText)
                        binding.edtDistrict!!.hint = selectedListItem1!!.passText

                        ticketCreationViewModel.callUniqueIDAPI(selectedListItem1!!.showText)

//                        setNext()
                    }
                    isAssetName -> {
                        binding.edtAssetName!!.setText(selectedListItem1!!.showText)
                        binding.edtAssetName!!.hint = selectedListItem1!!.passText

                        ticketCreationViewModel.callCategoryAndSubAPI(selectedListItem1!!.passText)
                    }
                    isUniqueId -> {
                        binding.edtUniqueSiteID!!.setText(selectedListItem1!!.showText)
                        binding.edtUniqueSiteID!!.hint = selectedListItem1!!.passText

                        binding.edtAssetName.setText("")
                        binding.edtAssetName.hint = "Asset Name *"
                        ticketCreationViewModel.callAssetAPI(selectedListItem1!!.showText)
                    }
                    isProblemReport -> {
                        binding.edtProblemReport!!.setText(selectedListItem1!!.showText)
                        binding.edtProblemReport!!.hint = selectedListItem1!!.passText
                    }
                    else -> {
                        //Nothing
                    }
                }
            }
            binding.hidePopup!!.startAnimation(bottomDown)
            binding.hidePopup!!.visibility = View.INVISIBLE
        }

        setTypeFace(requireActivity(), FontSelection.openSans_Bold, requireActivity().findViewById(R.id.popup_header))

        binding.nextBtn.setOnClickListener(clickListener)
        binding.btnUpload.setOnClickListener(clickListener)
        binding.imgRemove.setOnClickListener(clickListener)

        val addTicketRepository = AddTicketRepository(requireActivity())
        val viewModelProviderFactory = ViewModelProviderFactory(requireActivity(), addTicketRepository)
        ticketCreationViewModel = ViewModelProvider(this, viewModelProviderFactory).get(TicketCreationViewModel::class.java)

        if (AddTicketFragment.isActivityEdit) {
            ticketCreationViewModel.callTicketDetailsAPIs(AddTicketFragment.ticketID)
        } else {
            ticketCreationViewModel.callTicketCreationAPIs()
            if(district!=""){
                ticketCreationViewModel.callUniqueIDAPI(district)
            }
        }

        ticketCreationViewModel.fileresponse.observe(viewLifecycleOwner, Observer { response ->
            when (response) {
                is Resource.Success -> {
                    val list = response.data
                    Log.d("fileresponse", "fileresponse: Response $list")
                    // prograssbar!!.visibility = GONE
                    Utility.hideImageToastOverlay(fragmentManager)
                    binding.edtAttachment.setText(filename)
                    filepath = list!!.filePath
                    binding.imgRemove!!.visibility = VISIBLE
                    //binding.edtAttachment.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                }
                is Resource.Error -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    response.message?.let { message ->
                        Toast.makeText(activity, "An error occured: $message", Toast.LENGTH_LONG).show()
                    }
                    Log.d("fileresponse", "fileresponse: Error")
                }
                is Resource.Loading -> {
                    Log.d("fileresponse", "fileresponse: Loading")
                    Utility.showImageToastOverlay(fragmentManager)
                    //prograssbar!!.visibility = VISIBLE
                    binding.imgRemove!!.visibility = GONE
                    // showProgressBar()
                }
            }
        })

        ticketCreationViewModel.getCommon().observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource.Success -> {

                    if (response.data?.api == ApiRequestReferralCode.PROJECTSNAME) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                projectResultDto.clear()
                                projectResultDto.addAll(list)

                                if (AddTicketFragment.isActivityEdit) {

                                    for (i in projectResultDto) {
                                        if (i.selectionid == ticketCreationResponse.accountName.toString()) {
                                            sharedPreferenceManager!!.setStringValue(Constant.ticketCreationProjectID, i.selectionid)
                                            Log.d("projectResultDto", "in for loop : $i.selectionvalue")
                                            ticketCreationResponse.accountNameActual = i.selectionvalue
                                            binding.edtAccountName.setText(ticketCreationResponse.accountNameActual)
                                        }
                                    }

                                    ticketCreationViewModel.callProblemStatementAPI(ticketCreationResponse.accountName.toString())
                                }
                            }
                        }
                        //Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETALL_STATE) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                stateResultDtos.clear()
                                stateResultDtos.addAll(list)
                            }
                        }
                        //Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLDISTRICT) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                districtResultDto.clear()
                                districtResultDto.addAll(list)
                            }
                        }
                        //Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GET_UNIQUE_ID) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                uniqueIdResultDto.clear()
                                uniqueIdResultDto.addAll(list)
                            }
                        }
                        //Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETASSETBYID) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                assetResultDto.clear()
                                assetResultDto.addAll(list)

                                if (AddTicketFragment.isActivityEdit) {
                                    for (i in assetResultDto) {
                                        if (ticketCreationResponse != null) {
                                            if (i.selectionid == ticketCreationResponse.assetid.toString()) {
                                                Log.d("assetResultDto", "in for loop : $i.selectionvalue")
                                                ticketCreationResponse.assetNameActual = i.selectionvalue
                                                binding.edtAssetName.setText(ticketCreationResponse.assetNameActual)
                                                binding.edtAssetName.hint = ticketCreationResponse.assetid.toString()
                                            }
                                        } else {
                                            Log.d("assetResultDto", "ticketCreationResponse null : $i.selectionvalue")
                                        }
                                    }
                                }
                            }
                        }
                        //Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GET_PROBLEM_STATEMENT) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                problemStResultDto.clear()
                                problemStResultDto.addAll(list)
                            }
                        }
                        //Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETSUBCATEGORYBYTICKETID) {
                        val assetData = response.data?.assetData
                        if (assetData != null) {
                            binding.edtCategoryType.setText(assetData.category)
                            binding.edtSubCategory.setText(assetData.subcategory)
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.TICKET_DATA_BYID) {
                        val assetData = response.data?.ticketData
                        if (assetData != null) {

                            ticketCreationResponse = assetData
                            saveToPref(ticketCreationResponse)
                            callAllServices()

                        }
                    }
                    if (response.data?.api == ApiRequestReferralCode.DELETE_IMAGE) {
                        val list = response.data?.list
                        Log.d("TAG", "onViewCreated: Response $list")
                    }

                    hideOverlay(requireActivity().supportFragmentManager)
                }
                is Resource.Error -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    response.message?.let { message ->
                        showToastOverlay(requireActivity().supportFragmentManager, message, R.mipmap.error_icon)
                    }
                }
                is Resource.Loading -> {
                    showOverlay(requireActivity().supportFragmentManager)
                }
            }
        }
    }

    private fun callAllServices() {
        if (ticketCreationResponse != null) {

            setData()

            if (role.contains(Constant.ROLE_TEAMLEADER)) {
                ticketCreationViewModel.callDistrictAPI(ticketCreationResponse.state!!)
                ticketCreationViewModel.callUniqueIDAPI(ticketCreationResponse.district!!)
            }else{
                ticketCreationViewModel.callUniqueIDAPI(district)
            }

            ticketCreationViewModel.callAssetAPI(ticketCreationResponse.location!!)

            if (ticketCreationResponse.assetid!!.toString() != null) {
                ticketCreationViewModel.callCategoryAndSubAPI(ticketCreationResponse.assetid!!.toString())
            } else {

            }

            ticketCreationViewModel.callTicketCreationAPIs()
        }
    }

    private fun saveToPref(data: TicketCreationResponse) {

        val gson1 = Gson()
        val json = gson1.toJson(data)
        var jsonObject1: JSONObject? = null
        try {
            jsonObject1 = JSONObject(json)
            sharedPreferenceManager!!.setTicketCreation(jsonObject1)
        } catch (e: JSONException) {
            e.printStackTrace()
        }

    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        if (savedInstanceState != null) {
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
    }

    private fun initView() {
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        sharedPreferenceManager = SharedPreferenceManager.instance

       requireActivity().findViewById<ImageView>(R.id.cancel).setOnClickListener(clickListener)
        requireActivity().findViewById<ImageView>(R.id.confirm).setOnClickListener(clickListener)
        binding.nextBtn.setOnClickListener(clickListener)

        binding.edtAccountName.setOnTouchListener(touchListener)
        binding.edtAssetName.setOnTouchListener(touchListener)
        binding.edtState.setOnTouchListener(touchListener)
        binding.edtDistrict.setOnTouchListener(touchListener)
        binding.edtUniqueSiteID.setOnTouchListener(touchListener)
        binding.edtProblemReport.setOnTouchListener(touchListener)

        checkRole()
    }

    private fun checkRole() {

        role = sharedPreferenceManager!!.getStringValue(Constant.ROLEJOB, "").toString()

        if (role.contains(Constant.ROLE_TEAMLEADER)) {
            val districtList = sharedPreferenceManager!!.districtList
            if(districtList.isNotEmpty()) {
                district = districtList.get(0)?.id?.geographyname!!
                state = districtList.get(0)?.id?.parentgeography!!

                if(state.isNotEmpty()){
                    binding.edtState.isEnabled = false
                    binding.edtState.setOnTouchListener(null)
                    binding.edtState.setText(state)
                }

                if(district.isNotEmpty()){
                    binding.edtState.isEnabled = false
                    binding.edtDistrict.setOnTouchListener(null)
                    binding.edtDistrict.setText(district)
                }
            }
        }
    }

    private fun setData() {

        binding.edtTicketTitle.setText(ticketCreationResponse.ticketTitle)
        binding.edtAccountName.setText(ticketCreationResponse.accountNameActual)
        binding.edtAccountName.hint = ticketCreationResponse.accountName.toString() //id
        binding.edtState.setText(ticketCreationResponse.state)
        binding.edtDistrict.setText(ticketCreationResponse.district)

        if (ticketCreationResponse.country != null && ticketCreationResponse.country.equals("")) {
            ticketCreationResponse.country = "India"
            binding.edtCountry.setText(ticketCreationResponse.country)
        }

        binding.edtUniqueSiteID.setText(ticketCreationResponse.location)
        binding.edtAssetName.setText(ticketCreationResponse.assetNameActual)
        binding.edtAssetName.hint = ticketCreationResponse.assetid.toString() + "" //id
        binding.edtAssetTag.setText(ticketCreationResponse.assetTag)
        binding.edtCategoryType.setText(ticketCreationResponse.category)
        binding.edtSubCategory.setText(ticketCreationResponse.subCategory)
        binding.edtProblemReport.setText(ticketCreationResponse.description)
        binding.edtOtherProblemDescription.setText(ticketCreationResponse.otherProblemDescription)
        binding.edtAttachment.text = ticketCreationResponse.attachment
    }

    fun onButtonPressed(uri: Uri?) {
        mListener?.onFragmentInteraction(uri)
    }

    private fun handleTaskWithUserPermission(requestCode: Int) {
        DangerousPermissionUtils.getPermission(requireActivity(), arrayOf(Manifest.permission.CAMERA, Manifest.permission.READ_EXTERNAL_STORAGE), requestCode)
                .enqueue(object : DangerousPermResponseCallBack {
                    override fun onComplete(permissionResponse: DangerousPermissionResponse?) {
                        if (permissionResponse != null) {
                            if (permissionResponse.isGranted) {
                                if (permissionResponse.requestCode == CAMERA_REQUES_CODE) {
                                    if (ActivityCompat.checkSelfPermission(requireActivity(),
                                                    Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
                                            && ActivityCompat.checkSelfPermission(requireActivity(),
                                                    Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                                        return
                                    }
                                    try {
                                        val intent = Intent()

                                        // intent.type = "doc/*"
                                        intent.type = "image/*"
                                        intent.action = Intent.ACTION_GET_CONTENT //
                                        intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, false)
                                        startActivityForResult(Intent.createChooser(intent, "Select Picture"), SELECT_DOC_FILE)
                                    } catch (e: Exception) {
                                    }
                                }
                            }
                        }
                    }
                })
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {

        if (resultCode === Activity.RESULT_OK) {
            when (requestCode) {
                SELECT_DOC_FILE -> {
                    // Checking whether data is null or not
                    if (data != null) {

                        // Checking for selection multiple files or single.
                        if (data.getClipData() != null) {

                            // Getting the length of data and logging up the logs using index
                            var index = 0
                            while (index < data.getClipData()!!.getItemCount()) {


                                // Getting the URIs of the selected files and logging them into logcat at debug level
                                val uri: Uri = data.getClipData()!!.getItemAt(index).getUri()
                                Log.d("filesUri [$uri] : ", uri.toString())
                                getImageFilePath(uri);
                                index++

                            }
                        } else {

                            // Getting the URI of the selected file and logging into logcat at debug level
                            val uri: Uri = data.getData()!!
                            Log.d("fileUri: ", uri.toString())
                            getImageFilePath(uri);
                        }
                        if (files != null) {
                            uploadFiles();
                        }
                    }
                }
            }
        }
    }

    @SuppressLint("Range")
    fun getImageFilePath(uri: Uri) {
        val file = File(uri.path)
        val filePath: Array<String> = file.getPath().split(":").toTypedArray()
        val image_id = filePath[filePath.size - 1]
        val cursor: Cursor? = getContext()?.contentResolver?.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, MediaStore.Images.Media._ID + " = ? ", arrayOf(image_id), null)
        if (cursor != null && cursor.count > 0) {

            cursor.moveToFirst()
            val imagePath: String = cursor.getString(cursor.getColumnIndex(MediaStore.Images.Media.DATA))
            val filenam: String = cursor.getString(cursor.getColumnIndex(MediaStore.Images.Media.DISPLAY_NAME))
            //files.add(imagePath)
            files = imagePath
            filename = filenam
            cursor.close()
        }
    }

    fun uploadFiles() {
        val filesToUpload = File(files)
        if (files != null) {
            ticketCreationViewModel.FileUploadAPI1(filesToUpload)
        }
    }

    private fun savePatient() {
        if (!validatePatientData()) {

            val ticketTitle = binding.edtTicketTitle.text.toString()
            val accountName = binding.edtAccountName.hint.toString()
            val state = binding.edtState.text.toString()
            val district = binding.edtDistrict.text.toString()
            val uniqueSiteId = binding.edtUniqueSiteID!!.text.toString()
            val assetName = binding.edtAssetName.hint.toString() + ""
            val categoryType = binding.edtCategoryType!!.text.toString()
            val subCategory = binding.edtSubCategory!!.text.toString()
            val problemReport = binding.edtProblemReport!!.text.toString()
            val otherProblemDescription = binding.edtOtherProblemDescription!!.text.toString()
            val attach = binding.edtAttachment!!.text.toString()

            //optional
            val accountNameActual = binding.edtAccountName!!.text.toString()
            val assetNameActual = binding.edtAssetName!!.text.toString()
            val assetTag = binding.edtAssetTag!!.text.toString()
            val country = binding.edtCountry!!.text.toString()

            val ticketCreationRequest = sharedPreferenceManager!!.ticketCreationResponse

            ticketCreationRequest.ticketTitle = ticketTitle
            ticketCreationRequest.accountName = accountName.toInt()
            ticketCreationRequest.state = state
            ticketCreationRequest.district = district
            ticketCreationRequest.location = uniqueSiteId
            ticketCreationRequest.assetid = assetName.toInt()
            ticketCreationRequest.category = categoryType
            ticketCreationRequest.subCategory = subCategory
            ticketCreationRequest.description = problemReport
            ticketCreationRequest.otherProblemDescription = otherProblemDescription
            ticketCreationRequest.attachment = attach

            //optional
            ticketCreationRequest.accountNameActual = accountNameActual
            ticketCreationRequest.assetNameActual = assetNameActual
            ticketCreationRequest.assetTag = assetTag
            ticketCreationRequest.country = country

            val gson1 = Gson()
            val json = gson1.toJson(ticketCreationRequest)
            var jsonObject1: JSONObject? = null
            try {
                jsonObject1 = JSONObject(json)
                sharedPreferenceManager!!.setTicketCreation(jsonObject1)

            } catch (e: JSONException) {
                e.printStackTrace()
            }
            Constant.isTicketCreationInfoFilled = true

            AddTicketFragment.viewPager!!.setCurrentItem(AddTicketFragment.viewPager!!.getCurrentItem() + 1, true)
        } else {
            focusView?.requestFocus()
        }
    }

    private fun setNext() {
        if (!validatePatientData()) {
            // btnSavePatientInfo.setVisibility(View.VISIBLE);
            // btnSavePatientInfo.setBackgroundResource(R.drawable.btn_bg_blue);
        } else {
            // btnSavePatientInfo.setBackgroundResource(R.color.colorWhite);
        }
    }

    var focusView: View? = null
    private fun validatePatientData(): Boolean {
        binding.edtTicketTitle!!.error = null
        binding.edtAccountName!!.error = null
        binding.edtState!!.error = null
        binding.edtDistrict!!.error = null
        binding.edtUniqueSiteID!!.error = null
        binding.edtAssetName!!.error = null
        binding.edtProblemReport!!.error = null

        val state = binding.edtState.text.toString()
        val district = binding.edtDistrict.text.toString()

        var cancel = false

        if (binding.edtTicketTitle.text.isEmpty()) {
            binding.edtTicketTitle.error = getString(R.string.ticket_title_error)
            focusView = binding.edtTicketTitle
            cancel = true
        } else if (binding.edtAccountName.text.isEmpty()) {
            binding.edtAccountName.error = getString(R.string.account_error)
            focusView = binding.edtAccountName
            cancel = true
        } else if (TextUtils.isEmpty(state)) {
            binding.edtState!!.error = getString(R.string.state_error)
            focusView = binding.edtState
            cancel = true
        } else if (TextUtils.isEmpty(district)) {
            binding.edtDistrict!!.error = getString(R.string.district_error)
            focusView = binding.edtDistrict
            cancel = true
        } else if (binding.edtUniqueSiteID.text.isEmpty()) {
            binding.edtUniqueSiteID.error = getString(R.string.unique_error)
            focusView = binding.edtUniqueSiteID
            cancel = true
        } else if (binding.edtAssetName.text.isEmpty()) {
            binding.edtAssetName.error = getString(R.string.asset_error)
            focusView = binding.edtAssetName
            cancel = true
        } else if (binding.edtProblemReport.text.isEmpty()) {
            binding.edtProblemReport.error = getString(R.string.problem_error)
            focusView = binding.edtProblemReport
            cancel = true
        }

        return cancel
    }

    private val clickListener = View.OnClickListener { id ->
        when (id) {
            binding.nextBtn -> savePatient()
            requireActivity().findViewById<ImageView>(R.id.cancel) -> {
                selectedListItem1 = null
                binding.hidePopup!!.startAnimation(bottomDown)
                binding.hidePopup!!.visibility = View.INVISIBLE
            }
            requireActivity().findViewById<ImageView>(R.id.confirm) -> {
                // setEnabled();
                if (selectedListItem1 != null) {

                    if (isAccountName) {
                        binding.edtAccountName!!.setText(selectedListItem1!!.showText)
                        binding.edtAccountName!!.hint = selectedListItem1!!.passText
                    } else if (isState) {
                        binding.edtState!!.setText(selectedListItem1!!.showText)
                        binding.edtState!!.hint = selectedListItem1!!.passText
                        binding.edtDistrict!!.setText("")
                        binding.edtDistrict!!.hint = "District"
    
                        binding.edtAssetName!!.setText("")
                        binding.edtAssetName!!.hint = "Asset Name *"
    
                        binding.edtUniqueSiteID!!.setText("")
                        binding.edtUniqueSiteID!!.hint = "Unique Site Id *"
                        
                        val jsonObject2 = JSONObject()
                        try {
                            jsonObject2.put("body", selectedListItem1!!.showText)
                            ticketCreationViewModel.callDistrictAPI(selectedListItem1!!.showText)
                            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, onFragmentCommunicator, null)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                        setNext()
                    } else if (isDistrict) {
                        binding.edtDistrict!!.setText(selectedListItem1!!.showText)
                        binding.edtDistrict!!.hint = selectedListItem1!!.passText
    
                        binding.edtAssetName!!.setText("")
                        binding.edtAssetName!!.hint = "Asset Name *"
    
                        binding.edtUniqueSiteID!!.setText("")
                        binding.edtUniqueSiteID!!.hint = "Unique Site Id *"
                        setNext()
                    } else if (isAssetName) {
                        binding.edtAssetName!!.setText(selectedListItem1!!.showText)
                        binding.edtAssetName!!.hint = selectedListItem1!!.passText
                    } else if (isUniqueId) {
                        binding.edtUniqueSiteID!!.setText(selectedListItem1!!.showText)
                        binding.edtUniqueSiteID!!.hint = selectedListItem1!!.passText
    
                        binding.edtAssetName!!.setText("")
                        binding.edtAssetName!!.hint = "Asset Name *"
                        
                    } else if (isProblemReport) {
                        binding.edtProblemReport!!.setText(selectedListItem1!!.showText)
                        binding.edtProblemReport!!.hint = selectedListItem1!!.passText
                    }
                }
                binding.hidePopup!!.startAnimation(bottomDown)
                binding.hidePopup!!.visibility = View.INVISIBLE
            }
            binding.btnUpload -> {
                handleTaskWithUserPermission(CAMERA_REQUES_CODE)
            }
            binding.imgRemove -> {
                ticketCreationViewModel.DeleteFile(filepath)
            }
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    val touchListener = OnTouchListener { v, event ->
        when (v) {
            binding.edtAccountName -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    hideSoftKeyboard(activity)
                    try {
                        if (projectResultDto.size > 0) {

                            isDistrict = false
                            isState = false
                            isAccountName = true
                            isAssetName = false
                            isUniqueId = false
                            isProblemReport = false
                            spinnerList = ArrayList()
                            requireActivity().findViewById<TextView>(R.id.popup_header).text = "Select Account Name"

                            var i = 0
                            while (i < projectResultDto.size) {
                                val dto = spinnerDto()
                                dto.showText = projectResultDto[i].selectionvalue
                                dto.passText = projectResultDto[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                            setPopupListAdapterProject(spinnerList)

                        } else {
                            Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                            ticketCreationViewModel.callTicketCreationAPIs()
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtAssetName -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    hideSoftKeyboard(activity)

                    try {
                        if (assetResultDto.size > 0) {

                            isDistrict = false
                            isState = false
                            isAccountName = false
                            isAssetName = true
                            isUniqueId = false
                            isProblemReport = false

                            requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Asset Name"
                            spinnerList = ArrayList()

                            var i = 0
                            while (i < assetResultDto.size) {
                                val dto = spinnerDto()
                                dto.showText = assetResultDto[i].selectionvalue
                                dto.passText = assetResultDto[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                            setPopupListAdapterProject(spinnerList)
                        } else {
                            Toast.makeText(activity, "No data found, select another Unique site id", Toast.LENGTH_SHORT).show()
                            ticketCreationViewModel.callAssetAPI(selectedListItem1!!.showText)
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtState -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    hideSoftKeyboard(activity)
                    try {
                        if (stateResultDtos.size > 0) {

                            isDistrict = false
                            isState = true
                            isAccountName = false
                            isAssetName = false
                            isUniqueId = false
                            isProblemReport = false

                            binding.edtState!!.error = null
                            spinnerList = ArrayList()
                            requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select State"
                            spinnerList = ArrayList()

                            var i = 0
                            while (i < stateResultDtos.size) {
                                val dto = spinnerDto()
                                dto.showText = stateResultDtos[i].selectionvalue
                                dto.passText = stateResultDtos[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                            setPopupListAdapterProject(spinnerList)

                        } else {
                            Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                            ticketCreationViewModel.callStateAPI()
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtDistrict -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    hideSoftKeyboard(activity)
                    if (TextUtils.isEmpty(binding.edtState!!.text.toString())) {
                        binding.edtState.error = "Select State First!"
                        binding.edtState.requestFocus()
                        false
                    }
                    try {
                        if (districtResultDto.size > 0) {
                            binding.edtState!!.error = null

                            isDistrict = true
                            isState = false
                            isAccountName = false
                            isAssetName = false
                            isUniqueId = false
                            isProblemReport = false

                            spinnerList = ArrayList()
                            requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select District"
                            spinnerList = ArrayList()
                            var i = 0
                            while (i < districtResultDto.size) {
                                val dto = spinnerDto()
                                dto.showText = districtResultDto[i].selectionvalue
                                dto.passText = districtResultDto[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                            setPopupListAdapterProject(spinnerList)

                        } else {
                            Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                            val jsonObject2 = JSONObject()
                            try {
                                jsonObject2.put("body", selectedListItem1!!.showText)
                                ticketCreationViewModel.callDistrictAPI(selectedListItem1!!.showText)
                            } catch (e: JSONException) {
                                e.printStackTrace()
                            }
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtUniqueSiteID -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    hideSoftKeyboard(activity)
                    try {
                        if (uniqueIdResultDto.size > 0) {

                            isDistrict = false
                            isState = false
                            isAccountName = false
                            isAssetName = false
                            isUniqueId = true
                            isProblemReport = false

                            spinnerList = ArrayList()
                            requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Unique Site Id"
                            spinnerList = ArrayList()

                            var i = 0
                            while (i < uniqueIdResultDto.size) {
                                val dto = spinnerDto()
                                dto.showText = uniqueIdResultDto[i].selectionvalue
                                dto.passText = uniqueIdResultDto[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                            setPopupListAdapterProject(spinnerList)
                        } else {
                            Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                            ticketCreationViewModel.callUniqueIDAPI(selectedListItem1!!.passText)
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtProblemReport -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    hideSoftKeyboard(activity)
                    try {
                        if (problemStResultDto.size > 0) {

                            isDistrict = false
                            isState = false
                            isAccountName = false
                            isAssetName = false
                            isUniqueId = false
                            isProblemReport = true

                            spinnerList = ArrayList()
                            requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Problem Report"
                            spinnerList = ArrayList()

                            var i = 0
                            while (i < problemStResultDto.size) {
                                val dto = spinnerDto()
                                dto.showText = problemStResultDto[i].selectionvalue
                                dto.passText = problemStResultDto[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                            setPopupListAdapterProject(spinnerList)
                        } else {
                            Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                            ticketCreationViewModel.callProblemStatementAPI(selectedListItem1!!.passText)
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            else -> {
                true
            }
        }
    }

    override fun onFocusChange(v: View, hasFocus: Boolean) {
        when (v.id) {

            R.id.edt_state -> hideSoftKeyboard(activity)
            R.id.edt_district -> hideSoftKeyboard(activity)
            R.id.edt_accountName -> hideSoftKeyboard(activity)
            R.id.edt_assetName -> hideSoftKeyboard(activity)
            R.id.edt_uniqueSiteID -> hideSoftKeyboard(activity)
            R.id.edt_problemReport -> hideSoftKeyboard(activity)
            R.id.edt_categoryType -> hideSoftKeyboard(activity)
            R.id.edt_subCategory -> hideSoftKeyboard(activity)
        }
    }

    interface OnFragmentInteractionListener {
        fun onFragmentInteraction(uri: Uri?)
    }

    private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
        selectedListItem1 = null
        val spinnerAdapter = SpinnerAdapter1(activity, R.layout.textcenter, popupLstItems)
        requireActivity().findViewById<ListView>(R.id.popup_list).adapter = spinnerAdapter
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        binding.hidePopup.startAnimation(bottomUp)
        binding.hidePopup.visibility = View.VISIBLE
    }

    companion object {
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"
        private const val CAMERA_REQUES_CODE = 1001
        fun newInstance(param1: String?, param2: String?): TicketCreationFragment {
            val fragment = TicketCreationFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}