package com.aurionpro.gsg_ipms.model

import java.io.Serializable

/**
 * Created by sachin choudhary  on 10/13/18.
 */
data class FingerprintAuth(
        var userName: String,
        var password: String,
        var isEnabled: Boolean = false,
        var isDeviceSupported: Boolean = false,
        var isNeedToAskUser: Boolean = false) : Serializable
