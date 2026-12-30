package com.aurionpro.gsg_ipms.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Filter
import android.widget.Filterable
import android.widget.TextView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.model.spinnerDto
import java.util.*

class SpinnerAdapter1(context: Context?, textViewResourceId: Int, items: ArrayList<spinnerDto>) : ArrayAdapter<spinnerDto?>(context!!, textViewResourceId, items as List<spinnerDto?>), Filterable {
    var items = ArrayList<spinnerDto>()
    var itemsFilterList = ArrayList<spinnerDto>()

    private inner class ViewHolder {
        var itemView: TextView? = null
        var textpassText: TextView? = null
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var convertView = convertView
        lateinit var viewHolder: ViewHolder
        if (convertView == null) {
            convertView = LayoutInflater.from(this.context)
                    .inflate(R.layout.textcenter, parent, false)
            viewHolder = ViewHolder()
            viewHolder.itemView = convertView.findViewById<View>(R.id.textItem) as TextView
            viewHolder.textpassText = convertView.findViewById<View>(R.id.textpassText) as TextView
            /* Utility.setTypeFace(this.getContext(), FontSelect.openSans_Bold, viewHolder.itemView);*/
            convertView.tag = viewHolder
        } else {
            viewHolder = convertView.tag as ViewHolder
        }
        val item = getItem(position)
        if (item != null) {
            // My layout has only one TextView
            // do whatever you want with your string and long
            viewHolder.itemView!!.text = item.showText
            viewHolder.textpassText!!.text = item.passText
        }
        return convertView!!
    }

    /* private class CountryFilter extends Filter {
        @Override
        protected FilterResults performFiltering(CharSequence charSequence) {
            return null;
        }

        @Override
        protected void publishResults(CharSequence charSequence, FilterResults filterResults) {

        }
    }*/
    /*  public void  performFiltering(CharSequence charSequence) {
          try {
              ArrayList<spinnerDto> filteredList = new ArrayList<>();
              String charString = charSequence.toString();
              if (charString.isEmpty()) {
                  filteredList.addAll(items);
              } else {

                  for (spinnerDto row : items) {

                      // name match condition. this might differ depending on your requirement
                      // here we are looking for name or phone number match
                      if (row.getShowText().toLowerCase().contains(charString.toLowerCase()) */
    /*|| row.getPhone().contains(charSequence)*/ /*) {
                         filteredList.add(row);
                     }
                 }


             }
             items = filteredList;
             notifyDataSetChanged();
         }
         catch (Exception e){
             notifyDataSetChanged();
         }

     //   FilterResults filterResults = new FilterResults();
       // filterResults.values = contactListFiltered;

    }*/
    inner class ValueFilter : Filter() {
        override fun performFiltering(constraint: CharSequence): FilterResults {
            val results = FilterResults()
            if (constraint != null && constraint.length > 0) {
                val filterList = ArrayList<spinnerDto>()
                for (i in itemsFilterList.indices) {
                    if (itemsFilterList[i].showText.toUpperCase()
                                    .contains(constraint.toString().toUpperCase())) {
                        val babydata = spinnerDto(itemsFilterList[i]
                                .showText, itemsFilterList[i]
                                .passText)
                        filterList.add(babydata)
                    }
                }
                results.count = filterList.size
                results.values = filterList
            } else {
                results.count = itemsFilterList.size
                results.values = items
            }
            return results
        }

        override fun publishResults(constraint: CharSequence, results: FilterResults) {
            items.clear()
            items = results.values as ArrayList<spinnerDto>
            notifyDataSetChanged()
        }
    }

    var valueFilter: ValueFilter? = null
    override fun getFilter(): Filter {
        if (valueFilter == null) valueFilter = ValueFilter()
        return valueFilter!!
    }

    init {
        this.items = items
        itemsFilterList = items
    }
}