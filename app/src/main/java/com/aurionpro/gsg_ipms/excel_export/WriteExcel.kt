package com.aurionpro.gsg_ipms.excel_export

import android.content.Context
import android.net.Uri
import android.os.Environment
import android.util.Log
import jxl.CellView
import jxl.Workbook
import jxl.WorkbookSettings
import jxl.format.UnderlineStyle
import jxl.write.*
import jxl.write.biff.RowsExceededException
import java.io.File
import java.io.IOException
import java.util.*
import kotlin.Number

class WriteExcel     // this.uri =uri;
(private val context: Context, private val filename: String, var headerarray: Array<String>, private val contents: Array<Array<String?>>) {
    private var timesBoldUnderline: WritableCellFormat? = null
    private var times: WritableCellFormat? = null

    // private String inputFile;
    private val uri: Uri? = null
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

    @Throws(IOException::class, WriteException::class)
    fun write() {
        /////////////////
        val pdfDir = getPrivateAlbumStorageDir(context, "ss")
        // String mPath11 = pdfFile1.getAbsolutePath()+ reportName+".pdf"; //reportName could be any name

        //constructing the PDF file
        val pdfFile = File(pdfDir, filename)
        ////////////////////
        /* File dir = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ss");
        File file = new File(dir, filename);*/
        val wbSettings = WorkbookSettings()
        //OutputStream outputStream = context.getContentResolver().openOutputStream(uri);
        wbSettings.locale = Locale("en", "EN")
        val workbook = Workbook.createWorkbook(pdfFile, wbSettings)
        workbook.createSheet("Report", 0)
        val excelSheet = workbook.getSheet(0)
        createLabel(excelSheet)
        createContent(excelSheet)
        workbook.write()
        workbook.close()

        /*Intent intent = new Intent(Intent.ACTION_VIEW);
        Uri apkURI = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider", file */
        /*myFile*/ /*);
        intent.setDataAndType(apkURI, "application/xls");

        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
        context.startActivity(intent);*/
    }

    @Throws(WriteException::class)
    private fun createLabel(sheet: WritableSheet) {
        // Lets create a times font
        val times10pt = WritableFont(WritableFont.TIMES, 10)
        // Define the cell format
        times = WritableCellFormat(times10pt)
        // Lets automatically wrap the cells
        //times.setWrap(true);

        // create create a bold font with unterlines
        val times10ptBoldUnderline = WritableFont(
                WritableFont.TIMES, 10, WritableFont.BOLD, false,
                UnderlineStyle.NO_UNDERLINE)
        timesBoldUnderline = WritableCellFormat(times10ptBoldUnderline)
        // Lets automatically wrap the cells
        //timesBoldUnderline.setWrap(true);
        val cv = CellView()
        cv.format = times
        cv.format = timesBoldUnderline
        cv.isAutosize = true

        // Write a few headers
        for (i in headerarray.indices) {
            addCaption(sheet, i, 0, headerarray[i]!!)
        }

        //addCaption(sheet, 0, 0, "Header 1");
        // addCaption(sheet, 1, 0, "This is another header");
    }

    @Throws(WriteException::class, RowsExceededException::class)
    private fun createContent(sheet: WritableSheet) {
        // Write a few number
        /* for (int i = 1; i < 10; i++) {
            // First column
            addNumber(sheet, 0, i, i + 10);
            // Second column
            addNumber(sheet, 1, i, i * i);
        }
        // Lets calculate the sum of it
        StringBuffer buf = new StringBuffer();
        buf.append("SUM(A2:A10)");
        Formula f = new Formula(0, 10, buf.toString());
        sheet.addCell(f);
        buf = new StringBuffer();
        buf.append("SUM(B2:B10)");
        f = new Formula(1, 10, buf.toString());
        sheet.addCell(f);*/

        // now a bit of text
        val col: Int = contents[0].size
        for (i in contents.indices) {
            for (j in 0 until col) {
                try {
                    Log.v("WriteExcel", " " + i + "----" + j)
					contents[i][j]?.let { Log.v("WriteExcel", it) }
                    addLabel(sheet, j, i + 1, contents[i][j]!!)
                }
                catch (e:NullPointerException){
                    Log.v("WriteExcel", " " + i + "----" + j)
                }
            }
            // First column

            // Second column
            // addLabel(sheet, 1, i, "Another text");
        }
        /* for (int i = 12; i < 20; i++) {
            // First column
            addLabel(sheet, 0, i, "Boring text " + i);
            // Second column
            addLabel(sheet, 1, i, "Another text");
        }*/
    }

    @Throws(RowsExceededException::class, WriteException::class)
    private fun addCaption(sheet: WritableSheet, column: Int, row: Int, s: String) {
        val label: Label
        label = Label(column, row, s, timesBoldUnderline)
        sheet.addCell(label)
    }

    @Throws(WriteException::class, RowsExceededException::class)
    private fun addNumber(sheet: WritableSheet, column: Int, row: Int,
                          integer: Int) {
        val number: jxl.write.Number
        number = Number(column, row, integer.toDouble(), times)
        sheet.addCell(number)
    }

    @Throws(WriteException::class, RowsExceededException::class)
    private fun addLabel(sheet: WritableSheet, column: Int, row: Int, s: String) {
        val label: Label
        label = Label(column, row, s, times)
        sheet.addCell(label)
    }

    companion object {
        fun <T> find(arrayList: Collection<*>, clazz: Class<T>): T? {
            for (o in arrayList) {
                if (o != null && o.javaClass == clazz) {
                    return clazz.cast(o)
                }
            }
            return null
        } /*public static void main(String[] args) throws WriteException, IOException {
        WriteExcel test = new WriteExcel();
        test.setOutputFile("c:/temp/lars.xls",null);
        test.write();
        System.out
                .println("Please check the result file under c:/temp/lars.xls ");
    }*/
    }
}