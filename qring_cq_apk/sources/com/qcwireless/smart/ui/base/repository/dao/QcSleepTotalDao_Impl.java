package com.qcwireless.smart.ui.base.repository.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.qcwireless.smart.ui.base.repository.entity.SleepTotalHistory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class QcSleepTotalDao_Impl implements QcSleepTotalDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter b;
    public final EntityDeletionOrUpdateAdapter c;
    public final EntityDeletionOrUpdateAdapter d;

    public QcSleepTotalDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<SleepTotalHistory>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `sleep_total` (`device_address`,`date_str`,`total_sleep`,`deep_sleep`,`light_sleep`,`rapid_sleep`,`awake`,`start_time`,`end_time`,`lunch_start`,`lunch_end`,`unix_time`,`avg_heart`,`avg_blood_oxygen`,`avg_hrv`,`bedtime`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, SleepTotalHistory sleepTotalHistory) {
                if (sleepTotalHistory.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, sleepTotalHistory.getDeviceAddress());
                }
                if (sleepTotalHistory.getDateStr() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, sleepTotalHistory.getDateStr());
                }
                supportSQLiteStatement.bindLong(3, sleepTotalHistory.getTotalSleep());
                supportSQLiteStatement.bindLong(4, sleepTotalHistory.getDeepSleep());
                supportSQLiteStatement.bindLong(5, sleepTotalHistory.getLightSleep());
                supportSQLiteStatement.bindLong(6, sleepTotalHistory.getRapidSleep());
                supportSQLiteStatement.bindLong(7, sleepTotalHistory.getAwake());
                supportSQLiteStatement.bindLong(8, sleepTotalHistory.getStartTime());
                supportSQLiteStatement.bindLong(9, sleepTotalHistory.getEndTime());
                supportSQLiteStatement.bindLong(10, sleepTotalHistory.getLunchStart());
                supportSQLiteStatement.bindLong(11, sleepTotalHistory.getLunchEnd());
                supportSQLiteStatement.bindLong(12, sleepTotalHistory.getUnixTime());
                supportSQLiteStatement.bindLong(13, sleepTotalHistory.getAvgHeart());
                supportSQLiteStatement.bindLong(14, sleepTotalHistory.getAvgBloodOxygen());
                supportSQLiteStatement.bindLong(15, sleepTotalHistory.getAvgHrv());
                supportSQLiteStatement.bindLong(16, sleepTotalHistory.getBedtime());
            }
        };
        this.c = new EntityDeletionOrUpdateAdapter<SleepTotalHistory>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `sleep_total` WHERE `device_address` = ? AND `date_str` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, SleepTotalHistory sleepTotalHistory) {
                if (sleepTotalHistory.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, sleepTotalHistory.getDeviceAddress());
                }
                if (sleepTotalHistory.getDateStr() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, sleepTotalHistory.getDateStr());
                }
            }
        };
        this.d = new EntityDeletionOrUpdateAdapter<SleepTotalHistory>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `sleep_total` SET `device_address` = ?,`date_str` = ?,`total_sleep` = ?,`deep_sleep` = ?,`light_sleep` = ?,`rapid_sleep` = ?,`awake` = ?,`start_time` = ?,`end_time` = ?,`lunch_start` = ?,`lunch_end` = ?,`unix_time` = ?,`avg_heart` = ?,`avg_blood_oxygen` = ?,`avg_hrv` = ?,`bedtime` = ? WHERE `device_address` = ? AND `date_str` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, SleepTotalHistory sleepTotalHistory) {
                if (sleepTotalHistory.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, sleepTotalHistory.getDeviceAddress());
                }
                if (sleepTotalHistory.getDateStr() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, sleepTotalHistory.getDateStr());
                }
                supportSQLiteStatement.bindLong(3, sleepTotalHistory.getTotalSleep());
                supportSQLiteStatement.bindLong(4, sleepTotalHistory.getDeepSleep());
                supportSQLiteStatement.bindLong(5, sleepTotalHistory.getLightSleep());
                supportSQLiteStatement.bindLong(6, sleepTotalHistory.getRapidSleep());
                supportSQLiteStatement.bindLong(7, sleepTotalHistory.getAwake());
                supportSQLiteStatement.bindLong(8, sleepTotalHistory.getStartTime());
                supportSQLiteStatement.bindLong(9, sleepTotalHistory.getEndTime());
                supportSQLiteStatement.bindLong(10, sleepTotalHistory.getLunchStart());
                supportSQLiteStatement.bindLong(11, sleepTotalHistory.getLunchEnd());
                supportSQLiteStatement.bindLong(12, sleepTotalHistory.getUnixTime());
                supportSQLiteStatement.bindLong(13, sleepTotalHistory.getAvgHeart());
                supportSQLiteStatement.bindLong(14, sleepTotalHistory.getAvgBloodOxygen());
                supportSQLiteStatement.bindLong(15, sleepTotalHistory.getAvgHrv());
                supportSQLiteStatement.bindLong(16, sleepTotalHistory.getBedtime());
                if (sleepTotalHistory.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(17);
                } else {
                    supportSQLiteStatement.bindString(17, sleepTotalHistory.getDeviceAddress());
                }
                if (sleepTotalHistory.getDateStr() == null) {
                    supportSQLiteStatement.bindNull(18);
                } else {
                    supportSQLiteStatement.bindString(18, sleepTotalHistory.getDateStr());
                }
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteList(List<SleepTotalHistory> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insertAll(List<SleepTotalHistory> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert((Iterable) list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao
    public List<SleepTotalHistory> queryByAddressAndDate(String str, String str2, String str3) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from sleep_total where device_address=? and unix_time >= ? and unix_time<=? order by unix_time asc", 3);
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
        if (str3 == null) {
            roomSQLiteQueryAcquire.bindNull(3);
        } else {
            roomSQLiteQueryAcquire.bindString(3, str3);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_address");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "date_str");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "total_sleep");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "deep_sleep");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "light_sleep");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "rapid_sleep");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "awake");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "start_time");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "end_time");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lunch_start");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lunch_end");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unix_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "avg_heart");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "avg_blood_oxygen");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "avg_hrv");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bedtime");
            int i = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                int i2 = cursorQuery.getInt(columnIndexOrThrow3);
                int i3 = cursorQuery.getInt(columnIndexOrThrow4);
                int i4 = cursorQuery.getInt(columnIndexOrThrow5);
                int i5 = cursorQuery.getInt(columnIndexOrThrow6);
                int i6 = cursorQuery.getInt(columnIndexOrThrow7);
                int i7 = cursorQuery.getInt(columnIndexOrThrow8);
                int i8 = cursorQuery.getInt(columnIndexOrThrow9);
                int i9 = cursorQuery.getInt(columnIndexOrThrow10);
                int i10 = cursorQuery.getInt(columnIndexOrThrow11);
                int i11 = cursorQuery.getInt(columnIndexOrThrow12);
                int i12 = cursorQuery.getInt(columnIndexOrThrow13);
                int i13 = i;
                int i14 = cursorQuery.getInt(i13);
                int i15 = columnIndexOrThrow;
                int i16 = columnIndexOrThrow15;
                int i17 = cursorQuery.getInt(i16);
                columnIndexOrThrow15 = i16;
                int i18 = columnIndexOrThrow16;
                columnIndexOrThrow16 = i18;
                arrayList.add(new SleepTotalHistory(string, string2, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i14, i17, cursorQuery.getInt(i18)));
                columnIndexOrThrow = i15;
                i = i13;
            }
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao
    public SleepTotalHistory queryTotalSleepByAddressAndDate(String str, String str2) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        SleepTotalHistory sleepTotalHistory;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from sleep_total where  device_address=? and date_str=? order by date_str desc LIMIT 1 ", 2);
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
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_address");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "date_str");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "total_sleep");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "deep_sleep");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "light_sleep");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "rapid_sleep");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "awake");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "start_time");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "end_time");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lunch_start");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lunch_end");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unix_time");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "avg_heart");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "avg_blood_oxygen");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "avg_hrv");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bedtime");
                if (cursorQuery.moveToFirst()) {
                    sleepTotalHistory = new SleepTotalHistory(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6), cursorQuery.getInt(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8), cursorQuery.getInt(columnIndexOrThrow9), cursorQuery.getInt(columnIndexOrThrow10), cursorQuery.getInt(columnIndexOrThrow11), cursorQuery.getInt(columnIndexOrThrow12), cursorQuery.getInt(columnIndexOrThrow13), cursorQuery.getInt(columnIndexOrThrow14), cursorQuery.getInt(columnIndexOrThrow15), cursorQuery.getInt(columnIndexOrThrow16));
                } else {
                    sleepTotalHistory = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return sleepTotalHistory;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void delete(SleepTotalHistory sleepTotalHistory) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(sleepTotalHistory);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteSome(SleepTotalHistory... sleepTotalHistoryArr) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(sleepTotalHistoryArr);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insert(SleepTotalHistory sleepTotalHistory) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(sleepTotalHistory);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void update(SleepTotalHistory sleepTotalHistory) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.handle(sleepTotalHistory);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
