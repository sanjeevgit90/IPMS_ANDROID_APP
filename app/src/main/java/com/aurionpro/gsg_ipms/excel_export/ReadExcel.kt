package com.aurionpro.gsg_ipms.excel_export

import jxl.CellType
import jxl.Workbook
import jxl.read.biff.BiffException
import java.io.File
import java.io.IOException

class ReadExcel {
    private var inputFile: String? = null
    fun setInputFile(inputFile: String?) {
        this.inputFile = inputFile
    }

    @Throws(IOException::class)
    fun read() {
        val inputWorkbook = File(inputFile)
        val w: Workbook
        try {
            w = Workbook.getWorkbook(inputWorkbook)
            // Get the first sheet
            val sheet = w.getSheet(0)
            // Loop over first 10 column and lines
            for (j in 0 until sheet.columns) {
                for (i in 0 until sheet.rows) {
                    val cell = sheet.getCell(j, i)
                    val type = cell.type
                    if (type == CellType.LABEL) {
                        println("I got a label "
                                + cell.contents)
                    }
                    if (type == CellType.NUMBER) {
                        println("I got a number "
                                + cell.contents)
                    }
                }
            }
        } catch (e: BiffException) {
            e.printStackTrace()
        }
    }

    companion object {
        @Throws(IOException::class)
        @JvmStatic
        fun main(args: Array<String>) {
            val test = ReadExcel()
            test.setInputFile("c:/temp/lars.xls")
            test.read()
        }
    }
}