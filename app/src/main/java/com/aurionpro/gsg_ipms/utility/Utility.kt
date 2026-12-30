package com.aurionpro.gsg_ipms.utility

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.*
import android.net.ConnectivityManager
import android.net.NetworkInfo
import android.os.Build
import android.os.Environment
import android.os.Handler
import android.text.InputFilter
import android.text.TextUtils
import android.util.DisplayMetrics
import android.util.Patterns
import android.view.*
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import android.view.ViewGroup.LayoutParams.WRAP_CONTENT
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.widget.*
import androidx.annotation.RequiresApi
import androidx.fragment.app.FragmentManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.PRSWorkFlowListAdapter
import com.aurionpro.gsg_ipms.adapter1.VenderComparisionListAdapter
import com.aurionpro.gsg_ipms.adapter1.WorkFlowListAdapter
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.interfaces.*
import com.aurionpro.gsg_ipms.model.prs.PRSWorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.model.view_rc.RCViewSearchResult2
import com.aurionpro.gsg_ipms.model.view_rc.ViewRCDto
import com.aurionpro.gsg_ipms.model.viewpo.SearchResult
import com.aurionpro.gsg_ipms.model.viewpo.VenderComparisionResultDto
import com.aurionpro.gsg_ipms.model.viewpo.ViewPodto
import com.aurionpro.gsg_ipms.model.viewpo.WorkFlowHistoryResultDto
import com.aurionpro.gsg_ipms.ui.login.ui.LoginNewActivity
import com.aurionpro.gsg_ipms.util.FontSelection
import com.aurionpro.gsg_ipms.util.ValidationRegex
import com.google.android.flexbox.AlignItems
import com.google.android.flexbox.FlexWrap
import com.google.android.flexbox.FlexboxLayout
//import com.hopenlib.flextools.FlexRadioGroup
import io.github.mrherintsoahasina.flextools.FlexRadioGroup
import java.io.BufferedInputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException
import java.text.NumberFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

object Utility {
    private var overlayFragment: OverlayFragment? = null
    private var imageToastOverlayFragment: ImageToastOverlayFragment? = null
    private var toastOverlayFragment: ToastOverlayFragment? = null

    //create encreption code //sachin
    fun md5(s: String): String {
        val MD5 = "MD5"
        try {
            // Create MD5 Hash
            val digest = MessageDigest.getInstance(MD5)
            digest.update(s.toByteArray())
            val messageDigest = digest.digest()

            // Create Hex String
            val hexString = StringBuilder()
            for (aMessageDigest in messageDigest) {
                var h = Integer.toHexString(0xFF and aMessageDigest.toInt())
                while (h.length < 2) h = "0$h"
                hexString.append(h)
            }
            return hexString.toString()
        } catch (e: NoSuchAlgorithmException) {
            e.printStackTrace()
        }
        return ""
    }

    /* Utility method to check whether network is available or not*/
    @JvmStatic
    fun isConnectingToInternet(context: Context?): Boolean {
        val connectivity = context?.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        if (connectivity != null) {
            val info = connectivity.allNetworkInfo
            if (info != null) for (i in info.indices) if (info[i].state == NetworkInfo.State.CONNECTED) {
                return true
            }
        }
        return false
    }

    fun initLayout(recyclerView: RecyclerView) {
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
        recyclerView.layoutAnimation = controller
    }

    fun initLayout(page_list: ListView) {
        val set = AnimationSet(true)
        var animation: Animation = AlphaAnimation(0.0f, 1.0f)
        animation.duration = 200
        set.addAnimation(animation)
        animation = TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0.0f, Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, 1.0f, Animation.RELATIVE_TO_SELF, 0.0f
        )
        animation.setDuration(400)
        set.addAnimation(animation)
        val controller = LayoutAnimationController(set, 0.5f)
        page_list.layoutAnimation = controller
    }

    fun isFilePresent(context: Context, fileName: String, folderName: String?): Boolean {
        try {
            val dir = File(context.getDir(Environment.DIRECTORY_PICTURES, Context.MODE_PRIVATE), folderName)
            //File dir = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), folderName);
            if (!dir.mkdirs()) {
                //   Log.e("DIR", "Directory not created");
            } else {
                //   Log.e("DIR", "Directory created");
            }
            val s = dir.list()
            for (i in s.indices) {
                if (fileName.equals(s[i], ignoreCase = true)) {

                    //     Log.i("","PRESENT IN INTERNAL ====> "+s[i]);
                    return true
                }
            }
        } catch (e: Exception) {
            // TODO Auto-generated catch block
            e.printStackTrace()
            return false
        }
        return false
    }

    @JvmStatic
    fun valueSeparater(obj: Any?): String {
        return "" + NumberFormat.getNumberInstance(Locale.getDefault()).format(obj)
    }

    fun saveImageInInternal(context: Context, bitmap: Bitmap, file: String?, folderName: String?) {
        try {
            val dir = File(context.getDir(Environment.DIRECTORY_PICTURES, Context.MODE_PRIVATE), folderName)
            // File dir = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), folderName);
            if (!dir.mkdirs()) {
                //Log.e("DIR", "Directory not created");
            } else {
                // Log.e("DIR", "Directory created");
            }
            val fos = FileOutputStream(File(dir, file))
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos)
            fos.close()

            //  Log.i("","SAVE IN INTERNAL =====> "+file);
        } catch (e: Exception) {
            e.printStackTrace()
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

    fun getImageFromInternal(context: Context, fileName: String?, folderName: String?): Bitmap? {
        return try {
            // File dir = context.getDir(Environment.DIRECTORY_PICTURES, Context.MODE_PRIVATE);
            val dir = File(context.getDir(Environment.DIRECTORY_PICTURES, Context.MODE_PRIVATE), folderName)
            // File dir = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), folderName);
            if (!dir.mkdirs()) {
                //  Log.e("DIR", "Directory not created");
            } else {
                //  Log.e("DIR", "Directory created");
            }
            val file = File(dir, fileName)
            val fis = FileInputStream(file)
            val b = BitmapFactory.decodeStream(fis)
            fis.close()
            // Log.i("","GET FROM INTERNAL =====> "+fileName);
            b
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
    
    /* Utility method to display  progressbar overlay during api call   */
    @JvmStatic
    fun showOverlayLongTask(fragmentManager: FragmentManager?) {
        try {
            if (fragmentManager != null) {
                if (fragmentManager.findFragmentByTag(OverlayFragment::class.java.simpleName) == null) {
                    overlayFragment = OverlayFragment()
                    overlayFragment!!.show(fragmentManager, OverlayFragment::class.java.simpleName)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    /* Utility method to display  progressbar overlay during api call   */
    @JvmStatic
    fun showOverlay(fragmentManager: FragmentManager?) {
        try {
            if (fragmentManager != null) {
                if (fragmentManager.findFragmentByTag(OverlayFragment::class.java.simpleName) == null) {
                    overlayFragment = OverlayFragment()
                    overlayFragment!!.show(fragmentManager, OverlayFragment::class.java.simpleName)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /* Utility method to hide progressbar overlay  */
    @JvmStatic
    fun hideOverlay(fragmentManager: FragmentManager?) {
        try {
            var isDismiss = false
            if (fragmentManager != null) {
                if (fragmentManager.findFragmentByTag(OverlayFragment::class.java.simpleName) != null) {
                    if (overlayFragment != null) {
                        isDismiss = true
                        dismissOverlayFragment()
                    }
                }
            }
            if (overlayFragment != null && !isDismiss) {
                overlayFragment!!.dismissAllowingStateLoss()
                overlayFragment = null
            }
        } catch (e: Exception) {
        }
    }
    /* Utility method to hide progressbar overlay  */
    @JvmStatic
    fun hideOverlayLongTask(fragmentManager: FragmentManager?) {
        try {
            var isDismiss = false
            if (fragmentManager != null) {
                if (fragmentManager.findFragmentByTag(OverlayFragment::class.java.simpleName) != null) {
                    if (overlayFragment != null) {
                        isDismiss = true
                        dismissOverlayFragment()
                    }
                }
            }
            if (overlayFragment != null && !isDismiss) {
                overlayFragment!!.dismissAllowingStateLoss()
                overlayFragment = null
            }
        } catch (e: Exception) {
        }
    }
    private fun dismissOverlayFragment() {
        if (overlayFragment != null) {
            overlayFragment!!.dismissAllowingStateLoss()
            overlayFragment = null
        }
    }
    
    /* Utility method to display  progressbar overlay during api call   */
    @JvmStatic
    fun showImageToastOverlay(fragmentManager:FragmentManager?/*, httpConn: HttpURLConnection?*/) {
        try {
            if (fragmentManager != null) {
                if (fragmentManager.findFragmentByTag(ImageToastOverlayFragment::class.java.simpleName) == null) {
                    imageToastOverlayFragment = ImageToastOverlayFragment()
                   // imageToastOverlayFragment!!.newInstance(null)
                    imageToastOverlayFragment!!.show(fragmentManager, ImageToastOverlayFragment::class.java.simpleName)
                }
            }
        } catch (e: java.lang.Exception) {
        }
    }

    /* Utility method to hide progressbar overlay  */
    @JvmStatic
    fun hideImageToastOverlay(fragmentManager: FragmentManager?) {
        try {
            var isDismiss = false
            if (fragmentManager != null) {
                if (fragmentManager.findFragmentByTag(ImageToastOverlayFragment::class.java.simpleName) != null) {
                    if (imageToastOverlayFragment != null) {
                        isDismiss = true
                        dismissImageToastOverlayFragment()
                    }
                }
            }
            if (imageToastOverlayFragment != null && !isDismiss) {
                imageToastOverlayFragment!!.dismissAllowingStateLoss()
                imageToastOverlayFragment = null
            }
        } catch (e: Exception) {
        }
    }

    private fun dismissImageToastOverlayFragment() {
        if (imageToastOverlayFragment != null) {
            imageToastOverlayFragment!!.dismissAllowingStateLoss()
            imageToastOverlayFragment = null
        }
    }

    /* Utility method to display  progressbar overlay during api call   */
    @JvmStatic
    fun showToastOverlay(fragmentManager: FragmentManager?, text: String?, imgId: Int) {
        try {
            if (fragmentManager != null) {
                if (fragmentManager.findFragmentByTag(ToastOverlayFragment::class.java.simpleName) == null) {
                    toastOverlayFragment = ToastOverlayFragment()
                    toastOverlayFragment!!.newInstance(text, imgId)
                    toastOverlayFragment!!.show(fragmentManager, ToastOverlayFragment::class.java.simpleName)
                }
            }
        } catch (e: Exception) {
        }
    }

    @JvmStatic
    fun callLoginActivity(context: Activity) {
        val i = Intent(context, LoginNewActivity::class.java)
        i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        i.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK
        i.flags = Intent.FLAG_ACTIVITY_CLEAR_WHEN_TASK_RESET
        context.startActivity(i)
        context.finish()
    }

    @JvmStatic
    fun isValidEmail(target: CharSequence?): Boolean {
        return !TextUtils.isEmpty(target) && Patterns.EMAIL_ADDRESS.matcher(target).matches()
    }

    /* Utility method to hide progressbar overlay  */
    @JvmStatic
    fun hideToastOverlay(fragmentManager: FragmentManager?) {
        try {
            var isDismiss = false
            if (fragmentManager != null) {
                if (fragmentManager.findFragmentByTag(ToastOverlayFragment::class.java.simpleName) != null) {
                    if (toastOverlayFragment != null) {
                        isDismiss = true
                        dismissToastOverlayFragment()
                    }
                }
            }
            if (toastOverlayFragment != null && !isDismiss) {
                toastOverlayFragment!!.dismissAllowingStateLoss()
                toastOverlayFragment = null
            }
        } catch (e: Exception) {
        }
    }

    private fun dismissToastOverlayFragment() {
        if (toastOverlayFragment != null) {
            toastOverlayFragment!!.dismissAllowingStateLoss()
            toastOverlayFragment = null
        }
    }

    fun dpToPx(dp: Int, context: Context?): Int {
        val displayMetrics = context?.resources?.displayMetrics
        return Math.round(dp * (displayMetrics!!.xdpi / DisplayMetrics.DENSITY_DEFAULT))
    }

    /* public static void callLogin(Activity context) {
        Intent i = new Intent(context, LoginActivity.class);
        context.startActivity(i);
        context.finish();
    }*/
    @JvmStatic
    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
    fun getRealDimesion(context: Context): Point {
        val wm = context
                .getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val display = wm.defaultDisplay
        val size = Point()
        display.getRealSize(size)
        return size
    }

    @JvmStatic
    val uniqueTag: String
        get() {
            val time = Date().time
            return time.toString()
        }

    @JvmStatic
    fun getImgFname(url: String, defaultFileName: String?): String? {
        var filename = defaultFileName
        try {
            //|  /storage/emulated/0/Documents/catch22.pdf
            val strArr = url.split("/").toTypedArray()
            filename = strArr[strArr.size - 1]
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return filename
    }

    fun longToStringWithTime(millisecond: Long): String {
        var dateString = ""
        try {
            val longV = "1343805819061"
            //long millisecond = Long.parseLong(longV);
            // or you already have long value of date, use this instead of milliseconds variable.
            val sdf = SimpleDateFormat("dd/MM/yyyy hh:mm:ss a")
            // sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
            //dateString = DateFormat.format("dd/MMM/yyyy", new Date(millisecond)).toString();
            dateString = sdf.format(Date(millisecond))
        } catch (e: Exception) {
        }
        return dateString
    }

    fun longToStringGMT(millisecond: Long): String {
        var dateString = ""
        try {
            val longV = "1343805819061"
            // or you already have long value of date, use this instead of milliseconds variable.
            val sdf = SimpleDateFormat("dd/MM/yyyy")
            sdf.timeZone = TimeZone.getTimeZone("GMT")
            //dateString = DateFormat.format("dd/MMM/yyyy", new Date(millisecond)).toString();
            dateString = sdf.format(Date(millisecond))
        } catch (e: Exception) {
        }
        return dateString
    }

    fun stringTolongGMT(dateString: String?): Long {
        var startDate: Long = 0
        try {
            val sdf = SimpleDateFormat("dd/MM/yyyy")
            sdf.timeZone = TimeZone.getTimeZone("GMT")
            val date = sdf.parse(dateString)
            startDate = date.time
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return startDate
    }

    @JvmStatic
    fun longToString(millisecond: Long?): String {
        var dateString = ""
        try {
            if (millisecond != null &&  millisecond != 0L ) {
                val longV = "1343805819061"
                // or you already have long value of date, use this instead of milliseconds variable.
                val sdf = SimpleDateFormat("dd/MM/yyyy")
                // sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
                //dateString = DateFormat.format("dd/MMM/yyyy", new Date(millisecond)).toString();
                dateString = sdf.format(Date(millisecond))
            }
        } catch (e: Exception) {
        }
        return dateString
    }

    @JvmStatic
    fun longToDateTimeString(millisecond: Long?): String {
        var dateString = ""
        try {
            if (millisecond != null && millisecond != 0L) {
                val longV = "1343805819061"
                // or you already have long value of date, use this instead of milliseconds variable.
                val sdf = SimpleDateFormat("dd/MM/yyyy hh:mm:ss a")
                // sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
                //dateString = DateFormat.format("dd/MMM/yyyy", new Date(millisecond)).toString();
                dateString = sdf.format(Date(millisecond))
            }
        } catch (e: Exception) {
        }
        return dateString
    }

    @JvmStatic
    fun stringTolong(dateString: String?): Long {
        var startDate: Long = 0
        try {
            if (dateString != null) {
                val sdf = SimpleDateFormat("dd/MM/yyyy")
                val date = sdf.parse(dateString)
                startDate = date.time
            }
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return startDate
    }

    @JvmStatic
    fun dateTimeToLongString(dateString: String?): Long {
        var startDate: Long = 0
        try {
            if (dateString != null) {
                val sdf = SimpleDateFormat("dd/MM/yyyy hh:mm:ss a")
                val date = sdf.parse(dateString)
                startDate = date.time
            }
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return startDate
    }

    @JvmStatic
    fun currentDate(): String {
        val c = Calendar.getInstance().time
        println("Current time => $c")
        val df = SimpleDateFormat("dd/MM/yyyy")
        return df.format(c)
    }

    fun currentDate_Long(): Long {
        val c = Calendar.getInstance().time
        println("Current time => $c")
        val df = SimpleDateFormat("dd/MM/yyyy HH:mm:")
        val formattedDate = df.format(c)
        return c.time
    }

    fun parseDateToddMMyyyy(time: String?): String? {
        val inputPattern = "dd/MM/yyyy HH:mm:SSS"
        val outputPattern = "dd-MM-yyyy"
        val inputFormat = SimpleDateFormat(inputPattern)
        val outputFormat = SimpleDateFormat(outputPattern)
        var date: Date? = null
        var str: String? = null
        try {
            date = inputFormat.parse(time)
            str = outputFormat.format(date)
        } catch (e: NullPointerException) {
            return null
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return str
    }//if you cannot make this folder return
    //take the current timeStamp
    //and make a media file:
//make a new file directory inside the "sdcard" folder

    //if this "JCGCamera folder does not exist
    //make picture and save to a folder
    @JvmStatic
    val outputMediaFile: File?
        get() {
            //make a new file directory inside the "sdcard" folder
            val mediaStorageDir = File("/sdcard/", "WalkMyMind")

            //if this "JCGCamera folder does not exist
            if (!mediaStorageDir.exists()) {
                //if you cannot make this folder return
                if (!mediaStorageDir.mkdirs()) {
                    return null
                }
            }
            //take the current timeStamp
            val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss").format(Date())
            val mediaFile: File
            //and make a media file:
            mediaFile = File(mediaStorageDir.path + File.separator + "profilePic" + ".jpg")
            return mediaFile
        }

    /* Utility method to hide  soft keyboard */
    @JvmStatic
    fun hideSoftKeyboard(activity: Activity?) {
        val imm = activity?.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        val f = activity?.currentFocus
        if (null != f && null != f.windowToken && EditText::class.java.isAssignableFrom(f.javaClass)) {
            imm.hideSoftInputFromWindow(f.windowToken, 0)
        } else {
            activity.window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN)
        }
    }

    @JvmStatic
    fun dialogcomon(context: Context?, title: String?, msg: String?, onebutton: Boolean, buttonYES: String, alertEventInterface: AlertEventInterface) {
        // custom dialog
        val dialog = Dialog(context!!, R.style.Theme_Dialog)

        // dialog.setTitle("Title...");
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_common, null)
        dialog.setContentView(v)
        val txtCross = dialog.findViewById<View>(R.id.txtCross) as TextView
        val txt_title = dialog.findViewById<View>(R.id.txt_title) as TextView
        val txtMessage = dialog.findViewById<View>(R.id.txtMessage) as TextView
        val btnSubmit = dialog.findViewById<View>(R.id.btnSubmit) as Button
        val btnCancel = dialog.findViewById<View>(R.id.btnCancel) as Button
        txtMessage.text = msg
        txt_title.text = title
        if (!buttonYES.equals("", ignoreCase = true)) {
            btnSubmit.text = buttonYES
        }
        if (onebutton) {
            btnCancel.visibility = View.GONE
        } else {
            btnCancel.visibility = View.VISIBLE
        }
        btnSubmit.setOnClickListener {
            dialog.dismiss()
            alertEventInterface.yesListner()
        }
        btnCancel.setOnClickListener {
            dialog.dismiss()
            alertEventInterface.nesListner()
        }
        txtCross.setOnClickListener { alertEventInterface.nesListner() }
        dialog.show()
    }

    fun julianDate(julianDateStr: String): Long? {
        try {
            // Calcul date calendrier Gr?gorien ? partir du jour Julien ?ph?m?ride
            // Tous les calculs sont issus du livre de Jean MEEUS "Calcul astronomique"
            // Chapitre 3 de la soci?t? astronomique de France 3 rue Beethoven 75016 Paris
            // Tel 01 42 24 13 74
            // Valable pour les ann?es n?gatives et positives mais pas pour les jours Juliens n?gatifs
            var jd = julianDateStr.toDouble()
            val z: Double
            val f: Double
            var a: Double
            val b: Double
            val c: Double
            val d: Double
            val e: Double
            val m: Double
            var aux: Double
            val date = Date()
            jd += 0.5
            z = Math.floor(jd)
            f = jd - z
            if (z >= 2299161.0) {
                a = Math.floor((z - 1867216.25) / 36524.25)
                a = z + 1 + a - Math.floor(a / 4)
            } else {
                a = z
            }
            b = a + 1524
            c = Math.floor((b - 122.1) / 365.25)
            d = Math.floor(365.25 * c)
            e = Math.floor((b - d) / 30.6001)
            aux = b - d - Math.floor(30.6001 * e) + f
            val calendar: Calendar = GregorianCalendar()
            calendar.time = date
            calendar[Calendar.DAY_OF_MONTH] = aux.toInt()
            val hhd = aux - calendar[Calendar.DAY_OF_MONTH]
            aux = (aux - calendar[Calendar.DAY_OF_MONTH]) * 24
            calendar[Calendar.HOUR_OF_DAY] = aux.toInt()
            calendar[Calendar.MINUTE] = ((aux - calendar[Calendar.HOUR_OF_DAY]) * 60) as Int


            // Calcul secondes
            val mnd = 24 * hhd - calendar[Calendar.HOUR_OF_DAY]
            val ssd = 60 * mnd - calendar[Calendar.MINUTE]
            val ss = (60 * ssd).toInt()
            calendar[Calendar.SECOND] = ss
            m = if (e < 13.5) {
                e - 1
            } else {
                e - 13
            }
            // Se le resta uno al mes por el manejo de JAVA, donde los meses empiezan en 0.
            calendar[Calendar.MONTH] = m.toInt() - 1
            if (m > 2.5) {
                calendar[Calendar.YEAR] = (c - 4716).toInt()
            } else {
                calendar[Calendar.YEAR] = (c - 4715).toInt()
            }
            calendar[Calendar.YEAR] = 2020 //set static year unfortunately

//////
            /* try {

                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                Date date = sdf.parse(dateString);

                startDate = date.getTime();

            } catch (ParseException e) {
                e.printStackTrace();
            }*/
            //////

            //  SimpleDateFormat sdf=new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
            //SimpleDateFormat sdf=new SimpleDateFormat("MM/dd/yyyy");
            val sdf = SimpleDateFormat("1yyDDD")
            // sdf.setTimeZone(TimeZone.getTimeZone("UTC"));

            //System.out.println("Appnumber= "+appNumber+" TimeStamp="+timeStamp+" Julian Date="+julianDateStr+" Converted Date="+sdf.format(calendar.getTime()));
            return sdf.parse(sdf.format(calendar.time)).time /*sdf.format(calendar.getTime())*/
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }

    @JvmStatic
    fun generateRandomNo(min: Int, max: Int): Int {
        // System.out.println(random_int);
        return (Math.random() * (max - min + 1) + min).toInt()
    }

   /* @JvmStatic
    fun popBackAllStack(context: RegistrationActivity) {
        // android.app.FragmentManager fm = getFragmentManager();
        val fm = context.supportFragmentManager
        val count = fm.backStackEntryCount
        for (i in 0 until count) {
            fm.popBackStack()
        }
    }*/

    fun dialogFilter(context: Context, sortArr: Array<String?>, sortAlertEventInterface: SortAlertEventInterface) {
        // custom dialog
        val dialog = Dialog(context, R.style.Theme_Dialog)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_sort_view, null)
        dialog.setContentView(v)
        val txtCross = dialog.findViewById<View>(R.id.txtCross) as TextView
        val radioButton = arrayOfNulls<RadioButton>(1)
        val rdioGroup_sort = dialog.findViewById<View>(R.id.rdioGroup_sort) as RadioGroup
        val rb = arrayOfNulls<RadioButton>(sortArr.size)
        for (i in sortArr.indices) {
            rb[i] = RadioButton(context)
            rb[i]!!.layoutParams = RadioGroup.LayoutParams(RadioGroup.LayoutParams.MATCH_PARENT, RadioGroup.LayoutParams.WRAP_CONTENT)
            rb[i]!!.text = sortArr[i]
            rb[i]!!.id = i + 100
            rb[i]!!.setPadding(10, 10, 10, 10)
            rb[i]!!.setBackgroundResource(R.drawable.dashed_borde)
            rb[i]!!.setTextColor(Color.parseColor("#0452c7")) //R.color.colorPrimary
            rb[i]!!.setTypeface(rb[i]!!.typeface, Typeface.BOLD)
            rdioGroup_sort.addView(rb[i])
        }
        rdioGroup_sort.setOnCheckedChangeListener { radioGroup, checkecId ->
            radioButton[0] = radioGroup.findViewById<View>(checkecId) as RadioButton
            sortAlertEventInterface.OnCheckEdSortListner(radioButton[0])
            Handler().postDelayed({
                dialog.dismiss()
                //Do something after 100ms
            }, 400)
        }
        txtCross.setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    @JvmStatic
    fun dialogFilter1(context: Context?, sortArr: Array<String>, sortAlertEventInterface: SortAlertEventInterface1) {
        // custom dialog
        val dialog = Dialog(context!!, R.style.Theme_Dialog)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_sort_view1, null)
        dialog.setContentView(v)
        val txtCross = dialog.findViewById<View>(R.id.txtCross) as TextView
        val radioButton = arrayOfNulls<RadioButton>(1)
        val rdioGroup_sort = dialog.findViewById<View>(R.id.rdioGroup_sort) as LinearLayout
        val linearLayouts = arrayOfNulls<LinearLayout>(sortArr.size)
        val rb = arrayOfNulls<TextView>(sortArr.size)
        val sortbtn = arrayOfNulls<TextView>(2)
        val sorttext = arrayOf(Constant.ASC, Constant.DESC)
        for (i in sortArr.indices) {
            linearLayouts[i] = LinearLayout(context)
            val params = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
            // params.weight = 1;
            linearLayouts[i]!!.layoutParams = params
            linearLayouts[i]!!.id = i + 1
            linearLayouts[i]!!.orientation = LinearLayout.HORIZONTAL
            linearLayouts[i]!!.setPadding(10, 10, 10, 10)
            ////////
            val linearLayoutsweight = LinearLayout(context)
            //  LinearLayout.LayoutParams weightparams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT);
            // weightparams.weight = 2;
            linearLayoutsweight.id = i + 1000
            linearLayoutsweight.orientation = LinearLayout.HORIZONTAL
            linearLayoutsweight.setPadding(10, 10, 10, 10)


//            rb[i].setBackgroundResource(R.drawable.dashed_borde);
            rb[i] = TextView(context)
            val params1 = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT)
            params1.weight = 2f
            rb[i]!!.layoutParams = LinearLayout.LayoutParams(params1)
            linearLayoutsweight.layoutParams = params1
            rb[i]!!.text = sortArr[i]
            rb[i]!!.id = i + 10
            rb[i]!!.setPadding(10, 10, 10, 10)
            rb[i]!!.setBackgroundResource(R.drawable.dashed_borde)
            rb[i]!!.setTextColor(Color.parseColor("#0452c7")) //R.color.colorPrimary
            rb[i]!!.setTypeface(rb[i]!!.typeface, Typeface.BOLD)
            linearLayouts[i]!!.addView(rb[i])
            val txt_layout = arrayOfNulls<LinearLayout>(2)
            for (k in 0..1) {
                txt_layout[k] = LinearLayout(context)
                val btnparams1 = LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT)
                // btnparams1.weight = 2;
                txt_layout[k]!!.layoutParams = btnparams1
                txt_layout[k]!!.setBackgroundResource(R.drawable.btn_clk)
                sortbtn[k] = TextView(context)
                //sortbtn[k].setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
                sortbtn[k]!!.text = sorttext[k]
                val img = context.resources.getDrawable(R.drawable.sort)
                sortbtn[k]!!.setCompoundDrawablesWithIntrinsicBounds(img, null, null, null)
                sortbtn[k]!!.id = i + 100
                sortbtn[k]!!.setPadding(10, 10, 10, 10)
                //sortbtn[k].setBackgroundResource(R.drawable.sh_r_white);
                sortbtn[k]!!.setTextColor(context.resources.getColor(R.color.colorAccent)) //R.color.colorPrimary
                sortbtn[k]!!.setTypeface(sortbtn[k]!!.typeface, Typeface.BOLD)
                txt_layout[k]!!.addView(sortbtn[k])
                linearLayoutsweight.addView(txt_layout[k])
                txt_layout[k]!!.setOnClickListener {
                    sortAlertEventInterface.onCheckedSortListner(rb[i]!!.text.toString(), sortbtn[k]!!.text.toString())
                    Handler().postDelayed({
                        dialog.dismiss()
                        //Do something after 100ms
                    }, 400)
                }
            }
            linearLayouts[i]!!.addView(linearLayoutsweight)
            rdioGroup_sort.addView(linearLayouts[i])
        }
        txtCross.setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    @JvmStatic
    fun removeNumberTextInput(view: EditText) {
        view.filters = arrayOf(
                InputFilter { cs, start, end, spanned, SeardStart, dEnd ->
                    if (cs == "") { // for backspace
                        return@InputFilter cs
                    }
                    if (cs.toString().matches(Regex(ValidationRegex.NAME_REGEX))) {
                        cs
                    } else ""
                }
        )
    }

    @JvmStatic
    fun setTypeFace(context: Context, typefaceCount: FontSelection?, view: TextView) {
        when (typefaceCount) {
            FontSelection.openSans_Bold -> view.typeface = Typeface.createFromAsset(context.assets, "OpenSans-Bold.ttf")
            FontSelection.openSans_BoldItalic -> view.typeface = Typeface.createFromAsset(context.assets, "OpenSans-BoldItalic.ttf")
            FontSelection.openSans_ExtraBold -> view.typeface = Typeface.createFromAsset(context.assets, "OpenSans-ExtraBold.ttf")
            FontSelection.openSans_ExtraBoldItalic -> view.typeface = Typeface.createFromAsset(context.assets, "OpenSans-ExtraBoldItalic.ttf")
            FontSelection.openSans_Italic -> view.typeface = Typeface.createFromAsset(context.assets, "OpenSans-Italic.ttf")
            FontSelection.openSans_Light -> view.typeface = Typeface.createFromAsset(context.assets, "OpenSans-Light.ttf")
            FontSelection.openSans_LightItalic -> view.typeface = Typeface.createFromAsset(context.assets, "OpenSans-LightItalic.ttf")
            FontSelection.openSans_Regular -> view.typeface = Typeface.createFromAsset(context.assets, "OpenSans-Regular.ttf")
            FontSelection.openSans_SemiBold -> view.typeface = Typeface.createFromAsset(context.assets, "OpenSans-Semibold.ttf")
            FontSelection.openSans_SemiBoldItalic -> view.typeface = Typeface.createFromAsset(context.assets, "OpenSans-Semibolditalic.ttf")
			else -> {}
		}
    }

    @JvmStatic
    fun dialogPRSWorkFlowHistoryList(context: Context, historyResultDtos: List<PRSWorkFlowHistoryResultDto>) {
        // custom dialog
        val dialog = Dialog(context, R.style.Theme_Dialog)

        // dialog.setTitle("Title...");
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_workflow_history, null)
        dialog.setContentView(v)
        val recycleviewsearch = dialog.findViewById<View>(R.id.recycleviewsearch) as RecyclerView
        val txttitle = dialog.findViewById<View>(R.id.txttitle) as TextView
        val txtCross = dialog.findViewById<View>(R.id.txtCross) as TextView
        if (historyResultDtos.size > 0) {
            val listAdapter = PRSWorkFlowListAdapter(context, historyResultDtos)
            @SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
            recycleviewsearch.layoutManager = manager
            recycleviewsearch.adapter = listAdapter
        } else {
            recycleviewsearch.visibility = View.GONE
            txttitle.text = "Not Send for Approval"
        }
        txtCross.setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    @JvmStatic
    fun dialogWorkFlowHistoryList(context: Context?, historyResultDtos: List<WorkFlowHistoryResultDto>) {
        // custom dialog
        val dialog = Dialog(context!!, R.style.Theme_Dialog)

        // dialog.setTitle("Title...");
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_workflow_history, null)
        dialog.setContentView(v)
        val recycleviewsearch = dialog.findViewById<View>(R.id.recycleviewsearch) as RecyclerView
        val txttitle = dialog.findViewById<View>(R.id.txttitle) as TextView
        val txtCross = dialog.findViewById<View>(R.id.txtCross) as TextView
        if (historyResultDtos.size > 0) {
            val listAdapter = WorkFlowListAdapter(context, historyResultDtos)
            @SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
            recycleviewsearch.layoutManager = manager
            recycleviewsearch.adapter = listAdapter
        } else {
            recycleviewsearch.visibility = View.GONE
            txttitle.text = "Not Send for Approval"
        }
        txtCross.setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    @JvmStatic
    fun dialogVenderComparisionList(context: Context, venderComparisionResultDtos: List<VenderComparisionResultDto>) {
        // custom dialog
        val dialog = Dialog(context, R.style.Theme_Dialog)

        // dialog.setTitle("Title...");
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_vender_comparision, null)
        dialog.setContentView(v)
        val recycleviewsearch = dialog.findViewById<View>(R.id.recycleviewsearch) as RecyclerView
        val txttitle = dialog.findViewById<View>(R.id.txttitle) as TextView
        val txtCross = dialog.findViewById<View>(R.id.txtCross) as TextView
        if (venderComparisionResultDtos.size > 0) {
            val listAdapter = VenderComparisionListAdapter(context, venderComparisionResultDtos)
            @SuppressLint("WrongConstant") val manager = LinearLayoutManager(context, LinearLayout.VERTICAL, false)
            recycleviewsearch.layoutManager = manager
            recycleviewsearch.adapter = listAdapter
        } else {
            recycleviewsearch.visibility = View.GONE
            txttitle.text = "No Vendor Comparison has Created!"
        }
        txtCross.setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    private const val Attach = "Attachment"
    @JvmStatic
    fun dialogAnaxtureAttachment(context: Context?, viewPodto: ViewPodto?, viewRCDto: ViewRCDto?, eventListner: AttachmentEventListner?) {
        val dialog = Dialog(context!!, R.style.Theme_Dialog)
        val checkType = if (viewPodto != null) true else false
        dialog.setTitle("Title...")
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_attachment, null)
        dialog.setContentView(v)
        // set the custom dialog components - text, image and button
        val txtCross = dialog.findViewById<View>(R.id.txtCross) as TextView
        val txtannexture = dialog.findViewById<View>(R.id.txtannexture) as TextView
        val lblannexture = dialog.findViewById<View>(R.id.lblannexture) as TextView
        val lblAttachment = dialog.findViewById<View>(R.id.lblAttachment) as TextView
        val layoutAttachment = dialog.findViewById<View>(R.id.layoutAttachment) as LinearLayout
        val btnView_workflowHistory = dialog.findViewById<View>(R.id.btnView_workflowHistory) as TextView
        val btnvender_workflowHistory = dialog.findViewById<View>(R.id.btnvender_workflowHistory) as TextView
        val layout_vender_c = dialog.findViewById<View>(R.id.layout_vender_c) as LinearLayout
        val getId = if (viewPodto != null) viewPodto.searchResults[0].entityId.toString() + "" else viewRCDto?.searchResults?.get(0)?.entityId?.toString() + ""
        val attachments = if (viewPodto != null) viewPodto.searchResults[0].attachArray else viewRCDto?.searchResults?.get(0)?.attachArray
        if (attachments != null) {
            if (attachments.size > 0) {
                for (i in attachments.indices) {
                    val tv = TextView(context)
                    tv.text = attachments[i].name
                    tv.setPadding(5, 5, 5, 5)
                    tv.setTextColor(Color.BLUE)
                    layoutAttachment.addView(tv)
                    tv.setOnClickListener {
                        if (tv.text != "") {
                            eventListner?.onAttachmentEvent(attachments[i].src, "")
                        }
                    }
                }
            } else {
                lblAttachment.text = "No Attachment Found!"
            }
        }
        val uploadedTermsAnnexureFileName = if (viewPodto != null) viewPodto.searchResults[0].uploadedTermsAnnexureFileName else viewRCDto?.searchResults?.get(0)?.uploadedTermsAnnexureFileName
        try {
            btnView_workflowHistory.setOnClickListener {
                if (checkType) {
                    eventListner?.onViewWorkFlow(getId, "PO")
                } else {
                    eventListner?.onViewWorkFlow(getId, "RC")
                }
            }
            if (checkType) {
                layout_vender_c.visibility = View.VISIBLE
            } else {
                layout_vender_c.visibility = View.GONE
            }
            btnvender_workflowHistory.setOnClickListener { eventListner?.onVenderComparision(getId, "") }
            if (uploadedTermsAnnexureFileName != null) {
                txtannexture.text = getPDFname(uploadedTermsAnnexureFileName, "")
            } else {
                lblannexture.text = "No Annexure Found!"
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        txtannexture.setOnClickListener {
            if (txtannexture.text != "") {
                eventListner?.onAttachmentEvent(uploadedTermsAnnexureFileName, "")
            }
        }
        txtCross.setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    @JvmStatic
    fun dialogAnaxtureAttachment_new(context: Context?, viewPodto: SearchResult?, viewRCDto: RCViewSearchResult2?, eventListner: AttachmentEventListner) {
        val dialog = Dialog(context!!, R.style.Theme_Dialog)
        val checkType = if (viewPodto != null) true else false
        dialog.setTitle("Title...")
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val inflater = context?.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val v = inflater.inflate(R.layout.dialog_attachment, null)
        dialog.setContentView(v)
        // set the custom dialog components - text, image and button
        val txtCross = dialog.findViewById<View>(R.id.txtCross) as TextView
        val txtannexture = dialog.findViewById<View>(R.id.txtannexture) as TextView
        val lblannexture = dialog.findViewById<View>(R.id.lblannexture) as TextView
        val lblAttachment = dialog.findViewById<View>(R.id.lblAttachment) as TextView
        val btnView_workflowHistory = dialog.findViewById<View>(R.id.btnView_workflowHistory) as TextView
        val btnvender_workflowHistory = dialog.findViewById<View>(R.id.btnvender_workflowHistory) as TextView
        val layout_vender_c = dialog.findViewById<View>(R.id.layout_vender_c) as LinearLayout
        val layoutAttachment = dialog.findViewById<View>(R.id.layoutAttachment) as LinearLayout
        val getId = if (viewPodto != null) viewPodto.entityId.toString() + "" else viewRCDto?.entityId.toString() + ""
        val uploadedTermsAnnexureFileName = if (viewPodto != null) viewPodto.uploadedTermsAnnexureFileName else viewRCDto?.uploadedTermsAnnexureFileName
        val attachments = if (viewPodto != null) viewPodto.attachments else viewRCDto?.attachments
        if (attachments != null) {
            if (attachments.size > 0) {
                for (i in attachments.indices) {
                    val index = attachments[i].toString().lastIndexOf("/")
                    val filename = attachments[i].toString().substring(index + 1)
                    val tv = TextView(context)
                    tv.text = filename
                    tv.setPadding(5, 5, 5, 5)
                    tv.setTextColor(Color.BLUE)
                    layoutAttachment.addView(tv)
                    tv.setOnClickListener {
                        if (tv.text != "") {
                            dialog.dismiss()
                            val urtArr = ApiConstant.uRL.split(":").toTypedArray()
                            val fullurl = urtArr[0] + ":" + urtArr[1] + attachments[i]
                            eventListner.onAttachmentEvent(fullurl.trim { it <= ' ' }, "")
                        }
                    }
                }
            } else {
                lblAttachment.text = "No Attachment Found!"
            }
        } else {
            lblAttachment.text = "No Attachment Found!"
        }
        try {
            btnView_workflowHistory.visibility = View.GONE
            btnvender_workflowHistory.visibility = View.GONE
            btnView_workflowHistory.setOnClickListener { }
            if (checkType) {
                layout_vender_c.visibility = View.VISIBLE
            } else {
                layout_vender_c.visibility = View.GONE
            }
            btnvender_workflowHistory.setOnClickListener {
                // eventListner.onVenderComparision(getId,"");
            }
            if (uploadedTermsAnnexureFileName != null) {
                txtannexture.text = getPDFname(uploadedTermsAnnexureFileName, "")
            } else {
                lblannexture.text = "No Annexure Found!"
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        txtannexture.setOnClickListener {
            if (txtannexture.text != "") {
                dialog.dismiss()
                eventListner.onAttachmentEvent(uploadedTermsAnnexureFileName, "")
            }
        }
        txtCross.setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    private fun getPDFname(url: String, defaultFileName: String): String {
        var filename = defaultFileName
        val urlstr = url.split("//").toTypedArray()
        if (urlstr.size == 2) {
            val strArr = urlstr[1].split("/").toTypedArray()
            for (i in strArr.size - 1 downTo 0) {
                filename = strArr[i]
                break
            }
        } else if (urlstr.size == 3) {
            val strArr = urlstr[2].split("/").toTypedArray()
            for (i in strArr.size - 1 downTo 0) {
                filename = strArr[i]
                break
            }
        }
        return filename
    }

    @JvmStatic
    fun callLogin(context: Activity) {
        val i = Intent(context, LoginNewActivity::class.java)
        context.startActivity(i)
        context.finish()
    }

    @JvmStatic
    fun addSortToFilter(context: Context?, sortArr: Array<String>, selected: String, sortAlertEventInterface: SortAlertEventInterface1): FlexRadioGroup {
        val radioGridGroup = FlexRadioGroup(context)
        val rgp: FlexboxLayout.LayoutParams = FlexboxLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT)
        radioGridGroup.layoutParams = rgp
        radioGridGroup.flexWrap = FlexWrap.WRAP
        radioGridGroup.alignItems = AlignItems.FLEX_START
        val rb = arrayOfNulls<RadioButton>(sortArr.size)
        for (i in sortArr.indices) {
            rb[i] = RadioButton(context)
            rb[i]!!.text = sortArr[i]
            rb[i]!!.gravity = Gravity.CENTER_VERTICAL
            rb[i]!!.id = View.generateViewId()
            rb[i]!!.setPadding(10, 10, 10, 10)
            rb[i]!!.textSize = 13f
            rb[i]!!.setTextColor(context?.resources!!.getColor(R.color.primary_text)) //R.color.colorPrimary
            rb[i]!!.setTypeface(rb[i]!!.typeface, Typeface.BOLD)
            if (selected.equals(sortArr[i], ignoreCase = true)) {
                rb[i]!!.isChecked = true
            } else if (selected.equals("", ignoreCase = true)) {
                rb[0]!!.isChecked = true
            }
            radioGridGroup.addView(rb[i])
        }
        radioGridGroup.setOnCheckedChangeListener { group: FlexRadioGroup?, checkedId: Int ->
            val checkedRadioButton = radioGridGroup.findViewById<View>(checkedId) as RadioButton
            sortAlertEventInterface.onCheckedSortListner(checkedRadioButton.text.toString(), Constant.ASC)
        }
        return radioGridGroup
    }

    fun stringTimeTolong(dateString: String?): Long? {
        var startDate: Long = 0
        try {
            if (dateString != null) {
                val sdf = SimpleDateFormat("dd/MM/yyyy")
                val date = sdf.parse(dateString)
                startDate = date.time
            }
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return startDate
    }
}

class Generic<T : Any>(val klass: Class<T>) {
    companion object {
        inline operator fun <reified T : Any>invoke() = Generic(T::class.java)
    }

    fun checkType(t: Any) {
        when {
            klass.isAssignableFrom(t.javaClass) -> println("Correct type")
            else -> println("Wrong type")
        }

    }
}