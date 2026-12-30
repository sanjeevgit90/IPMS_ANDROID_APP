package com.aurionpro.gsg_ipms.database

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import com.aurionpro.gsg_ipms.model.NotificationDto
import com.aurionpro.gsg_ipms.model.assets.AssetLocationResultDto
import com.aurionpro.gsg_ipms.model.menu.Childmenu
import com.aurionpro.gsg_ipms.model.menu.MenuDto
import java.text.SimpleDateFormat
import java.util.*

class DatabaseHelper private constructor(private val context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private var sInstance: DatabaseHelper? = null
        private const val TAG = "DatabaseHelper"

        // Logcat tag
        private const val LOG = "DatabaseHelper"

        // Database Version
        private const val DATABASE_VERSION = 3

        // Database Name
        private const val DATABASE_NAME = "localDatabase"

        // Table Names
        private const val TABLE_ProductMaster = "productMaster"

        // Table Names
        private const val TABLE_MENULIST = "MemuList"
        private const val TABLE_SUB_MENULIST = "SUBMemuList"
        private const val NOTIFICATION_TABLE = "notification_Table"
        private const val ASSET_LOCATION_TABLE = "asset_location_Table"

        // accet name column names
        private const val KEY_asset_name = "asset_name"

        // Common column names
        private const val KEY_menuName = "menuName"
        private const val KEY_title = "title"
        private const val KEY_pageUrl = "pageUrl"
        private const val KEY_viewRight = "viewRight"
        private const val KEY_editRight = "editRight"
        private const val KEY_deleteRight = "deleteRight"
        private const val KEY_imgAttachmentFilePath = "imgAttachmentFilePath"

        /*new menu list */
        private const val KEY_menuname = "menuname"
        private const val KEY_displayname = "displayname"
        private const val KEY_description = "description"
        private const val KEY_urlpath = "urlpath"
        private const val KEY_deleted = "deleted"
        private const val KEY_menuname_FK = "parentname"

        //<!--notification ---->
        private const val KEY_NOTIFICATION_TITLE = "title"
        private const val KEY_NOTIFICATION_MESSAGE = "message"
        private const val KEY_NOTIFICATION_STATUS = "status"
        private const val KEY_PONO = "pono"
        private const val KEY_NOTIFICATIONTYPE = "notificationType"
        private const val TIMESTAMP = "timestamp"
        private const val TIMESTAMP_SORTING = "timestamp_sorting"

        //<!-- submenu --------->
        private const val KEY_ID = "ID" //TEMP ID
        private const val KEY_subMenuName = "submenuName"
        private const val KEY_pageUrl1 = "pageUrl1"
        private const val KEY_viewRight1 = "viewRight1"
        private const val KEY_editRight1 = "editRight1"
        private const val KEY_deleteRight1 = "deleteRight1"
        private const val KEY_imgAttachmentFilePath1 = "imgAttachmentFilePath1"

        //<!-- Asset Location site --->
        private const val KEY_id = "id1"
        private const val KEY_locationName = "locationName"
        private const val KEY_locationAddress = "locationAddress"
        private const val KEY_policeStation = "policeStation"
        private const val KEY_zip = "zip"
        private const val KEY_lattitude = "lattitude"
        private const val KEY_longitude = "longitude"
        private const val KEY_contactPerson = "contactPerson"
        private const val KEY_phoneNo = "phoneNo"
        private const val KEY_emailId = "emailId"
        private const val KEY_status = "status"

        // private static final String KEY_pageSize = "pageSize";
        // private static final String KEY_pageNumber = "pageNumber";
        private const val KEY_sortingOrder = "sortingOrder"

        // private static final String KEY_columnName = "columnName";
        private const val KEY_policeStationName = "policeStationName"
        private const val KEY_cityName = "cityName"
        private const val KEY_stateName = "stateName"
        private const val KEY_districtName = "districtName"
        private const val KEY_city = "city"
        private const val KEY_state = "state"
        private const val KEY_country = "country"
        private const val KEY_district = "district"

        //private static final String KEY_isprioritySite = "isprioritySite";
        private const val KEY_surveyDate = "surveyDate"
        private const val KEY_approvalDate = "approvalDate"
        private const val KEY_createdBy = "createdBy"
        private const val KEY_createdDate = "createdDate"
        private const val KEY_lastUpdated = "lastUpdated"
        private const val KEY_lastUpdatedBy = "lastUpdatedBy"
        private const val KEY_productName = "productName"
        private const val KEY_werehouseName = "werehouseName"
        private const val KEY_product_qty = "product_qty"
        private const val CREATE_TABLE_MENULIST1 = ("CREATE TABLE " + TABLE_MENULIST + "(" + KEY_menuname
                + " TEXT PRIMARY KEY," + KEY_displayname + " TEXT," + KEY_description + " TEXT," + KEY_urlpath + " TEXT,"
                + KEY_deleted + " TEXT" + ")")
        private const val CREATE_TABLE_SUB_MENULIST1 = ("CREATE TABLE " + TABLE_SUB_MENULIST + "(" + KEY_menuname
                + " TEXT PRIMARY KEY," + KEY_displayname + " TEXT," + KEY_description + " TEXT," + KEY_urlpath + " TEXT,"
                + KEY_deleted + " TEXT," + KEY_menuname_FK + " TEXT" + ")")
        private const val CREATE_TABLE_productMaster = ("CREATE TABLE " + TABLE_ProductMaster + "(" + KEY_id
                + " TEXT PRIMARY KEY," + KEY_productName + " TEXT," + KEY_werehouseName + " TEXT," + KEY_product_qty + " TEXT" + ")")
        private const val CREATE_TABLE_ASSET_LIST = "CREATE TABLE " + ASSET_LOCATION_TABLE + "(" + KEY_ID + " INTEGER PRIMARY KEY," + KEY_locationName + " TEXT," + KEY_id + " TEXT," +
                KEY_locationAddress + " TEXT," + KEY_policeStation + " TEXT," + KEY_zip + " TEXT," + KEY_lattitude + " TEXT," + KEY_longitude + " INTEGER," + KEY_contactPerson + " TEXT," +
                KEY_phoneNo + " TEXT," + KEY_emailId + " TEXT," + KEY_status + " TEXT," +  /*KEY_pageSize + " TEXT,"+KEY_pageNumber + " TEXT,"+*/KEY_sortingOrder + " TEXT," +  /*KEY_columnName + " TEXT,"+*/KEY_policeStationName + " TEXT," +
                KEY_cityName + " TEXT," + KEY_stateName + " TEXT," + KEY_districtName + " TEXT," + KEY_city + " TEXT," + KEY_state + " TEXT," + KEY_country + " TEXT," +
                KEY_district + " TEXT," +  /*
            KEY_isprioritySite + " BOOL,"+*/KEY_surveyDate + " TEXT," + KEY_approvalDate + " TEXT," + KEY_createdBy + " TEXT," + KEY_createdDate + " TEXT," +
                KEY_lastUpdated + " TEXT," + KEY_lastUpdatedBy + " TEXT" + ")"
        private const val CREATE_TABLE_NOTIFICATION = "CREATE TABLE " + NOTIFICATION_TABLE + "(" + KEY_ID + " INTEGER PRIMARY KEY," + KEY_NOTIFICATION_TITLE + " TEXT," + KEY_NOTIFICATION_MESSAGE + " TEXT," + KEY_NOTIFICATION_STATUS + " TEXT," + KEY_PONO + " TEXT," + TIMESTAMP + " TEXT," + TIMESTAMP_SORTING + " INTEGER," + KEY_NOTIFICATIONTYPE + " TEXT " + ")"

        @JvmStatic
        @Synchronized
        fun getInstance(context: Context?): DatabaseHelper? {
            if (sInstance == null) {
                sInstance = DatabaseHelper(context!!.applicationContext)
            }
            return sInstance
        }
    }

    init {
        Log.v(LOG, "DATABASE_VERSION: " + DATABASE_VERSION)
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(CREATE_TABLE_NOTIFICATION)
        //db.execSQL(CREATE_TABLE_productMaster);
        db.execSQL(CREATE_TABLE_MENULIST1)
        db.execSQL(CREATE_TABLE_SUB_MENULIST1)
        Log.v(TAG, "Oncreate ")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        //		// on upgrade drop older tables

         Log.v(TAG, "onUpgrade ");
        if (oldVersion < 2) {
            db.execSQL("DROP TABLE IF EXISTS " + ASSET_LOCATION_TABLE);
            db.execSQL(CREATE_TABLE_ASSET_LIST);

            Log.v("vesion 2","execute onUpgrate method");
    }
        if (oldVersion < 3) {
            db.execSQL("DROP TABLE IF EXISTS " + NOTIFICATION_TABLE);
            db.execSQL("DROP TABLE IF EXISTS " + ASSET_LOCATION_TABLE);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_MENULIST);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_SUB_MENULIST);
            
            db.execSQL(CREATE_TABLE_NOTIFICATION)
            db.execSQL(CREATE_TABLE_ASSET_LIST)
            db.execSQL(CREATE_TABLE_MENULIST1)
            db.execSQL(CREATE_TABLE_SUB_MENULIST1)
        }
        /* reference : https://thebhwgroup.com/blog/how-android-sqlite-onupgrade  refer this link */
    }

    // ------------------------ "todos" table methods ----------------//
    fun createMenuList(menuList: MenuDto): Long {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(KEY_menuname, menuList.menuname)
        values.put(KEY_displayname, menuList.displayname)
        values.put(KEY_description, menuList.description)
        values.put(KEY_urlpath, menuList.urlpath)
        values.put(KEY_deleted, menuList.deleted)
        val rowid = db.insert(TABLE_MENULIST, null, values)
        if (menuList.childmenu.size > 0) {
            for (submenu in menuList.childmenu) {
                createSubMenuList(submenu, menuList.menuname)
            }
        }
        return rowid
    }

    fun createSubMenuList(subMenuDto: Childmenu, parent: String?): Long {
        val db = this.writableDatabase
        var rowid: Long = 0
        try {
            val values = ContentValues()
            values.put(KEY_menuname, subMenuDto.menuname)
            values.put(KEY_displayname, subMenuDto.displayname)
            values.put(KEY_description, subMenuDto.description)
            values.put(KEY_urlpath, subMenuDto.urlpath)
            values.put(KEY_deleted, subMenuDto.deleted)
            values.put(KEY_menuname_FK, parent)
            rowid = db.insert(TABLE_SUB_MENULIST, null, values)
        } catch (e: Exception) {
        }
        return rowid
    }

    fun addNotification(notificationDto: NotificationDto): Long {
        var rowid: Long = 0
        val values: ContentValues
        val db = this.writableDatabase
        values = ContentValues()
        values.put(KEY_NOTIFICATION_TITLE, notificationDto.title)
        values.put(KEY_NOTIFICATION_MESSAGE, notificationDto.message)
        values.put(KEY_NOTIFICATION_STATUS, notificationDto.status)
        values.put(KEY_PONO, notificationDto.purchaseOrderNo)
        values.put(TIMESTAMP, notificationDto.timestamp)
        values.put(TIMESTAMP_SORTING, notificationDto.timestamp_sorting)
        values.put(KEY_NOTIFICATIONTYPE, notificationDto.notificationType)
        rowid = db.insert(NOTIFICATION_TABLE, null, values)
        Log.v("dsd", "" + rowid)
        return rowid
    }

    fun updateNotificationFlag(id: Long) {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(KEY_NOTIFICATION_STATUS, "0")
        //  db.update(NOTIFICATION_TABLE, values, KEY_ID+" ='" + notificationDto.getnId()) + "'", null);
        db.update(NOTIFICATION_TABLE, values, KEY_ID + " ='" + id + "'", null)
        db.close()
    }

    fun getNotification(isunReadCount: Boolean): ArrayList<NotificationDto> {
        val db = this.readableDatabase
        val list = ArrayList<NotificationDto>()
        try {
            val cursor: Cursor?
            var notificationDto: NotificationDto
            var selectQuery = ""
            selectQuery = if (isunReadCount) {
                "SELECT * FROM " + NOTIFICATION_TABLE + " ORDER BY timestamp_sorting DESC"
                //  selectQuery = "SELECT * FROM " + NOTIFICATION_TABLE + " WHERE " + KEY_NOTIFICATION_STATUS + " ='1' ORDER BY timestamp_sorting DESC";
            } else {
                "SELECT * FROM " + NOTIFICATION_TABLE + " ORDER BY timestamp_sorting DESC"
            }
            // selectQuery = "SELECT * FROM notification_table WHERE timestamp_sorting >  DATETIME('now', '-7 day') ORDER BY date(timestamp_sorting) DESC";
            // selectQuery = "SELECT * FROM notification_table WHERE "+KEY_NOTIFICATION_STATUS+" ='1' ORDER BY date(timestamp) DESC ";
            cursor = db.rawQuery(selectQuery, null)
            if (cursor != null && cursor.count > 0) {
                if (cursor.moveToFirst()) {
                    do {
                        notificationDto = NotificationDto()
                        notificationDto.nId = cursor.getInt(0)
                        notificationDto.title = cursor.getString(1)
                        notificationDto.message = cursor.getString(2)
                        notificationDto.status = cursor.getString(3)
                        notificationDto.purchaseOrderNo = cursor.getString(4)
                        notificationDto.timestamp = cursor.getString(5)
                        notificationDto.timestamp_sorting = cursor.getInt(6).toLong()
                        notificationDto.notificationType = cursor.getString(7)
                        list.add(notificationDto)
                    } while (cursor.moveToNext())
                }
            }
            cursor.close()
            db.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }

    fun getCity(district: String): ArrayList<AssetLocationResultDto> {
        val db = this.readableDatabase
        var selectQuery = ""
        selectQuery = if (!district.contains("null")) {
            // district="";
            "SELECT DISTINCT " + KEY_city + "," + KEY_cityName + " FROM " + ASSET_LOCATION_TABLE + " WHERE " + KEY_district + " ='" + district + "'"
        } else {
            "SELECT DISTINCT " + KEY_city + "," + KEY_cityName + " FROM " + ASSET_LOCATION_TABLE
        }
        val list = ArrayList<AssetLocationResultDto>()
        val cursor: Cursor?
        var locationResultDto: AssetLocationResultDto
        cursor = db.rawQuery(selectQuery, null)
        if (cursor != null && cursor.count > 0) {
            if (cursor.moveToFirst()) {
                do {
                    locationResultDto = AssetLocationResultDto()
                    //locationResultDto.setId(cursor.getString(0));
                    locationResultDto.city = cursor.getString(0)
                    locationResultDto.cityName = cursor.getString(1)
                    list.add(locationResultDto)
                } while (cursor.moveToNext())
            }
        }
        cursor.close()
        db.close()
        return list
    }

    fun getPoliceStation(city: String, district: String): ArrayList<AssetLocationResultDto> {
        val db = this.readableDatabase
        var selectQuery = ""
        selectQuery = if (!city.contains("null") && !district.contains("null")) {
            //  city="";
            "SELECT DISTINCT " + KEY_policeStation + "," + KEY_policeStationName + " FROM " + ASSET_LOCATION_TABLE + " WHERE " + KEY_city + " ='" + city + "'"
        } else if (!city.contains("null")) {
            //  city="";
            "SELECT DISTINCT " + KEY_policeStation + "," + KEY_policeStationName + " FROM " + ASSET_LOCATION_TABLE + " WHERE " + KEY_city + " ='" + city + "'"
        } else if (!district.contains("null")) {
            // district="";
            "SELECT DISTINCT " + KEY_policeStation + "," + KEY_policeStationName + " FROM " + ASSET_LOCATION_TABLE + " WHERE " + KEY_district + "='" + district + "' "
        } else if (city.contains("null") && district.contains("null")) {
            //  city="";
            "SELECT DISTINCT " + KEY_policeStation + "," + KEY_policeStationName + " FROM " + ASSET_LOCATION_TABLE
        } else {
            "SELECT DISTINCT " + KEY_policeStation + "," + KEY_policeStationName
        }
        val list = ArrayList<AssetLocationResultDto>()
        val cursor: Cursor?
        var locationResultDto: AssetLocationResultDto
        cursor = db.rawQuery(selectQuery, null)
        if (cursor != null && cursor.count > 0) {
            if (cursor.moveToFirst()) {
                do {
                    locationResultDto = AssetLocationResultDto()
                    //locationResultDto.setId(cursor.getString(0));
                    locationResultDto.policeStation = cursor.getString(0)
                    locationResultDto.policeStationName = cursor.getString(1)
                    list.add(locationResultDto)
                } while (cursor.moveToNext())
            }
        }
        cursor.close()
        db.close()
        return list
    }

    fun getAssetLocation(policeStation: String, city: String, district: String): ArrayList<AssetLocationResultDto> {
        val db = this.readableDatabase
        var selectQuery = ""
        selectQuery = if (!policeStation.contains("null") && !city.contains("null") && !district.contains("null")) {
            //  city="";
            "SELECT DISTINCT " + KEY_id + "," + KEY_locationName + " FROM " + ASSET_LOCATION_TABLE + " WHERE " + KEY_policeStation + " ='" + policeStation + "'"
        } else if (policeStation.contains("null") && !city.contains("null") && !district.contains("null")) {
            //  city="";
            "SELECT DISTINCT " + KEY_id + "," + KEY_locationName + " FROM " + ASSET_LOCATION_TABLE + " WHERE " + KEY_city + " ='" + city + "'"
        } else if (policeStation.contains("null") && city.contains("null") && !district.contains("null")) {
            //  city="";
            "SELECT DISTINCT " + KEY_id + "," + KEY_locationName + " FROM " + ASSET_LOCATION_TABLE + " WHERE " + KEY_district + " ='" + district + "'"
        } else if (!policeStation.contains("null") && city.contains("null") && !district.contains("null")) {
            //  city="";
            "SELECT DISTINCT " + KEY_id + "," + KEY_locationName + " FROM " + ASSET_LOCATION_TABLE + " WHERE " + KEY_policeStation + " ='" + policeStation + "'"
        } else {
            "SELECT DISTINCT " + KEY_id + "," + KEY_locationName + " FROM " + ASSET_LOCATION_TABLE
        }
        val list = ArrayList<AssetLocationResultDto>()
        val cursor: Cursor?
        var locationResultDto: AssetLocationResultDto
        cursor = db.rawQuery(selectQuery, null)
        if (cursor != null && cursor.count > 0) {
            if (cursor.moveToFirst()) {
                do {
                    locationResultDto = AssetLocationResultDto()
                    //locationResultDto.setId(cursor.getString(0));
                    locationResultDto.id = cursor.getString(0)
                    locationResultDto.locationName = cursor.getString(1)
                    list.add(locationResultDto)
                } while (cursor.moveToNext())
            }
        }
        cursor.close()
        db.close()
        return list
    }

    fun createAssetLocation(assetLocation: AssetLocationResultDto): Long {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(KEY_id, assetLocation.id)
        values.put(KEY_locationName, assetLocation.locationName)
        values.put(KEY_locationAddress, assetLocation.locationAddress)
        values.put(KEY_policeStation, assetLocation.policeStation)
        values.put(KEY_zip, assetLocation.zip)
        values.put(KEY_lattitude, assetLocation.lattitude)
        values.put(KEY_longitude, assetLocation.longitude)
        values.put(KEY_contactPerson, assetLocation.contactPerson)
        values.put(KEY_phoneNo, assetLocation.phoneNo)
        values.put(KEY_emailId, assetLocation.emailId)
        values.put(KEY_status, assetLocation.status)
        values.put(KEY_sortingOrder, assetLocation.sortingOrder)
        values.put(KEY_policeStationName, assetLocation.policeStationName)
        values.put(KEY_cityName, assetLocation.cityName)
        values.put(KEY_stateName, assetLocation.stateName)
        values.put(KEY_districtName, assetLocation.districtName)
        values.put(KEY_city, assetLocation.city)
        values.put(KEY_state, assetLocation.state)
        values.put(KEY_country, assetLocation.country)
        values.put(KEY_district, assetLocation.district)
        // values.put(KEY_isprioritySite, assetLocation.getIsprioritySite());
        values.put(KEY_surveyDate, assetLocation.surveyDate)
        values.put(KEY_approvalDate, assetLocation.approvalDate)
        values.put(KEY_createdBy, assetLocation.createdBy)
        values.put(KEY_createdDate, assetLocation.createdDate)
        values.put(KEY_lastUpdated, assetLocation.lastUpdated)
        values.put(KEY_lastUpdatedBy, assetLocation.lastUpdatedBy)
        return db.insert(ASSET_LOCATION_TABLE, null, values)
    }

    fun deleteAssetLocationTable() {
        val db = this.writableDatabase
        db.delete(ASSET_LOCATION_TABLE, null, null)
    }

    // looping through all rows and adding to list
    fun getMenuList(): List<MenuDto> {
        val menuDataList: MutableList<MenuDto> = ArrayList()
        val selectQuery = "SELECT  * FROM " + TABLE_MENULIST
        Log.e(LOG, selectQuery)
        val db = this.readableDatabase
        val c: Cursor = db.rawQuery(selectQuery, null)
        // looping through all rows and adding to list
        if (c.moveToFirst()) {
            do {
                val menuDto = MenuDto()
                menuDto.menuname = c.getString(c.getColumnIndex(KEY_menuname))
                menuDto.displayname = c.getString(c.getColumnIndex(KEY_displayname))
//                if (c.getString(c.getColumnIndex(KEY_description)) != null) {
                    menuDto.description = c.getString(c.getColumnIndex(KEY_description))
//                } else {
//                    menuDto.description = ""
//                }
                menuDto.urlpath = c.getString(c.getColumnIndex(KEY_urlpath))
                menuDataList.add(menuDto)
            } while (c.moveToNext())
        }
        return menuDataList
    }

    fun getsubMenuList(Menuname: String): List<Childmenu> {
        val submenuDataList: MutableList<Childmenu> = ArrayList()
        val selectQuery = "SELECT  * FROM " + TABLE_SUB_MENULIST + " WHERE " + KEY_menuname_FK + "='" + Menuname + "'"
        Log.e(LOG, selectQuery)
        val db = this.readableDatabase
        val c = db.rawQuery(selectQuery, null)

        // looping through all rows and adding to list
        if (c.moveToFirst()) {
            do {
                val subMenuDto = Childmenu()
                subMenuDto.menuname = c.getString(c.getColumnIndex(KEY_menuname))
                subMenuDto.displayname = c.getString(c.getColumnIndex(KEY_displayname))
                subMenuDto.description = c.getString(c.getColumnIndex(KEY_description))
                subMenuDto.urlpath = c.getString(c.getColumnIndex(KEY_urlpath))
                subMenuDto.mainMenu = c.getString(c.getColumnIndex(KEY_menuname_FK))
                submenuDataList.add(subMenuDto)
            } while (c.moveToNext())
        }
        return submenuDataList
    }

    fun updateQTY(productname: String, werehouse: String, qty: Double) {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(KEY_product_qty, qty)
        //  db.update(NOTIFICATION_TABLE, values, KEY_ID+" ='" + notificationDto.getnId()) + "'", null);
        db.update(TABLE_ProductMaster, values, KEY_productName + " ='" + productname + "' AND " + KEY_werehouseName + "='" + werehouse + "'", null)
        // db.update(TABLE_ProductMaster, values, KEY_productName+" ='" + productname + "'", null);
        db.close()
    }

    fun deleteProductTablerow(werehouse: String) {
        val db = this.writableDatabase
        db.delete(TABLE_ProductMaster, KEY_productName + " ='" + werehouse + "'", null)
    }

    fun deleteProductTable() {
        val db = this.writableDatabase
        db.delete(TABLE_ProductMaster, null, null)
    }

    private val dateTime: String
        private get() {
            val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
            val date = Date()
            return dateFormat.format(date)
        }

    fun deleteMenuTable() {
        val db = this.writableDatabase
        db.delete(TABLE_MENULIST, null, null)
    }

    /*public void deleteAssetName() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(ASSET_NAME_TABLE, null, null);
    }*/
    fun deleteNotificationTable() {
        val db = this.writableDatabase
        db.delete(NOTIFICATION_TABLE, null, null)
    }

    fun deleteSubMenuTable() {
        val db = this.writableDatabase
        db.delete(TABLE_SUB_MENULIST, null, null)
    }


}