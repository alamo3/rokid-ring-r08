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
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class WorshipTimeDao_Impl implements WorshipTimeDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter b;
    public final EntityDeletionOrUpdateAdapter c;
    public final EntityDeletionOrUpdateAdapter d;
    public final SharedSQLiteStatement e;
    public final SharedSQLiteStatement f;
    public final SharedSQLiteStatement g;
    public final SharedSQLiteStatement h;

    public WorshipTimeDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<WorshipTimeEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `worship_time_entity` (`worship_uuid`,`date_str`,`worship_time`,`worship_time_str`,`is_selected`,`is_reminded`,`offset_time`,`advance_time`) VALUES (?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorshipTimeEntity worshipTimeEntity) {
                if (worshipTimeEntity.getWorshipUUid() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, worshipTimeEntity.getWorshipUUid());
                }
                if (worshipTimeEntity.getDateStr() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, worshipTimeEntity.getDateStr());
                }
                supportSQLiteStatement.bindLong(3, worshipTimeEntity.getWorshipTime());
                if (worshipTimeEntity.getWorshipTimeStr() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, worshipTimeEntity.getWorshipTimeStr());
                }
                supportSQLiteStatement.bindLong(5, worshipTimeEntity.isSelected() ? 1L : 0L);
                supportSQLiteStatement.bindLong(6, worshipTimeEntity.isReminded() ? 1L : 0L);
                supportSQLiteStatement.bindLong(7, worshipTimeEntity.getOffsetTime());
                supportSQLiteStatement.bindLong(8, worshipTimeEntity.getAdvanceTime());
            }
        };
        this.c = new EntityDeletionOrUpdateAdapter<WorshipTimeEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `worship_time_entity` WHERE `worship_uuid` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorshipTimeEntity worshipTimeEntity) {
                if (worshipTimeEntity.getWorshipUUid() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, worshipTimeEntity.getWorshipUUid());
                }
            }
        };
        this.d = new EntityDeletionOrUpdateAdapter<WorshipTimeEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `worship_time_entity` SET `worship_uuid` = ?,`date_str` = ?,`worship_time` = ?,`worship_time_str` = ?,`is_selected` = ?,`is_reminded` = ?,`offset_time` = ?,`advance_time` = ? WHERE `worship_uuid` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorshipTimeEntity worshipTimeEntity) {
                if (worshipTimeEntity.getWorshipUUid() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, worshipTimeEntity.getWorshipUUid());
                }
                if (worshipTimeEntity.getDateStr() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, worshipTimeEntity.getDateStr());
                }
                supportSQLiteStatement.bindLong(3, worshipTimeEntity.getWorshipTime());
                if (worshipTimeEntity.getWorshipTimeStr() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, worshipTimeEntity.getWorshipTimeStr());
                }
                supportSQLiteStatement.bindLong(5, worshipTimeEntity.isSelected() ? 1L : 0L);
                supportSQLiteStatement.bindLong(6, worshipTimeEntity.isReminded() ? 1L : 0L);
                supportSQLiteStatement.bindLong(7, worshipTimeEntity.getOffsetTime());
                supportSQLiteStatement.bindLong(8, worshipTimeEntity.getAdvanceTime());
                if (worshipTimeEntity.getWorshipUUid() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, worshipTimeEntity.getWorshipUUid());
                }
            }
        };
        this.e = new SharedSQLiteStatement(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE worship_time_entity SET is_reminded = ? WHERE worship_uuid = ?";
            }
        };
        this.f = new SharedSQLiteStatement(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM worship_time_entity";
            }
        };
        this.g = new SharedSQLiteStatement(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE worship_time_entity SET offset_time = ? WHERE worship_uuid = ?";
            }
        };
        this.h = new SharedSQLiteStatement(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE worship_time_entity SET advance_time = ? WHERE worship_uuid = ?";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao
    public Object deleteAllItems(Continuation<? super Integer> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Integer>() { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.11
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = WorshipTimeDao_Impl.this.f.acquire();
                WorshipTimeDao_Impl.this.a.beginTransaction();
                try {
                    Integer numValueOf = Integer.valueOf(supportSQLiteStatementAcquire.executeUpdateDelete());
                    WorshipTimeDao_Impl.this.a.setTransactionSuccessful();
                    return numValueOf;
                } finally {
                    WorshipTimeDao_Impl.this.a.endTransaction();
                    WorshipTimeDao_Impl.this.f.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteList(List<WorshipTimeEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao
    public Object getWorshipTimesByDate(String str, Continuation<? super List<WorshipTimeEntity>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM worship_time_entity WHERE date_str = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<WorshipTimeEntity>>() { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.15
            @Override // java.util.concurrent.Callable
            public List<WorshipTimeEntity> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(WorshipTimeDao_Impl.this.a, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worship_uuid");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "date_str");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worship_time");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worship_time_str");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_selected");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_reminded");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset_time");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "advance_time");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new WorshipTimeEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5) != 0, cursorQuery.getInt(columnIndexOrThrow6) != 0, cursorQuery.getInt(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insertAll(List<WorshipTimeEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert((Iterable) list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao
    public Object insertList(final List<WorshipTimeEntity> list, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.8
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                WorshipTimeDao_Impl.this.a.beginTransaction();
                try {
                    WorshipTimeDao_Impl.this.b.insert((Iterable) list);
                    WorshipTimeDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.a;
                } finally {
                    WorshipTimeDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao
    public Object queryAllWorshipTime(Continuation<? super List<WorshipTimeEntity>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from worship_time_entity", 0);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<WorshipTimeEntity>>() { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.14
            @Override // java.util.concurrent.Callable
            public List<WorshipTimeEntity> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(WorshipTimeDao_Impl.this.a, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worship_uuid");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "date_str");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worship_time");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worship_time_str");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_selected");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_reminded");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset_time");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "advance_time");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new WorshipTimeEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5) != 0, cursorQuery.getInt(columnIndexOrThrow6) != 0, cursorQuery.getInt(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao
    public Object updateAdvanceTime(final String str, final int i, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.13
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = WorshipTimeDao_Impl.this.h.acquire();
                supportSQLiteStatementAcquire.bindLong(1, i);
                String str2 = str;
                if (str2 == null) {
                    supportSQLiteStatementAcquire.bindNull(2);
                } else {
                    supportSQLiteStatementAcquire.bindString(2, str2);
                }
                WorshipTimeDao_Impl.this.a.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    WorshipTimeDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.a;
                } finally {
                    WorshipTimeDao_Impl.this.a.endTransaction();
                    WorshipTimeDao_Impl.this.h.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao
    public Object updateOffsetTime(final String str, final int i, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.12
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = WorshipTimeDao_Impl.this.g.acquire();
                supportSQLiteStatementAcquire.bindLong(1, i);
                String str2 = str;
                if (str2 == null) {
                    supportSQLiteStatementAcquire.bindNull(2);
                } else {
                    supportSQLiteStatementAcquire.bindString(2, str2);
                }
                WorshipTimeDao_Impl.this.a.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    WorshipTimeDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.a;
                } finally {
                    WorshipTimeDao_Impl.this.a.endTransaction();
                    WorshipTimeDao_Impl.this.g.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao
    public Object updateRemindStatus(final String str, final boolean z, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.10
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = WorshipTimeDao_Impl.this.e.acquire();
                supportSQLiteStatementAcquire.bindLong(1, z ? 1L : 0L);
                String str2 = str;
                if (str2 == null) {
                    supportSQLiteStatementAcquire.bindNull(2);
                } else {
                    supportSQLiteStatementAcquire.bindString(2, str2);
                }
                WorshipTimeDao_Impl.this.a.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    WorshipTimeDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.a;
                } finally {
                    WorshipTimeDao_Impl.this.a.endTransaction();
                    WorshipTimeDao_Impl.this.e.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao
    public Object updateWorshipTime(final WorshipTimeEntity worshipTimeEntity, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao_Impl.9
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                WorshipTimeDao_Impl.this.a.beginTransaction();
                try {
                    WorshipTimeDao_Impl.this.d.handle(worshipTimeEntity);
                    WorshipTimeDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.a;
                } finally {
                    WorshipTimeDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void delete(WorshipTimeEntity worshipTimeEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(worshipTimeEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteSome(WorshipTimeEntity... worshipTimeEntityArr) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(worshipTimeEntityArr);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insert(WorshipTimeEntity worshipTimeEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(worshipTimeEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void update(WorshipTimeEntity worshipTimeEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.handle(worshipTimeEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
