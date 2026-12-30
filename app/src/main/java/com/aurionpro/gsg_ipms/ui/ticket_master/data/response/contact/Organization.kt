package com.aurionpro.gsg_ipms.ui.ticket_master.data.response.contact

data class Organization(
    val createdBy: String,
    val createdDate: Long,
    val entityId: Int,
    val isDeleted: Boolean,
    val orgCountry: String,
    val orgDirectors: String,
    val orgName: String,
    val orgPan: String,
    val orgRegAddress: String,
    val orgTan: String,
    val organizationId: Int,
    val poHeadDesignation: String,
    val poHeadName: String,
    val productFlag: Int,
    val pushPo: String,
    val updatedBy: String,
    val updatedDate: String
)