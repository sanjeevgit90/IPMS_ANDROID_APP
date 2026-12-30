package com.aurionpro.gsg_ipms.permission

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.ResultReceiver
import androidx.core.content.ContextCompat

object DangerousPermissionUtils {
    fun getPermission(context: Context, permission: String, requestCode: Int): DangerousPermissionRequest {
        return DangerousPermissionRequest(context, arrayOf(permission), requestCode)
    }

    fun getPermission(context: Context, permissions: Array<String>, requestCode: Int): DangerousPermissionRequest {
        return DangerousPermissionRequest(context, permissions, requestCode)
    }

    @JvmOverloads
    fun hasPermission(context: Context?, permissions: Array<String>?, granted: IntArray? = null): Boolean {
        var granted = granted
        if (permissions == null) {
            return false
        }
        var allGranted = true
        if (granted == null) {
            granted = IntArray(permissions.size)
        }
        for (n in permissions.indices) {
            granted[n] = ContextCompat.checkSelfPermission(context!!, permissions[n])
            if (granted[n] != PackageManager.PERMISSION_GRANTED) {
                allGranted = false
            }
        }
        return allGranted
    }

    fun hasPermission(context: Context?, permission: String?): Boolean {
        return ContextCompat.checkSelfPermission(context!!, permission!!) == PackageManager.PERMISSION_GRANTED
    }

    fun startPermissionRequest(context: Context, permissions: Array<String>?, requestCode: Int,
                               receiver: ResultReceiver?) {
        val intent = Intent(context, DangerousPermissionActivity::class.java)
        intent.putExtra(DangerousPermissionConstants.REQUEST_CODE, requestCode)
        intent.putExtra(DangerousPermissionConstants.PERMISSIONS_ARRAY, permissions)
        intent.putExtra(DangerousPermissionConstants.RESULT_RECEIVER, receiver)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }
}