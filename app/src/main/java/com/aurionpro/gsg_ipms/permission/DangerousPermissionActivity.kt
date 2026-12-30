package com.aurionpro.gsg_ipms.permission

import android.app.Activity
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.ResultReceiver
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class DangerousPermissionActivity : Activity() {
    private var resultReceiver: ResultReceiver? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (intent != null) {
            resultReceiver = intent.getParcelableExtra(DangerousPermissionConstants.RESULT_RECEIVER)
            val permissionsArray = intent.getStringArrayExtra(DangerousPermissionConstants.PERMISSIONS_ARRAY)
            val requestCode = intent.getIntExtra(DangerousPermissionConstants.REQUEST_CODE,
                    DangerousPermissionConstants.DEFAULT_CODE)
            if (!hasPermissions(permissionsArray!!)) {
                ActivityCompat.requestPermissions(this, permissionsArray, requestCode)
            } else {
                onComplete(requestCode, permissionsArray, intArrayOf(PackageManager.PERMISSION_GRANTED))
            }
        } else {
            finish()
        }
    }

    private fun onComplete(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
        val bundle = Bundle()
        bundle.putStringArray(DangerousPermissionConstants.PERMISSIONS_ARRAY, permissions)
        bundle.putIntArray(DangerousPermissionConstants.GRANTED_RESULT, grantResults)
        bundle.putInt(DangerousPermissionConstants.REQUEST_CODE, requestCode)
        resultReceiver!!.send(requestCode, bundle)
        finish()
    }

    private fun hasPermissions(permissionsArray: Array<String>): Boolean {
        for (permission in permissionsArray) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                return false
            }
        }
        return true
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        onComplete(requestCode, permissions, grantResults)
    }

    companion object {
        private const val TAG = "DangerousPermissionActivity"
    }
}