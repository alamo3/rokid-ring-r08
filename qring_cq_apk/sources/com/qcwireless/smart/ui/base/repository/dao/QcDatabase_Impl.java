package com.qcwireless.smart.ui.base.repository.dao;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.baidu.location.LocationConst;
import com.google.android.gms.common.Scopes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class QcDatabase_Impl extends QcDatabase {
    private volatile AnlaNameDao _anlaNameDao;
    private volatile ManualBloodOxygenDao _manualBloodOxygenDao;
    private volatile ManualBloodPressureDao _manualBloodPressureDao;
    private volatile ManualHrvDao _manualHrvDao;
    private volatile ManualPressureDao _manualPressureDao;
    private volatile QcAppManualHeartDao _qcAppManualHeartDao;
    private volatile QcAppManualSugarContinuousDao _qcAppManualSugarContinuousDao;
    private volatile QcAppManualSugarDao _qcAppManualSugarDao;
    private volatile QcAppManualTemperatureDao _qcAppManualTemperatureDao;
    private volatile QcBloodOxygenDao _qcBloodOxygenDao;
    private volatile QcBloodPressureDao _qcBloodPressureDao;
    private volatile QcBloodSugarDao _qcBloodSugarDao;
    private volatile QcContactsDao _qcContactsDao;
    private volatile QcCustomFaceDao _qcCustomFaceDao;
    private volatile QcCustomerPraiseDao _qcCustomerPraiseDao;
    private volatile QcDeviceDao _qcDeviceDao;
    private volatile QcDeviceSettingDao _qcDeviceSettingDao;
    private volatile QcEbookDao _qcEbookDao;
    private volatile QcEcgDao _qcEcgDao;
    private volatile QcFeedbackDao _qcFeedbackDao;
    private volatile QcGpsDetailDao _qcGpsDetailDao;
    private volatile QcHeartRateDetailDao _qcHeartRateDetailDao;
    private volatile QcHrvDetailDao _qcHrvDetailDao;
    private volatile QcManualHeartDao _qcManualHeartDao;
    private volatile QcMenstruationDao _qcMenstruationDao;
    private volatile QcMessagePushDao _qcMessagePushDao;
    private volatile QcMusicManagerDao _qcMusicManagerDao;
    private volatile QcMusicMenuDao _qcMusicMenuDao;
    private volatile QcMuslimDetailDao _qcMuslimDetailDao;
    private volatile QcMuslimTotalDao _qcMuslimTotalDao;
    private volatile QcPressureDetailDao _qcPressureDetailDao;
    private volatile QcQuranDao _qcQuranDao;
    private volatile QcSleepDetailDao _qcSleepDetailDao;
    private volatile QcSleepLunchProtocolDao _qcSleepLunchProtocolDao;
    private volatile QcSleepNewProtocolDao _qcSleepNewProtocolDao;
    private volatile QcSleepTotalDao _qcSleepTotalDao;
    private volatile QcSportPlusDetailDao _qcSportPlusDetailDao;
    private volatile QcStepDetailDao _qcStepDetailDao;
    private volatile QcStepTotalDao _qcStepTotalDao;
    private volatile QcSyncDao _qcSyncDao;
    private volatile QcTargetDao _qcTargetDao;
    private volatile QcTemperatureDao _qcTemperatureDao;
    private volatile QcUserDao _qcUserDao;
    private volatile QcWatchFaceDao _qcWatchFaceDao;
    private volatile QcWatchFaceIndexDao _qcWatchFaceIndexDao;
    private volatile WorshipTimeDao _worshipTimeDao;

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public AnlaNameDao anlaNameDao() {
        AnlaNameDao anlaNameDao;
        if (this._anlaNameDao != null) {
            return this._anlaNameDao;
        }
        synchronized (this) {
            try {
                if (this._anlaNameDao == null) {
                    this._anlaNameDao = new AnlaNameDao_Impl(this);
                }
                anlaNameDao = this._anlaNameDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return anlaNameDao;
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `user`");
            writableDatabase.execSQL("DELETE FROM `device_setting`");
            writableDatabase.execSQL("DELETE FROM `step_detail`");
            writableDatabase.execSQL("DELETE FROM `sleep_detail`");
            writableDatabase.execSQL("DELETE FROM `step_total`");
            writableDatabase.execSQL("DELETE FROM `sleep_total`");
            writableDatabase.execSQL("DELETE FROM `heart_rate_detail`");
            writableDatabase.execSQL("DELETE FROM `sport_plus_detail`");
            writableDatabase.execSQL("DELETE FROM `watch_face`");
            writableDatabase.execSQL("DELETE FROM `menstruation`");
            writableDatabase.execSQL("DELETE FROM `message_push`");
            writableDatabase.execSQL("DELETE FROM `sync_entity`");
            writableDatabase.execSQL("DELETE FROM `gps_detail`");
            writableDatabase.execSQL("DELETE FROM `blood_pressure`");
            writableDatabase.execSQL("DELETE FROM `blood_oxygen`");
            writableDatabase.execSQL("DELETE FROM `feedback`");
            writableDatabase.execSQL("DELETE FROM `custom_face`");
            writableDatabase.execSQL("DELETE FROM `temperature_entity`");
            writableDatabase.execSQL("DELETE FROM `sleep_new_protocol`");
            writableDatabase.execSQL("DELETE FROM `contact_entity`");
            writableDatabase.execSQL("DELETE FROM `manual_heart_entity`");
            writableDatabase.execSQL("DELETE FROM `pay_watch_face`");
            writableDatabase.execSQL("DELETE FROM `watch_face_index`");
            writableDatabase.execSQL("DELETE FROM `music_to_device`");
            writableDatabase.execSQL("DELETE FROM `song_menu`");
            writableDatabase.execSQL("DELETE FROM `ebook_entity`");
            writableDatabase.execSQL("DELETE FROM `blood_sugar`");
            writableDatabase.execSQL("DELETE FROM `target_entity`");
            writableDatabase.execSQL("DELETE FROM `pressure_detail`");
            writableDatabase.execSQL("DELETE FROM `blood_oxygen_manual`");
            writableDatabase.execSQL("DELETE FROM `pressure_manual`");
            writableDatabase.execSQL("DELETE FROM `app_heart`");
            writableDatabase.execSQL("DELETE FROM `app_sugar`");
            writableDatabase.execSQL("DELETE FROM `app_continuous_sugar`");
            writableDatabase.execSQL("DELETE FROM `blood_pressure_manual`");
            writableDatabase.execSQL("DELETE FROM `hrv_detail`");
            writableDatabase.execSQL("DELETE FROM `hrv_manual`");
            writableDatabase.execSQL("DELETE FROM `muslim_total`");
            writableDatabase.execSQL("DELETE FROM `muslim_detail`");
            writableDatabase.execSQL("DELETE FROM `app_temperature`");
            writableDatabase.execSQL("DELETE FROM `sleep_lunch_protocol`");
            writableDatabase.execSQL("DELETE FROM `qc_ecg_entity`");
            writableDatabase.execSQL("DELETE FROM `anla_name_entity`");
            writableDatabase.execSQL("DELETE FROM `worship_time_entity`");
            writableDatabase.execSQL("DELETE FROM `quran_entity`");
            writableDatabase.execSQL("DELETE FROM `device_entity`");
            writableDatabase.execSQL("DELETE FROM `customer_praise_entity`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "user", "device_setting", "step_detail", "sleep_detail", "step_total", "sleep_total", "heart_rate_detail", "sport_plus_detail", "watch_face", "menstruation", "message_push", "sync_entity", "gps_detail", "blood_pressure", "blood_oxygen", "feedback", "custom_face", "temperature_entity", "sleep_new_protocol", "contact_entity", "manual_heart_entity", "pay_watch_face", "watch_face_index", "music_to_device", "song_menu", "ebook_entity", "blood_sugar", "target_entity", "pressure_detail", "blood_oxygen_manual", "pressure_manual", "app_heart", "app_sugar", "app_continuous_sugar", "blood_pressure_manual", "hrv_detail", "hrv_manual", "muslim_total", "muslim_detail", "app_temperature", "sleep_lunch_protocol", "qc_ecg_entity", "anla_name_entity", "worship_time_entity", "quran_entity", "device_entity", "customer_praise_entity");
    }

    @Override // androidx.room.RoomDatabase
    public SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(55) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `user` (`uid` INTEGER NOT NULL, `email` TEXT NOT NULL, `nick` TEXT NOT NULL, `gender` INTEGER NOT NULL, `weight` REAL NOT NULL, `weight_lbs` INTEGER NOT NULL, `height` REAL NOT NULL, `birthday` TEXT NOT NULL, `avatar_url` TEXT NOT NULL, `local_avatar_url` TEXT NOT NULL, `goal_steps` INTEGER NOT NULL, `goal_calorie` REAL NOT NULL, `goal_distance` REAL NOT NULL, `goal_sport_time` REAL NOT NULL, `goal_sleep_time` REAL NOT NULL, `register_date` TEXT NOT NULL, `update` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `device_setting` (`mac` TEXT NOT NULL, `setting_action` TEXT NOT NULL, `content` TEXT NOT NULL, PRIMARY KEY(`mac`, `setting_action`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `step_detail` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `interval` INTEGER NOT NULL, `total_active_time` INTEGER NOT NULL, `index_str` TEXT NOT NULL, `counts` TEXT NOT NULL, `miles` TEXT NOT NULL, `calories` TEXT NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `sleep_detail` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `interval` INTEGER NOT NULL, `index_str` TEXT NOT NULL, `quality` TEXT NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `step_total` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `step` INTEGER NOT NULL, `distance` INTEGER NOT NULL, `calorie` INTEGER NOT NULL, `unix_time` INTEGER NOT NULL, `isUploadServer` INTEGER NOT NULL, `upload_server_unit_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `sleep_total` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `total_sleep` INTEGER NOT NULL, `deep_sleep` INTEGER NOT NULL, `light_sleep` INTEGER NOT NULL, `rapid_sleep` INTEGER NOT NULL, `awake` INTEGER NOT NULL, `start_time` INTEGER NOT NULL, `end_time` INTEGER NOT NULL, `lunch_start` INTEGER NOT NULL, `lunch_end` INTEGER NOT NULL, `unix_time` INTEGER NOT NULL, `avg_heart` INTEGER NOT NULL, `avg_blood_oxygen` INTEGER NOT NULL, `avg_hrv` INTEGER NOT NULL, `bedtime` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `heart_rate_detail` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `interval` INTEGER NOT NULL, `index_str` TEXT NOT NULL, `value` TEXT NOT NULL, `unix_time` INTEGER NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, `isUploadServer` INTEGER NOT NULL, `upload_server_unit_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `sport_plus_detail` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `start_time` INTEGER NOT NULL, `sport_type` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `distance` REAL NOT NULL, `calories` REAL NOT NULL, `steps` INTEGER NOT NULL, `rate_value` TEXT NOT NULL, `avg_rate` INTEGER NOT NULL, `sync` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `start_time`, `sport_type`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `watch_face` (`name` TEXT NOT NULL, `hardware_version` TEXT NOT NULL, `pre_image_url` TEXT NOT NULL, `bin_url` TEXT NOT NULL, `price` REAL NOT NULL, `face_type` INTEGER NOT NULL, `face_desc` TEXT NOT NULL, `local_image_url` TEXT NOT NULL, `local_bin_url` TEXT NOT NULL, `market_version` INTEGER NOT NULL, `type_id` INTEGER NOT NULL, PRIMARY KEY(`name`, `hardware_version`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `menstruation` (`mid` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `month_date` TEXT, `year` INTEGER NOT NULL, `month` INTEGER NOT NULL, `start_time` INTEGER NOT NULL, `end_time` INTEGER NOT NULL, `duration` INTEGER NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `message_push` (`package_name` TEXT NOT NULL, `open` INTEGER NOT NULL, PRIMARY KEY(`package_name`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `sync_entity` (`uid` INTEGER NOT NULL, `data_action` TEXT NOT NULL, `last_sync_id` INTEGER NOT NULL, PRIMARY KEY(`uid`, `data_action`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `gps_detail` (`start_time` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `distance` REAL NOT NULL, `calorie` REAL NOT NULL, `locations` TEXT NOT NULL, `date_str` TEXT NOT NULL, `gps_type` INTEGER NOT NULL, PRIMARY KEY(`start_time`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `blood_pressure` (`device_address` TEXT NOT NULL, `unix_time` INTEGER NOT NULL, `sbp` INTEGER NOT NULL, `dbp` INTEGER NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `unix_time`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `blood_oxygen` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `min_array` TEXT NOT NULL, `max_array` TEXT NOT NULL, `unix_time` INTEGER NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, `isUploadServer` INTEGER NOT NULL, `upload_server_unit_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `feedback` (`type_id` INTEGER NOT NULL, `feedback_id` INTEGER NOT NULL, `content` TEXT NOT NULL, PRIMARY KEY(`type_id`, `feedback_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `custom_face` (`address` TEXT NOT NULL, `hd_version` TEXT NOT NULL, `type` INTEGER NOT NULL, `x` INTEGER NOT NULL, `y` INTEGER NOT NULL, `image_url` TEXT NOT NULL, `local_url` TEXT NOT NULL, PRIMARY KEY(`hd_version`, `type`, `address`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `temperature_entity` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `unix_time` INTEGER NOT NULL, `temperature` REAL NOT NULL, `min` INTEGER NOT NULL, `sync` INTEGER NOT NULL, `manual_flag` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`, `min`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `sleep_new_protocol` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `detail` TEXT NOT NULL, `st` INTEGER NOT NULL, `et` INTEGER NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, `lunch_list` TEXT NOT NULL, `isUploadServer` INTEGER NOT NULL, `upload_server_unit_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `contact_entity` (`mac` TEXT NOT NULL, `phone_number` TEXT NOT NULL, `contact_name` TEXT NOT NULL, `status` INTEGER NOT NULL, `first_name` TEXT NOT NULL, PRIMARY KEY(`mac`, `phone_number`, `contact_name`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `manual_heart_entity` (`mac` TEXT NOT NULL, `date_str` TEXT NOT NULL, `content` TEXT NOT NULL, `isUploadServer` INTEGER NOT NULL, `upload_server_unit_time` INTEGER NOT NULL, PRIMARY KEY(`mac`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `pay_watch_face` (`uid` INTEGER NOT NULL, `name` TEXT NOT NULL, `hardware_version` TEXT NOT NULL, `pre_image_url` TEXT NOT NULL, `bin_url` TEXT NOT NULL, `pay_status` INTEGER NOT NULL, `order_number` TEXT NOT NULL, `google_order_id` TEXT NOT NULL, PRIMARY KEY(`uid`, `name`, `hardware_version`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `watch_face_index` (`name` TEXT NOT NULL, `hardware_version` TEXT NOT NULL, `pre_image_url` TEXT NOT NULL, `bin_url` TEXT NOT NULL, `price` REAL NOT NULL, `local_image_url` TEXT NOT NULL, `local_bin_url` TEXT NOT NULL, `type_id` INTEGER NOT NULL, `position` INTEGER NOT NULL, PRIMARY KEY(`hardware_version`, `type_id`, `position`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `music_to_device` (`device_address` TEXT NOT NULL, `music_name` TEXT NOT NULL, `singer` TEXT NOT NULL, `size` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `path` TEXT NOT NULL, `album_id` INTEGER NOT NULL, `song_menu_name` TEXT NOT NULL, `song_menu_id` INTEGER NOT NULL, PRIMARY KEY(`music_name`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `song_menu` (`device_address` TEXT NOT NULL, `menu_id` INTEGER NOT NULL, `menu_name` TEXT NOT NULL, PRIMARY KEY(`menu_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ebook_entity` (`book_name` TEXT NOT NULL, `first_name` TEXT NOT NULL, `file_path` TEXT NOT NULL, PRIMARY KEY(`book_name`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `blood_sugar` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `min_array` TEXT NOT NULL, `max_array` TEXT NOT NULL, `unix_time` INTEGER NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `target_entity` (`device_address` TEXT NOT NULL, `goal_steps` INTEGER NOT NULL, `goal_calorie` REAL NOT NULL, `goal_distance` REAL NOT NULL, `goal_sport_time` REAL NOT NULL, `goal_sleep_time` REAL NOT NULL, `sleep_start` INTEGER NOT NULL, `sleep_end` INTEGER NOT NULL, `sleepDuration` INTEGER NOT NULL, PRIMARY KEY(`device_address`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `pressure_detail` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `interval` INTEGER NOT NULL, `index_str` TEXT NOT NULL, `value` TEXT NOT NULL, `unix_time` INTEGER NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `blood_oxygen_manual` (`mac` TEXT NOT NULL, `date_str` TEXT NOT NULL, `blood_oxygen` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `isUploadServer` INTEGER NOT NULL, `upload_server_unit_time` INTEGER NOT NULL, PRIMARY KEY(`mac`, `timestamp`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `pressure_manual` (`mac` TEXT NOT NULL, `date_str` TEXT NOT NULL, `pressure` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`mac`, `timestamp`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `app_heart` (`mac` TEXT NOT NULL, `date_str` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `heart` INTEGER NOT NULL, `isUploadServer` INTEGER NOT NULL, `upload_server_unit_time` INTEGER NOT NULL, PRIMARY KEY(`mac`, `timestamp`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `app_sugar` (`mac` TEXT NOT NULL, `date_str` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `sugar` INTEGER NOT NULL, PRIMARY KEY(`mac`, `timestamp`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `app_continuous_sugar` (`mac` TEXT NOT NULL, `date_str` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `min_sugar` INTEGER NOT NULL, `max_sugar` INTEGER NOT NULL, `hour` INTEGER NOT NULL, PRIMARY KEY(`mac`, `date_str`, `hour`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `blood_pressure_manual` (`mac` TEXT NOT NULL, `date_str` TEXT NOT NULL, `sbp` INTEGER NOT NULL, `dbp` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`mac`, `timestamp`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `hrv_detail` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `interval` INTEGER NOT NULL, `index_str` TEXT NOT NULL, `value` TEXT NOT NULL, `unix_time` INTEGER NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `hrv_manual` (`mac` TEXT NOT NULL, `date_str` TEXT NOT NULL, `hrv` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`mac`, `timestamp`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `muslim_total` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `count` INTEGER NOT NULL, `unix_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `muslim_detail` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `interval` INTEGER NOT NULL, `index_str` TEXT NOT NULL, `counts` TEXT NOT NULL, `unix_time` INTEGER NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `app_temperature` (`mac` TEXT NOT NULL, `date_str` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `temperature` REAL NOT NULL, PRIMARY KEY(`mac`, `timestamp`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `sleep_lunch_protocol` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `detail` TEXT NOT NULL, `lunch_st` INTEGER NOT NULL, `lunch_et` INTEGER NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, `isUploadServer` INTEGER NOT NULL, `upload_server_unit_time` INTEGER NOT NULL, `lunch_list` TEXT NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `qc_ecg_entity` (`device_address` TEXT NOT NULL, `date_str` TEXT NOT NULL, `type` INTEGER NOT NULL, `data_list` TEXT NOT NULL, `avg_heart` INTEGER NOT NULL, `unix_time` INTEGER NOT NULL, `sync` INTEGER NOT NULL, `last_sync_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`, `date_str`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `anla_name_entity` (`create_time` INTEGER NOT NULL, `arabic_name` TEXT NOT NULL, `chinese_name` TEXT NOT NULL, `english_name` TEXT NOT NULL, `collection` INTEGER NOT NULL, `index_str` TEXT NOT NULL, PRIMARY KEY(`create_time`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `worship_time_entity` (`worship_uuid` TEXT NOT NULL, `date_str` TEXT NOT NULL, `worship_time` INTEGER NOT NULL, `worship_time_str` TEXT NOT NULL, `is_selected` INTEGER NOT NULL, `is_reminded` INTEGER NOT NULL, `offset_time` INTEGER NOT NULL, `advance_time` INTEGER NOT NULL, PRIMARY KEY(`worship_uuid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `quran_entity` (`content_uuid` TEXT NOT NULL, `title_json` TEXT NOT NULL, `content_type` INTEGER NOT NULL, `list_json_chinese` TEXT NOT NULL, `list_json_english` TEXT NOT NULL, `list_json_ar` TEXT NOT NULL, `is_collection` INTEGER NOT NULL, `collection_time` INTEGER NOT NULL, PRIMARY KEY(`content_uuid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `device_entity` (`device_address` TEXT NOT NULL, `device_name` TEXT NOT NULL, `fm_version` TEXT NOT NULL, `img_local_url` TEXT NOT NULL, `img_url` TEXT NOT NULL, `device_type` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, PRIMARY KEY(`device_address`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `customer_praise_entity` (`uuid` TEXT NOT NULL, `device_address` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `start_time` INTEGER NOT NULL, `end_time` INTEGER NOT NULL, `praise_count` INTEGER NOT NULL, PRIMARY KEY(`uuid`))");
                supportSQLiteDatabase.execSQL(RoomMasterTable.CREATE_QUERY);
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'bf0a37d4c17f2061f523c26f437471b2')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `user`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `device_setting`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `step_detail`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `sleep_detail`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `step_total`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `sleep_total`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `heart_rate_detail`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `sport_plus_detail`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `watch_face`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `menstruation`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `message_push`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `sync_entity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `gps_detail`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `blood_pressure`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `blood_oxygen`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `feedback`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `custom_face`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `temperature_entity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `sleep_new_protocol`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `contact_entity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `manual_heart_entity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `pay_watch_face`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `watch_face_index`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `music_to_device`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `song_menu`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `ebook_entity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `blood_sugar`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `target_entity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `pressure_detail`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `blood_oxygen_manual`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `pressure_manual`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `app_heart`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `app_sugar`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `app_continuous_sugar`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `blood_pressure_manual`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `hrv_detail`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `hrv_manual`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `muslim_total`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `muslim_detail`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `app_temperature`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `sleep_lunch_protocol`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `qc_ecg_entity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `anla_name_entity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `worship_time_entity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `quran_entity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `device_entity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `customer_praise_entity`");
                if (((RoomDatabase) QcDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) QcDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) QcDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                if (((RoomDatabase) QcDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) QcDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) QcDatabase_Impl.this).mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                ((RoomDatabase) QcDatabase_Impl.this).mDatabase = supportSQLiteDatabase;
                QcDatabase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
                if (((RoomDatabase) QcDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) QcDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) QcDatabase_Impl.this).mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(17);
                map.put("uid", new TableInfo.Column("uid", "INTEGER", true, 1, null, 1));
                map.put(Scopes.EMAIL, new TableInfo.Column(Scopes.EMAIL, "TEXT", true, 0, null, 1));
                map.put("nick", new TableInfo.Column("nick", "TEXT", true, 0, null, 1));
                map.put("gender", new TableInfo.Column("gender", "INTEGER", true, 0, null, 1));
                map.put("weight", new TableInfo.Column("weight", "REAL", true, 0, null, 1));
                map.put("weight_lbs", new TableInfo.Column("weight_lbs", "INTEGER", true, 0, null, 1));
                map.put("height", new TableInfo.Column("height", "REAL", true, 0, null, 1));
                map.put("birthday", new TableInfo.Column("birthday", "TEXT", true, 0, null, 1));
                map.put("avatar_url", new TableInfo.Column("avatar_url", "TEXT", true, 0, null, 1));
                map.put("local_avatar_url", new TableInfo.Column("local_avatar_url", "TEXT", true, 0, null, 1));
                map.put("goal_steps", new TableInfo.Column("goal_steps", "INTEGER", true, 0, null, 1));
                map.put("goal_calorie", new TableInfo.Column("goal_calorie", "REAL", true, 0, null, 1));
                map.put("goal_distance", new TableInfo.Column("goal_distance", "REAL", true, 0, null, 1));
                map.put("goal_sport_time", new TableInfo.Column("goal_sport_time", "REAL", true, 0, null, 1));
                map.put("goal_sleep_time", new TableInfo.Column("goal_sleep_time", "REAL", true, 0, null, 1));
                map.put("register_date", new TableInfo.Column("register_date", "TEXT", true, 0, null, 1));
                map.put("update", new TableInfo.Column("update", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("user", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "user");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "user(com.qcwireless.smart.ui.base.repository.entity.UserEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(3);
                map2.put("mac", new TableInfo.Column("mac", "TEXT", true, 1, null, 1));
                map2.put("setting_action", new TableInfo.Column("setting_action", "TEXT", true, 2, null, 1));
                map2.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("device_setting", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "device_setting");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "device_setting(com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(10);
                map3.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map3.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map3.put("interval", new TableInfo.Column("interval", "INTEGER", true, 0, null, 1));
                map3.put("total_active_time", new TableInfo.Column("total_active_time", "INTEGER", true, 0, null, 1));
                map3.put("index_str", new TableInfo.Column("index_str", "TEXT", true, 0, null, 1));
                map3.put("counts", new TableInfo.Column("counts", "TEXT", true, 0, null, 1));
                map3.put("miles", new TableInfo.Column("miles", "TEXT", true, 0, null, 1));
                map3.put("calories", new TableInfo.Column("calories", "TEXT", true, 0, null, 1));
                map3.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map3.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("step_detail", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "step_detail");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenHelper.ValidationResult(false, "step_detail(com.qcwireless.smart.ui.base.repository.entity.StepDetail).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(7);
                map4.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map4.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map4.put("interval", new TableInfo.Column("interval", "INTEGER", true, 0, null, 1));
                map4.put("index_str", new TableInfo.Column("index_str", "TEXT", true, 0, null, 1));
                map4.put("quality", new TableInfo.Column("quality", "TEXT", true, 0, null, 1));
                map4.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map4.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo7 = new TableInfo("sleep_detail", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(supportSQLiteDatabase, "sleep_detail");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenHelper.ValidationResult(false, "sleep_detail(com.qcwireless.smart.ui.base.repository.entity.SleepDetail).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                HashMap map5 = new HashMap(8);
                map5.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map5.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map5.put("step", new TableInfo.Column("step", "INTEGER", true, 0, null, 1));
                map5.put("distance", new TableInfo.Column("distance", "INTEGER", true, 0, null, 1));
                map5.put("calorie", new TableInfo.Column("calorie", "INTEGER", true, 0, null, 1));
                map5.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 0, null, 1));
                map5.put("isUploadServer", new TableInfo.Column("isUploadServer", "INTEGER", true, 0, null, 1));
                map5.put("upload_server_unit_time", new TableInfo.Column("upload_server_unit_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo9 = new TableInfo("step_total", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(supportSQLiteDatabase, "step_total");
                if (!tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenHelper.ValidationResult(false, "step_total(com.qcwireless.smart.ui.base.repository.entity.StepTotal).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
                }
                HashMap map6 = new HashMap(16);
                map6.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map6.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map6.put("total_sleep", new TableInfo.Column("total_sleep", "INTEGER", true, 0, null, 1));
                map6.put("deep_sleep", new TableInfo.Column("deep_sleep", "INTEGER", true, 0, null, 1));
                map6.put("light_sleep", new TableInfo.Column("light_sleep", "INTEGER", true, 0, null, 1));
                map6.put("rapid_sleep", new TableInfo.Column("rapid_sleep", "INTEGER", true, 0, null, 1));
                map6.put("awake", new TableInfo.Column("awake", "INTEGER", true, 0, null, 1));
                map6.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 0, null, 1));
                map6.put("end_time", new TableInfo.Column("end_time", "INTEGER", true, 0, null, 1));
                map6.put("lunch_start", new TableInfo.Column("lunch_start", "INTEGER", true, 0, null, 1));
                map6.put("lunch_end", new TableInfo.Column("lunch_end", "INTEGER", true, 0, null, 1));
                map6.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 0, null, 1));
                map6.put("avg_heart", new TableInfo.Column("avg_heart", "INTEGER", true, 0, null, 1));
                map6.put("avg_blood_oxygen", new TableInfo.Column("avg_blood_oxygen", "INTEGER", true, 0, null, 1));
                map6.put("avg_hrv", new TableInfo.Column("avg_hrv", "INTEGER", true, 0, null, 1));
                map6.put("bedtime", new TableInfo.Column("bedtime", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo11 = new TableInfo("sleep_total", map6, new HashSet(0), new HashSet(0));
                TableInfo tableInfo12 = TableInfo.read(supportSQLiteDatabase, "sleep_total");
                if (!tableInfo11.equals(tableInfo12)) {
                    return new RoomOpenHelper.ValidationResult(false, "sleep_total(com.qcwireless.smart.ui.base.repository.entity.SleepTotalHistory).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
                }
                HashMap map7 = new HashMap(10);
                map7.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map7.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map7.put("interval", new TableInfo.Column("interval", "INTEGER", true, 0, null, 1));
                map7.put("index_str", new TableInfo.Column("index_str", "TEXT", true, 0, null, 1));
                map7.put("value", new TableInfo.Column("value", "TEXT", true, 0, null, 1));
                map7.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 0, null, 1));
                map7.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map7.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                map7.put("isUploadServer", new TableInfo.Column("isUploadServer", "INTEGER", true, 0, null, 1));
                map7.put("upload_server_unit_time", new TableInfo.Column("upload_server_unit_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo13 = new TableInfo("heart_rate_detail", map7, new HashSet(0), new HashSet(0));
                TableInfo tableInfo14 = TableInfo.read(supportSQLiteDatabase, "heart_rate_detail");
                if (!tableInfo13.equals(tableInfo14)) {
                    return new RoomOpenHelper.ValidationResult(false, "heart_rate_detail(com.qcwireless.smart.ui.base.repository.entity.HeartRateDetail).\n Expected:\n" + tableInfo13 + "\n Found:\n" + tableInfo14);
                }
                HashMap map8 = new HashMap(11);
                map8.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map8.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 0, null, 1));
                map8.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 2, null, 1));
                map8.put("sport_type", new TableInfo.Column("sport_type", "INTEGER", true, 3, null, 1));
                map8.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
                map8.put("distance", new TableInfo.Column("distance", "REAL", true, 0, null, 1));
                map8.put("calories", new TableInfo.Column("calories", "REAL", true, 0, null, 1));
                map8.put("steps", new TableInfo.Column("steps", "INTEGER", true, 0, null, 1));
                map8.put("rate_value", new TableInfo.Column("rate_value", "TEXT", true, 0, null, 1));
                map8.put("avg_rate", new TableInfo.Column("avg_rate", "INTEGER", true, 0, null, 1));
                map8.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo15 = new TableInfo("sport_plus_detail", map8, new HashSet(0), new HashSet(0));
                TableInfo tableInfo16 = TableInfo.read(supportSQLiteDatabase, "sport_plus_detail");
                if (!tableInfo15.equals(tableInfo16)) {
                    return new RoomOpenHelper.ValidationResult(false, "sport_plus_detail(com.qcwireless.smart.ui.base.repository.entity.SportPlusDetail).\n Expected:\n" + tableInfo15 + "\n Found:\n" + tableInfo16);
                }
                HashMap map9 = new HashMap(11);
                map9.put("name", new TableInfo.Column("name", "TEXT", true, 1, null, 1));
                map9.put("hardware_version", new TableInfo.Column("hardware_version", "TEXT", true, 2, null, 1));
                map9.put("pre_image_url", new TableInfo.Column("pre_image_url", "TEXT", true, 0, null, 1));
                map9.put("bin_url", new TableInfo.Column("bin_url", "TEXT", true, 0, null, 1));
                map9.put("price", new TableInfo.Column("price", "REAL", true, 0, null, 1));
                map9.put("face_type", new TableInfo.Column("face_type", "INTEGER", true, 0, null, 1));
                map9.put("face_desc", new TableInfo.Column("face_desc", "TEXT", true, 0, null, 1));
                map9.put("local_image_url", new TableInfo.Column("local_image_url", "TEXT", true, 0, null, 1));
                map9.put("local_bin_url", new TableInfo.Column("local_bin_url", "TEXT", true, 0, null, 1));
                map9.put("market_version", new TableInfo.Column("market_version", "INTEGER", true, 0, null, 1));
                map9.put("type_id", new TableInfo.Column("type_id", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo17 = new TableInfo("watch_face", map9, new HashSet(0), new HashSet(0));
                TableInfo tableInfo18 = TableInfo.read(supportSQLiteDatabase, "watch_face");
                if (!tableInfo17.equals(tableInfo18)) {
                    return new RoomOpenHelper.ValidationResult(false, "watch_face(com.qcwireless.smart.ui.base.repository.entity.WatchFace).\n Expected:\n" + tableInfo17 + "\n Found:\n" + tableInfo18);
                }
                HashMap map10 = new HashMap(7);
                map10.put("mid", new TableInfo.Column("mid", "INTEGER", true, 1, null, 1));
                map10.put("month_date", new TableInfo.Column("month_date", "TEXT", false, 0, null, 1));
                map10.put("year", new TableInfo.Column("year", "INTEGER", true, 0, null, 1));
                map10.put("month", new TableInfo.Column("month", "INTEGER", true, 0, null, 1));
                map10.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 0, null, 1));
                map10.put("end_time", new TableInfo.Column("end_time", "INTEGER", true, 0, null, 1));
                map10.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo19 = new TableInfo("menstruation", map10, new HashSet(0), new HashSet(0));
                TableInfo tableInfo20 = TableInfo.read(supportSQLiteDatabase, "menstruation");
                if (!tableInfo19.equals(tableInfo20)) {
                    return new RoomOpenHelper.ValidationResult(false, "menstruation(com.qcwireless.smart.ui.base.repository.entity.MenstruationEntity).\n Expected:\n" + tableInfo19 + "\n Found:\n" + tableInfo20);
                }
                HashMap map11 = new HashMap(2);
                map11.put("package_name", new TableInfo.Column("package_name", "TEXT", true, 1, null, 1));
                map11.put("open", new TableInfo.Column("open", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo21 = new TableInfo("message_push", map11, new HashSet(0), new HashSet(0));
                TableInfo tableInfo22 = TableInfo.read(supportSQLiteDatabase, "message_push");
                if (!tableInfo21.equals(tableInfo22)) {
                    return new RoomOpenHelper.ValidationResult(false, "message_push(com.qcwireless.smart.ui.base.repository.entity.MessagePushEntity).\n Expected:\n" + tableInfo21 + "\n Found:\n" + tableInfo22);
                }
                HashMap map12 = new HashMap(3);
                map12.put("uid", new TableInfo.Column("uid", "INTEGER", true, 1, null, 1));
                map12.put("data_action", new TableInfo.Column("data_action", "TEXT", true, 2, null, 1));
                map12.put("last_sync_id", new TableInfo.Column("last_sync_id", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo23 = new TableInfo("sync_entity", map12, new HashSet(0), new HashSet(0));
                TableInfo tableInfo24 = TableInfo.read(supportSQLiteDatabase, "sync_entity");
                if (!tableInfo23.equals(tableInfo24)) {
                    return new RoomOpenHelper.ValidationResult(false, "sync_entity(com.qcwireless.smart.ui.base.repository.entity.SyncDataEntity).\n Expected:\n" + tableInfo23 + "\n Found:\n" + tableInfo24);
                }
                HashMap map13 = new HashMap(7);
                map13.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 1, null, 1));
                map13.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
                map13.put("distance", new TableInfo.Column("distance", "REAL", true, 0, null, 1));
                map13.put("calorie", new TableInfo.Column("calorie", "REAL", true, 0, null, 1));
                map13.put("locations", new TableInfo.Column("locations", "TEXT", true, 0, null, 1));
                map13.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 0, null, 1));
                map13.put("gps_type", new TableInfo.Column("gps_type", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo25 = new TableInfo("gps_detail", map13, new HashSet(0), new HashSet(0));
                TableInfo tableInfo26 = TableInfo.read(supportSQLiteDatabase, "gps_detail");
                if (!tableInfo25.equals(tableInfo26)) {
                    return new RoomOpenHelper.ValidationResult(false, "gps_detail(com.qcwireless.smart.ui.base.repository.entity.GpsDetail).\n Expected:\n" + tableInfo25 + "\n Found:\n" + tableInfo26);
                }
                HashMap map14 = new HashMap(6);
                map14.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map14.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 2, null, 1));
                map14.put("sbp", new TableInfo.Column("sbp", "INTEGER", true, 0, null, 1));
                map14.put("dbp", new TableInfo.Column("dbp", "INTEGER", true, 0, null, 1));
                map14.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map14.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo27 = new TableInfo("blood_pressure", map14, new HashSet(0), new HashSet(0));
                TableInfo tableInfo28 = TableInfo.read(supportSQLiteDatabase, "blood_pressure");
                if (!tableInfo27.equals(tableInfo28)) {
                    return new RoomOpenHelper.ValidationResult(false, "blood_pressure(com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity).\n Expected:\n" + tableInfo27 + "\n Found:\n" + tableInfo28);
                }
                HashMap map15 = new HashMap(9);
                map15.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map15.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map15.put("min_array", new TableInfo.Column("min_array", "TEXT", true, 0, null, 1));
                map15.put("max_array", new TableInfo.Column("max_array", "TEXT", true, 0, null, 1));
                map15.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 0, null, 1));
                map15.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map15.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                map15.put("isUploadServer", new TableInfo.Column("isUploadServer", "INTEGER", true, 0, null, 1));
                map15.put("upload_server_unit_time", new TableInfo.Column("upload_server_unit_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo29 = new TableInfo("blood_oxygen", map15, new HashSet(0), new HashSet(0));
                TableInfo tableInfo30 = TableInfo.read(supportSQLiteDatabase, "blood_oxygen");
                if (!tableInfo29.equals(tableInfo30)) {
                    return new RoomOpenHelper.ValidationResult(false, "blood_oxygen(com.qcwireless.smart.ui.base.repository.entity.BloodOxygenEntity).\n Expected:\n" + tableInfo29 + "\n Found:\n" + tableInfo30);
                }
                HashMap map16 = new HashMap(3);
                map16.put("type_id", new TableInfo.Column("type_id", "INTEGER", true, 1, null, 1));
                map16.put("feedback_id", new TableInfo.Column("feedback_id", "INTEGER", true, 2, null, 1));
                map16.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, 1));
                TableInfo tableInfo31 = new TableInfo("feedback", map16, new HashSet(0), new HashSet(0));
                TableInfo tableInfo32 = TableInfo.read(supportSQLiteDatabase, "feedback");
                if (!tableInfo31.equals(tableInfo32)) {
                    return new RoomOpenHelper.ValidationResult(false, "feedback(com.qcwireless.smart.ui.base.repository.entity.FeedbackEntity).\n Expected:\n" + tableInfo31 + "\n Found:\n" + tableInfo32);
                }
                HashMap map17 = new HashMap(7);
                map17.put("address", new TableInfo.Column("address", "TEXT", true, 3, null, 1));
                map17.put("hd_version", new TableInfo.Column("hd_version", "TEXT", true, 1, null, 1));
                map17.put("type", new TableInfo.Column("type", "INTEGER", true, 2, null, 1));
                map17.put("x", new TableInfo.Column("x", "INTEGER", true, 0, null, 1));
                map17.put("y", new TableInfo.Column("y", "INTEGER", true, 0, null, 1));
                map17.put("image_url", new TableInfo.Column("image_url", "TEXT", true, 0, null, 1));
                map17.put("local_url", new TableInfo.Column("local_url", "TEXT", true, 0, null, 1));
                TableInfo tableInfo33 = new TableInfo("custom_face", map17, new HashSet(0), new HashSet(0));
                TableInfo tableInfo34 = TableInfo.read(supportSQLiteDatabase, "custom_face");
                if (!tableInfo33.equals(tableInfo34)) {
                    return new RoomOpenHelper.ValidationResult(false, "custom_face(com.qcwireless.smart.ui.base.repository.entity.CustomFaceEntity).\n Expected:\n" + tableInfo33 + "\n Found:\n" + tableInfo34);
                }
                HashMap map18 = new HashMap(8);
                map18.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map18.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map18.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 0, null, 1));
                map18.put("temperature", new TableInfo.Column("temperature", "REAL", true, 0, null, 1));
                map18.put("min", new TableInfo.Column("min", "INTEGER", true, 3, null, 1));
                map18.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map18.put("manual_flag", new TableInfo.Column("manual_flag", "INTEGER", true, 0, null, 1));
                map18.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo35 = new TableInfo("temperature_entity", map18, new HashSet(0), new HashSet(0));
                TableInfo tableInfo36 = TableInfo.read(supportSQLiteDatabase, "temperature_entity");
                if (!tableInfo35.equals(tableInfo36)) {
                    return new RoomOpenHelper.ValidationResult(false, "temperature_entity(com.qcwireless.smart.ui.base.repository.entity.BodyTemperatureEntity).\n Expected:\n" + tableInfo35 + "\n Found:\n" + tableInfo36);
                }
                HashMap map19 = new HashMap(10);
                map19.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map19.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map19.put("detail", new TableInfo.Column("detail", "TEXT", true, 0, null, 1));
                map19.put("st", new TableInfo.Column("st", "INTEGER", true, 0, null, 1));
                map19.put("et", new TableInfo.Column("et", "INTEGER", true, 0, null, 1));
                map19.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map19.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                map19.put("lunch_list", new TableInfo.Column("lunch_list", "TEXT", true, 0, null, 1));
                map19.put("isUploadServer", new TableInfo.Column("isUploadServer", "INTEGER", true, 0, null, 1));
                map19.put("upload_server_unit_time", new TableInfo.Column("upload_server_unit_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo37 = new TableInfo("sleep_new_protocol", map19, new HashSet(0), new HashSet(0));
                TableInfo tableInfo38 = TableInfo.read(supportSQLiteDatabase, "sleep_new_protocol");
                if (!tableInfo37.equals(tableInfo38)) {
                    return new RoomOpenHelper.ValidationResult(false, "sleep_new_protocol(com.qcwireless.smart.ui.base.repository.entity.SleepNewProtocol).\n Expected:\n" + tableInfo37 + "\n Found:\n" + tableInfo38);
                }
                HashMap map20 = new HashMap(5);
                map20.put("mac", new TableInfo.Column("mac", "TEXT", true, 1, null, 1));
                map20.put("phone_number", new TableInfo.Column("phone_number", "TEXT", true, 2, null, 1));
                map20.put("contact_name", new TableInfo.Column("contact_name", "TEXT", true, 3, null, 1));
                map20.put("status", new TableInfo.Column("status", "INTEGER", true, 0, null, 1));
                map20.put("first_name", new TableInfo.Column("first_name", "TEXT", true, 0, null, 1));
                TableInfo tableInfo39 = new TableInfo("contact_entity", map20, new HashSet(0), new HashSet(0));
                TableInfo tableInfo40 = TableInfo.read(supportSQLiteDatabase, "contact_entity");
                if (!tableInfo39.equals(tableInfo40)) {
                    return new RoomOpenHelper.ValidationResult(false, "contact_entity(com.qcwireless.smart.ui.base.repository.entity.ContactsEntity).\n Expected:\n" + tableInfo39 + "\n Found:\n" + tableInfo40);
                }
                HashMap map21 = new HashMap(5);
                map21.put("mac", new TableInfo.Column("mac", "TEXT", true, 1, null, 1));
                map21.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map21.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, 1));
                map21.put("isUploadServer", new TableInfo.Column("isUploadServer", "INTEGER", true, 0, null, 1));
                map21.put("upload_server_unit_time", new TableInfo.Column("upload_server_unit_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo41 = new TableInfo("manual_heart_entity", map21, new HashSet(0), new HashSet(0));
                TableInfo tableInfo42 = TableInfo.read(supportSQLiteDatabase, "manual_heart_entity");
                if (!tableInfo41.equals(tableInfo42)) {
                    return new RoomOpenHelper.ValidationResult(false, "manual_heart_entity(com.qcwireless.smart.ui.base.repository.entity.ManualHeartEntity).\n Expected:\n" + tableInfo41 + "\n Found:\n" + tableInfo42);
                }
                HashMap map22 = new HashMap(8);
                map22.put("uid", new TableInfo.Column("uid", "INTEGER", true, 1, null, 1));
                map22.put("name", new TableInfo.Column("name", "TEXT", true, 2, null, 1));
                map22.put("hardware_version", new TableInfo.Column("hardware_version", "TEXT", true, 3, null, 1));
                map22.put("pre_image_url", new TableInfo.Column("pre_image_url", "TEXT", true, 0, null, 1));
                map22.put("bin_url", new TableInfo.Column("bin_url", "TEXT", true, 0, null, 1));
                map22.put("pay_status", new TableInfo.Column("pay_status", "INTEGER", true, 0, null, 1));
                map22.put("order_number", new TableInfo.Column("order_number", "TEXT", true, 0, null, 1));
                map22.put("google_order_id", new TableInfo.Column("google_order_id", "TEXT", true, 0, null, 1));
                TableInfo tableInfo43 = new TableInfo("pay_watch_face", map22, new HashSet(0), new HashSet(0));
                TableInfo tableInfo44 = TableInfo.read(supportSQLiteDatabase, "pay_watch_face");
                if (!tableInfo43.equals(tableInfo44)) {
                    return new RoomOpenHelper.ValidationResult(false, "pay_watch_face(com.qcwireless.smart.ui.base.repository.entity.PayWatchFace).\n Expected:\n" + tableInfo43 + "\n Found:\n" + tableInfo44);
                }
                HashMap map23 = new HashMap(9);
                map23.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                map23.put("hardware_version", new TableInfo.Column("hardware_version", "TEXT", true, 1, null, 1));
                map23.put("pre_image_url", new TableInfo.Column("pre_image_url", "TEXT", true, 0, null, 1));
                map23.put("bin_url", new TableInfo.Column("bin_url", "TEXT", true, 0, null, 1));
                map23.put("price", new TableInfo.Column("price", "REAL", true, 0, null, 1));
                map23.put("local_image_url", new TableInfo.Column("local_image_url", "TEXT", true, 0, null, 1));
                map23.put("local_bin_url", new TableInfo.Column("local_bin_url", "TEXT", true, 0, null, 1));
                map23.put("type_id", new TableInfo.Column("type_id", "INTEGER", true, 2, null, 1));
                map23.put("position", new TableInfo.Column("position", "INTEGER", true, 3, null, 1));
                TableInfo tableInfo45 = new TableInfo("watch_face_index", map23, new HashSet(0), new HashSet(0));
                TableInfo tableInfo46 = TableInfo.read(supportSQLiteDatabase, "watch_face_index");
                if (!tableInfo45.equals(tableInfo46)) {
                    return new RoomOpenHelper.ValidationResult(false, "watch_face_index(com.qcwireless.smart.ui.base.repository.entity.WatchFaceIndexEntity).\n Expected:\n" + tableInfo45 + "\n Found:\n" + tableInfo46);
                }
                HashMap map24 = new HashMap(9);
                map24.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 0, null, 1));
                map24.put("music_name", new TableInfo.Column("music_name", "TEXT", true, 1, null, 1));
                map24.put("singer", new TableInfo.Column("singer", "TEXT", true, 0, null, 1));
                map24.put("size", new TableInfo.Column("size", "INTEGER", true, 0, null, 1));
                map24.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
                map24.put("path", new TableInfo.Column("path", "TEXT", true, 0, null, 1));
                map24.put("album_id", new TableInfo.Column("album_id", "INTEGER", true, 0, null, 1));
                map24.put("song_menu_name", new TableInfo.Column("song_menu_name", "TEXT", true, 0, null, 1));
                map24.put("song_menu_id", new TableInfo.Column("song_menu_id", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo47 = new TableInfo("music_to_device", map24, new HashSet(0), new HashSet(0));
                TableInfo tableInfo48 = TableInfo.read(supportSQLiteDatabase, "music_to_device");
                if (!tableInfo47.equals(tableInfo48)) {
                    return new RoomOpenHelper.ValidationResult(false, "music_to_device(com.qcwireless.smart.ui.base.repository.entity.MusicToDeviceEntity).\n Expected:\n" + tableInfo47 + "\n Found:\n" + tableInfo48);
                }
                HashMap map25 = new HashMap(3);
                map25.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 0, null, 1));
                map25.put("menu_id", new TableInfo.Column("menu_id", "INTEGER", true, 1, null, 1));
                map25.put("menu_name", new TableInfo.Column("menu_name", "TEXT", true, 0, null, 1));
                TableInfo tableInfo49 = new TableInfo("song_menu", map25, new HashSet(0), new HashSet(0));
                TableInfo tableInfo50 = TableInfo.read(supportSQLiteDatabase, "song_menu");
                if (!tableInfo49.equals(tableInfo50)) {
                    return new RoomOpenHelper.ValidationResult(false, "song_menu(com.qcwireless.smart.ui.base.repository.entity.SongMenuEntity).\n Expected:\n" + tableInfo49 + "\n Found:\n" + tableInfo50);
                }
                HashMap map26 = new HashMap(3);
                map26.put("book_name", new TableInfo.Column("book_name", "TEXT", true, 1, null, 1));
                map26.put("first_name", new TableInfo.Column("first_name", "TEXT", true, 0, null, 1));
                map26.put("file_path", new TableInfo.Column("file_path", "TEXT", true, 0, null, 1));
                TableInfo tableInfo51 = new TableInfo("ebook_entity", map26, new HashSet(0), new HashSet(0));
                TableInfo tableInfo52 = TableInfo.read(supportSQLiteDatabase, "ebook_entity");
                if (!tableInfo51.equals(tableInfo52)) {
                    return new RoomOpenHelper.ValidationResult(false, "ebook_entity(com.qcwireless.smart.ui.base.repository.entity.EbookEntity).\n Expected:\n" + tableInfo51 + "\n Found:\n" + tableInfo52);
                }
                HashMap map27 = new HashMap(7);
                map27.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map27.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map27.put("min_array", new TableInfo.Column("min_array", "TEXT", true, 0, null, 1));
                map27.put("max_array", new TableInfo.Column("max_array", "TEXT", true, 0, null, 1));
                map27.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 0, null, 1));
                map27.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map27.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo53 = new TableInfo("blood_sugar", map27, new HashSet(0), new HashSet(0));
                TableInfo tableInfo54 = TableInfo.read(supportSQLiteDatabase, "blood_sugar");
                if (!tableInfo53.equals(tableInfo54)) {
                    return new RoomOpenHelper.ValidationResult(false, "blood_sugar(com.qcwireless.smart.ui.base.repository.entity.BloodSugarEntity).\n Expected:\n" + tableInfo53 + "\n Found:\n" + tableInfo54);
                }
                HashMap map28 = new HashMap(9);
                map28.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map28.put("goal_steps", new TableInfo.Column("goal_steps", "INTEGER", true, 0, null, 1));
                map28.put("goal_calorie", new TableInfo.Column("goal_calorie", "REAL", true, 0, null, 1));
                map28.put("goal_distance", new TableInfo.Column("goal_distance", "REAL", true, 0, null, 1));
                map28.put("goal_sport_time", new TableInfo.Column("goal_sport_time", "REAL", true, 0, null, 1));
                map28.put("goal_sleep_time", new TableInfo.Column("goal_sleep_time", "REAL", true, 0, null, 1));
                map28.put("sleep_start", new TableInfo.Column("sleep_start", "INTEGER", true, 0, null, 1));
                map28.put("sleep_end", new TableInfo.Column("sleep_end", "INTEGER", true, 0, null, 1));
                map28.put("sleepDuration", new TableInfo.Column("sleepDuration", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo55 = new TableInfo("target_entity", map28, new HashSet(0), new HashSet(0));
                TableInfo tableInfo56 = TableInfo.read(supportSQLiteDatabase, "target_entity");
                if (!tableInfo55.equals(tableInfo56)) {
                    return new RoomOpenHelper.ValidationResult(false, "target_entity(com.qcwireless.smart.ui.base.repository.entity.TargetEntity).\n Expected:\n" + tableInfo55 + "\n Found:\n" + tableInfo56);
                }
                HashMap map29 = new HashMap(8);
                map29.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map29.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map29.put("interval", new TableInfo.Column("interval", "INTEGER", true, 0, null, 1));
                map29.put("index_str", new TableInfo.Column("index_str", "TEXT", true, 0, null, 1));
                map29.put("value", new TableInfo.Column("value", "TEXT", true, 0, null, 1));
                map29.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 0, null, 1));
                map29.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map29.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo57 = new TableInfo("pressure_detail", map29, new HashSet(0), new HashSet(0));
                TableInfo tableInfo58 = TableInfo.read(supportSQLiteDatabase, "pressure_detail");
                if (!tableInfo57.equals(tableInfo58)) {
                    return new RoomOpenHelper.ValidationResult(false, "pressure_detail(com.qcwireless.smart.ui.base.repository.entity.PressureDetail).\n Expected:\n" + tableInfo57 + "\n Found:\n" + tableInfo58);
                }
                HashMap map30 = new HashMap(6);
                map30.put("mac", new TableInfo.Column("mac", "TEXT", true, 1, null, 1));
                map30.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 0, null, 1));
                map30.put("blood_oxygen", new TableInfo.Column("blood_oxygen", "INTEGER", true, 0, null, 1));
                map30.put(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, new TableInfo.Column(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "INTEGER", true, 2, null, 1));
                map30.put("isUploadServer", new TableInfo.Column("isUploadServer", "INTEGER", true, 0, null, 1));
                map30.put("upload_server_unit_time", new TableInfo.Column("upload_server_unit_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo59 = new TableInfo("blood_oxygen_manual", map30, new HashSet(0), new HashSet(0));
                TableInfo tableInfo60 = TableInfo.read(supportSQLiteDatabase, "blood_oxygen_manual");
                if (!tableInfo59.equals(tableInfo60)) {
                    return new RoomOpenHelper.ValidationResult(false, "blood_oxygen_manual(com.qcwireless.smart.ui.base.repository.entity.BloodOxygenManualEntity).\n Expected:\n" + tableInfo59 + "\n Found:\n" + tableInfo60);
                }
                HashMap map31 = new HashMap(4);
                map31.put("mac", new TableInfo.Column("mac", "TEXT", true, 1, null, 1));
                map31.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 0, null, 1));
                map31.put("pressure", new TableInfo.Column("pressure", "INTEGER", true, 0, null, 1));
                map31.put(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, new TableInfo.Column(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "INTEGER", true, 2, null, 1));
                TableInfo tableInfo61 = new TableInfo("pressure_manual", map31, new HashSet(0), new HashSet(0));
                TableInfo tableInfo62 = TableInfo.read(supportSQLiteDatabase, "pressure_manual");
                if (!tableInfo61.equals(tableInfo62)) {
                    return new RoomOpenHelper.ValidationResult(false, "pressure_manual(com.qcwireless.smart.ui.base.repository.entity.PressureManualEntity).\n Expected:\n" + tableInfo61 + "\n Found:\n" + tableInfo62);
                }
                HashMap map32 = new HashMap(6);
                map32.put("mac", new TableInfo.Column("mac", "TEXT", true, 1, null, 1));
                map32.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 0, null, 1));
                map32.put(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, new TableInfo.Column(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "INTEGER", true, 2, null, 1));
                map32.put("heart", new TableInfo.Column("heart", "INTEGER", true, 0, null, 1));
                map32.put("isUploadServer", new TableInfo.Column("isUploadServer", "INTEGER", true, 0, null, 1));
                map32.put("upload_server_unit_time", new TableInfo.Column("upload_server_unit_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo63 = new TableInfo("app_heart", map32, new HashSet(0), new HashSet(0));
                TableInfo tableInfo64 = TableInfo.read(supportSQLiteDatabase, "app_heart");
                if (!tableInfo63.equals(tableInfo64)) {
                    return new RoomOpenHelper.ValidationResult(false, "app_heart(com.qcwireless.smart.ui.base.repository.entity.AppHeartEntity).\n Expected:\n" + tableInfo63 + "\n Found:\n" + tableInfo64);
                }
                HashMap map33 = new HashMap(4);
                map33.put("mac", new TableInfo.Column("mac", "TEXT", true, 1, null, 1));
                map33.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 0, null, 1));
                map33.put(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, new TableInfo.Column(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "INTEGER", true, 2, null, 1));
                map33.put("sugar", new TableInfo.Column("sugar", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo65 = new TableInfo("app_sugar", map33, new HashSet(0), new HashSet(0));
                TableInfo tableInfo66 = TableInfo.read(supportSQLiteDatabase, "app_sugar");
                if (!tableInfo65.equals(tableInfo66)) {
                    return new RoomOpenHelper.ValidationResult(false, "app_sugar(com.qcwireless.smart.ui.base.repository.entity.AppBloodSugarEntity).\n Expected:\n" + tableInfo65 + "\n Found:\n" + tableInfo66);
                }
                HashMap map34 = new HashMap(6);
                map34.put("mac", new TableInfo.Column("mac", "TEXT", true, 1, null, 1));
                map34.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map34.put(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, new TableInfo.Column(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "INTEGER", true, 0, null, 1));
                map34.put("min_sugar", new TableInfo.Column("min_sugar", "INTEGER", true, 0, null, 1));
                map34.put("max_sugar", new TableInfo.Column("max_sugar", "INTEGER", true, 0, null, 1));
                map34.put("hour", new TableInfo.Column("hour", "INTEGER", true, 3, null, 1));
                TableInfo tableInfo67 = new TableInfo("app_continuous_sugar", map34, new HashSet(0), new HashSet(0));
                TableInfo tableInfo68 = TableInfo.read(supportSQLiteDatabase, "app_continuous_sugar");
                if (!tableInfo67.equals(tableInfo68)) {
                    return new RoomOpenHelper.ValidationResult(false, "app_continuous_sugar(com.qcwireless.smart.ui.base.repository.entity.AppBloodSugarContinuousEntity).\n Expected:\n" + tableInfo67 + "\n Found:\n" + tableInfo68);
                }
                HashMap map35 = new HashMap(5);
                map35.put("mac", new TableInfo.Column("mac", "TEXT", true, 1, null, 1));
                map35.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 0, null, 1));
                map35.put("sbp", new TableInfo.Column("sbp", "INTEGER", true, 0, null, 1));
                map35.put("dbp", new TableInfo.Column("dbp", "INTEGER", true, 0, null, 1));
                map35.put(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, new TableInfo.Column(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "INTEGER", true, 2, null, 1));
                TableInfo tableInfo69 = new TableInfo("blood_pressure_manual", map35, new HashSet(0), new HashSet(0));
                TableInfo tableInfo70 = TableInfo.read(supportSQLiteDatabase, "blood_pressure_manual");
                if (!tableInfo69.equals(tableInfo70)) {
                    return new RoomOpenHelper.ValidationResult(false, "blood_pressure_manual(com.qcwireless.smart.ui.base.repository.entity.BloodPressureManualEntity).\n Expected:\n" + tableInfo69 + "\n Found:\n" + tableInfo70);
                }
                HashMap map36 = new HashMap(8);
                map36.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map36.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map36.put("interval", new TableInfo.Column("interval", "INTEGER", true, 0, null, 1));
                map36.put("index_str", new TableInfo.Column("index_str", "TEXT", true, 0, null, 1));
                map36.put("value", new TableInfo.Column("value", "TEXT", true, 0, null, 1));
                map36.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 0, null, 1));
                map36.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map36.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo71 = new TableInfo("hrv_detail", map36, new HashSet(0), new HashSet(0));
                TableInfo tableInfo72 = TableInfo.read(supportSQLiteDatabase, "hrv_detail");
                if (!tableInfo71.equals(tableInfo72)) {
                    return new RoomOpenHelper.ValidationResult(false, "hrv_detail(com.qcwireless.smart.ui.base.repository.entity.HRVDetail).\n Expected:\n" + tableInfo71 + "\n Found:\n" + tableInfo72);
                }
                HashMap map37 = new HashMap(4);
                map37.put("mac", new TableInfo.Column("mac", "TEXT", true, 1, null, 1));
                map37.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 0, null, 1));
                map37.put("hrv", new TableInfo.Column("hrv", "INTEGER", true, 0, null, 1));
                map37.put(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, new TableInfo.Column(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "INTEGER", true, 2, null, 1));
                TableInfo tableInfo73 = new TableInfo("hrv_manual", map37, new HashSet(0), new HashSet(0));
                TableInfo tableInfo74 = TableInfo.read(supportSQLiteDatabase, "hrv_manual");
                if (!tableInfo73.equals(tableInfo74)) {
                    return new RoomOpenHelper.ValidationResult(false, "hrv_manual(com.qcwireless.smart.ui.base.repository.entity.HRVManualEntity).\n Expected:\n" + tableInfo73 + "\n Found:\n" + tableInfo74);
                }
                HashMap map38 = new HashMap(4);
                map38.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map38.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map38.put("count", new TableInfo.Column("count", "INTEGER", true, 0, null, 1));
                map38.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo75 = new TableInfo("muslim_total", map38, new HashSet(0), new HashSet(0));
                TableInfo tableInfo76 = TableInfo.read(supportSQLiteDatabase, "muslim_total");
                if (!tableInfo75.equals(tableInfo76)) {
                    return new RoomOpenHelper.ValidationResult(false, "muslim_total(com.qcwireless.smart.ui.base.repository.entity.MuslimTotal).\n Expected:\n" + tableInfo75 + "\n Found:\n" + tableInfo76);
                }
                HashMap map39 = new HashMap(8);
                map39.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map39.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map39.put("interval", new TableInfo.Column("interval", "INTEGER", true, 0, null, 1));
                map39.put("index_str", new TableInfo.Column("index_str", "TEXT", true, 0, null, 1));
                map39.put("counts", new TableInfo.Column("counts", "TEXT", true, 0, null, 1));
                map39.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 0, null, 1));
                map39.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map39.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo77 = new TableInfo("muslim_detail", map39, new HashSet(0), new HashSet(0));
                TableInfo tableInfo78 = TableInfo.read(supportSQLiteDatabase, "muslim_detail");
                if (!tableInfo77.equals(tableInfo78)) {
                    return new RoomOpenHelper.ValidationResult(false, "muslim_detail(com.qcwireless.smart.ui.base.repository.entity.MuslimDetail).\n Expected:\n" + tableInfo77 + "\n Found:\n" + tableInfo78);
                }
                HashMap map40 = new HashMap(4);
                map40.put("mac", new TableInfo.Column("mac", "TEXT", true, 1, null, 1));
                map40.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 0, null, 1));
                map40.put(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, new TableInfo.Column(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "INTEGER", true, 2, null, 1));
                map40.put("temperature", new TableInfo.Column("temperature", "REAL", true, 0, null, 1));
                TableInfo tableInfo79 = new TableInfo("app_temperature", map40, new HashSet(0), new HashSet(0));
                TableInfo tableInfo80 = TableInfo.read(supportSQLiteDatabase, "app_temperature");
                if (!tableInfo79.equals(tableInfo80)) {
                    return new RoomOpenHelper.ValidationResult(false, "app_temperature(com.qcwireless.smart.ui.base.repository.entity.AppTemperatureEntity).\n Expected:\n" + tableInfo79 + "\n Found:\n" + tableInfo80);
                }
                HashMap map41 = new HashMap(10);
                map41.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map41.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map41.put("detail", new TableInfo.Column("detail", "TEXT", true, 0, null, 1));
                map41.put("lunch_st", new TableInfo.Column("lunch_st", "INTEGER", true, 0, null, 1));
                map41.put("lunch_et", new TableInfo.Column("lunch_et", "INTEGER", true, 0, null, 1));
                map41.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map41.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                map41.put("isUploadServer", new TableInfo.Column("isUploadServer", "INTEGER", true, 0, null, 1));
                map41.put("upload_server_unit_time", new TableInfo.Column("upload_server_unit_time", "INTEGER", true, 0, null, 1));
                map41.put("lunch_list", new TableInfo.Column("lunch_list", "TEXT", true, 0, null, 1));
                TableInfo tableInfo81 = new TableInfo("sleep_lunch_protocol", map41, new HashSet(0), new HashSet(0));
                TableInfo tableInfo82 = TableInfo.read(supportSQLiteDatabase, "sleep_lunch_protocol");
                if (!tableInfo81.equals(tableInfo82)) {
                    return new RoomOpenHelper.ValidationResult(false, "sleep_lunch_protocol(com.qcwireless.smart.ui.base.repository.entity.SleepLunchProtocol).\n Expected:\n" + tableInfo81 + "\n Found:\n" + tableInfo82);
                }
                HashMap map42 = new HashMap(8);
                map42.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map42.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 2, null, 1));
                map42.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
                map42.put("data_list", new TableInfo.Column("data_list", "TEXT", true, 0, null, 1));
                map42.put("avg_heart", new TableInfo.Column("avg_heart", "INTEGER", true, 0, null, 1));
                map42.put("unix_time", new TableInfo.Column("unix_time", "INTEGER", true, 0, null, 1));
                map42.put("sync", new TableInfo.Column("sync", "INTEGER", true, 0, null, 1));
                map42.put("last_sync_time", new TableInfo.Column("last_sync_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo83 = new TableInfo("qc_ecg_entity", map42, new HashSet(0), new HashSet(0));
                TableInfo tableInfo84 = TableInfo.read(supportSQLiteDatabase, "qc_ecg_entity");
                if (!tableInfo83.equals(tableInfo84)) {
                    return new RoomOpenHelper.ValidationResult(false, "qc_ecg_entity(com.qcwireless.smart.ui.base.repository.entity.QcEcgEntity).\n Expected:\n" + tableInfo83 + "\n Found:\n" + tableInfo84);
                }
                HashMap map43 = new HashMap(6);
                map43.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 1, null, 1));
                map43.put("arabic_name", new TableInfo.Column("arabic_name", "TEXT", true, 0, null, 1));
                map43.put("chinese_name", new TableInfo.Column("chinese_name", "TEXT", true, 0, null, 1));
                map43.put("english_name", new TableInfo.Column("english_name", "TEXT", true, 0, null, 1));
                map43.put("collection", new TableInfo.Column("collection", "INTEGER", true, 0, null, 1));
                map43.put("index_str", new TableInfo.Column("index_str", "TEXT", true, 0, null, 1));
                TableInfo tableInfo85 = new TableInfo("anla_name_entity", map43, new HashSet(0), new HashSet(0));
                TableInfo tableInfo86 = TableInfo.read(supportSQLiteDatabase, "anla_name_entity");
                if (!tableInfo85.equals(tableInfo86)) {
                    return new RoomOpenHelper.ValidationResult(false, "anla_name_entity(com.qcwireless.smart.ui.base.repository.entity.AnlaNameEntity).\n Expected:\n" + tableInfo85 + "\n Found:\n" + tableInfo86);
                }
                HashMap map44 = new HashMap(8);
                map44.put("worship_uuid", new TableInfo.Column("worship_uuid", "TEXT", true, 1, null, 1));
                map44.put("date_str", new TableInfo.Column("date_str", "TEXT", true, 0, null, 1));
                map44.put("worship_time", new TableInfo.Column("worship_time", "INTEGER", true, 0, null, 1));
                map44.put("worship_time_str", new TableInfo.Column("worship_time_str", "TEXT", true, 0, null, 1));
                map44.put("is_selected", new TableInfo.Column("is_selected", "INTEGER", true, 0, null, 1));
                map44.put("is_reminded", new TableInfo.Column("is_reminded", "INTEGER", true, 0, null, 1));
                map44.put("offset_time", new TableInfo.Column("offset_time", "INTEGER", true, 0, null, 1));
                map44.put("advance_time", new TableInfo.Column("advance_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo87 = new TableInfo("worship_time_entity", map44, new HashSet(0), new HashSet(0));
                TableInfo tableInfo88 = TableInfo.read(supportSQLiteDatabase, "worship_time_entity");
                if (!tableInfo87.equals(tableInfo88)) {
                    return new RoomOpenHelper.ValidationResult(false, "worship_time_entity(com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity).\n Expected:\n" + tableInfo87 + "\n Found:\n" + tableInfo88);
                }
                HashMap map45 = new HashMap(8);
                map45.put("content_uuid", new TableInfo.Column("content_uuid", "TEXT", true, 1, null, 1));
                map45.put("title_json", new TableInfo.Column("title_json", "TEXT", true, 0, null, 1));
                map45.put("content_type", new TableInfo.Column("content_type", "INTEGER", true, 0, null, 1));
                map45.put("list_json_chinese", new TableInfo.Column("list_json_chinese", "TEXT", true, 0, null, 1));
                map45.put("list_json_english", new TableInfo.Column("list_json_english", "TEXT", true, 0, null, 1));
                map45.put("list_json_ar", new TableInfo.Column("list_json_ar", "TEXT", true, 0, null, 1));
                map45.put("is_collection", new TableInfo.Column("is_collection", "INTEGER", true, 0, null, 1));
                map45.put("collection_time", new TableInfo.Column("collection_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo89 = new TableInfo("quran_entity", map45, new HashSet(0), new HashSet(0));
                TableInfo tableInfo90 = TableInfo.read(supportSQLiteDatabase, "quran_entity");
                if (!tableInfo89.equals(tableInfo90)) {
                    return new RoomOpenHelper.ValidationResult(false, "quran_entity(com.qcwireless.smart.ui.base.repository.entity.QuranEntity).\n Expected:\n" + tableInfo89 + "\n Found:\n" + tableInfo90);
                }
                HashMap map46 = new HashMap(7);
                map46.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 1, null, 1));
                map46.put("device_name", new TableInfo.Column("device_name", "TEXT", true, 0, null, 1));
                map46.put("fm_version", new TableInfo.Column("fm_version", "TEXT", true, 0, null, 1));
                map46.put("img_local_url", new TableInfo.Column("img_local_url", "TEXT", true, 0, null, 1));
                map46.put("img_url", new TableInfo.Column("img_url", "TEXT", true, 0, null, 1));
                map46.put("device_type", new TableInfo.Column("device_type", "INTEGER", true, 0, null, 1));
                map46.put("update_time", new TableInfo.Column("update_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo91 = new TableInfo("device_entity", map46, new HashSet(0), new HashSet(0));
                TableInfo tableInfo92 = TableInfo.read(supportSQLiteDatabase, "device_entity");
                if (!tableInfo91.equals(tableInfo92)) {
                    return new RoomOpenHelper.ValidationResult(false, "device_entity(com.qcwireless.smart.ui.base.repository.entity.QcDeviceEntity).\n Expected:\n" + tableInfo91 + "\n Found:\n" + tableInfo92);
                }
                HashMap map47 = new HashMap(6);
                map47.put("uuid", new TableInfo.Column("uuid", "TEXT", true, 1, null, 1));
                map47.put("device_address", new TableInfo.Column("device_address", "TEXT", true, 0, null, 1));
                map47.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
                map47.put("start_time", new TableInfo.Column("start_time", "INTEGER", true, 0, null, 1));
                map47.put("end_time", new TableInfo.Column("end_time", "INTEGER", true, 0, null, 1));
                map47.put("praise_count", new TableInfo.Column("praise_count", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo93 = new TableInfo("customer_praise_entity", map47, new HashSet(0), new HashSet(0));
                TableInfo tableInfo94 = TableInfo.read(supportSQLiteDatabase, "customer_praise_entity");
                if (tableInfo93.equals(tableInfo94)) {
                    return new RoomOpenHelper.ValidationResult(true, null);
                }
                return new RoomOpenHelper.ValidationResult(false, "customer_praise_entity(com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity).\n Expected:\n" + tableInfo93 + "\n Found:\n" + tableInfo94);
            }
        }, "bf0a37d4c17f2061f523c26f437471b2", "cf8cb2e01397267b15bde659811d0025")).build());
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcCustomerPraiseDao customerPraiseDao() {
        QcCustomerPraiseDao qcCustomerPraiseDao;
        if (this._qcCustomerPraiseDao != null) {
            return this._qcCustomerPraiseDao;
        }
        synchronized (this) {
            try {
                if (this._qcCustomerPraiseDao == null) {
                    this._qcCustomerPraiseDao = new QcCustomerPraiseDao_Impl(this);
                }
                qcCustomerPraiseDao = this._qcCustomerPraiseDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcCustomerPraiseDao;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(@NonNull Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(QcUserDao.class, QcUserDao_Impl.getRequiredConverters());
        map.put(QcDeviceSettingDao.class, QcDeviceSettingDao_Impl.getRequiredConverters());
        map.put(QcStepDetailDao.class, QcStepDetailDao_Impl.getRequiredConverters());
        map.put(QcSleepDetailDao.class, QcSleepDetailDao_Impl.getRequiredConverters());
        map.put(QcStepTotalDao.class, QcStepTotalDao_Impl.getRequiredConverters());
        map.put(QcMuslimTotalDao.class, QcMuslimTotalDao_Impl.getRequiredConverters());
        map.put(QcMuslimDetailDao.class, QcMuslimDetailDao_Impl.getRequiredConverters());
        map.put(QcSleepTotalDao.class, QcSleepTotalDao_Impl.getRequiredConverters());
        map.put(QcHeartRateDetailDao.class, QcHeartRateDetailDao_Impl.getRequiredConverters());
        map.put(QcSportPlusDetailDao.class, QcSportPlusDetailDao_Impl.getRequiredConverters());
        map.put(QcWatchFaceDao.class, QcWatchFaceDao_Impl.getRequiredConverters());
        map.put(QcMenstruationDao.class, QcMenstruationDao_Impl.getRequiredConverters());
        map.put(QcMessagePushDao.class, QcMessagePushDao_Impl.getRequiredConverters());
        map.put(QcSyncDao.class, QcSyncDao_Impl.getRequiredConverters());
        map.put(QcGpsDetailDao.class, QcGpsDetailDao_Impl.getRequiredConverters());
        map.put(QcBloodPressureDao.class, QcBloodPressureDao_Impl.getRequiredConverters());
        map.put(QcBloodOxygenDao.class, QcBloodOxygenDao_Impl.getRequiredConverters());
        map.put(QcEcgDao.class, QcEcgDao_Impl.getRequiredConverters());
        map.put(QcFeedbackDao.class, QcFeedbackDao_Impl.getRequiredConverters());
        map.put(QcCustomFaceDao.class, QcCustomFaceDao_Impl.getRequiredConverters());
        map.put(QcTemperatureDao.class, QcTemperatureDao_Impl.getRequiredConverters());
        map.put(QcAppManualTemperatureDao.class, QcAppManualTemperatureDao_Impl.getRequiredConverters());
        map.put(QcSleepNewProtocolDao.class, QcSleepNewProtocolDao_Impl.getRequiredConverters());
        map.put(QcSleepLunchProtocolDao.class, QcSleepLunchProtocolDao_Impl.getRequiredConverters());
        map.put(QcContactsDao.class, QcContactsDao_Impl.getRequiredConverters());
        map.put(QcManualHeartDao.class, QcManualHeartDao_Impl.getRequiredConverters());
        map.put(QcWatchFaceIndexDao.class, QcWatchFaceIndexDao_Impl.getRequiredConverters());
        map.put(QcMusicManagerDao.class, QcMusicManagerDao_Impl.getRequiredConverters());
        map.put(QcMusicMenuDao.class, QcMusicMenuDao_Impl.getRequiredConverters());
        map.put(QcEbookDao.class, QcEbookDao_Impl.getRequiredConverters());
        map.put(QcBloodSugarDao.class, QcBloodSugarDao_Impl.getRequiredConverters());
        map.put(QcTargetDao.class, QcTargetDao_Impl.getRequiredConverters());
        map.put(QcPressureDetailDao.class, QcPressureDetailDao_Impl.getRequiredConverters());
        map.put(QcHrvDetailDao.class, QcHrvDetailDao_Impl.getRequiredConverters());
        map.put(ManualBloodPressureDao.class, ManualBloodPressureDao_Impl.getRequiredConverters());
        map.put(ManualBloodOxygenDao.class, ManualBloodOxygenDao_Impl.getRequiredConverters());
        map.put(ManualPressureDao.class, ManualPressureDao_Impl.getRequiredConverters());
        map.put(ManualHrvDao.class, ManualHrvDao_Impl.getRequiredConverters());
        map.put(QcAppManualHeartDao.class, QcAppManualHeartDao_Impl.getRequiredConverters());
        map.put(QcAppManualSugarDao.class, QcAppManualSugarDao_Impl.getRequiredConverters());
        map.put(QcAppManualSugarContinuousDao.class, QcAppManualSugarContinuousDao_Impl.getRequiredConverters());
        map.put(AnlaNameDao.class, AnlaNameDao_Impl.getRequiredConverters());
        map.put(WorshipTimeDao.class, WorshipTimeDao_Impl.getRequiredConverters());
        map.put(QcQuranDao.class, QcQuranDao_Impl.getRequiredConverters());
        map.put(QcDeviceDao.class, QcDeviceDao_Impl.getRequiredConverters());
        map.put(QcCustomerPraiseDao.class, QcCustomerPraiseDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public ManualBloodOxygenDao manualBloodOxygenDao() {
        ManualBloodOxygenDao manualBloodOxygenDao;
        if (this._manualBloodOxygenDao != null) {
            return this._manualBloodOxygenDao;
        }
        synchronized (this) {
            try {
                if (this._manualBloodOxygenDao == null) {
                    this._manualBloodOxygenDao = new ManualBloodOxygenDao_Impl(this);
                }
                manualBloodOxygenDao = this._manualBloodOxygenDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return manualBloodOxygenDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public ManualBloodPressureDao manualBloodPressureDao() {
        ManualBloodPressureDao manualBloodPressureDao;
        if (this._manualBloodPressureDao != null) {
            return this._manualBloodPressureDao;
        }
        synchronized (this) {
            try {
                if (this._manualBloodPressureDao == null) {
                    this._manualBloodPressureDao = new ManualBloodPressureDao_Impl(this);
                }
                manualBloodPressureDao = this._manualBloodPressureDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return manualBloodPressureDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public ManualHrvDao manualHrvDao() {
        ManualHrvDao manualHrvDao;
        if (this._manualHrvDao != null) {
            return this._manualHrvDao;
        }
        synchronized (this) {
            try {
                if (this._manualHrvDao == null) {
                    this._manualHrvDao = new ManualHrvDao_Impl(this);
                }
                manualHrvDao = this._manualHrvDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return manualHrvDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public ManualPressureDao manualPressureDao() {
        ManualPressureDao manualPressureDao;
        if (this._manualPressureDao != null) {
            return this._manualPressureDao;
        }
        synchronized (this) {
            try {
                if (this._manualPressureDao == null) {
                    this._manualPressureDao = new ManualPressureDao_Impl(this);
                }
                manualPressureDao = this._manualPressureDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return manualPressureDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcAppManualHeartDao qcAppManualHeartDao() {
        QcAppManualHeartDao qcAppManualHeartDao;
        if (this._qcAppManualHeartDao != null) {
            return this._qcAppManualHeartDao;
        }
        synchronized (this) {
            try {
                if (this._qcAppManualHeartDao == null) {
                    this._qcAppManualHeartDao = new QcAppManualHeartDao_Impl(this);
                }
                qcAppManualHeartDao = this._qcAppManualHeartDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcAppManualHeartDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcAppManualSugarContinuousDao qcAppManualSugarContinuousDao() {
        QcAppManualSugarContinuousDao qcAppManualSugarContinuousDao;
        if (this._qcAppManualSugarContinuousDao != null) {
            return this._qcAppManualSugarContinuousDao;
        }
        synchronized (this) {
            try {
                if (this._qcAppManualSugarContinuousDao == null) {
                    this._qcAppManualSugarContinuousDao = new QcAppManualSugarContinuousDao_Impl(this);
                }
                qcAppManualSugarContinuousDao = this._qcAppManualSugarContinuousDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcAppManualSugarContinuousDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcAppManualSugarDao qcAppManualSugarDao() {
        QcAppManualSugarDao qcAppManualSugarDao;
        if (this._qcAppManualSugarDao != null) {
            return this._qcAppManualSugarDao;
        }
        synchronized (this) {
            try {
                if (this._qcAppManualSugarDao == null) {
                    this._qcAppManualSugarDao = new QcAppManualSugarDao_Impl(this);
                }
                qcAppManualSugarDao = this._qcAppManualSugarDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcAppManualSugarDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcAppManualTemperatureDao qcAppManualTemperatureDao() {
        QcAppManualTemperatureDao qcAppManualTemperatureDao;
        if (this._qcAppManualTemperatureDao != null) {
            return this._qcAppManualTemperatureDao;
        }
        synchronized (this) {
            try {
                if (this._qcAppManualTemperatureDao == null) {
                    this._qcAppManualTemperatureDao = new QcAppManualTemperatureDao_Impl(this);
                }
                qcAppManualTemperatureDao = this._qcAppManualTemperatureDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcAppManualTemperatureDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcBloodOxygenDao qcBloodOxygenDao() {
        QcBloodOxygenDao qcBloodOxygenDao;
        if (this._qcBloodOxygenDao != null) {
            return this._qcBloodOxygenDao;
        }
        synchronized (this) {
            try {
                if (this._qcBloodOxygenDao == null) {
                    this._qcBloodOxygenDao = new QcBloodOxygenDao_Impl(this);
                }
                qcBloodOxygenDao = this._qcBloodOxygenDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcBloodOxygenDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcBloodPressureDao qcBloodPressureDao() {
        QcBloodPressureDao qcBloodPressureDao;
        if (this._qcBloodPressureDao != null) {
            return this._qcBloodPressureDao;
        }
        synchronized (this) {
            try {
                if (this._qcBloodPressureDao == null) {
                    this._qcBloodPressureDao = new QcBloodPressureDao_Impl(this);
                }
                qcBloodPressureDao = this._qcBloodPressureDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcBloodPressureDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcBloodSugarDao qcBloodSugar() {
        QcBloodSugarDao qcBloodSugarDao;
        if (this._qcBloodSugarDao != null) {
            return this._qcBloodSugarDao;
        }
        synchronized (this) {
            try {
                if (this._qcBloodSugarDao == null) {
                    this._qcBloodSugarDao = new QcBloodSugarDao_Impl(this);
                }
                qcBloodSugarDao = this._qcBloodSugarDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcBloodSugarDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcContactsDao qcContactDao() {
        QcContactsDao qcContactsDao;
        if (this._qcContactsDao != null) {
            return this._qcContactsDao;
        }
        synchronized (this) {
            try {
                if (this._qcContactsDao == null) {
                    this._qcContactsDao = new QcContactsDao_Impl(this);
                }
                qcContactsDao = this._qcContactsDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcContactsDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcCustomFaceDao qcCustomFaceDao() {
        QcCustomFaceDao qcCustomFaceDao;
        if (this._qcCustomFaceDao != null) {
            return this._qcCustomFaceDao;
        }
        synchronized (this) {
            try {
                if (this._qcCustomFaceDao == null) {
                    this._qcCustomFaceDao = new QcCustomFaceDao_Impl(this);
                }
                qcCustomFaceDao = this._qcCustomFaceDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcCustomFaceDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcDeviceDao qcDeviceDao() {
        QcDeviceDao qcDeviceDao;
        if (this._qcDeviceDao != null) {
            return this._qcDeviceDao;
        }
        synchronized (this) {
            try {
                if (this._qcDeviceDao == null) {
                    this._qcDeviceDao = new QcDeviceDao_Impl(this);
                }
                qcDeviceDao = this._qcDeviceDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcDeviceDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcDeviceSettingDao qcDeviceSettingDao() {
        QcDeviceSettingDao qcDeviceSettingDao;
        if (this._qcDeviceSettingDao != null) {
            return this._qcDeviceSettingDao;
        }
        synchronized (this) {
            try {
                if (this._qcDeviceSettingDao == null) {
                    this._qcDeviceSettingDao = new QcDeviceSettingDao_Impl(this);
                }
                qcDeviceSettingDao = this._qcDeviceSettingDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcDeviceSettingDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcEbookDao qcEbookDao() {
        QcEbookDao qcEbookDao;
        if (this._qcEbookDao != null) {
            return this._qcEbookDao;
        }
        synchronized (this) {
            try {
                if (this._qcEbookDao == null) {
                    this._qcEbookDao = new QcEbookDao_Impl(this);
                }
                qcEbookDao = this._qcEbookDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcEbookDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcEcgDao qcEcgDao() {
        QcEcgDao qcEcgDao;
        if (this._qcEcgDao != null) {
            return this._qcEcgDao;
        }
        synchronized (this) {
            try {
                if (this._qcEcgDao == null) {
                    this._qcEcgDao = new QcEcgDao_Impl(this);
                }
                qcEcgDao = this._qcEcgDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcEcgDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcFeedbackDao qcFeedbackDao() {
        QcFeedbackDao qcFeedbackDao;
        if (this._qcFeedbackDao != null) {
            return this._qcFeedbackDao;
        }
        synchronized (this) {
            try {
                if (this._qcFeedbackDao == null) {
                    this._qcFeedbackDao = new QcFeedbackDao_Impl(this);
                }
                qcFeedbackDao = this._qcFeedbackDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcFeedbackDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcGpsDetailDao qcGpsDao() {
        QcGpsDetailDao qcGpsDetailDao;
        if (this._qcGpsDetailDao != null) {
            return this._qcGpsDetailDao;
        }
        synchronized (this) {
            try {
                if (this._qcGpsDetailDao == null) {
                    this._qcGpsDetailDao = new QcGpsDetailDao_Impl(this);
                }
                qcGpsDetailDao = this._qcGpsDetailDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcGpsDetailDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcHeartRateDetailDao qcHeartRateDao() {
        QcHeartRateDetailDao qcHeartRateDetailDao;
        if (this._qcHeartRateDetailDao != null) {
            return this._qcHeartRateDetailDao;
        }
        synchronized (this) {
            try {
                if (this._qcHeartRateDetailDao == null) {
                    this._qcHeartRateDetailDao = new QcHeartRateDetailDao_Impl(this);
                }
                qcHeartRateDetailDao = this._qcHeartRateDetailDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcHeartRateDetailDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcHrvDetailDao qcHrvDetailDao() {
        QcHrvDetailDao qcHrvDetailDao;
        if (this._qcHrvDetailDao != null) {
            return this._qcHrvDetailDao;
        }
        synchronized (this) {
            try {
                if (this._qcHrvDetailDao == null) {
                    this._qcHrvDetailDao = new QcHrvDetailDao_Impl(this);
                }
                qcHrvDetailDao = this._qcHrvDetailDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcHrvDetailDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcManualHeartDao qcManualHeartDao() {
        QcManualHeartDao qcManualHeartDao;
        if (this._qcManualHeartDao != null) {
            return this._qcManualHeartDao;
        }
        synchronized (this) {
            try {
                if (this._qcManualHeartDao == null) {
                    this._qcManualHeartDao = new QcManualHeartDao_Impl(this);
                }
                qcManualHeartDao = this._qcManualHeartDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcManualHeartDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcMenstruationDao qcMenstruationDao() {
        QcMenstruationDao qcMenstruationDao;
        if (this._qcMenstruationDao != null) {
            return this._qcMenstruationDao;
        }
        synchronized (this) {
            try {
                if (this._qcMenstruationDao == null) {
                    this._qcMenstruationDao = new QcMenstruationDao_Impl(this);
                }
                qcMenstruationDao = this._qcMenstruationDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcMenstruationDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcMessagePushDao qcMessagePushDao() {
        QcMessagePushDao qcMessagePushDao;
        if (this._qcMessagePushDao != null) {
            return this._qcMessagePushDao;
        }
        synchronized (this) {
            try {
                if (this._qcMessagePushDao == null) {
                    this._qcMessagePushDao = new QcMessagePushDao_Impl(this);
                }
                qcMessagePushDao = this._qcMessagePushDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcMessagePushDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcMusicManagerDao qcMusicManagerDao() {
        QcMusicManagerDao qcMusicManagerDao;
        if (this._qcMusicManagerDao != null) {
            return this._qcMusicManagerDao;
        }
        synchronized (this) {
            try {
                if (this._qcMusicManagerDao == null) {
                    this._qcMusicManagerDao = new QcMusicManagerDao_Impl(this);
                }
                qcMusicManagerDao = this._qcMusicManagerDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcMusicManagerDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcMusicMenuDao qcMusicMenuDao() {
        QcMusicMenuDao qcMusicMenuDao;
        if (this._qcMusicMenuDao != null) {
            return this._qcMusicMenuDao;
        }
        synchronized (this) {
            try {
                if (this._qcMusicMenuDao == null) {
                    this._qcMusicMenuDao = new QcMusicMenuDao_Impl(this);
                }
                qcMusicMenuDao = this._qcMusicMenuDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcMusicMenuDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcMuslimDetailDao qcMuslimDetailDao() {
        QcMuslimDetailDao qcMuslimDetailDao;
        if (this._qcMuslimDetailDao != null) {
            return this._qcMuslimDetailDao;
        }
        synchronized (this) {
            try {
                if (this._qcMuslimDetailDao == null) {
                    this._qcMuslimDetailDao = new QcMuslimDetailDao_Impl(this);
                }
                qcMuslimDetailDao = this._qcMuslimDetailDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcMuslimDetailDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcMuslimTotalDao qcMuslimTotalDao() {
        QcMuslimTotalDao qcMuslimTotalDao;
        if (this._qcMuslimTotalDao != null) {
            return this._qcMuslimTotalDao;
        }
        synchronized (this) {
            try {
                if (this._qcMuslimTotalDao == null) {
                    this._qcMuslimTotalDao = new QcMuslimTotalDao_Impl(this);
                }
                qcMuslimTotalDao = this._qcMuslimTotalDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcMuslimTotalDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcPressureDetailDao qcPressureDao() {
        QcPressureDetailDao qcPressureDetailDao;
        if (this._qcPressureDetailDao != null) {
            return this._qcPressureDetailDao;
        }
        synchronized (this) {
            try {
                if (this._qcPressureDetailDao == null) {
                    this._qcPressureDetailDao = new QcPressureDetailDao_Impl(this);
                }
                qcPressureDetailDao = this._qcPressureDetailDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcPressureDetailDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcQuranDao qcQuranDao() {
        QcQuranDao qcQuranDao;
        if (this._qcQuranDao != null) {
            return this._qcQuranDao;
        }
        synchronized (this) {
            try {
                if (this._qcQuranDao == null) {
                    this._qcQuranDao = new QcQuranDao_Impl(this);
                }
                qcQuranDao = this._qcQuranDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcQuranDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcSleepDetailDao qcSleepDetailDao() {
        QcSleepDetailDao qcSleepDetailDao;
        if (this._qcSleepDetailDao != null) {
            return this._qcSleepDetailDao;
        }
        synchronized (this) {
            try {
                if (this._qcSleepDetailDao == null) {
                    this._qcSleepDetailDao = new QcSleepDetailDao_Impl(this);
                }
                qcSleepDetailDao = this._qcSleepDetailDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcSleepDetailDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcSleepLunchProtocolDao qcSleepLunchProtocolDao() {
        QcSleepLunchProtocolDao qcSleepLunchProtocolDao;
        if (this._qcSleepLunchProtocolDao != null) {
            return this._qcSleepLunchProtocolDao;
        }
        synchronized (this) {
            try {
                if (this._qcSleepLunchProtocolDao == null) {
                    this._qcSleepLunchProtocolDao = new QcSleepLunchProtocolDao_Impl(this);
                }
                qcSleepLunchProtocolDao = this._qcSleepLunchProtocolDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcSleepLunchProtocolDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcSleepNewProtocolDao qcSleepNewProtocolDao() {
        QcSleepNewProtocolDao qcSleepNewProtocolDao;
        if (this._qcSleepNewProtocolDao != null) {
            return this._qcSleepNewProtocolDao;
        }
        synchronized (this) {
            try {
                if (this._qcSleepNewProtocolDao == null) {
                    this._qcSleepNewProtocolDao = new QcSleepNewProtocolDao_Impl(this);
                }
                qcSleepNewProtocolDao = this._qcSleepNewProtocolDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcSleepNewProtocolDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcSleepTotalDao qcSleepTotalDao() {
        QcSleepTotalDao qcSleepTotalDao;
        if (this._qcSleepTotalDao != null) {
            return this._qcSleepTotalDao;
        }
        synchronized (this) {
            try {
                if (this._qcSleepTotalDao == null) {
                    this._qcSleepTotalDao = new QcSleepTotalDao_Impl(this);
                }
                qcSleepTotalDao = this._qcSleepTotalDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcSleepTotalDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcSportPlusDetailDao qcSportPlusDao() {
        QcSportPlusDetailDao qcSportPlusDetailDao;
        if (this._qcSportPlusDetailDao != null) {
            return this._qcSportPlusDetailDao;
        }
        synchronized (this) {
            try {
                if (this._qcSportPlusDetailDao == null) {
                    this._qcSportPlusDetailDao = new QcSportPlusDetailDao_Impl(this);
                }
                qcSportPlusDetailDao = this._qcSportPlusDetailDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcSportPlusDetailDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcStepDetailDao qcStepDetailDao() {
        QcStepDetailDao qcStepDetailDao;
        if (this._qcStepDetailDao != null) {
            return this._qcStepDetailDao;
        }
        synchronized (this) {
            try {
                if (this._qcStepDetailDao == null) {
                    this._qcStepDetailDao = new QcStepDetailDao_Impl(this);
                }
                qcStepDetailDao = this._qcStepDetailDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcStepDetailDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcStepTotalDao qcStepTotalDao() {
        QcStepTotalDao qcStepTotalDao;
        if (this._qcStepTotalDao != null) {
            return this._qcStepTotalDao;
        }
        synchronized (this) {
            try {
                if (this._qcStepTotalDao == null) {
                    this._qcStepTotalDao = new QcStepTotalDao_Impl(this);
                }
                qcStepTotalDao = this._qcStepTotalDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcStepTotalDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcSyncDao qcSyncDao() {
        QcSyncDao qcSyncDao;
        if (this._qcSyncDao != null) {
            return this._qcSyncDao;
        }
        synchronized (this) {
            try {
                if (this._qcSyncDao == null) {
                    this._qcSyncDao = new QcSyncDao_Impl(this);
                }
                qcSyncDao = this._qcSyncDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcSyncDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcTargetDao qcTargetDao() {
        QcTargetDao qcTargetDao;
        if (this._qcTargetDao != null) {
            return this._qcTargetDao;
        }
        synchronized (this) {
            try {
                if (this._qcTargetDao == null) {
                    this._qcTargetDao = new QcTargetDao_Impl(this);
                }
                qcTargetDao = this._qcTargetDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcTargetDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcTemperatureDao qcTemperatureDao() {
        QcTemperatureDao qcTemperatureDao;
        if (this._qcTemperatureDao != null) {
            return this._qcTemperatureDao;
        }
        synchronized (this) {
            try {
                if (this._qcTemperatureDao == null) {
                    this._qcTemperatureDao = new QcTemperatureDao_Impl(this);
                }
                qcTemperatureDao = this._qcTemperatureDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcTemperatureDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcUserDao qcUserDao() {
        QcUserDao qcUserDao;
        if (this._qcUserDao != null) {
            return this._qcUserDao;
        }
        synchronized (this) {
            try {
                if (this._qcUserDao == null) {
                    this._qcUserDao = new QcUserDao_Impl(this);
                }
                qcUserDao = this._qcUserDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcUserDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcWatchFaceDao qcWatchFaceDao() {
        QcWatchFaceDao qcWatchFaceDao;
        if (this._qcWatchFaceDao != null) {
            return this._qcWatchFaceDao;
        }
        synchronized (this) {
            try {
                if (this._qcWatchFaceDao == null) {
                    this._qcWatchFaceDao = new QcWatchFaceDao_Impl(this);
                }
                qcWatchFaceDao = this._qcWatchFaceDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcWatchFaceDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public QcWatchFaceIndexDao qcWatchFaceIndexDao() {
        QcWatchFaceIndexDao qcWatchFaceIndexDao;
        if (this._qcWatchFaceIndexDao != null) {
            return this._qcWatchFaceIndexDao;
        }
        synchronized (this) {
            try {
                if (this._qcWatchFaceIndexDao == null) {
                    this._qcWatchFaceIndexDao = new QcWatchFaceIndexDao_Impl(this);
                }
                qcWatchFaceIndexDao = this._qcWatchFaceIndexDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcWatchFaceIndexDao;
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDatabase
    public WorshipTimeDao worshipTimeDao() {
        WorshipTimeDao worshipTimeDao;
        if (this._worshipTimeDao != null) {
            return this._worshipTimeDao;
        }
        synchronized (this) {
            try {
                if (this._worshipTimeDao == null) {
                    this._worshipTimeDao = new WorshipTimeDao_Impl(this);
                }
                worshipTimeDao = this._worshipTimeDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return worshipTimeDao;
    }
}
