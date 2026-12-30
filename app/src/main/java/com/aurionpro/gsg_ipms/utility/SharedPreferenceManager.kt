package com.aurionpro.gsg_ipms.utility

import android.content.Context
import android.content.SharedPreferences
import android.preference.PreferenceManager
import com.aurionpro.gsg_ipms.constant.Constant
import com.aurionpro.gsg_ipms.model.EmployeeDetails
import com.aurionpro.gsg_ipms.model.FingerprintAuth
import com.aurionpro.gsg_ipms.model.assginmenu.AssignMenuRightDto
import com.aurionpro.gsg_ipms.model.user.DistrictParentDto
import com.aurionpro.gsg_ipms.model.userprofile.GetProfileResponse
import com.aurionpro.gsg_ipms.ui.ticket_master.data.response.TicketCreationResponse
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONObject
import java.util.*

/**
 * Singleton class for sharedPreference
 *
 * @author aurionpro
 */
class SharedPreferenceManager  // private static final String DASH_BOARD = "dashBoard";
protected constructor() {
    val allPrefs: Map<String, *>
        get() = sharedPreferences!!.all

    fun setBooleanValue(key: String?, value: Boolean?) {
        prefEdit = sharedPreferences!!.edit()
        prefEdit.putBoolean(key, value!!)
        prefEdit.commit()
    }

    fun getBooleanValue(key: String?, defaultvalue: Boolean?): Boolean {
        return sharedPreferences!!.getBoolean(key, defaultvalue!!)
    }

    fun setStringValue(key: String?, value: String?) {
        prefEdit = sharedPreferences!!.edit()
        prefEdit.putString(key, value)
        prefEdit.commit()
    }

    fun getStringValue(key: String?, defaultvalue: String?): String? {
        return sharedPreferences!!.getString(key, defaultvalue)
    }

    fun setIntegerValue(key: String?, value: Int) {
        prefEdit = sharedPreferences!!.edit()
        prefEdit.putInt(key, value)
        prefEdit.commit()
    }

    fun getIntegerValue(key: String?, defaultvalue: Int): Int {
        return sharedPreferences!!.getInt(key, defaultvalue)
    }

    fun setLongValue(key: String?, value: Long) {
        prefEdit = sharedPreferences!!.edit()
        prefEdit.putLong(key, value)
        prefEdit.commit()
    }

    fun getLongValue(key: String?, defaultvalue: Long): Long {
        return sharedPreferences!!.getLong(key, defaultvalue)
    }

    fun setFloatValue(key: String?, value: Float) {
        prefEdit = sharedPreferences!!.edit()
        prefEdit.putFloat(key, value)
        prefEdit.commit()
    }

    fun getFloatValue(key: String?, defaultvalue: Float): Float {
        return sharedPreferences!!.getFloat(key, defaultvalue)
    }

    fun onLogOut(booleanKey: String?, isRemember: Boolean?,
                 stringKey: String?, userName: String?) {
        prefEdit = sharedPreferences!!.edit()
        prefEdit.putBoolean(booleanKey, isRemember!!)
        prefEdit.putString(stringKey, userName)
        prefEdit.commit()
    }

    fun setConsumerProfile(jsonObject: JSONObject?) {
        prefEdit = sharedPreferences!!.edit()
        //Set the values
        //Gson gson = new Gson();
        //String json = gson.toJson(user);
        if (jsonObject != null) {
            //String json = gson.toJson(list);
            prefEdit.putString(Constant.CONSUMERPROFILE, jsonObject.toString())
        } else {
            prefEdit.putString(Constant.CONSUMERPROFILE, null)
        }
        prefEdit.commit()
    }

    fun setPassengerDetails(jsonObject: JSONObject?) {
        prefEdit = sharedPreferences!!.edit()
        //Set the values
        //Gson gson = new Gson();
        //String json = gson.toJson(user);
        if (jsonObject != null) {
            //String json = gson.toJson(list);
            prefEdit.putString(Constant.PASSENGER_DETAILS, jsonObject.toString())
        } else {
            prefEdit.putString(Constant.PASSENGER_DETAILS, null)
        }
        prefEdit.commit()
    }

    fun setPatientDetails(jsonObject: JSONObject?) {
        prefEdit = sharedPreferences!!.edit()
        //Set the values
        //Gson gson = new Gson();
        //String json = gson.toJson(user);
        if (jsonObject != null) {
            //String json = gson.toJson(list);
            prefEdit.putString(Constant.EMP_USER_DETAILS, jsonObject.toString())
        } else {
            prefEdit.putString(Constant.EMP_USER_DETAILS, null)
        }
        prefEdit.commit()
    }

    //Get the values
    val patientDetails: GetProfileResponse
        get() {
            var travellerDetails_saveDto = GetProfileResponse()
            //Get the values
            val gson = Gson()
            val json = sharedPreferences!!.getString(Constant.EMP_USER_DETAILS, null)
            return if (json != null) {
                try {
                    travellerDetails_saveDto = gson.fromJson(json, GetProfileResponse::class.java)
                    travellerDetails_saveDto
                } catch (e: Exception) {
                    travellerDetails_saveDto
                }
            } else {
                travellerDetails_saveDto
            }
        }

    fun setTicketCreation(jsonObject: JSONObject?) {
        prefEdit = sharedPreferences!!.edit()
        if (jsonObject != null) {
            prefEdit.putString(Constant.ticketCreationRequest_data, jsonObject.toString())
        } else {
            prefEdit.putString(Constant.ticketCreationRequest_data, null)
        }
        prefEdit.commit()
    }

    val ticketCreationResponse: TicketCreationResponse
        get() {
            var ticketCreationResponse = TicketCreationResponse()
            //Get the values
            val gson = Gson()
            val json = sharedPreferences!!.getString(Constant.ticketCreationRequest_data, null)
            return if (json != null) {
                try {
                    ticketCreationResponse = gson.fromJson(json, TicketCreationResponse::class.java)
                    ticketCreationResponse
                } catch (e: Exception) {
                    ticketCreationResponse
                }
            } else {
                ticketCreationResponse
            }
        }

    //AssignMenuRightRequstDto roleDto = new AssignMenuRightRequstDto();
    //Get the values
    val roledata: AssignMenuRightDto
        get() {
            var roleDto = AssignMenuRightDto()
            //AssignMenuRightRequstDto roleDto = new AssignMenuRightRequstDto();
            //Get the values
            val gson = Gson()
            val json = sharedPreferences!!.getString(Constant.Role_DETAILS, null)
            return if (json != null) {
                try {
                    roleDto = gson.fromJson(json, AssignMenuRightDto::class.java)
                    roleDto
                } catch (e: Exception) {
                    roleDto
                }
            } else {
                roleDto
            }
        }

    fun setRoleDetails(jsonObject: JSONObject?) {
        prefEdit = sharedPreferences!!.edit()
        if (jsonObject != null) {
            prefEdit.putString(Constant.Role_DETAILS, jsonObject.toString())
        } else {
            prefEdit.putString(Constant.Role_DETAILS, null)
        }
        prefEdit.commit()
    }

    //Get the values
    val consumerProfile: EmployeeDetails
        get() {
            var consumerProfile = EmployeeDetails()
            //Get the values
            val gson = Gson()
            val json = sharedPreferences!!.getString(Constant.CONSUMERPROFILE, null)
            return if (json != null) {
                try {
                    val type = object : TypeToken<List<EmployeeDetails?>?>() {}.type
                    consumerProfile = gson.fromJson(json, EmployeeDetails::class.java)
                    consumerProfile
                } catch (e: Exception) {
                    consumerProfile
                }
            } else {
                consumerProfile
            }
        }
    var fingerprintAuthObject: FingerprintAuth?
        get() {
            val gson = Gson()
            val json = sharedPreferences!!.getString("fingerprintAuth", null)
            return if (json != null) {
                gson.fromJson(json, FingerprintAuth::class.java)
            } else {
                null
            }
        }
        set(fingerprintAuth) {
            prefEdit = sharedPreferences!!.edit()
            val gson = Gson()
            val json = gson.toJson(fingerprintAuth)
            prefEdit.putString("fingerprintAuth", json)
            prefEdit.commit()
        }

    fun setDistrictList(districtList: JSONArray?) {
        //JSONArray jsonObject = menuList.getJSONArray()
        prefEdit = sharedPreferences!!.edit()
        //Set the values
        //Gson gson = new Gson();
        if (districtList != null) {
            //String json = gson.toJson(list);
            prefEdit.putString(Constant.ASSIGN_DISTRICT, districtList.toString())
        } else {
            prefEdit.putString(Constant.ASSIGN_DISTRICT, null)
        }
        prefEdit.commit()
    }

    //List<MenuList> list=new ArrayList<>();
    //Get the values
    val districtList: List<DistrictParentDto?>
        get() {
            //List<MenuList> list=new ArrayList<>();
            var assignDistrictList: List<DistrictParentDto?> = ArrayList()
            //Get the values
            val gson = Gson()
            val json = sharedPreferences!!.getString(Constant.ASSIGN_DISTRICT, null)
            return if (json != null) {
                try {
                    val type = object : TypeToken<List<DistrictParentDto?>?>() {}.type
                    assignDistrictList = gson.fromJson(json, type)
                    assignDistrictList
                } catch (e: Exception) {
                    assignDistrictList
                }
            } else {
                assignDistrictList
            }
        }

    companion object {
        @JvmStatic
        var instance: SharedPreferenceManager? = null
            private set
        private var context: Context? = null

        var sharedPreferences: SharedPreferences? = null
            private set

        private lateinit var prefEdit: SharedPreferences.Editor

        @JvmStatic
        fun InitializeSharedPreferences(_context: Context?): SharedPreferenceManager? {
            if (instance == null) {
                instance = SharedPreferenceManager()
                context = _context
                sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context)
            }
            return instance
        }
    }
}