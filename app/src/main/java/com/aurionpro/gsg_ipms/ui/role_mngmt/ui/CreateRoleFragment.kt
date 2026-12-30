package com.aurionpro.gsg_ipms.ui.role_mngmt.ui

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.text.TextUtils
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.ExpandableListView
import android.widget.ExpandableListView.OnGroupExpandListener
import android.widget.TextView
import androidx.core.util.Pair
import androidx.lifecycle.ViewModelProvider
import com.android.volley.Request
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.ExpandableAssignMenuAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentCreateRoleBinding
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.interfaces.RoleMenuCheckListener
import com.aurionpro.gsg_ipms.model.assginmenu.AssignMenuRightDto
import com.aurionpro.gsg_ipms.model.emp_user_request.MenuRight
import com.aurionpro.gsg_ipms.model.menu.Childmenu
import com.aurionpro.gsg_ipms.network.ApiHandler
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.RestApiJsonCall
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.CreateRoleRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.CreateRoleProviderFactory
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.CreateRoleViewModel
import com.aurionpro.gsg_ipms.ui.prs_master.data.request.PRSRequest
import com.aurionpro.gsg_ipms.ui.prs_master.repository.AddPRSMasterRepository
import com.aurionpro.gsg_ipms.ui.prs_master.viewmodel.PRSMasterViewModel
import com.aurionpro.gsg_ipms.ui.prs_master.viewmodel.ViewModelProviderFactory
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.dialogcomon
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.gson.Gson
import com.google.gson.JsonIOException
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

class CreateRoleFragment : BaseFragment(), View.OnClickListener, RoleMenuCheckListener {
    // TODO: Rename and change types of parameters
    private var mParam1: String? = null
    private var mParam2: String? = null
    private var role_name: String? = null
    private var context: MainActivity? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var expandableListView: ExpandableListView? = null
    private var expandableListAdapter: ExpandableAssignMenuAdapter? = null
    private val headerList: MutableList<MenuRight> = ArrayList()
    private val childList = HashMap<MenuRight, List<MenuRight>>()
    var bottomDown: Animation? = null
    private val mListener: OnFragmentInteractionListener? = null
    private var btnaddrole: Button? = null
    var edt_role_name: TextView? = null
    private var focusView: View? = null
    private lateinit var createRoleViewModel: CreateRoleViewModel
	private lateinit var binding: FragmentCreateRoleBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCreateRoleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        context = activity as? MainActivity
        hideKeyboard()
        sharedPreferenceManager = SharedPreferenceManager.instance
        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        initView(view)
    }


    @SuppressLint("WrongConstant")
    private fun initView(view: View?) {
        //progress = (ProgressBar) view.findViewById(R.id.progress);
        expandableListView = view?.findViewById<View>(R.id.expandableListView) as ExpandableListView
        expandableListView!!.setOnGroupExpandListener(object : OnGroupExpandListener {
            var previousGroup = -1
            override fun onGroupExpand(groupPosition: Int) {
                if (groupPosition != previousGroup) expandableListView!!.collapseGroup(previousGroup)
                previousGroup = groupPosition
            }
        })
        btnaddrole = view?.findViewById<View>(R.id.btnaddrole) as Button
        edt_role_name = view?.findViewById<View>(R.id.edt_role_name) as EditText
        btnaddrole!!.setOnClickListener(this)
    
        val createRoleRepository = CreateRoleRepository(requireActivity())
        val viewmodelproviderfactory = CreateRoleProviderFactory(requireActivity(),createRoleRepository)
        createRoleViewModel = ViewModelProvider(this,viewmodelproviderfactory).get(CreateRoleViewModel::class.java)
    
        
        if (Constant.isRoleEdit) {
            context?.supportActionBar!!.title = "UPDATE ROLE"
            val jsonObject1 = JSONObject()
            try {
                jsonObject1.put("body", role_name + "")
                createRoleViewModel.callgetRoleRight_by_ID(role_name!!)
            //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GET_ROLE_RIGHT_BYID, jsonObject1, onFragmentCommunicator, fragmentManager)
            } catch (e: Exception) {
                e.printStackTrace()
            }

            // setdataToFieldinEditMode();
        } else if (Constant.isRoleView) {
            context?.supportActionBar!!.title = "VIEW ROLE"
            val jsonObject1 = JSONObject()
            try {
                jsonObject1.put("body", role_name + "")
                createRoleViewModel.callgetRoleRight_by_ID(role_name!!)
               // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GET_ROLE_RIGHT_BYID, jsonObject1, onFragmentCommunicator, fragmentManager)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        } else {
            context?.supportActionBar!!.title = "ADD ROLE"
            sharedPreferenceManager!!.setRoleDetails(null)
            requiredApiResponse
        }
        initLayout()
        
        createRoleViewModel.common.observe(viewLifecycleOwner, androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                
                    if (response.data?.api == ApiRequestReferralCode.GET_ROLE_RIGHT_BYID) {
                       var assignMenuRightDto =response.data?.assignMenuRightDto
                        if(assignMenuRightDto !=null){
                           try {
                              // val gson1 = Gson()
                               menuDtos = assignMenuRightDto//gson1.fromJson(jobject.toString(), AssignMenuRightDto::class.java)
                               if (menuDtos!!.menuRights.size > 0) {
                                   var i = 0
                                   for (menu in menuDtos!!.menuRights) {
                                       headerList.add(menu)
                                       i = i + 1
                                       val menuname = menu.menuName
                                       // parent view checked
                                       if (menu.enableView != null && menu.enableView) {
                                           parent_mChecked_view_Items[menuname] = i // parent view checked
                                           child_SelectedItemsMap[menuname] = menu //add selected item in hashmap
                                       }
                                       // parent ADD checked
                                       if (menu.enableAdd != null && menu.enableAdd) {
                                           parent_mChecked_add_Items[menuname] = i //
                                           child_SelectedItemsMap[menuname] = menu //add selected item in hashmap
                                       }
                                       // parent ADD checked
                                       if (menu.enableEdit != null && menu.enableEdit) {
                                           parent_mChecked_edit_Items[menuname] = i //
                                           child_SelectedItemsMap[menuname] = menu //add selected item in hashmap
                                       }
                                       // parent ADD checked
                                       if (menu.enableDelete != null && menu.enableDelete) {
                                           parent_mChecked_delete_Items[menuname] = i //
                                           child_SelectedItemsMap[menuname] = menu //add selected item in hashmap
                                       }
                                       val childSize = menu.childMenuRights?.size
                                       if (childSize != null) {
                                           if (childSize > 0) {
                                               var j = 0
                                               while (j < childSize) {
                                                   val chk__tag = Pair(menu.childMenuRights!!.get(j).menuName, java.lang.Long.valueOf(j.toLong()))
                            
                                                   // child view checked
                                                   if (menu.childMenuRights!![j].enableView != null && menu.childMenuRights!![j].enableView) {
                                                       //  child_mChecked_view_Items.plus(chk__tag)
                                                       child_mChecked_view_Items.add(chk__tag)
                                                       child_SelectedItemsMap[menu.childMenuRights!![j].menuName] = menu.childMenuRights!![j]
                                                   }
                                                   // child add checked
                                                   if (menu.childMenuRights!![j].enableAdd != null && menu.childMenuRights!![j].enableAdd) {
                                                       child_mChecked_add_Items.add(chk__tag)
                                                       child_SelectedItemsMap[menu.childMenuRights!![j].menuName] = menu.childMenuRights!![j]
                                                   }
                                                   // child edit checked
                                                   if (menu.childMenuRights!![j].enableEdit != null && menu.childMenuRights!![j].enableEdit) {
                                                       child_mChecked_edit_Items.add(chk__tag)
                                                       child_SelectedItemsMap[menu.childMenuRights!![j].menuName] = menu.childMenuRights!![j]
                                                   }
                                                   // child delete checked
                                                   if (menu.childMenuRights!![j].enableDelete != null && menu.childMenuRights!![j].enableDelete) {
                                                       child_mChecked_delete_Items.add(chk__tag)
                                                       child_SelectedItemsMap[menu.childMenuRights!![j].menuName] = menu.childMenuRights!![j]
                                                   }
                                                   childList[menu] = menu.childMenuRights!!
                                                   j++
                                               }
                                           }
                                       }
                                   }
                                   val parentlListhold: List<MenuRight> = headerList
                                   if (Constant.isRoleEdit) {
                                       if (menuDtos != null) {
                                           edt_role_name!!.text = menuDtos!!.rolename.toString()
                                       }
                                       populateExpandableList1(parentlListhold)
                                       ///////
                                       val roleDto = sharedPreferenceManager!!.roledata
                                       // AssignMenuRightRequstDto  roleDto = new AssignMenuRightRequstDto();
                                       val menuRightsArr: MutableList<MenuRight> = ArrayList()
                                       val entrySet: Set<Map.Entry<String, MenuRight>> = child_SelectedItemsMap.entries
                                       val listOfEntry = ArrayList(entrySet)
                
                                       // System.out.println("ArrayList of Key-Values :");
                                       for ((key, value) in listOfEntry) {
                                           val menuRight = value
                                           if (menuRight.childMenuRights != null && menuRight.childMenuRights!!.size > 0) {
                                               //  menuRight.setChildMenuRights(new ArrayList<MenuRight>());
                                           }
                    
                                           ///
                                           if (!menuRight.enableView && !menuRight.enableAdd && !menuRight.enableEdit && !menuRight.enableDelete) {
                                           } else {
                                               ///
                                               menuRightsArr.add(menuRight)
                                           }
                                           println("$key : $value")
                                       }
                                       roleDto.menuRights = menuRightsArr
                                       /////
                                       val gson2 = Gson()
                                       val json = gson2.toJson(roleDto)
                                       // final JSONObject jsonObject1 = null;
                                       try {
                                           val jsonObject1 = JSONObject(json)
                                           sharedPreferenceManager!!.setRoleDetails(jsonObject1)
                                       } catch (e: JSONException) {
                                           e.printStackTrace()
                                       }
                                       btnaddrole!!.text = "UPDATE"
                
                                       ////////
                                   } else if (Constant.isRoleView) {
                                       if (menuDtos != null) {
                                           edt_role_name!!.text = menuDtos!!.rolename.toString()
                                       }
                                       btnaddrole!!.visibility = View.GONE
                                       populateExpandableList1(parentlListhold)
                                   }
                               }
                           } catch (e: Exception) {
                           }
                       }
                    }
                   else if (response.data?.api == ApiRequestReferralCode.GETALLMENU) {
                        var assignMenuRightDto =response.data?.assignMenuRightDto
                        if(assignMenuRightDto !=null){
                            try{
                                //val gson = Gson()
                                menuDtos = assignMenuRightDto//gson.fromJson(jobject.toString(), AssignMenuRightDto::class.java)
                                if (menuDtos!!.menuRights.size > 0) {
                                    for (menu in menuDtos!!.menuRights) {
                                        headerList.add(menu)
                                        val childModelsList: List<Childmenu>? = null
                                        val childSize = menu.childMenuRights?.size
                                        if (childSize != null) {
                                            if (childSize > 0) {
                                                var i1 = 0
                                                while (i1 < childSize) {
                        
                                                    // MenuModel childModel = new MenuModel(chiled.get(i1).getDisplayname(), false, false, "https://www.journaldev.com/7153/core-java-tutorial");
                                                    childList[menu] = menu.childMenuRights!!
                                                    i1++
                                                }
                                            }
                                        }
                                    }
                                    populateExpandableList()
                                }
                            }
                            catch (e:Exception){
                            
                            }
                        }
                    }
                    else if (response.data?.api == ApiRequestReferralCode.ROLE_ADD_EDIT) {
                        var assignMenuRightDto =response.data?.assignMenuRightDto
                        if(assignMenuRightDto !=null){
                            try {
                                if (assignMenuRightDto.rolename !=null) {
                                    sharedPreferenceManager!!.setRoleDetails(null)
                                    edt_role_name!!.text = ""
                                    if (Constant.isRoleEdit) {
                                        open("Role Updated Successfully!")
                                    } else {
                                        open("Role Save Successfully!")
                                    }
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    }
                }
                is Resource1.Error -> {
                    Utility.hideOverlay(requireActivity().supportFragmentManager)
                    ErrorResponseCommonFile(requireActivity(),response.errorData,response.message,requireActivity().supportFragmentManager)
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(requireActivity().supportFragmentManager)
                }
            }
        })
    }

    private fun validatePatientData(): Boolean {
        edt_role_name!!.error = null
        val role_name = edt_role_name!!.text.toString()
        var cancel = false
        // Check for a valid password, if the user entered one.
        if (TextUtils.isEmpty(role_name)) {
            edt_role_name!!.error = getString(R.string.error_role)
            focusView = edt_role_name
            cancel = true
        }
        return cancel
    }

    private fun saveUserdata(jsonObject1: JSONObject) {

        //  if (!validatePatientData()) {
        if (!validatePatientData()) {
            if (Constant.isRoleEdit) {
              
	             val gson = Gson()
	            val assignMenuRightDto = gson.fromJson(jsonObject1.toString(), AssignMenuRightDto::class.java)
                createRoleViewModel.callupdateRole(assignMenuRightDto)
               // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.PUT, activity, ApiRequestReferralCode.ROLE_ADD_EDIT, jsonObject1, onFragmentCommunicator, fragmentManager)
            } else {
                val gson = Gson()
                val assignMenuRightDto = gson.fromJson(jsonObject1.toString(), AssignMenuRightDto::class.java)
                createRoleViewModel.callsaveRole(assignMenuRightDto)
               // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, activity, ApiRequestReferralCode.ROLE_ADD_EDIT, jsonObject1, onFragmentCommunicator, fragmentManager)
            }
        } else {
            focusView!!.requestFocus()
        }
    }

    private val requiredApiResponse: Unit
        private get() {
            createRoleViewModel.callmenuhierarchy()
           // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETALLMENU, JSONObject(), onFragmentCommunicator, fragmentManager)
        }

    override fun onClick(view: View) {
        when (view.id) {
            R.id.btnaddrole -> try {
                val roleDto = sharedPreferenceManager!!.roledata
                roleDto.rolename = edt_role_name!!.text.toString()
                val gson1 = Gson()
                val menuRights = roleDto.menuRights
                if (menuRights.size > 0) {
                    var i = 0
                    while (i < menuRights.size) {
                        menuRights[i].childMenuRights = null
                        menuRights[i].displayname = null
                        i++
                    }
                }
                roleDto.menuRights = menuRights
                val json = gson1.toJson(roleDto)
                // final JSONObject jsonObject1 = null;
                if (!validatePatientData()) {
                    if (roleDto.menuRights.size > 0) {
                        val jsonObject1 = JSONObject(json)
                        sharedPreferenceManager!!.setRoleDetails(jsonObject1)
                        saveUserdata(jsonObject1)
                    } else {
                        showToastOverlay(childFragmentManager, "Select menu rights!", R.mipmap.error_icon)
                    }
                } else {
                    focusView!!.requestFocus()
                }
            } catch (e: IndexOutOfBoundsException) {
                e.printStackTrace()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    var menuDtos: AssignMenuRightDto? = null
    
    // List<MenuRight> parentlListhold = new ArrayList<>();
    var onFragmentCommunicator: OnFragmentCommunicator = object : OnFragmentCommunicator {
        override fun OnCommunicator(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?) {
            when (api) {
                /*ApiRequestReferralCode.GETALLMENU -> {
                    val gson = Gson()
                    menuDtos = gson.fromJson(jobject.toString(), AssignMenuRightDto::class.java)
                    if (menuDtos.menuRights.size > 0) {
                        for (menu in menuDtos.menuRights) {
                            headerList.add(menu)
                            val childModelsList: List<Childmenu>? = null
                            val childSize = menu.childMenuRights?.size
                            if (childSize != null) {
                                if (childSize > 0) {
                                    var i1 = 0
                                    while (i1 < childSize) {
                            
                                        // MenuModel childModel = new MenuModel(chiled.get(i1).getDisplayname(), false, false, "https://www.journaldev.com/7153/core-java-tutorial");
                                        childList[menu] = menu.childMenuRights!!
                                        i1++
                                    }
                                }
                            }
                        }
                        populateExpandableList()
                    }
                }*/
                ApiRequestReferralCode.ROLE_ADD_EDIT -> try {
                    if (jobject!!.has("rolename")) {
                        sharedPreferenceManager!!.setRoleDetails(null)
                        edt_role_name!!.text = ""
                        if (Constant.isRoleEdit) {
                            open("Role Updated Successfully!")
                        } else {
                            open("Role Save Successfully!")
                        }
                        // Utility.showToastOverlay(getFragmentManager(),"Role Save Successfully!",R.mipmap.completed);
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                /*  ApiRequestReferralCode.GET_ROLE_RIGHT_BYID -> //////////////////////////
					try {
						 val gson1 = Gson()
						 menuDtos = gson1.fromJson(jobject.toString(), AssignMenuRightDto::class.java)
						 if (menuDtos.menuRights.size > 0) {
							 var i = 0
							 for (menu in menuDtos.menuRights) {
								 headerList.add(menu)
								 i = i + 1
								 val menuname = menu.menuName
								 // parent view checked
								 if (menu.enableView != null && menu.enableView) {
									 parent_mChecked_view_Items[menuname] = i // parent view checked
									 child_SelectedItemsMap[menuname] = menu //add selected item in hashmap
								 }
								 // parent ADD checked
								 if (menu.enableAdd != null && menu.enableAdd) {
									 parent_mChecked_add_Items[menuname] = i //
									 child_SelectedItemsMap[menuname] = menu //add selected item in hashmap
								 }
								 // parent ADD checked
								 if (menu.enableEdit != null && menu.enableEdit) {
									 parent_mChecked_edit_Items[menuname] = i //
									 child_SelectedItemsMap[menuname] = menu //add selected item in hashmap
								 }
								 // parent ADD checked
								 if (menu.enableDelete != null && menu.enableDelete) {
									 parent_mChecked_delete_Items[menuname] = i //
									 child_SelectedItemsMap[menuname] = menu //add selected item in hashmap
								 }
								 val childSize = menu.childMenuRights?.size
								 if (childSize != null) {
									 if (childSize > 0) {
										 var j = 0
										 while (j < childSize) {
											 val chk__tag = Pair(menu.childMenuRights!!.get(j).menuName, java.lang.Long.valueOf(j.toLong()))
								 
											 // child view checked
											 if (menu.childMenuRights!![j].enableView != null && menu.childMenuRights!![j].enableView) {
											   //  child_mChecked_view_Items.plus(chk__tag)
												 child_mChecked_view_Items.add(chk__tag)
												 child_SelectedItemsMap[menu.childMenuRights!![j].menuName] = menu.childMenuRights!![j]
											 }
											 // child add checked
											 if (menu.childMenuRights!![j].enableAdd != null && menu.childMenuRights!![j].enableAdd) {
												 child_mChecked_add_Items.add(chk__tag)
												 child_SelectedItemsMap[menu.childMenuRights!![j].menuName] = menu.childMenuRights!![j]
											 }
											 // child edit checked
											 if (menu.childMenuRights!![j].enableEdit != null && menu.childMenuRights!![j].enableEdit) {
												 child_mChecked_edit_Items.add(chk__tag)
												 child_SelectedItemsMap[menu.childMenuRights!![j].menuName] = menu.childMenuRights!![j]
											 }
											 // child delete checked
											 if (menu.childMenuRights!![j].enableDelete != null && menu.childMenuRights!![j].enableDelete) {
												 child_mChecked_delete_Items.add(chk__tag)
												 child_SelectedItemsMap[menu.childMenuRights!![j].menuName] = menu.childMenuRights!![j]
											 }
											 childList[menu] = menu.childMenuRights!!
											 j++
										 }
									 }
								 }
							 }
							 val parentlListhold: List<MenuRight> = headerList
							 if (Constant.isRoleEdit) {
								 if (menuDtos != null) {
									 edt_role_name!!.text = menuDtos!!.rolename.toString()
								 }
								 populateExpandableList1(parentlListhold)
								 ///////
								 val roleDto = sharedPreferenceManager!!.roledata
								 // AssignMenuRightRequstDto  roleDto = new AssignMenuRightRequstDto();
								 val menuRightsArr: MutableList<MenuRight> = ArrayList()
								 val entrySet: Set<Map.Entry<String, MenuRight>> = child_SelectedItemsMap.entries
								 val listOfEntry = ArrayList(entrySet)
					 
								 // System.out.println("ArrayList of Key-Values :");
								 for ((key, value) in listOfEntry) {
									 val menuRight = value
									 if (menuRight.childMenuRights != null && menuRight.childMenuRights!!.size > 0) {
										 //  menuRight.setChildMenuRights(new ArrayList<MenuRight>());
									 }
						 
									 ///
									 if (!menuRight.enableView && !menuRight.enableAdd && !menuRight.enableEdit && !menuRight.enableDelete) {
									 } else {
										 ///
										 menuRightsArr.add(menuRight)
									 }
									 println("$key : $value")
								 }
								 roleDto.menuRights = menuRightsArr
								 /////
								 val gson2 = Gson()
								 val json = gson2.toJson(roleDto)
								 // final JSONObject jsonObject1 = null;
								 try {
									 val jsonObject1 = JSONObject(json)
									 sharedPreferenceManager!!.setRoleDetails(jsonObject1)
								 } catch (e: JSONException) {
									 e.printStackTrace()
								 }
								 btnaddrole!!.text = "UPDATE"
					 
								 ////////
							 } else if (Constant.isRoleView) {
								 if (menuDtos != null) {
									 edt_role_name!!.text = menuDtos!!.rolename.toString()
								 }
								 btnaddrole!!.visibility = View.GONE
								 populateExpandableList1(parentlListhold)
							 }
						 }
					 } catch (e: Exception) {
					 }*/
				else -> {}
			}
        }

        ///Error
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
        // expandableListView.setLayoutAnimation(controller);
    }

    fun hideKeyboard() {
        val view = context?.currentFocus
        if (view != null) {
            val imm = context?.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    private fun populateExpandableList() {
        expandableListAdapter = ExpandableAssignMenuAdapter(requireActivity(), headerList, childList, this)
        expandableListView!!.setAdapter(expandableListAdapter)
    }

    private fun populateExpandableList1(parentlListhold: List<MenuRight>) {
        expandableListAdapter = ExpandableAssignMenuAdapter(requireActivity(), parentlListhold, childList, child_SelectedItemsMap, parent_mChecked_view_Items, parent_mChecked_add_Items, parent_mChecked_edit_Items, parent_mChecked_delete_Items,
                child_mChecked_view_Items, child_mChecked_add_Items, child_mChecked_edit_Items, child_mChecked_delete_Items, this)
        expandableListView!!.setAdapter(expandableListAdapter)
    }

    //child view handle
    private var child_mChecked_view_Items: MutableSet<Pair<String, Long>> = HashSet()
    private var child_mChecked_add_Items: MutableSet<Pair<String, Long>> = HashSet()
    private var child_mChecked_edit_Items: MutableSet<Pair<String, Long>> = HashSet()
    private var child_mChecked_delete_Items: MutableSet<Pair<String, Long>> = HashSet()
    private var child_SelectedItemsMap = HashMap<String, MenuRight>()

    //parent view handle
    private var parent_mChecked_view_Items = HashMap<String, Int>()
    private var parent_mChecked_add_Items = HashMap<String, Int>()
    private var parent_mChecked_edit_Items = HashMap<String, Int>()
    private var parent_mChecked_delete_Items = HashMap<String, Int>()
    fun open(msg: String?) {
        dialogcomon(activity, "Alert", msg, true, "OK", object : AlertEventInterface {
            override fun yesListner() {
                /*   if (iscallFromLogin != null) {
                    if (iscallFromLogin.equalsIgnoreCase("YES")) {
                        getActivity().finish();

                    } else {
                    }
                } else {*/
                context!!.onBackPressed1()
                // }
            }
    
            override fun nesListner() {}
        })
    }

    override fun onChildmenucheck(menuRightHashMap: HashMap<String, MenuRight>, mChecked_view_Items: MutableSet<Pair<String, Long>>, mChecked_add_Items: MutableSet<Pair<String, Long>>, mChecked_edit_Items: MutableSet<Pair<String, Long>>, mChecked_delete_Items: MutableSet<Pair<String, Long>>, mChecked_parent_view_Items: HashMap<String, Int>, mChecked_parent_add_Items: HashMap<String, Int>, mChecked_parent_edit_Items: HashMap<String, Int>, mChecked_parent_delete_Items: HashMap<String, Int>) {
        val menuRightsArr: MutableList<MenuRight> = ArrayList()
        // String role_name = edt_role_name.getText().toString();
        child_mChecked_view_Items = mChecked_view_Items
        child_mChecked_add_Items = mChecked_add_Items
        child_mChecked_edit_Items = mChecked_edit_Items
        child_mChecked_delete_Items = mChecked_delete_Items
        parent_mChecked_view_Items = mChecked_parent_view_Items
        parent_mChecked_add_Items = mChecked_parent_add_Items
        parent_mChecked_edit_Items = mChecked_parent_edit_Items
        parent_mChecked_delete_Items = mChecked_parent_delete_Items
        child_SelectedItemsMap = menuRightHashMap
        val roleDto = sharedPreferenceManager!!.roledata
        // AssignMenuRightRequstDto  roleDto = new AssignMenuRightRequstDto();
        // roleDto.setRolename(role_name);
///////
        val entrySet: Set<Map.Entry<String, MenuRight>> = menuRightHashMap.entries
        val listOfEntry = ArrayList(entrySet)
        println("ArrayList of Key-Values :")
        for ((key, value) in listOfEntry) {
            val menuRight = value
            if (menuRight.childMenuRights != null && menuRight.childMenuRights!!.size > 0) {
                //  menuRight.setChildMenuRights(new ArrayList<MenuRight>());
            }

            ///
            if (!menuRight.enableView && !menuRight.enableAdd && !menuRight.enableEdit && !menuRight.enableDelete) {
            } else {
                ///
                menuRightsArr.add(menuRight)
            }
            println("$key : $value")
        }
        roleDto.menuRights = menuRightsArr
        /////
        val gson1 = Gson()
        val json = gson1.toJson(roleDto)
        // final JSONObject jsonObject1 = null;
        try {
            val jsonObject1 = JSONObject(json)
            sharedPreferenceManager!!.setRoleDetails(jsonObject1)
        } catch (e: JSONException) {
            e.printStackTrace()
        }
    }

    interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        fun onFragmentInteraction(uri: Uri?)
    }

    companion object {
        // TODO: Rename parameter arguments, choose names that match
        // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"

        // TODO: Rename and change types and number of parameters
        fun newInstance(param1: String?, param2: String?): CreateRoleFragment {
            val fragment = CreateRoleFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}