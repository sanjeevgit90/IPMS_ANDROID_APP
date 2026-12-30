package com.aurionpro.gsg_ipms.ui.forgot_password.ui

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
import com.aurionpro.gsg_ipms.ui.reset_password.ui.ResetPasswordActivity
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.UserDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.network.RestApiJsonCall
import com.aurionpro.gsg_ipms.network.RestApiStringCall
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.ForgotPasswordRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.ForgotPasswordViewModel
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.ForgotPasswordViewModelProviderFactory
import com.aurionpro.gsg_ipms.ui.login.ui.LoginNewActivity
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
import com.google.gson.JsonIOException
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject

class ForgotPasswordActivity : AppCompatActivity(), RestApiJsonCall.VolleyCallback, RestApiStringCall.VolleyCallback {
    private val mClss: Class<*>? = null

    // UI references.
    private var txt_username: AutoCompleteTextView? = null

    //private EditText new_password, txt_token;
    private var mProgressView: ProgressBar? = null
    private val mLoginFormView: LinearLayout? = null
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
    private val txtForgotPassword: TextView? = null
    private var txt_login: TextView? = null
    private var lbllogin: TextView? = null
    private val userDto: UserDto? = null
    private val helper: FingerprintHandler? = null
    private val isDeviceSupportFingerPrint = false
    var username: String? = null
    var password: String? = null
    var txt_token1: String? = null
    private var layout_emailId: RelativeLayout? = null

    /*layout_password,*/
    private var layout_sign: RelativeLayout? = null
    private var token = ""
    private lateinit var forgotPasswordViewModel: ForgotPasswordViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)
        if (intent.hasExtra("token")) {
            token = intent.getStringExtra("token").toString()
        }
        initView()
    }

    private fun initView() {
        context = this
        sharedPreferenceManager = SharedPreferenceManager.instance
        sharedPreferenceManager!!.setStringValue(Constant.USERTOKEN, "")
        txt_username = findViewById<View>(R.id.txt_username) as AutoCompleteTextView
        //new_password = (EditText) findViewById(R.id.new_password);
        ///  txt_token = (EditText) findViewById(R.id.txt_token);
        img_logo = findViewById<View>(R.id.img_logo) as TextView
        email_login_form = findViewById<View>(R.id.email_login_form) as LinearLayout
        layout_emailId = findViewById<View>(R.id.layout_emailId) as RelativeLayout
        loginboxlayout = findViewById<View>(R.id.loginboxlayout) as LinearLayout
        //layout_password = (RelativeLayout) findViewById(R.id.layout_password);
        // txtForgotPassword = (TextView) findViewById(R.id.txt_forgot_password);
        layout_sign = findViewById<View>(R.id.layout_sign) as RelativeLayout
        txt_login = findViewById<View>(R.id.txt_login) as TextView
        lbllogin = findViewById<View>(R.id.lbllogin) as TextView
        imgTouchId = findViewById<View>(R.id.img_touch_id) as ImageView
        setTypeFace(context!!, FontSelection.openSans_SemiBold, txt_login!!)
        setTypeFace(context!!, FontSelection.openSans_Bold, lbllogin!!)
        txt_username!!.setOnEditorActionListener(OnEditorActionListener { textView, id, keyEvent ->
            if (id == EditorInfo.IME_ACTION_DONE || id == EditorInfo.IME_NULL) {
                attemptLogin()
                return@OnEditorActionListener true
            }
            false
        })
        val forgotPasswordRepository = ForgotPasswordRepository(this!!)
        val viewmodelProviderFactory = ForgotPasswordViewModelProviderFactory(this, forgotPasswordRepository)
        forgotPasswordViewModel = ViewModelProvider(this, viewmodelProviderFactory).get(ForgotPasswordViewModel::class.java)
    
        val mEmailSignInButton = findViewById<View>(R.id.email_sign_in_button) as LinearLayout
        mEmailSignInButton.setOnClickListener {
            attemptLogin()
        }
        mProgressView = findViewById<View>(R.id.login_progress) as ProgressBar
        
        
        forgotPasswordViewModel.common.observe(this, androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                
                    if (response.data?.api == ApiRequestReferralCode.FORGOT_PASSWORD) {
                       /* val jsonElement = response.data?.jsonElement
                        if (jsonElement != null) {
                            if (jsonElement!!.isJsonObject) {*/
                                val msg = "Password has been sent to your registered Email." //jobject.getString("str");
                                showToastOverlay(supportFragmentManager, msg, R.mipmap.completed)
                                Thread {
                                    var i = 0
                                    while (i < 6) {
                                        try {
                                            Thread.sleep(300)
                                            if (i == 5) {
                                                val intent = Intent(context, ResetPasswordActivity::class.java)
                                                // intent.putExtra("token", msg);
                                                intent.putExtra("username", txt_username!!.text.toString())
                                                /* intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
																	intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);*/startActivity(intent)
                                                finish()
                                            }
                                        } catch (e: InterruptedException) {
                                        }
                                        i++
                                    }
                                }.start()
                           /* } else {
                            }*/
                        //}
                      //  Log.d("TAG", ": Response $jsonElement")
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
        //  new_password.setError(null);
        // txt_token.setError(null);
        username = txt_username!!.text.toString()
        // password = new_password.getText().toString();
        // txt_token1 = txt_token.getText().toString();
        var cancel = false
        var focusView: View? = null

       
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
         
            try {
               // val jsonObject = JSONObject()
               // jsonObject.put("username", txt_username!!.text.toString())
                forgotPasswordViewModel.callForgotpassword(txt_username!!.text.toString())
              // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.FORGOT_PASSWORD, jsonObject, null, null)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun onSuccessResponse(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?) {
        Log.i("Dashboard Activity", "Dashboard Activity Response::>>> $jobject")
        when (api) {
            ApiRequestReferralCode.FORGOT_PASSWORD -> try {

                // final String msg="";
                if (jobject!!.has("str")) {
                    val msg = "Password has been sent to your registered Email." //jobject.getString("str");
                    showToastOverlay(supportFragmentManager, msg, R.mipmap.completed)
                    Thread {
                        var i = 0
                        while (i < 6) {
                            try {
                                Thread.sleep(300)
                                if (i == 5) {
                                    val intent = Intent(context, ResetPasswordActivity::class.java)
                                    // intent.putExtra("token", msg);
                                    intent.putExtra("username", txt_username!!.text.toString())
                                    /* intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);*/startActivity(intent)
                                    finish()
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