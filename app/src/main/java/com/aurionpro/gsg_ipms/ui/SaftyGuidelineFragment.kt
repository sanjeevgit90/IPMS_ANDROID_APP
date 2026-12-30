package com.aurionpro.gsg_ipms.ui

import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.aurionpro.gsg_ipms.R
import com.bumptech.glide.Glide

/**
 * A simple [Fragment] subclass.
 * Activities that contain this fragment must implement the
 * [SaftyGuidelineFragment.OnFragmentInteractionListener] interface
 * to handle interaction events.
 * Use the [SaftyGuidelineFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class SaftyGuidelineFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var mParam1: String? = null
    private var mParam2: String? = null
    private val mListener: OnFragmentInteractionListener? = null
    private var mContentView: WebView? = null
    private var img: ImageView? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            mParam1 = arguments?.getString(ARG_PARAM1)
            mParam2 = arguments?.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        val view: View
        view = inflater.inflate(R.layout.fragment_safty_guideline, container, false)
        mContentView = view.findViewById<View>(R.id.webview) as WebView
        img = view.findViewById<View>(R.id.img) as ImageView
        mContentView!!.webViewClient = myWebClient()
        mContentView!!.settings.loadsImagesAutomatically = true
        mContentView!!.settings.javaScriptEnabled = true
        mContentView!!.scrollBarStyle = View.SCROLLBARS_INSIDE_OVERLAY
        mContentView!!.settings.setSupportMultipleWindows(true)
        //mContentView.getSettings().setBuiltInZoomControls(true);
        //  mContentView.getSettings().setSupportZoom(true);
        mContentView!!.settings.pluginState = WebSettings.PluginState.ON
        mContentView!!.settings.allowFileAccess = true
        mContentView!!.loadUrl("https://www.youtube.com/embed/8c_UJwLq8PI")
        Glide.with(this)
                .load(R.drawable.animation_final)
                .into(img!!)
        return view
    }

    inner class myWebClient : WebViewClient() {
        override fun onPageStarted(view: WebView, url: String, favicon: Bitmap) {
            // TODO Auto-generated method stub
            super.onPageStarted(view, url, favicon)
        }

        override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
            // TODO Auto-generated method stub
            view.loadUrl(url)
            return true
        }

        override fun onPageFinished(view: WebView, url: String) {
            super.onPageFinished(view, url)
            // prograssDissmis();
        }

        override fun onReceivedError(view: WebView, errorCode: Int, description: String, failingUrl: String) {
            super.onReceivedError(view, errorCode, description, failingUrl)
            // mContentView.loadUrl("file:///android_asset/error.html");
        }
    }

    // TODO: Rename method, update argument and hook method into UI event
    fun onButtonPressed(uri: Uri?) {
        mListener?.onFragmentInteraction(uri)
    }
    /*
    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnFragmentInteractionListener) {
            mListener = (OnFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnFragmentInteractionListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mListener = null;
    }*/
    /**
     * This interface must be implemented by activities that contain this
     * fragment to allow an interaction in this fragment to be communicated
     * to the activity and potentially other fragments contained in that
     * activity.
     *
     *
     * See the Android Training lesson [Communicating with Other Fragments](http://developer.android.com/training/basics/fragments/communicating.html) for more information.
     */
    interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        fun onFragmentInteraction(uri: Uri?)
    }

    companion object {
        // TODO: Rename parameter arguments, choose names that match
        // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment SaftyGuidelineFragment.
         */
        // TODO: Rename and change types and number of parameters
        fun newInstance(param1: String?, param2: String?): SaftyGuidelineFragment {
            val fragment = SaftyGuidelineFragment()
            val args = Bundle()
            args.putString(ARG_PARAM1, param1)
            args.putString(ARG_PARAM2, param2)
            fragment.arguments = args
            return fragment
        }
    }
}