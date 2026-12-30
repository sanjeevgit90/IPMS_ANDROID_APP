package com.aurionpro.gsg_ipms.model.projectname

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class ProjectnameParentDto(
        @SerializedName("status")
        @Expose
        var status: String,

        @SerializedName("messages")
        @Expose
        var messages: Any,

        @SerializedName("searchCount")
        @Expose
        var searchCount: Int,

        @SerializedName("searchResults")
        @Expose
        var searchResults: List<ProjectnameChildDto>
) {
    override fun toString(): String {
        return "ProjectnameParentDto{" +
                "status='" + status + '\'' +
                ", messages=" + messages +
                ", searchCount=" + searchCount +
                ", searchResults=" + searchResults +
                '}'
    }
}