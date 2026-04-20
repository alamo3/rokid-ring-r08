package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.PayWatchFace;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH'J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\bH'J\"\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH'¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcMyPayDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/PayWatchFace;", "queryWatchFaceByHdNameAndUid", "", "uid", "", "hdVersion", "", "queryWatchFaceByOrderId", "orderId", "queryWatchFacePayStatus", "watchFaceName", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcMyPayDao extends BaseDao<PayWatchFace> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(PayWatchFace payWatchFace);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<PayWatchFace> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull PayWatchFace... payWatchFaceArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(PayWatchFace payWatchFace);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<PayWatchFace> list);

    @Query("select * from pay_watch_face where  hardware_version=:hdVersion and uid=:uid and pay_status=2 ")
    @Nullable
    List<PayWatchFace> queryWatchFaceByHdNameAndUid(long uid, @NotNull String hdVersion);

    @Query(" select * from pay_watch_face where google_order_id=:orderId")
    @Nullable
    PayWatchFace queryWatchFaceByOrderId(@NotNull String orderId);

    @Query("select * from pay_watch_face where hardware_version=:hdVersion and name=:watchFaceName and uid=:uid")
    @Nullable
    PayWatchFace queryWatchFacePayStatus(long uid, @NotNull String hdVersion, @NotNull String watchFaceName);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(PayWatchFace payWatchFace);
}
