package com.aurionpro.gsg_ipms.util

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.MediaScannerConnection
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.Settings
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.aurionpro.gsg_ipms.BuildConfig.APPLICATION_ID
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

object CameraUtils {
    // Activity request codes
    const val CAMERA_CAPTURE_IMAGE_REQUEST_CODE = 100
    const val CAMERA_CAPTURE_VIDEO_REQUEST_CODE = 200
    const val GALLERY_IMAGE_REQUEST_CODE = 300

    // key to store image path in savedInstance state
    const val KEY_IMAGE_STORAGE_PATH = "image_path"
    const val MEDIA_TYPE_IMAGE = 1
    const val MEDIA_TYPE_VIDEO = 2

    // Bitmap sampling size
    const val BITMAP_SAMPLE_SIZE = 8

    // Gallery directory name to store the images or videos
    const val GALLERY_DIRECTORY_NAME = "Hello Camera"

    // Image and Video file extensions
    const val IMAGE_EXTENSION = "jpg"
    const val VIDEO_EXTENSION = "mp4"

    fun refreshGallery(context: Context?, filePath: String?) {
        if (context == null || filePath == null) return
        MediaScannerConnection.scanFile(context, arrayOf(filePath), null) { _, _ -> }
    }

    fun checkPermissions(context: Context?): Boolean {
        if (context == null) return false

        val cameraGranted = ContextCompat.checkSelfPermission(
            context, Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED

        val storageGranted = when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE -> { // Android 14, 15, 16 (API 34+)
                ContextCompat.checkSelfPermission(
                    context, Manifest.permission.READ_MEDIA_IMAGES
                ) == PackageManager.PERMISSION_GRANTED ||
                        ContextCompat.checkSelfPermission(
                            context, Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED
                        ) == PackageManager.PERMISSION_GRANTED
            }
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU -> { // Android 13 (API 33)
                ContextCompat.checkSelfPermission(
                    context, Manifest.permission.READ_MEDIA_IMAGES
                ) == PackageManager.PERMISSION_GRANTED
            }
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q -> { // Android 10–12 (API 29–32)
                ContextCompat.checkSelfPermission(
                    context, Manifest.permission.READ_EXTERNAL_STORAGE
                ) == PackageManager.PERMISSION_GRANTED
            }
            else -> { // Android 9 aur usse neeche
                ContextCompat.checkSelfPermission(
                    context, Manifest.permission.READ_EXTERNAL_STORAGE
                ) == PackageManager.PERMISSION_GRANTED &&
                        ContextCompat.checkSelfPermission(
                            context, Manifest.permission.WRITE_EXTERNAL_STORAGE
                        ) == PackageManager.PERMISSION_GRANTED
            }
        }

        return cameraGranted && storageGranted
    }

    fun optimizeBitmap(sampleSize: Int, filePath: String?): Bitmap {
        val options = BitmapFactory.Options()
        options.inSampleSize = sampleSize
        return BitmapFactory.decodeFile(filePath, options)
    }

    fun isDeviceSupportCamera(context: Context): Boolean {
        return context.packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA)
    }

    fun openSettings(context: Context) {
        val intent = Intent()
        intent.action = Settings.ACTION_APPLICATION_DETAILS_SETTINGS
        intent.data = Uri.fromParts("package", APPLICATION_ID, null)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
        context.startActivity(intent)
    }

    fun getOutputMediaFileUri(context: Context, file: File?): Uri {
        return FileProvider.getUriForFile(context, context.packageName + ".provider", file!!)
    }

    fun getOutputMediaFile(type: Int): File? {
        val mediaStorageDir = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES),
            GALLERY_DIRECTORY_NAME
        )

        if (!mediaStorageDir.exists()) {
            if (!mediaStorageDir.mkdirs()) {
                Log.e(
                    GALLERY_DIRECTORY_NAME,
                    "Oops! Failed create $GALLERY_DIRECTORY_NAME directory"
                )
                return null
            }
        }

        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        return when (type) {
            MEDIA_TYPE_IMAGE -> File(mediaStorageDir.path + File.separator + "IMG_" + timeStamp + "." + IMAGE_EXTENSION)
            MEDIA_TYPE_VIDEO -> File(mediaStorageDir.path + File.separator + "VID_" + timeStamp + "." + VIDEO_EXTENSION)
            else -> null
        }
    }

    fun rotateImage(source: Bitmap, angle: Float): Bitmap {
        val matrix = Matrix()
        matrix.postRotate(angle)
        return Bitmap.createBitmap(source, 0, 0, source.width, source.height, matrix, true)
    }
}