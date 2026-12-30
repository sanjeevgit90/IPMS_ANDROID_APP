package com.aurionpro.gsg_ipms.adapter1

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.util.Pair
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.interfaces.VehicleCheckboxListener
import com.aurionpro.gsg_ipms.model.tripsearch.SeachRecord
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import java.util.*

class VehicleAdapter constructor(private val mContext: Context, vehicleLstItems: List<SeachRecord>, categoryItemClickListener: VehicleCheckboxListener) : RecyclerView.Adapter<VehicleAdapter.ViewHolder?>() {
    var TAG: String = "POApprovalTaskAdapter"
    private var vehicleLstItems: List<SeachRecord> = ArrayList()
    private val categoryItemClickListener: VehicleCheckboxListener
    private val mChecked_Items: HashMap<Int?, Int?>? = HashMap()
    var selected_recordArr: ArrayList<SeachRecord> = ArrayList()
    public override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view: View = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.vehicle_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> " + i)
        return ViewHolder(view)
    }

    public override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> " + i)
        if (viewHolder != null) {
            viewHolder.txt_tripid.setText(vehicleLstItems.get(i).tripId.toString() + "")
            viewHolder.txt_distance.setText(if (vehicleLstItems.get(i).distance != null) vehicleLstItems.get(i).distance.toString() else "")
            viewHolder.txt_source.setText(if (vehicleLstItems.get(i).sourceAddress != null) vehicleLstItems.get(i).sourceAddress else "")
            viewHolder.txt_destination.setText(if (vehicleLstItems.get(i).destinationAddress != null) vehicleLstItems.get(i).destinationAddress else "")
            viewHolder.txt_startTime.setText(longToString(vehicleLstItems.get(i).startTime))
            viewHolder.txt_endTime.setText(longToString(vehicleLstItems.get(i).endTime))
            viewHolder.chk_select_trip.setOnClickListener(object : View.OnClickListener {
                public override fun onClick(v: View) {
                    val cb: CheckBox = v as CheckBox
                   // val chk_view_tag: Pair<String, Long> = v.getTag() as Pair<String, Long>
                    if (cb.isChecked()) {
                        mChecked_Items!!.put(vehicleLstItems.get(i).tripId, i)
                        selected_recordArr.add(vehicleLstItems.get(i))
                        categoryItemClickListener.itemLiveCheck(selected_recordArr)
                    } else {
                        mChecked_Items!!.remove(vehicleLstItems.get(i).tripId)
                        selected_recordArr.remove(vehicleLstItems.get(i))
                        categoryItemClickListener.itemLiveCheck(selected_recordArr)
                    }
                }
            })
            if (mChecked_Items != null && mChecked_Items.get(vehicleLstItems.get(i).tripId) != null) {
                viewHolder.chk_select_trip.setChecked(true)
            } else {
                viewHolder.chk_select_trip.setChecked(false)
            }
        }
    }

     override fun getItemCount(): Int {
        Log.d(TAG, "BusinessAdapter -> getItemCount() " + vehicleLstItems.size)
        if (vehicleLstItems.size > 0) {
            return vehicleLstItems.size
        } else {
            return 0
        }
    }

    inner class ViewHolder constructor(view: View) : RecyclerView.ViewHolder(view) {
        val txt_tripid: TextView
        val txt_distance: TextView
        val txt_startTime: TextView
        val txt_endTime: TextView
        val txt_source: TextView
        val txt_destination: TextView
        val chk_select_trip: CheckBox
        private val layout_parent: LinearLayout? = null

        init {
            txt_tripid = view.findViewById<View>(R.id.txt_tripid) as TextView
            txt_distance = view.findViewById<View>(R.id.txt_distance) as TextView
            txt_startTime = view.findViewById<View>(R.id.txt_startTime) as TextView
            txt_endTime = view.findViewById<View>(R.id.txt_endTime) as TextView
            txt_source = view.findViewById<View>(R.id.txt_source) as TextView
            txt_destination = view.findViewById<View>(R.id.txt_destination) as TextView
            chk_select_trip = view.findViewById<View>(R.id.chk_select_trip) as CheckBox
        }
    }

    init {
        this.vehicleLstItems = vehicleLstItems
        this.categoryItemClickListener = categoryItemClickListener
        selected_recordArr = ArrayList()
    }
}