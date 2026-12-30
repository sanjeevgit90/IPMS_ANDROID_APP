package com.aurionpro.gsg_ipms.network.network1.fileupload

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.android.volley.*
import com.android.volley.toolbox.Volley
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.constant.ApiConstant
import com.aurionpro.gsg_ipms.network.network1.fileupload.UploadFileActivity
import org.json.JSONException
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.util.*

class UploadFileActivity : AppCompatActivity() {
    private var bitmap: Bitmap? = null
    private var filePath: String? = null
    var imageView: ImageView? = null
    var textView: TextView? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_upload_file)
        //initializing views
        imageView = findViewById(R.id.imageView)
        textView = findViewById(R.id.textview)

        //adding click listener to button
        findViewById<View>(R.id.buttonUploadImage).setOnClickListener {
            if (ContextCompat.checkSelfPermission(applicationContext,
                            Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED && ContextCompat.checkSelfPermission(applicationContext,
                            Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                if (ActivityCompat.shouldShowRequestPermissionRationale(this@UploadFileActivity,
                                Manifest.permission.WRITE_EXTERNAL_STORAGE) && ActivityCompat.shouldShowRequestPermissionRationale(this@UploadFileActivity,
                                Manifest.permission.READ_EXTERNAL_STORAGE)) {
                } else {
                    ActivityCompat.requestPermissions(this@UploadFileActivity, arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE),
                            REQUEST_PERMISSIONS)
                }
            } else {
                Log.e("Else", "Else")
                showFileChooser()
            }
        }
    }

    private fun showFileChooser() {
        val intent = Intent()
        intent.type = "image/*"
        intent.action = Intent.ACTION_GET_CONTENT
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.data != null) {
            val picUri = data.data
            filePath = getPath(picUri)
            if (filePath != null) {
                try {
                    textView!!.text = "File Selected"
                    Log.d("filePath", filePath.toString())
                    bitmap = MediaStore.Images.Media.getBitmap(contentResolver, picUri)
                    uploadBitmap(bitmap)
                    imageView!!.setImageBitmap(bitmap)
                } catch (e: IOException) {
                    e.printStackTrace()
                }
            } else {
                Toast.makeText(
                        this@UploadFileActivity, "no image selected",
                        Toast.LENGTH_LONG).show()
            }
        }
    }

    fun getPath(uri: Uri?): String {
        var cursor = contentResolver.query(uri!!, null, null, null, null)
        cursor!!.moveToFirst()
        var document_id = cursor.getString(0)
        document_id = document_id.substring(document_id.lastIndexOf(":") + 1)
        cursor.close()
        cursor = contentResolver.query(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                null, MediaStore.Images.Media._ID + " = ? ", arrayOf(document_id), null)
        cursor!!.moveToFirst()
        val path = cursor.getString(cursor.getColumnIndex(MediaStore.Images.Media.DATA))
        cursor.close()
        return path
    }

    fun getFileDataFromDrawable(bitmap: Bitmap?): ByteArray {
        val byteArrayOutputStream = ByteArrayOutputStream()
        bitmap!!.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream)
        return byteArrayOutputStream.toByteArray()
    }

    private fun uploadBitmap(bitmap: Bitmap?) {
        val requestUrl = ApiConstant.ticketcaptureImg
        val volleyMultipartRequest: VolleyMultipartRequest = object : VolleyMultipartRequest(Method.POST, requestUrl /*ROOT_URL*/,
                Response.Listener { response ->
                    try {
                        val obj = JSONObject(String(response.data))
                        //   {"fileName":"5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","filePath":"\/uploadFile\/ticktaskupload\/5d43a348-5db3-44c2-aeee-3b16ead086a5-1598429818224.png","status":"SUCCESS"}
                        Toast.makeText(applicationContext, obj.getString("message"), Toast.LENGTH_SHORT).show()
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }
                },
                Response.ErrorListener { error ->
                    Toast.makeText(applicationContext, error.message, Toast.LENGTH_LONG).show()
                    Log.e("GotError", "" + error.message)
                }) {
            protected override val byteData: Map<String, DataPart>?
                protected get() {
                    val params: MutableMap<String, DataPart> = HashMap()
                    val imagename = System.currentTimeMillis()
                    params["file"] = DataPart("$imagename.png", getFileDataFromDrawable(bitmap))
                    return params
                }
        }

        //adding the request to volley
        Volley.newRequestQueue(this).add(volleyMultipartRequest)
    }

    companion object {
        private const val ROOT_URL = "http://seoforworld.com/api/v1/file-upload.php"
        private const val REQUEST_PERMISSIONS = 100
        private const val PICK_IMAGE_REQUEST = 1
    }
}