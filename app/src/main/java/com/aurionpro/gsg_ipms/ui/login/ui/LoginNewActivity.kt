package com.aurionpro.gsg_ipms.ui.login.ui

import android.Manifest
import android.R.id
import android.annotation.SuppressLint
import android.app.KeyguardManager
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.pm.PackageManager
import android.hardware.fingerprint.FingerprintManager
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyPermanentlyInvalidatedException
import android.security.keystore.KeyProperties
import android.text.TextUtils
import android.util.Log
import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.view.inputmethod.EditorInfo
import android.widget.*
import android.widget.TextView.OnEditorActionListener
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.lifecycle.ViewModelProvider
import com.aurionpro.gsg_ipms.*
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.database.DatabaseHelper
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator
import com.aurionpro.gsg_ipms.model.FingerprintAuth
import com.aurionpro.gsg_ipms.model.UserDto
import com.aurionpro.gsg_ipms.model.menu.MenuDto
import com.aurionpro.gsg_ipms.network.*
import com.aurionpro.gsg_ipms.network.retrofit.errorResponse.ErrorResponseCommonFile
import com.aurionpro.gsg_ipms.ui.forgot_password.repository.LoginRepository
import com.aurionpro.gsg_ipms.ui.forgot_password.ui.ForgotPasswordActivity
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.LoginVieModelProviderFactory
import com.aurionpro.gsg_ipms.ui.forgot_password.viewmodel.LoginViewModel
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.ui.login.data.request.LoginRequest
import com.aurionpro.gsg_ipms.ui.reset_password.ui.ResetPasswordActivity
import com.aurionpro.gsg_ipms.util.FontSelection
import com.aurionpro.gsg_ipms.utility.FingerprintHandler
import com.aurionpro.gsg_ipms.utility.Resource1
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility
import com.google.gson.Gson
import com.google.gson.JsonIOException
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.security.*
import java.security.cert.CertificateException
import java.util.*
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.NoSuchPaddingException
import javax.crypto.SecretKey


class LoginNewActivity : AppCompatActivity(), FingerprintHandler.Callback, RestApiJsonCall.VolleyCallback, RestApiStringCall.VolleyCallback, RestApiJsonArrayCall.VolleyCallback {

    // UI references.
    private lateinit var mEmailView: AutoCompleteTextView
    private lateinit var mPasswordView: EditText
    private lateinit var mProgressView: ProgressBar
    private lateinit var mLoginFormView: LinearLayout
    private lateinit var context: Context
    private lateinit var email_login_form: LinearLayout
    private lateinit var loginboxlayout: LinearLayout
    private var layout_register: LinearLayout? = null
    private lateinit var sharedPreferenceManager: SharedPreferenceManager
    private lateinit var fadeIn: Animation
    private lateinit var fadeOut: Animation
    private var slideup: Animation? = null
    private var slidedowm: Animation? = null
    private lateinit var slideUpLogo: Animation
    private var slideDownLogo: Animation? = null
    private var slidupLayout: Animation? = null
    private var imgTouchId /*logo1*/: ImageView? = null
    private var img_logo: ImageView? = null
    private var txt_register: TextView? = null
    private var txt_reset_password: TextView? = null
    private var txt_forgot_password: TextView? = null
    private lateinit var txt_login: TextView
    private lateinit var lbllogin: TextView
    private val userDto: UserDto? = null
    private lateinit var fingerprintManager: FingerprintManager
    private var keyguardManager: KeyguardManager? = null
    private var keyStore: KeyStore? = null
    private lateinit var keyGenerator: KeyGenerator
    private lateinit var cipher: Cipher
    lateinit var cryptoObject: FingerprintManager.CryptoObject
    private var helper: FingerprintHandler? = null
    private var isDeviceSupportFingerPrint = false
    lateinit var emailId: String
    lateinit var password: String
    private var layout_emailId: RelativeLayout? = null
    private var layout_password: RelativeLayout? = null
    private var layout_sign: RelativeLayout? = null
    private var databaseHelper: DatabaseHelper? = null
    
    private lateinit var loginViewModel: LoginViewModel

    //private LoginNewViewModel loginViewModel;
    /*@Inject
    ViewModelFactory viewModelFactory;*/
    @RequiresApi(api = Build.VERSION_CODES.M)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_new)
        /*FirebaseInstanceId.getInstance().getInstanceId()
                .addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() {
                    @Override
                    public void onComplete(@NonNull Task<InstanceIdResult> task) {
                        if (!task.isSuccessful()) {
//To do//
                            return;
                        }

// Get the Instance ID token//
                        String token = task.getResult().getToken();
                       // String msg = getString(R.string.project_id, token);
                        Log.d(TAG, token);

                    }
                });*/
		
		initView()
    }

    @SuppressLint("SuspiciousIndentation")
	private fun initView() {
        context = this
        databaseHelper = DatabaseHelper.getInstance(context)
       
        sharedPreferenceManager = SharedPreferenceManager.instance!!
        mEmailView = findViewById<View>(R.id.txt_username) as AutoCompleteTextView
        mPasswordView = findViewById<View>(R.id.password) as EditText
        img_logo = findViewById<View>(R.id.img_logo) as ImageView
        email_login_form = findViewById<View>(R.id.email_login_form) as LinearLayout
        layout_register = findViewById<View>(R.id.layout_register) as LinearLayout
        layout_emailId = findViewById<View>(R.id.layout_emailId) as RelativeLayout
        loginboxlayout = findViewById<View>(R.id.loginboxlayout) as LinearLayout
        layout_password = findViewById<View>(R.id.layout_password) as RelativeLayout
        txt_forgot_password = findViewById<View>(R.id.txt_forgot_password) as TextView
        txt_reset_password = findViewById<View>(R.id.txt_reset_password) as TextView
        txt_register = findViewById<View>(R.id.txt_register) as TextView
        layout_sign = findViewById<View>(R.id.layout_sign) as RelativeLayout
        txt_login = findViewById<View>(R.id.txt_login) as TextView
        lbllogin = findViewById<View>(R.id.lbllogin) as TextView
        imgTouchId = findViewById<View>(R.id.img_touch_id) as ImageView
        // logo1 =(ImageView)findViewById(R.id.logo1);
        fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        fadeOut = AnimationUtils.loadAnimation(this, R.anim.fade_out)
        slideup = AnimationUtils.loadAnimation(this, R.anim.slide_up)
        slidedowm = AnimationUtils.loadAnimation(this, R.anim.slide_down)
        slideUpLogo = AnimationUtils.loadAnimation(this, R.anim.slide_up_logo)
        slideDownLogo = AnimationUtils.loadAnimation(this, R.anim.slide_down_logo)
        slidupLayout = AnimationUtils.loadAnimation(this, R.anim.slide_up_layout)
        Utility.setTypeFace(context, FontSelection.openSans_SemiBold, txt_login)
        Utility.setTypeFace(context, FontSelection.openSans_Bold, lbllogin)
        imgTouchId!!.visibility = View.VISIBLE
        img_logo!!.animation = fadeIn
        email_login_form.animation = fadeIn

        //Integer.parseInt("30k");
        /* Button crashButton = new Button(this);
        crashButton.setText("Crash!");
        crashButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Crashlytics.getInstance().crash(); // Force a crash
            }
        });

        addContentView(crashButton, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));*/


        /*Button crashButton = new Button(this);
        crashButton.setText("Crash!");
        crashButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                throw new RuntimeException("Test Crash"); // Force a crash
            }
        });

        addContentView(crashButton, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));*/
         fadeIn.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation) {}
            override fun onAnimationEnd(animation: Animation) {
                Handler().postDelayed({ startSlideUpAnimations() }, 500)
            }

            override fun onAnimationRepeat(animation: Animation) {}
        })
        slideUpLogo.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation) {}
            override fun onAnimationEnd(animation: Animation) {
                Handler().postDelayed({ //img_logo.setAnimation(slideDownLogo);
                    /*RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams)img_logo.getLayoutParams();
                                params.addRule(RelativeLayout.ALIGN_PARENT_TOP ) ;
                                img_logo.setLayoutParams(params);*/
                    startLayoutAnimations()
                }, 500)
            }

            override fun onAnimationRepeat(animation: Animation) {}
        })
        val strtoken = sharedPreferenceManager.getStringValue(Constant.USERTOKEN, "")
        if (!strtoken.equals("", ignoreCase = true)) {
            callMainActivity()
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            initFingerPrint()
        }
        // populateAutoComplete();

        mPasswordView.setOnEditorActionListener(OnEditorActionListener { textView, id, keyEvent ->
            if (id == EditorInfo.IME_ACTION_DONE || id == EditorInfo.IME_NULL) {
                attemptLogin()
                return@OnEditorActionListener true
            }
            false
        })
        // startFadeInAnimations();
        val mEmailSignInButton = findViewById<View>(R.id.email_sign_in_button) as LinearLayout
        mEmailSignInButton.setOnClickListener { attemptLogin() }
        mLoginFormView = findViewById<View>(R.id.email_login_form) as LinearLayout
        mProgressView = findViewById<View>(R.id.login_progress) as ProgressBar
        txt_reset_password!!.setOnClickListener {
            val i = Intent(context, ResetPasswordActivity::class.java)
            startActivity(i)
        }
        txt_forgot_password!!.setOnClickListener {
            try {
                val i = Intent(context, ForgotPasswordActivity::class.java)
                startActivity(i)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        /*txt_register!!.setOnClickListener {
            val i = Intent(context, RegistrationActivity::class.java)
            i.putExtra(Constant.callActivityfromlogin, "YES")
            startActivity(i)
        }*/
    
        val loginRepository = LoginRepository(this!!)
        val viewmodelProviderFactory = LoginVieModelProviderFactory(this!!, loginRepository)
        loginViewModel = ViewModelProvider(this, viewmodelProviderFactory).get(LoginViewModel::class.java)
    
        loginViewModel.common.observe(this, androidx.lifecycle.Observer { response ->
            when (response) {
                is Resource1.Success -> {
                
                    if (response.data?.api == ApiRequestReferralCode.LOGIN) {
                    val loginresponse =response.data?.loginApiResponse
                        if(loginresponse !=null){
                           
                            try {
                                if (loginresponse.jwt !==null) {
                                    try {
                                        if (loginresponse.userrights !==null) {
                                            val userrights = loginresponse.userrights.split(",").toTypedArray()
                                            var userRoles = ""
                                            if (userrights.size > 0) {
                                                var i = 0
                                                while (i < userrights.size) {
                                                    if (userrights[i].contains("ROLE_")) {
                                                        userRoles += if (i == userrights.size - 1) {
                                                            userrights[i]
                                                        } else {
                                                            userrights[i] + ","
                                                        }
                                                    }
                                                    i++
                                                }
                                                sharedPreferenceManager.setStringValue(Constant.ROLEJOB, userRoles)
                                                if (userRoles.contains(Constant.ROLE_TEAMLEADER)) {
                                                    //if team leader then get assign district to team leader
                                                    if (loginresponse.userdistrict !=null) {
                                                        val districtList = loginresponse.userdistrict
                                                        Thread {
                                                            if (districtList.size > 0) {
                                                                val gson1 = Gson()
                                                                val json = gson1.toJson(districtList)
                                                                var jsonArray: JSONArray? = null
                                                                try {
                                                                    jsonArray = JSONArray(json)
                                                                    sharedPreferenceManager.setDistrictList(jsonArray)
                                                                } catch (e: JSONException) {
                                                                    e.printStackTrace()
                                                                }
                                                            }
                                                        }.start()
                                                    }
                                                } else {
                                                    sharedPreferenceManager.setStringValue(Constant.SELECTEDDISTRICT, "")
                                                }
                                            }
                                        }
                                        sharedPreferenceManager.setStringValue(Constant.USERTOKEN, "Bearer " + loginresponse.jwt)
                                        sharedPreferenceManager.setStringValue(Constant.EMPLOYEE_NAME, loginresponse.firstName)
                                        sharedPreferenceManager.setStringValue(Constant.EMPLOYEE_LASTNAME, loginresponse.lastName)
                                    } catch (e: JSONException) {
                                        e.printStackTrace()
                                    }
                                    loginViewModel.callGetDrawermenu()
                                   
                                } else {
                                }
                            } catch (e: JsonIOException) {
                                Utility.hideOverlay(supportFragmentManager)
                            }
                        }
                    }
                    else if (response.data?.api == ApiRequestReferralCode.GETMENU) {
                        val menulist =response.data?.menulist
                        if(menulist !=null){
                            val role = sharedPreferenceManager.getStringValue(Constant.ROLEJOB, "")
                            //val gson = Gson()
                           // val userListType = object : TypeToken<ArrayList<MenuDto?>?>() {}.type
                            menuDtos = menulist//gson.fromJson(jsonArray.toString(), userListType)
                            if (menuDtos.size > 0) {
                                databaseHelper!!.deleteMenuTable()
                                databaseHelper!!.deleteSubMenuTable()
                                for (menu in menuDtos) {
                                    databaseHelper!!.createMenuList(menu)
                                }
                            }
                            Utility.hideOverlay(supportFragmentManager)
                            val fingerprintAuth = sharedPreferenceManager.fingerprintAuthObject
                            if (fingerprintAuth == null && isDeviceSupportFingerPrint || fingerprintAuth != null && fingerprintAuth.isNeedToAskUser && isDeviceSupportFingerPrint) {
                                showAlert()
                            } else {
                                if (helper != null) {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                                        helper!!.cancelAuth()
                                    }
                                }
                                callMainActivity()
                            }
                        }
                    }
                    Utility.hideOverlay(this!!.supportFragmentManager)
                }
                is Resource1.Error -> {
                    Utility.hideOverlay(this!!.supportFragmentManager)
                    ErrorResponseCommonFile(this!!,response.errorData,response.message,this!!.supportFragmentManager)
                
                }
                is Resource1.Loading -> {
                    Utility.showOverlay(this!!.supportFragmentManager)
                }
            }
        })
    }

    private fun startSlideUpAnimations() {
        img_logo!!.startAnimation(slideUpLogo)
    }

    private fun startLayoutAnimations() {
        layout_emailId!!.startAnimation(slidupLayout)
        layout_password!!.startAnimation(slidupLayout)
        layout_sign!!.startAnimation(slidupLayout)
        loginboxlayout.animation = slidupLayout
        layout_register!!.animation = slidupLayout
        //logo1.setVisibility(View.VISIBLE);
        loginboxlayout.alpha = 1f
        layout_emailId!!.alpha = 1f
        layout_password!!.alpha = 1f
        layout_sign!!.alpha = 1f
        layout_register!!.alpha = 1f
    }

    override fun onPause() {
        super.onPause()
        // LocalBroadcastManager.getInstance(this).unregisterReceiver(mRegistrationBroadcastReceiver);
        sharedPreferenceManager.setStringValue(Constant.NOTIFICATION_PONO, "") //
        //unregister location  brodcast
        // unregisterReceiver(mReceiver);
    }

    private fun startFadeInAnimations() {
        Handler().postDelayed({ mEmailView.visibility = View.VISIBLE }, 1000)
    }

    private fun attemptLogin() {
        mEmailView.error = null
        mPasswordView.error = null
        emailId = mEmailView.text.toString()
        password = mPasswordView.text.toString()
        var cancel = false
        var focusView: View? = null

        // Check for a valid password, if the user entered one.
        if (TextUtils.isEmpty(password)) {
            mPasswordView.error = getString(R.string.error_incorrect_password1)
            focusView = mPasswordView
            cancel = true
        }
        if (!TextUtils.isEmpty(password) && !isPasswordValid(password!!)) {
            mPasswordView.error = getString(R.string.error_invalid_password)
            focusView = mPasswordView
            cancel = true
        }
        // Check for a valid email address.
        if (TextUtils.isEmpty(emailId)) {
            mEmailView.error = getString(R.string.prompt_email1)
            focusView = mEmailView
            cancel = true
        } else if (!Utility.isValidEmail(emailId)) {
            mEmailView.error = getString(R.string.error_invalid_email)
            focusView = mEmailView
            cancel = true
        }
        if (cancel) {
            // There was an error; don't attempt login and focus the first
            // forml=>>>>>>> field with an error.
            focusView!!.requestFocus()
        } else {
            loginboxlayout.alpha = 1f
            layout_emailId!!.alpha = 1f
            layout_password!!.alpha = 1f
            layout_sign!!.alpha = 1f
            val jsonObject = ApiHandler.instance.loginVerification(emailId, password /*Utility.md5(password)*/)
            val gson = Gson()
            var loginRequest = LoginRequest()
            loginRequest = gson.fromJson(jsonObject.toString(), LoginRequest::class.java)
            loginViewModel.callLogin(loginRequest)
           // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.LOGIN, jsonObject, null, supportFragmentManager)
            
        }
    }

    private fun callMainActivity() {
        val notification_pono = sharedPreferenceManager.getStringValue(Constant.NOTIFICATION_PONO, "")
        //Intent i = new Intent(context, Main2Activity.class);
        val i = Intent(context, MainActivity::class.java)
        if (!notification_pono.equals("", ignoreCase = true)) {
            i.putExtra(Constant.NOTIFICATION_PONO, notification_pono)
            // Utility.killMainActivity();
        }
        startActivity(i)
        finish()
    }

    /*----------------------------START--------------Finger Print Verification --------------------------------------------*/
    @RequiresApi(api = Build.VERSION_CODES.M)
    private fun initFingerPrint() {
        keyguardManager = getSystemService(KEYGUARD_SERVICE) as KeyguardManager
        fingerprintManager = getSystemService(FINGERPRINT_SERVICE) as FingerprintManager
        if (fingerprintManager!!.isHardwareDetected) {
            val fingerprintAuth = sharedPreferenceManager.fingerprintAuthObject
            if (fingerprintAuth != null && fingerprintAuth.isEnabled) {
                imgTouchId!!.visibility = View.VISIBLE
            } else {
                imgTouchId!!.visibility = View.VISIBLE ///if only visible all time
            }
            isDeviceSupportFingerPrint = true
            if (!keyguardManager!!.isKeyguardSecure) {
                Utility.showToastOverlay(supportFragmentManager, "Lock screen security not enabled in Settings", R.mipmap.error_icon)
                return
            }
            if (ActivityCompat.checkSelfPermission(this,
                            Manifest.permission.USE_FINGERPRINT) !=
                    PackageManager.PERMISSION_GRANTED) {
                Utility.showToastOverlay(supportFragmentManager,
                        "Fingerprint authentication permission not enabled", R.mipmap.error_icon)
                return
            }
            if (!fingerprintManager!!.hasEnrolledFingerprints()) {

                // This happens when no fingerprints are registered.
                Utility.showToastOverlay(supportFragmentManager,
                        "Register at least one fingerprint in Settings", R.mipmap.error_icon)
                return
            }
            if (fingerprintAuth != null && fingerprintAuth.isEnabled) {
                generateKey()
                if (cipherInit()) {
                    cryptoObject = FingerprintManager.CryptoObject(cipher)
                    helper = FingerprintHandler(this, this as FingerprintHandler.Callback)
                    helper!!.startAuth(fingerprintManager, cryptoObject)
                }
            }
        } else {
            imgTouchId!!.visibility = View.GONE
            isDeviceSupportFingerPrint = false
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    protected fun generateKey() {
        try {
            keyStore = KeyStore.getInstance("AndroidKeyStore")
        } catch (e: Exception) {
            e.printStackTrace()
        }
        keyGenerator = try {
            KeyGenerator.getInstance(
                    KeyProperties.KEY_ALGORITHM_AES,
                    "AndroidKeyStore")
        } catch (e: NoSuchAlgorithmException) {
            throw RuntimeException(
                    "Failed to get KeyGenerator instance", e)
        } catch (e: NoSuchProviderException) {
            throw RuntimeException(
                    "Failed to get KeyGenerator instance", e)
        }
        try {
            keyStore!!.load(null)
            keyGenerator.init(KeyGenParameterSpec.Builder(KEY_NAME,
                    KeyProperties.PURPOSE_ENCRYPT or
                            KeyProperties.PURPOSE_DECRYPT)
                    .setBlockModes(KeyProperties.BLOCK_MODE_CBC)
                    .setUserAuthenticationRequired(true)
                    .setEncryptionPaddings(
                            KeyProperties.ENCRYPTION_PADDING_PKCS7)
                    .build())
            keyGenerator.generateKey()
        } catch (e: NoSuchAlgorithmException) {
            throw RuntimeException(e)
        } catch (e: InvalidAlgorithmParameterException) {
            throw RuntimeException(e)
        } catch (e: CertificateException) {
            throw RuntimeException(e)
        } catch (e: IOException) {
            throw RuntimeException(e)
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    fun cipherInit(): Boolean {
        cipher = try {
            Cipher.getInstance(
                    KeyProperties.KEY_ALGORITHM_AES + "/"
                            + KeyProperties.BLOCK_MODE_CBC + "/"
                            + KeyProperties.ENCRYPTION_PADDING_PKCS7)
        } catch (e: NoSuchAlgorithmException) {
            throw RuntimeException("Failed to get Cipher", e)
        } catch (e: NoSuchPaddingException) {
            throw RuntimeException("Failed to get Cipher", e)
        }
        return try {
            keyStore!!.load(null)
            val key = keyStore!!.getKey(KEY_NAME,
                    null) as SecretKey
            cipher.init(Cipher.ENCRYPT_MODE, key)
            true
        } catch (e: KeyPermanentlyInvalidatedException) {
            false
        } catch (e: KeyStoreException) {
            throw RuntimeException("Failed to init Cipher", e)
        } catch (e: CertificateException) {
            throw RuntimeException("Failed to init Cipher", e)
        } catch (e: UnrecoverableKeyException) {
            throw RuntimeException("Failed to init Cipher", e)
        } catch (e: IOException) {
            throw RuntimeException("Failed to init Cipher", e)
        } catch (e: NoSuchAlgorithmException) {
            throw RuntimeException("Failed to init Cipher", e)
        } catch (e: InvalidKeyException) {
            throw RuntimeException("Failed to init Cipher", e)
        }
    }

    // The line below prevents the false positive inspection from Android Studio
    // noinspection ResourceType
    @get:RequiresApi(api = Build.VERSION_CODES.M)
    val isFingerprintAuthAvailable: Boolean
        get() =// The line below prevents the false positive inspection from Android Studio
                // noinspection ResourceType
            (fingerprintManager!!.isHardwareDetected
                    && fingerprintManager!!.hasEnrolledFingerprints())

    override fun onAuthenticated(mString: String?) {
        // Utility.showToast(this, mString);
        val fingerprintAuth = sharedPreferenceManager.fingerprintAuthObject
        if (fingerprintAuth != null) {
            // Utility.showOverlay(getSupportFragmentManager());
                val jsonObject = ApiHandler.instance.loginVerification(fingerprintAuth.userName, fingerprintAuth.password /*Utility.md5(fingerprintAuth.getPassword())*/)
            val gson = Gson()
            var loginRequest = LoginRequest()
            loginRequest = gson.fromJson(jsonObject.toString(), LoginRequest::class.java)
            loginViewModel.callLogin(loginRequest)
            
           // RestApiJsonCall.instance.postServerJsonResponse(Request.Method.POST, context, ApiRequestReferralCode.LOGIN, jsonObject, null, supportFragmentManager)
        }
    }

    override fun onError(mString: String?) {
        Utility.showToastOverlay(supportFragmentManager, mString, R.mipmap.error_icon)
    }

    fun showAlert() {
        val builder = AlertDialog.Builder(this, R.style.AlertDialogStyle)
        builder.setMessage(resources.getString(R.string.alert_dialog_touch_id_message))
        builder.setPositiveButton(resources.getString(R.string.alert_dialog_yes)) { dialog, which ->
            sharedPreferenceManager.fingerprintAuthObject = FingerprintAuth(emailId, password, true, true, false)
            callMainActivity()
        }
        builder.setNegativeButton(resources.getString(R.string.alert_dialog_no)) { dialog, which ->
            sharedPreferenceManager.fingerprintAuthObject = FingerprintAuth(emailId, password, false, true, false)
            callMainActivity()
        }
        val alert11 = builder.create()
        val background = alert11.getButton(DialogInterface.BUTTON_NEGATIVE)
        val background1 = alert11.getButton(DialogInterface.BUTTON_POSITIVE)
        val textView = alert11.findViewById<View>(id.message) as TextView?
        //  textView.setTextSize(20);
        alert11.show()
    }

    /*----------------------------END--------------Finger Print Verification --------------------------------------------*/
    private fun isEmailValid(email: String): Boolean {
        //TODO: Replace this with your own logic
        return email.contains("@")
    }

    private fun isPasswordValid(password: String): Boolean {
        //TODO: Replace this with your own logic
        return password.length > 2
    }

    private lateinit var menuDtos: List<MenuDto>

    override fun onSuccessResponse(api: ApiRequestReferralCode?, response_info: String?, jsonArray: JSONArray?, jobject: JSONObject?, fragmentCommunicator: OnFragmentCommunicator?) {
        Log.i("Dashboard Activity", "Dashboard Activity Response::>>> $jobject")
        when (api) {
            ApiRequestReferralCode.GETMENU -> {
                val role = sharedPreferenceManager.getStringValue(Constant.ROLEJOB, "")
                val gson = Gson()
                val userListType = object : TypeToken<ArrayList<MenuDto?>?>() {}.type
                menuDtos = gson.fromJson(jsonArray.toString(), userListType)
                if (menuDtos.size > 0) {
                    databaseHelper!!.deleteMenuTable()
                    databaseHelper!!.deleteSubMenuTable()
                    for (menu in menuDtos) {
                        databaseHelper!!.createMenuList(menu)
                    }
                }
                Utility.hideOverlay(supportFragmentManager)
                val fingerprintAuth = sharedPreferenceManager.fingerprintAuthObject
                if (fingerprintAuth == null && isDeviceSupportFingerPrint || fingerprintAuth != null && fingerprintAuth.isNeedToAskUser && isDeviceSupportFingerPrint) {
                    showAlert()
                } else {
                    if (helper != null) {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                            helper!!.cancelAuth()
                        }
                    }
                    callMainActivity()
                }
            }

            ApiRequestReferralCode.LOGIN -> try {
                if (jobject?.has("jwt") == true) {
                    try {
                        if (jobject.has("userrights")) {
                            val userrights = jobject.getString("userrights").split(",").toTypedArray()
                            var userRoles = ""
                            if (userrights.size > 0) {
                                var i = 0
                                while (i < userrights.size) {
                                    if (userrights[i].contains("ROLE_")) {
                                        userRoles += if (i == userrights.size - 1) {
                                            userrights[i]
                                        } else {
                                            userrights[i] + ","
                                        }
                                    }
                                    i++
                                }
                                sharedPreferenceManager.setStringValue(Constant.ROLEJOB, userRoles)
                                if (userRoles.contains(Constant.ROLE_TEAMLEADER)) {
                                    //if team leader then get assign district to team leader
                                    if (jobject.has("userdistrict")) {
                                        val districtList = jobject.getJSONArray("userdistrict")

                                        //  JSONArray jsonArray1 = new JSONArray(jobject.has("userdistrict"));
                                        Thread {
                                            if (districtList.length() > 0) {
                                                sharedPreferenceManager.setDistrictList(districtList)
                                            }
                                        }.start()
                                    }
                                } else {
                                    sharedPreferenceManager.setStringValue(Constant.SELECTEDDISTRICT, "")
                                }
                            }
                        }

                        sharedPreferenceManager.setStringValue(Constant.USERTOKEN, "Bearer " + jobject.getString("jwt"))
                        // sharedPreferenceManager.setStringValue(Constant.EMPLOYEE_CODE, jobject.getString("jwt"));
                        sharedPreferenceManager.setStringValue(Constant.EMPLOYEE_NAME, jobject.getString("firstName"))
                        sharedPreferenceManager.setStringValue(Constant.EMPLOYEE_LASTNAME, jobject.getString("lastName"))
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                    loginViewModel.callGetDrawermenu()
                   // RestApiJsonArrayCall.Companion.instance.postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETMENU, "", null /*jsonObject*/, null, supportFragmentManager)

                } else {
                }
            } catch (e: JsonIOException) {
                Utility.hideOverlay(supportFragmentManager)
            }
            /*ApiRequestReferralCode.FORGOT_PASSWORD -> try {

                // final String msg="";
                if (jobject?.has("str") == true) {
                    val msg = jobject.getString("str")
                    Utility.showToastOverlay(supportFragmentManager, msg, R.mipmap.completed)
                    Thread {
                        var i = 0
                        while (i < 6) {
                            try {
                                Thread.sleep(300)
                                if (i == 5) {
                                    val intent = Intent(context, ResetPasswordActivity::class.java)
                                    intent.putExtra("token", msg)
                                    *//* intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);*//*startActivity(intent)
                                    //finish();
                                }
                            } catch (e: InterruptedException) {
                            }
                            i++
                        }
                    }.start()
                } else {
                }
            } catch (e: JsonIOException) {
                Utility.hideOverlay(supportFragmentManager)
            } catch (e: Exception) {
            }*/
			else -> {}
		}
    }

    override fun onErrorResponse(api: ApiRequestReferralCode?, error: String?, fragmentCommunicator: OnFragmentCommunicator?) {
        Utility.hideOverlay(supportFragmentManager)
        var jsonObject1: JSONObject? = null
        try {
            jsonObject1 = JSONObject(error.toString())
            if (jsonObject1.has("apierror")) {
                jsonObject1 = JSONObject(jsonObject1.getString("apierror"))
                Utility.showToastOverlay(supportFragmentManager, jsonObject1.getString("message"), R.mipmap.error_icon)
                fragmentCommunicator?.OnComminicateErrorListner(api, jsonObject1, "")
            } else if (jsonObject1.has("message")) {
                Utility.showToastOverlay(supportFragmentManager, jsonObject1.getString("message"), R.mipmap.error_icon)

                //loginActivity
            } else if (jsonObject1.has("statusCode")) {
                val jsonArray = JSONArray(jsonObject1.getString("errorDetail"))
                if (jsonArray is JSONArray) {
                    var errors = ""
                    for (i in 0 until jsonArray.length()) {
                        errors += jsonArray[i].toString()
                    }
                    Utility.showToastOverlay(supportFragmentManager, errors, R.mipmap.error_icon)
                } else {
                    Utility.showToastOverlay(supportFragmentManager, jsonObject1.getString("errorDetail"), R.mipmap.error_icon)
                }
            } else {
                // fragmentCommunicator.OnComminicateErrorListner(api, null,error);
            }
        } catch (e: JSONException) {
            e.printStackTrace()
            Utility.showToastOverlay(supportFragmentManager, error, R.mipmap.error_icon)
        }
    }

    companion object {
        private const val ZXING_CAMERA_PERMISSION = 1
        private val TAG = LoginNewActivity::class.java.name
        private const val KEY_NAME = "gsg_key"
    }
}