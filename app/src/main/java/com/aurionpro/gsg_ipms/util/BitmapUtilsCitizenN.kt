package com.aurionpro.gsg_ipms.util

import android.content.ContentUris
import android.content.Context
import android.content.Intent
import android.database.Cursor
import android.graphics.*
import android.media.ExifInterface
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.os.Handler
import android.os.Looper
import android.provider.DocumentsContract
import android.provider.MediaStore
import android.util.Log
import java.io.File
import java.io.FileNotFoundException
import java.io.FileOutputStream
import java.io.IOException
import java.lang.ref.WeakReference
import java.util.*
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.ThreadPoolExecutor
import java.util.concurrent.TimeUnit

/**
 *
 */
object BitmapUtilsCitizenN {
    private const val TAG = "BitmapUtilsCitizen"
    private val sThreadPool = ThreadPoolExecutor(0, 2, 10, TimeUnit.SECONDS,
            LinkedBlockingQueue())
    private val sUiHandler = Handler(Looper.getMainLooper())
    fun getBitmapFromGallery(context: Context, data: Intent?, callback: BitmapCallback) {
        val contextWeakReference = WeakReference(context)
        val callbackWeakReference = WeakReference(callback)
        sThreadPool.execute(Runnable {
            var bm: Bitmap? = null
            var ctx = contextWeakReference.get()
            if (ctx == null) {
                Log.i(TAG, "run: " + "ctx is null")
                return@Runnable
            }
            if (data == null) {
                sUiHandler.post {
                    val bitmapCallback = callbackWeakReference.get()
                    bitmapCallback?.onBitmapFailed()
                            ?: Log.i(TAG, "run: " + "57: bitmap callback is null")
                }
                return@Runnable
            }
            try {
                bm = MediaStore.Images.Media.getBitmap(ctx.contentResolver, data.data)
            } catch (e: IOException) {
                e.printStackTrace()
            }
            ctx = contextWeakReference.get()
            if (ctx == null) {
                Log.i(TAG, "run: " + "ctx is null")
                return@Runnable
            }
            if (bm == null) {
                sUiHandler.post {
                    val bitmapCallback = callbackWeakReference.get()
                    bitmapCallback?.onBitmapFailed()
                            ?: Log.i(TAG, "run: " + "84: bitmapCallback is null")
                }
                return@Runnable
            }
            val dir = ctx.filesDir
            val fileName = String.format(Locale.getDefault(), "%d.jpg", System.currentTimeMillis())
            val imageFile = File(dir, fileName)
            var outputStream: FileOutputStream? = null
            try {
                outputStream = FileOutputStream(imageFile)
                bm.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
                saveImageWithoutRotation(imageFile.absolutePath)
                sUiHandler.post {
                    val bitmapCallback = callbackWeakReference.get()
                    bitmapCallback?.onBitmapReady(imageFile.absolutePath)
                            ?: Log.i(TAG, "run: " + "107: bitmap callback is null")
                }
            } catch (e: IOException) {
                Log.i(TAG, "run: " + "io exception")
                e.printStackTrace()
            } finally {
                bm.recycle()
                if (outputStream != null) {
                    try {
                        outputStream.close()
                    } catch (e: IOException) {
                        e.printStackTrace()
                    }
                }
            }
        })
    }

    fun getBitmapFromCamera(context: Context, filePath: String?, callback: BitmapCallback) {
        val contextWeakReference = WeakReference(context)
        val callbackWeakReference = WeakReference(callback)
        sThreadPool.execute(Runnable {
            var bm: Bitmap? = null
            var ctx = contextWeakReference.get()
            if (ctx == null) {
                Log.i(TAG, "run: " + "ctx is null")
                return@Runnable
            }
            var rotation = 0
            try {
                rotation = getRotation(filePath)
            } catch (e: IOException) {
                e.printStackTrace()
            }
            bm = getBitmap(File(filePath), 1024, 768)
            when (rotation) {
                ExifInterface.ORIENTATION_ROTATE_90 -> bm = rotateBitmap(bm, 90f)
                ExifInterface.ORIENTATION_ROTATE_180 -> bm = rotateBitmap(bm, 180f)
                ExifInterface.ORIENTATION_ROTATE_270 -> bm = rotateBitmap(bm, 270f)
            }
            ctx = contextWeakReference.get()
            if (ctx == null) {
                Log.i(TAG, "run: " + "ctx is null")
                return@Runnable
            }
            if (bm == null) {
                sUiHandler.post {
                    val bitmapCallback = callbackWeakReference.get()
                    bitmapCallback?.onBitmapFailed()
                            ?: Log.i(TAG, "run: " + "84: bitmapCallback is null")
                }
                return@Runnable
            }
            val dir = ctx.filesDir
            val fileName = String.format(Locale.getDefault(), "%d.jpg", System.currentTimeMillis())
            val imageFile = File(dir, fileName)
            var outputStream: FileOutputStream? = null
            try {
                outputStream = FileOutputStream(imageFile)
                bm.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
                sUiHandler.post {
                    val bitmapCallback = callbackWeakReference.get()
                    bitmapCallback?.onBitmapReady(imageFile.absolutePath)
                            ?: Log.i(TAG, "run: " + "107: bitmap callback is null")
                }
            } catch (e: IOException) {
                Log.i(TAG, "run: " + "io exception")
                e.printStackTrace()
            } finally {
                bm.recycle()
                if (outputStream != null) {
                    try {
                        outputStream.close()
                    } catch (e: IOException) {
                        e.printStackTrace()
                    }
                }
            }
        })
    }

    @Throws(IOException::class)
    fun saveImageWithoutRotation(filePath: String?) {
        val rotation = getRotation(filePath)
        val bitmap = getBitmap(File(filePath), 1024, 768)
        var bitmapAfterRotation: Bitmap? = null
        when (rotation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> bitmapAfterRotation = rotateBitmap(bitmap, 90f)
            ExifInterface.ORIENTATION_ROTATE_180 -> bitmapAfterRotation = rotateBitmap(bitmap, 180f)
            ExifInterface.ORIENTATION_ROTATE_270 -> bitmapAfterRotation = rotateBitmap(bitmap, 270f)
            ExifInterface.ORIENTATION_NORMAL -> {
            }
            else -> {
            }
        }
        if (bitmapAfterRotation != null) {
            bitmap.recycle()
        } else {
            bitmapAfterRotation = bitmap
        }
        val outputStream = FileOutputStream(filePath)
        bitmapAfterRotation.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
        outputStream.close()
        bitmapAfterRotation.recycle()
    }

    @Throws(IOException::class)
    fun getRotation(filePath: String?): Int {
        val ei = ExifInterface(filePath.toString())
        return ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_UNDEFINED)
    }

    fun rotateBitmap(source: Bitmap?, angle: Float): Bitmap {
        val matrix = Matrix()
        matrix.postRotate(angle)
        val bitmap = Bitmap.createBitmap(source!!, 0, 0, source.width, source.height,
                matrix, true)
        source.recycle()
        return bitmap
    }

    fun getBitmap(file: File, width: Int, height: Int): Bitmap {
        val options = BitmapFactory.Options()
        options.inJustDecodeBounds = true
        BitmapFactory.decodeFile(file.absolutePath, options)
        options.inJustDecodeBounds = false
        if (options.outWidth > width || options.outHeight > height) {
            options.inSampleSize = calculateInSampleSize(options, width, height)
        }
        return BitmapFactory.decodeFile(file.absolutePath, options)
    }

    fun calculateInSampleSize(options: BitmapFactory.Options, reqWidth: Int, reqHeight: Int): Int {
        // Raw height and width of image
        val height = options.outHeight
        val width = options.outWidth
        var inSampleSize = 1
        if (height > reqHeight || width > reqWidth) {
            val halfHeight = height / 2
            val halfWidth = width / 2

            // Calculate the largest inSampleSize value that is a power of 2 and keeps both
            // height and width larger than the requested height and width.
            while (halfHeight / inSampleSize >= reqHeight && halfWidth / inSampleSize >= reqWidth) {
                inSampleSize *= 2
            }
        }
        return inSampleSize
    }

    fun compressImage(imagePath: String?, prefix: String): String {
        val maxHeight = 1280.0f
        val maxWidth = 1280.0f
        var scaledBitmap: Bitmap? = null
        val options = BitmapFactory.Options()
        options.inJustDecodeBounds = true
        var bmp = BitmapFactory.decodeFile(imagePath, options)
        var actualHeight = options.outHeight
        var actualWidth = options.outWidth
        var imgRatio = actualWidth.toFloat() / actualHeight.toFloat()
        val maxRatio = maxWidth / maxHeight
        if (actualHeight > maxHeight || actualWidth > maxWidth) {
            if (imgRatio < maxRatio) {
                imgRatio = maxHeight / actualHeight
                actualWidth = (imgRatio * actualWidth) as Int
                actualHeight = maxHeight.toInt()
            } else if (imgRatio > maxRatio) {
                imgRatio = maxWidth / actualWidth
                actualHeight = (imgRatio * actualHeight) as Int
                actualWidth = maxWidth.toInt()
            } else {
                actualHeight = maxHeight.toInt()
                actualWidth = maxWidth.toInt()
            }
        }
        options.inSampleSize = calculateInSampleSize(options, actualWidth, actualHeight)
        options.inJustDecodeBounds = false
        options.inDither = false
        options.inPurgeable = true
        options.inInputShareable = true
        options.inTempStorage = ByteArray(16 * 1024)
        try {
            bmp = BitmapFactory.decodeFile(imagePath, options)
        } catch (exception: OutOfMemoryError) {
            exception.printStackTrace()
        }
        try {
            scaledBitmap = Bitmap.createBitmap(actualWidth, actualHeight, Bitmap.Config.RGB_565)
        } catch (exception: OutOfMemoryError) {
            exception.printStackTrace()
        } catch (e: IllegalArgumentException) {
            // TODO: handle exception
            e.printStackTrace()
            actualWidth = 725
            actualHeight = 1280
            scaledBitmap = Bitmap.createBitmap(actualWidth, actualHeight, Bitmap.Config.RGB_565)
        }
        val ratioX = actualWidth / options.outWidth.toFloat()
        val ratioY = actualHeight / options.outHeight.toFloat()
        val middleX = actualWidth / 2.0f
        val middleY = actualHeight / 2.0f
        val scaleMatrix = Matrix()
        scaleMatrix.setScale(ratioX, ratioY, middleX, middleY)
        var canvas: Canvas? = null
        if (scaledBitmap != null) {
            canvas = Canvas(scaledBitmap)
        }
        if (canvas != null) {
            canvas.setMatrix(scaleMatrix)
            canvas.drawBitmap(bmp, middleX - bmp.width / 2, middleY - bmp.height / 2, Paint(Paint.FILTER_BITMAP_FLAG))
        }
        bmp.recycle()
        val exif: ExifInterface
        try {
            exif = ExifInterface(imagePath.toString())
            val orientation = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, 0)
            val matrix = Matrix()
            if (orientation == 6) {
                matrix.postRotate(90f)
            } else if (orientation == 3) {
                matrix.postRotate(180f)
            } else if (orientation == 8) {
                matrix.postRotate(270f)
            }
            if (scaledBitmap != null) {
                scaledBitmap = Bitmap.createBitmap(scaledBitmap, 0, 0, scaledBitmap.width, scaledBitmap.height, matrix, true)
            }
        } catch (e: IOException) {
            e.printStackTrace()
        }
        val out: FileOutputStream
        val filepath = getFilename(prefix)
        try {
            out = FileOutputStream(filepath)

            // write the compressed bitmap at the destination specified by
            // filename.
            scaledBitmap?.compress(Bitmap.CompressFormat.JPEG, 80, out)
        } catch (e: FileNotFoundException) {
            e.printStackTrace()
        }
        return filepath
    }

    fun getFilename(prefix: String): String {
        val mediaStorageDir = File(Environment.getExternalStorageDirectory().toString() + "/RajCopCitizen")
        // Create the storage directory if it does not exist
        if (!mediaStorageDir.exists()) {
            mediaStorageDir.mkdirs()
        }
        val mImageName = prefix + System.currentTimeMillis() + ".jpg"
        return mediaStorageDir.absolutePath + "/" + mImageName
    }

    @JvmStatic
    fun getPathFromURI(context: Context?, uri: Uri?): String? {

        // check here to KITKAT or new version
        val isKitKat = Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT

        // DocumentProvider
        if (isKitKat && DocumentsContract.isDocumentUri(context, uri)) {

            // ExternalStorageProvider
            if (isExternalStorageDocument(uri!!)) {
                val docId = DocumentsContract.getDocumentId(uri)
                val split = docId.split(":").toTypedArray()
                val type = split[0]
                if ("primary".equals(type, ignoreCase = true)) {
                    return (Environment.getExternalStorageDirectory().toString() + "/"
                            + split[1])
                }
            } else if (isDownloadsDocument(uri)) {
                val id = DocumentsContract.getDocumentId(uri)
                val contentUri = ContentUris.withAppendedId(
                        Uri.parse("content://downloads/public_downloads"),
                        java.lang.Long.valueOf(id))
                return getDataColumn(context, contentUri, null, null)
            } else if (isMediaDocument(uri)) {
                val docId = DocumentsContract.getDocumentId(uri)
                val split = docId.split(":").toTypedArray()
                val type = split[0]
                var contentUri: Uri? = null
                if ("image" == type) {
                    contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI
                } else if ("video" == type) {
                    contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI
                } else if ("audio" == type) {
                    contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI
                }
                val selection = "_id=?"
                val selectionArgs = arrayOf(split[1])
                return getDataColumn(context, contentUri, selection,
                        selectionArgs)
            }
        } else if ("content".equals(uri!!.scheme, ignoreCase = true)) {

            // Return the remote address
            return if (isGooglePhotosUri(uri)) {
                uri.lastPathSegment
            } else getDataColumn(context, uri, null, null)
        } else if ("file".equals(uri.scheme, ignoreCase = true)) {
            return uri.path
        }
        return null
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is ExternalStorageProvider.
     */
    fun isExternalStorageDocument(uri: Uri): Boolean {
        return "com.android.externalstorage.documents" == uri
                .authority
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is DownloadsProvider.
     */
    fun isDownloadsDocument(uri: Uri): Boolean {
        return "com.android.providers.downloads.documents" == uri
                .authority
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is MediaProvider.
     */
    fun isMediaDocument(uri: Uri): Boolean {
        return "com.android.providers.media.documents" == uri
                .authority
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is Google Photos.
     */
    fun isGooglePhotosUri(uri: Uri): Boolean {
        return "com.google.android.apps.photos.content" == uri
                .authority
    }

    /**
     * Get the value of the data column for this Uri. This is useful for
     * MediaStore Uris, and other file-based ContentProviders.
     *
     * @param context       The context.
     * @param uri           The Uri to query.
     * @param selection     (Optional) Filter used in the query.
     * @param selectionArgs (Optional) Selection arguments used in the query.
     * @return The value of the _data column, which is typically a file path.
     */
    fun getDataColumn(context: Context?, uri: Uri?,
                      selection: String?, selectionArgs: Array<String>?): String? {
        var cursor: Cursor? = null
        val column = "_data"
        val projection = arrayOf(column)
        try {
            cursor = context!!.contentResolver.query(uri!!, projection,
                    selection, selectionArgs, null)
            if (cursor != null && cursor.moveToFirst()) {
                val index = cursor.getColumnIndexOrThrow(column)
                return cursor.getString(index)
            }
        } finally {
            cursor?.close()
        }
        return null
    }

    interface BitmapCallback {
        fun onBitmapReady(filePath: String?)
        fun onBitmapFailed()
    }
}