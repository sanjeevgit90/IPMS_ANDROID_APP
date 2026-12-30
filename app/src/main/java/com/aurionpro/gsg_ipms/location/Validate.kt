package com.aurionpro.gsg_ipms.location

import android.text.TextUtils

/**
 * This class assists in validating arguments.
 */
object Validate {
    /**
     * Validate that the specified argument is `null`;
     *
     * @param <T>    the object type
     * @param object the object to check
     * @return `true` if the object `null`, `false` otherwise.
    </T> */
    fun <T> isNull(`object`: T): Boolean {
        return !notNull(`object`)
    }

    /**
     * Validate that the specified argument is not `null`;
     *
     * @param <T>    the object type
     * @param object the object to check
     * @return `false` if the object is `null`, `true` otherwise.
    </T> */
    fun <T> notNull(`object`: T?): Boolean {
        return `object` != null
    }

    /**
     * Returns true if the string is not `null` or 0-length.
     *
     * @param string the string to be examined
     * @return `false` if string is `null` or zero length, `true` otherwise.
     */
    fun notEmpty(string: String?): Boolean {
        return !TextUtils.isEmpty(string)
    }

    /**
     * Returns true if the array is not `null` and 0-length.
     *
     * @param <T> the array type
     * @return `false` if array is `null` or zero length, `true` otherwise.
    </T> */
    fun <T> notEmpty(array: Array<T>): Boolean {
        return notNull(array) && array.size > 0
    }

    /**
     * Returns true if the list is not `null` and 0-Size.
     *
     * @param <T> the list type
     * @return `false` if list is `null` or zero Size, `true` otherwise.
    </T> */
    fun <T> notEmpty(list: List<T>): Boolean {
        return notNull(list) && list.size > 0
    }
}