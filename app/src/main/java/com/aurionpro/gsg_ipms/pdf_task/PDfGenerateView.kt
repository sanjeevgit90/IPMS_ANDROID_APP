package com.aurionpro.gsg_ipms.pdf_task

import android.Manifest.permission
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.view.View
import android.webkit.WebView
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.pdf_task.PDfGenerateView
import java.io.File
import java.io.FileNotFoundException
import java.io.IOException

class PDfGenerateView : AppCompatActivity() {
    private var btnpdf: Button? = null
    private var btnread: Button? = null
    var productListAllPDF: ProductListAllPDF? = null
    private val pdfname = "myname2"
    var isCreated = false
    private var context: Context? = null
    private var webview: WebView? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pdf_generate_view)
        populateAutoComplete()
        //  productListAllPDF = new ProductListAllPDF(null);


// To retrieve object in second Activity

//        ViewPodto obj = (ViewPodto) getIntent().getExtras().getParcelable("MyClass");
        context = this
        btnpdf = findViewById<View>(R.id.btnpdf) as Button
        btnread = findViewById<View>(R.id.btnread) as Button
        webview = findViewById<View>(R.id.webview) as WebView
        btnpdf!!.setOnClickListener {
            // writeMassage(view);
            // viewPdf();
            //  isCreated = ProductListAllPDF.getInstance().createPDF1(PDfGenerateView.this,pdfname);
            if (isCreated) {
                // readP(view);
                viewPdf()
            }
        }
        btnread!!.setOnClickListener {
            // readMassage(view);
        }
    }

    fun writeMassage(view: View?) {
        val msg = "hellow sachin "
        val file_name = "hello_file"
        try {
            val fileOutputStream = openFileOutput(file_name, MODE_PRIVATE)
            fileOutputStream.write(msg.toByteArray())
            fileOutputStream.close()
            Toast.makeText(applicationContext, "Massage save ", Toast.LENGTH_LONG).show()
        } catch (ex: FileNotFoundException) {
        } catch (e: IOException) {
///data/user/0/com.aurionpro.gsg_ipms/files/hello_file
        }
    }

    /*  public void readMassage(View view) {
        String msg;
        String file_name = "hello_file";
        try {
            FileInputStream fileInputStream = openFileInput(file_name);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuffer stringBuffer = new StringBuffer();
            while ((msg = bufferedReader.readLine()) != null) {
                stringBuffer.append(msg);
            }
///data/user/0/com.aurionpro.gsg_ipms/files/hello_file
            Toast.makeText(getApplicationContext(), "Read file :" + stringBuffer, Toast.LENGTH_LONG).show();
        } catch (FileNotFoundException ex) {
            Log.v("dfd", "err" + ex);
        } catch (IOException e) {
            Log.v("dfd", "err" + e);
        }
    }
    public void readP(View view) {
        String msg;
        String file_name = "pdfname.pdf";
        try {
            FileInputStream fileInputStream = context.openFileInput(file_name);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuffer stringBuffer = new StringBuffer();
            while ((msg = bufferedReader.readLine()) != null) {
                stringBuffer.append(msg);
            }
///data/user/0/com.aurionpro.gsg_ipms/files/hello_file
            Toast.makeText(getApplicationContext(), "Read file :" + stringBuffer, Toast.LENGTH_LONG).show();
        } catch (FileNotFoundException ex) {
            Log.v("dfd", "err" + ex);
        } catch (IOException e) {
            Log.v("dfd", "err" + e);
        }
    }*/
    fun getPrivateAlbumStorageDir(context: Context, albumName: String?): File? {
        // Get the directory for the app's private pictures directory.
        var file: File? = null
        try {
            file = File(context.getExternalFilesDir(
                    Environment.DIRECTORY_DOWNLOADS), albumName)
            if (!file.mkdirs()) {
                Log.e("file", "Directory not created")
            }
        } catch (e: Exception) {
            Log.v("fd", e.message.toString())
        }
        return file
    }

    private fun viewPdf() {
        try {
            val dir = Environment.getExternalStorageDirectory().absolutePath + "/ss1"
            // File dir = new File( context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss");
            //File dir = new File(context.getDir(Environment.DIRECTORY_DOCUMENTS , Context.MODE_PRIVATE), "ss");
            val myFile = File(dir, "$pdfname.pdf")
            val intent = Intent(Intent.ACTION_VIEW)
            val apkURI = FileProvider.getUriForFile(this@PDfGenerateView, this@PDfGenerateView.applicationContext.packageName + ".provider", file1!! /*myFile*/)
            intent.setDataAndType(apkURI, "application/pdf")
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
            startActivity(intent)
        } catch (e: Exception) {
            Log.v("error", e.message.toString())
            //java.lang.IllegalArgumentException: Failed to find configured root that contains /data/data/com.aurionpro.gsg_ipms/app_Pictures/SIAS/REPORT_PRODUCT/myname1.pdf
        }
    }

    private fun populateAutoComplete() {
        if (!mayRequestContacts()) {
            return
        }

        // getLoaderManager().initLoader(0, null, this);
    }

    private fun mayRequestContacts(): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
            return true
        }
        if (checkSelfPermission(permission.READ_CONTACTS) == PackageManager.PERMISSION_GRANTED) {
            return true
        }
        if (shouldShowRequestPermissionRationale(permission.WRITE_EXTERNAL_STORAGE)) {
            /* Snackbar.make(mEmailView, R.string.permission_rationale, Snackbar.LENGTH_INDEFINITE)
                    .setAction(android.R.string.ok, new View.OnClickListener() {
                        @Override
                        @TargetApi(Build.VERSION_CODES.M)
                        public void onClick(View v) {
                            requestPermissions(new String[]{READ_CONTACTS}, REQUEST_READ_STORAGE);
                        }
                    });*/
        } else {
            requestPermissions(arrayOf(permission.WRITE_EXTERNAL_STORAGE, permission.READ_EXTERNAL_STORAGE), REQUEST_WRITE_STORAGE)
        }
        return false
    }

    /**
     * Callback received when a permissions request has been completed.
     */
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>,
                                            grantResults: IntArray) {
        if (requestCode == REQUEST_WRITE_STORAGE) {
            if (grantResults.size == 1 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                populateAutoComplete()
            }
        }
    }

    companion object {
        private const val REQUEST_READ_STORAGE = 0
        private const val REQUEST_WRITE_STORAGE = 1
        var file1: File? = null
    }
}