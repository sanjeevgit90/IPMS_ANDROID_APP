package com.aurionpro.gsg_ipms.ui.manage_user.ui

import android.Manifest
import android.app.Activity
import android.app.AlertDialog
import android.app.DatePickerDialog
import android.content.ActivityNotFoundException
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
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
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.View.OnFocusChangeListener
import android.view.View.OnTouchListener
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.AdapterView.OnItemClickListener
import android.widget.ArrayAdapter
import android.widget.CheckedTextView
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.Navigation
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter.SpinnerAdapter1
import com.aurionpro.gsg_ipms.adapter.SpinnerChkAdapter1
import com.aurionpro.gsg_ipms.camera.CameraUtils.BITMAP_SAMPLE_SIZE
import com.aurionpro.gsg_ipms.camera.CameraUtils.CAMERA_CAPTURE_IMAGE_REQUEST_CODE
import com.aurionpro.gsg_ipms.camera.CameraUtils.CAMERA_CAPTURE_VIDEO_REQUEST_CODE
import com.aurionpro.gsg_ipms.camera.CameraUtils.GALLERY_IMAGE_REQUEST_CODE
import com.aurionpro.gsg_ipms.camera.CameraUtils.openSettings
import com.aurionpro.gsg_ipms.camera.CameraUtils.optimizeBitmap
import com.aurionpro.gsg_ipms.camera.CameraUtils.refreshGallery
import com.aurionpro.gsg_ipms.camera.CameraUtils.rotateImage
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentOrginfoBinding
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.ItemCheckboxListener
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.emp_user_request.Organization
import com.aurionpro.gsg_ipms.model.emp_user_request.Role
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.model.userprofile.Id
import com.aurionpro.gsg_ipms.model.userprofile.Mappeddistrict
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.RestApiJsonCall
import com.aurionpro.gsg_ipms.ui.manage_user.data.request.adduser.AddUserRequest
import com.aurionpro.gsg_ipms.ui.manage_user.data.respose.AddUserResponse
import com.aurionpro.gsg_ipms.ui.manage_user.repository.AddUserRepository
import com.aurionpro.gsg_ipms.ui.manage_user.viewmodel.AddUserViewModel
import com.aurionpro.gsg_ipms.ui.manage_user.viewmodel.AddUserViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.dialogcomon
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.hideSoftKeyboard
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.removeNumberTextInput
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.aurionpro.gsg_ipms.utility.Utility.stringTolong
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.*

class OrgInfoFragment : Fragment(), View.OnClickListener, OnTouchListener, OnFocusChangeListener, ItemCheckboxListener {

    private var iscallFromLogin: String? = null
    private var mParam2: String? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var focusView: View? = null
    private val mListener: OnFragmentInteractionListener? = null
    var navController: NavController? = null

    private var isDepartment = false
    private var isOrganization = false
    private var isRole = false
    private var isState = false
    private var isDistrict = false

    private var selectedListItem1: spinnerDto? = null
    private var bottomDown: Animation? = null
    private var spinnerList = ArrayList<spinnerDto>()

    var DeptList: MutableList<Common> = ArrayList()
    var orgList: MutableList<Common> = ArrayList()
    var roleList: MutableList<Common> = ArrayList()

    private var imageUri: Uri? = null
    private var handler: Handler? = null
    private var userChoosenTask: String? = null
    var isLandScape = false
    var selectedimageurl = ""
    private lateinit var addUserViewModel: AddUserViewModel
    private lateinit var binding: FragmentOrginfoBinding

    private var pendingCameraAction = false

    private val mediaPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { _ ->
            val ctx = requireContext()
            val granted = if (pendingCameraAction) {
                hasCameraPermission(ctx)
            } else {
                hasGalleryPermission(ctx)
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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            iscallFromLogin = requireArguments().getString(ARG_PARAM1)
            mParam2 = requireArguments().getString(ARG_PARAM2)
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

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentOrginfoBinding.inflate(layoutInflater, container, false)
        handler = Handler(requireActivity().mainLooper)
        // mContext = getActivity();
        // context.getSupportActionBar().setTitle(Constant.TITLE_BOdy_temp);

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (iscallFromLogin != null) {
            /* if (iscallFromLogin.equalsIgnoreCase("YES")) {
                getActivity().finish();

            } else {
            }*/
        } else {
//            mContext = activity as MainActivity?
            navController = Navigation.findNavController(view)
        }

        initView()
    }

    private fun initView() {
        sharedPreferenceManager = SharedPreferenceManager.instance
        val jsonObject = JSONObject()
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        removeNumberTextInput(binding.edtDesignation!!)

        requireActivity().findViewById<ImageView>(R.id.cancel)!!.setOnClickListener(this)
        requireActivity().findViewById<ImageView>(R.id.confirm)!!.setOnClickListener(this)
        requireActivity().findViewById<ImageView>(R.id.profile_image)!!.setOnClickListener(this)
        requireActivity().findViewById<ListView>(R.id.popup_list)!!.onItemClickListener = OnItemClickListener { parent, view, position, id ->
            if (isRole) {
                Log.i("onItemClick", "onItemClick: $position")
                //CheckboxState = new HashMap<String, Integer>();
                // ArrayList<String> selectedItems = new ArrayList<String>();
                val v = view as CheckedTextView
                val currentCheck = v.isChecked
                if (currentCheck) {
                    roleCheckboxState!![ad_classic!!.getItem(position)] = position
                    roleSelectedItems.add(ad_classic!!.getItem(position))
                    if (ad_classic!!.getItem(position)!!.contains("ROLE_TEAM_LEADER")) {
                        binding.edtState!!.isEnabled = true
                        binding.edtDistrict!!.isEnabled = true
                    }
                } else {
                    roleCheckboxState!!.remove(ad_classic!!.getItem(position))
                    roleSelectedItems.remove(ad_classic!!.getItem(position))
                    if (ad_classic!!.getItem(position)!!.contains("ROLE_TEAM_LEADER")) {
                        binding.edtState!!.isEnabled = false
                        binding.edtDistrict!!.isEnabled = false
                    }
                }
                var mulClassification = ""
                val jsonArray = JSONArray()
                for (i in roleSelectedItems.indices) {
                    //   outputStrArr[i] = selectedItems.get(i);
                    jsonArray.put(roleSelectedItems[i])
                    mulClassification = if (i == roleSelectedItems.size - 1) {
                        mulClassification + roleSelectedItems[i]
                    } else {
                        mulClassification + roleSelectedItems[i] + ","
                    }
                }
                binding.edtRole!!.setText("")
                binding.edtRole!!.setText(mulClassification)
            } else if (isDistrict) {
                Log.i("onItemClick", "onItemClick: $position")
                //CheckboxState = new HashMap<String, Integer>();
                // ArrayList<String> selectedItems = new ArrayList<String>();
                val v = view as CheckedTextView
                val currentCheck = v.isChecked
                if (currentCheck) {
                    districtCheckboxState!![ad_classic!!.getItem(position)] = position
                    districtSelectedItems.add(ad_classic!!.getItem(position))
                } else {
                    districtCheckboxState!!.remove(ad_classic!!.getItem(position))
                    districtSelectedItems.remove(ad_classic!!.getItem(position))
                }
                var mulDistrict = ""
                val jsonArray = JSONArray()
                for (i in districtSelectedItems.indices) {
                    //   outputStrArr[i] = selectedItems.get(i);
                    jsonArray.put(districtSelectedItems[i])
                    mulDistrict = if (i == districtSelectedItems.size - 1) {
                        mulDistrict + districtSelectedItems[i]
                    } else {
                        mulDistrict + districtSelectedItems[i] + ","
                    }
                }
                binding.edtDistrict!!.setText("")
                binding.edtDistrict!!.setText(mulDistrict)
                setNext()
            } else {
                selectedListItem1 = spinnerList[position]
                if (selectedListItem1 != null) {
                    if (isDepartment) {
                        binding.edtDepartment!!.setText(selectedListItem1!!.showText)
                        binding.edtDepartment!!.hint = selectedListItem1!!.passText
                        setNext()
                    } else if (isState) {
                        binding.edtState!!.setText(selectedListItem1!!.showText)
                        // edt_state.setHint(selectedListItem1.getPassText());
                        binding.edtDistrict!!.setText("")
                        //edt_district.setHint("District");
                        val jsonObject2 = JSONObject()
                        try {
                            jsonObject2.put("body", selectedListItem1!!.showText)
                            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, onFragmentCommunicator, null)
                            addUserViewModel.callDistrictApi(selectedListItem1!!.showText)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                        setNext()
                    }
                }
                binding.hidePopup!!.startAnimation(bottomDown)
                binding.hidePopup!!.visibility = View.INVISIBLE
            }
        }

        binding.edtDoj!!.setOnTouchListener(this)
        binding.edtDepartment!!.setOnTouchListener(this)
        binding.edtOrganization!!.setOnTouchListener(this)
        binding.edtRole!!.setOnTouchListener(this)
        binding.edtState!!.setOnTouchListener(this)
        binding.edtDistrict!!.setOnTouchListener(this)
        binding.edtState!!.onFocusChangeListener = this
        binding.edtDistrict!!.onFocusChangeListener = this
        binding.edtDoj!!.onFocusChangeListener = this
        binding.edtDepartment!!.onFocusChangeListener = this
        binding.edtOrganization!!.onFocusChangeListener = this
        binding.edtRole!!.onFocusChangeListener = this
        binding.btnSavePatientInfo!!.setOnClickListener(this)
        binding.btnback!!.setOnClickListener(this)

        val addUserViewModelProviderFactory = AddUserViewModelProviderFactory(requireActivity(), AddUserRepository())
        addUserViewModel = ViewModelProvider(this, addUserViewModelProviderFactory).get(AddUserViewModel::class.java)

        if (UserAddEditFragment.isActivityEdit) {
            setdataToFieldinEditMode()
        }
        checkNextBtnVisibility()
        previewpopupsetWidget(view)

        addUserViewModel.callAllAddUserAPI()

        addUserViewModel.getCommon().observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.GETALL_STATE) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                var profileResponse: GetProfileResponse? = null
                                if (UserAddEditFragment.isActivityEdit) {
                                    profileResponse = sharedPreferenceManager!!.patientDetails
                                }

                                team_leader_state.clear()
                                team_leader_state.addAll(list)

                                if (UserAddEditFragment.isActivityEdit) {
                                    for (i in team_leader_state) {
                                        if (profileResponse!!.mappeddistrict != null && profileResponse.mappeddistrict.size > 0) {
                                            if (profileResponse.mappeddistrict[0].id.parentgeography.equals(i.selectionid, ignoreCase = true)) {
                                                binding.edtState!!.setText(i.selectionvalue)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETDEPARTMENT) {
                        val list = response.data?.list
                        if (list != null) {
                            var profileResponse: GetProfileResponse? = null
                            if (UserAddEditFragment.isActivityEdit) {
                                profileResponse = sharedPreferenceManager!!.patientDetails
                            }

                            DeptList.addAll(list)

                            if (UserAddEditFragment.isActivityEdit) {
                                for (i in DeptList) {
                                    if (profileResponse!!.department.equals(i.selectionvalue, ignoreCase = true)) {
                                        binding.edtDepartment!!.setText(i.selectionvalue)
                                        binding.edtDepartment!!.hint = i.selectionid
                                    }
                                }
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.UPLOADPROFILE_IMG) {
                        Log.d("response", "jobject.toString()")
//                        if (jobject!!.getString("status").equals("SUCCESS", ignoreCase = true)) {
//                            // imgRemove.setVisibility(View.VISIBLE);
//                            Log.d("response", jobject.toString())
//                            selectedimageurl = jobject.getString("filePath")
//                        }

                    } else if (response.data?.api == ApiRequestReferralCode.USER) {

//                        if (jobject!!.has("username")) {
                        Constant.isPatientInfoFilled = false
                        sharedPreferenceManager!!.setPassengerDetails(null)
                        open("Registration Completed Successfully!\n password has been sent to your registered email.")
//                        }

                    } else if (response.data?.api == ApiRequestReferralCode.EDITUSER) {

//                        if (jobject!!.has("entityId")) {
                        Constant.isPatientInfoFilled = false
                        sharedPreferenceManager!!.setPassengerDetails(null)
                        open("User data Updated successfully!")
//                        }

                    } else if (response.data?.api == ApiRequestReferralCode.GETALLDISTRICT) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                var profileResponse: GetProfileResponse? = null

                                if (UserAddEditFragment.isActivityEdit) {
                                    profileResponse = sharedPreferenceManager!!.patientDetails
                                }

                                districtResultDto.clear()
                                districtResultDto.addAll(list)

                                if (UserAddEditFragment.isActivityEdit) {

                                    var mulDistrict = ""

                                    if (profileResponse!!.mappeddistrict != null && profileResponse.mappeddistrict.size > 0) { //MAP district check
                                        var j = 0
                                        while (j < profileResponse.mappeddistrict.size) {
                                            mulDistrict = if (j == profileResponse.mappeddistrict.size - 1) {
                                                mulDistrict + profileResponse.mappeddistrict[j].id.geographyname
                                            } else {
                                                mulDistrict + profileResponse.mappeddistrict[j].id.geographyname + ","
                                            }
                                            j++
                                        }
                                        var i = 0
                                        while (i < districtResultDto.size) {
                                            var j = 0
                                            while (j < profileResponse.roles.size) {
                                                if (profileResponse.roles[j].rolename.equals(districtResultDto[i].selectionvalue, ignoreCase = true)) {
                                                    districtCheckboxState!![districtResultDto[i].selectionvalue] = i
                                                    districtSelectedItems.add(districtResultDto[i].selectionvalue)
                                                }
                                                j++
                                            }
                                            i++
                                        }
                                    }
                                    binding.edtDistrict.setText(mulDistrict)
                                }
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GET_ALL_ROLE_LIST) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                var profileResponse: GetProfileResponse? = null
                                if (UserAddEditFragment.isActivityEdit) {
                                    profileResponse = sharedPreferenceManager!!.patientDetails
                                }

                                roleList.clear()
                                roleList.addAll(list)

                                if (UserAddEditFragment.isActivityEdit) {
                                    var mulrole = ""
                                    if (profileResponse!!.roles != null && profileResponse.roles.size > 0) {
                                        var j = 0
                                        while (j < profileResponse.roles.size) {
                                            mulrole = if (j == profileResponse.roles.size - 1) {
                                                mulrole + profileResponse.roles[j].rolename
                                            } else {
                                                mulrole + profileResponse.roles[j].rolename + ","
                                            }
                                            j++
                                        }
                                        var i = 0
                                        while (i < roleList.size) {
                                            var j = 0
                                            while (j < profileResponse.roles.size) {
                                                if (profileResponse.roles[j].rolename.equals(roleList[i].selectionvalue, ignoreCase = true)) {
                                                    roleCheckboxState!![roleList[i].selectionvalue] = i
                                                    roleSelectedItems.add(roleList[i].selectionvalue)
                                                    if (profileResponse.roles[j].rolename.contains("ROLE_TEAM_LEADER")) {
                                                        binding.edtState!!.isEnabled = true
                                                        binding.edtDistrict!!.isEnabled = true
                                                    }
                                                }
                                                j++
                                            }
                                            i++
                                        }
                                    }
                                    binding.edtRole.setText(mulrole)
                                }
                            }
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.GETORGANIZATION) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                var profileResponse: GetProfileResponse? = null
                                if (UserAddEditFragment.isActivityEdit) {
                                    profileResponse = sharedPreferenceManager!!.patientDetails
                                }

                                orgList.clear()
                                orgList.addAll(list)

                                if (UserAddEditFragment.isActivityEdit) {
                                    var mulorg = ""
                                    if (profileResponse!!.organizations != null && profileResponse.organizations.size > 0) {
                                        var j = 0
                                        while (j < profileResponse.organizations.size) {
                                            mulorg = if (j == profileResponse.organizations.size - 1) {
                                                mulorg + profileResponse.organizations[j].orgName
                                            } else {
                                                mulorg + profileResponse.organizations[j].orgName + ","
                                            }
                                            j++
                                        }
                                        var i = 0
                                        while (i < orgList.size) {
                                            var j = 0
                                            while (j < profileResponse.organizations.size) {
                                                if (profileResponse.organizations[j].orgName.equals(orgList[i].selectionvalue, ignoreCase = true)) {
                                                    orgCheckboxState[orgList[i].selectionvalue] = orgList[i].selectionid
                                                    orgSelectedItems.add(orgList[i].selectionvalue)
                                                }
                                                j++
                                            }
                                            i++
                                        }
                                    }
                                    binding.edtOrganization!!.setText(mulorg)
                                }
                            }
                        }
                    }

                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                }
                is Resource1.Error -> {
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                    response.message?.let { message ->
                        Utility.showToastOverlay(requireActivity().supportFragmentManager, message, R.mipmap.error_icon)
                    }
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(requireActivity().supportFragmentManager)
                }
            }
        }
    }

    private fun setdataToFieldinEditMode() {
        val (_, _, _, _, _, _, _, _, _, _, _, _, _, employeeCode, designation, _, _, _, _, _, _, _, _, doj, _, _, _, _, _, _, _, _, _, mappeddistrict) = sharedPreferenceManager!!.patientDetails
        val jsonObject2 = JSONObject()
        try {
            if (mappeddistrict != null && mappeddistrict.size > 0) {
                jsonObject2.put("body", mappeddistrict[0].id.parentgeography)
                //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETTEAM_LEADER_DISTRICT, "", jsonObject2 /*jsonObject*/, onFragmentCommunicator, null)
                addUserViewModel.callDistrictApi(mappeddistrict[0].id.parentgeography)
            }
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        binding.edtDesignation!!.setText(designation)
        binding.edtDoj!!.setText(longToString(doj))
        binding.edtEmpcode!!.setText(employeeCode)
        binding.edtDoj!!.isEnabled = true
        binding.edtEmpcode!!.isEnabled = true
    }

    private fun previewpopupsetWidget(view: View?) {
//        txt1_firstName = view!!.findViewById<View>(R.id.txt1_firstName) as TextView
//        txt1_Gender = view.findViewById<View>(R.id.txt1_Gender) as TextView
//        txt1_lastname = view.findViewById<View>(R.id.txt1_lastname) as TextView
//        txt1_bloodgroup = view.findViewById<View>(R.id.txt1_bloodgroup) as TextView
//        txt1_dob = view.findViewById<View>(R.id.txt1_dob) as TextView
//        txt1_emailid = view.findViewById<View>(R.id.txt1_emailid) as TextView
//        txt1_emergencyContactMobile = view.findViewById<View>(R.id.txt1_emergencyContactMobile) as TextView
//        txt1_emergencyContactperson = view.findViewById<View>(R.id.txt1_emergencyContactperson) as TextView
//        txt1_address = view.findViewById<View>(R.id.txt1_address) as TextView
//        txt1_country = view.findViewById<View>(R.id.txt1_country) as TextView
//        txt1_username = view.findViewById<View>(R.id.txt1_username) as TextView
//        //  txt1_confirmed = (TextView) view.findViewById(R.id.txt1_confirmed);
//        txt1_department = view.findViewById<View>(R.id.txt1_department) as TextView
//        txt1_designation = view.findViewById<View>(R.id.txt1_designation) as TextView
//        txt1_doj = view.findViewById<View>(R.id.txt1_doj) as TextView
//        txt1_addressDistrict = view.findViewById<View>(R.id.txt1_addressDistrict) as TextView
//        txt1_addressState = view.findViewById<View>(R.id.txt1_addressState) as TextView
//        txt1_employeeCode = view.findViewById<View>(R.id.txt1_employeeCode) as TextView
//        // txt1_manager = (TextView) view.findViewById(R.id.txt1_manager);
//        txt1_organizations = view.findViewById<View>(R.id.txt1_organizations) as TextView
//        txt1_roles = view.findViewById<View>(R.id.txt1_roles) as TextView
    }

    private fun previewFieldwidget(view: View) {


        /* layout_preview_popup.setVisibility(View.VISIBLE);
       layout_main.setVisibility(View.GONE);*/
        binding.layoutMain!!.animate().alpha(0f).duration = 1000
        binding.layoutMain!!.visibility = View.GONE
        binding.layoutPreviewPopup!!.visibility = View.VISIBLE
        binding.layoutPreviewPopup!!.animate().alpha(1.0f).duration = 1000

///////////Main UI INput
        val designation = binding.edtDesignation!!.text.toString()
        val doj = binding.edtDoj!!.text.toString()
        val empcode = binding.edtEmpcode!!.text.toString()
        //  String confirmed = edt_confirmed.getText().toString();
        // String managerId = edt_manager.getHint() + "";
        // String managerName = edt_manager.getText().toString();

        // String organizationEntityID = edt_organization.getHint() + "";
        // String orgName = edt_organization.getText().toString();
        //String department = edt_department.getHint()+ ","+edt_department.getText().toString();
        val department = binding.edtDepartment!!.text.toString()
        val roles = binding.edtRole!!.text.toString().split(",").toTypedArray()
        val organizations = binding.edtOrganization!!.text.toString().split(",").toTypedArray()
        val state = binding.edtState!!.text.toString()
        val districts = binding.edtDistrict!!.text.toString().split(",").toTypedArray()
        val patientDetails = sharedPreferenceManager!!.patientDetails
        patientDetails.designation = designation
        patientDetails.doj = stringTolong(doj)
        patientDetails.employeeCode = empcode
        patientDetails.department = department
        val mappeddistrictsArr = ArrayList<Mappeddistrict>()
        if (districts.size <= 1 && districts[0].equals("", ignoreCase = true)) {
        } else {
            for (i in districts.indices) {
                val mappeddistrictobj = Mappeddistrict()
                val id = Id()
                id.geographyname = districts[i]
                id.parentgeography = state
                mappeddistrictobj.id = id
                mappeddistrictsArr.add(mappeddistrictobj)
            }
        }
        val roleArrayList = ArrayList<Role>()
        if (roles.size <= 1 && roles[0].equals("", ignoreCase = true)) {
        } else {
            for (i in roles.indices) {
                val role1 = Role()
                role1.rolename = roles[i]
                roleArrayList.add(role1)
            }
        }
        val orgArrayList = ArrayList<Organization>()
        if (organizations.size <= 1 && organizations[0].equals("", ignoreCase = true)) {
        } else {
            for (i in organizations.indices) {
                val org = Organization()
                org.orgName = organizations[i]
                org.entityId = orgCheckboxState[organizations[i]]!!.toInt().toString()
                orgArrayList.add(org)
            }
        }
        patientDetails.organizations = orgArrayList
        patientDetails.roles = roleArrayList
        patientDetails.mappeddistrict = mappeddistrictsArr
        patientDetails.confirmed = true
        if (!selectedimageurl.equals("", ignoreCase = true)) {
            patientDetails.profileImage = selectedimageurl
        }
        val gson1 = Gson()
        val json = gson1.toJson(patientDetails)
        // final JSONObject jsonObject1 = null;
        try {
            val jsonObject1 = JSONObject(json)
            sharedPreferenceManager!!.setPatientDetails(jsonObject1)
            binding.btnSavePatientInfo!!.setOnClickListener {
                try {
                    val patientDetails = sharedPreferenceManager!!.patientDetails
                    /*patientDetails.setState(patientDetails.getState());
                            patientDetails.setDistrict(patientDetails.getDistrict());*/
                    //patientDetails.setDepartment(patientDetails.getDepartment().split(",")[0]);
                    val gson1 = Gson()
                    val json = gson1.toJson(patientDetails)
                    // final JSONObject jsonObject1 = null;
                    val jsonObject1 = JSONObject(json)
                    //set apss word
                    var date = longToString(patientDetails.dob)
                    if (UserAddEditFragment.isActivityEdit) {
                    } else {
                        date = date.substring(0, date.length - 5).replace("/".toRegex(), "")
                        val password = patientDetails.firstName.toLowerCase() + date
                        jsonObject1.put("password", "admin" /*password*/)
                    }
                    sharedPreferenceManager!!.setPatientDetails(jsonObject1)
                    saveUserdata(jsonObject1)
                } catch (e: IndexOutOfBoundsException) {
                    e.printStackTrace()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
            requireActivity().findViewById<ImageView>(R.id.imgEdit)!!.setOnClickListener {
                UserAddEditFragment.viewPager!!.setCurrentItem(UserAddEditFragment.viewPager!!.getCurrentItem() - 2, true)
                // Constant.isPatientInfoFilled =false;
                // Constant.isPatientAddressFilled =false;
            }
            requireActivity().findViewById<ImageView>(R.id.imgBack)!!.setOnClickListener {
                binding.layoutPreviewPopup!!.animate().alpha(0f).duration = 1000
                binding.layoutPreviewPopup!!.visibility = View.GONE
                binding.layoutMain!!.visibility = View.VISIBLE
                binding.layoutMain!!.animate().alpha(1.0f).duration = 1000

            }
        } catch (e: JSONException) {
            e.printStackTrace()
        }

        ///set preview data
        requireActivity().findViewById<TextView>(R.id.txt1_firstName)!!.text = if (patientDetails.firstName == null) "" else patientDetails.firstName + ""
        requireActivity().findViewById<TextView>(R.id.txt1_Gender)!!.text = (if (patientDetails.gender == null) "" else patientDetails.gender + "")
        requireActivity().findViewById<TextView>(R.id.txt1_lastname)!!.text = (if (patientDetails.lastName == null) "" else patientDetails.lastName + "")
        requireActivity().findViewById<TextView>(R.id.txt1_bloodgroup)!!.text = (if (patientDetails.bloodGroup == null) "" else patientDetails.bloodGroup + "")
        requireActivity().findViewById<TextView>(R.id.txt1_dob)!!.text = (if (patientDetails.dob == null) "" else longToString(patientDetails.dob) + "")
        requireActivity().findViewById<TextView>(R.id.txt1_emailid)!!.text = (if (patientDetails.emailId == null) "" else patientDetails.emailId + "")
        requireActivity().findViewById<TextView>(R.id.txt1_emergencyContactMobile)!!.text = (if (patientDetails.emergencyContactMobile == null) "" else patientDetails.emergencyContactMobile + "")
        requireActivity().findViewById<TextView>(R.id.txt1_emergencyContactperson)!!.text = (if (patientDetails.emergencyContactPerson == null) "" else patientDetails.emergencyContactPerson + "")
        requireActivity().findViewById<TextView>(R.id.txt1_address)!!.text = (if (patientDetails.address == null) "" else patientDetails.address + "")
        requireActivity().findViewById<TextView>(R.id.txt1_country)!!.text = (if (patientDetails.country == null) "" else patientDetails.country + "")
        requireActivity().findViewById<TextView>(R.id.txt1_username)!!.text = (if (patientDetails.userName == null) "" else patientDetails.userName + "")
        //txt1_confirmed.setText((patientDetails.getConfirmed()==null?"":patientDetails.getConfirmed() + ""));
        requireActivity().findViewById<TextView>(R.id.txt1_department)!!.text = (if (patientDetails.department == null) "" else patientDetails.department + "")
        requireActivity().findViewById<TextView>(R.id.txt1_designation)!!.text = (if (patientDetails.designation == null) "" else patientDetails.designation + "")
        requireActivity().findViewById<TextView>(R.id.txt1_doj)!!.text = (if (patientDetails.doj == null) "" else longToString(patientDetails.doj))
        requireActivity().findViewById<TextView>(R.id.txt1_addressDistrict)!!.text = (if (patientDetails.district == null) "" else patientDetails.district)

        var mulrole = ""

        if (patientDetails.roles != null && patientDetails.roles.size > 0) {
            for (i in patientDetails.roles.indices) {
                //   outputStrArr[i] = selectedItems.get(i);
                mulrole = if (i == patientDetails.roles.size - 1) {
                    mulrole + patientDetails.roles[i].rolename
                } else {
                    mulrole + patientDetails.roles[i].rolename + ","
                }
            }
        }
        var mulorg = ""
        if (patientDetails.organizations != null && patientDetails.organizations.size > 0) {
            for (i in patientDetails.organizations.indices) {
                //   outputStrArr[i] = selectedItems.get(i);
                mulorg = if (i == patientDetails.organizations.size - 1) {
                    mulorg + patientDetails.organizations[i].orgName
                } else {
                    mulorg + patientDetails.organizations[i].orgName + ","
                }
            }
        }
        requireActivity().findViewById<TextView>(R.id.txt1_addressState)!!.text = (if (patientDetails.state == null) "" else patientDetails.state + "")
        requireActivity().findViewById<TextView>(R.id.txt1_employeeCode)!!.text = (if (patientDetails.employeeCode == null) "" else patientDetails.employeeCode + "")
        // txt1_manager.setText(String.valueOf(patientDetails.getManager().getEmailId()) + "");
        requireActivity().findViewById<TextView>(R.id.txt1_organizations)!!.text = (mulorg)
        requireActivity().findViewById<TextView>(R.id.txt1_roles)!!.text = (mulrole)
    }

    private fun checkNextBtnVisibility() {
        binding.edtDistrict!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtState!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtDesignation!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtDoj!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtEmpcode!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtEmpcode!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })

        binding.edtRole!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtOrganization!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
    }

    fun onButtonPressed(uri: Uri?) {
        mListener?.onFragmentInteraction(uri)
    }

    private fun saveTraveller1() {
        // navController.navigate(R.id.action_HIMSFragment_to_bodyTempFragment);
    }

    private fun saveUserdata(jsonObject1: JSONObject) {

        //  if (!validatePatientData()) {
        if (!validatePatientData()) {
            if (UserAddEditFragment.isActivityEdit) {
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.PUT, activity, ApiRequestReferralCode.EDITUSER, jsonObject1, onFragmentCommunicator, fragmentManager)
                val obj = Gson().fromJson(jsonObject1.toString(), GetProfileResponse::class.java)
                addUserViewModel.callEditUserProfileApi(obj)
            } else {
                //JSONObject jsonObject = ApiHandler.getTraveler(PageNo, Constant.PAGE_SIZE,txt_travellerCountryOfOrgin.getHint() + "", txt_travellingDestination.getHint()+"",txt_travellerArrivalDate.getText().toString(),edt_travellerBodyTemp.getText().toString() );
                //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.USER, jsonObject1, onFragmentCommunicator, fragmentManager)
                val obj = Gson().fromJson(jsonObject1.toString(), AddUserRequest::class.java)
                //obj.profileImage = "/uploadFile/profileImages/2e8bf025-6b2e-441c-b28b-633abd0697dd-Screen Shot 2021-04-19 at 2.29.51 PM.png"
                addUserViewModel.callUserApi(obj)
            }
        } else {
            focusView!!.requestFocus()
        }
    }

    private fun setNext() {
        if (!validatePatientData()) {
            /*  btnSavePatientInfo.setVisibility(View.VISIBLE);
            btnSavePatientInfo.setBackgroundResource(R.drawable.btn_bg_blue);*/
        } else {
            //  btnSavePatientInfo.setBackgroundResource(R.color.colorWhite);
        }
    }

    private fun validatePatientData(): Boolean {
        binding.edtDesignation!!.error = null
        binding.edtDoj!!.error = null
        binding.edtEmpcode!!.error = null
        binding.edtDepartment!!.error = null

        // edt_confirmed.setError(null);
        //edt_manager.setError(null);
        binding.edtDesignation!!.error = null
        //edt_officelocation.setError(null);
        binding.edtRole!!.error = null
        val designation = binding.edtDesignation!!.text.toString()
        val doj = binding.edtDoj!!.text.toString()
        val empcode = binding.edtEmpcode!!.text.toString()
        val department = binding.edtDepartment!!.text.toString()

        // String confirmed = edt_confirmed.getText().toString();
        //String manager = edt_manager.getText().toString();
        val organization = binding.edtOrganization!!.text.toString()
        // String officelocation = edt_officelocation.getText().toString();
        val role = binding.edtRole!!.text.toString()
        var cancel = false


        // Check for a valid password, if the user entered one.
        if (TextUtils.isEmpty(designation)) {
            binding.edtDesignation!!.error = getString(R.string.error_designation)
            focusView = binding.edtDesignation
            cancel = true
        } else if (TextUtils.isEmpty(doj)) {
            binding.edtDoj!!.error = getString(R.string.error_doj)
            focusView = binding.edtDoj
            cancel = true
        } else if (TextUtils.isEmpty(empcode)) {
            binding.edtEmpcode!!.error = getString(R.string.error_empcode)
            focusView = binding.edtEmpcode
            cancel = true
        } else if (TextUtils.isEmpty(department)) {
            binding.edtDepartment!!.error = getString(R.string.error_dept)
            focusView = binding.edtDepartment
            cancel = true
        } else if (TextUtils.isEmpty(organization)) {
            binding.edtOrganization!!.error = getString(R.string.error_organization)
            focusView = binding.edtOrganization
            cancel = true
        } else if (TextUtils.isEmpty(role)) {
            binding.edtRole!!.error = getString(R.string.error_role)
            focusView = binding.edtRole
            cancel = true
        }
        return cancel
    }

    override fun onClick(v: View) {
        when (v.id) {
            R.id.btnSavePatientInfo -> if (sharedPreferenceManager!!.patientDetails != null) {
                if (!validatePatientData()) {
                    if (Constant.isPatientInfoFilled) {
                        previewFieldwidget(v)
                    } else {
                        val snackbar = Snackbar
                            .make(v, "Kindly Fill the Relevant User Information!", Snackbar.LENGTH_LONG)
                        snackbar.show()
                        UserAddEditFragment.viewPager!!.setCurrentItem(UserAddEditFragment.viewPager!!.getCurrentItem() - 1, true)
                    }
                } else {
                    focusView!!.requestFocus()
                }
            }
            R.id.btnback -> UserAddEditFragment.viewPager!!.setCurrentItem(UserAddEditFragment.viewPager!!.getCurrentItem() - 1, true)
            R.id.cancel -> {
                selectedListItem1 = null
                binding.hidePopup!!.startAnimation(bottomDown)
                binding.hidePopup!!.visibility = View.INVISIBLE
            }
            R.id.profile_image -> selectImage()
        }
    }

    override fun onFocusChange(v: View, hasFocus: Boolean) {
        when (v.id) {
            R.id.edt_doj -> hideSoftKeyboard(activity)
            R.id.edt_department -> hideSoftKeyboard(activity)
            R.id.edt_organization -> hideSoftKeyboard(activity)
            R.id.edt_role -> hideSoftKeyboard(activity)
            R.id.edt_state -> hideSoftKeyboard(activity)
            R.id.edt_district -> hideSoftKeyboard(activity)
        }
    }

    override fun onTouch(v: View, event: MotionEvent): Boolean {
        when (v.id) {
            R.id.edt_doj -> if (MotionEvent.ACTION_UP == event.action) {

                ////////////////////////////////////////////////////
                hideSoftKeyboard(activity)
                val mYear: Int
                val mMonth: Int
                val mDay: Int

                // Get Current Date
                val c = Calendar.getInstance()
                var selecteddate = ""
                if (TextUtils.isEmpty(binding.edtDoj!!.text.toString())) {
                    mYear = c[Calendar.YEAR]
                    mMonth = c[Calendar.MONTH]
                    mDay = c[Calendar.DAY_OF_MONTH]
                } else {
                    selecteddate = binding.edtDoj!!.text.toString()
                    val ss = selecteddate.split("/").toTypedArray()
                    mDay = ss[0].toInt()
                    mMonth = ss[1].toInt() - 1
                    mYear = ss[2].toInt()
                }
                //////
                val datePickerDialog1 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                    val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year /*format2LenStr(dayOfMonth)*/
                    binding.edtDoj!!.setText(entereddob)
                    binding.edtEmpcode!!.requestFocus()
                    setNext()
                }, mYear, mMonth, mDay)
                datePickerDialog1.datePicker.maxDate = System.currentTimeMillis()
                datePickerDialog1.show()
            }
            R.id.edt_role -> if (MotionEvent.ACTION_UP == event.action) {
                hideSoftKeyboard(activity)
                try {
                    if (roleList.size > 0) {
                        isDepartment = false
                        isOrganization = false
                        isRole = true
                        isDistrict = false
                        isState = false
                        binding.edtRole!!.error = null
                        spinnerList = ArrayList()
                        requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Role"
                        spinnerList = ArrayList()
                        val rolename = ArrayList<String>()
                        val roleIds = ArrayList<String>()
                        var i = 0
                        while (i < roleList.size) {
                            rolename.add(roleList[i].selectionvalue)
                            roleIds.add(roleList[i].selectionid)
                            i++
                        }

                        setPopupListAdapterClassification(rolename)
                    } else {
                        Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETMANAGER, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                        addUserViewModel.callManagerAPI()
                    }

                } catch (e: Exception) {
                }
            }
            R.id.edt_organization -> if (MotionEvent.ACTION_UP == event.action) {
                hideSoftKeyboard(activity)
                try {
                    if (orgList.size > 0) {
                        isDepartment = false
                        isOrganization = true
                        isRole = false
                        isDistrict = false
                        isState = false
                        binding.edtRole!!.error = null
                        spinnerList = ArrayList()
                        requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Organization"
                        spinnerList = ArrayList()

                        var i = 0
                        while (i < orgList.size) {
                            val dto = spinnerDto()
                            dto.showText = orgList[i].selectionvalue
                            dto.passText = orgList[i].selectionid
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterClassification1(spinnerList)
                        // setPopupListAdapterProject(spinnerList);
                    } else {
                        Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETORGANIZATION, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                        addUserViewModel.callOrganizationApi()
                    }

                    // }
                } catch (e: Exception) {
                }
            }
            R.id.edt_state -> if (MotionEvent.ACTION_UP == event.action) {
                hideSoftKeyboard(activity)
                try {
                    if (team_leader_state.size > 0) {
                        isDistrict = false
                        isState = true
                        isDepartment = false
                        isOrganization = true
                        isRole = false
                        binding.edtState!!.error = null
                        spinnerList = ArrayList()
                        requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "SELECT STATE"
                        spinnerList = ArrayList()
                        var i = 0
                        while (i < team_leader_state.size) {
                            val dto = spinnerDto()
                            dto.showText = team_leader_state[i].selectionvalue
                            dto.passText = team_leader_state[i].selectionid
                            spinnerList.add(dto)
                            i++
                        }
                        setPopupListAdapterProject(spinnerList)
                    } else {
                        Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETTEAM_LEADER_STATE, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                        addUserViewModel.callStateApi()
                    }

                    // }
                } catch (e: Exception) {
                }
            }
            R.id.edt_district -> if (MotionEvent.ACTION_UP == event.action) {
                hideSoftKeyboard(activity)
                if (TextUtils.isEmpty(binding.edtState!!.text.toString())) {
                    binding.edtState!!.error = "Select Common First!"
                    binding.edtState!!.requestFocus()
                    return false
                }
                try {
                    if (districtResultDto.size > 0) {
                        binding.edtState!!.error = null
                        isDistrict = true
                        isState = false
                        isDepartment = false
                        isOrganization = true
                        isRole = false
                        val districtname = ArrayList<String>()
                        spinnerList = ArrayList()
                        requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "SELECT DISTRICT"
                        spinnerList = ArrayList()
                        var i = 0
                        while (i < districtResultDto.size) {
                            districtname.add(districtResultDto[i].selectionvalue)
                            i++
                        }
                        setPopupListAdapterClassification(districtname)
                    } else {
                        Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                        val jsonObject2 = JSONObject()
                        try {
                            jsonObject2.put("body", selectedListItem1!!.showText)
                            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETTEAM_LEADER_DISTRICT, "", jsonObject2 /*jsonObject*/, onFragmentCommunicator, null)
                            addUserViewModel.callDistrictApi(selectedListItem1!!.showText)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                    }
                } catch (e: Exception) {
                }
            }
            R.id.edt_department -> if (MotionEvent.ACTION_UP == event.action) {
                hideSoftKeyboard(activity)
                isDepartment = true
                isOrganization = false
                isRole = false
                isDistrict = false
                isState = false
                binding.edtRole!!.error = null
                spinnerList = ArrayList()
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Department"
                spinnerList = ArrayList()
                try {
                    if (DeptList.size > 0) {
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
                        Toast.makeText(activity, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
//                        RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETDEPARTMENT, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                        addUserViewModel.callDepartmentAPI()
                    }
                } catch (e: Exception) {
                }
            }
        }
        return true
    }

    var ad_classic: ArrayAdapter<String>? = null
    var ad_classic1: SpinnerChkAdapter1? = null
    private val roleCheckboxState: HashMap<String?, Int?>? = HashMap()
    var roleSelectedItems = ArrayList<String?>()
    private val districtCheckboxState: HashMap<String?, Int?>? = HashMap()
    var districtSelectedItems = ArrayList<String?>()
    private var orgCheckboxState = HashMap<String, String>()
    var orgSelectedItems = ArrayList<String>()
    var orgSelectedItemIDS = ArrayList<String>()

    private fun setPopupListAdapterClassification(popupLstItems: ArrayList<String>) {
        ad_classic = ArrayAdapter(requireActivity(), android.R.layout.simple_list_item_multiple_choice, popupLstItems)
        // ad_classic = new ArrayAdapter<String>(getActivity(), R.layout.chk_text, popupLstItems);
        requireActivity().findViewById<ListView>(R.id.popup_list)!!.choiceMode = ListView.CHOICE_MODE_MULTIPLE
        requireActivity().findViewById<ListView>(R.id.popup_list)!!.adapter = ad_classic
        if (isRole) {
            requireActivity().findViewById<ImageView>(R.id.cancel)!!.setImageResource(R.drawable.picker_done_icon)
            val entrySet = roleCheckboxState!!.entries
            for (i in roleSelectedItems.indices) {
                if (roleCheckboxState != null && roleCheckboxState[roleSelectedItems[i]] != null) {
                    requireActivity().findViewById<ListView>(R.id.popup_list)!!.setItemChecked(roleCheckboxState[roleSelectedItems[i]]!!, true)
                } else {
                    requireActivity().findViewById<ListView>(R.id.popup_list)!!.setItemChecked(roleCheckboxState[roleSelectedItems[i]]!!, false)
                }
            }
        }
        if (isDistrict) {
            requireActivity().findViewById<ImageView>(R.id.cancel)!!.setImageResource(R.drawable.picker_done_icon)
            val entrySet = districtCheckboxState!!.entries
            for (i in districtSelectedItems.indices) {
                if (districtCheckboxState != null && districtCheckboxState[districtSelectedItems[i]] != null) {
                    requireActivity().findViewById<ListView>(R.id.popup_list)!!.setItemChecked(districtCheckboxState[districtSelectedItems[i]]!!, true)
                } else {
                    requireActivity().findViewById<ListView>(R.id.popup_list)!!.setItemChecked(districtCheckboxState[districtSelectedItems[i]]!!, false)
                }
            }
        }
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        binding.hidePopup!!.startAnimation(bottomUp)
        binding.hidePopup!!.visibility = View.VISIBLE
    }

    private fun setPopupListAdapterClassification1(popupLstItems: ArrayList<spinnerDto>) {

        //ad_classic = new ArrayAdapter<String>(getActivity(), android.R.layout.simple_list_item_multiple_choice, popupLstItems);
        // ad_classic = new ArrayAdapter<String>(getActivity(), R.layout.chk_text, popupLstItems);
        ad_classic1 = SpinnerChkAdapter1(activity, R.layout.chk_text, popupLstItems, orgCheckboxState, orgSelectedItems, orgSelectedItemIDS, this)
        requireActivity().findViewById<ListView>(R.id.popup_list)!!.adapter = ad_classic1
        if (isOrganization) {
            requireActivity().findViewById<ImageView>(R.id.cancel)!!.setImageResource(R.drawable.picker_done_icon)
        }
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        binding.hidePopup!!.startAnimation(bottomUp)
        binding.hidePopup!!.visibility = View.VISIBLE
    }

    private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
        /* setDisabled();
        setError();
       */
        // selectedListItem = "";
        selectedListItem1 = null
        //ArrayAdapter<String> ad = new ArrayAdapter<String>(getActivity(), R.layout.textcenter, R.id.textItem, salutationList);
        val spinnerAdapter = SpinnerAdapter1(activity, R.layout.textcenter, popupLstItems)
        requireActivity().findViewById<ListView>(R.id.popup_list)!!.adapter = spinnerAdapter
        if (isRole || isDistrict) {
            requireActivity().findViewById<ImageView>(R.id.cancel)!!.setImageResource(R.drawable.picker_done_icon)
        }
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        binding.hidePopup!!.startAnimation(bottomUp)
        binding.hidePopup!!.visibility = View.VISIBLE
    }

    override fun itemClicked(orgCheckboxState: HashMap<String, String>, orgSelectedItems: ArrayList<String>, orgSelectedItemIDS: ArrayList<String>) {
        if (isOrganization) {
            this.orgCheckboxState = orgCheckboxState
            this.orgSelectedItems = orgSelectedItems
            this.orgSelectedItemIDS = orgSelectedItemIDS
            var mulClassification = ""
            val jsonArray = JSONArray()
            for (i in orgSelectedItems.indices) {
                jsonArray.put(orgSelectedItems[i])
                mulClassification = if (i == orgSelectedItems.size - 1) {
                    mulClassification + orgSelectedItems[i]
                } else {
                    mulClassification + orgSelectedItems[i] + ","
                }
            }
            binding.edtOrganization!!.setText("")
            binding.edtOrganization!!.setText(mulClassification)
        }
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
            val tempFile = File(requireContext().cacheDir, fileName)
            requireContext().contentResolver.openInputStream(uri)?.use { input ->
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
        val builder = AlertDialog.Builder(requireActivity())
        builder.setTitle("Add Photo!")
        builder.setItems(items) { dialog, item ->
            when (items[item]) {
                "Take Photo" -> {
                    pendingCameraAction = true
                    if (hasCameraPermission(requireContext())) {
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
                    if (hasGalleryPermission(requireContext())) {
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
        val builder = androidx.appcompat.app.AlertDialog.Builder(requireActivity())
        builder.setTitle("Permissions required!")
            .setMessage("Camera needs few permissions to work properly. Grant them in settings.")
            .setPositiveButton("GOTO SETTINGS") { dialog, which -> openSettings(requireActivity()) }
            .setNegativeButton("CANCEL") { dialog, which -> }.show()
    }

    private fun startCameraIntentForResult() {
        // Clean up last time's image
        imageUri = null
        val takePictureIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        try {
            val values = ContentValues()
            values.put(MediaStore.Images.Media.TITLE, "New Picture")
            values.put(MediaStore.Images.Media.DESCRIPTION, "From Camera")
            imageUri = requireActivity().contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
            if (imageUri != null) {
                imageStoragePath = imageUri!!.path
            }
            takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri)
            takePictureIntent.putExtra("android.intent.extras.CAMERA_FACING", 1)
            takePictureIntent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION or Intent.FLAG_GRANT_READ_URI_PERMISSION)
            startActivityForResult(takePictureIntent, CAMERA_CAPTURE_IMAGE_REQUEST_CODE)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(requireContext(), "No Camera App Found", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        // if the result is capturing Image
        if (requestCode == CAMERA_CAPTURE_IMAGE_REQUEST_CODE) {
            if (resultCode == Activity.RESULT_OK) {
                // Refreshing the gallery
                tryReloadAndDetectInImage()
                //previewCapturedImage();
            } else if (resultCode == Activity.RESULT_CANCELED) {
                // user cancelled Image capture
                Toast.makeText(
                    requireActivity().applicationContext,
                    "User cancelled image capture", Toast.LENGTH_SHORT
                ).show()
            } else {
                // failed to capture image
                Toast.makeText(
                    requireActivity().applicationContext,
                    "Sorry! Failed to capture image", Toast.LENGTH_SHORT
                ).show()
            }
        } else if (requestCode == GALLERY_IMAGE_REQUEST_CODE && resultCode == Activity.RESULT_OK && null != data) {
            try {
                val selectedImage = data.data ?: return
                val tempFile = copyUriToCacheFile(selectedImage, "profile_${System.currentTimeMillis()}.jpg")
                if (tempFile != null && tempFile.exists()) {
                    imageStoragePath = tempFile.absolutePath
                    previewCapturedImage()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        } else if (requestCode == CAMERA_CAPTURE_VIDEO_REQUEST_CODE) {
            if (resultCode == Activity.RESULT_OK) {
                // Refreshing the gallery
                refreshGallery(requireActivity().applicationContext, imageStoragePath!!)

            } else if (resultCode == Activity.RESULT_CANCELED) {
                // user cancelled recording
                Toast.makeText(
                    requireActivity().applicationContext,
                    "User cancelled video recording", Toast.LENGTH_SHORT
                ).show()
            } else {
                // failed to record video
                Toast.makeText(
                    requireActivity().applicationContext,
                    "Sorry! Failed to record video", Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun tryReloadAndDetectInImage() {
        try {
            val uri = imageUri ?: return
            val imageBitmap: Bitmap = if (Build.VERSION.SDK_INT < 29) {
                MediaStore.Images.Media.getBitmap(requireActivity().contentResolver, uri)
            } else {
                val source = ImageDecoder.createSource(requireActivity().contentResolver, uri)
                ImageDecoder.decodeBitmap(source) { decoder, _, _ ->
                    decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                }
            }

            // Get the dimensions of the View
            val targetWidth = if (isLandScape) 640 else 480
            val maxHeight = if (isLandScape) 480 else 640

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
///            UploadImageVolleyRequest.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPLOADPROFILE_IMG, resizedBitmap, onFragmentCommunicator, fragmentManager)
            addUserViewModel.callUploadPhotoApi(resizedBitmap)

            requireActivity().findViewById<ImageView>(R.id.profile_image)!!.setImageBitmap(null)
            requireActivity().findViewById<ImageView>(R.id.profile_image)!!.setImageBitmap(resizedBitmap)
        } catch (e: IOException) {
            Log.e("ERROR", "Error retrieving saved image")
        }
    }

    var rotatedBitmap: Bitmap? = null
    private fun previewCapturedImage() {
        requireActivity().findViewById<ImageView>(R.id.profile_image)!!.visibility = View.VISIBLE
        Thread {
            var ei: ExifInterface? = null
            Log.i("captureImage method ", "previewCapturedImage method: " + Thread.currentThread().id + "")
            try {
                ei = imageStoragePath?.let { ExifInterface(it) }
                //imgPreview.setVisibility(View.VISIBLE);
                val bitmap = optimizeBitmap(BITMAP_SAMPLE_SIZE, imageStoragePath)
                val orientation = ei?.getAttributeInt(
                    ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_UNDEFINED
                )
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
                //UploadImageVolleyRequest.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.UPLOADPROFILE_IMG, rotatedBitmap!!, onFragmentCommunicator, fragmentManager)
                addUserViewModel.callUploadPhotoApi(rotatedBitmap!!)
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
                requireActivity().findViewById<ImageView>(R.id.profile_image)!!.setImageBitmap(rotatedBitmap)
                rotatedBitmap = null

                /* if (userChoosenTask.equalsIgnoreCase("Choose from Library")) {
                                    uploadedFilename = Utility.getUniqueTag() + ".jpg";
                                } else {
                                    uploadedFilename = Utility.getImgFname(imageStoragePath, "unknow_file.jpg");
                                }*/
                //imgPreview.setImageResource(R.drawable.nok);
            }
        }.start()
    }

    interface OnFragmentInteractionListener {
        fun onFragmentInteraction(uri: Uri?)
    }

    private var team_leader_state: MutableList<Common> = ArrayList()
    private var districtResultDto: MutableList<Common> = ArrayList()

    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                ApiRequestReferralCode.UPLOADPROFILE_IMG -> try {
                    if (jobject!!.getString("status").equals("SUCCESS", ignoreCase = true)) {
                        // imgRemove.setVisibility(View.VISIBLE);
                        Log.d("response", jobject.toString())
                        selectedimageurl = jobject.getString("filePath")
                    }
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
                ApiRequestReferralCode.GETTEAM_LEADER_STATE -> try {
                    var profileResponse: GetProfileResponse? = null
                    if (UserAddEditFragment.isActivityEdit) {
                        profileResponse = sharedPreferenceManager!!.patientDetails
                    }
                    val gson = Gson()
                    team_leader_state = ArrayList()
                    var i = 0
                    while (i < jsonArray!!.length()) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            // stateDto = gson.fromJson(String.valueOf(jobject), StateDto.class);
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
                            //team_leader_state.add(patientResponseDto)
                            if (UserAddEditFragment.isActivityEdit) {
                                if (profileResponse!!.mappeddistrict != null && profileResponse.mappeddistrict.size > 0) {
                                    if (profileResponse.mappeddistrict[0].id.parentgeography.equals(patientResponseDto.selectionid, ignoreCase = true)) {
                                        binding.edtState!!.setText(patientResponseDto.selectionvalue)
                                        //edt_state.setHint(patientResponseDto.getSelectionid());
                                    }
                                }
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
                ApiRequestReferralCode.GETTEAM_LEADER_DISTRICT -> try {
                    var profileResponse: GetProfileResponse? = null
                    if (UserAddEditFragment.isActivityEdit) {
                        profileResponse = sharedPreferenceManager!!.patientDetails
                    }
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    districtResultDto = gson.fromJson(jsonArray.toString(), userListType)
                    if (UserAddEditFragment.isActivityEdit) {
                        var mulDistrict = ""
                        if (profileResponse!!.mappeddistrict != null && profileResponse.mappeddistrict.size > 0) { //MAP district check
                            var j = 0
                            while (j < profileResponse.mappeddistrict.size) {
                                mulDistrict = if (j == profileResponse.mappeddistrict.size - 1) {
                                    mulDistrict + profileResponse.mappeddistrict[j].id.geographyname
                                } else {
                                    mulDistrict + profileResponse.mappeddistrict[j].id.geographyname + ","
                                }
                                j++
                            }
                            var i = 0
                            while (i < districtResultDto.size) {
                                var j = 0
                                while (j < profileResponse.roles.size) {
                                    if (profileResponse.roles[j].rolename.equals(districtResultDto[i].selectionvalue, ignoreCase = true)) {
                                        districtCheckboxState!![districtResultDto[i].selectionvalue] = i
                                        districtSelectedItems.add(districtResultDto[i].selectionvalue)
                                    }
                                    j++
                                }
                                i++
                            }
                        }
                        binding.edtDistrict!!.setText(mulDistrict)
                    }
                    /*if(currentCheck){

                        }
                        else{
                            CheckboxState.remove(ad_classic.getItem(position));
                            selectedItems.remove(ad_classic.getItem(position));
                        }*/
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETDEPARTMENT -> try {
                    var profileResponse: GetProfileResponse? = null
                    if (UserAddEditFragment.isActivityEdit) {
                        profileResponse = sharedPreferenceManager!!.patientDetails
                    }
                    val gson = Gson()
                    DeptList = ArrayList()
                    var i = 0
                    while (i < jsonArray!!.length()) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
                            //DeptList.add(patientResponseDto)
                            if (UserAddEditFragment.isActivityEdit) {
                                if (profileResponse!!.department.equals(patientResponseDto.selectionvalue, ignoreCase = true)) {
                                    binding.edtDepartment!!.setText(patientResponseDto.selectionvalue)
                                    binding.edtDepartment!!.hint = patientResponseDto.selectionid
                                }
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
                ApiRequestReferralCode.GETORGANIZATION -> try {
                    var profileResponse: GetProfileResponse? = null
                    if (UserAddEditFragment.isActivityEdit) {
                        profileResponse = sharedPreferenceManager!!.patientDetails
                    }
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    orgList = gson.fromJson(jsonArray.toString(), userListType)
                    if (UserAddEditFragment.isActivityEdit) {
                        var mulorg = ""
                        if (profileResponse!!.organizations != null && profileResponse.organizations.size > 0) {
                            var j = 0
                            while (j < profileResponse.organizations.size) {
                                mulorg = if (j == profileResponse.organizations.size - 1) {
                                    mulorg + profileResponse.organizations[j].orgName
                                } else {
                                    mulorg + profileResponse.organizations[j].orgName + ","
                                }
                                j++
                            }
                            var i = 0
                            while (i < orgList.size) {
                                var j = 0
                                while (j < profileResponse.organizations.size) {
                                    if (profileResponse.organizations[j].orgName.equals(orgList[i].selectionvalue, ignoreCase = true)) {
                                        orgCheckboxState[orgList[i].selectionvalue] = orgList[i].selectionid
                                        orgSelectedItems.add(orgList[i].selectionvalue)
                                    }
                                    j++
                                }
                                i++
                            }
                        }
                        binding.edtOrganization!!.setText(mulorg)
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GET_ALL_ROLE_LIST -> try {
                    var profileResponse: GetProfileResponse? = null
                    if (UserAddEditFragment.isActivityEdit) {
                        profileResponse = sharedPreferenceManager!!.patientDetails
                    }
                    val gson = Gson()
                    val userListType = object : TypeToken<ArrayList<StateDto?>?>() {}.type
                    roleList = gson.fromJson(jsonArray.toString(), userListType)
                    if (UserAddEditFragment.isActivityEdit) {
                        var mulrole = ""
                        if (profileResponse!!.roles != null && profileResponse.roles.size > 0) {
                            var j = 0
                            while (j < profileResponse.roles.size) {
                                mulrole = if (j == profileResponse.roles.size - 1) {
                                    mulrole + profileResponse.roles[j].rolename
                                } else {
                                    mulrole + profileResponse.roles[j].rolename + ","
                                }
                                j++
                            }
                            var i = 0
                            while (i < roleList.size) {
                                var j = 0
                                while (j < profileResponse.roles.size) {
                                    if (profileResponse.roles[j].rolename.equals(roleList[i].selectionvalue, ignoreCase = true)) {
                                        roleCheckboxState!![roleList[i].selectionvalue] = i
                                        roleSelectedItems.add(roleList[i].selectionvalue)
                                        if (profileResponse.roles[j].rolename.contains("ROLE_TEAM_LEADER")) {
                                            binding.edtState!!.isEnabled = true
                                            binding.edtDistrict!!.isEnabled = true
                                        }
                                    }
                                    j++
                                }
                                i++
                            }
                        }
                        binding.edtRole!!.setText(mulrole)
                    }
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.USER -> try {
                    if (jobject!!.has("username")) {
                        Constant.isPatientInfoFilled = false
                        sharedPreferenceManager!!.setPassengerDetails(null)
                        open("Registration Completed Successfully!\n password has been sent to your registered email.")
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                ApiRequestReferralCode.EDITUSER -> try {
                    if (jobject!!.has("entityId")) {
                        Constant.isPatientInfoFilled = false
                        sharedPreferenceManager!!.setPassengerDetails(null)
                        ///

                        ////
                        open("User data Updated successfully!")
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

    fun open(msg: String?) {
        dialogcomon(activity, "Alert", msg, true, "OK", object : AlertEventInterface {
            override fun yesListner() {
                if (iscallFromLogin != null) {
                    if (iscallFromLogin.equals("YES", ignoreCase = true)) {
                        requireActivity().finish()
                    } else {
                        requireActivity().onBackPressed()
                    }
                } else {

                    requireActivity().onBackPressed()
                }
            }

            override fun nesListner() {}
        })
    }

    companion object {
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"
        private var imageStoragePath: String? = null
        fun newInstance(param1: String?, param2: String?): OrgInfoFragment {
            val fragment = OrgInfoFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}