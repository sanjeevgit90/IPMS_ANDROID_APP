package com.aurionpro.gsg_ipms.ui.ticket_master.data.response.contact

data class Role(
        val deleted: Boolean,
        val isDeleted: String,
        val menuRights: List<MenuRight>,
        val rolename: String
)