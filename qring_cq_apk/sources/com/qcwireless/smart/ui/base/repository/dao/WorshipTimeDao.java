package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0011\u0010\u0003\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\b\u001a\u00020\tH§@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J!\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J!\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J!\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/WorshipTimeDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;", "deleteAllItems", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWorshipTimesByDate", "", "dateStr", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertList", "", "items", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAllWorshipTime", "updateAdvanceTime", "uuid", "advanceTime", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOffsetTime", "offsetTime", "updateRemindStatus", "isRemind", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWorshipTime", "item", "(Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface WorshipTimeDao extends BaseDao<WorshipTimeEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(WorshipTimeEntity worshipTimeEntity);

    @Query("DELETE FROM worship_time_entity")
    @Nullable
    Object deleteAllItems(@NotNull Continuation<? super Integer> continuation);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<WorshipTimeEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull WorshipTimeEntity... worshipTimeEntityArr);

    @Query("SELECT * FROM worship_time_entity WHERE date_str = :dateStr")
    @Nullable
    Object getWorshipTimesByDate(@NotNull String str, @NotNull Continuation<? super List<WorshipTimeEntity>> continuation);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(WorshipTimeEntity worshipTimeEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<WorshipTimeEntity> list);

    @Insert(onConflict = 1)
    @Nullable
    Object insertList(@NotNull List<WorshipTimeEntity> list, @NotNull Continuation<? super Unit> continuation);

    @Query("select * from worship_time_entity")
    @Nullable
    Object queryAllWorshipTime(@NotNull Continuation<? super List<WorshipTimeEntity>> continuation);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(WorshipTimeEntity worshipTimeEntity);

    @Query("UPDATE worship_time_entity SET advance_time = :advanceTime WHERE worship_uuid = :uuid")
    @Nullable
    Object updateAdvanceTime(@NotNull String str, int i, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE worship_time_entity SET offset_time = :offsetTime WHERE worship_uuid = :uuid")
    @Nullable
    Object updateOffsetTime(@NotNull String str, int i, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE worship_time_entity SET is_reminded = :isRemind WHERE worship_uuid = :uuid")
    @Nullable
    Object updateRemindStatus(@NotNull String str, boolean z, @NotNull Continuation<? super Unit> continuation);

    @Update
    @Nullable
    Object updateWorshipTime(@NotNull WorshipTimeEntity worshipTimeEntity, @NotNull Continuation<? super Unit> continuation);
}
