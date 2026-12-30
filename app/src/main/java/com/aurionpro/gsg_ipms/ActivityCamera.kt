package com.aurionpro.gsg_ipms

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.hardware.Camera
import android.hardware.Camera.CameraInfo
import android.hardware.Camera.PictureCallback
import android.os.Build
import android.os.Bundle
import android.view.Surface
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.aurionpro.gsg_ipms.ActivityCamera
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.utility.CameraPreview
import com.aurionpro.gsg_ipms.utility.Utility.getRealDimesion
import com.aurionpro.gsg_ipms.utility.Utility.outputMediaFile
import java.io.FileNotFoundException
import java.io.FileOutputStream
import java.io.IOException

class ActivityCamera : Activity() {
    private var mCamera: Camera? = null
    var capture: LinearLayout? = null
    private var mPicture: PictureCallback? = null
    private var switchCamera: ImageView? = null
    private var btnDone: ImageView? = null
    private var btnRetake: ImageView? = null
    private var myContext: Context? = null
    private var cameraPreview: LinearLayout? = null
    var cameraFront = false
    private var isPreviewOpen = false
    private var mPreview: CameraPreview? = null
    public override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_camera)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        myContext = this
        initialize()
    }

    private fun findFrontFacingCamera(): Int {
        var cameraId = -1
        // Search for the front facing camera
        val numberOfCameras = Camera.getNumberOfCameras()
        for (i in 0 until numberOfCameras) {
            val info = CameraInfo()
            Camera.getCameraInfo(i, info)
            if (info.facing == CameraInfo.CAMERA_FACING_FRONT) {
                cameraId = i
                cameraFront = true
                break
            }
        }
        return cameraId
    }

    private fun findBackFacingCamera(): Int {
        var cameraId = -1
        //Search for the back facing camera
        //get the number of cameras
        val numberOfCameras = Camera.getNumberOfCameras()
        //for every camera check
        for (i in 0 until numberOfCameras) {
            val info = CameraInfo()
            Camera.getCameraInfo(i, info)
            if (info.facing == CameraInfo.CAMERA_FACING_BACK) {
                cameraId = i
                cameraFront = false
                break
            }
        }
        return cameraId
    }

    public override fun onResume() {
        super.onResume()
        if (!hasCamera(myContext)) {
            val toast = Toast.makeText(myContext, "Sorry, your phone does not have a camera!", Toast.LENGTH_LONG)
            toast.show()
            finish()
        }
        if (mCamera == null) {
            //if the front facing camera does not exist
            if (findFrontFacingCamera() < 0) {
                Toast.makeText(this, "No front facing camera found.", Toast.LENGTH_LONG).show()
                switchCamera!!.visibility = View.GONE
            }
            mCamera = Camera.open(findBackFacingCamera())
            mPicture = pictureCallback
            mPreview!!.refreshCamera(mCamera)
        }
    }

    fun initialize() {
        cameraPreview = findViewById<View>(R.id.camera_preview) as LinearLayout
        mPreview = CameraPreview(this, mCamera, this)
        cameraPreview!!.addView(mPreview)
        isPreviewOpen = true
        capture = findViewById<View>(R.id.camera_preview) as LinearLayout
        capture!!.setOnClickListener(captrureListener)
        switchCamera = findViewById<View>(R.id.button_flip_camera) as ImageView
        switchCamera!!.setOnClickListener(switchCameraListener)
        btnDone = findViewById<View>(R.id.button_done) as ImageView
        btnRetake = findViewById<View>(R.id.button_Retake) as ImageView
    }

    var switchCameraListener = View.OnClickListener {
        //get the number of cameras
        isPreviewOpen = true
        val camerasNumber = Camera.getNumberOfCameras()
        if (camerasNumber > 1) {
            //release the old camera instance
            //switch camera, from the front and the back and vice versa
            releaseCamera()
            chooseCamera()
        } else {
            val toast = Toast.makeText(myContext, "Sorry, your phone has only one camera!", Toast.LENGTH_LONG)
            toast.show()
        }
    }

    fun chooseCamera() {
        //if the camera preview is the front
        if (cameraFront) {
            val cameraId = findBackFacingCamera()
            if (cameraId >= 0) {
                //open the backFacingCamera
                //set a picture callback
                //refresh the preview
                mCamera = Camera.open(cameraId)
                setCameraDisplayOrientation(this, cameraId, mCamera)
                mPicture = pictureCallback
                mPreview!!.refreshCamera(mCamera)
            }
        } else {
            val cameraId = findFrontFacingCamera()
            if (cameraId >= 0) {
                //open the backFacingCamera
                //set a picture callback
                //refresh the preview
                mCamera = Camera.open(cameraId)
                setCameraDisplayOrientation(this, cameraId, mCamera)
                mPicture = pictureCallback
                mPreview!!.refreshCamera(mCamera)
            }
        }
    }

    override fun onPause() {
        super.onPause()
        //when on Pause, release camera in order to be used from other applications
        releaseCamera()
    }

    private fun hasCamera(context: Context?): Boolean {
        //check if the device has camera
        return if (context!!.packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA)) {
            true
        } else {
            false
        }
    }/*   new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (mCamera != null) {
                                mCamera.startPreview();
                            }
                        }
                    }, 10000);*/


    //refresh camera to continue preview
    //mPreview.refreshCamera(mCamera);
//write the file
    /* FileOutputStream fos = new FileOutputStream(pictureFile);
        fos.write(data);
        fos.close();*/
    /* */
    //Toast toast = Toast.makeText(myContext, "Picture saved: " + pictureFile.getName(), Toast.LENGTH_LONG);
    //toast.show();
    //make a new picture file
    private val pictureCallback: PictureCallback
        private get() = object : PictureCallback {
            override fun onPictureTaken(data: ByteArray, camera: Camera) {
                //make a new picture file
                mCamera!!.stopPreview()
                val pictureFile = outputMediaFile ?: return
                try {
                    //write the file
                    /* FileOutputStream fos = new FileOutputStream(pictureFile);
                            fos.write(data);
                            fos.close();*/
                    val out = FileOutputStream(pictureFile)
                    val mtx = Matrix()
                    val options = BitmapFactory.Options()
                    options.inScaled = false
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888
                    options.inDither = false
                    var bmp = BitmapFactory
                            .decodeByteArray(data, 0, data.size, options)
                    val factor: Float
                    if (bmp.width > bmp.height) {
                        if (cameraFront) mtx.preRotate(270f) else mtx.preRotate(90f)
                        factor = getRealDimesion(myContext!!).x.toFloat() / bmp.height.toFloat()
                        val newWidth = bmp.width * factor
                        val newHeight = bmp.height * factor
                        bmp = Bitmap.createScaledBitmap(bmp, newWidth.toInt(), newHeight.toInt(), true)
                    } else {
                        if (cameraFront) {
                            if (Build.MODEL == "Nexus 6") {
                                mtx.preRotate(0f)
                            } else {
                                mtx.preRotate(180f)
                            }
                        } else {
                            mtx.preRotate(0f)
                        }
                        factor = getRealDimesion(myContext!!).x.toFloat() / bmp.width.toFloat()
                        val newWidth = bmp.width * factor
                        val newHeight = bmp.height * factor
                        bmp = Bitmap.createScaledBitmap(bmp, newWidth.toInt(), newHeight.toInt(), true)
                    }
                    val fixedHeight = if (bmp.width > bmp.height) bmp.height else bmp.width
                    bmp = Bitmap.createBitmap(bmp, 0, 0, bmp.width,
                            bmp.height, mtx, true)
                    bmp = scaleDown(bmp, 640f, true)
                    bmp.compress(Bitmap.CompressFormat.JPEG, 100, out)
                    out.flush()
                    out.close()
                    switchCamera!!.visibility = View.GONE
                    btnDone!!.visibility = View.VISIBLE
                    btnRetake!!.visibility = View.VISIBLE
                    btnDone!!.setOnClickListener(object : View.OnClickListener {
                        override fun onClick(v: View) {
                            val intent = Intent("CameraActivityIsFinished")
                            intent.putExtra("ImagePath", pictureFile.toString())
                            intent.putExtra(Constant.IS_PERMISSION_DENIED, false)
                            LocalBroadcastManager.getInstance(this@ActivityCamera).sendBroadcast(intent)
                            finish()
                        }
                    })
                    btnRetake!!.setOnClickListener(object : View.OnClickListener {
                        override fun onClick(v: View) {
                            if (mCamera != null) {
                                isPreviewOpen = true
                                mCamera!!.startPreview()
                                switchCamera!!.visibility = View.VISIBLE
                                btnDone!!.visibility = View.GONE
                                btnRetake!!.visibility = View.GONE
                            }
                        }
                    })
                    /* */
                    //Toast toast = Toast.makeText(myContext, "Picture saved: " + pictureFile.getName(), Toast.LENGTH_LONG);
                    //toast.show();
                } catch (e: FileNotFoundException) {
                } catch (e: IOException) {
                } finally {
                    /*   new Handler().postDelayed(new Runnable() {
                                  @Override
                                  public void run() {
                                      if (mCamera != null) {
                                          mCamera.startPreview();
                                      }
                                  }
                              }, 10000);*/
                }


                //refresh camera to continue preview
                //mPreview.refreshCamera(mCamera);
            }
        }
    var captrureListener = View.OnClickListener {
        if (isPreviewOpen) {
            isPreviewOpen = false
            mCamera!!.takePicture(null, null, mPicture)
        }
    }

    private fun releaseCamera() {
        // stop and release camera
        if (mCamera != null) {
            mCamera!!.release()
            mCamera = null
        }
    }

    fun setCameraDisplayOrientation(activity: Activity,
                                    cameraId: Int, camera: Camera?) {
        val info = CameraInfo()
        Camera.getCameraInfo(cameraId, info)
        val rotation = activity.windowManager.defaultDisplay
                .rotation
        var degrees = 0
        when (rotation) {
            Surface.ROTATION_0 -> degrees = 0
            Surface.ROTATION_90 -> degrees = 90
            Surface.ROTATION_180 -> degrees = 180
            Surface.ROTATION_270 -> degrees = 270
        }
        var result: Int
        if (info.facing == CameraInfo.CAMERA_FACING_FRONT) {
            result = (info.orientation + degrees) % 360
            result = (360 - result) % 360 // compensate the mirror
        } else {  // back-facing
            result = (info.orientation - degrees + 360) % 360
        }
        camera!!.setDisplayOrientation(result)
    }

    companion object {
        fun scaleDown(realImage: Bitmap, maxImageSize: Float,
                      filter: Boolean): Bitmap {
            val ratio = Math.min(
                    maxImageSize / realImage.width,
                    maxImageSize / realImage.height)
            val width = Math.round(ratio * realImage.width)
            val height = Math.round(ratio * realImage.height)
            return Bitmap.createScaledBitmap(realImage, width,
                    height, filter)
        }
    }
}