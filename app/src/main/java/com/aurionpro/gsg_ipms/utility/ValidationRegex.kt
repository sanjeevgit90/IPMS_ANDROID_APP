package com.aurionpro.gsg_ipms.util

import android.widget.EditText
import java.util.regex.Pattern

object ValidationRegex {
    // Regular Expression
    // you can change the expression based on your need
    private const val EMAIL_REGEX = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"
    private const val EMAIL_REGEX_AUTIONPRO = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[aurionpro-scsoft]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"
    private const val PHONE_REGEX = "\\{0-9}"

    // private static final String NAME_REGEX="^[a-zA-Z0-9_.-]*$";
    //private static final String NAME_REGEX = "^[a-zA-Z_.0-9.']{1,15}$";
    const val NAME_REGEX = "^[a-zA-Z0-9_ ]*$"

    //private static final String PASSWORD_REGEX="^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$";
    //private static final String PASSWORD_REGEX="(?=.*[a-z0-9A-Z._!]).{6,}$";
    // PollError Messages
    private const val PASSWORD_REGEX = "(?=.*[a-zA-Z])(?=.*[0-9])[a-zA-Z0-9!@#$%&*]{6,}$"
    private const val REQUIRED_MSG = "required"
    private const val EMAIL_MSG = "Invalid Email"
    private const val EMAIL_MSG_AURIONPRO = "Email Id doesn't belong to your Organization!"
    private const val PHONE_MSG = "Enter Valid Mobile Number"
    private const val PIN_MSG = "Enter Valid Pin Code"

    //private static final String NAME_MSG = "enter [alphabets/numbers,_,.]only";
    private const val NAME_MSG = "Enter valid Name"

    //private static final String PASSWORD_MSG = " enter atleast one lower,upper,digit and special chars[@,#,$,%,!,.] and length atleast 8";
    private const val PASSWORD_MSG = "enter min 6 characters and must start with letter or number"

    // call this method when you need to check email validation
    @JvmStatic
    fun isEmailAddress(editText: EditText, required: Boolean): Boolean {
        return isValid(editText, EMAIL_REGEX, EMAIL_MSG, required, "Enter Email Id")
    }

    fun isEmailAddressAurionpro(editText: EditText, required: Boolean): Boolean {
        return isValid(editText, EMAIL_REGEX_AUTIONPRO, EMAIL_MSG_AURIONPRO, required, "Enter Email Id")
    }

    // call this method when you need to check phone number validation
    fun isPhoneNumber(editText: EditText, required: Boolean): Boolean {
        return isValid(editText, PHONE_REGEX, PHONE_MSG, required, "Enter Mobile Number")
    }

    @JvmStatic
    fun checkwithoutSpecialchar(editText: EditText, required: Boolean, error_msg: String?): Boolean {
        return isValid(editText, NAME_REGEX, NAME_MSG, required, error_msg)
    }

    fun isValidName(editText: EditText, required: Boolean): Boolean {
        return isValid(editText, NAME_REGEX, NAME_MSG, required, "please enter name")
    }

    fun isValidFName(editText: EditText, required: Boolean): Boolean {
        return isValid(editText, NAME_REGEX, NAME_MSG, required, "please enter first name")
    }

    fun isValidLName(editText: EditText, required: Boolean): Boolean {
        return isValid(editText, NAME_REGEX, NAME_MSG, required, "please enter last name")
    }

    fun isValidState(editText: EditText, required: Boolean): Boolean {
        return isValid(editText, NAME_REGEX, NAME_MSG, required, "please Select state")
    }

    fun isValidCity(editText: EditText, required: Boolean): Boolean {
        return isValid(editText, NAME_REGEX, NAME_MSG, required, "please Select City")
    }

    fun isValidPassword(editText: EditText, required: Boolean): Boolean {
        return isValid(editText, PASSWORD_REGEX, PASSWORD_MSG, required, "please enter password")
    }

    // return true if the input field is valid, based on the parameter passed
    fun isValid(editText: EditText, regex: String?, errMsg: String?, required: Boolean, msg: String?): Boolean {
        val text = editText.text.toString().trim { it <= ' ' }
        // clearing the error, if it was previously set by some other values
        editText.error = null

        // text required and editText is blank, so return false
        //if (required && !(hasText(editText)))
        if (required && text.isEmpty()) {
            editText.error = msg
            return false
        } else {
            if (required && !Pattern.matches(regex, text.trim { it <= ' ' })) {
                editText.error = errMsg
                return false
            }
        }
        // pattern doesn't match so returning false
        /*if (required && !Pattern.matches(regex, text.trim()))
		{
			editText.setError(errMsg);
			return false;
		}*/
        return true
    }

    fun isValidEmail(editText: EditText, regex: String?, errMsg: String?, required: Boolean): Boolean {
        val text = editText.text.toString().trim { it <= ' ' }
        // clearing the error, if it was previously set by some other values
        editText.error = null

        // text required and editText is blank, so return false
        //if (required && !(hasText(editText)))
        if (required && text.isEmpty()) {
            editText.error = "Please enter emailid"
            return false
        } else {
            if (required && !Pattern.matches(regex, text.trim { it <= ' ' })) {
                editText.error = errMsg
                return false
            }
        }
        // pattern doesn't match so returning false
        /*if (required && !Pattern.matches(regex, text.trim()))
		{
			editText.setError(errMsg);
			return false;
		}*/
        return true
    }

    // check the input field has any text or not
    // return true if it contains text otherwise false
    fun hasText(editText: EditText): Boolean {
        val text = editText.text.toString().trim { it <= ' ' }
        editText.error = null

        // length 0 means there is no text
        if (text.length == 0 && Pattern.matches(NAME_REGEX, text)) {
            editText.error = REQUIRED_MSG
            return false
        }
        return true
    }

    @JvmStatic
    fun isValidPhoneNumber(editText: EditText, msg: String?): Boolean {
        val text = editText.text.toString().trim { it <= ' ' }
        editText.error = null

        // length 0 means there is no text
        if (text.length == 0) {
            editText.error = msg
            return false
        } else {
            if (text.length != 10) {
                editText.error = PHONE_MSG
                return false
            }
        }
        return true
    }

    @JvmStatic
    fun isValidPincode(editText: EditText): Boolean {
        val text = editText.text.toString().trim { it <= ' ' }
        editText.error = null

        // length 0 means there is no text
        if (text.length == 0) {
            editText.error = "Please enter Pincode number"
            return false
        } else {
            if (text.length != 6) {
                editText.error = "Enter Valid Pincode"
                return false
            }
        }
        return true
    }

    fun isNumericString(input: String?): Boolean {
        var result = false
        if (input != null && input.length > 0) {
            val charArray = input.toCharArray()
            for (c in charArray) {
                if (c >= '0' && c <= '9') {
                    // it is a digit
                    result = true
                } else {
                    result = false
                    break
                }
            }
        }
        return result
    }
}