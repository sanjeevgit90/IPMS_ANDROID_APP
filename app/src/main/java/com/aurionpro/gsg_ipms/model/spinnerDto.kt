package com.aurionpro.gsg_ipms.model

data class spinnerDto(
        var showText: String,
        var passText: String
) {
    constructor() : this("", "")
}