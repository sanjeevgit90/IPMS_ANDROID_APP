package com.aurionpro.gsg_ipms.interfaces

import com.aurionpro.gsg_ipms.ui.BaseFragment

interface HostActivityInterface {
    fun popBackStack()
    fun popBackStackTillTag(tag: String?)
    fun addFragment(fragment: BaseFragment?, withAnimation: Boolean, addToBackStack: Boolean)
    fun replaceFragment(fragment: BaseFragment?, withAnimation: Boolean, addToBackStack: Boolean)
}