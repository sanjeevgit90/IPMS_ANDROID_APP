package com.aurionpro.gsg_ipms.permission

import android.content.pm.PackageManager

/**
 * created by Ruchi Tiwari
 */
class DangerousPermissionResponse(var permission: Array<String>?, var grantResult: IntArray?, var requestCode: Int) {
    val isGranted: Boolean
        get() {
            if (grantResult != null && grantResult!!.size > 0) {
                for (granted in grantResult!!) if (granted != PackageManager.PERMISSION_GRANTED) return false
                return true
            }
            return false
        }
}