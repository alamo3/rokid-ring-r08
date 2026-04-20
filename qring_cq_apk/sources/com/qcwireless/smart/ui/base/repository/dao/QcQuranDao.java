package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.QuranEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\f\u001a\u00020\rH§@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0012H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J!\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcQuranDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/QuranEntity;", "getCollectionsByTimeDesc", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertList", "", "items", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAllQuran", "queryAllQuranByType", "contentType", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAllQuranCollectionList", "queryQuranByUuid", "uuid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateQuranCollectionStatus", "isCollection", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcQuranDao extends BaseDao<QuranEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(QuranEntity quranEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<QuranEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull QuranEntity... quranEntityArr);

    @Query("SELECT * FROM quran_entity WHERE is_collection = 1 ORDER BY collection_time DESC")
    @Nullable
    Object getCollectionsByTimeDesc(@NotNull Continuation<? super List<QuranEntity>> continuation);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(QuranEntity quranEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<QuranEntity> list);

    @Insert(onConflict = 1)
    @Nullable
    Object insertList(@NotNull List<QuranEntity> list, @NotNull Continuation<? super Unit> continuation);

    @Query("select * from quran_entity")
    @Nullable
    Object queryAllQuran(@NotNull Continuation<? super List<QuranEntity>> continuation);

    @Query("select * from quran_entity WHERE content_type = :contentType")
    @Nullable
    Object queryAllQuranByType(int i, @NotNull Continuation<? super List<QuranEntity>> continuation);

    @Query("select * from quran_entity WHERE is_collection = 1")
    @Nullable
    Object queryAllQuranCollectionList(@NotNull Continuation<? super List<QuranEntity>> continuation);

    @Query("SELECT * FROM quran_entity WHERE content_uuid = :uuid")
    @Nullable
    Object queryQuranByUuid(@NotNull String str, @NotNull Continuation<? super QuranEntity> continuation);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(QuranEntity quranEntity);

    @Query("UPDATE quran_entity SET is_collection = :isCollection WHERE content_uuid = :uuid")
    @Nullable
    Object updateQuranCollectionStatus(@NotNull String str, boolean z, @NotNull Continuation<? super Integer> continuation);
}
