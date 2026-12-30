package com.aurionpro.gsg_ipms.pdf_task

class ProductModel(product_name: String?, unit: String?, brand_name: String?, category_name: String?) {
    var name: String? = null
    var unitName: String? = null
    var brandName: String? = null
    var categoryName: String? = null

    init {
        name = product_name
        brandName = brand_name
        unitName = unit
        categoryName = category_name
    }
}