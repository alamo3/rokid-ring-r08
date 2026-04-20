package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.AnlaNameEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0011\u0010\u0003\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH§@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J!\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/AnlaNameDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/AnlaNameEntity;", "deleteAllItems", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertList", "", "items", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAllAnlaName", "queryAllCollectionAnla", "", "collection", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCollectionStatus", "createTime", "", "isCollected", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface AnlaNameDao extends BaseDao<AnlaNameEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(AnlaNameEntity anlaNameEntity);

    @Query("DELETE FROM anla_name_entity")
    @Nullable
    Object deleteAllItems(@NotNull Continuation<? super Integer> continuation);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<AnlaNameEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull AnlaNameEntity... anlaNameEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(AnlaNameEntity anlaNameEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<AnlaNameEntity> list);

    @Insert(onConflict = 1)
    @Nullable
    Object insertList(@NotNull List<AnlaNameEntity> list, @NotNull Continuation<? super Unit> continuation);

    @Query("select * from anla_name_entity")
    @Nullable
    Object queryAllAnlaName(@NotNull Continuation<? super List<AnlaNameEntity>> continuation);

    @Query("select * from anla_name_entity where collection=:collection")
    @Nullable
    Object queryAllCollectionAnla(boolean z, @NotNull Continuation<? super List<AnlaNameEntity>> continuation);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(AnlaNameEntity anlaNameEntity);

    @Query("UPDATE anla_name_entity SET collection = :isCollected WHERE create_time = :createTime")
    @Nullable
    Object updateCollectionStatus(long j, boolean z, @NotNull Continuation<? super Unit> continuation);
}
