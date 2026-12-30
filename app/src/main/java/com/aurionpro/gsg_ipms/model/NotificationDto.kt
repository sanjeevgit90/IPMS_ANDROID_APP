package com.aurionpro.gsg_ipms.model

data class NotificationDto(
        var nId: Int = 0,
        var title: String,
        var message: String,
        var purchaseOrderNo: String,
        var status: String,
        var timestamp: String,
        var timestamp_sorting: Long = 0,
        var notificationType: String
) {
    constructor() : this(0, "", "", "", "", "", 0, "")
}