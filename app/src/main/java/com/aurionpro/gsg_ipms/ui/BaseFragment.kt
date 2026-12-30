package com.aurionpro.gsg_ipms.ui

import android.graphics.Typeface
import android.os.Bundle
import androidx.fragment.app.Fragment

open class BaseFragment : Fragment() {
    @JvmField
    protected var tfRegular: Typeface? = null
    @JvmField
    protected var tfLight: Typeface? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tfRegular = Typeface.createFromAsset(activity?.assets, "OpenSans-Regular.ttf")
        tfLight = Typeface.createFromAsset(activity?.assets, "OpenSans-Light.ttf")
    }
}