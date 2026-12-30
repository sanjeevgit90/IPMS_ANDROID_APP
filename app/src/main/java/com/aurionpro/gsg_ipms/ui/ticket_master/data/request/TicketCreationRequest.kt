package com.aurionpro.gsg_ipms.ui.ticket_master.data.request

import com.google.gson.annotations.Expose

data class TicketCreationRequest(
        @Expose
        var accountName: String,
        @Expose
        var assetid: String,
        @Expose
        var assignTo: String,
        @Expose
        var attachment: String,
        @Expose
        var category: String,
        @Expose
        var channel: String,
        @Expose
        var classifications: String,
        @Expose
        var contactName: String,
        @Expose
        var department: String,
        @Expose
        var description: String,
        @Expose
        var district: String,
        @Expose
        var dueDate: Long,
        @Expose
        var email: String,
        @Expose
        var location: String,
        @Expose
        var otherProblemDescription: String,
        @Expose
        var phone: String,
        @Expose
        var priority: String,
        @Expose
        var resolution: String,
        @Expose
        var resolutionDate: Long,
        @Expose
        var state: String,
        @Expose
        var subCategory: String,
        @Expose
        var ticketCategory: String,
        @Expose
        var ticketClosedTime: Long,
        @Expose
        var ticketNo: String,
        @Expose
        var ticketOwner: String,
        @Expose
        var ticketStatus: String,
        @Expose
        var ticketSubcategory: String,
        @Expose
        var ticketTitle: String,
        @Expose
        var ticketType: String,
        var accountNameActual: String,
        var assetName: String,
        var mobile: String,
        var contactEmail: String,
        var problemIdentified: String,
        var country: String,
        var assetTag: String,
        var ticketOwnerName : String,
        var assignToName : String

) {
    constructor() : this("", "", "", "", "", "", "", "", "", "", ""
            , 0, "", "", "", "", "", "", 0, "", ""
            , "", 0, "", "", "", "", "", "",
            "","","","","", "", "","","")
}