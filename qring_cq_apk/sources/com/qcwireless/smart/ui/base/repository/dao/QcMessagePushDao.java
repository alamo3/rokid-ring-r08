package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.MessagePushEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H'J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH'J\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\nH'J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH'¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcMessagePushDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/MessagePushEntity;", "deleteByPackageName", "", "name", "", "queryByName", "queryByNameAndOpen", "open", "", "queryByOpen", "", "queryByStatus", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcMessagePushDao extends BaseDao<MessagePushEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(MessagePushEntity messagePushEntity);

    @Query("delete from message_push where package_name=:name")
    void deleteByPackageName(@NotNull String name);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<MessagePushEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull MessagePushEntity... messagePushEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(MessagePushEntity messagePushEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<MessagePushEntity> list);

    @Query("select * from message_push where  package_name=:name ")
    @Nullable
    MessagePushEntity queryByName(@NotNull String name);

    @Query("select * from message_push where  package_name=:name and open<:open")
    @Nullable
    MessagePushEntity queryByNameAndOpen(@NotNull String name, int open);

    @Query("select * from message_push where open<:open")
    @Nullable
    List<MessagePushEntity> queryByOpen(int open);

    @Query("select * from message_push where open =1 ")
    @NotNull
    List<MessagePushEntity> queryByStatus();

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(MessagePushEntity messagePushEntity);
}
