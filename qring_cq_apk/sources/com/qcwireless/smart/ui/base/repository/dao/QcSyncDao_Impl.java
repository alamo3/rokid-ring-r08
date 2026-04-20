package com.qcwireless.smart.ui.base.repository.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.qcwireless.smart.ui.base.repository.entity.SyncDataEntity;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class QcSyncDao_Impl implements QcSyncDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter b;
    public final EntityDeletionOrUpdateAdapter c;
    public final EntityDeletionOrUpdateAdapter d;

    public QcSyncDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<SyncDataEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcSyncDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `sync_entity` (`uid`,`data_action`,`last_sync_id`) VALUES (?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, SyncDataEntity syncDataEntity) {
                supportSQLiteStatement.bindLong(1, syncDataEntity.getUid());
                if (syncDataEntity.getAction() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, syncDataEntity.getAction());
                }
                supportSQLiteStatement.bindLong(3, syncDataEntity.getLastSyncTime());
            }
        };
        this.c = new EntityDeletionOrUpdateAdapter<SyncDataEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcSyncDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `sync_entity` WHERE `uid` = ? AND `data_action` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, SyncDataEntity syncDataEntity) {
                supportSQLiteStatement.bindLong(1, syncDataEntity.getUid());
                if (syncDataEntity.getAction() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, syncDataEntity.getAction());
                }
            }
        };
        this.d = new EntityDeletionOrUpdateAdapter<SyncDataEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcSyncDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `sync_entity` SET `uid` = ?,`data_action` = ?,`last_sync_id` = ? WHERE `uid` = ? AND `data_action` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, SyncDataEntity syncDataEntity) {
                supportSQLiteStatement.bindLong(1, syncDataEntity.getUid());
                if (syncDataEntity.getAction() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, syncDataEntity.getAction());
                }
                supportSQLiteStatement.bindLong(3, syncDataEntity.getLastSyncTime());
                supportSQLiteStatement.bindLong(4, syncDataEntity.getUid());
                if (syncDataEntity.getAction() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, syncDataEntity.getAction());
                }
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSyncDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteList(List<SyncDataEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSyncDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insertAll(List<SyncDataEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert((Iterable) list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSyncDao
    public SyncDataEntity queryByUidAndAction(long j, String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from sync_entity where uid= ? and data_action=? ", 2);
        roomSQLiteQueryAcquire.bindLong(1, j);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, str);
        }
        this.a.assertNotSuspendingTransaction();
        SyncDataEntity syncDataEntity = null;
        Cursor cursorQuery = DBUtil.query(this.a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data_action");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_sync_id");
            if (cursorQuery.moveToFirst()) {
                syncDataEntity = new SyncDataEntity(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3));
            }
            return syncDataEntity;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSyncDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void delete(SyncDataEntity syncDataEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(syncDataEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSyncDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteSome(SyncDataEntity... syncDataEntityArr) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(syncDataEntityArr);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSyncDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insert(SyncDataEntity syncDataEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(syncDataEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcSyncDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void update(SyncDataEntity syncDataEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.handle(syncDataEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
