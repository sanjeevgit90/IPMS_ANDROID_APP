package com.aurionpro.gsg_ipms.adapter1

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.model.spinnerDto
import java.util.*

class DistrictAdapter(var context: Context, var items1: ArrayList<spinnerDto>) : BaseAdapter() {
    var inflter: LayoutInflater
    override fun getCount(): Int {
        return items1.size
    }

    override fun getItem(i: Int): spinnerDto {
        return items1[i]
    }

    override fun getItemId(i: Int): Long {
        return 0
    }

    override fun getView(i: Int, view: View?, viewGroup: ViewGroup): View? {
        var view = view
        val viewHolder: ViewHolder
        if (view == null) {
            view = inflter.inflate(R.layout.textdistrict, null)
            viewHolder = ViewHolder()
            viewHolder.itemView = view.findViewById<View>(R.id.textItem) as TextView
            view.tag = viewHolder
        } else {
            viewHolder = view.tag as ViewHolder
        }
        val item = getItem(i)
        if (item != null) {
            // My layout has only one TextView
            // do whatever you want with your string and long
            viewHolder.itemView?.text = item.showText
            viewHolder.itemView?.hint = item.passText
        }

        /* view = inflter.inflate(R.layout.textdistrict, null);
        //ImageView icon = (ImageView) view.findViewById(R.id.imageView);
        TextView names = (TextView) view.findViewById(R.id.textItem);
        //icon.setImageResource(flags[i]);
        names.setText(items1.get(i).getShowText());*/return view
    }

    private inner class ViewHolder {
        var itemView: TextView? = null
    }

    init {
        inflter = LayoutInflater.from(context)
    }
}