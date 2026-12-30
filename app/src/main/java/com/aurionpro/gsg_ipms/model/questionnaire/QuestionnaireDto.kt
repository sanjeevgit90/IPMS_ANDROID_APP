package com.aurionpro.gsg_ipms.model.questionnaire

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class QuestionnaireDto (
    @SerializedName("question")
    @Expose
    var question: String,

    @SerializedName("type")
    @Expose
    var type: String,

    @SerializedName("weightage")
    @Expose
    var weightage: Int,

    @SerializedName("answer")
    @Expose
    var answer: String,

    @SerializedName("options")
    @Expose
    var options: List<Option>
)