package com.aurionpro.gsg_ipms.pdf_task

import android.content.Context
import android.os.Environment
import android.text.TextUtils
import android.util.Log
import com.aurionpro.gsg_ipms.model.view_rc.RCViewSearchResult2
import com.aurionpro.gsg_ipms.model.view_rc.RcProductDetailsList1
import com.aurionpro.gsg_ipms.model.view_rc.ViewRCDto
import com.aurionpro.gsg_ipms.model.viewpo.ProductDetailsList
import com.aurionpro.gsg_ipms.model.viewpo.SearchResult
import com.aurionpro.gsg_ipms.model.viewpo.ViewPodto
import com.aurionpro.gsg_ipms.utility.NumberToWordsConverter.convert
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.aurionpro.gsg_ipms.utility.Utility.longToString
import com.aurionpro.gsg_ipms.utility.Utility.valueSeparater
import com.itextpdf.text.*
import com.itextpdf.text.pdf.*
import java.io.File
import java.io.FileOutputStream
import java.math.BigDecimal
import java.text.DecimalFormat
import java.util.*

class ProductListAllPDF private constructor() {
    //creating a PdfWriter variable. PdfWriter class is available at com.itextpdf.text.pdf.PdfWriter
    private var pdfWriter: PdfWriter? = null
    var TAG = "pdf"
    private var viewPodto: SearchResult? = null
    private var viewRCDto: RCViewSearchResult2? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private var buyBilladdress = ""
    private var BuyInvoAddress = ""
    private var BuyShipToAddress = ""
    private var suppAddress = ""
    fun createPDFRC(context: Context, reportName: String, viewRCDto: ViewRCDto): Boolean {
        try {
            sharedPreferenceManager = SharedPreferenceManager.instance
            this.viewRCDto = viewRCDto.searchResults[0]
            ///////////////
            val pdfDir = getPrivateAlbumStorageDir(context, "ss")
            // String mPath11 = pdfFile1.getAbsolutePath()+ reportName+".pdf"; //reportName could be any name

            //constructing the PDF file
            val pdfFile = File(pdfDir, "$reportName.pdf")
            ///////////////
            //Creating a Document with size A4. Document class is available at  com.itextpdf.text.Document
            val document = Document(PageSize.A4)

            //assigning a PdfWriter instance to pdfWriter
            pdfWriter = PdfWriter.getInstance(document, FileOutputStream(pdfFile))

            //PageFooter is an inner class of this class which is responsible to create Header and Footer
            val event: PageHeaderFooter = PageHeaderFooter()
            pdfWriter?.setPageEvent(event)

            //Before writing anything to a document it should be opened first
            document.open()

            //Adding meta-data to the document
            addMetaData(document)
            //Adding Title(s) of the document
            // addTitlePageRC(document);
            //Adding main contents of the document
            addContentRC(document)
            //Closing the document
            document.close()
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }
        return true
    }

    fun createPDFRC(context: Context, reportName: String, viewRCDto: RCViewSearchResult2?): Boolean {
        try {
            sharedPreferenceManager = SharedPreferenceManager.instance
            this.viewRCDto = viewRCDto
            ///////////////
            val pdfDir = getPrivateAlbumStorageDir(context, "ss")
            // String mPath11 = pdfFile1.getAbsolutePath()+ reportName+".pdf"; //reportName could be any name

            //constructing the PDF file
            val pdfFile = File(pdfDir, "$reportName.pdf")
            ///////////////
            //Creating a Document with size A4. Document class is available at  com.itextpdf.text.Document
            val document = Document(PageSize.A4)

            //assigning a PdfWriter instance to pdfWriter
            pdfWriter = PdfWriter.getInstance(document, FileOutputStream(pdfFile))

            //PageFooter is an inner class of this class which is responsible to create Header and Footer
            val event: PageHeaderFooter = PageHeaderFooter()
            pdfWriter?.setPageEvent(event)

            //Before writing anything to a document it should be opened first
            document.open()

            //Adding meta-data to the document
            addMetaData(document)
            //Adding Title(s) of the document
            // addTitlePageRC(document);
            //Adding main contents of the document
            addContentRC(document)
            //Closing the document
            document.close()
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }
        return true
    }

    fun createPDF(context: Context, reportName: String, viewPodto: SearchResult?): Boolean {
        try {
            sharedPreferenceManager = SharedPreferenceManager.instance
            this.viewPodto = viewPodto
            ///////////////
            val pdfDir = getPrivateAlbumStorageDir(context, "ss")
            // String mPath11 = pdfFile1.getAbsolutePath()+ reportName+".pdf"; //reportName could be any name

            // Ensure directory exists
            if (!pdfDir.exists()) {
                pdfDir.mkdirs()
            }


            //constructing the PDF file
            val pdfFile = File(pdfDir, "$reportName.pdf")

            // Delete existing PDF before creating a new one
            if (pdfFile.exists()) {
                pdfFile.delete()
            }
            ///////////////
            //Creating a Document with size A4. Document class is available at  com.itextpdf.text.Document
            val document = Document(PageSize.A4)
            //assigning a PdfWriter instance to pdfWriter
            pdfWriter = PdfWriter.getInstance(document, FileOutputStream(pdfFile))
            //PageFooter is an inner class of this class which is responsible to create Header and Footer
            val event: PageHeaderFooter = PageHeaderFooter()
            pdfWriter?.setPageEvent(event)
            //Before writing anything to a document it should be opened first
            document.open()
            //Adding meta-data to the document
            addMetaData(document)
            //Adding Title(s) of the document
            // addTitlePage(document);
            //Adding main contents of the document
            addContent(document)
            //Closing the document
            document.close()
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }
        return true
    }

    fun createPDF(context: Context, reportName: String, viewPodto: ViewPodto): Boolean {
        try {
            sharedPreferenceManager = SharedPreferenceManager.instance
            this.viewPodto = viewPodto.searchResults[0]
            ///////////////
            val pdfDir = getPrivateAlbumStorageDir(context, "ss")
            // String mPath11 = pdfFile1.getAbsolutePath()+ reportName+".pdf"; //reportName could be any name

            //constructing the PDF file
            val pdfFile = File(pdfDir, "$reportName.pdf")
            ///////////////
            //Creating a Document with size A4. Document class is available at  com.itextpdf.text.Document
            val document = Document(PageSize.A4)
            //assigning a PdfWriter instance to pdfWriter
            pdfWriter = PdfWriter.getInstance(document, FileOutputStream(pdfFile))
            //PageFooter is an inner class of this class which is responsible to create Header and Footer
            val event: PageHeaderFooter = PageHeaderFooter()
            pdfWriter?.setPageEvent(event)
            //Before writing anything to a document it should be opened first
            document.open()
            //Adding meta-data to the document
            addMetaData(document)
            //Adding Title(s) of the document
            // addTitlePage(document);
            //Adding main contents of the document
            addContent(document)
            //Closing the document
            document.close()
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }
        return true
    }

    fun getPrivateAlbumStorageDir(context: Context, albumName: String?): File {
        // Get the directory for the app's private pictures directory.
        // String baseDir = Environment.getExternalStorageDirectory().getAbsolutePath();
        val fileName = "myFile.txt"
        // File file = new File(baseDir + "/" + albumName); //external storage
        val file = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), albumName) // inside the app external user can see
        //File file = new File(context.getDir(Environment.DIRECTORY_DOCUMENTS,Context.MODE_PRIVATE), albumName); //inside the app user can not see
        if (!file.exists()) {
            file.mkdir()
            // Log.e("dfdf", "Directory not created");
        }
        return file
    }

    fun getPrivateAlbumStorageDir1(context: Context?, albumName: String): File {
        // Get the directory for the app's private pictures directory.
        val baseDir = Environment.getExternalStorageDirectory().absolutePath
        /*      File file = new File(context.getExternalFilesDir(
                Environment.DIRECTORY_DOCUMENTS), albumName)*/
        val file = File("$baseDir/$albumName") //external storage
        // File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), albumName); // inside the app external user can see
        if (!file.exists()) {
            file.mkdir()
            // Log.e("dfdf", "Directory not created");
        }
        return file
    }

    private val searchResults: List<SearchResult>? = null

    /**
     * In this method the main contents of the documents are added
     *
     * @param document
     * @throws DocumentException
     */
    @Throws(DocumentException::class)
    private fun addContent(document: Document) {
        val reportBody = Paragraph()
        reportBody.font = FONT_BODY
        //  searchResults = viewPodto.getSearchResults();
        // Creating a table
        createTable1(reportBody)
        //createProductListTable(reportBody);
        document.add(reportBody)
    }

    @Throws(DocumentException::class)
    private fun addContentRC(document: Document) {
        val reportBody = Paragraph()
        reportBody.font = FONT_BODY
        //  searchResults = viewPodto.getSearchResults();
        // Creating a table
        createTable1RC(reportBody)
        // createProductListTableRC(reportBody);
        document.add(reportBody)
    }

    @Throws(BadElementException::class)
    private fun createProductListTable(): PdfPTable? {

        //addEmptyLine(productbody, 1);
        var table: PdfPTable? = null
        try {
            var table_size = 0
            val po = viewPodto
            if (po!!.currency.equals("INR", ignoreCase = true)) {
                if (po.suppState.toUpperCase().equals(po.buyBillToState.toUpperCase(), ignoreCase = true)) {
                    val columnWidths = floatArrayOf(3f, 8f, 5f, 4f, 5f, 4f, 3f, 5f, 5f, 5f) // 10 - cgst,sgst
                    table = PdfPTable(columnWidths)
                    table_size = 10
                } else {
                    val columnWidths = floatArrayOf(3f, 9f, 5f, 4f, 5f, 4f, 3f, 5f, 6f) // 9 - igst
                    table = PdfPTable(columnWidths)
                    table_size = 9
                }
            } else {
                val columnWidths = floatArrayOf(3f, 9f, 5f, 4f, 5f, 4f, 3f, 5f, 6f) // 9 - non INR tax
                table = PdfPTable(columnWidths)
                table_size = 9
            }
            table.widthPercentage = 100f //set table with 100% (full page)
            table.defaultCell.isUseAscender = true
            val bdo: BigDecimal? = null


            //product list  table headers 5
            var cell = PdfPCell(Phrase("Sr.No:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_LEFT
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f

            //cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)
            cell = PdfPCell(Phrase("Product:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_CENTER
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            // cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)
            cell = PdfPCell(Phrase("HSN/SAC:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_LEFT
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            //  cell.setPadding(5);
            // cell.setBorder(NO_BORDER);
            table.addCell(cell)
            cell = PdfPCell(Phrase("Rate:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_LEFT
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            // cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)
            cell = PdfPCell(Phrase("Qty(UOM):",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_LEFT
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            //  cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)
            cell = PdfPCell(Phrase("Amt:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_LEFT
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            // cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)
            cell = PdfPCell(Phrase("Disc:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_LEFT
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            // cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)
            ///
            if (po.currency.equals("INR", ignoreCase = true)) {
                if (po.suppState.toUpperCase().equals(po.buyBillToState.toUpperCase(), ignoreCase = true)) {
                    cell = PdfPCell(Phrase("CGST", FONT_TABLE_HEADER))
                    cell.horizontalAlignment = Element.ALIGN_LEFT
                    cell.backgroundColor = GrayColor(0.90f)
                    cell.verticalAlignment = Element.ALIGN_MIDDLE
                    //cell.setBackgroundColor(new GrayColor(0.90f));
                    cell.fixedHeight = 15f
                    // cell.setPadding(5);
                    // cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                    cell = PdfPCell(Phrase("SGST", FONT_TABLE_HEADER))
                    cell.backgroundColor = GrayColor(0.90f)
                    cell.horizontalAlignment = Element.ALIGN_LEFT
                    cell.verticalAlignment = Element.ALIGN_MIDDLE
                    //cell.setBackgroundColor(new GrayColor(0.90f));
                    cell.fixedHeight = 15f
                    // cell.setPadding(5);
                    // cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                } else {
                    cell = PdfPCell(Phrase("IGST", FONT_TABLE_HEADER))
                    cell.backgroundColor = GrayColor(0.90f)
                    cell.horizontalAlignment = Element.ALIGN_LEFT
                    cell.verticalAlignment = Element.ALIGN_MIDDLE
                    //cell.setBackgroundColor(new GrayColor(0.90f));
                    cell.fixedHeight = 15f
                    // cell.setPadding(5);
                    // cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                }
            } else {
                cell = PdfPCell(Phrase("Tax", FONT_TABLE_HEADER))
                cell.backgroundColor = GrayColor(0.90f)
                cell.horizontalAlignment = Element.ALIGN_LEFT
                cell.verticalAlignment = Element.ALIGN_MIDDLE
                //cell.setBackgroundColor(new GrayColor(0.90f));
                cell.fixedHeight = 15f
                // cell.setPadding(5);
                // cell.setBorder(NO_BORDER);
                table.addCell(cell)
            }
            ////
            /*   if (viewPodto.getSuppState().equalsIgnoreCase(viewPodto.getBuyBillToState())) {
            cell = new PdfPCell(new Phrase("CGST:",
                    FONT_TABLE_HEADER11));
            cell.setHorizontalAlignment(Element.ALIGN_LEFT);
            cell.setBackgroundColor(new GrayColor(0.90f));
            cell.setFixedHeight(15);
            // cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell);

            cell = new PdfPCell(new Phrase("SGST:",
                    FONT_TABLE_HEADER11));
            cell.setHorizontalAlignment(Element.ALIGN_LEFT);
            cell.setBackgroundColor(new GrayColor(0.90f));
            cell.setFixedHeight(15);
            // cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell);
        } else {
            cell = new PdfPCell(new Phrase("IGST:",
                    FONT_TABLE_HEADER11));
            cell.setHorizontalAlignment(Element.ALIGN_LEFT);
            cell.setBackgroundColor(new GrayColor(0.90f));
            cell.setFixedHeight(15);
            // cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell);
        }*/cell = PdfPCell(Phrase("Final Amt:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_RIGHT
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            //cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)

            // ----product list dynamicadding  data 5
            //End of adding table headers

            //This method will generate some static data for the table

            //Adding data into table
            var productDetailsLists: List<ProductDetailsList>? = null
            val total_amt = 0.0
            val TAX_cgstsgst_amt = 0.0
            productDetailsLists = viewPodto!!.productDetailsList
            if (productDetailsLists == null) {
                productDetailsLists = ArrayList()
            }
            if (productDetailsLists.size > 0) {
                for (i in productDetailsLists.indices) { //

                    // total_amt = total_amt + productDetailsLists.get(i).getAmount();
                    // TAX_cgstsgst_amt = TAX_cgstsgst_amt + (productDetailsLists.get(i).getCgstAmount() + productDetailsLists.get(i).getSgstAmount());
                    cell = PdfPCell(Phrase((i + 1).toString(), PRODUCT_FONT))
                    // cell.setFixedHeight(28);
                    //cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                    cell.horizontalAlignment = Element.ALIGN_CENTER
                    cell.setPadding(5f)
                    cell = if (productDetailsLists[i].productDesc != null && productDetailsLists[i].description == null) {
                        PdfPCell(Phrase(productDetailsLists[i].product + " (" + productDetailsLists[i].productDesc + " )", PRODUCT_FONT))
                    } else if (productDetailsLists[i].productDesc == null && productDetailsLists[i].description != null) {
                        PdfPCell(Phrase(productDetailsLists[i].product + " (" + productDetailsLists[i].description + " )", PRODUCT_FONT))
                    } else if (productDetailsLists[i].productDesc != null && productDetailsLists[i].description != null) {
                        PdfPCell(Phrase(productDetailsLists[i].product + " (" + productDetailsLists[i].productDesc + "-" + productDetailsLists[i].description + " )", PRODUCT_FONT))
                    } else {
                        PdfPCell(Phrase(productDetailsLists[i].product, PRODUCT_FONT))
                    }

                    // cell.setFixedHeight(28);
                    // cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                    cell = PdfPCell(Phrase(productDetailsLists[i].hsnId, PRODUCT_FONT))
                    // cell.setFixedHeight(28);
                    //cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                    cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].rate))), PRODUCT_FONT))
                    // cell.setFixedHeight(28);
                    //cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                    cell = PdfPCell(Phrase(productDetailsLists[i].quantity.toString(), PRODUCT_FONT))
                    // cell.setFixedHeight(28);
                    //cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                    cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].amount))), PRODUCT_FONT))
                    //  cell.setFixedHeight(28);
                    // cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                    cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].totalDiscount))), PRODUCT_FONT))


                    // cell.setFixedHeight(28);
                    // cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                    /* if (viewPodto.getSuppState().equalsIgnoreCase(viewPodto.getBuyBillToState())) {
                    cell = new PdfPCell(new Phrase(String.valueOf(new BigDecimal(String.format("%.2f", productDetailsLists.get(i).getCgstAmount()))) + "\n(" + productDetailsLists.get(i).getCgst() + "%)"));
                    // cell.setFixedHeight(28);
                    // cell.setBorder(NO_BORDER);
                    table.addCell(cell);
                    cell = new PdfPCell(new Phrase(String.valueOf(new BigDecimal(String.format("%.2f", productDetailsLists.get(i).getSgstAmount()))) + "\n(" + productDetailsLists.get(i).getSgst() + "%)"));
                    // cell.setFixedHeight(28);
                    // cell.setBorder(NO_BORDER);
                    table.addCell(cell);
                } else {
                    // cell = new PdfPCell(new Phrase(String.valueOf(new BigDecimal(productDetailsLists.get(i).getIgstAmount()))+"("+productDetailsLists.get(i).getIgst()+"%)"));
                    cell = new PdfPCell(new Phrase(String.valueOf(new BigDecimal(String.format("%.2f", productDetailsLists.get(i).getIgstAmount()))) + "\n(" + productDetailsLists.get(i).getIgst() + "%)"));

                    // cell.setFixedHeight(28);
                    // cell.setBorder(NO_BORDER);
                    table.addCell(cell);
                }*/

                    //////
                    if (po.currency.equals("INR", ignoreCase = true)) {
                        // cgst, sgst or igst
                        if (po.suppState.toUpperCase().equals(po.buyBillToState.toUpperCase(), ignoreCase = true)) {
                            cell = PdfPCell(Phrase("""
    ${valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].cgstAmount)))}
    (${productDetailsLists[i].cgst}%)
    """.trimIndent(), PRODUCT_FONT))
                            // cell.setFixedHeight(28);
                            // cell.setBorder(NO_BORDER);
                            table.addCell(cell)
                            cell = PdfPCell(Phrase("""
    ${valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].sgstAmount)))}
    (${productDetailsLists[i].sgst}%)
    """.trimIndent(), PRODUCT_FONT))
                            // cell.setFixedHeight(28);
                            // cell.setBorder(NO_BORDER);
                            table.addCell(cell)
                        } else {
                            cell = PdfPCell(Phrase("""
    ${valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].igstAmount)))}
    (${productDetailsLists[i].igst}%)
    """.trimIndent(), PRODUCT_FONT))
                            // cell.setFixedHeight(28);
                            // cell.setBorder(NO_BORDER);
                            table.addCell(cell)
                        }
                    } else {
                        cell = PdfPCell(Phrase("""
    ${valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].igstAmount)))}
    (${productDetailsLists[i].igst}%)
    """.trimIndent(), PRODUCT_FONT))
                        // cell.setFixedHeight(28);
                        // cell.setBorder(NO_BORDER);
                        table.addCell(cell)
                    }

                    ///////
                    cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].finalAmount))), PRODUCT_FONT))
                    //  cell.setFixedHeight(28);
                    // cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                    //////////////
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return table

        // productbody.add(table);
    }

    @Throws(BadElementException::class)
    private fun createProductListTableRC(): PdfPTable? {

        //  addEmptyLine(productbody, 1);
        var table: PdfPTable? = null
        try {
            var table_size = 0
            //suppState
            // buyBillToState
            if (viewRCDto!!.suppState.equals(viewRCDto!!.buyBillToState, ignoreCase = true)) {
                val columnWidths = floatArrayOf(1f, 4f, 2f, 2f, 2f, 2f, 1f, 2f, 2f, 2f) //10
                table = PdfPTable(columnWidths)
                table_size = 10
            } else {
                val columnWidths = floatArrayOf(1f, 4f, 2f, 2f, 2f, 2f, 2f, 2f, 3f) //total 8 columns and their width. The first three columns will take the same width and the fourth one will be 5/2.
                table = PdfPTable(columnWidths)
                table_size = 9
            }

            // float[] columnWidths = {1,4,2,2,2,2,2,2}; //total 8 columns and their width. The first three columns will take the same width and the fourth one will be 5/2.
            //   table = new PdfPTable(columnWidths);
            table.widthPercentage = 100f //set table with 100% (full page)
            table.defaultCell.isUseAscender = true
            val bdo: BigDecimal? = null

            //Adding table headers 1
            var cell = PdfPCell(Phrase("Sr.No:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_LEFT
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            table.addCell(cell)
            cell = PdfPCell(Phrase("Product:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_CENTER
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            // cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)
            cell = PdfPCell(Phrase("HSN/SAC:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_RIGHT
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            //  cell.setPadding(5);
            // cell.setBorder(NO_BORDER);
            table.addCell(cell)
            cell = PdfPCell(Phrase("Rate:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_CENTER
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            // cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)
            cell = PdfPCell(Phrase("Qty(UOM):",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_RIGHT
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            //  cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)
            cell = PdfPCell(Phrase("Amt:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_CENTER
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            // cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)
            cell = PdfPCell(Phrase("Disc:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_CENTER
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            // cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)
            if (viewRCDto!!.suppState.equals(viewRCDto!!.buyBillToState, ignoreCase = true)) {
                cell = PdfPCell(Phrase("CGST:",
                        FONT_TABLE_HEADER))
                cell.horizontalAlignment = Element.ALIGN_CENTER
                cell.verticalAlignment = Element.ALIGN_MIDDLE
                cell.backgroundColor = GrayColor(0.90f)
                cell.fixedHeight = 15f
                // cell.setPadding(5);
                //cell.setBorder(NO_BORDER);
                table.addCell(cell)
                cell = PdfPCell(Phrase("SGST:",
                        FONT_TABLE_HEADER))
                cell.horizontalAlignment = Element.ALIGN_CENTER
                cell.verticalAlignment = Element.ALIGN_MIDDLE
                cell.backgroundColor = GrayColor(0.90f)
                cell.fixedHeight = 15f
                table.addCell(cell)
            } else {
                cell = PdfPCell(Phrase("IGST:",
                        FONT_TABLE_HEADER))
                cell.horizontalAlignment = Element.ALIGN_CENTER
                cell.verticalAlignment = Element.ALIGN_MIDDLE
                cell.backgroundColor = GrayColor(0.90f)
                cell.fixedHeight = 15f
                // cell.setPadding(5);
                //cell.setBorder(NO_BORDER);
                table.addCell(cell)
            }
            cell = PdfPCell(Phrase("Final Amt:",
                    FONT_TABLE_HEADER))
            cell.horizontalAlignment = Element.ALIGN_CENTER
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.backgroundColor = GrayColor(0.90f)
            cell.fixedHeight = 15f
            //cell.setPadding(5);
            //cell.setBorder(NO_BORDER);
            table.addCell(cell)

            // ----product list dynamicadding  data 5
            //End of adding table headers

            //This method will generate some static data for the table

            //Adding data into table
            var productDetailsLists: List<RcProductDetailsList1>? = null
            val rcproductDetailsLists: List<RcProductDetailsList1>? = null
            val total_amt = 0.0
            val TAX_cgstsgst_amt = 0.0
            productDetailsLists = viewRCDto!!.rcproductDetailsList
            if (productDetailsLists == null) {
                productDetailsLists = ArrayList()
            }
            if (productDetailsLists.size > 0) {
                for (i in productDetailsLists.indices) { //

                    // total_amt = total_amt + productDetailsLists.get(i).getAmount();
                    // TAX_cgstsgst_amt = TAX_cgstsgst_amt + (productDetailsLists.get(i).getCgstAmount() + productDetailsLists.get(i).getSgstAmount());
                    cell = PdfPCell(Phrase((i + 1).toString()))
                    // cell.setFixedHeight(28);
                    //cell.setBorder(NO_BORDER);
                    table.addCell(cell)
                    cell.horizontalAlignment = Element.ALIGN_CENTER
                    // cell.setPadding(5);
                    cell = if (productDetailsLists[i].productDesc != null && productDetailsLists[i].description == null) {
                        PdfPCell(Phrase(productDetailsLists[i].product + " (" + productDetailsLists[i].productDesc + " )", PRODUCT_FONT))
                    } else if (productDetailsLists[i].productDesc == null && productDetailsLists[i].description != null) {
                        PdfPCell(Phrase(productDetailsLists[i].product + " (" + productDetailsLists[i].description + " )", PRODUCT_FONT))
                    } else if (productDetailsLists[i].productDesc != null && productDetailsLists[i].description != null) {
                        PdfPCell(Phrase(productDetailsLists[i].product + " (" + productDetailsLists[i].productDesc + "-" + productDetailsLists[i].description + " )", PRODUCT_FONT))
                    } else {
                        PdfPCell(Phrase(productDetailsLists[i].product, PRODUCT_FONT))
                    }

                    // cell.setFixedHeight(28);
                    // cell.setBorder(NO_BORDER);
                    //  cell.setPadding(5);
                    table.addCell(cell)
                    cell = PdfPCell(Phrase(productDetailsLists[i].hsnId, PRODUCT_FONT))
                    // cell.setFixedHeight(28);
                    //cell.setBorder(NO_BORDER);
                    // cell.setPadding(5);
                    table.addCell(cell)
                    cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].rate))), PRODUCT_FONT))
                    // cell.setFixedHeight(28);
                    //cell.setBorder(NO_BORDER);
                    // cell.setPadding(5);
                    table.addCell(cell)
                    cell = PdfPCell(Phrase(productDetailsLists[i].quantity.toString(), PRODUCT_FONT))
                    // cell.setFixedHeight(28);
                    //cell.setBorder(NO_BORDER);
                    // cell.setPadding(5);
                    table.addCell(cell)
                    cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].amount))), PRODUCT_FONT))
                    //  cell.setFixedHeight(28);
                    // cell.setBorder(NO_BORDER);
                    // cell.setPadding(5);
                    table.addCell(cell)
                    cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].totalDiscount))), PRODUCT_FONT))

                    // cell.setFixedHeight(28);
                    // cell.setBorder(NO_BORDER);
                    //cell.setPadding(5);
                    table.addCell(cell)
                    // double famount=0.0;
                    if (viewRCDto!!.suppState.equals(viewRCDto!!.buyBillToState, ignoreCase = true)) {
                        cell = PdfPCell(Phrase("""
    ${valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].cgstAmount)))}
    (${productDetailsLists[i].cgst}%)
    """.trimIndent(), PRODUCT_FONT))

                        // cell.setFixedHeight(28);
                        // cell.setBorder(NO_BORDER);
                        //cell.setPadding(5);
                        table.addCell(cell)
                        cell = PdfPCell(Phrase("""
    ${valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].sgstAmount)))}
    (${productDetailsLists[i].sgst}%)
    """.trimIndent(), PRODUCT_FONT))
                        // cell.setFixedHeight(28);
                        // cell.setBorder(NO_BORDER);
                        //cell.setPadding(5);
                        // famount =(productDetailsLists.get(i).getAmount()+ productDetailsLists.get(i).getCgstAmount()+productDetailsLists.get(i).getSgstAmount());
                        table.addCell(cell)
                    } else {
                        cell = PdfPCell(Phrase("""
    ${valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].igstAmount)))}
    (${productDetailsLists[i].igst}%)
    """.trimIndent(), PRODUCT_FONT))
                        // cell.setFixedHeight(28);
                        // cell.setBorder(NO_BORDER);
                        //cell.setPadding(5);
                        table.addCell(cell)
                        //famount =(productDetailsLists.get(i).getAmount()+ productDetailsLists.get(i).getIgstAmount());
                    }
                    cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", productDetailsLists[i].finalAmount))), PRODUCT_FONT))
                    //  cell.setFixedHeight(28);
                    // cell.setBorder(NO_BORDER);
                    //  cell.setPadding(5);
                    table.addCell(cell)
                    //////////////
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return table
    }

    @Throws(BadElementException::class)
    private fun createTable1(reportBody: Paragraph) {
        buyBilladdress = ""
        BuyInvoAddress = ""
        BuyShipToAddress = ""
        suppAddress = ""
        val po = viewPodto
        val columnWidths = floatArrayOf(5f, 5f, 5f) //total 4 columns and their width. The first three columns will take the same width and the fourth one will be 5/2.
        val table = PdfPTable(columnWidths)
        table.widthPercentage = 100f //set table with 100% (full page)
        table.isSplitLate = false
        table.headerRows = 4
        table.defaultCell.isUseAscender = true

        //title on page
        var cell = PdfPCell(Phrase("PURCHASE ORDER\n", FONT_TITLE))
        cell.horizontalAlignment = Element.ALIGN_CENTER
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 3
        cell.border = 0
        cell.paddingBottom = 20f
        table.addCell(cell)
        var p = Phrase()

        //1st row 1st column
        p.add(Chunk("Invoice to Address.:\n", FONT_TABLE_HEADER))
        if (po!!.invoicetoaddressforhistory != null) {
            BuyInvoAddress += """
                ${po.invoicetoaddressforhistory}
                
                """.trimIndent()
        }
        if (po.buyContactPerson != null) {
            BuyInvoAddress += """
                Contact Person: ${po.invoicetocontact}
                
                """.trimIndent()
        }
        if (po.buyMobNo != null) {
            BuyInvoAddress += """
                Phone No. ${po.invoicetophone}
                
                """.trimIndent()
        }
        if (po.buyEmail != null) {
            BuyInvoAddress += """
                Email: ${po.invoicetoemail}
                
                """.trimIndent()
        }
        p.add(Chunk("""
    ${po.invoicetoname}
    
    """.trimIndent(), FONT_TABLE_HEADER))
        p.add(Chunk(BuyInvoAddress, FONT_BODY))
        cell = PdfPCell(Phrase(p))
        // cell.setHorizontalAlignment(Element.ALIGN_LEFT); // alignment
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setBorder(0);
        table.addCell(cell)

        //1st row 2nd column
        p = Phrase()
        p.add(Chunk("Order No.:\n", FONT_TABLE_HEADER))
        p.add(Chunk(po.purchaseOrderNo, FONT_BODY))
        if (!TextUtils.isEmpty(po.isAmendedFlag)) {
            if (po.isAmendedFlag.equals("YES", ignoreCase = true)) {
                p.add(Chunk("\n\nOld Order No.:\n", FONT_TABLE_HEADER))
                p.add(Chunk(po.oldPoNo, FONT_BODY))
            }
        }
        p.add(Chunk("\n\nOrder Type.:\n", FONT_TABLE_HEADER))
        p.add(Chunk(po.orderType, FONT_BODY))
        p.add(Chunk("\n\nSupplier's Ref.:\n", FONT_TABLE_HEADER))
        if (!TextUtils.isEmpty(po.suppliersReference)) {
            p.add(Chunk(po.suppliersReference, FONT_BODY))
        }
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        // cell.setBorder(NO_BORDER);
        table.addCell(cell)

        //1st row 3rd column
        p = Phrase()
        p.add(Chunk("Order Date.:\n", FONT_TABLE_HEADER))
        p.add(Chunk(longToString(po.orderDate), FONT_BODY))
        if (!TextUtils.isEmpty(po.isAmendedFlag)) {
            if (po.isAmendedFlag.equals("YES", ignoreCase = true)) {
                p.add(Chunk("\n\nOld Order Date.:\n", FONT_TABLE_HEADER))
                p.add(Chunk(longToString(po.oldPoDate), FONT_BODY))
            }
        }
        p.add(Chunk("\n\nMode / Terms Of Payment.:\n", FONT_TABLE_HEADER))
        p.add(Chunk(po.modeOfPayment, FONT_BODY))
        p.add(Chunk("\n\nOther Reference(s).:\n", FONT_TABLE_HEADER))
        if (!TextUtils.isEmpty(po.otherReference)) {
            p.add(Chunk(po.otherReference, FONT_BODY))
        }
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        // cell.setBackgroundColor(new GrayColor(0.90f));
        // cell.setFixedHeight(25);
        // cell.setBorder(NO_BORDER);
        table.addCell(cell)


        //2nd row 1st column
        p = Phrase()
        p.add(Chunk("Delivery Term.: ", FONT_TABLE_HEADER))
        p.add(Chunk(po.deliveryTerm, FONT_BODY))
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        // cell.setBackgroundColor(new GrayColor(0.90f));
        // cell.setFixedHeight(25);
        // cell.setBorder(NO_BORDER);
        table.addCell(cell)

        //2nd row 2nd column
        p = Phrase()
        p.add(Chunk("Dispatch Through.: ", FONT_TABLE_HEADER))
        p.add(Chunk(po.dispatchThrough, FONT_BODY))
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        // cell.setBackgroundColor(new GrayColor(0.90f));
        // cell.setFixedHeight(25);
        // cell.setBorder(NO_BORDER);
        table.addCell(cell)

        //2nd row 3rd column
        p = Phrase()
        p.add(Chunk("Currency.: ", FONT_TABLE_HEADER))
        p.add(Chunk(po.currency, FONT_BODY))
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        // cell.setBackgroundColor(new GrayColor(0.90f));
        // cell.setFixedHeight(25);
        // cell.setBorder(NO_BORDER);
        table.addCell(cell)

// --------
        //3rd row 1st column
        p = Phrase()
        p.add(Chunk("Supplier Address.:\n", FONT_TABLE_HEADER))
        p.add(Chunk("""
    ${po.suppliernameforhistory}
    
    """.trimIndent(), FONT_TABLE_HEADER))
        if (po.supplieraddress != null) {
            suppAddress += """
                ${po.supplieraddress}
                
                """.trimIndent()
        }
        if (po.suppliercontact != null) {
            suppAddress += """
                Contact Person: ${po.suppliercontact}
                
                """.trimIndent()
        }
        if (po.supplierphone != null) {
            suppAddress += """
                Phone No. ${po.supplierphone}
                
                """.trimIndent()
        }
        if (po.supplieremail != null) {
            suppAddress += """
                Email: ${po.supplieremail}
                
                """.trimIndent()
        }
        p.add(Chunk(suppAddress, FONT_BODY))
        p.add(Chunk("GST No.: ", FONT_TABLE_HEADER))
        if (!TextUtils.isEmpty(po.billFromGstNo)) {
            p.add(Chunk("""
    ${po.billFromGstNo}
    
    """.trimIndent(), FONT_BODY))
            //suppAddress += "GST No.: " + po.getBillFromGstNo() + "\n";
        } else {
            p.add(Chunk("NA\n", FONT_BODY))
        }
        cell = PdfPCell(p)
        // cell.setHorizontalAlignment(Element.ALIGN_LEFT); // alignment
        cell.verticalAlignment = Element.ALIGN_TOP
        table.addCell(cell)


        // --------
        //3rd row 2nd column
        p = Phrase()
        p.add(Chunk("Bill To Address.:\n", FONT_TABLE_HEADER))
        p.add(Chunk("""
    ${po.billtoname}
    
    """.trimIndent(), FONT_TABLE_HEADER))
        if (po.billtoaddressforhistory != null) {
            buyBilladdress += """
                ${po.billtoaddressforhistory}
                
                """.trimIndent()
        }
        if (po.billtocontact != null) {
            buyBilladdress += """
                Contact Person: ${po.billtocontact}
                
                """.trimIndent()
        }
        if (po.billtophone != null) {
            buyBilladdress += """
                Phone No. ${po.billtophone}
                
                """.trimIndent()
        }
        if (po.billtoemail != null) {
            buyBilladdress += """
                Email: ${po.billtoemail}
                
                """.trimIndent()
        }
        p.add(Chunk(buyBilladdress, FONT_BODY))
        p.add(Chunk("GST No.: ", FONT_TABLE_HEADER))
        if (!TextUtils.isEmpty(po.billtogstin)) {
            p.add(Chunk("""
    ${po.billtogstin}
    
    """.trimIndent(), FONT_BODY))
            //buyBilladdress += "GST No.: " + po.getBilltogstin() + "\n";
        } else {
            p.add(Chunk("NA\n", FONT_BODY))
        }
        cell = PdfPCell(p)
        // cell.setHorizontalAlignment(Element.ALIGN_LEFT); // alignment
        cell.verticalAlignment = Element.ALIGN_TOP
        table.addCell(cell)

        // --------
        //3rd row 3rd column
        p = Phrase()
        p.add(Chunk("Ship To Address.:\n", FONT_TABLE_HEADER))
        p.add(Chunk("""
    ${po.shiptoname}
    
    """.trimIndent(), FONT_TABLE_HEADER))
        if (po.billtoaddressforhistory != null) {
            BuyShipToAddress += """
                ${po.shiptoaddressforhistory}
                
                """.trimIndent()
        }
        if (po.billtocontact != null) {
            BuyShipToAddress += """
                Contact Person: ${po.shiptocontact}
                
                """.trimIndent()
        }
        if (po.billtophone != null) {
            BuyShipToAddress += """
                Phone No. ${po.shiptophone}
                
                """.trimIndent()
        }
        if (po.billtoemail != null) {
            BuyShipToAddress += """
                Email: ${po.shiptoemail}
                
                """.trimIndent()
        }
        p.add(Chunk(BuyShipToAddress, FONT_BODY))
        cell = PdfPCell(p)
        // cell.setHorizontalAlignment(Element.ALIGN_LEFT); // alignment
        cell.verticalAlignment = Element.ALIGN_TOP
        table.addCell(cell)


        //nested inner table for product details
        //adding product details
        //if po is amended
        var productTable: PdfPTable? = null

        /*PurchaseOrderView oldPO = null;
        if(!StringUtils.isEmpty(po.getIsAmendedFlag())) {
            if(po.getIsAmendedFlag().equalsIgnoreCase("YES")) {
                //productTable = productListTable(po,"Amendment Details");
                oldPO = purchaseOrderDao.getPurchaseOrderInfo(po.getOldPoId());
            } else {
                productTable = productListTable(po,null);
            }
        }

        if(oldPO != null)
            productTable = productListTable(po,"Amendment Details");
        else
            productTable = productListTable(po,null);*/productTable = createProductListTable()
        cell = PdfPCell()
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 3
        cell.addElement(productTable)
        table.addCell(cell)

        ///
        //------
        //5th row 1st column
        //total excluding taxes
        cell = PdfPCell(Phrase("Total Excluding Taxes", FONT_BODY))
        cell.horizontalAlignment = Element.ALIGN_RIGHT
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 2
        table.addCell(cell)

        //5th row 2nd column
        cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", po.totalWithoutTaxes))), FONT_BODY))
        cell.horizontalAlignment = Element.ALIGN_RIGHT
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        table.addCell(cell)

        //6th row 1st column
        //total taxes
        cell = PdfPCell(Phrase("Total Taxes", FONT_BODY))
        cell.horizontalAlignment = Element.ALIGN_RIGHT
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 2
        table.addCell(cell)

        //6th row 2nd column
        cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", po.totalTaxes))), FONT_BODY))
        cell.horizontalAlignment = Element.ALIGN_RIGHT
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        table.addCell(cell)

        //total discount for non INR po
        if (!po.currency.equals("INR", ignoreCase = true)) {
            cell = PdfPCell(Phrase("Discount", FONT_BODY))
            cell.horizontalAlignment = Element.ALIGN_RIGHT
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            cell.colspan = 2
            table.addCell(cell)
            cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", po.discountAmt))), FONT_BODY))
            cell.horizontalAlignment = Element.ALIGN_RIGHT
            cell.verticalAlignment = Element.ALIGN_MIDDLE
            table.addCell(cell)
        }

        //grand total
        cell = PdfPCell(Phrase("Grand Total", FONT_TABLE_HEADER))
        cell.horizontalAlignment = Element.ALIGN_RIGHT
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 2
        table.addCell(cell)
        cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", po.grandTotal))), FONT_TABLE_HEADER))
        cell.horizontalAlignment = Element.ALIGN_RIGHT
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        table.addCell(cell)

        //NEXT ROW

        //amount in words
        var amountInWords = ""
        val df = DecimalFormat("0.00")
        p = Phrase()
        p.add(Chunk("Amount in words.: ", FONT_BODY))
        if (!po.currency.equals("INR", ignoreCase = true)) {
            val formattedValue = df.format(po.grandTotal)
            if (formattedValue.contains(".")) {
                val grandTotalArray = formattedValue.split(".").toTypedArray()
                amountInWords += convert(grandTotalArray[0].toInt())
                if (!grandTotalArray[1].equals("00", ignoreCase = true)) {
                    amountInWords += " And "
                    amountInWords += convert(grandTotalArray[1].toInt())
                }
                amountInWords += " Only."
            } else {
                amountInWords += convert(formattedValue.toInt())
                amountInWords += " Only."
            }
        } else {
            amountInWords += convert(po.grandTotal.toInt())
            amountInWords += " Only."
        }
        p.add(Chunk(amountInWords, FONT_TABLE_HEADER))
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 3
        table.addCell(cell)


        //terms and conditions
        p = Phrase()
        p.add(Chunk("Terms & Conditions.:\n", FONT_TABLE_HEADER))
        p.add(Chunk(po.termsConditions, FONT_BODY))
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 3
        table.addCell(cell)

        //Authorized Signatory
        p = Phrase()
        p.add(Chunk("E. & O. E.", FONT_BODY))
        p.add(Chunk("""
    
    For ${po.suppName},
    """.trimIndent(), FONT_TABLE_HEADER))
        p.add(Chunk("\nDate.:", FONT_BODY))
        p.add(Chunk("\n\n\n\n\nAuthorized Signatory", FONT_BODY))
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        cell.colspan = 2
        cell.paddingBottom = 10f
        table.addCell(cell)

        //Organisation, Authorized Signatory, PO Head Name, Designation
        p = Phrase()
        p.add(Chunk("For ", FONT_TABLE_HEADER))
        if (!TextUtils.isEmpty(po.organisationName)) p.add(Chunk(if (po.organisationName == null) "" else """
     ${po.organisationName}
     
     
     
     
     
     
     
     """.trimIndent(), FONT_TABLE_HEADER))
        p.add(Chunk("""
    Authorized Signatory
    
    
    """.trimIndent(), FONT_BODY))
        p.add(Chunk(if (po.poheadname == null) "" else """
     ${po.poheadname}
     
     
     
     """.trimIndent(), FONT_TABLE_HEADER))
        p.add(Chunk(if (po.poheaddesignation == null) "" else """
     ${po.poheaddesignation}
     
     """.trimIndent(), FONT_BODY))
        cell = PdfPCell(p)
        cell.horizontalAlignment = Element.ALIGN_RIGHT
        cell.verticalAlignment = Element.ALIGN_TOP
        cell.paddingBottom = 10f
        table.addCell(cell)
        reportBody.add(table)
    }

    @Throws(BadElementException::class)
    private fun createTable1RC(reportBody: Paragraph) {
        val rc = viewRCDto
        buyBilladdress = ""
        BuyInvoAddress = ""
        BuyShipToAddress = ""
        suppAddress = ""
        val columnWidths = floatArrayOf(5f, 5f, 5f) //total 4 columns and their width. The first three columns will take the same width and the fourth one will be 5/2.
        val table = PdfPTable(columnWidths)
        table.widthPercentage = 100f //set table with 100% (full page)
        table.defaultCell.isUseAscender = true
        /*  table.setSplitLate(false);
        table.setHeaderRows(4);*/
        //title on page
        var cell = PdfPCell(Phrase("RATE CONTRACT\n", FONT_TITLE))
        cell.horizontalAlignment = Element.ALIGN_CENTER
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 3
        cell.border = 0
        cell.paddingBottom = 20f
        table.addCell(cell)
        var p = Phrase()
        //1st row 1st column
        p.add(Chunk("Invoice to Address.:\n", FONT_TABLE_HEADER))
        if (rc!!.invoicetoaddressforhistory != null) {
            BuyInvoAddress += """
                ${rc.invoicetoaddressforhistory}
                
                """.trimIndent()
        }
        if (rc.buyContactPerson != null) {
            BuyInvoAddress += """
                Contact Person: ${rc.invoicetocontact}
                
                """.trimIndent()
        }
        if (rc.buyMobNo != null) {
            BuyInvoAddress += """
                Phone No. ${rc.invoicetophone}
                
                """.trimIndent()
        }
        if (rc.buyEmail != null) {
            BuyInvoAddress += """
                Email: ${rc.invoicetoemail}
                
                """.trimIndent()
        }
        p.add(Chunk("""
    ${rc.invoicetoname}
    
    """.trimIndent(), FONT_TABLE_HEADER))
        p.add(Chunk(BuyInvoAddress, FONT_BODY))
        cell = PdfPCell(Phrase(p))
        // cell.setHorizontalAlignment(Element.ALIGN_LEFT); // alignment
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setBorder(0);
        table.addCell(cell)

        //1st row 2nd column
        p = Phrase()
        p.add(Chunk("Contract No.:\n", FONT_TABLE_HEADER))
        p.add(Chunk(rc.rateContractNo, FONT_BODY))
        p.add(Chunk("\n\nContract Type.:\n", FONT_TABLE_HEADER))
        p.add(Chunk(rc.contractType, FONT_BODY))
        p.add(Chunk("\n\nSupplier's Ref.:\n", FONT_TABLE_HEADER))
        if (!TextUtils.isEmpty(rc.suppliersReference)) {
            p.add(Chunk(rc.suppliersReference, FONT_BODY))
        }
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        // cell.setBorder(NO_BORDER);
        table.addCell(cell)

        //1st row 3rd column
        p = Phrase()
        p.add(Chunk("Contract Date.: ", FONT_TABLE_HEADER))
        p.add(Chunk("""
    ${longToString(rc.contractDate)}
    
    
    """.trimIndent(), FONT_BODY))
        p.add(Chunk("Valid Till.: ", FONT_TABLE_HEADER))
        p.add(Chunk(longToString(rc.validTill), FONT_BODY))
        p.add(Chunk("\n\nMode / Terms Of Payment.:\n", FONT_TABLE_HEADER))
        p.add(Chunk(rc.modeOfPayment, FONT_BODY))
        p.add(Chunk("\n\nOther Reference(s).:\n", FONT_TABLE_HEADER))
        if (!TextUtils.isEmpty(rc.otherReference)) {
            p.add(Chunk(rc.otherReference, FONT_BODY))
        }
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        // cell.setBackgroundColor(new GrayColor(0.90f));
        // cell.setFixedHeight(25);
        // cell.setBorder(NO_BORDER);
        table.addCell(cell)

//2nd row 1st column
        p = Phrase()
        p.add(Chunk("Delivery Term.: ", FONT_TABLE_HEADER))
        p.add(Chunk(rc.deliveryTerm, FONT_BODY))
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        // cell.setBackgroundColor(new GrayColor(0.90f));
        // cell.setFixedHeight(25);
        // cell.setBorder(NO_BORDER);
        table.addCell(cell)

        //2nd row 2nd column
        p = Phrase()
        p.add(Chunk("Dispatch Through.: ", FONT_TABLE_HEADER))
        p.add(Chunk(rc.dispatchThrough, FONT_BODY))
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        // cell.setBackgroundColor(new GrayColor(0.90f));
        // cell.setFixedHeight(25);
        // cell.setBorder(NO_BORDER);
        table.addCell(cell)

        //2nd row 3rd column
        p = Phrase()
        p.add(Chunk("Currency.: ", FONT_TABLE_HEADER))
        p.add(Chunk(rc.currency, FONT_BODY))
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        // cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        // cell.setBackgroundColor(new GrayColor(0.90f));
        // cell.setFixedHeight(25);
        // cell.setBorder(NO_BORDER);
        table.addCell(cell)

        //3rd row 1st column
        p = Phrase()
        p.add(Chunk("Supplier Address.:\n", FONT_TABLE_HEADER))
        p.add(Chunk("""
    ${rc.suppliernameforhistory}
    
    """.trimIndent(), FONT_TABLE_HEADER))
        if (rc.supplieraddress != null) {
            suppAddress += """
                ${rc.supplieraddress}
                
                """.trimIndent()
        }
        if (rc.suppliercontact != null) {
            suppAddress += """
                Contact Person: ${rc.suppliercontact}
                
                """.trimIndent()
        }
        if (rc.supplierphone != null) {
            suppAddress += """
                Phone No. ${rc.supplierphone}
                
                """.trimIndent()
        }
        if (rc.supplieremail != null) {
            suppAddress += """
                Email: ${rc.supplieremail}
                
                """.trimIndent()
        }
        p.add(Chunk(suppAddress, FONT_BODY))
        p.add(Chunk("GST No.: ", FONT_TABLE_HEADER))
        if (!TextUtils.isEmpty(rc.billFromGstNo)) {
            p.add(Chunk("""
    ${rc.billFromGstNo}
    
    """.trimIndent(), FONT_BODY))
            //suppAddress += "GST No.: " + rc.getBillFromGstNo() + "\n";
        } else {
            p.add(Chunk("NA\n", FONT_BODY))
        }
        cell = PdfPCell(p)
        // cell.setHorizontalAlignment(Element.ALIGN_LEFT); // alignment
        cell.verticalAlignment = Element.ALIGN_TOP
        table.addCell(cell)

        // --------
        //3rd row 2nd column
        p = Phrase()
        p.add(Chunk("Bill To Address.:\n", FONT_TABLE_HEADER))
        p.add(Chunk("""
    ${rc.billtoname}
    
    """.trimIndent(), FONT_TABLE_HEADER))
        if (rc.billtoaddressforhistory != null) {
            buyBilladdress += """
                ${rc.billtoaddressforhistory}
                
                """.trimIndent()
        }
        if (rc.billtocontact != null) {
            buyBilladdress += """
                Contact Person: ${rc.billtocontact}
                
                """.trimIndent()
        }
        if (rc.billtophone != null) {
            buyBilladdress += """
                Phone No. ${rc.billtophone}
                
                """.trimIndent()
        }
        if (rc.billtoemail != null) {
            buyBilladdress += """
                Email: ${rc.billtoemail}
                
                """.trimIndent()
        }
        p.add(Chunk(buyBilladdress, FONT_BODY))
        p.add(Chunk("GST No.: ", FONT_TABLE_HEADER))
        if (!TextUtils.isEmpty(rc.billtogstin)) {
            p.add(Chunk("""
    ${rc.billtogstin}
    
    """.trimIndent(), FONT_BODY))
            //buyBilladdress += "GST No.: " + rc.getBilltogstin() + "\n";
        } else {
            p.add(Chunk("NA\n", FONT_BODY))
        }
        cell = PdfPCell(p)
        // cell.setHorizontalAlignment(Element.ALIGN_LEFT); // alignment
        cell.verticalAlignment = Element.ALIGN_TOP
        table.addCell(cell)

        // --------
        //3rd row 3rd column
        p = Phrase()
        p.add(Chunk("Ship To Address.:\n", FONT_TABLE_HEADER))
        p.add(Chunk("""
    ${rc.shiptoname}
    
    """.trimIndent(), FONT_TABLE_HEADER))
        if (rc.billtoaddressforhistory != null) {
            BuyShipToAddress += """
                ${rc.shiptoaddressforhistory}
                
                """.trimIndent()
        }
        if (rc.billtocontact != null) {
            BuyShipToAddress += """
                Contact Person: ${rc.shiptocontact}
                
                """.trimIndent()
        }
        if (rc.billtophone != null) {
            BuyShipToAddress += """
                Phone No. ${rc.shiptophone}
                
                """.trimIndent()
        }
        if (rc.billtoemail != null) {
            BuyShipToAddress += """
                Email: ${rc.shiptoemail}
                
                """.trimIndent()
        }
        p.add(Chunk(BuyShipToAddress, FONT_BODY))
        cell = PdfPCell(p)
        // cell.setHorizontalAlignment(Element.ALIGN_LEFT); // alignment
        cell.verticalAlignment = Element.ALIGN_TOP
        table.addCell(cell)

///ADD RD List
        var productTable: PdfPTable? = null
        productTable = createProductListTableRC()
        cell = PdfPCell()
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 3
        cell.addElement(productTable)
        table.addCell(cell)
        ///


        //5th row 1st column
        //total excluding taxes
        cell = PdfPCell(Phrase("Max Limit :", FONT_TABLE_HEADER))
        cell.horizontalAlignment = Element.ALIGN_RIGHT
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 2
        table.addCell(cell)

        //5th row 2nd column
        cell = PdfPCell(Phrase(valueSeparater(BigDecimal(String.format("%.2f", viewRCDto!!.maxLimit, FONT_TABLE_HEADER)))))
        cell.horizontalAlignment = Element.ALIGN_RIGHT
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        table.addCell(cell)

        //6th row 1st column
        p = Phrase()
        p.add(Chunk("Amount in Words.:\n", FONT_TABLE_HEADER))
        p.add(Chunk(convert(viewRCDto!!.maxLimit.toInt()) + " Only", FONT_BODY))
        cell = PdfPCell(p)
        cell.horizontalAlignment = Element.ALIGN_LEFT
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 3
        table.addCell(cell)

        //terms and conditions
        p = Phrase()
        p.add(Chunk("Terms & Conditions.:\n", FONT_TABLE_HEADER))
        p.add(Chunk(viewRCDto!!.termsConditions, FONT_BODY))
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_MIDDLE
        cell.colspan = 3
        table.addCell(cell)

        //NEXT ROW
        //Authorized Signatory
        p = Phrase()
        p.add(Chunk("E. & O. E.", FONT_BODY))
        p.add(Chunk("""
    
    For ${viewRCDto!!.suppName},
    """.trimIndent(), FONT_TABLE_HEADER))
        p.add(Chunk("\nDate.:", FONT_BODY))
        p.add(Chunk("\n\n\n\n\nAuthorized Signatory", FONT_BODY))
        cell = PdfPCell(p)
        cell.verticalAlignment = Element.ALIGN_TOP
        cell.colspan = 2
        table.addCell(cell)

        //Organisation, Authorized Signatory, PO Head Name, Designation
        p = Phrase()
        p.add(Chunk("For ", FONT_TABLE_HEADER))
        if (!TextUtils.isEmpty(viewRCDto!!.organisationName)) {
            p.add(Chunk(viewRCDto!!.organisationName + ",", FONT_TABLE_HEADER))
        } else {
            p.add(Chunk("Aurionpro Solution Ltd" + ",", FONT_TABLE_HEADER))
        }
        p.add(Chunk("""
    
    
    
    
    
    Authorized Signatory
    
    
    """.trimIndent(), FONT_BODY))
        p.add(Chunk(if (viewRCDto!!.poheadname == null) "" else """
     ${viewRCDto!!.poheadname}
     
     
     
     """.trimIndent(), FONT_TABLE_HEADER))
        p.add(Chunk(if (viewRCDto!!.poheaddesignation == null) "" else """
     ${viewRCDto!!.poheaddesignation}
     
     """.trimIndent(), FONT_BODY))
        cell = PdfPCell(p)
        cell.horizontalAlignment = Element.ALIGN_RIGHT
        cell.verticalAlignment = Element.ALIGN_TOP
        table.addCell(cell)
        reportBody.add(table)
    }

    /**
     * This is an inner class which is used to create header and footer
     *
     * @author XYZ
     */
    internal inner class PageHeaderFooter : PdfPageEventHelper() {
        var ffont: Font = Font(Font.FontFamily.UNDEFINED, 5f, Font.ITALIC)
        override fun onEndPage(writer: PdfWriter, document: Document) {
            /**
             * PdfContentByte is an object containing the user positioned text and graphic contents
             * of a page. It knows how to apply the proper font encoding.
             */
            val cb = writer.directContent

            /**
             * In iText a Phrase is a series of Chunks.
             * A chunk is the smallest significant part of text that can be added to a document.
             * Most elements can be divided in one or more Chunks. A chunk is a String with a certain Font
             */
            val footer_poweredBy = Phrase("Powered By Aurionpro", FONT_HEADER_FOOTER)
            val footer_pageNumber = Phrase("Page " + document.pageNumber, FONT_HEADER_FOOTER)
            /* Phrase header = new Phrase(" sachinnn " + document.getPageNumber(), FONT_HEADER_FOOTER);

           //  Header
             ColumnText.showTextAligned(cb, Element.ALIGN_RIGHT, header,
             (document.getPageSize().getWidth()-10),
             document.top() + 10, 0);*/

            // footer: show page number in the bottom right corner of each age
            ColumnText.showTextAligned(cb, Element.ALIGN_RIGHT,
                    footer_pageNumber,
                    document.pageSize.width - 10,
                    document.bottom() - 10, 0f)
            //			// footer: show page number in the bottom right corner of each age
            ColumnText.showTextAligned(cb, Element.ALIGN_CENTER,
                    footer_poweredBy, (document.right() - document.left()) / 2
                    + document.leftMargin(), document.bottom() - 10, 0f)
        }
    }

    companion object {

        //we will add some products to arrayListRProductModel to show in the PDF document
        private val arrayListRProductModel = ArrayList<ProductModel>()
        val instance: ProductListAllPDF = ProductListAllPDF()

        /**
         * iText allows to add metadata to the PDF which can be viewed in your Adobe Reader. If you right click
         * on the file and to to properties then you can see all these information.
         *
         * @param document
         */
        private fun addMetaData(document: Document) {
            document.addTitle("All Product Names")
            document.addSubject("PO Report")
            document.addKeywords("PO PDF, iText")
            document.addAuthor("Aurionpro")
            document.addCreator("sachin")
        }

        /**
         * In this method title(s) of the document is added.
         *
         * @param document
         * @throws DocumentException
         */
        var FONT_TITLE: Font = Font(Font.FontFamily.HELVETICA, 18f, Font.BOLD)
        var FONT_SUBTITLE: Font = Font(Font.FontFamily.HELVETICA, 16f, Font.BOLD)
        var FONT_TABLE_HEADER11: Font = Font(Font.FontFamily.HELVETICA, 10f, Font.BOLD)
        var FONT_HEADER_FOOTER: Font = Font(Font.FontFamily.UNDEFINED, 7f, Font.ITALIC)
        var FONT_TABLE_HEADER111: Font = Font(Font.FontFamily.HELVETICA, 10f, Font.BOLD)
        var FONT_BODY: Font = Font(Font.FontFamily.HELVETICA, 9f, Font.NORMAL)
        var FONT_TABLE_HEADER: Font = Font(Font.FontFamily.HELVETICA, 9f, Font.BOLD)
        var PRODUCT_FONT: Font = Font(Font.FontFamily.HELVETICA, 8f, Font.NORMAL)
        var FONT_PAGE_HEADING: Font = Font(Font.FontFamily.HELVETICA, 10f, Font.BOLD)
        @Throws(DocumentException::class)
        private fun addTitlePage(document: Document) {
            val paragraph = Paragraph()

            // Adding several title of the document. Paragraph class is available in  com.itextpdf.text.Paragraph
            val childParagraph = Paragraph("PURCHASE ORDER", FONT_TITLE)
            childParagraph.alignment = Element.ALIGN_CENTER
            paragraph.add(childParagraph)
            addEmptyLine(paragraph, 2)
            paragraph.alignment = Element.ALIGN_CENTER
            document.add(paragraph)
            //End of adding several titles
        }

        @Throws(DocumentException::class)
        private fun addTitlePageRC(document: Document) {
            val paragraph = Paragraph()

            // Adding several title of the document. Paragraph class is available in  com.itextpdf.text.Paragraph
            val childParagraph = Paragraph("RATE CONTRACT", FONT_TITLE)
            childParagraph.alignment = Element.ALIGN_CENTER
            paragraph.add(childParagraph)
            addEmptyLine(paragraph, 2)
            paragraph.alignment = Element.ALIGN_CENTER
            document.add(paragraph)
            //End of adding several titles
        }

        /**
         * This method is used to add empty lines in the document
         *
         * @param paragraph
         * @param number
         */
        private fun addEmptyLine(paragraph: Paragraph, number: Int) {
            for (i in 0 until number) {
                paragraph.add(Paragraph(" "))
            }
        }
    }
}