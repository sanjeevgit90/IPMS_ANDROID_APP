package com.aurionpro.gsg_ipms.ui.manage_user.ui

import android.app.DatePickerDialog
import android.content.Context
import android.net.Uri
import android.os.Bundle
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
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter.SpinnerAdapter1
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentBasicInfoBinding
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.model.state.StateDto
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.manage_user.repository.AddUserRepository
import com.aurionpro.gsg_ipms.ui.manage_user.viewmodel.AddUserViewModel
import com.aurionpro.gsg_ipms.ui.manage_user.viewmodel.AddUserViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.util.FontSelection
import com.aurionpro.gsg_ipms.util.ValidationRegex.checkwithoutSpecialchar
import com.aurionpro.gsg_ipms.util.ValidationRegex.isEmailAddress
import com.aurionpro.gsg_ipms.util.ValidationRegex.isValidPhoneNumber
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.hideSoftKeyboard
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.removeNumberTextInput
import com.aurionpro.gsg_ipms.utility.Utility.setTypeFace
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.aurionpro.gsg_ipms.utility.Utility.stringTolong
import com.google.gson.Gson
import com.google.gson.JsonIOException
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

class BasicInfoFragment : Fragment(), View.OnClickListener, OnTouchListener, OnFocusChangeListener {
    private var mParam1: String? = null
    private var mParam2: String? = null
	private lateinit var binding:FragmentBasicInfoBinding
//    private var btnSavePatientInfo: Button? = null

    // private EditText  edt_economic_classification,edt_quarantine_level,edt_medical_history,edt_family_member_count,edt_patient_occupation,edt_emergency_contact_number,edt_relative_contact_number,edt_relative_name,edt_contactNumber,edt_age,edt_gender,edt_patientName;
//    private var binding.edtFirstName: EditText? = null
//    private var binding.edtLastName: EditText? = null
//    private var edt_gender: EditText? = null
//    private var edt_mobileNumber: EditText? = null
//    private var edt_bloodGroup: EditText? = null
//    private var edt_dob: EditText? = null
//    private var edt_emailid: EditText? = null
//    private var binding.edtEmergencyContactMobile: EditText? = null
//    private var edt_emergencyContactPerson: EditText? = null
//    private var edt_address: EditText? = null
//    private var edt_district: EditText? = null
//    private var edt_state: EditText? = null
//    private var edt_country: EditText? = null

    // private EditText  edt_family_member_count,edt_traveller_address,edt_medical_history,edt_travellerAge,edt_travellerCountryOfOrgin,edt_travellingDestination,edt_travellingSource,edt_travelllerName;
    //private TextView txt_economic_classification,txt_quarantine_level;
    private var sharedPreferenceManager: SharedPreferenceManager? = null

    ///
    private var isState = false
    private var isDistrict = false
    private var isGender = false
    private var isbloodGroup = false

    //    private var listView: ListView? = null
//    private var hidePopup: LinearLayout? = null
//    private val btnApply: Button? = null
//    private val context: MainActivity? = null
//    private val progress: ProgressBar? = null
//    private var popup_header: TextView? = null
//    private var cancel: ImageView? = null
//    private var confirm: ImageView? = null
    private var selectedListItem1: spinnerDto? = null
    private var bottomDown: Animation? = null
    private var spinnerList = ArrayList<spinnerDto>()

    ///
    private val mListener: OnFragmentInteractionListener? = null
    private val stateDto: StateDto? = null
    private val districtDto: StateDto? = null
    private var stateResultDtos: MutableList<Common> = ArrayList()
    private var districtResultDto: MutableList<Common> = ArrayList()

    private lateinit var addUserViewModel: AddUserViewModel

    // NavController navController;
    var mContext: Context? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            mParam1 = requireArguments().getString(ARG_PARAM1)
            mParam2 = requireArguments().getString(ARG_PARAM2)
        }
//        RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALL_STATE, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // navController = Navigation.findNavController(view);
        initView()
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        if (savedInstanceState != null) {
            val stateId = savedInstanceState.getString("edt_state", "")
            val districtId = savedInstanceState.getString("edt_district", "")
            binding.edtDistrict!!.hint = stateId
            binding.edtDistrict!!.hint = districtId
            //Restore the fragment's state here
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("binding.edtDistrict", binding.edtDistrict!!.hint.toString() + "")
        outState.putString("edt_district", binding.edtDistrict!!.hint.toString() + "")

        //Save the fragment's state here
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        binding = FragmentBasicInfoBinding.inflate(layoutInflater, container, false)
        mContext = activity
        hideSoftKeyboard(activity)
        // context.getSupportActionBar().setTitle(Constant.TITLE_BOdy_temp);
        return binding.root
    }

    private fun initView() {
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        sharedPreferenceManager = SharedPreferenceManager.instance
//        btnSavePatientInfo = view!!.findViewById<View>(R.id.btnSavePatientInfo) as Button
//        binding.edtFirstName = view.findViewById<View>(R.id.edt_skillTitle) as EditText
//        binding.edtLastName = view.findViewById<View>(R.id.edt_empcode) as EditText
//        edt_gender = view.findViewById<View>(R.id.edt_gender) as EditText
//        edt_bloodGroup = view.findViewById<View>(R.id.edt_bloodGroup) as EditText
//        edt_mobileNumber = view.findViewById<View>(R.id.edt_mobileNumber) as EditText
//        edt_dob = view.findViewById<View>(R.id.edt_dob) as EditText
//        edt_emailid = view.findViewById<View>(R.id.edt_emailid) as EditText
//        binding.edtEmergencyContactMobile = view.findViewById<View>(R.id.edt_skill_desdcription) as EditText
//        edt_emergencyContactPerson = view.findViewById<View>(R.id.edt_emergencyContactPerson) as EditText
//        edt_address = view.findViewById<View>(R.id.edt_address) as EditText
//        edt_district = view.findViewById<View>(R.id.edt_district) as EditText
//        edt_state = view.findViewById<View>(R.id.edt_state) as EditText
//        edt_country = view.findViewById<View>(R.id.edt_country) as EditText
        removeNumberTextInput(binding.edtFirstName!!)
        removeNumberTextInput(binding.edtLastName!!)
        removeNumberTextInput(binding.edtEmergencyContactPerson!!)
        removeNumberTextInput(binding.edtAddress!!)
//        cancel = view.findViewById<View>(R.id.cancel) as ImageView
//        confirm = view.findViewById<View>(R.id.confirm) as ImageView
//        listView = view.findViewById<View>(R.id.popup_list) as ListView
//        hidePopup = view.findViewById<View>(R.id.hidePopup) as LinearLayout
//        popup_header = view.findViewById<View>(R.id.popup_header) as TextView
        requireActivity().findViewById<ImageView>(R.id.cancel)!!.setOnClickListener(this)
		requireActivity().findViewById<ImageView>(R.id.confirm)!!.setOnClickListener(this)
        binding.edtBloodGroup!!.setOnTouchListener(this)
        binding.edtDob!!.setOnTouchListener(this)
        binding.edtState!!.setOnTouchListener(this)
        binding.edtDistrict!!.setOnTouchListener(this)
        binding.edtDistrict!!.onFocusChangeListener = this
        binding.edtDistrict!!.onFocusChangeListener = this
        binding.edtDob!!.onFocusChangeListener = this
        binding.edtBloodGroup!!.onFocusChangeListener = this

        requireActivity().findViewById<ListView>(R.id.popup_list)!!.onItemClickListener = OnItemClickListener { parent, view, position, id ->
            selectedListItem1 = spinnerList[position]
            if (selectedListItem1 != null) {
                if (isState) {
                    binding.edtDistrict!!.setText(selectedListItem1!!.showText)
                    binding.edtDistrict!!.hint = selectedListItem1!!.passText
                    binding.edtDistrict!!.setText("")
                    binding.edtDistrict!!.hint = "District"
                    val jsonObject2 = JSONObject()
                    try {
                        jsonObject2.put("body", selectedListItem1!!.showText)
                        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, onFragmentCommunicator, null)
                        addUserViewModel.callDistrictApi(selectedListItem1!!.showText)
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                    setNext()
                } else if (isDistrict) {
                    binding.edtDistrict!!.setText(selectedListItem1!!.showText)
                    binding.edtDistrict!!.hint = selectedListItem1!!.passText
                    setNext()
                } else if (isGender) {
                    binding.edtGender!!.setText(selectedListItem1!!.showText)
                    binding.edtGender!!.hint = selectedListItem1!!.passText
                } else if (isbloodGroup) {
                    binding.edtBloodGroup!!.setText(selectedListItem1!!.showText)
                    binding.edtBloodGroup!!.hint = selectedListItem1!!.passText
                }
            }
            binding.hidePopup!!.startAnimation(bottomDown)
            binding.hidePopup!!.visibility = View.INVISIBLE
        }

        setTypeFace(mContext!!, FontSelection.openSans_Bold, requireActivity().findViewById<TextView>(R.id.popup_header)!!)
        binding.edtGender!!.setOnTouchListener(this)
        binding.edtGender!!.onFocusChangeListener = this
        binding.btnSavePatientInfo!!.setOnClickListener(this)

        val addUserViewModelProviderFactory = AddUserViewModelProviderFactory(requireActivity(), AddUserRepository())
        addUserViewModel = ViewModelProvider(this, addUserViewModelProviderFactory).get(AddUserViewModel::class.java)

        addUserViewModel.callStateApi()

        if (UserAddEditFragment.isActivityEdit) {
            setdataToFieldinEditMode()
        } else {
            sharedPreferenceManager!!.setPassengerDetails(null)
        }

        checkNextBtnVisibility()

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
                                stateResultDtos.clear()
                                stateResultDtos.addAll(list)

                                if (UserAddEditFragment.isActivityEdit) {
                                    for (i in stateResultDtos) {
                                        if (profileResponse!!.state.equals(i.selectionid, ignoreCase = true)) {
                                            binding.edtDistrict!!.setText(i.selectionvalue)
                                            binding.edtDistrict!!.hint = i.selectionid
                                        }
                                    }
                                }
                            }
                        }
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
                                    for (i in stateResultDtos) {
                                        if (profileResponse!!.district.equals(i.selectionid, ignoreCase = true)) {
                                            binding.edtDistrict!!.setText(i.selectionvalue)
                                            binding.edtDistrict!!.hint = i.selectionid
                                        }
                                    }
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
        val (_, _, _, _, _, _, _, firstName, lastName, emailId, mobileNumber, dob, gender, _, _, address, district, state, country, _, emergencyContactPerson, emergencyContactMobile, _, _, _, _, _, _, bloodGroup) = sharedPreferenceManager!!.patientDetails
        val jsonObject2 = JSONObject()
        try {
            jsonObject2.put("body", state)
            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, onFragmentCommunicator, null)
            if (state != null) {
                addUserViewModel.callDistrictApi(state)
            }
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        binding.edtFirstName!!.setText(firstName)
        binding.edtLastName!!.setText(lastName)
        binding.edtGender!!.setText(gender)
        binding.edtGender!!.hint = gender
        binding.edtBloodGroup!!.setText(bloodGroup)
        binding.edtMobileNumber!!.setText(mobileNumber)
        binding.edtDob!!.setText(longToString(dob))
        binding.edtEmailid!!.setText(emailId)
        binding.edtEmergencyContactMobile!!.setText(emergencyContactMobile)
        binding.edtEmergencyContactPerson!!.setText(emergencyContactPerson)
        binding.edtAddress!!.setText(address)
        binding.edtDistrict!!.setText(district)
        binding.edtDistrict!!.setText(state)
        binding.edtCountry!!.setText(country)
        binding.edtFirstName!!.isEnabled = false
        binding.edtLastName!!.isEnabled = false
        binding.edtDob!!.isEnabled = false
        binding.edtGender!!.isEnabled = false
    }

    private fun checkNextBtnVisibility() {
        binding.edtFirstName!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtLastName!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtGender!!.addTextChangedListener(object : TextWatcher {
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
        binding.edtBloodGroup!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                setNext()
            }

            override fun afterTextChanged(s: Editable) {}
        })
        binding.edtDob!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtEmailid!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtEmergencyContactMobile!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtEmergencyContactPerson!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtAddress!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtDistrict!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtDistrict!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtCountry!!.addTextChangedListener(object : TextWatcher {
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

    private fun savePatient() {
        if (!validatePatientData()) {
            val firstname = binding.edtFirstName!!.text.toString()
            val lastname = binding.edtLastName!!.text.toString()
            val mobileNumber = binding.edtMobileNumber!!.text.toString()
            val gender = binding.edtGender!!.text.toString()
            val bloodgroup = binding.edtBloodGroup!!.text.toString()
            val dob = binding.edtDob!!.text.toString()
            val emailid = binding.edtEmailid!!.text.toString()
            val emrg_contactnumber = binding.edtEmergencyContactMobile!!.text.toString()
            val emrg_contactperson = binding.edtEmergencyContactPerson!!.text.toString()
            val address = binding.edtAddress!!.text.toString()
            val district = binding.edtDistrict!!.text.toString()
            val state = binding.edtDistrict!!.text.toString()
            val country = binding.edtCountry!!.text.toString()
            val empUserRequestDto = sharedPreferenceManager!!.patientDetails


            //save body temp.
            empUserRequestDto.firstName = firstname
            empUserRequestDto.lastName = lastname
            empUserRequestDto.mobileNumber = mobileNumber
            empUserRequestDto.gender = gender
            empUserRequestDto.bloodGroup = bloodgroup
            empUserRequestDto.dob = stringTolong(dob)
            empUserRequestDto.emailId = emailid.toLowerCase()
            empUserRequestDto.emergencyContactMobile = emrg_contactnumber
            empUserRequestDto.emergencyContactPerson = emrg_contactperson
            empUserRequestDto.address = address
            empUserRequestDto.district = district
            empUserRequestDto.state = state
            empUserRequestDto.country = country
            empUserRequestDto.userName = emailid.toLowerCase()
            //   empUserRequestDto.setPassword(firstname+dob.substring(0,dob.length()-5));


            //save contry of origin
            val gson1 = Gson()
            val json = gson1.toJson(empUserRequestDto)
            var jsonObject1: JSONObject? = null
            try {
                jsonObject1 = JSONObject(json)
                sharedPreferenceManager!!.setPatientDetails(jsonObject1)
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            Constant.isPatientInfoFilled = true
            UserAddEditFragment.viewPager!!.setCurrentItem(UserAddEditFragment.viewPager!!.getCurrentItem() + 1, true)
            // navController.navigate(R.id.action_HIMSFragment_to_HIMSFragmentAddress);
        } else {
            if (focusView === binding.edtGender) {
                focusView!!.requestFocus()
                hideSoftKeyboard(activity)
            } else {
                focusView!!.requestFocus()
            }

            // There was an error; don't attempt login and focus the first
            // forml=>>>>>>> field with an error.
            // focusView.requestFocus();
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
        //  binding.edtFirstName,binding.edtLastName,edt_gender,edt_bloodGroup,edt_dob,edt_emailid,binding.edtEmergencyContactMobile,edt_emergencyContactPerson,edt_address,edt_district,binding.edtDistrict,edt_country;
        binding.edtFirstName!!.error = null
        binding.edtLastName!!.error = null
        binding.edtGender!!.error = null
        binding.edtBloodGroup!!.error = null
        binding.edtDob!!.error = null
        binding.edtEmailid!!.error = null
        binding.edtEmergencyContactMobile!!.error = null
        binding.edtEmergencyContactPerson!!.error = null
        binding.edtAddress!!.error = null
        binding.edtDistrict!!.error = null
        binding.edtDistrict!!.error = null
        binding.edtCountry!!.error = null
        binding.edtMobileNumber!!.error = null

        val firstname = binding.edtFirstName!!.text.toString()
        val lastname = binding.edtLastName!!.text.toString()
        val gender = binding.edtGender!!.text.toString()
        val bloodgroup = binding.edtBloodGroup!!.text.toString()
        val dob = binding.edtDob!!.text.toString()
        val emailid = binding.edtEmailid!!.text.toString()
        val emrg_contactnumber = binding.edtEmergencyContactMobile!!.text.toString()
        val emrg_contactperson = binding.edtEmergencyContactPerson!!.text.toString()
        val address = binding.edtAddress!!.text.toString()
        val district = binding.edtDistrict!!.text.toString()
        val state = binding.edtDistrict!!.text.toString()
        val country = binding.edtCountry!!.text.toString()
        val mobileNumber = binding.edtMobileNumber!!.text.toString()
        var cancel = false


        // Check for a valid password, if the user entered one.
        if (!checkwithoutSpecialchar(binding.edtFirstName!!, true, getString(R.string.error_fistname))) {
            focusView = binding.edtFirstName
            cancel = true
        } else if (!checkwithoutSpecialchar(binding.edtLastName!!, true, getString(R.string.error_lastname))) {
            focusView = binding.edtLastName
            cancel = true
        } else if (!isValidPhoneNumber(binding.edtMobileNumber!!, getString(R.string.error__contact_number))) {
            // edt_contactNumber.setError(null);
            //            mobile_edittext.requestFocus();
            focusView = binding.edtMobileNumber
            cancel = true
            //            return ret;
        } else if (TextUtils.isEmpty(gender)) {
            binding.edtGender!!.error = getString(R.string.error_gender)
            /* Snackbar snackbar = Snackbar
                    .make(edt_gender, getString(R.string.error_gender), Snackbar.LENGTH_SHORT);

            snackbar.show();*/focusView = binding.edtGender
            cancel = true
        } else if (TextUtils.isEmpty(dob)) {
            binding.edtDob!!.error = getString(R.string.error_dob)
            focusView = binding.edtDob
            cancel = true
        } else if (!isEmailAddress(binding.edtEmailid!!, true)) {
            // edt_contactNumber.setError(null);
            //            mobile_edittext.requestFocus();
            focusView = binding.edtEmailid
            cancel = true
            //            return ret;
        } else if (!isValidPhoneNumber(binding.edtEmergencyContactMobile!!, getString(R.string.error_emergency_number))) {
            focusView = binding.edtEmergencyContactMobile
            cancel = true
        } else if (!checkwithoutSpecialchar(binding.edtEmergencyContactPerson!!, true, getString(R.string.error_emergency_contact_name))) {
            focusView = binding.edtEmergencyContactPerson
            cancel = true
        } else if (TextUtils.isEmpty(state)) {
            binding.edtDistrict!!.error = "Select Common"
            focusView = binding.edtDistrict
            cancel = true
        } else if (TextUtils.isEmpty(district)) {
            binding.edtDistrict!!.error = "Select District"
            focusView = binding.edtDistrict
            cancel = true
        }

        /*else if (TextUtils.isEmpty(country)) {
            edt_country.setError(getString(R.string.error_country));
            focusView = edt_country;
            cancel = true;
        }*/return cancel
    }

    override fun onClick(v: View) {
        when (v.id) {
            R.id.btnSavePatientInfo -> savePatient()
            R.id.cancel -> {
                //setEnabled();
                // selectedListItem = "";
                selectedListItem1 = null
                binding.hidePopup!!.startAnimation(bottomDown)
                binding.hidePopup!!.visibility = View.INVISIBLE
            }
            R.id.confirm -> {
                // setEnabled();
                if (selectedListItem1 != null) {
                    if (isState) {
                        binding.edtDistrict!!.setText(selectedListItem1!!.showText)
                        binding.edtDistrict!!.hint = selectedListItem1!!.passText
                        binding.edtDistrict!!.setText("")
                        binding.edtDistrict!!.hint = ""
                        binding.edtDistrict!!.hint = "District"
                        val jsonObject2 = JSONObject()
                        try {
                            jsonObject2.put("body", selectedListItem1!!.showText)
                            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, onFragmentCommunicator, null)
                            addUserViewModel.callDistrictApi(selectedListItem1!!.showText)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                        setNext()
                    } else if (isDistrict) {
                        binding.edtDistrict!!.setText(selectedListItem1!!.showText)
                        binding.edtDistrict!!.hint = selectedListItem1!!.passText
                        setNext()
                    } else if (isGender) {
                        binding.edtGender!!.setText(selectedListItem1!!.showText)
                        binding.edtGender!!.hint = selectedListItem1!!.passText
                    } else if (isbloodGroup) {
                        binding.edtBloodGroup!!.setText(selectedListItem1!!.showText)
                        binding.edtBloodGroup!!.hint = selectedListItem1!!.passText
                    }
                }
                binding.hidePopup!!.startAnimation(bottomDown)
                binding.hidePopup!!.visibility = View.INVISIBLE
            }
        }
    }

    override fun onTouch(v: View, event: MotionEvent): Boolean {
        when (v.id) {
            R.id.edt_dob -> if (MotionEvent.ACTION_UP == event.action) {
                ////////////////////////////////////////////////////
                hideSoftKeyboard(activity)
                val mYear: Int
                val mMonth: Int
                val mDay: Int
                val c = Calendar.getInstance()
                var selecteddate = ""
                if (TextUtils.isEmpty(binding.edtDob!!.text.toString())) {
                    mYear = c[Calendar.YEAR]
                    mMonth = c[Calendar.MONTH]
                    mDay = c[Calendar.DAY_OF_MONTH]
                } else {
                    selecteddate = binding.edtDob!!.text.toString()
                    val ss = selecteddate.split("/").toTypedArray()
                    mDay = ss[0].toInt()
                    mMonth = ss[1].toInt() - 1
                    mYear = ss[2].toInt()
                }
                //////
                val datePickerDialog1 = DatePickerDialog(requireActivity(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                    val entereddob = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year /*format2LenStr(dayOfMonth)*/
                    binding.edtDob!!.setText(entereddob)
                    binding.edtEmailid!!.requestFocus()
                    setNext()
                }, mYear, mMonth, mDay)
                datePickerDialog1.datePicker.maxDate = System.currentTimeMillis()
                datePickerDialog1.show()
            }
            R.id.edt_bloodGroup -> if (MotionEvent.ACTION_UP == event.action) {
                hideSoftKeyboard(activity)
                isDistrict = false
                isState = false
                isGender = false
                isbloodGroup = true
                binding.edtDistrict!!.error = null
                spinnerList = ArrayList()
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Blood Group"
                spinnerList = ArrayList()
                val dto = spinnerDto()
                dto.showText = "A+"
                dto.passText = "A+"
                spinnerList.add(dto)
                val dto1 = spinnerDto()
                dto1.showText = "A-"
                dto1.passText = "A-"
                spinnerList.add(dto1)
                val dto2 = spinnerDto()
                dto2.showText = "B+"
                dto2.passText = "B+"
                spinnerList.add(dto2)
                val dto3 = spinnerDto()
                dto3.showText = "B-"
                dto3.passText = "B-"
                spinnerList.add(dto3)
                val dto4 = spinnerDto()
                dto4.showText = "AB+"
                dto4.passText = "AB+"
                spinnerList.add(dto4)
                val dto5 = spinnerDto()
                dto5.showText = "AB-"
                dto5.passText = "AB-"
                spinnerList.add(dto5)
                val dto6 = spinnerDto()
                dto6.showText = "O+"
                dto6.passText = "O+"
                spinnerList.add(dto6)
                val dto7 = spinnerDto()
                dto7.showText = "O-"
                dto7.passText = "O-"
                spinnerList.add(dto7)
                setPopupListAdapterProject(spinnerList)


                /*try {
                        if (stateResultDtos.size() > 0) {
                            for (int i = 0; i < stateResultDtos.size(); i++) {

                                spinnerDto dto = new spinnerDto();
                                dto.setShowText(stateResultDtos.get(i).getSelectionvalue());
                                dto.setPassText(stateResultDtos.get(i).getSelectionid());
                                spinnerList.add(dto);
                            }
                        }
                        setPopupListAdapterProject(spinnerList);
                        // }
                    } catch (Exception e) {

                    }*/
            }
            R.id.edt_state -> if (MotionEvent.ACTION_UP == event.action) {
                hideSoftKeyboard(activity)
                try {
                    if (stateResultDtos.size > 0) {
                        isDistrict = false
                        isState = true
                        isGender = false
                        isbloodGroup = false
                        binding.edtDistrict!!.error = null
                        spinnerList = ArrayList()
                        requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "SELECT STATE"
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
                        //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALL_STATE, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                        addUserViewModel.callStateApi()
                    }

                    // }
                } catch (e: Exception) {
                }
            }
            R.id.edt_district -> if (MotionEvent.ACTION_UP == event.action) {
                hideSoftKeyboard(activity)
                if (TextUtils.isEmpty(binding.edtDistrict!!.text.toString())) {
                    binding.edtDistrict!!.error = "Select Common First!"
                    binding.edtDistrict!!.requestFocus()
                    return false
                }
                try {
                    if (districtResultDto.size > 0) {
                        binding.edtDistrict!!.error = null
                        isDistrict = true
                        isState = false
                        isGender = false
                        isbloodGroup = false
                        spinnerList = ArrayList()
                        requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "SELECT DISTRICT"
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
                            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALLDISTRICT, "", jsonObject2 /*jsonObject*/, onFragmentCommunicator, null)
                            addUserViewModel.callDistrictApi(selectedListItem1!!.showText)
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                    }
                } catch (e: Exception) {
                }
            }
            R.id.edt_gender -> if (MotionEvent.ACTION_UP == event.action) {
                hideSoftKeyboard(activity)
                isDistrict = false
                isState = false
                isGender = true
                isbloodGroup = false
                spinnerList = ArrayList()
                requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "SELECT GENDER"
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
        }
        return true
    }

    override fun onFocusChange(v: View, hasFocus: Boolean) {
        when (v.id) {
            R.id.edt_state -> hideSoftKeyboard(activity)
            R.id.edt_district -> hideSoftKeyboard(activity)
            R.id.edt_gender -> hideSoftKeyboard(activity)
            R.id.edt_bloodGroup -> hideSoftKeyboard(activity)
        }
    }
    /* @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnFragmentInteractionListener) {
            mListener = (OnFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnFragmentInteractionListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mListener = null;
    }*/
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

    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                ApiRequestReferralCode.GETALL_STATE -> try {
                    var profileResponse: GetProfileResponse? = null
                    if (UserAddEditFragment.isActivityEdit) {
                        profileResponse = sharedPreferenceManager!!.patientDetails
                    }
                    val gson = Gson()
                    stateResultDtos = ArrayList()
                    var i = 0
                    while (i < jsonArray!!.length()) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            // stateDto = gson.fromJson(String.valueOf(jobject), StateDto.class);
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
//                            stateResultDtos.add(patientResponseDto)
                            if (UserAddEditFragment.isActivityEdit) {
                                if (profileResponse!!.state.equals(patientResponseDto.selectionid, ignoreCase = true)) {
                                    binding.edtDistrict!!.setText(patientResponseDto.selectionvalue)
                                    binding.edtDistrict!!.hint = patientResponseDto.selectionid
                                }
                            }
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        } catch (e: NullPointerException) {
                            e.printStackTrace()
                        }
                        i++
                    }


                    /* if (jobject.has("status")) {
                            if (jobject.getString("status").equalsIgnoreCase("SUCCESS")) {

                                stateDto = gson.fromJson(String.valueOf(jobject), StateDto.class);
                                stateResultDtos = new ArrayList<StateDto>();
                                stateResultDtos = stateDto.getSearchResults();
                            }

                        } else {

                        }*/
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                }
                ApiRequestReferralCode.GETALLDISTRICT -> try {
                    var profileResponse: GetProfileResponse? = null
                    if (UserAddEditFragment.isActivityEdit) {
                        profileResponse = sharedPreferenceManager!!.patientDetails
                    }
                    val gson = Gson()
                    districtResultDto = ArrayList()
                    var i = 0
                    while (i < jsonArray!!.length()) {
                        var jsonobject: JSONObject? = null
                        try {
                            jsonobject = jsonArray.getJSONObject(i)
                            // stateDto = gson.fromJson(String.valueOf(jobject), StateDto.class);
                            val patientResponseDto = gson.fromJson(jsonobject.toString(), StateDto::class.java)
//                            districtResultDto.add(patientResponseDto)
                            if (UserAddEditFragment.isActivityEdit) {
                                if (profileResponse!!.district.equals(patientResponseDto.selectionid, ignoreCase = true)) {
                                    binding.edtDistrict!!.setText(patientResponseDto.selectionvalue)
                                    binding.edtDistrict!!.hint = patientResponseDto.selectionid
                                }
                            }
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        } catch (e: NullPointerException) {
                            e.printStackTrace()
                        }
                        i++
                    }

                    /*JSONObject jsonObject =new JSONObject(response_info);
                        if (jsonObject.has("status")) {
                            if (jsonObject.getString("status").equalsIgnoreCase("SUCCESS")) {

                                Gson gson = new Gson();
                                districtDto = gson.fromJson(String.valueOf(jsonObject), StateDto.class);
                                districtResultDto = new ArrayList<StateDto>();
                                districtResultDto = districtDto.getSearchResults();
                            }

                        } else {

                        }*/
                } catch (e: NumberFormatException) {
                } catch (e: JsonIOException) {
                    hideOverlay(fragmentManager)
                } /*catch (JSONException e) {
                        e.printStackTrace();
                    }*/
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

    private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
        /* setDisabled();
        setError();
       */
        // selectedListItem = "";
        selectedListItem1 = null
        //ArrayAdapter<String> ad = new ArrayAdapter<String>(getActivity(), R.layout.textcenter, R.id.textItem, salutationList);
        val spinnerAdapter = SpinnerAdapter1(activity, R.layout.textcenter, popupLstItems)
        requireActivity().findViewById<ListView>(R.id.popup_list)!!.adapter = spinnerAdapter
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        binding.hidePopup!!.startAnimation(bottomUp)
        binding.hidePopup!!.visibility = View.VISIBLE
    } /* public void open(String msg){
        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(getActivity());
        alertDialogBuilder.setMessage(msg);
        alertDialogBuilder.setPositiveButton("Ok",
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface arg0, int arg1) {
                        arg0.dismiss();
                        getActivity().finish();

                    }
                });

        AlertDialog alertDialog = alertDialogBuilder.create();
        alertDialog.show();
    }*/

    companion object {
        // TODO: Rename parameter arguments, choose names that match
        // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"

        // TODO: Rename and change types and number of parameters
        fun newInstance(param1: String?, param2: String?): BasicInfoFragment {
            val fragment = BasicInfoFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}