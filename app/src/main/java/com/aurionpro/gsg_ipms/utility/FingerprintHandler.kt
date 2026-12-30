package com.aurionpro.gsg_ipms.utility

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.hardware.fingerprint.FingerprintManager
import android.os.Build
import android.os.CancellationSignal
import androidx.annotation.RequiresApi
import androidx.core.app.ActivityCompat

/**
 * Created by sachin  on 11/2/18.
 */
@RequiresApi(api = Build.VERSION_CODES.M)
class FingerprintHandler(private val appContext: Context, private val mCallback: Callback) : FingerprintManager.AuthenticationCallback() {
    private var cancellationSignal: CancellationSignal? = null

    interface Callback {
        fun onAuthenticated(mString: String?)
        fun onError(mString: String?)
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    fun startAuth(manager: FingerprintManager,
                  cryptoObject: FingerprintManager.CryptoObject?) {
        cancellationSignal = CancellationSignal()
        if (ActivityCompat.checkSelfPermission(appContext,
                        Manifest.permission.USE_FINGERPRINT) !=
                PackageManager.PERMISSION_GRANTED) {
            return
        }
        manager.authenticate(cryptoObject, cancellationSignal, 0, this, null)
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    fun cancelAuth() {
        if (cancellationSignal != null) {
            cancellationSignal!!.cancel()
        }
    }

    override fun onAuthenticationError(errMsgId: Int,
                                       errString: CharSequence) {

        // mCallback.onError(  "Authentication error\n" + errString);
    }

    override fun onAuthenticationHelp(helpMsgId: Int,
                                      helpString: CharSequence) {
        mCallback.onError("Authentication help\n$helpString")
    }

    override fun onAuthenticationFailed() {
        mCallback.onError("Fingerprint authentication failed.")
    }

    override fun onAuthenticationSucceeded(
            result: FingerprintManager.AuthenticationResult) {
        mCallback.onAuthenticated("Authentication succeeded.")
    }
}