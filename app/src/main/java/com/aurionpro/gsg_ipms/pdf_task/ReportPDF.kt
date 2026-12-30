package com.aurionpro.gsg_ipms.pdf_task

import android.content.Context
import android.os.Environment
import com.aurionpro.gsg_ipms.model.view_rc.RCViewSearchResult2
import com.aurionpro.gsg_ipms.model.viewpo.SearchResult
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager
import com.itextpdf.text.*
import com.itextpdf.text.pdf.*
import java.io.File
import java.io.FileOutputStream
import java.util.*

class ReportPDF private constructor() {
    //creating a PdfWriter variable. PdfWriter class is available at com.itextpdf.text.pdf.PdfWriter
    private var pdfWriter: PdfWriter? = null
    var TAG = "pdf"
    private val viewPodto: SearchResult? = null
    private val viewRCDto: RCViewSearchResult2? = null
    private var sharedPreferenceManager: SharedPreferenceManager? = null
    private val buyBilladdress = ""
    private val BuyInvoAddress = ""
    private val BuyShipToAddress = ""
    private val suppAddress = ""
    private lateinit var contents: Array<Array<String?>>
    var headerarray: Array<String?>? = null

    companion object {
        //private var productListAllPDF: ReportPDF? = null
        private var filename: String? = null
        val instance: ReportPDF = ReportPDF()

        //we will add some products to arrayListRProductModel to show in the PDF document
        private val arrayListRProductModel = ArrayList<ProductModel>()

//        val instance: ReportPDF?
//            get() {
//                if (productListAllPDF == null) {
//                    productListAllPDF = ReportPDF()
//                }
//                return productListAllPDF
//            }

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
            val childParagraph = Paragraph(filename, FONT_TITLE)
            childParagraph.alignment = Element.ALIGN_CENTER
            paragraph.add(childParagraph)
            addEmptyLine(paragraph, 2)
            paragraph.alignment = Element.ALIGN_CENTER
            document.add(paragraph)
            //End of adding several titles
        }

        private fun addEmptyLine(paragraph: Paragraph, number: Int) {
            for (i in 0 until number) {
                paragraph.add(Paragraph(" "))
            }
        }
    }

    fun createPDF(context: Context, file: String, headerarray: Array<String?>, contents: Array<Array<String?>>): Boolean {
        try {
            filename = file
            this.headerarray = headerarray
            this.contents = contents
            sharedPreferenceManager = SharedPreferenceManager.instance
            // this.viewPodto = viewPodto;
            ///////////////
            val pdfDir = getPrivateAlbumStorageDir(context, "ss")
            // String mPath11 = pdfFile1.getAbsolutePath()+ reportName+".pdf"; //reportName could be any name

            //constructing the PDF file
            val pdfFile = File(pdfDir, "$filename.pdf")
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
            addTitlePage(document)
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

    @Throws(BadElementException::class)
    private fun createTable1(reportBody: Paragraph) {
        val table = PdfPTable(headerarray!!.size)
        for (i in headerarray!!.indices) {
            val cell = PdfPCell(Phrase(headerarray!![i], FONT_TABLE_HEADER))
            // cell.setHorizontalAlignment(Element.ALIGN_LEFT); // alignment
            cell.horizontalAlignment = Element.ALIGN_CENTER
            // cell.setBorder(0);
            table.addCell(cell)
        }
        table.headerRows = 1
        val col: Int = contents[0].size
        for (i in contents.indices) {
            for (j in 0 until col) {
                val cell = PdfPCell(Phrase(contents[i][j], FONT_BODY))
                // cell.setHorizontalAlignment(Element.ALIGN_LEFT); // alignment
                cell.horizontalAlignment = Element.ALIGN_CENTER
                // cell.setBorder(0);
                table.addCell(cell)
                //  addLabel(sheet, j, i+1, contents[i][j]);
            }
        }
        reportBody.add(table)
    }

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
}