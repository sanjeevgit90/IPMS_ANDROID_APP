package com.aurionpro.gsg_ipms.adapter1

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aurionpro.gsg_ipms.R
import com.aurionpro.gsg_ipms.interfaces.CategoryItemClickListener
import com.aurionpro.gsg_ipms.model.view_rc.RcProductDetailsList1
import com.aurionpro.gsg_ipms.model.viewpo.ProductDetailsList
import com.aurionpro.gsg_ipms.utility.Utility.valueSeparater
import java.math.BigDecimal
import java.util.*

class POProductListAdapter : RecyclerView.Adapter<POProductListAdapter.ViewHolder?> {
    private var mContext: Context
    var TAG = "POApprovalTaskAdapter"
    private var productDetailsLists: List<ProductDetailsList> = ArrayList()
    private var rcproductDetailsLists: List<RcProductDetailsList1> = ArrayList()
    private val categoryItemClickListener: CategoryItemClickListener? = null
    private var frag = 0
    private var buyBillTostate: String
    private var suppState: String

    constructor(context: Context, subMenuDtos: List<ProductDetailsList>, chooseFrag: Int, SuppState: String, BuyBillTostate: String) {
        mContext = context
        productDetailsLists = subMenuDtos
        frag = chooseFrag
        buyBillTostate = BuyBillTostate
        suppState = SuppState
    }

    constructor(context: Context, detailsLists: List<RcProductDetailsList1>, SuppState: String, BuyBillTostate: String) {
        mContext = context
        rcproductDetailsLists = detailsLists
        buyBillTostate = BuyBillTostate
        suppState = SuppState

        //this.frag =chooseFrag;
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context).inflate(R.layout.po_product_item_list, viewGroup,
                false)
        Log.d(TAG, "onCreateViewHolder -> $i")
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        Log.d(TAG, "onBindViewHolder -> $i")
        if (viewHolder != null) {
            try {
                var productdesc: String = ""
                productdesc = if (((productDetailsLists.size > 0))) productDetailsLists[i].productDesc else rcproductDetailsLists[i].productDesc
                if (productDetailsLists.size > 0) {
                    if (productDetailsLists[i].productDesc != null && productDetailsLists[i].description == null) {
                        // cell = new PdfPCell(new Phrase(productDetailsLists.get(i).getProduct()+" ("+productDetailsLists.get(i).getProductDesc()+" )"));
                        productdesc = if (((productDetailsLists.size > 0))) productDetailsLists[i].productDesc else rcproductDetailsLists[i].productDesc
                    } else if (productDetailsLists[i].productDesc == null && productDetailsLists[i].description != null) {
                        // cell = new PdfPCell(new Phrase(productDetailsLists.get(i).getProduct()+" ("+productDetailsLists.get(i).getDescription()+" )"));
                        productdesc = if (((productDetailsLists.size > 0))) productDetailsLists[i].description else rcproductDetailsLists[i].description
                    } else if (productDetailsLists[i].productDesc != null && productDetailsLists[i].description != null) {
                        // cell = new PdfPCell(new Phrase(productDetailsLists.get(i).getProduct()+" ("+productDetailsLists.get(i).getProductDesc()+"-"+productDetailsLists.get(i).getDescription()+" )"));
                        productdesc = if (((productDetailsLists.size > 0))) " (" + productDetailsLists[i].productDesc + "-" + productDetailsLists[i].description + " )" else " (" + rcproductDetailsLists[i].productDesc + "-" + rcproductDetailsLists[i].description + " )"
                    } else {
                        productdesc = ""
                    }
                } else {
                    if (rcproductDetailsLists[i].productDesc != null && rcproductDetailsLists[i].description == null) {
                        // cell = new PdfPCell(new Phrase(productDetailsLists.get(i).getProduct()+" ("+productDetailsLists.get(i).getProductDesc()+" )"));
                        productdesc = if (((productDetailsLists.size > 0))) productDetailsLists[i].productDesc else rcproductDetailsLists[i].productDesc
                    } else if (rcproductDetailsLists[i].productDesc == null && rcproductDetailsLists[i].description != null) {

                        // cell = new PdfPCell(new Phrase(productDetailsLists.get(i).getProduct()+" ("+productDetailsLists.get(i).getDescription()+" )"));
                        productdesc = if (((productDetailsLists.size > 0))) productDetailsLists[i].description else rcproductDetailsLists[i].description
                    } else if (rcproductDetailsLists[i].productDesc != null && rcproductDetailsLists[i].description != null) {

                        // cell = new PdfPCell(new Phrase(productDetailsLists.get(i).getProduct()+" ("+productDetailsLists.get(i).getProductDesc()+"-"+productDetailsLists.get(i).getDescription()+" )"));
                        productdesc = if (((productDetailsLists.size > 0))) " (" + productDetailsLists[i].productDesc + "-" + productDetailsLists[i].description + " )" else " (" + rcproductDetailsLists[i].productDesc + "-" + rcproductDetailsLists[i].description + " )"
                    } else {
                        productdesc = ""
                    }
                }
                val product = if (((productDetailsLists.size > 0))) productDetailsLists[i].product else rcproductDetailsLists[i].product
                val hsnId = if (((productDetailsLists.size > 0))) productDetailsLists[i].hsnId else rcproductDetailsLists[i].hsnId
                val rate = if (((productDetailsLists.size > 0))) productDetailsLists[i].rate else rcproductDetailsLists[i].rate
                val quantity = if (((productDetailsLists.size > 0))) productDetailsLists[i].quantity else rcproductDetailsLists[i].quantity.toDouble()
                val amount = if (((productDetailsLists.size > 0))) productDetailsLists[i].amount else rcproductDetailsLists[i].amount
                val toatalDiscount = if (((productDetailsLists.size > 0))) (productDetailsLists[i].totalDiscount) else (rcproductDetailsLists[i].totalDiscount)
                val cgstAmount = if (((productDetailsLists.size > 0))) productDetailsLists[i].cgstAmount else rcproductDetailsLists[i].cgstAmount
                val cgst = if (((productDetailsLists.size > 0))) productDetailsLists[i].cgst else rcproductDetailsLists[i].cgst
                val sgstAmount = if (((productDetailsLists.size > 0))) productDetailsLists[i].sgstAmount else rcproductDetailsLists[i].sgstAmount
                val sgst = if (((productDetailsLists.size > 0))) productDetailsLists[i].sgst else rcproductDetailsLists[i].sgst
                val igstAmount = if (((productDetailsLists.size > 0))) productDetailsLists[i].igstAmount else rcproductDetailsLists[i].igstAmount
                val igst = if (((productDetailsLists.size > 0))) productDetailsLists[i].igst else rcproductDetailsLists[i].igst
                val finalAmount = if (((productDetailsLists.size > 0))) productDetailsLists[i].finalAmount else rcproductDetailsLists[i].finalAmount
                viewHolder.txtproductname.text = product
                viewHolder.txt_desc.text = productdesc
                viewHolder.txt_hsn_sac.text = hsnId + ""
                viewHolder.txt_rate.text = valueSeparater(rate) + ""
                viewHolder.txt_qty_uom.text = quantity.toString() + ""
                viewHolder.txt_amount.text = valueSeparater(BigDecimal(String.format("%.2f", amount))) + ""
                viewHolder.txt_Disc.text = toatalDiscount.toString() + ""
                viewHolder.txt_cgst.text = valueSeparater(BigDecimal(String.format("%.2f", cgstAmount))) + "(" + cgst + "%)" + ""
                viewHolder.txt_sgst.text = valueSeparater(BigDecimal(String.format("%.2f", sgstAmount))) + "(" + sgst + "%)" + ""
                viewHolder.txt_igst.text = valueSeparater(BigDecimal(String.format("%.2f", igstAmount))) + "(" + igst + "%)" + ""
                viewHolder.txt_final_amt.text = valueSeparater(BigDecimal(String.format("%.2f", finalAmount))) + ""
                if (suppState.equals(buyBillTostate, ignoreCase = true)) {
                    viewHolder.layout_cgst.visibility = View.VISIBLE
                    viewHolder.layout_sgst.visibility = View.VISIBLE
                    viewHolder.layout_igst.visibility = View.GONE
                } else {
                    viewHolder.layout_cgst.visibility = View.GONE
                    viewHolder.layout_sgst.visibility = View.GONE
                    viewHolder.layout_igst.visibility = View.VISIBLE
                }
                val bottom_down = AnimationUtils.loadAnimation(mContext, R.anim.bottom_down)
                val bottom_up = AnimationUtils.loadAnimation(mContext, R.anim.bottom_up)
                viewHolder.txtproductname.setOnClickListener(View.OnClickListener {
                    if (viewHolder.layoutToggle.visibility == View.VISIBLE) {
                        viewHolder.txtproductname.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.arrow, 0)
                        viewHolder.layoutToggle.visibility = View.GONE
                        viewHolder.layoutToggle.startAnimation(bottom_up)
                    } else if (viewHolder.layoutToggle.visibility == View.GONE) {
                        viewHolder.layoutToggle.visibility = View.VISIBLE
                        viewHolder.txtproductname.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.up_arrow, 0)
                        viewHolder.layoutToggle.startAnimation(bottom_up)
                    }
                })
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun getItemCount(): Int {
        try {
            if (productDetailsLists.size < 0 && rcproductDetailsLists.size < 0) {
                return 0 //if both array having no data
            }
            if (productDetailsLists.size > 0) {
                return productDetailsLists.size
            } else return if (rcproductDetailsLists.size > 0) {
                rcproductDetailsLists.size
            } else {
                0
            }
        } catch (e: Exception) {
            return 0
        }
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtproductname: TextView
        val txt_hsn_sac: TextView
        val txt_rate: TextView
        val txt_qty_uom: TextView
        val txt_amount: TextView
        val txt_Disc: TextView
        val txt_cgst: TextView
        val txt_sgst: TextView
        val txt_igst: TextView
        val txt_final_amt: TextView
        val txt_desc: TextView
        val layout_cgst: LinearLayout
        val layout_sgst: LinearLayout
        val layout_igst: LinearLayout
        val layoutToggle: LinearLayout

        init {
            txtproductname = view.findViewById<View>(R.id.txtproductname) as TextView
            txt_desc = view.findViewById<View>(R.id.txt_desc) as TextView
            txt_hsn_sac = view.findViewById<View>(R.id.txt_hsn_sac) as TextView
            txt_rate = view.findViewById<View>(R.id.txt_rate) as TextView
            txt_qty_uom = view.findViewById<View>(R.id.txt_qty_uom) as TextView
            txt_amount = view.findViewById<View>(R.id.txt_amount) as TextView
            txt_Disc = view.findViewById<View>(R.id.txt_Disc) as TextView
            txt_cgst = view.findViewById<View>(R.id.txt_cgst) as TextView
            txt_sgst = view.findViewById<View>(R.id.txt_sgst) as TextView
            txt_igst = view.findViewById<View>(R.id.txt_igst) as TextView
            txt_final_amt = view.findViewById<View>(R.id.txt_final_amt) as TextView
            layout_cgst = view.findViewById<View>(R.id.layout_cgst) as LinearLayout
            layout_sgst = view.findViewById<View>(R.id.layout_sgst) as LinearLayout
            layout_igst = view.findViewById<View>(R.id.layout_igst) as LinearLayout
            layoutToggle = view.findViewById<View>(R.id.layoutToggle) as LinearLayout
        }
    }
}