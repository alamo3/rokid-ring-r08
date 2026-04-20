package com.qcwireless.smart.ui.base.repository.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class QcTargetDao_Impl implements QcTargetDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter b;
    public final EntityDeletionOrUpdateAdapter c;
    public final EntityDeletionOrUpdateAdapter d;

    public QcTargetDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<TargetEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcTargetDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `target_entity` (`device_address`,`goal_steps`,`goal_calorie`,`goal_distance`,`goal_sport_time`,`goal_sleep_time`,`sleep_start`,`sleep_end`,`sleepDuration`) VALUES (?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, TargetEntity targetEntity) {
                if (targetEntity.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, targetEntity.getDeviceAddress());
                }
                supportSQLiteStatement.bindLong(2, targetEntity.getGoalSteps());
                supportSQLiteStatement.bindDouble(3, targetEntity.getGoalCalorie());
                supportSQLiteStatement.bindDouble(4, targetEntity.getGoalDistance());
                supportSQLiteStatement.bindDouble(5, targetEntity.getGoalSportTime());
                supportSQLiteStatement.bindDouble(6, targetEntity.getGoalSleepTime());
                supportSQLiteStatement.bindLong(7, targetEntity.getSleepStart());
                supportSQLiteStatement.bindLong(8, targetEntity.getSleepEnd());
                supportSQLiteStatement.bindLong(9, targetEntity.getSleepDuration());
            }
        };
        this.c = new EntityDeletionOrUpdateAdapter<TargetEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcTargetDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `target_entity` WHERE `device_address` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, TargetEntity targetEntity) {
                if (targetEntity.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, targetEntity.getDeviceAddress());
                }
            }
        };
        this.d = new EntityDeletionOrUpdateAdapter<TargetEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcTargetDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `target_entity` SET `device_address` = ?,`goal_steps` = ?,`goal_calorie` = ?,`goal_distance` = ?,`goal_sport_time` = ?,`goal_sleep_time` = ?,`sleep_start` = ?,`sleep_end` = ?,`sleepDuration` = ? WHERE `device_address` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, TargetEntity targetEntity) {
                if (targetEntity.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, targetEntity.getDeviceAddress());
                }
                supportSQLiteStatement.bindLong(2, targetEntity.getGoalSteps());
                supportSQLiteStatement.bindDouble(3, targetEntity.getGoalCalorie());
                supportSQLiteStatement.bindDouble(4, targetEntity.getGoalDistance());
                supportSQLiteStatement.bindDouble(5, targetEntity.getGoalSportTime());
                supportSQLiteStatement.bindDouble(6, targetEntity.getGoalSleepTime());
                supportSQLiteStatement.bindLong(7, targetEntity.getSleepStart());
                supportSQLiteStatement.bindLong(8, targetEntity.getSleepEnd());
                supportSQLiteStatement.bindLong(9, targetEntity.getSleepDuration());
                if (targetEntity.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, targetEntity.getDeviceAddress());
                }
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcTargetDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteList(List<TargetEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcTargetDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insertAll(List<TargetEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert((Iterable) list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcTargetDao
    public TargetEntity queryTarget(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from target_entity where  device_address=? ", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        TargetEntity targetEntity = null;
        Cursor cursorQuery = DBUtil.query(this.a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_address");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "goal_steps");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "goal_calorie");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "goal_distance");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "goal_sport_time");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "goal_sleep_time");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sleep_start");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sleep_end");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sleepDuration");
            if (cursorQuery.moveToFirst()) {
                targetEntity = new TargetEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.getInt(columnIndexOrThrow2), cursorQuery.getFloat(columnIndexOrThrow3), cursorQuery.getFloat(columnIndexOrThrow4), cursorQuery.getFloat(columnIndexOrThrow5), cursorQuery.getFloat(columnIndexOrThrow6), cursorQuery.getInt(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8), cursorQuery.getInt(columnIndexOrThrow9));
            }
            return targetEntity;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcTargetDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void delete(TargetEntity targetEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(targetEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcTargetDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteSome(TargetEntity... targetEntityArr) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(targetEntityArr);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcTargetDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insert(TargetEntity targetEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(targetEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcTargetDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void update(TargetEntity targetEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.handle(targetEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
