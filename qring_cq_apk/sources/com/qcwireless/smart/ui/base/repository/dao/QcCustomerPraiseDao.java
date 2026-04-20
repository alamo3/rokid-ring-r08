package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0019\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcCustomerPraiseDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomerPraiseEntity;", "getByDeviceAddressOrderedByTime", "", "deviceAddress", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertPraise", "", "element", "(Lcom/qcwireless/smart/ui/base/repository/entity/CustomerPraiseEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcCustomerPraiseDao extends BaseDao<CustomerPraiseEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(CustomerPraiseEntity customerPraiseEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<CustomerPraiseEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull CustomerPraiseEntity... customerPraiseEntityArr);

    @Query("SELECT * FROM customer_praise_entity WHERE device_address = :deviceAddress ORDER BY create_time DESC")
    @Nullable
    Object getByDeviceAddressOrderedByTime(@NotNull String str, @NotNull Continuation<? super List<CustomerPraiseEntity>> continuation);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(CustomerPraiseEntity customerPraiseEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<CustomerPraiseEntity> list);

    @Insert(onConflict = 1)
    @Nullable
    Object insertPraise(@NotNull CustomerPraiseEntity customerPraiseEntity, @NotNull Continuation<? super Long> continuation);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(CustomerPraiseEntity customerPraiseEntity);
}
