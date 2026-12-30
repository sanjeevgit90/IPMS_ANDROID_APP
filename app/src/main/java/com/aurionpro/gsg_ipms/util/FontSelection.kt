package com.aurionpro.gsg_ipms.util

enum class FontSelection(val code: Int) {
    openSans_Bold(1), openSans_BoldItalic(2), openSans_ExtraBold(3), openSans_ExtraBoldItalic(4), openSans_Italic(5), openSans_Light(6), openSans_LightItalic(7), openSans_Regular(8), openSans_SemiBold(9), openSans_SemiBoldItalic(10);

    override fun toString(): String {
        return super.toString()
    }
}