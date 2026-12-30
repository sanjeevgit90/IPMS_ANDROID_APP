package com.aurionpro.gsg_ipms.reports

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.*
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.aurionpro.gsg_ipms.ui.home.ui.MainActivity
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.adapter1.NotificationAdapter
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.database.DatabaseHelper
import com.aurionpro.gsg_ipms.interfaces.AlertEventInterface
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.interfaces.NotificationCountEventListner
import com.aurionpro.gsg_ipms.model.NotificationDto
import com.aurionpro.gsg_ipms.model.user.ConsumerProfile
import com.aurionpro.gsg_ipms.ui.BaseFragment
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility.dialogcomon
import java.util.*

class NotificationFragment : BaseFragment(), View.OnClickListener, CategoryItemClickListener {
    // TODO: Rename parameter arguments, choose names that match
    private var context: MainActivity? = null

    // TODO: Rename and change types of parameters
    private var mParam1: String? = null
    private var mParam2: String? = null
    private var layout_nodata_found: LinearLayout? = null
    private var layout_list: RelativeLayout? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var recycleviewsearch: RecyclerView? = null
    private var mAdapter: NotificationAdapter? = null
    private lateinit var postatusCountResultDtoList: List<NotificationDto>
    private var manager: LinearLayoutManager? = null
    private var txtsearchresult_size /*popup_header*/: TextView? = null
    private val currentItem = 0
    private val TotalItem = 0
    private val scrolloutItem //
            = 0
    private val PageNo = 1
    private val searchCount = 1
    private val Total_page = 0
    private val consumerProfile: ConsumerProfile? = null
    private var bottomDown: Animation? = null
    private var database: DatabaseHelper? = null
    private var btnApply: Button? = null
    private var mListener: NotificationCountEventListner? = null
    private var mSwipeRefreshLayout: SwipeRefreshLayout? = null
    private var navController: NavController? = null

    /* @Override
    public String getTagText() {
        return Constant.F_TAG_NOTIFICATION;
    }

    @Override
    public boolean onBackPressed() {
        return false;
    }

    @Override
    public void onResumeFromBackStack() {

    }*/
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            mParam1 = it.getString(ARG_PARAM1)
            mParam2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_notifiaction, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        context = activity as? MainActivity
        database = DatabaseHelper.getInstance(context)
        context?.supportActionBar?.title = Constant.TITLE_NOTIFICATION
        sharedPreferenceManager = SharedPreferenceManager.instance
        navController = Navigation.findNavController(view)

        bottomDown = AnimationUtils.loadAnimation(activity, R.anim.bottom_down)
        initView(view)
    }



    @SuppressLint("WrongConstant")
    private fun initView(view: View?) {
        recycleviewsearch = view!!.findViewById<View>(R.id.recycleviewMainmenu) as RecyclerView
      //  txtsearchresult_size = view.findViewById<View>(R.id.txtsearchresult_size) as TextView
        layout_list = view.findViewById<View>(R.id.layout_list) as RelativeLayout
        layout_nodata_found = view.findViewById<View>(R.id.layout_nodata_found) as LinearLayout
        mSwipeRefreshLayout = view.findViewById<View>(R.id.swipeRefreshLayout) as SwipeRefreshLayout
        btnApply = view.findViewById<View>(R.id.btnApply) as Button
        btnApply!!.setOnClickListener(this)
        initLayout()
        manager = LinearLayoutManager(activity, LinearLayout.VERTICAL, false)
        recycleviewsearch!!.layoutManager = manager
        list
        mSwipeRefreshLayout!!.setOnRefreshListener { // Refresh items
            refreshItems()
        }
        //RestApiStringCall.getInstance().postServerJsonResponse(Request.Method.GET, context, ApiRequestReferralCode.GETTASKREPORTBYID, sharedPreferenceManager.getConsumerProfile().getId(), onFragmentCommunicator);
    }
/*
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        navController = Navigation.findNavController(view)
    }*/

    private fun refreshItems() {
        mSwipeRefreshLayout!!.isRefreshing = true
        mSwipeRefreshLayout!!.isEnabled = false
        list
    }

    fun onItemsLoadComplete() {
        try {
            mSwipeRefreshLayout!!.isEnabled = true
            mSwipeRefreshLayout!!.isRefreshing = false
        } catch (e: Exception) {
        }
    }

    private val list: Unit
        private get() {
            mListener!!.countListner()
            postatusCountResultDtoList = ArrayList()
            postatusCountResultDtoList = database!!.getNotification(true)
            if (postatusCountResultDtoList.size > 0) {
                mAdapter = NotificationAdapter(activity!!, postatusCountResultDtoList!!, this)
                recycleviewsearch!!.adapter = mAdapter
                mAdapter!!.notifyDataSetChanged()
                onItemsLoadComplete()
            } else {
                recycleviewsearch!!.isEnabled = false
                layout_list!!.visibility = View.GONE
                layout_nodata_found!!.visibility = View.VISIBLE
            }
        }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        mListener = if (context is NotificationCountEventListner) {
            context
        } else {
            throw RuntimeException(context.toString()
                    + " must implement OnFragmentInteractionListener")
        }
    }

    override fun onDetach() {
        super.onDetach()
        mListener = null
    }

    override fun onClick(view: View) {
        when (view.id) {
            R.id.btnApply -> dialogcomon(context, "Alert", "Are you sure you Want to Delete all Notification ?", false, "", object : AlertEventInterface {
                override fun yesListner() {
                    database!!.deleteNotificationTable()
                    list
                    mListener!!.countListner()
                }

                override fun nesListner() {}
            })
        }
    }

    private fun initLayout() {
        val set = AnimationSet(true)
        var animation: Animation = AlphaAnimation(0.0f, 1.0f)
        animation.duration = 300
        set.addAnimation(animation)
        animation = TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0.0f, Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, 1.0f, Animation.RELATIVE_TO_SELF, 0.0f
        )
        animation.setDuration(500)
        set.addAnimation(animation)
        val controller = LayoutAnimationController(set, 0.5f)
        recycleviewsearch!!.layoutAnimation = controller
    }

    fun hideKeyboard() {
        val view = context!!.currentFocus
        if (view != null) {
            val imm = context!!.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    override fun onCategoryClicked(pono: String?, notificationType: String?) {
        if (pono != "" && pono != null) {
            if (notificationType != null && notificationType.equals("po", ignoreCase = true)) {
                mListener!!.countListner()
                val bundle = Bundle()
                bundle.putString(Constant.NOTIFICATION_PONO, pono)
                //bundle.putString(Constant.ARG_PARAM1, "");
                navController!!.navigate(R.id.POApprovalTasklFragment, bundle)

                /*popBackAllStack();
                FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
                POApprovalTasklFragment bdf = POApprovalTasklFragment.newInstance("", ""); //
                FragmentTransaction ft = fragmentManager.beginTransaction();
                Bundle bundle = new Bundle();
                bundle.putString(Constant.NOTIFICATION_PONO, pono);
                bdf.setArguments(bundle);
                ft.add(R.id.container, bdf, bdf.getTagText());
                ft.addToBackStack(bdf.getTagText());
                ft.commit();*/
            } else {
                val bundle = Bundle()
                bundle.putString(Constant.NOTICFICATION_TICKETNO, pono)
                // bundle.putString(Constant.ARG_PARAM1, "");
                navController!!.navigate(R.id.ticketPendingFragment, bundle)


                /*TicketPendingFragment tpf = TicketPendingFragment.newInstance("", "");
                Bundle bundle = new Bundle();
                bundle.putString(Constant.NOTICFICATION_TICKETNO, pono); //used NOTIFICATION_PONO to send  ticket no  here
                tpf.setArguments(bundle);
                popBackAllStack();
                hostActivityInterface.addFragment(tpf, true, false);*/
            }
        }
    }

    /* remove all fragment from back stack*/
    fun popBackAllStack() {
        // android.app.FragmentManager fm = getFragmentManager();
        val fm = context!!.supportFragmentManager
        val count = fm.backStackEntryCount
        for (i in 0 until count) {
            fm.popBackStack()
        }
    }

    override fun onItemAction(masterSearch: Any?) {
        // custom dialog
    }

    companion object {
        // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"
        private const val REQUEST_ID_MULTIPLE_PERMISSIONS = 201

        // TODO: Rename and change types and number of parameters
        fun newInstance(param1: String?, param2: String?): NotificationFragment {
            val fragment = NotificationFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}