package com.aurionpro.gsg_ipms.ui.manage_user.ui

import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentStatePagerAdapter
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter.NonSwipeableViewPager
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.google.android.material.tabs.TabLayout

class UserAddEditFragment : Fragment() {
    private var iscallFromLogin: String? = null
    private var mParam2: String? = null
    var mContext: MainActivity? = null
    lateinit var contxt: Context
    var tabLayout: TabLayout? = null

    var demoCollectionPagerAdapter: DemoCollectionPagerAdapter? = null
    private val tabIcons = intArrayOf(
            R.drawable.ic_info_black_24dp,
            R.drawable.ic_add_location_black_24dp,
            R.drawable.ic_history_black_24dp
    )
    private val mListener: OnFragmentInteractionListener? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            iscallFromLogin = arguments!!.getString(ARG_PARAM1)
            mParam2 = arguments!!.getString(ARG_PARAM2)
        }
        if (arguments != null) {
            isActivityEdit = arguments!!.getBoolean(Constant.isActivityEditMode, false)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_hmis_main, container, false)
        if (iscallFromLogin != null && iscallFromLogin.equals("YES", ignoreCase = true)) {
            contxt = activity!!
        } else {
            mContext = activity as MainActivity?
            if (isActivityEdit) {
                mContext!!.supportActionBar!!.title = "UPDATE USER"
            } else {
                mContext!!.supportActionBar!!.title = "ADD USER"
            }
        }
        return view
    }

    private fun setupTabIcons() {
        tabLayout!!.getTabAt(0)!!.setIcon(tabIcons[0])
        tabLayout!!.getTabAt(1)!!.setIcon(tabIcons[1])
        /*  tabLayout.getTabAt(2).setIcon(tabIcons[2]);*/
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        demoCollectionPagerAdapter = DemoCollectionPagerAdapter(childFragmentManager)
        viewPager = view.findViewById(R.id.pager)
        tabLayout = view.findViewById<View>(R.id.tab_layout) as TabLayout
        viewPager?.setAdapter(demoCollectionPagerAdapter)
        tabLayout!!.setupWithViewPager(viewPager)
        setupTabIcons()
    }

    fun onButtonPressed(uri: Uri?) {
        mListener?.onFragmentInteraction(uri)
    }

    inner class DemoCollectionPagerAdapter(fm: FragmentManager?) : FragmentStatePagerAdapter(fm!!) {
        override fun getItem(i: Int): Fragment {
            var fragment: Fragment? = null
            if (i == 0) {
                fragment = BasicInfoFragment()

            } else if (i == 1) {
                fragment = OrgInfoFragment.newInstance(iscallFromLogin, "")

            }
            return fragment!!
        }

        override fun getCount(): Int {
            return 2
        }

        override fun getPageTitle(position: Int): CharSequence? {
            if (position == 0) {
                return "BASIC INFO"
            } else if (position == 1) {
                return "ORG INFO"
            }
         return ""
        }
    }

    interface OnFragmentInteractionListener {
        fun onFragmentInteraction(uri: Uri?)
    }

    companion object {
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"
        var viewPager: NonSwipeableViewPager? = null
        var isActivityEdit = false

        fun newInstance(param1: String?, param2: String?): UserAddEditFragment {
            val fragment = UserAddEditFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}