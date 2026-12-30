package com.aurionpro.gsg_ipms.ui.ticket_master.data.response

import com.google.gson.annotations.Expose

data class TicketCreationResponse(
        var accountName: Int?,
        @Expose
        var assetName: String?,
        @Expose
        var assetid: Int?,
        @Expose
        var assignTo: Int?,
        @Expose
        var attachment: String?,
        @Expose
        var category: String?,
        @Expose
        var channel: String?,
        @Expose
        var classifications: String?,
        @Expose
        var contactName: String?,
        @Expose
        var createdBy: String?,
        @Expose
        var createdDate: Long?,
        @Expose
        var department: String?,
        @Expose
        var description: String?,
        @Expose
        var district: String?,
        @Expose
        var dueDate: Long?,
        @Expose
        var email: String?,
        @Expose
        var entityId: Int?,
        @Expose
        var flag: String?,
        @Expose
        var isDeleted: Boolean?,
        @Expose
        var location: String?,
        @Expose
        var organizationId: Int?,
        @Expose
        var otherProblemDescription: String?,
        @Expose
        var phone: String?,
        @Expose
        var priority: String?,
        @Expose
        var resolution: String?,
        @Expose
        var resolutionDate: Long?,
        @Expose
        var state: String?,
        @Expose
        var subCategory: String?,
        @Expose
        var ticketCategory: String?,
        @Expose
        var ticketClosedTime: Long?,
        @Expose
        var ticketNo: String?,
        @Expose
        var ticketOwner: Int?,
        @Expose
        var ticketStatus: String?,
        @Expose
        var ticketSubcategory: String?,
        @Expose
        var ticketTitle: String?,
        @Expose
        var ticketType: String?,
        @Expose
        var toAddress: String?,
        @Expose
        var updatedBy: String?,
        @Expose
        var updatedDate: Long?,
        @Expose
        var vehiclesUsed: String?,

        @Transient
        var accountNameActual: String?,
        @Transient
        var mobile: String?,
        @Transient
        var contactEmail: String?,
        @Transient
        var problemIdentified: String?,
        @Transient
        var country: String?,
        @Transient
        var assetTag: String?,
        @Transient
        var assetNameActual: String?,
        @Transient
        var ticketOwnerName: String?,
        @Transient
        var assignToName: String?
){
        constructor():this(0,null,0,0,"","","","",
        "","",0,"","","",0,"",0,"",false,
        "",0,"","","","",0,"","","",
        0,"",0,"","","","","","",
        0,"","","","","","","","","",
        "")
}