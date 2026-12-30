package com.aurionpro.gsg_ipms.ui.reset_password.ui

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.util.Log
import android.view.View
import android.view.animation.Animation
import android.view.inputmethod.EditorInfo
import android.widget.*
import android.widget.TextView.OnEditorActionListener
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.ActivityResetPasswordBinding
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.UserDto
import com.aurionpro.gsg_ipms.network.ApiHandler.Companion.inpuResetPassword
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.RestApiJsonCall
import com.aurionpro.gsg_ipms.network.RestApiStringCall
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ResetPasswordRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.ResetPasswordViewModel
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.ResetVieModelProviderFactory
import com.aurionpro.gsg_ipms.ui.login.ui.LoginNewActivity
import com.aurionpro.gsg_ipms.ui.reset_password.data.request.ResetPasswordRequest
import com.aurionpro.gsg_ipms.util.FontSelection
import com.aurionpro.gsg_ipms.utility.FingerprintHandler
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.aurionpro.gsg_ipms.utility.Utility.callLoginActivity
import com.aurionpro.gsg_ipms.utility.Utility.hideOverlay
import com.aurionpro.gsg_ipms.utility.Utility.isValidEmail
import com.aurionpro.gsg_ipms.utility.Utility.setTypeFace
import com.aurionpro.gsg_ipms.utility.Utility.showToastOverlay
import com.google.gson.Gson
import com.google.gson.JsonIOException
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject

class ResetPasswordActivity : AppCompatActivity(), RestApiJsonCall.VolleyCallback, RestApiStringCall.VolleyCallback {
    private val mClss: Class<*>? = null

    // UI references.
    private var txt_username: AutoCompleteTextView? = null
    private var new_password: EditText? = null
    private var txt_token: EditText? = null
    private var mProgressView: ProgressBar? = null
    private var mLoginFormView: LinearLayout? = null
    private var context: Activity? = null
    private var email_login_form: LinearLayout? = null
    private var loginboxlayout: LinearLayout? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private val fadeIn: Animation? = null
    private val fadeOut: Animation? = null
    private val slideup: Animation? = null
    private val slidedowm: Animation? = null
    private val slideUpLogo: Animation? = null
    private val slideDownLogo: Animation? = null
    private val slidupLayout: Animation? = null
    private var imgTouchId: ImageView? = null
    private var img_logo: TextView? = null
    private var txtForgotPassword: TextView? = null
    private var txt_login: TextView? = null
    private var lbllogin: TextView? = null
    private val userDto: UserDto? = null
    private val helper: FingerprintHandler? = null
    private val isDeviceSupportFingerPrint = false
    var username: String? = null
    var password: String? = null
    var txt_token1: String? = null
    private var layout_emailId: RelativeLayout? = null
    private var layout_password: RelativeLayout? = null
    private var layout_sign: RelativeLayout? = null
	private lateinit var binding: ActivityResetPasswordBinding

    //private String token = "";
    private var username1 = ""
    private lateinit var resetPasswordViewModel: ResetPasswordViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
		binding = ActivityResetPasswordBinding.inflate(layoutInflater)
		setContentView(binding.root)
        if (intent.hasExtra("username")) {
            /* token = getIntent().getStringExtra("token");*/
            username1 = intent.getStringExtra("username").toString()
        }
        http@ //localhost:8080/resetpassword?token=282308f1-24b1-48c4-b4c6-b3fbb42ea3ca&user=sachindhanraj.choudhary@aurionpro.com
        initView()
    }

    private fun initView() {
        context = this
        sharedPreferenceManager = SharedPreferenceManager.instance
        sharedPreferenceManager!!.setStringValue(Constant.USERTOKEN, "")
        txt_username = findViewById<View>(R.id.txt_username) as AutoCompleteTextView
        new_password = findViewById<View>(R.id.new_password) as EditText
        txt_token = findViewById<View>(R.id.txt_token) as EditText
        img_logo = findViewById<View>(R.id.img_logo) as TextView
        email_login_form = findViewById<View>(R.id.email_login_form) as LinearLayout
        layout_emailId = findViewById<View>(R.id.layout_emailId) as RelativeLayout
        loginboxlayout = findViewById<View>(R.id.loginboxlayout) as LinearLayout
        layout_password = findViewById<View>(R.id.layout_password) as RelativeLayout
        txtForgotPassword = findViewById<View>(R.id.txt_forgot_password) as TextView
        layout_sign = findViewById<View>(R.id.layout_sign) as RelativeLayout
        txt_login = findViewById<View>(R.id.txt_login) as TextView
        lbllogin = findViewById<View>(R.id.lbllogin) as TextView
        imgTouchId = findViewById<View>(R.id.img_touch_id) as ImageView
        setTypeFace(context!!, FontSelection.openSans_SemiBold, txt_login!!)
        setTypeFace(context!!, FontSelection.openSans_Bold, lbllogin!!)
        if (!username1.equals("", ignoreCase = true)) {
            try {
                /* token = token.split("=")[1];
                token=token.substring(0, (token.length()-5));*/
                // txt_token.setText(token);
                txt_username!!.setText(username1)
            } catch (e: Exception) {
            }
        }
        new_password!!.setOnEditorActionListener(OnEditorActionListener { textView, id, keyEvent ->
            if (id == EditorInfo.IME_ACTION_DONE || id == EditorInfo.IME_NULL) {
                attemptLogin()
                return@OnEditorActionListener true
            }
            false
        })
        // startFadeInAnimations();
        val mEmailSignInButton = findViewById<View>(R.id.email_sign_in_button) as LinearLayout
        mEmailSignInButton.setOnClickListener {
            attemptLogin()
            //  Utility.callLoginActivity(context);
        }
        mLoginFormView = findViewById<View>(R.id.email_login_form) as LinearLayout
        mProgressView = findViewById<View>(R.id.login_progress) as ProgressBar
        txtForgotPassword!!.setOnClickListener {
            //Utility.addFragment(getFragmentManager(), new RetrievePasswordFragment(), true, true, R.id.activity_login);
            //  Utility.replaceFragment(getSupportFragmentManager(), new RetrievePasswordFragment(), true, true, R.id.activity_login);
        }
    
        val resetPasswordRepository = ResetPasswordRepository(this!!)
        val viewmodelProviderFactory = ResetVieModelProviderFactory(this!!, resetPasswordRepository)
        resetPasswordViewModel = ViewModelProvider(this, viewmodelProviderFactory).get(ResetPasswordViewModel::class.java)
    
    
        resetPasswordViewModel.common.observe(this, androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                
                    if (response.data?.api == ApiRequestReferralCode.RESET_PASSWORD) {
                        try {
        
                            // final String msg="";
                           // if (jobject!!.has("str")) {
                                val msg = "Password has been Reset Successfully!" //jobject.getString("str");
                                showToastOverlay(supportFragmentManager, msg, R.mipmap.completed)
                                Thread {
                                    var i = 0
                                    while (i < 6) {
                                        try {
                                            Thread.sleep(300)
                                            if (i == 5) {
                                                /* Intent intent = new Intent(context, LoginNewActivity.class);
																   // intent.putExtra("token", msg);
																	intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
																	intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
																	startActivity(intent);
																	*/
                                                sharedPreferenceManager!!.setStringValue(Constant.USERTOKEN, "")
                                                callLoginActivity(context!!)
                                            }
                                        } catch (e: InterruptedException) {
                                        }
                                        i++
                                    }
                                }.start()
                          /*  } else {
                            }*/
                        } catch (e: JsonIOException) {
                            hideOverlay(supportFragmentManager)
                        } catch (e: Exception) {
                        }
                    }
                    hideOverlay(this!!.supportFragmentManager)
                }
                is Resource1.Error -> {
                    hideOverlay(this!!.supportFragmentManager)
                    ErrorResponseCommonFile(this!!,response.errorData,response.message,this!!.supportFragmentManager)
                
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(this!!.supportFragmentManager)
                }
            }
        })
    }

    private fun attemptLogin() {
        txt_username!!.error = null
        new_password!!.error = null
        txt_token!!.error = null
        username = txt_username!!.text.toString()
        password = new_password!!.text.toString()
        txt_token1 = txt_token!!.text.toString()
        var cancel = false
        var focusView: View? = null
        if (TextUtils.isEmpty(txt_token1)) {
            txt_token!!.error = "Enter Token"
            focusView = txt_token
            cancel = true
        }
        if (!TextUtils.isEmpty(password) && !isPasswordValid(password!!)) {
            txt_token!!.error = getString(R.string.error_invalid_password)
            focusView = txt_token
            cancel = true
        }

        // Check for a valid password, if the user entered one.
        if (TextUtils.isEmpty(password)) {
            new_password!!.error = getString(R.string.error_new_pass)
            focusView = new_password
            cancel = true
        }
        if (!TextUtils.isEmpty(password) && !isPasswordValid(password!!)) {
            new_password!!.error = getString(R.string.error_invalid_password)
            focusView = new_password
            cancel = true
        }
        // Check for a valid email address.
        if (TextUtils.isEmpty(username)) {
            txt_username!!.error = "Enter Username!"
            //  Utility.showToastOverlay(getSupportFragmentManager(), getString(R.string.error_invalid_email),R.mipmap.error_icon);
            focusView = txt_username
            cancel = true
        } else if (!isValidEmail(username)) {
            txt_username!!.error = getString(R.string.error_invalid_email)
            //  Utility.showToastOverlay(getSupportFragmentManager(), getString(R.string.error_invalid_email),R.mipmap.error_icon);
            focusView = txt_username
            cancel = true
        }
        if (cancel) {
            // There was an error; don't attempt login and focus the first
            // forml=>>>>>>> field with an error.
            focusView!!.requestFocus()
        } else {
            /*if (password.length() == txt_token.length() && password.length() > 0) {
                if (password.equals(txt_token1)) {*/
            val jsonObject = inpuResetPassword(txt_token!!.text.toString(), password, username /*Utility.md5(password)*/)
             val gson = Gson()
            //var resetPasswordRequest = ResetPasswordRequest()
            var resetPasswordRequest = gson.fromJson(jsonObject.toString(), ResetPasswordRequest::class.java)
            resetPasswordViewModel.callResetpassword(resetPasswordRequest)
                    //RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.RESET_PASSWORD, jsonObject, null, null)
    
        }
    }

    private fun isPasswordValid(password: String): Boolean {
        //TODO: Replace this with your own logic
        return password.length > 2
    }

    override fun onSuccessResponse(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?) {
        Log.i("Dashboard Activity", "Dashboard Activity Response::>>> $jobject")
        when (api) {
            ApiRequestReferralCode.RESET_PASSWORD -> try {

                // final String msg="";
                if (jobject!!.has("str")) {
                    val msg = "Password has been Reset Successfully!" //jobject.getString("str");
                    showToastOverlay(supportFragmentManager, msg, R.mipmap.completed)
                    Thread {
                        var i = 0
                        while (i < 6) {
                            try {
                                Thread.sleep(300)
                                if (i == 5) {
                                    /* Intent intent = new Intent(context, LoginNewActivity.class);
                                                       // intent.putExtra("token", msg);
                                                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                                        startActivity(intent);
                                                        */
                                    sharedPreferenceManager!!.setStringValue(Constant.USERTOKEN, "")
                                    callLoginActivity(context!!)
                                }
                            } catch (e: InterruptedException) {
                            }
                            i++
                        }
                    }.start()
                } else {
                }
            } catch (e: JsonIOException) {
                hideOverlay(supportFragmentManager)
            } catch (e: Exception) {
            }
            ApiRequestReferralCode.CHANGE_PASSWORD -> try {
                var jsonobject: JSONObject? = null
                var msg: String? = ""
                var i = 0
                while (i < jsonArray!!.length()) {
                    try {
                        jsonobject = jsonArray.getJSONObject(i)
                        msg = jsonobject.getString("str")
                    } catch (e: Exception) {
                    }
                    i++
                }
                showToastOverlay(supportFragmentManager, msg, R.mipmap.completed)
                Thread {
                    var i = 0
                    while (i < 6) {
                        try {
                            Thread.sleep(300)
                            if (i == 5) {
                                val intent = Intent(context, LoginNewActivity::class.java)
                                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                                startActivity(intent)
                                finish()
                            }
                        } catch (e: InterruptedException) {
                        }
                        i++
                    }
                }.start()


                /* if (jobject.has("id")) {



                     */
                /* parseActivityData(response);*/ /*
                } else {

                }*/
            } catch (e: JsonIOException) {
                hideOverlay(supportFragmentManager)
            }
			
			else -> {}
		}
    }

    override fun onErrorResponse(api: ApiRequestReferralCode?, error: String?, fragmentCommunicator: OnFragmentCommunicator?) {
        hideOverlay(supportFragmentManager)
        var jsonObject1: JSONObject? = null
        try {
            jsonObject1 = JSONObject(error)
            if (jsonObject1.has("apierror")) {
                jsonObject1 = JSONObject(jsonObject1.getString("apierror"))
                if (jsonObject1.has("message")) {
                    showToastOverlay(supportFragmentManager, jsonObject1.getString("message"), R.mipmap.error_icon)
                }
            } else if (jsonObject1.has("message")) {
                if (jsonObject1.getString("message").contains("The Token has expired")) {
                    showToastOverlay(supportFragmentManager, jsonObject1.getString("message") + "!please Login Again!", R.mipmap.error_icon)
                    callLoginActivity(context!!)
                    //loginActivity
                } else {
                    showToastOverlay(supportFragmentManager, jsonObject1.getString("message"), R.mipmap.error_icon)
                }
            } else if (jsonObject1.has("statusCode")) {
                val jsonArray = JSONArray(jsonObject1.getString("errorDetail"))
                if (jsonArray is JSONArray) {
                    var errors = ""
                    for (i in 0 until jsonArray.length()) {
                        errors += jsonArray[i].toString()
                    }
                    showToastOverlay(supportFragmentManager, errors, R.mipmap.error_icon)
                } else {
                    showToastOverlay(supportFragmentManager, jsonObject1.getString("errorDetail"), R.mipmap.error_icon)
                }
            } else {
                fragmentCommunicator!!.OnComminicateErrorListner(api, null, error)
            }
        } catch (e: JSONException) {
        }
    }

    companion object {
        private const val ZXING_CAMERA_PERMISSION = 1
        private val TAG = LoginNewActivity::class.java.name
        private const val KEY_NAME = "gsg_key"
    }
}