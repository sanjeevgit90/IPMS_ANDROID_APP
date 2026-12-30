package com.aurionpro.gsg_ipms.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.interfaces.ItemCheckboxListener
import com.aurionpro.gsg_ipms.model.spinnerDto
import java.util.*

class SpinnerChkAdapter1(context: Context?, textViewResourceId: Int, items: ArrayList<spinnerDto>, orgCheckboxState: HashMap<String, String>, orgSelectedItems: ArrayList<String>, orgSelectedItemIDS: ArrayList<String>, checkboxListener: ItemCheckboxListener) : ArrayAdapter<spinnerDto?>(context!!, textViewResourceId, items as List<spinnerDto?>), Filterable {
    var items = ArrayList<spinnerDto>()
    var itemsFilterList = ArrayList<spinnerDto>()
    private val checkboxListener: ItemCheckboxListener
    private val orgCheckboxState: HashMap<String, String>
    var orgSelectedItems: ArrayList<String>
    var orgSelectedItemIDS: ArrayList<String>

    private inner class ViewHolder {
        lateinit var itemView: TextView
        lateinit var textpassText: TextView
        lateinit var chk1: CheckBox
    }

    fun getlist(): ArrayList<spinnerDto> {
        return items
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var convertView = convertView
        val viewHolder: ViewHolder
        if (convertView == null) {
            convertView = LayoutInflater.from(this.context)
                    .inflate(R.layout.chk_text, parent, false)
            viewHolder = ViewHolder()
            viewHolder.itemView = convertView.findViewById<View>(R.id.textItem) as TextView
            viewHolder.chk1 = convertView.findViewById<View>(R.id.chk1) as CheckBox
            viewHolder.textpassText = convertView.findViewById<View>(R.id.textpassText) as TextView
            /* Utility.setTypeFace(this.getContext(), FontSelect.openSans_Bold, viewHolder.itemView);*/viewHolder.chk1.setOnClickListener {
                val currentCheck = viewHolder.chk1.isChecked
                if (currentCheck) {
                    orgCheckboxState!![items[position].showText] = items[position].passText
                    orgSelectedItems.add(items[position].showText)
                    orgSelectedItemIDS.add(items[position].passText)
                    viewHolder.chk1.isChecked = true
                    checkboxListener.itemClicked(orgCheckboxState, orgSelectedItems, orgSelectedItemIDS)
                } else {
                    orgCheckboxState!!.remove(items[position].showText)
                    orgSelectedItems.remove(items[position].showText)
                    orgSelectedItemIDS.remove(items[position].passText)
                    checkboxListener.itemClicked(orgCheckboxState, orgSelectedItems, orgSelectedItemIDS)
                    viewHolder.chk1.isChecked = false
                }
            }

            viewHolder.chk1.isChecked = orgCheckboxState != null && orgCheckboxState[items[position].showText] != null
            convertView.tag = viewHolder

        } else {
            viewHolder = convertView.tag as ViewHolder
        }
        val item = getItem(position)
        if (item != null) {
            // My layout has only one TextView
            // do whatever you want with your string and long
            viewHolder.itemView.text = item.showText
            viewHolder.textpassText.text = item.passText
        }
        return convertView!!
    }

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
        this.orgCheckboxState = orgCheckboxState
        this.orgSelectedItems = orgSelectedItems
        this.orgSelectedItemIDS = orgSelectedItemIDS
        this.checkboxListener = checkboxListener
    }
}