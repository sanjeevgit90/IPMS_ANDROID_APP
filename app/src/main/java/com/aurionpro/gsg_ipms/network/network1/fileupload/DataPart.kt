package com.aurionpro.gsg_ipms.network.network1.fileupload

class DataPart {
    var fileName: String? = null
        private set
    lateinit var content: ByteArray
        private set
    val type: String? = null

    constructor() {}
    constructor(name: String?, data: ByteArray) {
        fileName = name
        content = data
    }
}