package com.aurionpro.gsg_ipms.camera

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.MediaScannerConnection
import android.net.Uri
import android.os.Environment
import android.provider.Settings
import android.util.Log
import androidx.core.app.ActivityCompat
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
    const val VEHICLE_PAGE_REQUEST_CODE = 400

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

    /**
     * Refreshes gallery on adding new image/video. Gallery won't be refreshed
     * on older devices until device is rebooted
     */
    @JvmStatic
    fun refreshGallery(context: Context?, filePath: String) {
        // ScanFile so it will be appeared on Gallery
        MediaScannerConnection.scanFile(context, arrayOf(filePath), null
        ) { path, uri -> }
    }

    @JvmStatic
    fun checkPermissions(context: Context?): Boolean {
        return ActivityCompat.checkSelfPermission(context!!, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
    }

    /**
     * Downsizing the bitmap to avoid OutOfMemory exceptions
     */
    @JvmStatic
    fun optimizeBitmap(sampleSize: Int, filePath: String?): Bitmap {
        // bitmap factory
        val options = BitmapFactory.Options()

        // downsizing image as it throws OutOfMemory Exception for larger
        // images
        options.inSampleSize = sampleSize
        return BitmapFactory.decodeFile(filePath, options)
    }

    /**
     * Checks whether device has camera or not. This method not necessary if
     * android:required="true" is used in manifest file
     */
    fun isDeviceSupportCamera(context: Context): Boolean {
        return if (context.packageManager.hasSystemFeature(
                        PackageManager.FEATURE_CAMERA)) {
            // this device has a camera
            true
        } else {
            // no camera on this device
            false
        }
    }

    /**
     * Open device app settings to allow user to enable permissions
     */
    @JvmStatic
    fun openSettings(context: Context?) {
        val intent = Intent()
        intent.action = Settings.ACTION_APPLICATION_DETAILS_SETTINGS
        intent.data = Uri.fromParts("package", APPLICATION_ID, null)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
        context?.startActivity(intent)
    }

    @JvmStatic
    fun getOutputMediaFileUri(context: Context, file: File?): Uri {
        return FileProvider.getUriForFile(context, context.packageName + ".provider", file!!)
    }

    /**
     * Creates and returns the image or video file before opening the camera
     */
    @JvmStatic
    fun getOutputMediaFile(type: Int): File? {

        // External sdcard location
        val mediaStorageDir = File(
                Environment
                        .getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), GALLERY_DIRECTORY_NAME)

        // Create the storage directory if it does not exist
        if (!mediaStorageDir.exists()) {
            if (!mediaStorageDir.mkdirs()) {
                Log.e(GALLERY_DIRECTORY_NAME, "Oops! Failed create "
                        + GALLERY_DIRECTORY_NAME + " directory")
                return null
            }
        }

        // Preparing media file naming convention
        // adds timestamp
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss",
                Locale.getDefault()).format(Date())
        val mediaFile: File
        mediaFile = if (type == MEDIA_TYPE_IMAGE) {
            File(mediaStorageDir.path + File.separator
                    + "IMG_" + timeStamp + "." + IMAGE_EXTENSION)
        } else if (type == MEDIA_TYPE_VIDEO) {
            File(mediaStorageDir.path + File.separator
                    + "VID_" + timeStamp + "." + VIDEO_EXTENSION)
        } else {
            return null
        }
        return mediaFile
    }

    @JvmStatic
    fun rotateImage(source: Bitmap, angle: Float): Bitmap {
        val matrix = Matrix()
        matrix.postRotate(angle)
        return Bitmap.createBitmap(source, 0, 0, source.width, source.height,
                matrix, true)
    }
}