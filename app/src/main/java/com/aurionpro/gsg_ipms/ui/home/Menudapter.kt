package com.aurionpro.gsg_ipms.ui.home

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.interfaces.ItemClickListener
import com.aurionpro.gsg_ipms.model.menu.DashboardCountDto
import java.util.*

class Menudapter(private val mContext: Context?, height: Int, subMenuDtos: List<DashboardCountDto>, categoryItemClickListener: ItemClickListener, chooseFrag: Int) : RecyclerView.Adapter<Menudapter.ViewHolder?>() {
    var TAG = "POApprovalTaskAdapter"
    private var MenuListDatas: List<DashboardCountDto> = ArrayList()
    private val categoryItemClickListener: ItemClickListener
    private var frag = 0
    private val height: Int
    private val menuColor = intArrayOf(R.color.menu_1, R.color.menu_2, R.color.menu_3, R.color.menu_4,
            R.color.menu_red_dark, R.color.menu_gray, R.color.menu_light_green, R.color.menu_purple)
    private var mLastClickTime = System.currentTimeMillis()
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.submenu_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> $i")
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        Log.d(TAG, "BusinessAdapter -> getItemCount() " + MenuListDatas.size)
        return if (MenuListDatas.size > 0) {
            MenuListDatas.size
        } else {
            0
        }
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtpolevel: TextView
        val countname: TextView
        val txtpoCount: TextView
        private val imgMenu: ImageView? = null
        val layout_parent: LinearLayout
//        private val progressBar: ProgressBar

        init {
            layout_parent = view.findViewById<View>(R.id.layout_parent) as LinearLayout
            txtpolevel = view.findViewById<View>(R.id.txtpolevel) as TextView
            countname = view.findViewById<View>(R.id.countname) as TextView
            txtpoCount = view.findViewById<View>(R.id.txtpoCount) as TextView
//            progressBar = view.findViewById<View>(R.id.progressBar) as ProgressBar
        }
    }

    companion object {
        private const val CLICK_TIME_INTERVAL: Long = 800
    }

    init {
        // 1 POAprovalStatusReportDetailsFragment
        //0  PurchaseOrderFragment
        MenuListDatas = subMenuDtos
        this.categoryItemClickListener = categoryItemClickListener
        frag = chooseFrag
        this.height = height
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        if (viewHolder != null) {
            val layout_description = RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    height)

            //viewHolder.layout_parent.setLayoutParams(layout_description);
            viewHolder.txtpoCount.text = MenuListDatas[i].count.toString() + ""
            viewHolder.txtpolevel.text = MenuListDatas[i].approvalLevel
            viewHolder.countname.text = MenuListDatas[i].approvalLevel

            //viewHolder.progressBar.setVisibility(View.GONE);
            if (i < menuColor.size) {
                viewHolder.layout_parent.setBackgroundResource(menuColor[i])
            } else {
                viewHolder.layout_parent.setBackgroundResource(menuColor[i - menuColor.size])
            }
            if (height == 0) {
                viewHolder.countname.text = " PO COUNT:       "
            } else if (height == 1) {
                viewHolder.countname.text = " RC COUNT:       "
                viewHolder.layout_parent.setBackgroundResource(menuColor[i + 3])
            }
        }
        viewHolder!!.layout_parent.setOnClickListener(View.OnClickListener {
            //v.setEnabled(false);

            // to avoid double click
            val now = System.currentTimeMillis()
            if (now - mLastClickTime < CLICK_TIME_INTERVAL) {
                return@OnClickListener
            }
            mLastClickTime = now
            if (MenuListDatas[i].count != null) {

                //if(MenuListDatas.get(i).getSubMenuName().equals("PO Approval Tasks") || MenuListDatas.get(i).getSubMenuName().equals("Purchase Order") ||MenuListDatas.get(i).getSubMenuName().equals("Rate Contract") ||MenuListDatas.get(i).getSubMenuName().equals("Rate Contract Task") ||MenuListDatas.get(i).getSubMenuName().equals("PO Amend Task")){
                categoryItemClickListener.itemClicked(MenuListDatas[i])
                /*	}
						else{
							Toast.makeText(mContext, "Comming Soon!!", Toast.LENGTH_SHORT).show();
						}*/
            }
        })
        /*if (mAccessionListDatas.get(i) != null)

			{
				if (mAccessionListDatas.get(i).getAcc_id() != null
						&& !mAccessionListDatas.get(i).getAcc_id().equalsIgnoreCase("null"))
				{
					viewHolder.genericname.setText(mAccessionListDatas.get(i).getAcc_id());
				}
			}

			viewHolder.graphrel.setOnClickListener(new View.OnClickListener()
			{
				@Override
				public void onClick(View view)
				{
					Util.killHealthChart();
					Intent intent = new Intent(mContext, HealthChartActivity.class);
					ReportsData reportsData = null;
					if (mAccessionListDatas.get(i).getReportsDatas() != null
							&& mAccessionListDatas.get(i).getReportsDatas().size() > 0)
					{
						reportsData = mAccessionListDatas.get(i).getReportsDatas().get(0);
					}
					if (reportsData != null && reportsData.getCPT_CODE() != null
							&& !reportsData.getCPT_CODE().equalsIgnoreCase("null"))
					{
						intent.putExtra("PRDCT_CD", reportsData.getPRDCT_ID());
						intent.putExtra("CPT_CODE", reportsData.getCPT_CODE());
						mContext.startActivity(intent);
					}

				}
			});*/
    }
}