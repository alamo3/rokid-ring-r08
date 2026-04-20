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
import com.qcwireless.smart.ui.base.repository.entity.AnlaNameEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class AnlaNameDao_Impl implements AnlaNameDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter b;
    public final EntityDeletionOrUpdateAdapter c;
    public final EntityDeletionOrUpdateAdapter d;
    public final SharedSQLiteStatement e;
    public final SharedSQLiteStatement f;

    public AnlaNameDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<AnlaNameEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `anla_name_entity` (`create_time`,`arabic_name`,`chinese_name`,`english_name`,`collection`,`index_str`) VALUES (?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, AnlaNameEntity anlaNameEntity) {
                supportSQLiteStatement.bindLong(1, anlaNameEntity.getCreateTime());
                if (anlaNameEntity.getArabicName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, anlaNameEntity.getArabicName());
                }
                if (anlaNameEntity.getChineseName() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, anlaNameEntity.getChineseName());
                }
                if (anlaNameEntity.getEnglishName() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, anlaNameEntity.getEnglishName());
                }
                supportSQLiteStatement.bindLong(5, anlaNameEntity.getCollection() ? 1L : 0L);
                if (anlaNameEntity.getIndex() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, anlaNameEntity.getIndex());
                }
            }
        };
        this.c = new EntityDeletionOrUpdateAdapter<AnlaNameEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `anla_name_entity` WHERE `create_time` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, AnlaNameEntity anlaNameEntity) {
                supportSQLiteStatement.bindLong(1, anlaNameEntity.getCreateTime());
            }
        };
        this.d = new EntityDeletionOrUpdateAdapter<AnlaNameEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `anla_name_entity` SET `create_time` = ?,`arabic_name` = ?,`chinese_name` = ?,`english_name` = ?,`collection` = ?,`index_str` = ? WHERE `create_time` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, AnlaNameEntity anlaNameEntity) {
                supportSQLiteStatement.bindLong(1, anlaNameEntity.getCreateTime());
                if (anlaNameEntity.getArabicName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, anlaNameEntity.getArabicName());
                }
                if (anlaNameEntity.getChineseName() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, anlaNameEntity.getChineseName());
                }
                if (anlaNameEntity.getEnglishName() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, anlaNameEntity.getEnglishName());
                }
                supportSQLiteStatement.bindLong(5, anlaNameEntity.getCollection() ? 1L : 0L);
                if (anlaNameEntity.getIndex() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, anlaNameEntity.getIndex());
                }
                supportSQLiteStatement.bindLong(7, anlaNameEntity.getCreateTime());
            }
        };
        this.e = new SharedSQLiteStatement(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE anla_name_entity SET collection = ? WHERE create_time = ?";
            }
        };
        this.f = new SharedSQLiteStatement(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM anla_name_entity";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao
    public Object deleteAllItems(Continuation<? super Integer> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Integer>() { // from class: com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao_Impl.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = AnlaNameDao_Impl.this.f.acquire();
                AnlaNameDao_Impl.this.a.beginTransaction();
                try {
                    Integer numValueOf = Integer.valueOf(supportSQLiteStatementAcquire.executeUpdateDelete());
                    AnlaNameDao_Impl.this.a.setTransactionSuccessful();
                    return numValueOf;
                } finally {
                    AnlaNameDao_Impl.this.a.endTransaction();
                    AnlaNameDao_Impl.this.f.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteList(List<AnlaNameEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insertAll(List<AnlaNameEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert((Iterable) list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao
    public Object insertList(final List<AnlaNameEntity> list, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao_Impl.6
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                AnlaNameDao_Impl.this.a.beginTransaction();
                try {
                    AnlaNameDao_Impl.this.b.insert((Iterable) list);
                    AnlaNameDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.a;
                } finally {
                    AnlaNameDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao
    public Object queryAllAnlaName(Continuation<? super List<AnlaNameEntity>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from anla_name_entity", 0);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AnlaNameEntity>>() { // from class: com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao_Impl.9
            @Override // java.util.concurrent.Callable
            public List<AnlaNameEntity> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(AnlaNameDao_Impl.this.a, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "arabic_name");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "chinese_name");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "english_name");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "collection");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "index_str");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new AnlaNameEntity(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5) != 0, cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao
    public Object queryAllCollectionAnla(boolean z, Continuation<? super List<AnlaNameEntity>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from anla_name_entity where collection=?", 1);
        roomSQLiteQueryAcquire.bindLong(1, z ? 1L : 0L);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AnlaNameEntity>>() { // from class: com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao_Impl.10
            @Override // java.util.concurrent.Callable
            public List<AnlaNameEntity> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(AnlaNameDao_Impl.this.a, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "arabic_name");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "chinese_name");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "english_name");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "collection");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "index_str");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new AnlaNameEntity(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5) != 0, cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao
    public Object updateCollectionStatus(final long j, final boolean z, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao_Impl.7
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = AnlaNameDao_Impl.this.e.acquire();
                supportSQLiteStatementAcquire.bindLong(1, z ? 1L : 0L);
                supportSQLiteStatementAcquire.bindLong(2, j);
                AnlaNameDao_Impl.this.a.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    AnlaNameDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.a;
                } finally {
                    AnlaNameDao_Impl.this.a.endTransaction();
                    AnlaNameDao_Impl.this.e.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void delete(AnlaNameEntity anlaNameEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(anlaNameEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteSome(AnlaNameEntity... anlaNameEntityArr) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(anlaNameEntityArr);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insert(AnlaNameEntity anlaNameEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(anlaNameEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void update(AnlaNameEntity anlaNameEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.handle(anlaNameEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
