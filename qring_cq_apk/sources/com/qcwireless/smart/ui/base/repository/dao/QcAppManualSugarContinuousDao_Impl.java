package com.qcwireless.smart.ui.base.repository.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.baidu.location.LocationConst;
import com.qcwireless.smart.ui.base.repository.entity.AppBloodSugarContinuousEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class QcAppManualSugarContinuousDao_Impl implements QcAppManualSugarContinuousDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter b;
    public final EntityDeletionOrUpdateAdapter c;
    public final EntityDeletionOrUpdateAdapter d;

    public QcAppManualSugarContinuousDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<AppBloodSugarContinuousEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `app_continuous_sugar` (`mac`,`date_str`,`timestamp`,`min_sugar`,`max_sugar`,`hour`) VALUES (?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, AppBloodSugarContinuousEntity appBloodSugarContinuousEntity) {
                if (appBloodSugarContinuousEntity.getMac() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, appBloodSugarContinuousEntity.getMac());
                }
                if (appBloodSugarContinuousEntity.getDateStr() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, appBloodSugarContinuousEntity.getDateStr());
                }
                supportSQLiteStatement.bindLong(3, appBloodSugarContinuousEntity.getTimestamp());
                supportSQLiteStatement.bindLong(4, appBloodSugarContinuousEntity.getMinSugar());
                supportSQLiteStatement.bindLong(5, appBloodSugarContinuousEntity.getMaxSugar());
                supportSQLiteStatement.bindLong(6, appBloodSugarContinuousEntity.getHour());
            }
        };
        this.c = new EntityDeletionOrUpdateAdapter<AppBloodSugarContinuousEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `app_continuous_sugar` WHERE `mac` = ? AND `date_str` = ? AND `hour` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, AppBloodSugarContinuousEntity appBloodSugarContinuousEntity) {
                if (appBloodSugarContinuousEntity.getMac() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, appBloodSugarContinuousEntity.getMac());
                }
                if (appBloodSugarContinuousEntity.getDateStr() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, appBloodSugarContinuousEntity.getDateStr());
                }
                supportSQLiteStatement.bindLong(3, appBloodSugarContinuousEntity.getHour());
            }
        };
        this.d = new EntityDeletionOrUpdateAdapter<AppBloodSugarContinuousEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `app_continuous_sugar` SET `mac` = ?,`date_str` = ?,`timestamp` = ?,`min_sugar` = ?,`max_sugar` = ?,`hour` = ? WHERE `mac` = ? AND `date_str` = ? AND `hour` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, AppBloodSugarContinuousEntity appBloodSugarContinuousEntity) {
                if (appBloodSugarContinuousEntity.getMac() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, appBloodSugarContinuousEntity.getMac());
                }
                if (appBloodSugarContinuousEntity.getDateStr() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, appBloodSugarContinuousEntity.getDateStr());
                }
                supportSQLiteStatement.bindLong(3, appBloodSugarContinuousEntity.getTimestamp());
                supportSQLiteStatement.bindLong(4, appBloodSugarContinuousEntity.getMinSugar());
                supportSQLiteStatement.bindLong(5, appBloodSugarContinuousEntity.getMaxSugar());
                supportSQLiteStatement.bindLong(6, appBloodSugarContinuousEntity.getHour());
                if (appBloodSugarContinuousEntity.getMac() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, appBloodSugarContinuousEntity.getMac());
                }
                if (appBloodSugarContinuousEntity.getDateStr() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, appBloodSugarContinuousEntity.getDateStr());
                }
                supportSQLiteStatement.bindLong(9, appBloodSugarContinuousEntity.getHour());
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteList(List<AppBloodSugarContinuousEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insertAll(List<AppBloodSugarContinuousEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert((Iterable) list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao
    public List<AppBloodSugarContinuousEntity> queryBloodSugarByDate(String str, String str2) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from app_continuous_sugar where  mac=?  and date_str=?", 2);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        if (str2 == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, str2);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mac");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "date_str");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "min_sugar");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "max_sugar");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hour");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new AppBloodSugarContinuousEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6)));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao
    public AppBloodSugarContinuousEntity queryDataDate(String str, String str2, int i) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from app_continuous_sugar where mac=?  and date_str=? and hour=?", 3);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        if (str2 == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, str2);
        }
        roomSQLiteQueryAcquire.bindLong(3, i);
        this.a.assertNotSuspendingTransaction();
        AppBloodSugarContinuousEntity appBloodSugarContinuousEntity = null;
        Cursor cursorQuery = DBUtil.query(this.a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mac");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "date_str");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "min_sugar");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "max_sugar");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hour");
            if (cursorQuery.moveToFirst()) {
                appBloodSugarContinuousEntity = new AppBloodSugarContinuousEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6));
            }
            return appBloodSugarContinuousEntity;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void delete(AppBloodSugarContinuousEntity appBloodSugarContinuousEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(appBloodSugarContinuousEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteSome(AppBloodSugarContinuousEntity... appBloodSugarContinuousEntityArr) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(appBloodSugarContinuousEntityArr);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insert(AppBloodSugarContinuousEntity appBloodSugarContinuousEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(appBloodSugarContinuousEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void update(AppBloodSugarContinuousEntity appBloodSugarContinuousEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.handle(appBloodSugarContinuousEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
