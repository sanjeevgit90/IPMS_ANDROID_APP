package com.aurionpro.gsg_ipms.utility

import android.content.Context
import android.hardware.Camera
import android.hardware.Camera.CameraInfo
import android.os.Build
import android.util.Log
import android.view.Surface
import android.view.SurfaceHolder
import android.view.SurfaceView
import com.aurionpro.gsg_ipms.ActivityCamera
import java.io.IOException

class CameraPreview(context: Context?, private var mCamera: Camera?, private val activityCamera: ActivityCamera) : SurfaceView(context), SurfaceHolder.Callback {
    private val mHolder: SurfaceHolder
    private lateinit var mSupportedPreviewSizes: List<Camera.Size>
    private var mPreviewSize: Camera.Size? = null
    override fun surfaceCreated(holder: SurfaceHolder) {
        try {
            // create the surface and start camera preview
            if (mCamera == null) {
                mCamera!!.setPreviewDisplay(holder)
                mCamera!!.startPreview()
            }
        } catch (e: IOException) {
            Log.d(VIEW_LOG_TAG, "Error setting camera preview: " + e.message)
        }
    }

    fun refreshCamera(camera: Camera?) {
        mSupportedPreviewSizes = camera!!.parameters.supportedPreviewSizes
        for (str in mSupportedPreviewSizes) Log.e("Camera", str.width.toString() + "/" + str.height)
        if (mHolder.surface == null) {
            // preview surface does not exist
            return
        }
        // stop preview before making changes
        try {
            mCamera!!.stopPreview()
        } catch (e: Exception) {
            // ignore: tried to stop a non-existent preview
        }
        // set preview size and make any resize, rotate or
        // reformatting changes here
        // start preview with new settings
        setCamera(camera)
        try {
            val parameters = mCamera!!.parameters
            val info = CameraInfo()
            Camera.getCameraInfo(CameraInfo.CAMERA_FACING_BACK, info)
            var degrees = 0
            val rotation = activityCamera.windowManager.defaultDisplay
                    .rotation
            when (rotation) {
                Surface.ROTATION_0 -> degrees = 0
                Surface.ROTATION_90 -> degrees = 90
                Surface.ROTATION_180 -> degrees = 180
                Surface.ROTATION_270 -> degrees = 270
            }
            //            parameters.setRotation(degrees);
            var result: Int
            if (info.facing == CameraInfo.CAMERA_FACING_FRONT) {
                result = (info.orientation + degrees) % 360
                result = (360 - result) % 360 // compensate the mirror
            } else {  // back-facing
                result = (info.orientation - degrees + 360) % 360
            }
            parameters.setRotation(result)
            if (Build.MODEL == "Nexus 6") {
                if (activityCamera.cameraFront) {
                    mCamera!!.setDisplayOrientation(270)
                } else {
                    mCamera!!.setDisplayOrientation(90)
                }
            } else {
                mCamera!!.setDisplayOrientation(result)
            }
            if (mPreviewSize!!.width >= 1280) {
                parameters.setPreviewSize(1280, 960)
            } else {
                parameters.setPreviewSize(mPreviewSize!!.width, mPreviewSize!!.height)
            }
            mCamera!!.parameters = parameters
            mCamera!!.setPreviewDisplay(mHolder)
            mCamera!!.startPreview()
        } catch (e: Exception) {
            Log.d(VIEW_LOG_TAG, "Error starting camera preview: " + e.message)
        }
        // mCamera.setDisplayOrientation(90);
    }

    override fun surfaceChanged(holder: SurfaceHolder, format: Int, w: Int, h: Int) {
        // If your preview can change or rotate, take care of those events here.
        // Make sure to stop the preview before resizing or reformatting it.
        mCamera!!.setDisplayOrientation(90)
        refreshCamera(mCamera)
    }

    fun setCamera(camera: Camera?) {
        //method to set a camera instance
        mCamera = camera
    }

    override fun surfaceDestroyed(holder: SurfaceHolder) {
        // TODO Auto-generated method stub
        // mCamera.release();
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val width = resolveSize(suggestedMinimumWidth, widthMeasureSpec)
        val height = resolveSize(suggestedMinimumHeight, heightMeasureSpec)
        if (mSupportedPreviewSizes != null) {
//            Camera.Size optimalSize = mSupportedPreviewSizes.get(1);
//            mPreviewSize = mSupportedPreviewSizes.get(0);//getOptimalPreviewSize(mSupportedPreviewSizes, width, height);
            var cameraW = -1
            var cameraH = -1
            if (mPreviewSize == null) {
                for (i in mSupportedPreviewSizes!!.indices) {
                    if (cameraW <= mSupportedPreviewSizes!![i].width && cameraH <= mSupportedPreviewSizes!![i].height) {
                        mPreviewSize = mSupportedPreviewSizes!![i]
                        cameraW = mSupportedPreviewSizes!![i].width
                        cameraH = mSupportedPreviewSizes!![i].height
                    }
                }
            }
        }
        val ratio: Float
        ratio = if (mPreviewSize!!.height >= mPreviewSize!!.width) mPreviewSize!!.height.toFloat() / mPreviewSize!!.width.toFloat() else mPreviewSize!!.width.toFloat() / mPreviewSize!!.height.toFloat()

        // One of these methods should be used, second method squishes preview slightly
        setMeasuredDimension(width, (width * ratio).toInt())
        // setMeasuredDimension((int) (width * ratio), height);
    }

    init {

        // supported preview sizes
        mHolder = holder
        mHolder.addCallback(this)
        // deprecated setting, but required on Android versions prior to 3.0
        mHolder.setType(SurfaceHolder.SURFACE_TYPE_PUSH_BUFFERS)
    }
}