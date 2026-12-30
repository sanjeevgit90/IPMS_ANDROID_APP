package com.aurionpro.gsg_ipms.ui.ticket_master.data

import androidx.lifecycle.LiveData
import java.io.Serializable
import kotlin.Triple

data class Mediator<out A, out B, out C, out D>(
        public val first: A,
        public val second: B,
        public val third: C,
        public val fourth: D

) : Serializable {

    /**
     * Returns string representation of the [Triple] including its [first], [second] and [third] values.
     */
    public override fun toString(): String = "($first, $second, $third, $fourth)"
}