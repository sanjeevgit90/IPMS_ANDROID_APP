package com.aurionpro.gsg_ipms.ui.manage_user.data.request

data class UserManagementRequest(
        var fullName: String?,
        var employeeCode: String?,
        var designation: String?,
        var department: String?,
        var roles: String?,
        var organizations: String?,
        var confirmed: String?
)