package com.aurionpro.gsg_ipms.model.userprofile

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Mappeddistrict(
        @SerializedName("id")
        @Expose
        var id: Id
) {
    constructor() : this(Id())
}