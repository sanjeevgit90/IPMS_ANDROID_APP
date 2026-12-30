package com.aurionpro.gsg_ipms.ui.user_profile.ui

import android.Manifest
import android.app.Activity
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.media.ExifInterface
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.provider.MediaStore
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.util.Log
import android.view.*
import android.view.View.OnFocusChangeListener
import android.view.View.OnTouchListener
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.Navigation
import com.android.volley.Request
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter.SpinnerAdapter1
import com.aurionpro.gsg_ipms.camera.CameraUtils.GALLERY_IMAGE_REQUEST_CODE
import com.aurionpro.gsg_ipms.camera.CameraUtils.checkPermissions
import com.aurionpro.gsg_ipms.camera.CameraUtils.openSettings
import com.aurionpro.gsg_ipms.camera.CameraUtils.optimizeBitmap
import com.aurionpro.gsg_ipms.camera.CameraUtils.refreshGallery
import com.aurionpro.gsg_ipms.camera.CameraUtils.rotateImage
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentProfileViewBinding
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.emp_user_request.Organization
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.UploadImageVolleyRequest
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.change_password.ui.ChangePasswordActivity
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ProfileviewRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.ProfileviewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.ProfileviewViewModel
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.ui.login.ui.LoginNewActivity
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.user_profile.viewmodel.EventObserver
import com.aurionpro.gsg_ipms.util.BitmapUtilsCitizenN
import com.aurionpro.gsg_ipms.util.CameraUtils
import com.aurionpro.gsg_ipms.util.FontSelection
import com.aurionpro.gsg_ipms.util.ValidationRegex
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.hideSoftKeyboard
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.removeNumberTextInput
import com.aurionpro.gsg_ipms.utility.Utility.setTypeFace
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.karumi.dexter.Dexter
import com.karumi.dexter.MultiplePermissionsReport
import com.karumi.dexter.PermissionToken
import com.karumi.dexter.listener.PermissionRequest
import com.karumi.dexter.listener.multi.MultiplePermissionsListener
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.IOException
import java.util.*

class ProfileViewFragment : Fragment(), View.OnClickListener, OnTouchListener, OnFocusChangeListener {
    private var navController: NavController? = null
    
    // TODO: Rename and change types of parameters
    private var mParam1: String? = null
    private var mParam2: String? = null
    private val mListener: OnFragmentInteractionListener? = null
    
    ///PREVIEW POPUP
    private var   /*txt1_firstName,*/txt1_Gender: EditText? = null
    
    /*txt1_lastname,*/
    private lateinit var txt1_mobileNumber: EditText
    private var txt1_bloodgroup: EditText? = null
    private var txt1_dob: EditText? = null
    private lateinit var txt1_emailid: EditText
    private lateinit var txt1_emergencyContactMobile: EditText
    private var txt1_emergencyContactperson: EditText? = null
    private var txt1_address: EditText? = null
    private var txt1_country: EditText? = null
    private var txt1_username: EditText? = null
    private var txt1_department: EditText? = null
    private var txt1_designation: EditText? = null
    private var txt1_doj: EditText? = null
    private var txt1_addressDistrict: EditText? = null
    private var txt1_addressState: EditText? = null
    private var txt1_employeeCode: EditText? = null
    private var txt1_manager: EditText? = null
    private var txt1_organizations: EditText? = null
    
    /*txt1_officelocation,*/
    private var txt1_roles /*, txt1_travellingHistoryPlace*/: EditText? = null
    private var   /*txt1_confirmed,*/txtfullname: TextView? = null
    private var txtDesignation: TextView? = null
    private var mContext: MainActivity? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var profileImage: ImageView? = null
    private val progressBar: ProgressBar? = null
    private var userChoosenTask: String? = null
    private var handler: Handler? = null
    private val uploadedFile = ""
    private val uploadedFilename = ""
    var uploadedFlag = false
    var selectedimageurl = ""
    
    ///
    private var imageUri: Uri? = null
    var isLandScape = false
    private var isState = false
    private var isDistrict = false
    private var isGender = false
    private var isbloodGroup = false
    private var isDepartment = false
    private var isOrganization = false
    private var isManager = false
    private var isOffceLocation = false
    private var listView: ListView? = null
    private var hidePopup: LinearLayout? = null
    private val btnApply: Button? = null
    private val progress: ProgressBar? = null
    private var popup_header: TextView? = null
    private var cancel: ImageView? = null
    private var confirm: ImageView? = null
    private var selectedListItem1: spinnerDto? = null
    private var bottomDown: Animation? = null
    private var spinnerList = ArrayList<spinnerDto>()
    private var btnSubmitPatientInfo: Button? = null
    private var stateResultDtos: MutableList<Common> = ArrayList()
    private var districtResultDto: MutableList<Common> = ArrayList()
    private var DeptList: MutableList<Common> = ArrayList()
    private var orgList: MutableList<Common> = ArrayList()
    private var mngrList: MutableList<Common> = ArrayList()
    
    // var officeLocationList: List<StateDto> = ArrayList()
    private var isShowProfileByID = false
    private var viewbyID = ""
    private lateinit var profileviewViewModel: ProfileviewViewModel
	private lateinit var binding:FragmentProfileViewBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
        if (arguments != null) {
            mParam1 = requireArguments().getString(ARG_PARAM1)
            mParam2 = requireArguments().getString(ARG_PARAM2)
        }
        if (arguments != null) {
            isShowProfileByID = requireArguments().getBoolean(Constant.isShowProfileByID, false)
            viewbyID = requireArguments().getString("EntityID", "")
        }
    }
    
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
		binding= FragmentProfileViewBinding.inflate(layoutInflater,container,false)
		
        sharedPreferenceManager = SharedPreferenceManager.instance
        val profileviewRepository = ProfileviewRepository(requireActivity())
        val viewmodelProviderFactory = ProfileviewModelProviderFactory(requireActivity(), profileviewRepository)
        profileviewViewModel = ViewModelProvider(this, viewmodelProviderFactory).get(ProfileviewViewModel::class.java)
        
        if (isShowProfileByID && !viewbyID.equals("", ignoreCase = true)) {
            val jsonObject1 = JSONObject()
            try {
                //jsonObject1.put("body", viewbyID)
                profileviewViewModel.callgetProfilebyId(viewbyID)
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETPROFILE_BYID, jsonObject1, onFragmentCommunicator, fragmentManager)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        } else {
            // val jsonObject = JSONObject()
            profileviewViewModel.callgetMyprofile()
            // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETMYPROFIEL, jsonObject, onFragmentCommunicator, fragmentManager)
        }
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mContext = activity as MainActivity?
        navController = Navigation.findNavController(view)
        previewpopupsetWidget(view)
        // callRequiredAPI();
        if (arguments != null) {
            // patientDetails =(GetProfileResponse) getArguments().getSerializable(Constant.patientobj);
        }
        
        profileviewViewModel.getEdit().observe(viewLifecycleOwner, EventObserver { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.GETPROFILE_BYID_SUPADMIN) {
                        val response1 = response.data?.getProfileResponse
                        if (response1 != null) {
                            try {
                                //if (jobject!!.has("entityId")) {
                                // String userRoles = sharedPreferenceManager.getStringValue(Constant.ROLEJOB, "");
                                val gson = Gson()
                                profileResponse = response1//gson.fromJson(jobject.toString(), GetProfileResponse::class.java)
                                //Gson gson1 = new Gson();
                                val json = gson.toJson(profileResponse)
                                val jsonObject1: JSONObject
                                try {
                                    jsonObject1 = JSONObject(json)
                                    sharedPreferenceManager!!.setPatientDetails(jsonObject1)
                                } catch (e: JSONException) {
                                    e.printStackTrace()
                                }
                                val bundle = Bundle()
                                bundle.putBoolean(Constant.isActivityEditMode, true)
                                
                                profileviewViewModel.getCommon().removeObservers(viewLifecycleOwner)
                                
                                navController!!.navigate(R.id.action_profileViewFragment_to_userAddEditFragment, bundle)
                                // }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    }
                }
                is Resource1.Error -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    ErrorResponseCommonFile(requireActivity(), response.errorData, response.message, requireActivity().supportFragmentManager)
                    
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(requireActivity().supportFragmentManager)
                }
            }
        })
        
        profileviewViewModel.getCommon().observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource1.Success -> {
                    
                    if (response.data?.api == ApiRequestReferralCode.GETPROFILE_BYID) {
                        val response1 = response.data?.getProfileResponse
                        if (response1 != null) {
                            try {
                                //if (jobject!!.has("entityId")) {
                                val gson = Gson()
                                profileResponse = response1//gson.fromJson(jobject.toString(), GetProfileResponse::class.java)
                                callRequiredAPI()
                                val jsonObject2 = JSONObject()
                                try {
                                    //jsonObject2.put("body", profileResponse.state)
                                    //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, this, null)
                                    profileResponse.state?.let { profileviewViewModel.callDistrict(it) }
                                } catch (e: JSONException) {
                                    e.printStackTrace()
                                }
                                setProfileData(profileResponse)
                                //}
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETMYPROFIEL) {
                        val response1 = response.data?.getProfileResponse
                        if (response1 != null) {
                            try {
                                //if (jobject!!.has("entityId")) {
                                val gson = Gson()
                                profileResponse = response1//gson.fromJson(jobject.toString(), GetProfileResponse::class.java)
                                callRequiredAPI()
                                val jsonObject2 = JSONObject()
                                try {
                                    //jsonObject2.put("body", profileResponse.state)
                                    
                                    // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, this, null)
                                    profileResponse.state?.let { profileviewViewModel.callDistrict(it) }
                                } catch (e: JSONException) {
                                    e.printStackTrace()
                                }
                                setProfileData(profileResponse)
                                // }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    }
//                    else if (response.data?.api == ApiRequestReferralCode.GETPROFILE_BYID_SUPADMIN) {
//                        val response1 = response.data?.getProfileResponse
//                        if (response1 != null) {
//                            try {
//                                Log.d("TAG", "safegetUserProfile: in GETPROFILE_BYID_SUPADMIN")
//                                //if (jobject!!.has("entityId")) {
//                                // String userRoles = sharedPreferenceManager.getStringValue(Constant.ROLEJOB, "");
//                                val gson = Gson()
//                                profileResponse = response1//gson.fromJson(jobject.toString(), GetProfileResponse::class.java)
//                                //Gson gson1 = new Gson();
//                                val json = gson.toJson(profileResponse)
//                                val jsonObject1: JSONObject
//                                try {
//                                    jsonObject1 = JSONObject(json)
//                                    sharedPreferenceManager!!.setPatientDetails(jsonObject1)
//                                } catch (e: JSONException) {
//                                    e.printStackTrace()
//                                }
//                                val bundle = Bundle()
//                                bundle.putBoolean(Constant.isActivityEditMode, true)
//
//                                profileviewViewModel.getCommon().removeObservers(viewLifecycleOwner)
//
//                                navController!!.navigate(R.id.action_profileViewFragment_to_userAddEditFragment, bundle)
//                                // }
//                            } catch (e: Exception) {
//                                e.printStackTrace()
//                            }
//                        }
//                    }
                    else if (response.data?.api == ApiRequestReferralCode.GETDEPARTMENT) {
                        val list = response.data?.list
                        if (list != null) {
                            try {
                                val gson = Gson()
                                DeptList = ArrayList()
                                var i = 0
                                while (i < list!!.size) {
                                    // var jsonobject: JSONObject? = null
                                    try {
                                        // jsonobject = jsonArray.getJSONObject(i)
                                        val patientResponseDto = list[i]// gson.fromJson(jsonobject.toString(), StateDto::class.java)
                                        DeptList.add(patientResponseDto)
                                        
                                        if (profileResponse != null && profileResponse!!.department.equals(patientResponseDto.selectionvalue, ignoreCase = true)) {
                                            txt1_department!!.setText(patientResponseDto.selectionvalue)
                                            txt1_department!!.hint = patientResponseDto.selectionid
                                        }
                                        
                                    } catch (e: JSONException) {
                                        e.printStackTrace()
                                    } catch (e: NullPointerException) {
                                        e.printStackTrace()
                                    }
                                    i++
                                }
                            } catch (e: NumberFormatException) {
                            } catch (e: JsonIOException) {
                                hideOverlay(fragmentManager)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETORGANIZATION) {
                        
                        val list = response.data?.list
                        if (list != null) {
                            try {
                                val gson = Gson()
                                orgList = ArrayList()
                                var i = 0
                                while (i < list!!.size) {
                                    var jsonobject: JSONObject? = null
                                    try {
                                        //jsonobject = jsonArray.getJSONObject(i)
                                        val patientResponseDto = list[i]//gson.fromJson(jsonobject.toString(), StateDto::class.java)
                                        orgList.add(patientResponseDto)
                                        
                                        if (profileResponse != null && profileResponse.organizations != null && profileResponse.organizations.size > 0) {
                                            if (profileResponse!!.organizations[0].entityId.equals(patientResponseDto.selectionid, ignoreCase = true)) {
                                                txt1_organizations!!.setText(patientResponseDto.selectionvalue)
                                                txt1_organizations!!.hint = patientResponseDto.selectionid
                                            }
                                        }
                                    } catch (e: JSONException) {
                                        e.printStackTrace()
                                    } catch (e: NullPointerException) {
                                        e.printStackTrace()
                                    } catch (e: Exception) {
                                        e.printStackTrace()
                                    }
                                    i++
                                }
                            } catch (e: NumberFormatException) {
                            } catch (e: JsonIOException) {
                                hideOverlay(fragmentManager)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETMANAGER) {
                        val list = response.data?.list
                        if (list != null) {
                            try {
                                val gson = Gson()
                                mngrList = ArrayList()
                                var i = 0
                                while (i < list!!.size) {
                                    var jsonobject: JSONObject? = null
                                    try {
                                        //jsonobject = jsonArray.getJSONObject(i)
                                        val patientResponseDto = list[i]//gson.fromJson(jsonobject.toString(), StateDto::class.java)
                                        mngrList.add(patientResponseDto)
                                        
                                        if (profileResponse != null && profileResponse?.manager !== null) {
                                            if (profileResponse!!.manager!!.entityId.toString().equals(patientResponseDto.selectionid, ignoreCase = true)) {
                                                txt1_manager!!.setText(patientResponseDto.selectionvalue)
                                                txt1_manager!!.hint = patientResponseDto.selectionid
                                            }
                                        }
                                        
                                    } catch (e: NullPointerException) {
                                        e.printStackTrace()
                                    } catch (e: JSONException) {
                                        e.printStackTrace()
                                    } catch (e: Exception) {
                                        e.printStackTrace()
                                    }
                                    i++
                                }
                            } catch (e: NumberFormatException) {
                            } catch (e: JsonIOException) {
                                hideOverlay(fragmentManager)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETALL_STATE) {
                        val list = response.data?.list
                        if (list != null) {
                            try {
                                stateResultDtos = ArrayList()
                                val gson = Gson()
                                var i = 0
                                while (i < list!!.size) {
                                    var jsonobject: JSONObject? = null
                                    try {
                                        //jsonobject = jsonArray.getJSONObject(i)
                                        var patientResponseDto = list[i] //gson.fromJson(jsonobject.toString(), StateDto::class.java)
                                        stateResultDtos.add(patientResponseDto)
                                        
                                        if (profileResponse != null && profileResponse!!.state.equals(patientResponseDto.selectionid, ignoreCase = true)) {
                                            txt1_addressState!!.setText(patientResponseDto.selectionvalue)
                                        }
                                    } catch (e: JSONException) {
                                        e.printStackTrace()
                                    } catch (e: NullPointerException) {
                                        e.printStackTrace()
                                    }
                                    i++
                                }
                            } catch (e: NumberFormatException) {
                            } catch (e: JsonIOException) {
                                hideOverlay(fragmentManager)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLDISTRICT) {
                        val list = response.data?.list
                        if (list != null) {
                            try {
                                districtResultDto = ArrayList()
                                val gson = Gson()
                                var i = 0
                                while (i < list!!.size) {
                                    var jsonobject: JSONObject? = null
                                    try {
                                        // jsonobject = jsonArray.getJSONObject(i)
                                        val patientResponseDto = list[i] // gson.fromJson(jsonobject.toString(), StateDto::class.java)
                                        districtResultDto.add(patientResponseDto)
                                        if (profileResponse != null && profileResponse!!.district.equals(patientResponseDto.selectionid, ignoreCase = true)) {
                                            txt1_addressDistrict!!.setText(patientResponseDto.selectionvalue)
                                        }
                                    } catch (e: JSONException) {
                                        e.printStackTrace()
                                    } catch (e: NullPointerException) {
                                        e.printStackTrace()
                                    }
                                    i++
                                }
                            } catch (e: NumberFormatException) {
                            } catch (e: JsonIOException) {
                                hideOverlay(fragmentManager)
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.EDITUSER) {
                        val response1 = response.data?.getProfileResponse
                        if (response1 != null) {
                            try {
                                // if (jobject!!.has("entityId")) {
                                open("User Profile Updated Successfully!")
                                btnSubmitPatientInfo!!.visibility = View.GONE
                                val jsonObject = JSONObject()
                                // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETMYPROFIEL, jsonObject, this, fragmentManager)
                                profileviewViewModel.callgetMyprofile()
                                // }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    }
                    hideOverlay(requireActivity().supportFragmentManager)
                }
                is Resource1.Error -> {
                    hideOverlay(requireActivity().supportFragmentManager)
                    ErrorResponseCommonFile(requireActivity(), response.errorData, response.message, requireActivity().supportFragmentManager)
                    
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(requireActivity().supportFragmentManager)
                }
            }
        }
    }
    
    private fun callRequiredAPI() {
        profileviewViewModel.callDepartment()
        profileviewViewModel.callOrganization()
        profileviewViewModel.callAllManager()
        profileviewViewModel.callState()
        /*RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETDEPARTMENT, "", null, onFragmentCommunicator, fragmentManager)
            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETORGANIZATION, "", null, onFragmentCommunicator, fragmentManager)
            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETMANAGER, "", null, onFragmentCommunicator, fragmentManager)
            RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALL_STATE, "", null, onFragmentCommunicator, fragmentManager)
       */
    }
    
    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
    }
    
    private fun previewpopupsetWidget(view: View) {
        txtfullname = view.findViewById<View>(R.id.txtfullname) as TextView
        txtDesignation = view.findViewById<View>(R.id.txtDesignation) as TextView
        // txt1_firstName = (EditText) view.findViewById(R.id.txt1_firstName);
        txt1_Gender = view.findViewById<View>(R.id.txt1_Gender) as EditText
        //txt1_lastname = (EditText) view.findViewById(R.id.txt1_lastname);
        txt1_bloodgroup = view.findViewById<View>(R.id.txt1_bloodgroup) as EditText
        txt1_mobileNumber = view.findViewById<View>(R.id.txt1_mobileNumber) as EditText
        txt1_dob = view.findViewById<View>(R.id.txt1_dob) as EditText
        txt1_emailid = view.findViewById<View>(R.id.txt1_emailid) as EditText
        txt1_emergencyContactMobile = view.findViewById<View>(R.id.txt1_emergencyContactMobile) as EditText
        txt1_emergencyContactperson = view.findViewById<View>(R.id.txt1_emergencyContactperson) as EditText
        txt1_address = view.findViewById<View>(R.id.txt1_address) as EditText
        txt1_country = view.findViewById<View>(R.id.txt1_country) as EditText
        txt1_username = view.findViewById<View>(R.id.txt1_username) as EditText
        // txt1_confirmed = (TextView) view.findViewById(R.id.txt1_confirmed);
        txt1_department = view.findViewById<View>(R.id.txt1_department) as EditText
        txt1_designation = view.findViewById<View>(R.id.txt1_designation) as EditText
        txt1_doj = view.findViewById<View>(R.id.txt1_doj) as EditText
        txt1_addressDistrict = view.findViewById<View>(R.id.txt1_addressDistrict) as EditText
        txt1_addressState = view.findViewById<View>(R.id.txt1_addressState) as EditText
        txt1_employeeCode = view.findViewById<View>(R.id.txt1_employeeCode) as EditText
        txt1_manager = view.findViewById<View>(R.id.txt1_manager) as EditText
        txt1_organizations = view.findViewById<View>(R.id.txt1_organizations) as EditText
        // txt1_officelocation =(EditText)view.findViewById(R.id.txt1_officelocation);
        txt1_roles = view.findViewById<View>(R.id.txt1_roles) as EditText
        profileImage = view.findViewById<View>(R.id.profile_image) as ImageView
        profileImage!!.setImageResource(R.drawable.ic_account_profile_36dp)
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        btnSubmitPatientInfo = view.findViewById<View>(R.id.btnSubmitPatientInfo) as Button
        btnSubmitPatientInfo!!.setOnClickListener(this)
        btnSubmitPatientInfo!!.visibility = View.GONE
        cancel = view.findViewById<View>(R.id.cancel) as ImageView
        confirm = view.findViewById<View>(R.id.confirm) as ImageView
        listView = view.findViewById<View>(R.id.popup_list) as ListView
        hidePopup = view.findViewById<View>(R.id.hidePopup) as LinearLayout
        popup_header = view.findViewById<View>(R.id.popup_header) as TextView
        cancel!!.setOnClickListener(this)
        confirm!!.setOnClickListener(this)
        txt1_doj!!.setOnTouchListener(this)
        txt1_department!!.setOnTouchListener(this)
        txt1_manager!!.setOnTouchListener(this)
        txt1_organizations!!.setOnTouchListener(this)
        //txt1_officelocation.setOnTouchListener(this);
        // edt_confirmed.setOnTouchListener(this);
        //  edt_role.setOnTouchListener(this);
        txt1_doj!!.onFocusChangeListener = this
        txt1_department!!.onFocusChangeListener = this
        txt1_manager!!.onFocusChangeListener = this
        txt1_organizations!!.onFocusChangeListener = this
        // txt1_officelocation.setOnFocusChangeListener(this);
        /////////
        removeNumberTextInput(txt1_emergencyContactperson!!)
        txt1_bloodgroup!!.setOnTouchListener(this)
        txt1_dob!!.setOnTouchListener(this)
        txt1_addressState!!.setOnTouchListener(this)
        txt1_addressDistrict!!.setOnTouchListener(this)
        txt1_addressState!!.onFocusChangeListener = this
        txt1_addressDistrict!!.onFocusChangeListener = this
        txt1_dob!!.onFocusChangeListener = this
        txt1_bloodgroup!!.onFocusChangeListener = this
        listView!!.onItemClickListener = OnItemClickListener { parent, view, position, id ->
            selectedListItem1 = spinnerList[position]
            if (selectedListItem1 != null) {
                if (isState) {
                    txt1_addressState!!.setText(selectedListItem1!!.showText.toString())
                    txt1_addressState!!.hint = selectedListItem1!!.passText
                    txt1_addressDistrict!!.setText("")
                    txt1_addressDistrict!!.hint = "District"
                    val jsonObject2 = JSONObject()
                    try {
                        jsonObject2.put("body", selectedListItem1!!.showText)
                        profileviewViewModel.callDistrict(selectedListItem1!!.showText)
                        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, onFragmentCommunicator, null)
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                    setNext()
                } else if (isDistrict) {
                    txt1_addressDistrict!!.setText(selectedListItem1!!.showText.toString())
                    txt1_addressDistrict!!.hint = selectedListItem1!!.passText
                    setNext()
                } else if (isGender) {
                    txt1_Gender!!.setText(selectedListItem1!!.showText)
                    txt1_Gender!!.hint = selectedListItem1!!.passText
                } else if (isbloodGroup) {
                    txt1_bloodgroup!!.setText(selectedListItem1!!.showText)
                    txt1_bloodgroup!!.hint = selectedListItem1!!.passText
                }
                if (isDepartment) {
                    txt1_department!!.setText(selectedListItem1!!.showText.toString())
                    txt1_department!!.hint = selectedListItem1!!.passText
                    setNext()
                } else if (isOrganization) {
                    txt1_organizations!!.setText(selectedListItem1!!.showText.toString())
                    txt1_organizations!!.hint = selectedListItem1!!.passText
                    setNext()
                } else if (isManager) {
                    txt1_manager!!.setText(selectedListItem1!!.showText.toString())
                    txt1_manager!!.hint = selectedListItem1!!.passText
                    setNext()
                }
                /*else if(isOffceLocation){
                        txt1_officelocation.setText(selectedListItem1.getShowText().toString());
                        txt1_officelocation.setHint(selectedListItem1.getPassText());
                        setNext();
                    }*/
            }
            hidePopup!!.startAnimation(bottomDown)
            hidePopup!!.visibility = View.INVISIBLE
        }
        setTypeFace(mContext!!, FontSelection.openSans_Bold, popup_header!!)
        txt1_Gender!!.setOnTouchListener(this)
        txt1_Gender!!.onFocusChangeListener = this
        checkNextBtnVisibility()
        
        ///set preview data
        handler = Handler(mContext!!.applicationContext.mainLooper)
        profileImage!!.setOnClickListener { selectImage() }
    }
    
    var focusView: View? = null
    private fun validatePatientData(): Boolean {
        //  txt1_firstName,txt1_lastname,txt1_Gender,txt1_bloodgroup,txt1_dob,txt1_emailid,txt1_emergencyContactMobile,txt1_emergencyContactperson,txt1_address,txt1_addressDistrict,txt1_addressState,txt1_country;
        
        
        //txt1_firstName.setError(null);
        //txt1_lastname.setError(null);
        txt1_Gender!!.error = null
        txt1_bloodgroup!!.error = null
        txt1_dob!!.error = null
        txt1_emailid!!.error = null
        txt1_emergencyContactMobile!!.error = null
        txt1_emergencyContactperson!!.error = null
        txt1_address!!.error = null
        txt1_addressDistrict!!.error = null
        txt1_addressState!!.error = null
        txt1_country!!.error = null
        txt1_mobileNumber!!.error = null
        txt1_designation!!.error = null
        txt1_doj!!.error = null
        txt1_employeeCode!!.error = null
        txt1_department!!.error = null
        
        // edt_confirmed.setError(null);
        txt1_manager!!.error = null
        txt1_organizations!!.error = null
        // txt1_officelocation.setError(null);
        // edt_role.setError(null);
        val designation = txt1_designation!!.text.toString()
        val doj = txt1_doj!!.text.toString()
        val empcode = txt1_employeeCode!!.text.toString()
        val department = txt1_department!!.text.toString()
        
        // String confirmed = edt_confirmed.getText().toString();
        val manager = txt1_manager!!.text.toString()
        val organization = txt1_organizations!!.text.toString()
        // String officelocation = txt1_officelocation.getText().toString();
        
        
        // String firstname = txt1_firstName.getText().toString();
        // String lastname = txt1_lastname.getText().toString();
        val gender = txt1_Gender!!.text.toString()
        val bloodgroup = txt1_bloodgroup!!.text.toString()
        val dob = txt1_dob!!.text.toString()
        val emailid = txt1_emailid!!.text.toString()
        val emrg_contactnumber = txt1_emergencyContactMobile!!.text.toString()
        val emrg_contactperson = txt1_emergencyContactperson!!.text.toString()
        val address = txt1_address!!.text.toString()
        val district = txt1_addressDistrict!!.text.toString()
        val state = txt1_addressState!!.text.toString()
        val country = txt1_country!!.text.toString()
        val mobileNumber = txt1_mobileNumber!!.text.toString()
        var cancel = false
        try {
            
            
            // Check for a valid password, if the user entered one.
            /*if (TextUtils.isEmpty(firstname)) {
                txt1_firstName.setError(getString(R.string.error_fistname));
                focusView = txt1_firstName;
                cancel = true;
            } else if (TextUtils.isEmpty(lastname)) {
                txt1_lastname.setError(getString(R.string.error_lastname));

                focusView = txt1_lastname;
                cancel = true;
            } else*/
            if (!ValidationRegex.isValidPhoneNumber(txt1_mobileNumber, getString(R.string.error__contact_name))) {
                // edt_contactNumber.setError(null);
                //            mobile_edittext.requestFocus();
                focusView = txt1_mobileNumber
                cancel = true
                //            return ret;
            } else if (TextUtils.isEmpty(gender)) {
                txt1_Gender!!.error = getString(R.string.error_gender)
                /* Snackbar snackbar = Snackbar
                    .make(txt1_Gender, getString(R.string.error_gender), Snackbar.LENGTH_SHORT);

            snackbar.show();*/focusView = txt1_Gender
                cancel = true
            } else if (TextUtils.isEmpty(dob)) {
                txt1_dob!!.error = getString(R.string.error_dob)
                focusView = txt1_dob
                cancel = true
            } else if (!ValidationRegex.isEmailAddress(txt1_emailid, true)) {
                // edt_contactNumber.setError(null);
                //            mobile_edittext.requestFocus();
                focusView = txt1_emailid
                cancel = true
                //            return ret;
            } else if (!ValidationRegex.isValidPhoneNumber(txt1_emergencyContactMobile, getString(R.string.error_emergency_number))) {
                // edt_contactNumber.setError(null);
                //            mobile_edittext.requestFocus();
                focusView = txt1_emergencyContactMobile
                cancel = true
                //            return ret;
            } else if (TextUtils.isEmpty(emrg_contactperson)) {
                txt1_emergencyContactperson!!.error = getString(R.string.error_emergency_contact_name)
                focusView = txt1_emergencyContactperson
                cancel = true
            } /*else if (TextUtils.isEmpty(address)) {
            txt1_address.setError(getString(R.string.error_address));
            focusView = txt1_address;
            cancel = true;
        }*/ else if (TextUtils.isEmpty(state)) {
                txt1_addressState!!.error = "Select Common"
                focusView = txt1_addressState
                cancel = true
            } else if (TextUtils.isEmpty(district)) {
                txt1_addressDistrict!!.error = "Select District"
                focusView = txt1_addressDistrict
                cancel = true
            } /*else if (TextUtils.isEmpty(country)) {
            txt1_country.setError(getString(R.string.error_country));
            focusView = txt1_country;
            cancel = true;
        }*/ else if (TextUtils.isEmpty(department)) {
                txt1_department!!.error = getString(R.string.error_dept)
                focusView = txt1_department
                cancel = true
            }
            
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return cancel
    }
    
    private fun checkNextBtnVisibility() {
        txt1_Gender!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
                Log.v("foucus", "gender")
            }
            
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                Log.v("foucus", "gender $s")
            }
            
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_bloodgroup!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                setNext()
            }
            
            override fun afterTextChanged(s: Editable) {}
        })
        txt1_dob!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_emailid!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_emergencyContactMobile!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_emergencyContactperson!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_address!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_addressDistrict!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_addressState!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_country!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        
        ///
        txt1_designation!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_doj!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_employeeCode!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_department!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_manager!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        txt1_organizations!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
    }
    
    private fun setNext() {
        if (!validatePatientData()) {
        } else {
        }
    }
    
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        super.onCreateOptionsMenu(menu, inflater)
        menu.clear()
        inflater.inflate(R.menu.menu_profile, menu)
    }
    
    override fun onPrepareOptionsMenu(menu: Menu) {
        super.onPrepareOptionsMenu(menu)
        val checkable = menu.findItem(R.id.action_edit)
        checkable.isChecked = isChecked
    }
    
    private var isChecked = false
    
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            android.R.id.home -> {
                mContext!!.onBackPressed()
                return true
            }
            R.id.action_logout -> logoutDialog1()
            R.id.action_change_password -> {
                val intent = Intent(mContext, ChangePasswordActivity::class.java)
                startActivity(intent)
                //  Toast.makeText(mContext, "Cooming soon!", Toast.LENGTH_SHORT).show();
                return true
            }
            R.id.action_edit -> {
                val userRoles = sharedPreferenceManager!!.getStringValue(Constant.ROLEJOB, "")
                if (userRoles!!.contains(Constant.ROLE_SUPERADMIN)) {
                    
                    // jsonObject1.put("body", profileResponse!!.entityId.toString() + "")
                    // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETPROFILE_BYID_SUPADMIN, jsonObject1, onFragmentCommunicator, fragmentManager)
                    
                    profileviewViewModel.callgetUserProfile(profileResponse!!.entityId.toString() + "")
                } else {
                    isChecked = !item.isChecked
                    item.isChecked = isChecked
                    if (isChecked) {
                        btnSubmitPatientInfo!!.visibility = View.VISIBLE
                        // txt1_firstName.setEnabled(true);
                        // txt1_Gender.setEnabled(true);
                        //txt1_lastname.setEnabled(true);
                        txt1_bloodgroup!!.isEnabled = true
                        txt1_mobileNumber!!.isEnabled = true
                        //txt1_dob.setEnabled(true);
                        // txt1_emailid.setEnabled(true);
                        txt1_emergencyContactMobile!!.isEnabled = true
                        txt1_emergencyContactperson!!.isEnabled = true
                        txt1_address!!.isEnabled = true
                        txt1_country!!.isEnabled = true
                        //txt1_username.setEnabled(true);
                        //  txt1_confirmed.setEnabled(true);
                        txt1_department!!.isEnabled = true
                        txt1_designation!!.isEnabled = true
                        // txt1_officelocation.setEnabled(true);
                        
                        //  txt1_doj.setEnabled(true);
                        txt1_addressDistrict!!.isEnabled = true
                        txt1_addressState!!.isEnabled = true
                        //   txt1_employeeCode.setEnabled(true);
                        //   txt1_manager.setEnabled(true);
                        // txt1_organizations.setEnabled(true);
                        //  txt1_roles.setEnabled(true);
                    } else {
                        
                        //txt1_firstName.setError(null);
                        //txt1_lastname.setError(null);
                        txt1_Gender!!.error = null
                        txt1_bloodgroup!!.error = null
                        txt1_dob!!.error = null
                        txt1_emailid!!.error = null
                        txt1_emergencyContactMobile!!.error = null
                        txt1_emergencyContactperson!!.error = null
                        txt1_address!!.error = null
                        txt1_addressDistrict!!.error = null
                        txt1_addressState!!.error = null
                        txt1_country!!.error = null
                        txt1_mobileNumber!!.error = null
                        txt1_designation!!.error = null
                        txt1_doj!!.error = null
                        txt1_employeeCode!!.error = null
                        txt1_department!!.error = null
                        
                        // edt_confirmed.setError(null);
                        txt1_manager!!.error = null
                        txt1_organizations!!.error = null
                        //   txt1_officelocation.setError(null);
                        // edt_role.setError(null);
                        btnSubmitPatientInfo!!.visibility = View.GONE
                        //  txt1_firstName.setEnabled(false);
                        //  txt1_Gender.setEnabled(false);
                        // txt1_lastname.setEnabled(false);
                        txt1_bloodgroup!!.isEnabled = false
                        txt1_mobileNumber!!.isEnabled = false
                        
                        //  txt1_dob.setEnabled(false);
                        //  txt1_emailid.setEnabled(false);
                        txt1_emergencyContactMobile!!.isEnabled = false
                        txt1_emergencyContactperson!!.isEnabled = false
                        txt1_address!!.isEnabled = false
                        txt1_country!!.isEnabled = false
                        //  txt1_username.setEnabled(false);
                        //  txt1_confirmed.setEnabled(false);
                        txt1_department!!.isEnabled = false
                        txt1_designation!!.isEnabled = false
                        
                        // txt1_doj.setEnabled(false);
                        txt1_addressDistrict!!.isEnabled = false
                        
                        // txt1_officelocation.setEnabled(false);
                        txt1_addressState!!.isEnabled = false
                        // txt1_employeeCode.setEnabled(false);
                        //  txt1_manager.setEnabled(false);
                        //   txt1_organizations.setEnabled(false);
                        //  txt1_roles.setEnabled(false);
                    }
                }
                return true
            }
            else -> return super.onOptionsItemSelected(item)
        }
        return super.onOptionsItemSelected(item)
    }
    
    // TODO: Rename method, update argument and hook method into UI event
    fun onButtonPressed(uri: Uri?) {
        mListener?.onFragmentInteraction(uri)
    }
    
    private fun savePatient(jsonObject1: JSONObject) {
        
        //  if (!validatePatientData()) {
        if (!validatePatientData()) {
            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.PUT, activity, ApiRequestReferralCode.EDITUSER, jsonObject1, onFragmentCommunicator, fragmentManager)
            val gson = Gson()
            var getProfileResponse = gson.fromJson(jsonObject1.toString(), GetProfileResponse::class.java)
            profileviewViewModel.callEditProfile(getProfileResponse)
        } else {
            focusView!!.requestFocus()
        }
        /*  } else {

            focusView.requestFocus();


        }*/
    }
    
    override fun onClick(v: View) {
        when (v.id) {
            R.id.btnSubmitPatientInfo -> try {
                val designation = txt1_designation!!.text.toString()
                val doj = txt1_doj!!.text.toString()
                val empcode = txt1_employeeCode!!.text.toString()
                
                // String firstname = txt1_firstName.getText().toString();
                //  String lastname = txt1_lastname.getText().toString();
                val gender = txt1_Gender!!.text.toString()
                val bloodgroup = txt1_bloodgroup!!.text.toString()
                val dob = txt1_dob!!.text.toString()
                val emailid = txt1_emailid!!.text.toString()
                val emrg_contactnumber = txt1_emergencyContactMobile!!.text.toString()
                val emrg_contactperson = txt1_emergencyContactperson!!.text.toString()
                val address = txt1_address!!.text.toString()
                val district = txt1_addressDistrict!!.text.toString() + ""
                val state = txt1_addressState!!.text.toString() + ""
                val country = txt1_country!!.text.toString()
                val mobileNumber = txt1_mobileNumber!!.text.toString()
                //String confirmed = txt1_confirmed.getText().toString();
/////////////////////
                
                //  String confirmed = edt_confirmed.getText().toString();
                // String managerId = txt1_manager.getHint() + "";
                // String managerName = txt1_manager.getText().toString();
                /*  ArrayList<Role> roleArrayList = new ArrayList<>();
                    for(int i=0;i<roles.length;i++){
                        Role role1 = new Role();
                        role1.setRolename(roles[i]);
                        roleArrayList.add(role1);
                    }
                    ArrayList<Organization> orgArrayList = new ArrayList<>();
                    for(int i=0;i<organizations.length;i++){
                        Organization org = new Organization();
                        org.setOrgName(organizations[i]);
                        org.setEntityId(Integer.parseInt(orgCheckboxState.get(organizations[i])));
                        orgArrayList.add(org);
                    }*/
                //String organizationEntityID = txt1_organizations.getHint() + "";
                // String orgName = txt1_organizations.getText().toString();
                
                //String officelocation = txt1_officelocation.getText().toString();
                //String department = edt_department.getHint()+ ","+edt_department.getText().toString();
                val department = txt1_department!!.text.toString() /*+ "," + txt1_department.getText().toString()*/
                
                
                //////////
                var profileResponse1: GetProfileResponse? = GetProfileResponse()
                profileResponse1 = profileResponse
                // profileResponse1.setFirstName(firstname);
                // profileResponse1.setLastName(lastname);
                profileResponse1!!.mobileNumber = mobileNumber
                profileResponse1.gender = gender
                profileResponse1.bloodGroup = bloodgroup
                //profileResponse1.setDob(Utility.stringTolong(dob));
                profileResponse1.emailId = emailid
                profileResponse1.emergencyContactMobile = emrg_contactnumber
                profileResponse1.emergencyContactPerson = emrg_contactperson
                profileResponse1.address = address
                profileResponse1.district = district
                profileResponse1.state = state
                profileResponse1.country = country
                //  profileResponse1.setUserName(emailid);
                profileResponse1.confirmed = true
                profileResponse1.department = department
                profileResponse1.entityId = profileResponse!!.entityId
                //check set confirm in API request
                /*try {
                        if (txt1_confirmed.getText().toString().equalsIgnoreCase("YES")) {
                            profileResponse1.setConfirmed(true);
                        } else {
                            profileResponse1.setConfirmed(false);
                        }
                    } catch (Exception e) {
                        profileResponse1.setConfirmed(true);
                    }*/
                
                // profileResponse1.setDesignation(designation);
                // profileResponse1.setDoj(Utility.stringTolong(doj));
                // profileResponse1.setEmployeeCode(empcode);
                
                //  profileResponse1.setOfficelocation(officelocation);
                
                // profileResponse1.setConfirmed(confirmed);
                /*Manager manager1 = new Manager();
                    manager1.setEntityId(Long.parseLong(managerId));
                    manager1.setEmailId(managerName);
                    profileResponse1.setManager(manager1);*/
                val organization1 = Organization()
                //organization1.setEntityId(Integer.parseInt(organizationEntityID));
                // organization1.setOrgName(orgName);
                val organizationArrayList = ArrayList<Organization>()
                organizationArrayList.add(organization1)
                if (!selectedimageurl.equals("", ignoreCase = true)) {
                    profileResponse1.profileImage = selectedimageurl
                }
                // profileResponse1.setOrganizations(organizationArrayList);
                /*String role = "ROLE_USER";
                    Role role1 = new Role();
                    ArrayList<Role> roleArrayList = new ArrayList<>();
                    role1.setRolename(role);
                    roleArrayList.add(role1);
                    profileResponse1.setRoles(roleArrayList);*/
                /*profileResponse1.setEntityId(profileResponse.getEntityId());
                    profileResponse1.setRoles(profileResponse.getRoles());
*/
                val gson1 = Gson()
                val json = gson1.toJson(profileResponse1)
                // final JSONObject jsonObject1 = null;
                try {
                    val jsonObject1 = JSONObject(json)
                    savePatient(jsonObject1)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            R.id.cancel -> {
                //setEnabled();
                // selectedListItem = "";
                selectedListItem1 = null
                hidePopup!!.startAnimation(bottomDown)
                hidePopup!!.visibility = View.INVISIBLE
            }
        }
    }
    
    override fun onTouch(v: View, event: MotionEvent): Boolean {
        when (v.id) {
            R.id.txt1_dob -> if (MotionEvent.ACTION_UP == event.action) {
                ////////////////////////////////////////////////////
                hideSoftKeyboard(activity)
                val mYear: Int
                val mMonth: Int
                val mDay: Int
                
                // Get Current Date
                val c = Calendar.getInstance()
                var selecteddate = ""
                if (TextUtils.isEmpty(txt1_dob!!.text.toString())) {
                    mYear = c[Calendar.YEAR]
                    mMonth = c[Calendar.MONTH]
                    mDay = c[Calendar.DAY_OF_MONTH]
                } else {
                    selecteddate = txt1_dob!!.text.toString()
                    val ss = selecteddate.split("/").toTypedArray()
                    mDay = ss[0].toInt()
                    mMonth = ss[1].toInt() - 1
                    mYear = ss[2].toInt()
                }
                //////
                val datePickerDialog1 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                    val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year /*format2LenStr(dayOfMonth)*/
                    txt1_dob!!.setText(entereddob)
                    setNext()
                }, mYear, mMonth, mDay)
                datePickerDialog1.datePicker.maxDate = System.currentTimeMillis()
                datePickerDialog1.show()
            }
            R.id.txt1_bloodgroup -> if (MotionEvent.ACTION_UP == event.action) {
                isDistrict = false
                isState = false
                isGender = false
                isbloodGroup = true
                isManager = false
                isOffceLocation = false
                isDepartment = false
                isOrganization = false
                txt1_addressState!!.error = null
                spinnerList = ArrayList()
                popup_header!!.text = "Select Blood Group"
                spinnerList = ArrayList()
                val dto = spinnerDto()
                dto.showText = "A"
                dto.passText = "A"
                spinnerList.add(dto)
                val dto1 = spinnerDto()
                dto1.showText = "A+"
                dto1.passText = "A+"
                spinnerList.add(dto1)
                val dto2 = spinnerDto()
                dto2.showText = "B"
                dto2.passText = "B"
                spinnerList.add(dto2)
                val dto3 = spinnerDto()
                dto3.showText = "AB"
                dto3.passText = "AB+"
                spinnerList.add(dto3)
                val dto4 = spinnerDto()
                dto4.showText = "O"
                dto4.passText = "O"
                spinnerList.add(dto4)
                setPopupListAdapterProject(spinnerList)
            }
            R.id.txt1_addressState -> if (MotionEvent.ACTION_UP == event.action) {
                try {
                    if (stateResultDtos.size > 0) {
                        isDistrict = false
                        isState = true
                        isGender = false
                        isbloodGroup = false
                        isManager = false
                        isOffceLocation = false
                        isDepartment = false
                        isOrganization = false
                        txt1_addressState!!.error = null
                        spinnerList = ArrayList()
                        popup_header!!.text = "SELECT STATE"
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
                        Toast.makeText(mContext, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                        profileviewViewModel.callState()
                        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALL_STATE, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                    }
                    
                    // }
                } catch (e: Exception) {
                }
            }
            R.id.txt1_addressDistrict -> if (MotionEvent.ACTION_UP == event.action) {
                if (TextUtils.isEmpty(txt1_addressState!!.text.toString())) {
                    txt1_addressState!!.error = "Select Common First!"
                    txt1_addressState!!.requestFocus()
                    return false
                }
                try {
                    if (districtResultDto.size > 0) {
                        txt1_addressState!!.error = null
                        isDistrict = true
                        isState = false
                        isGender = false
                        isbloodGroup = false
                        isManager = false
                        isOffceLocation = false
                        isDepartment = false
                        isOrganization = false
                        spinnerList = ArrayList()
                        popup_header!!.text = "SELECT DISTRICT"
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
                        Toast.makeText(mContext, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                        val jsonObject2 = JSONObject()
                        try {
                            jsonObject2.put("body", selectedListItem1!!.showText)
                            profileviewViewModel.callDistrict(selectedListItem1!!.showText)
                            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, onFragmentCommunicator, null)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                    }
                    
                    // }
                } catch (e: Exception) {
                }
            }
            R.id.txt1_Gender -> if (MotionEvent.ACTION_UP == event.action) {
                isDistrict = false
                isState = false
                isGender = true
                isbloodGroup = false
                isManager = false
                isOffceLocation = false
                isDepartment = false
                isOrganization = false
                spinnerList = ArrayList()
                popup_header!!.text = "SELECT GENDER"
                spinnerList = ArrayList()
                try {
                    val dto1 = spinnerDto()
                    dto1.showText = "Male"
                    dto1.passText = "Male"
                    spinnerList.add(dto1)
                    val dto2 = spinnerDto()
                    dto2.showText = "Female"
                    dto2.passText = "Female"
                    spinnerList.add(dto2)
                    val dto3 = spinnerDto()
                    dto3.showText = "Trans Gender"
                    dto3.passText = "Trans Gender"
                    spinnerList.add(dto3)
                    setPopupListAdapterProject(spinnerList)
                    
                    // }
                } catch (e: Exception) {
                }
            }
            R.id.txt1_doj -> if (MotionEvent.ACTION_UP == event.action) {
                ////////////////////////////////////////////////////
                hideSoftKeyboard(activity)
                val mYear: Int
                val mMonth: Int
                val mDay: Int
                
                // Get Current Date
                val c = Calendar.getInstance()
                var selecteddate = ""
                if (TextUtils.isEmpty(txt1_doj!!.text.toString())) {
                    mYear = c[Calendar.YEAR]
                    mMonth = c[Calendar.MONTH]
                    mDay = c[Calendar.DAY_OF_MONTH]
                } else {
                    selecteddate = txt1_doj!!.text.toString()
                    val ss = selecteddate.split("/").toTypedArray()
                    mDay = ss[0].toInt()
                    mMonth = ss[1].toInt() - 1
                    mYear = ss[2].toInt()
                }
                //////
                val datePickerDialog1 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                    val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year /*format2LenStr(dayOfMonth)*/
                    txt1_doj!!.setText(entereddob)
                    setNext()
                }, mYear, mMonth, mDay)
                datePickerDialog1.datePicker.maxDate = System.currentTimeMillis()
                datePickerDialog1.show()
            }
            R.id.txt1_manager -> if (MotionEvent.ACTION_UP == event.action) {
                try {
                    if (mngrList.size > 0) {
                        isDepartment = false
                        isOrganization = false
                        isManager = true
                        isOffceLocation = false
                        isDistrict = false
                        isState = false
                        isGender = false
                        isbloodGroup = false
                        txt1_manager!!.error = null
                        spinnerList = ArrayList()
                        popup_header!!.text = "Select Manager"
                        spinnerList = ArrayList()
                        var i = 0
                        while (i < mngrList.size) {
                            val dto = spinnerDto()
                            dto.showText = mngrList[i].selectionvalue
                            dto.passText = mngrList[i].selectionid
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    } else {
                        Toast.makeText(mContext, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                        profileviewViewModel.callAllManager()
                        // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETMANAGER, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                    }
                    
                    // }
                } catch (e: Exception) {
                }
            }
            R.id.txt1_organizations -> if (MotionEvent.ACTION_UP == event.action) {
                isDepartment = false
                isOrganization = true
                isManager = false
                isOffceLocation = false
                isDistrict = false
                isState = false
                isGender = false
                isbloodGroup = false
                txt1_organizations!!.error = null
                spinnerList = ArrayList()
                popup_header!!.text = "Select Organization"
                spinnerList = ArrayList()
                try {
                    if (orgList.size > 0) {
                        var i = 0
                        while (i < orgList.size) {
                            val dto = spinnerDto()
                            dto.showText = orgList[i].selectionvalue
                            dto.passText = orgList[i].selectionid
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    } else {
                        Toast.makeText(mContext, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                        profileviewViewModel.callOrganization()
                        //  RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETORGANIZATION, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                    }
                } catch (e: Exception) {
                }
            }
            R.id.txt1_department -> if (MotionEvent.ACTION_UP == event.action) {
                try {
                    if (DeptList.size > 0) {
                        isDepartment = true
                        isOrganization = false
                        isManager = false
                        isOffceLocation = false
                        isDistrict = false
                        isState = false
                        isGender = false
                        isbloodGroup = false
                        txt1_manager!!.error = null
                        spinnerList = ArrayList()
                        popup_header!!.text = "Select Department"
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
                        Toast.makeText(mContext, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                        profileviewViewModel.callDepartment()
                        //  RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETDEPARTMENT, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                    }
                    
                    // }
                } catch (e: Exception) {
                }
            }
        }
        return true
    }
    
    override fun onFocusChange(v: View, hasFocus: Boolean) {
        when (v.id) {
            R.id.txt1_addressState -> hideSoftKeyboard(activity)
            R.id.txt1_addressDistrict -> hideSoftKeyboard(activity)
            R.id.txt1_Gender -> hideSoftKeyboard(activity)
            R.id.txt1_doj -> hideSoftKeyboard(activity)
            R.id.txt1_department -> hideSoftKeyboard(activity)
            R.id.txt1_organizations -> hideSoftKeyboard(activity)
            R.id.txt1_manager -> hideSoftKeyboard(activity)
        }
    }
    
    var dialog: Dialog? = null
    private fun logoutDialog1() {
        // custom dialog
        dialog = Dialog(mContext!!, R.style.Theme_Dialog)
        // dialog.setTitle("Title...");
        dialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = mContext!!.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_logout, null)
        dialog!!.setContentView(v)
        val txtCross = dialog!!.findViewById<View>(R.id.txtCross) as TextView
        //final EditText edt_remarks = (EditText) dialog.findViewById(R.id.edt_remarks);
        val btnSubmit = dialog!!.findViewById<View>(R.id.btnSubmit) as Button
        val btnCancel = dialog!!.findViewById<View>(R.id.btnCancel) as Button
        btnSubmit.setOnClickListener {
            sharedPreferenceManager!!.setStringValue(Constant.USERTOKEN, "")
            val i = Intent(mContext, LoginNewActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(i)
            mContext!!.finish()
        }
        btnCancel.setOnClickListener { dialog!!.dismiss() }
        txtCross.setOnClickListener { dialog!!.dismiss() }
        dialog!!.show()
    }
    
    interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        fun onFragmentInteraction(uri: Uri?)
    }
    
    private fun setProfileData(profileResponse: GetProfileResponse?) {
        ///set preview data
        //set Image
        if (profileResponse!!.profileImage != null && !profileResponse.profileImage.equals("", ignoreCase = true)) {
            /* handler.post(new Runnable() {
                @Override
                public void run() {

                    Glide.with(mContext)
                            .load(profileResponse.getProfileImage())
                            .centerCrop()
                           // .placeholder(R.drawable.ic_account_profile_36dp)
                            //.placeholder(R.drawable.ic_account_profile_36dp)
                            .into(profileImage);

                }
            });*/
        }
        
        /////////////
        txtfullname!!.text = profileResponse.firstName + " " + profileResponse.lastName
        txtDesignation!!.text = if (profileResponse.designation == null) "" else profileResponse.designation + ""
        // txt1_firstName.setText((profileResponse.getFirstName() ==null? "":profileResponse.getDesignation() + ""));
        txt1_Gender!!.setText(if (profileResponse.gender == null) "" else profileResponse.gender + "")
        // txt1_lastname.setText((profileResponse.getLastName() ==null? "":profileResponse.getDesignation() + ""));
        txt1_bloodgroup!!.setText(if (profileResponse.bloodGroup == null) "" else profileResponse.gender + "")
        txt1_mobileNumber!!.setText(if (profileResponse.mobileNumber == null) "" else profileResponse.mobileNumber + "")
        txt1_dob!!.setText(if (profileResponse.dob == null) "" else longToString(profileResponse.dob) + "")
        txt1_emailid!!.setText(if (profileResponse.emailId == null) "" else profileResponse.emailId + "")
        txt1_emergencyContactMobile!!.setText(if (profileResponse.emergencyContactMobile == null) "" else profileResponse.emergencyContactMobile + "")
        txt1_emergencyContactperson!!.setText(if (profileResponse.emergencyContactMobile == null) "" else profileResponse.emergencyContactMobile + "")
        txt1_address!!.setText(if (profileResponse.address == null) "" else profileResponse.address + "")
        txt1_country!!.setText(if (profileResponse.country == null) "" else profileResponse.country + "")
        txt1_username!!.setText(if (profileResponse.userName == null) "" else profileResponse.userName + "")
        //txt1_confirmed.setText((profileResponse.getConfirmed() ? "YES" : "NO");
        txt1_department!!.setText(if (profileResponse.department == null) "" else profileResponse.department + "")
        txt1_designation!!.setText(if (profileResponse.designation == null) "" else profileResponse.designation + "")
        //txt1_officelocation.setText((TextUtils.isEmpty(profileResponse.getOfficelocation())?"":profileResponse.getOfficelocation());
        txt1_doj!!.setText(if (profileResponse.doj == null) "" else longToString(profileResponse.doj) + "")
        txt1_addressDistrict!!.setText(if (profileResponse.district == null) "" else profileResponse.district + "")
        txt1_addressState!!.setText(if (profileResponse.state == null) "" else profileResponse.state + "")
        txt1_employeeCode!!.setText(if (profileResponse.employeeCode == null) "" else profileResponse.employeeCode + "")
        try {
            // txt1_manager.setText(profileResponse.getManager().getFirstName() + " " + profileResponse.getManager().getLastName());
            var mulorg = ""
            if (profileResponse.organizations != null && profileResponse.organizations.size > 0) {
                for (j in profileResponse.organizations.indices) {
                    mulorg = if (j == profileResponse.organizations.size - 1) {
                        mulorg + profileResponse.organizations[j].orgName
                    } else {
                        mulorg + profileResponse.organizations[j].orgName + ","
                    }
                }
            }
            txt1_organizations!!.setText(mulorg)
            var mulrole = ""
            if (profileResponse.roles != null && profileResponse.roles.size > 0) {
                for (j in profileResponse.roles.indices) {
                    mulrole = if (j == profileResponse.roles.size - 1) {
                        mulrole + profileResponse.roles[j].rolename
                    } else {
                        mulrole + profileResponse.roles[j].rolename + ","
                    }
                }
            }
            txt1_roles!!.setText(mulrole)
            ///
        } catch (e: Exception) {
            e.printStackTrace()
        }
        // txt1_firstName.setEnabled(false);
        txt1_Gender!!.isEnabled = false
        // txt1_lastname.setEnabled(false);
        txt1_bloodgroup!!.isEnabled = false
        txt1_mobileNumber!!.isEnabled = false
        txt1_dob!!.isEnabled = false
        txt1_emailid!!.isEnabled = false
        txt1_emergencyContactMobile!!.isEnabled = false
        txt1_emergencyContactperson!!.isEnabled = false
        txt1_address!!.isEnabled = false
        txt1_country!!.isEnabled = false
        txt1_username!!.isEnabled = false
        //txt1_confirmed.setEnabled(false);
        txt1_department!!.isEnabled = false
        txt1_designation!!.isEnabled = false
        txt1_doj!!.isEnabled = false
        txt1_addressDistrict!!.isEnabled = false
        txt1_addressState!!.isEnabled = false
        txt1_employeeCode!!.isEnabled = false
        txt1_manager!!.isEnabled = false
        txt1_organizations!!.isEnabled = false
        //txt1_officelocation.setEnabled(false);
        txt1_roles!!.isEnabled = false
        txt1_emergencyContactMobile!!.error = null
    }
    
    lateinit var profileResponse: GetProfileResponse
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                ApiRequestReferralCode.UPLOADPROFILE_IMG -> try {
                    if (jobject!!.getString("status").equals("SUCCESS", ignoreCase = true)) {
                        // imgRemove.setVisibility(View.VISIBLE);
                        Log.d("response", jobject.toString())
                        selectedimageurl = jobject.getString("filePath")
                        //   {"fileName":"5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","filePath":"\/uploadFile\/ticktaskupload\/5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","status":"SUCCESS"}
                    }
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
//                ApiRequestReferralCode.GETMYPROFIEL -> {
//                    try {
//                        if (jobject!!.has("entityId")) {
//                            val gson = Gson()
//                            profileResponse = gson.fromJson(jobject.toString(), GetProfileResponse::class.java)
//                            callRequiredAPI()
//                            val jsonObject2 = JSONObject()
//                            try {
//                                //jsonObject2.put("body", profileResponse.state)
//
//                               // RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, this, null)
//                                profileviewViewModel.callDistrict(profileResponse.state)
//                            } catch (e: JSONException) {
//                                e.printStackTrace()
//                            }
//                            setProfileData(profileResponse)
//                        }
//                    } catch (e: Exception) {
//                        e.printStackTrace()
//                    }
//                    hideOverlay(requireActivity().supportFragmentManager)
//                }
//                ApiRequestReferralCode.GETPROFILE_BYID -> {
//                    try {
//                        if (jobject!!.has("entityId")) {
//                            val gson = Gson()
//                            profileResponse = gson.fromJson(jobject.toString(), GetProfileResponse::class.java)
//                            callRequiredAPI()
//                            val jsonObject2 = JSONObject()
//                            try {
//                               // jsonObject2.put("body", profileResponse.state)
//                                //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, this, null)
//                                profileviewViewModel.callDistrict(profileResponse.state)
//                            } catch (e: JSONException) {
//                                e.printStackTrace()
//                            }
//                            setProfileData(profileResponse)
//                        }
//                    } catch (e: Exception) {
//                        e.printStackTrace()
//                    }
//                    hideOverlay(requireActivity().supportFragmentManager)
//                }
                /*ApiRequestReferralCode.GETPROFILE_BYID_SUPADMIN -> {
                    try {
                        if (jobject!!.has("entityId")) {
                            // String userRoles = sharedPreferenceManager.getStringValue(Constant.ROLEJOB, "");
                            val gson = Gson()
                            profileResponse = gson.fromJson(jobject.toString(), GetProfileResponse::class.java)
                            //Gson gson1 = new Gson();
                            val json = gson.toJson(profileResponse)
                            val jsonObject1: JSONObject
                            try {
                                jsonObject1 = JSONObject(json)
                                sharedPreferenceManager!!.setPatientDetails(jsonObject1)
                            } catch (e: JSONException) {
                                e.printStackTrace()
                            }
                            val bundle = Bundle()
                            bundle.putBoolean(Constant.isActivityEditMode, true)
                            navController!!.navigate(R.id.action_profileViewFragment_to_userAddEditFragment, bundle)
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                    hideOverlay(requireActivity().supportFragmentManager)
                }*/
                /*ApiRequestReferralCode.GETALL_STATE -> try {

                    stateResultDtos = ArrayList()
                    val gson = Gson()
                    var i = 0
                    while (i < jsonArray!!.length()) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
                            stateResultDtos.add(patientResponseDto)
                            
                            if (profileResponse!=null && profileResponse!!.state.equals(patientResponseDto.selectionid, ignoreCase = true)) {
                                txt1_addressState!!.setText(patientResponseDto.selectionvalue)
                            }
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        } catch (e: NullPointerException) {
                            e.printStackTrace()
                        }
                        i++
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }*/
                /*ApiRequestReferralCode.GETALLDISTRICT -> try {

                    districtResultDto = ArrayList()
                    val gson = Gson()
                    var i = 0
                    while (i < jsonArray!!.length()) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            // stateDto = gson.fromJson(String.valueOf(jobject), StateDto.class);
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
                            districtResultDto.add(patientResponseDto)
                            //  if (CreateUsermainFragment.isActivityEdit) {
                            if (profileResponse!=null && profileResponse!!.district.equals(patientResponseDto.selectionid, ignoreCase = true)) {
                                txt1_addressDistrict!!.setText(patientResponseDto.selectionvalue)
                                //txt1_addressDistrict.setHint(patientResponseDto.getSelectionid());
                            }
                            //   }
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        } catch (e: NullPointerException) {
                            e.printStackTrace()
                        }
                        i++
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }*/
                
                /*ApiRequestReferralCode.GETDEPARTMENT -> try {
                    val gson = Gson()
                    DeptList = ArrayList()
                    var i = 0
                    while (i < jsonArray!!.length()) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
                            DeptList.add(patientResponseDto)

                            if (profileResponse!=null && profileResponse!!.department.equals(patientResponseDto.selectionvalue, ignoreCase = true)) {
                                txt1_department!!.setText(patientResponseDto.selectionvalue)
                                txt1_department!!.hint = patientResponseDto.selectionid
                            }
                           
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        } catch (e: NullPointerException) {
                            e.printStackTrace()
                        }
                        i++
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }*/
                /*ApiRequestReferralCode.GETORGANIZATION -> try {
                    val gson = Gson()
                    orgList = ArrayList()
                    var i = 0
                    while (i < jsonArray!!.length()) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
                            orgList.add(patientResponseDto)

                            if (profileResponse!=null && profileResponse!!.organizations[0].entityId.toString().equals(patientResponseDto.selectionid, ignoreCase = true)) {
                                txt1_organizations!!.setText(patientResponseDto.selectionvalue)
                                txt1_organizations!!.hint = patientResponseDto.selectionid
                            }
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        } catch (e: NullPointerException) {
                            e.printStackTrace()
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                        i++
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }*/
                /*ApiRequestReferralCode.GETMANAGER -> try {

                    val gson = Gson()
                    mngrList = ArrayList()
                    var i = 0
                    while (i < jsonArray!!.length()) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
                            mngrList.add(patientResponseDto)

                            if (profileResponse!=null && profileResponse!!.manager!!.entityId.toString().equals(patientResponseDto.selectionid, ignoreCase = true)) {
                                txt1_manager!!.setText(patientResponseDto.selectionvalue)
                                txt1_manager!!.hint = patientResponseDto.selectionid
                            }
                            
                        } catch (e: NullPointerException) {
                            e.printStackTrace()
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                        i++
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }*/
//                ApiRequestReferralCode.EDITUSER -> try {
//                    if (jobject!!.has("entityId")) {
//                        open("User Profile Updated Successfully!")
//                        btnSubmitPatientInfo!!.visibility = View.GONE
//                        val jsonObject = JSONObject()
//                       // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETMYPROFIEL, jsonObject, this, fragmentManager)
//	                    profileviewViewModel.callgetMyprofile()
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                }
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
                    showToastOverlay(requireActivity().supportFragmentManager, jsonObject.getString("errorDetail"), R.mipmap.error_icon)
                } else {
                    showToastOverlay(requireActivity().supportFragmentManager, error, R.mipmap.error_icon)
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }
    }
    
    fun open(msg: String?) {
        val alertDialogBuilder = AlertDialog.Builder(requireActivity())
        alertDialogBuilder.setMessage(msg)
        alertDialogBuilder.setPositiveButton("Ok"
        ) { arg0, arg1 ->
            arg0.dismiss()
        }
        val alertDialog = alertDialogBuilder.create()
        alertDialog.show()
    }
    
    //---------------Camera functionality-------------------
    private fun selectImage() {
        val items = arrayOf<CharSequence>("Take Photo", "Choose from Library", "Cancel")
        val builder = android.app.AlertDialog.Builder(activity)
        builder.setTitle("Add Photo!")
        builder.setItems(items) { dialog, item ->
            if (checkPermissions(requireActivity().applicationContext)) {
                if (items[item] == "Take Photo") {
                    userChoosenTask = "Take Photo"
                    //  captureImage();
                    startCameraIntentForResult()
                } else if (items[item] == "Choose from Library") {
                    userChoosenTask = "Choose from Library"
                    try {
                        val i = Intent(Intent.ACTION_PICK,
                                MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                        startActivityForResult(i, GALLERY_IMAGE_REQUEST_CODE)
                    } catch (e: Exception) {
                    }
                }
            } else {
                Dexter.withActivity(activity)
                        .withPermissions(Manifest.permission.CAMERA,
                                Manifest.permission.READ_EXTERNAL_STORAGE,
                                Manifest.permission.WRITE_EXTERNAL_STORAGE)
                        .withListener(object : MultiplePermissionsListener {
                            override fun onPermissionsChecked(report: MultiplePermissionsReport) {
                                if (report.areAllPermissionsGranted()) {
                                    if (items[item] == "Take Photo") {
                                        userChoosenTask = "Take Photo"
                                        //captureImage();
                                        startCameraIntentForResult()
                                    } else if (items[item] == "Choose from Library") {
                                        userChoosenTask = "Choose from Library"
                                        try {
                                            val i = Intent(Intent.ACTION_PICK,
                                                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                                            startActivityForResult(i, GALLERY_IMAGE_REQUEST_CODE)
                                        } catch (e: Exception) {
                                        }
                                    } else if (items[item] == "Cancel") {
                                        dialog.dismiss()
                                    }
                                } else if (report.isAnyPermissionPermanentlyDenied) {
                                    showPermissionsAlert()
                                }
                            }
                            
                            override fun onPermissionRationaleShouldBeShown(permissions: List<PermissionRequest>, token: PermissionToken) {
                                token.continuePermissionRequest()
                            }
                        })
                        .check()
            }
        }
        builder.show()
    }
    
    private fun showPermissionsAlert() {
        val builder = AlertDialog.Builder(requireActivity())
        builder.setTitle("Permissions required!")
                .setMessage("Camera needs few permissions to work properly. Grant them in settings.")
                .setPositiveButton("GOTO SETTINGS") { dialog, which -> openSettings(activity) }
                .setNegativeButton("CANCEL") { dialog, which -> }.show()
    }
    
    private fun startCameraIntentForResult() {
        // Clean up last time's image
        imageUri = null
        val takePictureIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (takePictureIntent.resolveActivity(requireActivity().packageManager) != null) {
            val values = ContentValues()
            values.put(MediaStore.Images.Media.TITLE, "New Picture")
            values.put(MediaStore.Images.Media.DESCRIPTION, "From Camera")
            imageUri = requireActivity().contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
            if (imageUri != null) {
                imageStoragePath = imageUri!!.path
            }
            takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri)
            takePictureIntent.putExtra("android.intent.extras.CAMERA_FACING", 1)
            startActivityForResult(takePictureIntent, CameraUtils.CAMERA_CAPTURE_IMAGE_REQUEST_CODE)
        }
    }
    
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        // if the result is capturing Image
        if (requestCode == CameraUtils.CAMERA_CAPTURE_IMAGE_REQUEST_CODE) {
            if (resultCode == Activity.RESULT_OK) {
                // Refreshing the gallery
                tryReloadAndDetectInImage()
                //previewCapturedImage();
            } else if (resultCode == Activity.RESULT_CANCELED) {
                // user cancelled Image capture
                Toast.makeText(requireActivity().applicationContext,
                        "User cancelled image capture", Toast.LENGTH_SHORT)
                        .show()
            } else {
                // failed to capture image
                Toast.makeText(requireActivity().applicationContext,
                        "Sorry! Failed to capture image", Toast.LENGTH_SHORT)
                        .show()
            }
        } else if (requestCode == CameraUtils.GALLERY_IMAGE_REQUEST_CODE && resultCode == Activity.RESULT_OK && null != data) {
            try {
                val selectedImage = data.data
                val filePathColumn = arrayOf(MediaStore.MediaColumns.DATA)
                val cursor = requireActivity().contentResolver.query(selectedImage!!, filePathColumn, null, null, null)
                cursor!!.moveToFirst()
                val columnIndex = cursor.getColumnIndex(filePathColumn[0])
                val picturePath = cursor.getString(columnIndex)
                cursor.close()
                imageStoragePath = picturePath
                previewCapturedImage()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        } else if (requestCode == CameraUtils.CAMERA_CAPTURE_VIDEO_REQUEST_CODE) {
            if (resultCode == Activity.RESULT_OK) {
                // Refreshing the gallery
                refreshGallery(requireActivity().applicationContext, imageStoragePath!!)
                // video successfully recorded
                // preview the recorded video
                // previewVideo();
            } else if (resultCode == Activity.RESULT_CANCELED) {
                // user cancelled recording
                Toast.makeText(requireActivity().applicationContext,
                        "User cancelled video recording", Toast.LENGTH_SHORT)
                        .show()
            } else {
                // failed to record video
                Toast.makeText(requireActivity().applicationContext,
                        "Sorry! Failed to record video", Toast.LENGTH_SHORT)
                        .show()
            }
        }
    }
    
    private fun tryReloadAndDetectInImage() {
        try {
            if (imageUri == null) {
                return
            }
            val oldfile = File(BitmapUtilsCitizenN.getPathFromURI(activity, imageUri))
            val imageBitmap: Bitmap
            imageBitmap = if (Build.VERSION.SDK_INT < 29) {
                MediaStore.Images.Media.getBitmap(requireActivity().contentResolver, imageUri)
            } else {
                val source = ImageDecoder.createSource(requireActivity().contentResolver, imageUri!!)
                ImageDecoder.decodeBitmap(source)
            }
            
            // Get the dimensions of the View
            val targetWidth = if (isLandScape) 640 else 480
            val maxHeight = if (isLandScape) 480 else 640
            
            // Determine how much to scale down the image
            val scaleFactor = Math.max(
                    imageBitmap.width.toFloat() / targetWidth.toFloat(),
                    imageBitmap.height.toFloat() / maxHeight.toFloat())
            val resizedBitmap = Bitmap.createScaledBitmap(
                    imageBitmap,
                    (imageBitmap.width / scaleFactor).toInt(),
                    (imageBitmap.height / scaleFactor).toInt(),
                    true)
            UploadImageVolleyRequest.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPLOADPROFILE_IMG, resizedBitmap, onFragmentCommunicator, fragmentManager)
            handler!!.post {
                profileImage!!.setImageBitmap(null)
                profileImage!!.setImageBitmap(resizedBitmap)
            }
        } catch (e: IOException) {
            Log.e("ERROR", "Error retrieving saved image")
        }
    }
    
    var rotatedBitmap: Bitmap? = null
    private fun previewCapturedImage() {
        profileImage!!.visibility = View.VISIBLE
        Thread {
            var ei: ExifInterface? = null
            Log.i("captureImage method ", "previewCapturedImage method: " + Thread.currentThread().id + "")
            try {
                ei = imageStoragePath?.let { ExifInterface(it) }
                //imgPreview.setVisibility(View.VISIBLE);
                val bitmap = optimizeBitmap(CameraUtils.BITMAP_SAMPLE_SIZE, imageStoragePath)
                val orientation = ei?.getAttributeInt(ExifInterface.TAG_ORIENTATION,
					ExifInterface.ORIENTATION_UNDEFINED)
                rotatedBitmap = when (orientation) {
                    ExifInterface.ORIENTATION_ROTATE_90 -> rotateImage(bitmap, 90f)
                    ExifInterface.ORIENTATION_ROTATE_180 -> rotateImage(bitmap, 180f)
                    ExifInterface.ORIENTATION_ROTATE_270 -> rotateImage(bitmap, 270f)
                    ExifInterface.ORIENTATION_NORMAL -> bitmap
                    else -> bitmap
                }
                // byte[] byteArray1 = new byte[0];
                val stream = ByteArrayOutputStream()
                rotatedBitmap!!.compress(Bitmap.CompressFormat.JPEG, 100, stream)
                UploadImageVolleyRequest.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPLOADPROFILE_IMG, rotatedBitmap!!, onFragmentCommunicator, fragmentManager)
                
            } catch (e: NullPointerException) {
                e.printStackTrace()
            } catch (e: IOException) {
                e.printStackTrace()
            } catch (e: RuntimeException) {
                e.printStackTrace()
            } catch (e: Exception) {
                e.printStackTrace()
            }
            handler!!.post {
                profileImage!!.setImageBitmap(rotatedBitmap)
                rotatedBitmap = null
            }
        }.start()
    }
    
    private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
        selectedListItem1 = null
        val spinnerAdapter = SpinnerAdapter1(activity, R.layout.textcenter, popupLstItems)
        listView!!.adapter = spinnerAdapter
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        hidePopup!!.startAnimation(bottomUp)
        hidePopup!!.visibility = View.VISIBLE
    }
    
    companion object {
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"
        
        private const val CAMERA_REQUES_CODE = 101
        private var imageStoragePath: String? = null
        
        fun newInstance(param1: String?, param2: String?): ProfileViewFragment {
            val fragment = ProfileViewFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}