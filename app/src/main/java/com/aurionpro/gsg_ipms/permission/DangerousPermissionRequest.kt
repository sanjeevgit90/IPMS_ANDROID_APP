package com.aurionpro.gsg_ipms.permission

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.ResultReceiver

class DangerousPermissionRequest(var context: Context, var permissions: Array<String>, var requestCode: Int) {
    var response: DangerousPermissionResponse? = null
    fun enqueue(callback: DangerousPermResponseCallBack) {
        val granted = IntArray(permissions.size)
        if (!DangerousPermissionUtils.hasPermission(context, permissions, granted)) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                DangerousPermissionUtils.startPermissionRequest(context, permissions, requestCode,
                        object : ResultReceiver(Handler()) {
                            override fun onReceiveResult(resultCode: Int, resultData: Bundle) {
                                super.onReceiveResult(resultCode, resultData)
                                val grantResult = resultData.getIntArray(DangerousPermissionConstants.GRANTED_RESULT)
                                val permissions = resultData
                                        .getStringArray(DangerousPermissionConstants.PERMISSIONS_ARRAY)
                                response = DangerousPermissionResponse(permissions, grantResult, resultCode)
                                callback.onComplete(
                                        DangerousPermissionResponse(permissions, grantResult, resultCode))
                            }
                        })
            } else {
                callback.onComplete(DangerousPermissionResponse(permissions, granted, requestCode))
            }
        } else {
            callback.onComplete(DangerousPermissionResponse(permissions, intArrayOf(PackageManager.PERMISSION_GRANTED), requestCode))
        }
    }
}