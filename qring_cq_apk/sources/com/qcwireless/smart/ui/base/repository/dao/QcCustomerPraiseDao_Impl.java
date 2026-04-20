package com.qcwireless.smart.ui.base.repository.dao;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class QcCustomerPraiseDao_Impl implements QcCustomerPraiseDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter b;
    public final EntityDeletionOrUpdateAdapter c;
    public final EntityDeletionOrUpdateAdapter d;

    public QcCustomerPraiseDao_Impl(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<CustomerPraiseEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `customer_praise_entity` (`uuid`,`device_address`,`create_time`,`start_time`,`end_time`,`praise_count`) VALUES (?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, CustomerPraiseEntity customerPraiseEntity) {
                if (customerPraiseEntity.getUuid() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, customerPraiseEntity.getUuid());
                }
                if (customerPraiseEntity.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, customerPraiseEntity.getDeviceAddress());
                }
                supportSQLiteStatement.bindLong(3, customerPraiseEntity.getCreateTime());
                supportSQLiteStatement.bindLong(4, customerPraiseEntity.getStartTime());
                supportSQLiteStatement.bindLong(5, customerPraiseEntity.getEndTime());
                supportSQLiteStatement.bindLong(6, customerPraiseEntity.getPraiseCount());
            }
        };
        this.c = new EntityDeletionOrUpdateAdapter<CustomerPraiseEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `customer_praise_entity` WHERE `uuid` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, CustomerPraiseEntity customerPraiseEntity) {
                if (customerPraiseEntity.getUuid() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, customerPraiseEntity.getUuid());
                }
            }
        };
        this.d = new EntityDeletionOrUpdateAdapter<CustomerPraiseEntity>(roomDatabase) { // from class: com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `customer_praise_entity` SET `uuid` = ?,`device_address` = ?,`create_time` = ?,`start_time` = ?,`end_time` = ?,`praise_count` = ? WHERE `uuid` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, CustomerPraiseEntity customerPraiseEntity) {
                if (customerPraiseEntity.getUuid() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, customerPraiseEntity.getUuid());
                }
                if (customerPraiseEntity.getDeviceAddress() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, customerPraiseEntity.getDeviceAddress());
                }
                supportSQLiteStatement.bindLong(3, customerPraiseEntity.getCreateTime());
                supportSQLiteStatement.bindLong(4, customerPraiseEntity.getStartTime());
                supportSQLiteStatement.bindLong(5, customerPraiseEntity.getEndTime());
                supportSQLiteStatement.bindLong(6, customerPraiseEntity.getPraiseCount());
                if (customerPraiseEntity.getUuid() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, customerPraiseEntity.getUuid());
                }
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteList(List<CustomerPraiseEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao
    public Object getByDeviceAddressOrderedByTime(String str, Continuation<? super List<CustomerPraiseEntity>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM customer_praise_entity WHERE device_address = ? ORDER BY create_time DESC", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<CustomerPraiseEntity>>() { // from class: com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao_Impl.5
            @Override // java.util.concurrent.Callable
            public List<CustomerPraiseEntity> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(QcCustomerPraiseDao_Impl.this.a, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uuid");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "device_address");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "start_time");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "end_time");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "praise_count");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new CustomerPraiseEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3), cursorQuery.getLong(columnIndexOrThrow4), cursorQuery.getLong(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insertAll(List<CustomerPraiseEntity> list) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert((Iterable) list);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao
    public Object insertPraise(final CustomerPraiseEntity customerPraiseEntity, Continuation<? super Long> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Long>() { // from class: com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao_Impl.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                QcCustomerPraiseDao_Impl.this.a.beginTransaction();
                try {
                    long jInsertAndReturnId = QcCustomerPraiseDao_Impl.this.b.insertAndReturnId(customerPraiseEntity);
                    QcCustomerPraiseDao_Impl.this.a.setTransactionSuccessful();
                    return Long.valueOf(jInsertAndReturnId);
                } finally {
                    QcCustomerPraiseDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void delete(CustomerPraiseEntity customerPraiseEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handle(customerPraiseEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void deleteSome(CustomerPraiseEntity... customerPraiseEntityArr) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.handleMultiple(customerPraiseEntityArr);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void insert(CustomerPraiseEntity customerPraiseEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(customerPraiseEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao, com.qcwireless.smart.ui.base.repository.dao.BaseDao
    public void update(CustomerPraiseEntity customerPraiseEntity) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.d.handle(customerPraiseEntity);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
