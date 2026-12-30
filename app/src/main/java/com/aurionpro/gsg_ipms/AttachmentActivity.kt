package com.aurionpro.gsg_ipms

import android.Manifest
import android.annotation.SuppressLint
import android.annotation.TargetApi
import android.app.Activity
import android.app.AlertDialog
import android.app.DownloadManager
import android.app.ProgressDialog
import android.content.*
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.text.TextUtils
import android.util.Log
import android.view.View
import android.webkit.*
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.app.ActivityCompat
import androidx.core.content.FileProvider
import com.aurionpro.gsg_ipms.AttachmentActivity
import com.aurionpro.gsg_ipms.utility.Utility.isConnectingToInternet
import com.aurionpro.gsg_ipms.utility.Validate.notEmpty
import java.io.File

class AttachmentActivity : AppCompatActivity() {
    private var txttitle: TextView? = null
    var context: Context? = null
    var back: AppCompatImageView? = null
    var progressDialog: ProgressDialog? = null
    var download: AppCompatImageView? = null
    var redirectUrl = ""
    var url = ""
    var first = ""

    //private Button button;
    private var webView: WebView? = null
    private var dm1: DownloadManager? = null
    var openURL = ""
    private var isLoadingPdfUrl = false
    private var urlextension: String? = null
    //broadcast
    private val receiver: BroadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val action = intent.action
            if (DownloadManager.ACTION_DOWNLOAD_COMPLETE == action) {
                Log.d(TAG, "onReceive() returned: $action")
                //   view()
                progressDialog!!.dismiss()
                view(destinationUri1, this@AttachmentActivity)
                // TODO: 2016-10-12
            }
        }
    }

    @SuppressLint("UnspecifiedRegisterReceiverFlag")
    public override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.show_web_view)
        context = this@AttachmentActivity
        sowweb = this
        download = findViewById<View>(R.id.download) as AppCompatImageView
        webView = findViewById<View>(R.id.webView1) as WebView
        back = findViewById<View>(R.id.back) as AppCompatImageView
        txttitle = findViewById<View>(R.id.txttitle) as TextView
        dm1 = this.getSystemService(DOWNLOAD_SERVICE) as DownloadManager
        txttitle!!.text = "View Attachment"
       // registerReceiver(receiver, IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE))
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(
                receiver,
                IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE),
                //Context.RECEIVER_NOT_EXPORTED
                Context.RECEIVER_EXPORTED
            )
        } else {
            registerReceiver(
                receiver,
                IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE)
            )
        }
        back!!.setOnClickListener {
            try {
                /*if (progressDialog != null)
					{
						progressDialog.dismiss();
					}*/
                if (webView != null) {
                    webView!!.stopLoading()
                }
            } catch (e: Exception) {
            }
            finish()
        }
        download!!.setOnClickListener { methodDownloadFile(context) }

        webView!!.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            allowFileAccess = false
            allowContentAccess = true
            builtInZoomControls = true
            displayZoomControls = false
        }
        webView!!.scrollBarStyle = WebView.SCROLLBARS_OUTSIDE_OVERLAY
        webView!!.settings.allowFileAccess = true
        webView!!.settings.pluginState = WebSettings.PluginState.ON
        webView!!.webViewClient = Callback(context)
        openURL = intent.getStringExtra("URL").toString()
        Log.e("URL ATTACHMENT ACTIVITY",openURL);
        redirectUrl = openURL
        isLoadingPdfUrl = isPdfUrl(openURL)
        urlextension = UrlExtension(openURL)
        if (urlextension == PDF_EXTENSION) { //only pdf extendion call
           //openURL = "https://docs.google.com/gview?embedded=true&url=$openURL"

//            val viewerUrl = Uri.parse("https://docs.google.com/gview")
//                .buildUpon()
//                .appendQueryParameter("embedded", "true")
//                .appendQueryParameter("url", openURL)
//                .build()
//                .toString()

//            openURL = Uri.parse("https://docs.google.com/gview")
//                .buildUpon()
//                .appendQueryParameter("embedded", "true")
//                .appendQueryParameter("url", openURL)
//                .build()
//                .toString()

//            openURL = Uri.parse("https://docs.google.com/viewerng/viewer")
//                .buildUpon()
//                .appendQueryParameter("url", openURL)
//                .appendQueryParameter("embedded", "true")
//                .build()
//                .toString()

//            showProgressDialogstart()
//            loadUrlWithWebView(viewerUrl)

            openPdfDirectly(openURL)
        } else if (urlextension == PNG_EXTENSION || urlextension == JPG_EXTENSION || urlextension == JPEG_EXTENSION) { //only pdf extendion call
            //openURL= "http://docs.google.com/gview?embedded=true&url=" + openURL;
            webView!!.settings.builtInZoomControls = true
            showProgressDialogstart()
            loadUrlWithWebView(openURL)
        } else { ///rest extension call this method
            methodDownloadFile(context)
        }
        /*else if(urlextension.equals(MSG_EXTENSION)){

		 		methodDownloadFile(context);
		 }
         else if(urlextension.equals(DOC_EXTENSION)){

             methodDownloadFile(context);
         }
         else if(urlextension.equals(DOCX_EXTENSION)){

             methodDownloadFile(context);
         }*/

        /*if(isLoadingPdfUrl) {

		}*/

        //download.setVisibility(View.VISIBLE);
    }

    private fun openPdfDirectly(pdfUrl: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(
                    Uri.parse(pdfUrl),
                    "application/pdf"
                )
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }

            startActivity(Intent.createChooser(intent, "Open PDF"))
            finish()

        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                this,
                "No PDF application installed",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
    //function to view pdf file
    fun view(filePath: File?, context: Context) {
        //mimetype =
        val extension = MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(filePath).toString())
        val mimetype = "application/vnd.ms-outlook" //android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension); // extension is msg
        val path = Uri.fromFile(filePath)
        val pdfIntent = Intent(Intent.ACTION_VIEW)
        pdfIntent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        val apkURI = FileProvider.getUriForFile(context, context.applicationContext.packageName + ".provider",
                filePath!!)
        if (urlextension == PDF_EXTENSION) {
            pdfIntent.setDataAndType(apkURI, "application/pdf")
        } else if (urlextension == MSG_EXTENSION) {
            pdfIntent.setDataAndType(apkURI, "application/vnd.ms-outlook")
        } else if (urlextension == DOC_EXTENSION) {
            pdfIntent.setDataAndType(apkURI, "application/msword")
        } else if (urlextension == DOCX_EXTENSION) {
            pdfIntent.setDataAndType(apkURI, "application/vnd.openxmlformats-officedocument.wordprocessingml.document")
        } else if (urlextension == EXCEL_EXTENSION) {
            pdfIntent.setDataAndType(apkURI, "application/vnd.ms-excel")
        } else if (urlextension == EXCELX_EXTENSION) {
            pdfIntent.setDataAndType(apkURI, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet") //"", // .xls & .xlsx
        }
        pdfIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        try {
            context.startActivity(pdfIntent)
            //if(!(urlextension.equals(PDF_EXTENSION))){
            finish()
            //}
        } catch (e: ActivityNotFoundException) {
            e.printStackTrace()
            Toast.makeText(context, "No Application available to view this file", Toast.LENGTH_SHORT).show()
        }
    }

    /*public void view(File filePath, Context context)
	{
		Uri path = Uri.fromFile(filePath);
		Intent pdfIntent = new Intent(Intent.ACTION_VIEW);
		pdfIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
		Uri apkURI = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider",
				filePath);
		pdfIntent.setDataAndType(apkURI, "application/text");
		pdfIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

       try
		{
			context.startActivity(pdfIntent);
		}
		catch (ActivityNotFoundException e)
		{
			e.printStackTrace();
			Toast.makeText(context, "No Application available to view PDF", Toast.LENGTH_SHORT).show();
		}
	}*/
    private fun methodDownloadFile(v: Context?) {
        if (isConnectingToInternet(context)) {
            progressDialog = ProgressDialog(this@AttachmentActivity)
            progressDialog!!.setTitle("Preparing for Download, this may take a while")
            progressDialog!!.setCanceledOnTouchOutside(true)
            progressDialog!!.show()
            Thread { downloadFileInTask1(v!!, redirectUrl) }.start()
        } else {
            showErrorPopup(context, "No Network", "Please check the internet connection")
        }
    }

    private fun showErrorPopup(context: Context?, title: String, message: String) {
        try {
            val mAlertDialog: AlertDialog
            val builder = AlertDialog.Builder(context, AlertDialog.THEME_HOLO_LIGHT)
            builder.setTitle(title).setMessage(message).setCancelable(false).setPositiveButton("OK"
            ) { dialog, id -> dialog.dismiss() }
            mAlertDialog = builder.create()
            mAlertDialog.show()
        } catch (e: Exception) {
        }
    }

    private fun downloadFileInTask1(v: Context, url: String) {
        // url ="file:///storage/emulated/0/Android/data/com.biotech.biotechvision/files/test_invoice1.pdf";
        require(!TextUtils.isEmpty(url)) { "url cannot be empty or null" }

        //url = Environment.getExternalStorageDirectory().toString() + "/SRL/" + "Report/";

        // when redirecting from hashed url and found headerField "Content-Disposition"
        val resolvedFile = getPDFname(url, "unknown_file") //resolveFile(url, "unknown_file");
        //  url = url+resolvedFile;
        val request1 = DownloadManager.Request(Uri.parse(url))
        request1.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
        if (isExternalStorageWritable) {
            val file = File(v.getExternalFilesDir(null), resolvedFile)
            val destinationUri = Uri.fromFile(file)
            destinationUri1 = file
            request1.setMimeType("application/pdf")
            request1.setDestinationUri(destinationUri)
            dm1!!.enqueue(request1)
        }
    }

    val isExternalStorageWritable: Boolean
        get() {
            val state = Environment.getExternalStorageState()
            return Environment.MEDIA_MOUNTED == state
        }

    private inner class Callback(private val mContext: Context?) : WebViewClient() {
        private val mWebView: WebView? = null
        private val mProgressDialog: ProgressDialog? = null
        @TargetApi(Build.VERSION_CODES.N)
        override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
            return handleUrl(webView, url)
        }

        override fun onReceivedError(webView: WebView, errorCode: Int, description: String, failingUrl: String) {
            dismissProgressDialogstart()
            handleError(webView, errorCode, description, failingUrl)
        }

        @TargetApi(Build.VERSION_CODES.N)
        override fun shouldOverrideUrlLoading(webView: WebView, request: WebResourceRequest): Boolean {
            val uri = request.url
            return handleUrl(webView, uri.toString())
        }

        override fun onPageFinished(view: WebView, url: String) {
            if (notEmpty(redirectUrl) && openURL.contains("http://docs.google.com/gview?embedded=true&url=")) {
                download!!.visibility = View.VISIBLE
            }
            dismissProgressDialogstart()
        }

        private fun handleUrl(webView: WebView?, url: String): Boolean {
            if (!isLoadingPdfUrl && isPdfUrl(url)) {
                //redirectUrl = url;
                webView!!.stopLoading()

                //	final String pdfUrl = PDF_VIEWER_URL + url;
                Handler().postDelayed({ loadUrl(url) }, 300)
                return true
            }

            // Returning false means that you are going to load this url in the webView itself
            return false
        }

        fun loadUrl(url: String) {
            webView!!.stopLoading()
            isLoadingPdfUrl = isPdfUrl(url)
            if (isLoadingPdfUrl) {
                webView!!.clearHistory()
            }
            webView!!.loadUrl(url)
        }

        private fun handleError(webView: WebView, errorCode: Int, description: String,
                                failingUrl: String) {
            Log.e(TAG, "Error: $description")
        }


    }

    private fun getPDFname(url: String, defaultFileName: String): String {
        var filename = defaultFileName
        val urlstr = url.split("//").toTypedArray()
        if (urlstr.size == 2) {
            val strArr = urlstr[1].split("/").toTypedArray()
            //  for (int i = 0; i < strArr.length; i++)
            for (i in strArr.size - 1 downTo 0) {
                if (strArr[i].endsWith(".svg") || strArr[i].endsWith(".msg") || strArr[i].endsWith(".pdf") || strArr[i].endsWith(".png") || strArr[i].endsWith(".jpg") || strArr[i].endsWith(".jpeg") || strArr[i].endsWith(".doc") || strArr[i].endsWith(".docx")) {
                    filename = strArr[i]
                    break
                }
            }
        } else if (urlstr.size == 3) {
            val strArr = urlstr[2].split("/").toTypedArray()
            for (i in strArr.size - 1 downTo 0) {
                if (strArr[i].endsWith(".svg") || strArr[i].endsWith(".msg") || strArr[i].endsWith(".pdf") || strArr[i].endsWith(".png") || strArr[i].endsWith(".jpg") || strArr[i].endsWith(".jpeg") || strArr[i].endsWith(".doc") || strArr[i].endsWith(".docx")) {
                    filename = strArr[i]
                    break
                }
            }
        }
        return filename
    }

    private fun isPdfUrl(url: String): Boolean {
        var url = url
        try {
            url = url.trim { it <= ' ' }
            val pdfWord = url.substring(url.lastIndexOf(PDF_EXTENSION))
            return pdfWord.equals(PDF_EXTENSION, ignoreCase = true)
        } catch (e: Exception) {
        }
        return false
    }

    private fun UrlExtension(url: String): String {
        var url = url
        var lastWord: String? = null
        try {
            url = url.trim { it <= ' ' }
            lastWord = url.substring(url.lastIndexOf(".") + 1) //get extension without  dot
        } catch (e: Exception) {
        }
        return ".$lastWord"
    }

    override fun onBackPressed() {
        try {
            /*if (progressDialog != null)
			{
				progressDialog.dismiss();
			}*/
            if (webView != null) {
                webView!!.stopLoading()
            }
        } catch (e: Exception) {
        }
        super.onBackPressed()
    }

    fun loadUrlWithWebView(url: String?) {
		url?.let { webView!!.loadUrl(it) }
    }

    private fun showProgressDialogstart() {
        /*this.runOnUiThread(new Runnable()
		{
			@Override
			public void run()
			{*/
        dismissProgressDialogstart()
        progressDialog = ProgressDialog(this@AttachmentActivity)
        progressDialog!!.setTitle("Loading....")
        progressDialog!!.setCanceledOnTouchOutside(true)
        progressDialog!!.show()
        /*}
		});*/
    }

    private fun dismissProgressDialogstart() {
        /*this.runOnUiThread(new Runnable()
		{
			@Override
			public void run()
			{*/
        if (progressDialog != null && progressDialog!!.isShowing) {
            progressDialog!!.dismiss()
            progressDialog = null
        }
        /*}
		});*/
    }

    private fun downloadPDF(url: String) {
        try {
            val servicestring = DOWNLOAD_SERVICE
            val downloadmanager: DownloadManager
            downloadmanager = getSystemService(servicestring) as DownloadManager
            val uri = Uri.parse(url.trim { it <= ' ' })
            val request = DownloadManager.Request(uri)
            val reference = downloadmanager.enqueue(request)
            request.setDestinationInExternalFilesDir(applicationContext, null, "sample.pdf")
            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            Handler().postDelayed({ Toast.makeText(this@AttachmentActivity, "Downloading completed!", Toast.LENGTH_SHORT).show() }, 4000)
        } catch (e: Exception) {
        }
    }

    private fun checkWtirePermissionGranted(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                Log.v(TAG, "Permission is granted")
                //File write logic here
                true
            } else {
                Log.v(TAG, "Permission is revoked")
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE), 1)
                false
            }
        } else { //permission is automatically granted on sdk<23 upon installation
            Log.v(TAG, "Permission is granted")
            true
        }
    }

    /*private String getPDFname(String url, String defaultFileName)
	{
		String filename = defaultFileName;
		String[] strArr = url.split("//")[1].toString().split("/");
		for (int i = 0; i < strArr.length; i++)
		{
			if (strArr[i].endsWith(".pdf"))
			{
				filename = strArr[i];
			}
		}
		return filename;
	}
*/
    override fun onPause() {
        super.onPause()
        unregisterReceiver(receiver)
    } /*private class DownloadFile extends AsyncTask<String, Void, Void>
	{

		@Override
		protected Void doInBackground(String... strings)
		{
			String fileUrl = strings[0]; // -> http://maven.apache.org/maven-1.x/maven.pdf
			String fileName = strings[1]; // -> maven.pdf
			String extStorageDirectory = Environment.getExternalStorageDirectory().toString();
			File folder = new File(extStorageDirectory, Constant.address1);
			folder.mkdir();

			File pdfFile = new File(folder, fileName);

			try
			{
				pdfFile.createNewFile();
			}
			catch (IOException e)
			{
				e.printStackTrace();
			}
			FileDownloader.downloadFile(fileUrl, pdfFile);
			return null;
		}
	}*/

    /*public class DownAsyncTask extends AsyncTask<String, Integer, Void>
	{

		private static final int MEGABYTE = 1024 * 1024;
		ProgressDialog pd;
		boolean responseflag = false;
		int i = 0;

		String fileName = "";

		Context mContext;

		String mURL;

		public DownAsyncTask(Context context, String url)
		{
			mContext = context;
			mURL = url;
		}

		@Override
		protected void onPreExecute()
		{
			// TODO Auto-generated method stub
			pd = new ProgressDialog(context);
			pd.setMessage("Preparing for Download, this may take a while.");

			pd.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
			pd.setIndeterminate(false);
			pd.setProgress(0);
			pd.setMax(100);
			pd.setCancelable(false);
			pd.show();
		}

		@Override
		protected Void doInBackground(String... params)
		{
			// TODO Auto-generated method stub
			//  if(checkWtirePermissionGranted()) {
			downloadFileInTask1(mContext, mURL);

			return null;
		}

		@Override
		protected void onPostExecute(Void result)
		{
			// TODO Auto-generated method stub
			try
			{
				pd.dismiss();

			}
			catch (Exception e)
			{

			}
		}

		@Override
		protected void onProgressUpdate(Integer... values)
		{
			// TODO Auto-generated method stub
			System.out.println("totalSize " + i);
			i++;
			pd.setProgress(values[0]);

		}
	}
*/
    /*private class DownloadFile11 extends AsyncTask<String, Void, Void>
	{
		private ProgressDialog pDialog;

		private void showpDialog()
		{
			if (!pDialog.isShowing())
				pDialog.show();
		}

		private void hidepDialog()
		{
			if (pDialog.isShowing())
				pDialog.dismiss();
		}

		@Override
		protected void onPreExecute()
		{
			super.onPreExecute();
			pDialog = new ProgressDialog(ShowWebView.this);
			pDialog.setMessage("Please wait...");
			pDialog.setCancelable(false);
			showpDialog();
		}

		@Override
		protected Void doInBackground(String... strings)
		{

			String fileUrl = strings[0];
			// -> https://letuscsolutions.files.wordpress.com/2015/07/five-point-someone-chetan-bhagat_ebook.pdf
			String fileName = strings[1];
			// ->five-point-someone-chetan-bhagat_ebook.pdf
			String extStorageDirectory = Environment.getExternalStorageDirectory().toString();
			File folder = new File(extStorageDirectory, "PDF DOWNLOAD");
			folder.mkdir();

			File pdfFile = new File(folder, fileName);

			try
			{
				pdfFile.createNewFile();
			}
			catch (IOException e)
			{
				e.printStackTrace();
			}
			FileDownloader.downloadFile(fileUrl, pdfFile);
			return null;

		}

		@Override
		protected void onPostExecute(Void aVoid)
		{
			super.onPostExecute(aVoid);
			hidepDialog();
			Toast.makeText(getApplicationContext(), "Download PDf successfully", Toast.LENGTH_SHORT).show();

			Log.d("Download complete", "----------");
		}
	}*/
    companion object {
        private const val TAG = "ShowWebView"
        var sowweb: Activity? = null
        var destinationUri1: File? = null
        private const val PDF_EXTENSION = ".pdf"
        private const val MSG_EXTENSION = ".msg"
        private const val DOC_EXTENSION = ".doc"
        private const val DOCX_EXTENSION = ".docx"
        private const val EXCEL_EXTENSION = ".xls"
        private const val EXCELX_EXTENSION = ".xlsx"
        private const val PNG_EXTENSION = ".png"
        private const val JPEG_EXTENSION = ".jpeg"
        private const val JPG_EXTENSION = ".jpg"
        private const val PDF_VIEWER_URL = "http://docs.google.com/gview?embedded=true&url="
    }

    override fun onDestroy() {
        super.onDestroy()

        try {
            unregisterReceiver(receiver)
        } catch (e: IllegalArgumentException) {
            e.printStackTrace()
        }
    }
}