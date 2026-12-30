package com.aurionpro.gsg_ipms.ui.ticket_master.ui

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.text.format.DateFormat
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
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.Navigation
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter.SpinnerAdapter1
import com.aurionpro.gsg_ipms.adapter.SpinnerChkAdapter1
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentTicketLoggingDetailsBinding
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.ItemCheckboxListener
import com.aurionpro.gsg_ipms.model.spinnerDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.ui.ticket_master.data.Common
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.TicketCreationResponse
import com.aurionpro.gsg_ipms.ui.ticket_master.repository.AddTicketRepository
import com.aurionpro.gsg_ipms.ui.ticket_master.viewmodel.TicketLoggingViewModel
import com.aurionpro.gsg_ipms.ui.ticket_master.viewmodel.TicketLoggingViewModelProviderFactory
import com.aurionpro.gsg_ipms.utility.Resource
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility.dateTimeToLongString
import com.aurionpro.gsg_ipms.utility.Utility.dialogcomon
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.hideSoftKeyboard
import com.aurionpro.gsg_ipms.utility.Utility.longToDateTimeString
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*


class TicketLoggingDetailsFragment : Fragment(), OnFocusChangeListener, ItemCheckboxListener {

    private var iscallFromLogin: String? = null
    private var mParam2: String? = null

    private lateinit var binding:FragmentTicketLoggingDetailsBinding

    var creationDate: String? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var focusView: View? = null
    private val mListener: OnFragmentInteractionListener? = null

    var navController: NavController? = null
    private var mContext: MainActivity? = null

    private var isTicketOwner = false
    private var isTicketType = false
    private var isPriority = false
    private var isMode = false
    private var isAssignedTo = false
    private var isStatus = false
    private var isTicketCategory = false
    private var isSubCategory = false
    private var isDepartment = false
    private var isClassification = false

    private var selectedListItem1: spinnerDto? = null
    private var bottomDown: Animation? = null
    private var spinnerList = ArrayList<spinnerDto>()

    var isLandScape = false
    var selectedimageurl = ""

    private var userProfileResultDto: MutableList<Common> = ArrayList()
    private var ticketCategoryResultDto: MutableList<Common> = ArrayList()
    private var ticketSubCategoryResultDto: MutableList<Common> = ArrayList()
    private var departmentResultDto: MutableList<Common> = ArrayList()
    private var classificationResultDto: MutableList<Common> = ArrayList()

    lateinit var ticketLoggingViewModel: TicketLoggingViewModel
    private lateinit var ticketCreationResponse: TicketCreationResponse

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            iscallFromLogin = arguments?.getString(ARG_PARAM1)
            mParam2 = arguments?.getString(ARG_PARAM2)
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

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        var view: View? = null
        binding = FragmentTicketLoggingDetailsBinding.inflate(layoutInflater, container, false)

        sharedPreferenceManager = SharedPreferenceManager.instance
        ticketCreationResponse = sharedPreferenceManager!!.ticketCreationResponse

        return binding.root
    }

    override fun setUserVisibleHint(isVisibleToUser: Boolean) {
        super.setUserVisibleHint(isVisibleToUser)
        if (isVisibleToUser) {
            ticketLoggingViewModel.callClassificationAPI()
            if (AddTicketFragment.isActivityEdit) {
                setData()
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (iscallFromLogin != null) {

        } else {
            mContext = activity as MainActivity?
            navController = Navigation.findNavController(view)
        }

        initView()

        val addTicketRepository = AddTicketRepository(requireActivity())
        val viewModelProviderFactory = TicketLoggingViewModelProviderFactory(requireActivity(), addTicketRepository)
        ticketLoggingViewModel =
                ViewModelProvider(this, viewModelProviderFactory).get(TicketLoggingViewModel::class.java)

        ticketLoggingViewModel.callTicketLoggingAPIs()

        if (AddTicketFragment.isActivityEdit) {
            binding.submit.text = "UPDATE"
        } else {
           binding.submit.text = "SUBMIT"
        }

        ticketLoggingViewModel.getCommon().observe(viewLifecycleOwner, Observer { response ->
            when (response) {
                is Resource1.Success -> {
                    if (response.data?.api == ApiRequestReferralCode.GETALL_USERPROFILE) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                userProfileResultDto.clear()
                                userProfileResultDto.addAll(list)

                                if (AddTicketFragment.isActivityEdit) {

                                    for (i in userProfileResultDto) {
                                        if (i.selectionid == ticketCreationResponse.ticketOwner.toString()) {
                                            ticketCreationResponse.ticketOwnerName = i.selectionvalue
                                            binding.edtTicketOwner.setText(ticketCreationResponse.ticketOwnerName)
                                        }

                                        if (i.selectionid == ticketCreationResponse.assignTo.toString()) {
                                            ticketCreationResponse.assignToName = i.selectionvalue
                                            binding.edtAssignedTo.setText(ticketCreationResponse.assignToName)

                                            ticketLoggingViewModel.callContactsAPI(ticketCreationResponse.assignTo.toString())
                                        }
                                    }
                                }
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLCATEGORY) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                ticketCategoryResultDto.clear()
                                ticketCategoryResultDto.addAll(list)

                                if (AddTicketFragment.isActivityEdit) {
                                    ticketLoggingViewModel.callSubCategoryAPI(ticketCreationResponse.ticketCategory.toString())
                                }
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETSUBALLCATEGORY) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                ticketSubCategoryResultDto.clear()
                                ticketSubCategoryResultDto.addAll(list)
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETDEPARTMENT) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                departmentResultDto.clear()
                                departmentResultDto.addAll(list)
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GETALLCLASSIFICATIONS) {
                        val list = response.data?.list
                        if (list != null) {
                            if (list.isNotEmpty()) {
                                classificationResultDto.clear()
                                classificationResultDto.addAll(list)
                            }
                        }
                        Log.d("TAG", "onViewCreated: Response $list")
                    } else if (response.data?.api == ApiRequestReferralCode.GET_CONTACTS) {
                        val contactData = response.data?.contactData
                        if (contactData != null) {
                            binding.edtContactMail.setText(contactData.emailId)
                            binding.edtMobileNo.setText(contactData.mobileNumber)
                        }
                    } else if (response.data?.api == ApiRequestReferralCode.TICKET_CREATED) {
                        Toast.makeText(activity, "Ticket Created Successfully", Toast.LENGTH_LONG).show()
                        navController!!.popBackStack()
                    } else if (response.data?.api == ApiRequestReferralCode.TICKET_UPDATED) {
                        Toast.makeText(activity, "Ticket Updated Successfully", Toast.LENGTH_LONG).show()
                        navController!!.popBackStack()
                    }
                }
                is Resource1.Error -> {

                    hideOverlay(requireActivity().supportFragmentManager)
                    response.message?.let { message ->
                        Toast.makeText(activity, "An error occured: $message", Toast.LENGTH_LONG).show()
                    }

                }
                is Resource1.Loading -> {
//                    showProgressBar()
                }
            }
        })
    }

    private fun initView() {

        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)

        requireActivity().findViewById<ImageView>(R.id.cancel).setOnClickListener(clickListener)
        requireActivity().findViewById<ImageView>(R.id.confirm).setOnClickListener(clickListener)
        binding.submit.setOnClickListener(clickListener)
        binding.btnback.setOnClickListener(clickListener)

        binding.edtTicketType.setOnTouchListener(touchListener)
        binding.edtTicketOwner.setOnTouchListener(touchListener)
        binding.edtPriority.setOnTouchListener(touchListener)
        binding.edtMode.setOnTouchListener(touchListener)
        binding.edtTicketCreationDate.setOnTouchListener(touchListener)
        binding.edtSlaResolutionDate.setOnTouchListener(touchListener)
        binding.edtAssignedTo.setOnTouchListener(touchListener)
        binding.edtStatus.setOnTouchListener(touchListener)
        binding.edtTicketClosedTime.setOnTouchListener(touchListener)
        binding.edtTicketCategory.setOnTouchListener(touchListener)
        binding.edtSubcategory.setOnTouchListener(touchListener)
        binding.edtSubcategory.setOnTouchListener(touchListener)
        binding.edtClassification.setOnTouchListener(touchListener)

        requireActivity().findViewById<ListView>(R.id.popup_list).onItemClickListener = OnItemClickListener { parent, view, position, id ->
            selectedListItem1 = spinnerList[position]
            if (selectedListItem1 != null) {
                when {
                    isTicketOwner -> {
                        binding.edtTicketOwner.setText(selectedListItem1!!.showText)
                        binding.edtTicketOwner.hint = selectedListItem1!!.passText
                    }
                    isTicketType -> {
                        binding.edtTicketType.setText(selectedListItem1!!.showText)
                        binding.edtTicketType.hint = selectedListItem1!!.passText
                        //setNext()
                    }
                    isPriority -> {
                        binding.edtPriority.setText(selectedListItem1!!.showText)
                        binding.edtPriority.hint = selectedListItem1!!.passText
                        //setNext()
                    }
                    isMode -> {
                        binding.edtMode.setText(selectedListItem1!!.showText)
                        binding.edtMode.hint = selectedListItem1!!.passText
                    }
                    isAssignedTo -> {
                        binding.edtAssignedTo.setText(selectedListItem1!!.showText)
                        binding.edtAssignedTo.hint = selectedListItem1!!.passText

                        ticketLoggingViewModel.callContactsAPI(selectedListItem1!!.passText)
                    }
                    isStatus -> {
                        binding.edtStatus.setText(selectedListItem1!!.showText)
                        binding.edtStatus.hint = selectedListItem1!!.passText

                        if (selectedListItem1!!.showText.equals("OPEN", ignoreCase = true)) {
                            binding.edtTicketClosedTime.isEnabled = false
                            binding.edtTicketClosedTime.setText("")
                            binding.edtTicketClosedTime.hint = getString(R.string.ticket_closed_time)
                        } else {
                            binding.edtTicketClosedTime.isEnabled = true
                            binding.edtTicketClosedTime.setText(longToDateTimeString(ticketCreationResponse.ticketClosedTime))
                        }
                    }
                    isTicketCategory -> {
                        binding.edtTicketCategory.setText(selectedListItem1!!.showText)
                        binding.edtTicketCategory.hint = selectedListItem1!!.passText

                        ticketLoggingViewModel.callSubCategoryAPI(selectedListItem1!!.showText)
                    }
                    isSubCategory -> {
                        binding.edtSubcategory.setText(selectedListItem1!!.showText)
                        binding.edtSubcategory.hint = selectedListItem1!!.passText
                    }
                    isDepartment -> {
                        binding.edtDepartment.setText(selectedListItem1!!.showText)
                        binding.edtSubcategory.hint = selectedListItem1!!.passText
                    }
                    isClassification -> {
                        binding.edtClassification.setText(selectedListItem1!!.showText)
                        binding.edtClassification.hint = selectedListItem1!!.passText
                    }
                    else -> {
                        //Nothing
                    }
                }
            }
            binding.hidePopup!!.startAnimation(bottomDown)
            binding.hidePopup!!.visibility = View.INVISIBLE
        }
    }

    private fun setData() {
        //ticketCreationResponse = sharedPreferenceManager!!.ticketCreationResponse

        binding.edtTicketOwner.setText(ticketCreationResponse.ticketOwnerName)
        binding.edtTicketOwner.hint = ticketCreationResponse.ticketOwner.toString() //id
        binding.edtTicketType.setText(ticketCreationResponse.ticketType)
        binding.edtPriority.setText(ticketCreationResponse.priority)
        binding.edtTicketLoggedBy.setText(ticketCreationResponse.contactName)
        binding.edtMode.setText(ticketCreationResponse.channel)
        binding.edtEmailId.setText(ticketCreationResponse.email)
        binding.edtPhoneNo.setText(ticketCreationResponse.phone)
        binding.edtTicketCreationDate.setText(longToDateTimeString(ticketCreationResponse.dueDate))
        binding.edtSlaResolutionDate.setText(longToDateTimeString(ticketCreationResponse.resolutionDate))
        binding.edtAssignedTo.setText(ticketCreationResponse.assignToName)
        binding.edtAssignedTo.hint = ticketCreationResponse.assignTo.toString() //id
        binding.edtStatus.setText(ticketCreationResponse.ticketStatus)

        if (ticketCreationResponse.ticketStatus.equals("OPEN", ignoreCase = true)) {
            binding.edtTicketClosedTime.isEnabled = false
            binding.edtTicketClosedTime.setText("")
            binding.edtTicketClosedTime.setHint(getString(R.string.ticket_closed_time))
        } else {
            binding.edtTicketClosedTime.isEnabled = true
            binding.edtTicketClosedTime.setText(longToDateTimeString(ticketCreationResponse.ticketClosedTime))
        }

        binding.edtTicketCategory.setText(ticketCreationResponse.ticketCategory)
        binding.edtSubcategory.setText(ticketCreationResponse.ticketSubcategory)
        binding.edtSubcategory.setText(ticketCreationResponse.department)
        binding.edtClassification.setText(ticketCreationResponse.classifications)
        binding.edtProblemIdentified.setText(ticketCreationResponse.problemIdentified)

        //submit.text = "UPDATE"
    }

    private fun checkNextBtnVisibility() {
        binding.edtTicketOwner.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtTicketType.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtPriority.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtTicketLoggedBy.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtMode.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtEmailId.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtPhoneNo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtTicketCreationDate.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtSlaResolutionDate.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtAssignedTo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtContactMail.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtMobileNo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtStatus.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtTicketClosedTime.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtTicketCategory.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtSubcategory.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtSubcategory.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtClassification.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                setNext()
            }
        })
        binding.edtProblemIdentified.addTextChangedListener(object : TextWatcher {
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

    private fun saveUserdata() {
        if (!validatePatientData()) {

            val ticketCreationResponse = sharedPreferenceManager!!.ticketCreationResponse

            val ticketOwner = binding.edtTicketOwner.hint.toString()
            val ticketOwnerName = binding.edtTicketOwner.text.toString()
            val ticketType = binding.edtTicketType.text.toString()
            val priority = binding.edtPriority.text.toString()
            val ticketLoggedBy = binding.edtTicketLoggedBy.text.toString()
            val mode = binding.edtMode.text.toString()
            val emailId = binding.edtEmailId.text.toString()
            val ticketCreationDate = dateTimeToLongString(binding.edtTicketCreationDate.text.toString())
            val phoneNo = binding.edtPhoneNo.text.toString()
            val slaResolutionDate = dateTimeToLongString(binding.edtSlaResolutionDate.text.toString())
            val assignedTo = binding.edtAssignedTo.hint.toString()
            val assignedToName = binding.edtAssignedTo.text.toString()
            val contactEmail = binding.edtContactMail.text.toString()
            val mobile = binding.edtMobileNo.text.toString()
            val status = binding.edtStatus.text.toString()

            var ticketClosedTime = 0L

            if (status.isNotEmpty() && !status.equals("OPEN", ignoreCase = true)) {
                ticketClosedTime = dateTimeToLongString(binding.edtTicketClosedTime.text.toString())
            }

            val ticketCategory = binding.edtTicketCategory.text.toString()
            val subcategory = binding.edtSubcategory.text.toString()
            val department = binding.edtSubcategory.text.toString()
            val classification = binding.edtClassification.text.toString()
            val problemIdentified = binding.edtProblemIdentified.text.toString()

            ticketCreationResponse.ticketOwner = ticketOwner.toInt()
            ticketCreationResponse.ticketType = ticketType
            ticketCreationResponse.priority = priority
            ticketCreationResponse.contactName = ticketLoggedBy
            ticketCreationResponse.channel = mode
            ticketCreationResponse.email = emailId

            if (ticketCreationDate != null) {
                ticketCreationResponse.dueDate = ticketCreationDate
                Log.d("TAG", "dueDate: $ticketCreationDate")
            }
            if (slaResolutionDate != null) {
                ticketCreationResponse.resolutionDate = slaResolutionDate
                Log.d("TAG", "resolutionDate: $slaResolutionDate")
            }

            ticketCreationResponse.phone = phoneNo
            ticketCreationResponse.ticketStatus = status
            ticketCreationResponse.assignTo = assignedTo.toInt()
            ticketCreationResponse.ticketCategory = ticketCategory
            if (ticketClosedTime.toString().isNotEmpty() && !ticketClosedTime.toString().equals("")) {
                ticketCreationResponse.ticketClosedTime = ticketClosedTime
            }
            ticketCreationResponse.ticketSubcategory = subcategory
            ticketCreationResponse.department = department
            ticketCreationResponse.classifications = classification
            ticketCreationResponse.department = department

            //optional
            ticketCreationResponse.ticketOwnerName = ticketOwnerName
            ticketCreationResponse.assignToName = assignedToName
            ticketCreationResponse.contactEmail = contactEmail
            ticketCreationResponse.mobile = mobile
            ticketCreationResponse.resolution = problemIdentified

            val gson1 = Gson()
            val json = gson1.toJson(ticketCreationResponse)
            var jsonObject1: JSONObject? = null
            try {
                jsonObject1 = JSONObject(json)
                sharedPreferenceManager!!.setTicketCreation(jsonObject1)
            } catch (e: JSONException) {
                e.printStackTrace()
            }

            if (AddTicketFragment.isActivityEdit) {
                ticketLoggingViewModel.updateTicketData()
            } else {
                ticketLoggingViewModel.sendTicketData()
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

        binding.edtTicketOwner.error = null
        binding.edtTicketType.error = null
        binding.edtPriority.error = null
        binding.edtTicketLoggedBy.error = null
        binding.edtMode.error = null
        binding.edtTicketCreationDate.error = null
        binding.edtSlaResolutionDate.error = null
        binding.edtStatus.error = null
        binding.edtTicketCategory.error = null
        binding.edtSubcategory.error = null
        binding.edtProblemIdentified.error = null
    
        binding.edtAssignedTo.error =null
    
        val ticketOwner = binding.edtTicketOwner.text.toString()
        val ticketType = binding.edtTicketType.text.toString()
        val priority = binding.edtPriority.text.toString()
        val ticketLoggedBy = binding.edtTicketLoggedBy.text.toString()
        val mode = binding.edtMode.text.toString()
        val ticketCreationDate = binding.edtTicketCreationDate.text.toString()
        val assignedTo =binding.edtAssignedTo.text.toString()
        val slaResolutionDate = binding.edtSlaResolutionDate.text.toString()
        val status = binding.edtStatus.text.toString()
        val ticketCategory = binding.edtTicketCategory.text.toString()
        val subcategory = binding.edtSubcategory.text.toString()
        val problemIdentified = binding.edtProblemIdentified.text.toString()
    
        var cancel = false

        if (TextUtils.isEmpty(ticketOwner)) {
            binding.edtTicketOwner!!.error = getString(R.string.ticket_owner_error)
            focusView = binding.edtTicketOwner
            cancel = true
        } else if (TextUtils.isEmpty(ticketType)) {
            binding.edtTicketType!!.error = getString(R.string.ticket_type_error)
            focusView = binding.edtTicketType
            cancel = true
        } else if (TextUtils.isEmpty(priority)) {
            binding.edtPriority!!.error = getString(R.string.priority_error)
            focusView = binding.edtPriority
            cancel = true
        } else if (TextUtils.isEmpty(ticketLoggedBy)) {
            binding.edtTicketLoggedBy!!.error = getString(R.string.ticket_logby_error)
            focusView = binding.edtTicketLoggedBy
            cancel = true
        } else if (TextUtils.isEmpty(mode)) {
            binding.edtMode!!.error = getString(R.string.mode_error)
            focusView = binding.edtMode
            cancel = true
        } else if (TextUtils.isEmpty(status)) {
            binding.edtStatus!!.error = getString(R.string.status_error)
            focusView = binding.edtStatus
            cancel = true
        } else if (TextUtils.isEmpty(ticketCreationDate)) {
            binding.edtTicketCreationDate!!.error = getString(R.string.ticket_date_error)
            focusView = binding.edtTicketCreationDate
            cancel = true
        }
        else if (TextUtils.isEmpty(assignedTo)) {
            binding.edtAssignedTo!!.error = getString(R.string.assignTo_error)
            focusView = binding.edtAssignedTo
            cancel = true
        }
        else if (TextUtils.isEmpty(ticketCategory)) {
            binding.edtTicketCategory!!.error = getString(R.string.ticket_category_error)
            focusView = binding.edtStatus
            cancel = true
        }
        else if (TextUtils.isEmpty(subcategory)) {
            binding.edtSubcategory!!.error = getString(R.string.ticket_subCategory_error)
            focusView = binding.edtStatus
            cancel = true
        }
        else if (TextUtils.isEmpty(problemIdentified)) {
            binding.edtProblemIdentified!!.error = getString(R.string.problem_identified_error)
            focusView = binding.edtStatus
            cancel = true
        }
    
        return cancel
    }


    override fun onFocusChange(v: View, hasFocus: Boolean) {
        when (v) {

            binding.edtTicketOwner -> hideSoftKeyboard(activity)
            binding.edtTicketType -> hideSoftKeyboard(activity)
            binding.edtPriority -> hideSoftKeyboard(activity)
            binding.edtMode -> hideSoftKeyboard(activity)
            binding.edtTicketCreationDate -> hideSoftKeyboard(activity)
            binding.edtSlaResolutionDate -> hideSoftKeyboard(activity)
            binding.edtStatus -> hideSoftKeyboard(activity)
            binding.edtTicketClosedTime -> hideSoftKeyboard(activity)
            binding.edtTicketCategory -> hideSoftKeyboard(activity)
            binding.edtSubcategory -> hideSoftKeyboard(activity)
            binding.edtSubcategory -> hideSoftKeyboard(activity)
            binding.edtClassification -> hideSoftKeyboard(activity)
        }
    }

    private val clickListener = View.OnClickListener { id ->
        when (id) {
            binding.submit -> {
                if (sharedPreferenceManager!!.ticketCreationResponse != null) {
                    if (!validatePatientData()) {
                        if (Constant.isTicketCreationInfoFilled) {
                            saveUserdata()
                        } else {
                            Snackbar.make(id, "Kindly Fill the Relevant Information!", Snackbar.LENGTH_LONG).show()
                            AddTicketFragment.viewPager!!.setCurrentItem(AddTicketFragment.viewPager!!.currentItem - 1, true)
                        }
                    } else {
                        focusView!!.requestFocus()
                    }
                }
            }
            binding.btnback -> {
                Log.d("TAG", "btnback: ")
                AddTicketFragment.viewPager!!.setCurrentItem(AddTicketFragment.viewPager!!.getCurrentItem() - 1, true)
            }
            requireActivity().findViewById<ImageView>(R.id.cancel) -> {
                //setEnabled();
                // selectedListItem = "";
                selectedListItem1 = null
                binding.hidePopup!!.startAnimation(bottomDown)
                binding.hidePopup!!.visibility = View.INVISIBLE
            }
            requireActivity().findViewById<ImageView>(R.id.confirm) -> {
                // setEnabled();
                if (selectedListItem1 != null) {

                    when {
                        isTicketOwner -> {
                            binding.edtTicketOwner.setText(selectedListItem1!!.showText)
                            binding.edtTicketOwner.hint = selectedListItem1!!.passText
                        }
                        isTicketType -> {
                            binding.edtTicketType.setText(selectedListItem1!!.showText)
                            binding.edtTicketType.hint = selectedListItem1!!.passText
                            //setNext()
                        }
                        isPriority -> {
                            binding.edtPriority.setText(selectedListItem1!!.showText)
                            binding.edtPriority.hint = selectedListItem1!!.passText
                            //setNext()
                        }
                        isMode -> {
                            binding.edtMode.setText(selectedListItem1!!.showText)
                            binding.edtMode.hint = selectedListItem1!!.passText
                        }
                        isAssignedTo -> {
                            binding.edtAssignedTo.setText(selectedListItem1!!.showText)
                            binding.edtAssignedTo.hint = selectedListItem1!!.passText
                        }
                        isStatus -> {
                            binding.edtStatus.setText(selectedListItem1!!.showText)
                            binding.edtStatus.hint = selectedListItem1!!.passText
                        }
                        isTicketCategory -> {
                            binding.edtTicketCategory.setText(selectedListItem1!!.showText)
                            binding.edtTicketCategory.hint = selectedListItem1!!.passText
                        }
                        isSubCategory -> {
                            binding.edtSubcategory.setText(selectedListItem1!!.showText)
                            binding.edtSubcategory.hint = selectedListItem1!!.passText
                        }
                        isDepartment -> {
                            binding.edtSubcategory.setText(selectedListItem1!!.showText)
                            binding.edtSubcategory.hint = selectedListItem1!!.passText
                        }
                        isClassification -> {
                            binding.edtClassification.setText(selectedListItem1!!.showText)
                            binding.edtClassification.hint = selectedListItem1!!.passText
                        }
                        else -> {
                            //Nothing
                        }
                    }
                }
                binding.hidePopup!!.startAnimation(bottomDown)
                binding.hidePopup!!.visibility = View.INVISIBLE
            }
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    val touchListener = OnTouchListener { v, event ->
        when (v) {
            binding.edtTicketOwner -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    try {
                        hideSoftKeyboard(activity)
                        if (userProfileResultDto.size > 0) {
                            isTicketOwner = true
                            isTicketType = false
                            isPriority = false
                            isMode = false
                            isAssignedTo = false
                            isStatus = false
                            isTicketCategory = false
                            isSubCategory = false
                            isDepartment = false
                            isClassification = false

                            spinnerList = ArrayList()
                            requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Ticket Owner"

                            var i = 0
                            while (i < userProfileResultDto.size) {
                                val dto = spinnerDto()
                                dto.showText = userProfileResultDto[i].selectionvalue
                                dto.passText = userProfileResultDto[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                            requireActivity().findViewById<ImageView>(R.id.cancel).setImageResource(R.drawable.picker_close_icon)
                            setPopupListAdapterProject(spinnerList)
                            /**/
                        } else {
                            Toast.makeText(mContext, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                            ticketLoggingViewModel.callTicketLoggingAPIs()
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtTicketType -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    try {
                        hideSoftKeyboard(activity)

                        isTicketOwner = false
                        isTicketType = true
                        isPriority = false
                        isMode = false
                        isAssignedTo = false
                        isStatus = false
                        isTicketCategory = false
                        isSubCategory = false
                        isDepartment = false
                        isClassification = false

                        spinnerList = ArrayList()
                        requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Ticket Type"

                        try {

                            val dto1 = spinnerDto()
                            dto1.showText = "Incident/Breakdown"
                            dto1.passText = "Incident/Breakdown"
                            spinnerList.add(dto1)
                            val dto2 = spinnerDto()
                            dto2.showText = "Service"
                            dto2.passText = "Service"
                            spinnerList.add(dto2)
                            val dto3 = spinnerDto()
                            dto3.showText = "Preventive Maintenance"
                            dto3.passText = "Preventive Maintenance"
                            spinnerList.add(dto3)
                            requireActivity().findViewById<ImageView>(R.id.cancel).setImageResource(R.drawable.picker_close_icon)
                            setPopupListAdapterProject(spinnerList)

                        } catch (e: Exception) {
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtPriority -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    try {
                        hideSoftKeyboard(activity)

                        isTicketOwner = false
                        isTicketType = false
                        isPriority = true
                        isMode = false
                        isAssignedTo = false
                        isStatus = false
                        isTicketCategory = false
                        isSubCategory = false
                        isDepartment = false
                        isClassification = false

                        spinnerList = ArrayList()
                        requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Priority"

                        try {

                            val dto1 = spinnerDto()
                            dto1.showText = "High"
                            dto1.passText = "High"
                            spinnerList.add(dto1)
                            val dto2 = spinnerDto()
                            dto2.showText = "Medium"
                            dto2.passText = "Medium"
                            spinnerList.add(dto2)
                            val dto3 = spinnerDto()
                            dto3.showText = "Low"
                            dto3.passText = "Low"
                            spinnerList.add(dto3)
                            requireActivity().findViewById<ImageView>(R.id.cancel).setImageResource(R.drawable.picker_close_icon)
                            setPopupListAdapterProject(spinnerList)

                        } catch (e: Exception) {
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtMode -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    try {
                        hideSoftKeyboard(activity)
                        isTicketOwner = false
                        isTicketType = false
                        isPriority = false
                        isMode = true
                        isAssignedTo = false
                        isStatus = false
                        isTicketCategory = false
                        isSubCategory = false
                        isDepartment = false
                        isClassification = false

                        spinnerList = ArrayList()
                        requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Mode"

                        try {

                            val dto1 = spinnerDto()
                            dto1.showText = "Email"
                            dto1.passText = "Email"
                            spinnerList.add(dto1)
                            val dto2 = spinnerDto()
                            dto2.showText = "Phone"
                            dto2.passText = "Phone"
                            spinnerList.add(dto2)
                            val dto3 = spinnerDto()
                            dto3.showText = "Facebook"
                            dto3.passText = "Facebook"
                            spinnerList.add(dto3)
                            val dto4 = spinnerDto()
                            dto4.showText = "Twitter"
                            dto4.passText = "Twitter"
                            spinnerList.add(dto4)
                            val dto5 = spinnerDto()
                            dto5.showText = "Chat"
                            dto5.passText = "Chat"
                            spinnerList.add(dto5)
                            val dto6 = spinnerDto()
                            dto6.showText = "Forums"
                            dto6.passText = "Forums"
                            spinnerList.add(dto6)
                            val dto7 = spinnerDto()
                            dto7.showText = "Feedback Widgets"
                            dto7.passText = "Feedback Widgets"
                            spinnerList.add(dto7)
                            requireActivity().findViewById<ImageView>(R.id.cancel).setImageResource(R.drawable.picker_close_icon)
                            setPopupListAdapterProject(spinnerList)

                        } catch (e: Exception) {
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtTicketCreationDate -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    try {
                        hideSoftKeyboard(activity)

                        showDateTimePicker()

//                        val mYear: Int
//                        val mMonth: Int
//                        val mDay: Int
//
//                        // Get Current Date
//                        val c = Calendar.getInstance()
//                        mYear = c[Calendar.YEAR]
//                        mMonth = c[Calendar.MONTH]
//                        mDay = c[Calendar.DAY_OF_MONTH]
//
//
//                        val datePickerDialog1 = DatePickerDialog(context!!, R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
//                            creationDate = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year /*format2LenStr(dayOfMonth)*/
//
//                            val c = Calendar.getInstance()
//                            hour = c[Calendar.HOUR]
//                            minute = c[Calendar.MINUTE]
//                            val timePickerDialog = TimePickerDialog(context, requireActivity(), hour, minute, DateFormat.is24HourFormat(this))
//                            timePickerDialog.show()
//
//                            binding.edtTicketCreationDate.setText(creationDate)
//                            binding.edtSlaResolutionDate.setText(creationDate)
//                        }, mYear, mMonth, mDay)
//                        datePickerDialog1.show()

                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtTicketClosedTime -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    try {
                        hideSoftKeyboard(activity)

                        val mYear: Int
                        val mMonth: Int
                        val mDay: Int

                        // Get Current Date
                        val c = Calendar.getInstance()
                        mYear = c[Calendar.YEAR]
                        mMonth = c[Calendar.MONTH]
                        mDay = c[Calendar.DAY_OF_MONTH]

                        val datePickerDialog1 = DatePickerDialog(requireContext(), R.style.DatePickerTheme, { datePicker, year, monthOfYear, dayOfMonth ->
                            val closeDate = dayOfMonth.toString() + "/" + (monthOfYear + 1) + "/" + year /*format2LenStr(dayOfMonth)*/
                            binding.edtTicketClosedTime.setText(closeDate)
                        }, mYear, mMonth, mDay)
                        datePickerDialog1.getDatePicker().setMaxDate(System.currentTimeMillis());
                        datePickerDialog1.show()
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtAssignedTo -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    try {
                        hideSoftKeyboard(activity)
                        if (userProfileResultDto.size > 0) {
                            isTicketOwner = false
                            isTicketType = false
                            isPriority = false
                            isMode = false
                            isAssignedTo = true
                            isStatus = false
                            isTicketCategory = false
                            isSubCategory = false
                            isDepartment = false
                            isClassification = false

                            spinnerList = ArrayList()
                            requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Assigned To"

                            var i = 0
                            while (i < userProfileResultDto.size) {
                                val dto = spinnerDto()
                                dto.showText = userProfileResultDto[i].selectionvalue
                                dto.passText = userProfileResultDto[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                         requireActivity().findViewById<ImageView>(R.id.cancel).setImageResource(R.drawable.picker_close_icon)
                            setPopupListAdapterProject(spinnerList)
                            /**/
                        } else {
                            Toast.makeText(mContext, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                            ticketLoggingViewModel.callTicketLoggingAPIs()
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtStatus -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    try {
                        hideSoftKeyboard(activity)

                        isTicketOwner = false
                        isTicketType = false
                        isPriority = false
                        isMode = false
                        isAssignedTo = false
                        isStatus = true
                        isTicketCategory = false
                        isSubCategory = false
                        isDepartment = false
                        isClassification = false

                        spinnerList = ArrayList()
                        requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Status"

                        try {

                            val dto1 = spinnerDto()
                            dto1.showText = "OPEN"
                            dto1.passText = "OPEN"
                            spinnerList.add(dto1)
                            val dto2 = spinnerDto()
                            dto2.showText = "CLOSE"
                            dto2.passText = "CLOSE"
                            spinnerList.add(dto2)
                            requireActivity().findViewById<ImageView>(R.id.cancel).setImageResource(R.drawable.picker_close_icon)
                            setPopupListAdapterProject(spinnerList)

                        } catch (e: Exception) {
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtTicketCategory -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    try {
                        hideSoftKeyboard(activity)

                        if (ticketCategoryResultDto.size > 0) {
                            isTicketOwner = false
                            isTicketType = false
                            isPriority = false
                            isMode = false
                            isAssignedTo = false
                            isStatus = false
                            isTicketCategory = true
                            isSubCategory = false
                            isDepartment = false
                            isClassification = false

                            spinnerList = ArrayList()
                            requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Ticket Category"

                            var i = 0
                            while (i < ticketCategoryResultDto.size) {
                                val dto = spinnerDto()
                                dto.showText = ticketCategoryResultDto[i].selectionvalue
                                dto.passText = ticketCategoryResultDto[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                            requireActivity().findViewById<ImageView>(R.id.cancel).setImageResource(R.drawable.picker_close_icon)
                            setPopupListAdapterProject(spinnerList)
                            /**/
                        } else {
                            Toast.makeText(mContext, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALL_STATE, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                            ticketLoggingViewModel.callTicketLoggingAPIs()
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtSubcategory -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    try {
                        hideSoftKeyboard(activity)

                        if (ticketSubCategoryResultDto.size > 0) {
                            isTicketOwner = false
                            isTicketType = false
                            isPriority = false
                            isMode = false
                            isAssignedTo = false
                            isStatus = false
                            isTicketCategory = false
                            isSubCategory = true
                            isDepartment = false
                            isClassification = false

                            spinnerList = ArrayList()
                            requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Ticket SubCategory"

                            var i = 0
                            while (i < ticketSubCategoryResultDto.size) {
                                val dto = spinnerDto()
                                dto.showText = ticketSubCategoryResultDto[i].selectionvalue
                                dto.passText = ticketSubCategoryResultDto[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                            requireActivity().findViewById<ImageView>(R.id.cancel).setImageResource(R.drawable.picker_close_icon)
                            setPopupListAdapterProject(spinnerList)
                            /**/
                        } else {
                            Toast.makeText(mContext, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALL_STATE, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                            ticketLoggingViewModel.callTicketLoggingAPIs()
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtSubcategory -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    try {
                        hideSoftKeyboard(activity)

                        if (departmentResultDto.size > 0) {
                            isTicketOwner = false
                            isTicketType = false
                            isPriority = false
                            isMode = false
                            isAssignedTo = false
                            isStatus = false
                            isTicketCategory = false
                            isSubCategory = false
                            isDepartment = true
                            isClassification = false

                            spinnerList = ArrayList()
                            requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Department"

                            var i = 0
                            while (i < departmentResultDto.size) {
                                val dto = spinnerDto()
                                dto.showText = departmentResultDto[i].selectionvalue
                                dto.passText = departmentResultDto[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                            requireActivity().findViewById<ImageView>(R.id.cancel).setImageResource(R.drawable.picker_close_icon)
                            setPopupListAdapterProject(spinnerList)
                            /**/
                        } else {
                            Toast.makeText(mContext, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                            //RestApiJsonArrayCall.instance.postServerJsonResponse(Request.Method.GET, activity, ApiRequestReferralCode.GETALL_STATE, "", null /*jsonObject*/, onFragmentCommunicator, fragmentManager)
                            ticketLoggingViewModel.callTicketLoggingAPIs()
                        }
                    } catch (e: Exception) {
                    }
                }
                true
            }
            binding.edtClassification -> {
                if (MotionEvent.ACTION_UP == event.action) {
                    hideSoftKeyboard(activity)
                    try {

                        if (classificationResultDto.size > 0) {

                            isTicketOwner = false
                            isTicketType = false
                            isPriority = false
                            isMode = false
                            isAssignedTo = false
                            isStatus = false
                            isTicketCategory = false
                            isSubCategory = false
                            isDepartment = false
                            isClassification = true

                            spinnerList = ArrayList()
                            requireActivity().findViewById<TextView>(R.id.popup_header)!!.text = "Select Classification"
                            spinnerList = ArrayList()

                            var i = 0
                            while (i < classificationResultDto.size) {
                                val dto = spinnerDto()
                                dto.showText = classificationResultDto[i].selectionvalue
                                dto.passText = classificationResultDto[i].selectionid
                                spinnerList.add(dto)
                                i++
                            }
                            requireActivity().findViewById<ImageView>(R.id.cancel).setImageResource(R.drawable.picker_done_icon)
                            setPopupListWithChkAdapter(spinnerList)
                        } else {
                            Toast.makeText(mContext, getString(R.string.get_data_msg), Toast.LENGTH_SHORT).show()
                            ticketLoggingViewModel.callClassificationAPI()
                        }

                    } catch (e: Exception) {
                    }
                }
                true
            }
            else -> true
        }
    }

    private fun showDateTimePicker() {
        val currentDate = Calendar.getInstance()
        var date = Calendar.getInstance()
        val datePickerDialog1 =  DatePickerDialog(requireContext(), { view, year, monthOfYear, dayOfMonth ->
            date.set(year, monthOfYear, dayOfMonth)
            TimePickerDialog(context, { view, hourOfDay, minute ->
                date.set(Calendar.HOUR_OF_DAY, hourOfDay)
                date.set(Calendar.MINUTE, minute)

                creationDate = SimpleDateFormat("dd/MM/yyyy hh:mm:ss a").format(date.time)
                binding.edtTicketCreationDate.setText(creationDate)

                //date = Calendar.getInstance()
                date.add(Calendar.HOUR, 4)

                creationDate = SimpleDateFormat("dd/MM/yyyy hh:mm:ss a").format(date.time)
                binding.edtSlaResolutionDate.setText(creationDate)
                binding.edtSlaResolutionDate.isEnabled = false

                Log.v("TAG", "The choosen one " + date.getTime())
            }, currentDate[Calendar.HOUR_OF_DAY], currentDate[Calendar.MINUTE], false).show()
        }, currentDate[Calendar.YEAR], currentDate[Calendar.MONTH], currentDate[Calendar.DATE])
        datePickerDialog1.getDatePicker().setMaxDate(System.currentTimeMillis());
        datePickerDialog1.show()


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

    private fun setPopupListAdapterProject(popupLstItems: ArrayList<spinnerDto>) {
        selectedListItem1 = null
        val spinnerAdapter = SpinnerAdapter1(activity, R.layout.textcenter, popupLstItems)
        requireActivity().findViewById<ListView>(R.id.popup_list).adapter = spinnerAdapter
        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        binding.hidePopup!!.startAnimation(bottomUp)
        binding.hidePopup!!.visibility = View.VISIBLE
    }

    private fun setPopupListWithChkAdapter(popupLstItems: ArrayList<spinnerDto>) {

        ad_classic1 = SpinnerChkAdapter1(activity, R.layout.chk_text, popupLstItems, orgCheckboxState, orgSelectedItems, orgSelectedItemIDS, this)
        requireActivity().findViewById<ListView>(R.id.popup_list)!!.adapter = ad_classic1

        val bottomUp = AnimationUtils.loadAnimation(activity, R.anim.bottom_up)
        binding.hidePopup!!.startAnimation(bottomUp)
        binding.hidePopup!!.visibility = View.VISIBLE
    }

    override fun itemClicked(orgCheckboxState: HashMap<String, String>, orgSelectedItems: ArrayList<String>, orgSelectedItemIDS: ArrayList<String>) {
        if (isClassification) {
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

            binding.edtClassification.setText("")
            binding.edtClassification!!.setText(mulClassification)
        }
    }

    var rotatedBitmap: Bitmap? = null

    interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        fun onFragmentInteraction(uri: Uri?)
    }

    fun open(msg: String?) {
        dialogcomon(activity, "Alert", msg, true, "OK", object : AlertEventInterface {
            override fun yesListner() {
                if (iscallFromLogin != null) {
                    if (iscallFromLogin.equals("YES", ignoreCase = true)) {
                        requireActivity().finish()
                    } else {
                    }
                } else {
                    mContext!!.onBackPressed1()
                }
            }

            override fun nesListner() {}
        })
    }

    companion object {
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"
        private var imageStoragePath: String? = null
        fun newInstance(param1: String?, param2: String?): TicketLoggingDetailsFragment {
            val fragment = TicketLoggingDetailsFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}