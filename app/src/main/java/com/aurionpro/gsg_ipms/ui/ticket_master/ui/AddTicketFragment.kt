package com.aurionpro.gsg_ipms.ui.ticket_master.ui

import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentStatePagerAdapter
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter.NonSwipeableViewPager
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.databinding.FragmentAddticketBinding
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity

/**
 * A simple [Fragment] subclass.
 * Activities that contain this fragment must implement the
 * [AddTicketFragment.OnFragmentInteractionListener] interface
 * to handle interaction events.
 * Use the [AddTicketFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class AddTicketFragment : Fragment() {
    var mContext: MainActivity? = null
    lateinit var contxt: Context

    private lateinit var binding:FragmentAddticketBinding

    // When requested, this adapter returns a DemoObjectFragment,
    // representing an object in the collection.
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
            isActivityEdit = arguments?.getBoolean(Constant.isActivityEditMode, false) == true
            ticketID = arguments?.getString(Constant.ticketID, "0").toString()
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {

        binding = FragmentAddticketBinding.inflate(layoutInflater, container, false)

        mContext = activity as MainActivity?
        //mContext?.supportActionBar?.title = "ADD TICKET"

        if (isActivityEdit) {
            mContext!!.supportActionBar!!.title = "UPDATE TICKET"
        } else {
            mContext!!.supportActionBar!!.title = "ADD TICKET"
        }

        return binding.root
    }

    private fun setupTabIcons() {
        binding.tabLayout.getTabAt(0)!!.setIcon(tabIcons[0])
        binding.tabLayout.getTabAt(1)!!.setIcon(tabIcons[1])
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        demoCollectionPagerAdapter = DemoCollectionPagerAdapter(childFragmentManager)
        viewPager = view.findViewById(R.id.pager)
        viewPager?.setAdapter(demoCollectionPagerAdapter)
        binding.tabLayout.setupWithViewPager(viewPager)
        setupTabIcons()

        val tabStrip = binding.tabLayout.getChildAt(0) as LinearLayout
        for (i in 0 until tabStrip.childCount) {
            tabStrip.getChildAt(i).setOnTouchListener { v, event -> true }
        }
    }

    fun onButtonPressed(uri: Uri?) {
        mListener?.onFragmentInteraction(uri)
    }

    inner class DemoCollectionPagerAdapter(fm: FragmentManager?) : FragmentStatePagerAdapter(fm!!) {
        override fun getItem(i: Int): Fragment {
            var fragment: Fragment? = null
            if (i == 0) {
                fragment = TicketCreationFragment()
            } else if (i == 1) {
                fragment = TicketLoggingDetailsFragment()
            }
            return fragment!!
        }

        override fun getCount(): Int {
            return 2
        }

        override fun getPageTitle(position: Int): CharSequence? {
            if (position == 0) {
                return "Ticket Creation Details"
            } else if (position == 1) {
                return "Ticket Logging Details"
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
        var ticketID = "0"

        fun newInstance(param1: String?, param2: String?): AddTicketFragment {
            val fragment = AddTicketFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}