package com.qcwireless.smart.ui.base.repository.dao;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.qcwireless.smart.ui.base.repository.entity.QcDeviceEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class QcDeviceDao_Impl implements QcDeviceDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter b;
    public final EntityDeletionOrUpdateAdapter c;
    public final EntityDeletionOrUpdateAdapter d;
    public final SharedSQLiteStatement e;
    public final SharedSQLiteStatement f;

    public QcDeviceDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<QcDeviceEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `device_entity` (`device_address`,`device_name`,`fm_version`,`img_local_url`,`img_url`,`device_type`,`update_time`) VALUES (?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, QcDeviceEntity qcDeviceEntity) {
                if (qcDeviceEntity.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, qcDeviceEntity.getDeviceAddress());
                }
                if (qcDeviceEntity.getDeviceName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, qcDeviceEntity.getDeviceName());
                }
                if (qcDeviceEntity.getFmVersion() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, qcDeviceEntity.getFmVersion());
                }
                if (qcDeviceEntity.getImgLocalUrl() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, qcDeviceEntity.getImgLocalUrl());
                }
                if (qcDeviceEntity.getImgUrl() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, qcDeviceEntity.getImgUrl());
                }
                supportSQLiteStatement.bindLong(6, qcDeviceEntity.getDeviceType());
                supportSQLiteStatement.bindLong(7, qcDeviceEntity.getUpdateTime());
            }
        };
        this.c = new EntityDeletionOrUpdateAdapter<QcDeviceEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `device_entity` WHERE `device_address` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, QcDeviceEntity qcDeviceEntity) {
                if (qcDeviceEntity.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, qcDeviceEntity.getDeviceAddress());
                }
            }
        };
        this.d = new EntityDeletionOrUpdateAdapter<QcDeviceEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `device_entity` SET `device_address` = ?,`device_name` = ?,`fm_version` = ?,`img_local_url` = ?,`img_url` = ?,`device_type` = ?,`update_time` = ? WHERE `device_address` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, QcDeviceEntity qcDeviceEntity) {
                if (qcDeviceEntity.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, qcDeviceEntity.getDeviceAddress());
                }
                if (qcDeviceEntity.getDeviceName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, qcDeviceEntity.getDeviceName());
                }
                if (qcDeviceEntity.getFmVersion() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, qcDeviceEntity.getFmVersion());
                }
                if (qcDeviceEntity.getImgLocalUrl() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, qcDeviceEntity.getImgLocalUrl());
                }
                if (qcDeviceEntity.getImgUrl() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, qcDeviceEntity.getImgUrl());
                }
                supportSQLiteStatement.bindLong(6, qcDeviceEntity.getDeviceType());
                supportSQLiteStatement.bindLong(7, qcDeviceEntity.getUpdateTime());
                if (qcDeviceEntity.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, qcDeviceEntity.getDeviceAddress());
                }
            }
        };
        this.e = new SharedSQLiteStatement(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE device_entity SET update_time = ? WHERE device_address = ?";
            }
        };
        this.f = new SharedSQLiteStatement(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "\n        UPDATE device_entity \n        SET img_local_url = ?, \n            img_url = ?\n        WHERE device_address = ?\n    ";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteList(List<QcDeviceEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao
    public Object getAllDevicesOrderByUpdateTimeDesc(Continuation<? super List<QcDeviceEntity>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM device_entity ORDER BY update_time DESC", 0);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<QcDeviceEntity>>() { // from class: com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao_Impl.9
            @Override // java.util.concurrent.Callable
            public List<QcDeviceEntity> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(QcDeviceDao_Impl.this.a, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_address");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_name");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fm_version");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "img_local_url");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "img_url");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_type");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new QcDeviceEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6), cursorQuery.getLong(columnIndexOrThrow7)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao
    public Object getDeviceByAddress(String str, Continuation<? super QcDeviceEntity> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM device_entity WHERE device_address = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<QcDeviceEntity>() { // from class: com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao_Impl.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public QcDeviceEntity call() throws Exception {
                QcDeviceEntity qcDeviceEntity = null;
                Cursor cursorQuery = DBUtil.query(QcDeviceDao_Impl.this.a, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_address");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_name");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fm_version");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "img_local_url");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "img_url");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_type");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
                    if (cursorQuery.moveToFirst()) {
                        qcDeviceEntity = new QcDeviceEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6), cursorQuery.getLong(columnIndexOrThrow7));
                    }
                    return qcDeviceEntity;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insertAll(List<QcDeviceEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert((Iterable) list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao
    public Object insertDevice(final QcDeviceEntity qcDeviceEntity, Continuation<? super Long> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Long>() { // from class: com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao_Impl.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                QcDeviceDao_Impl.this.a.beginTransaction();
                try {
                    long jInsertAndReturnId = QcDeviceDao_Impl.this.b.insertAndReturnId(qcDeviceEntity);
                    QcDeviceDao_Impl.this.a.setTransactionSuccessful();
                    return Long.valueOf(jInsertAndReturnId);
                } finally {
                    QcDeviceDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao
    public Object updateDeviceImageUrls(final String str, final String str2, final String str3, Continuation<? super Integer> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Integer>() { // from class: com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao_Impl.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = QcDeviceDao_Impl.this.f.acquire();
                String str4 = str2;
                if (str4 == null) {
                    supportSQLiteStatementAcquire.bindNull(1);
                } else {
                    supportSQLiteStatementAcquire.bindString(1, str4);
                }
                String str5 = str3;
                if (str5 == null) {
                    supportSQLiteStatementAcquire.bindNull(2);
                } else {
                    supportSQLiteStatementAcquire.bindString(2, str5);
                }
                String str6 = str;
                if (str6 == null) {
                    supportSQLiteStatementAcquire.bindNull(3);
                } else {
                    supportSQLiteStatementAcquire.bindString(3, str6);
                }
                QcDeviceDao_Impl.this.a.beginTransaction();
                try {
                    Integer numValueOf = Integer.valueOf(supportSQLiteStatementAcquire.executeUpdateDelete());
                    QcDeviceDao_Impl.this.a.setTransactionSuccessful();
                    return numValueOf;
                } finally {
                    QcDeviceDao_Impl.this.a.endTransaction();
                    QcDeviceDao_Impl.this.f.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao
    public Object updateDeviceTime(final String str, final int i, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao_Impl.7
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = QcDeviceDao_Impl.this.e.acquire();
                supportSQLiteStatementAcquire.bindLong(1, i);
                String str2 = str;
                if (str2 == null) {
                    supportSQLiteStatementAcquire.bindNull(2);
                } else {
                    supportSQLiteStatementAcquire.bindString(2, str2);
                }
                QcDeviceDao_Impl.this.a.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    QcDeviceDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.a;
                } finally {
                    QcDeviceDao_Impl.this.a.endTransaction();
                    QcDeviceDao_Impl.this.e.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void delete(QcDeviceEntity qcDeviceEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(qcDeviceEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteSome(QcDeviceEntity... qcDeviceEntityArr) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(qcDeviceEntityArr);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insert(QcDeviceEntity qcDeviceEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(qcDeviceEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void update(QcDeviceEntity qcDeviceEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.handle(qcDeviceEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
