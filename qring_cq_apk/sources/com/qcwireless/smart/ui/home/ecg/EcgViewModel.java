package com.qcwireless.smart.ui.home.ecg;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcEcgDao;
import com.qcwireless.smart.ui.base.repository.entity.QcEcgEntity;
import com.qcwireless.smart.ui.base.repository.entity.QcEcgModel;
import com.qcwireless.smart.ui.base.repository.healthy.EcgRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001MB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u0016J\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u001fJ!\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0017\u0010.\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R#\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0018000/8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u000f0/8\u0006¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020$008\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020$008\u0006¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\b?\u0010<R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020A0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00102R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020D0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u00102R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020A0G8F¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020D0G8F¢\u0006\u0006\u001a\u0004\bK\u0010I¨\u0006N"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/EcgViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/EcgRepository;", "ecgRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/EcgRepository;)V", "", "ecgType", "", "getEcgTypeStr", "(I)Ljava/lang/String;", "type", "", "queryEcgDataByType", "(I)V", "Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;", "entity", "insertEcgModel", "(Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;)V", "", "time", "queryEcgByUnixTime", "(J)V", "", "Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgModel;", "models", "deleteModels", "(Ljava/util/List;)V", "unixTime", "deleteByDeviceAndDate", "queryEcgData", "()V", "syncTodayData", "", "ecgData", "", "", "getEcgStats", "([F)Ljava/util/Map;", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/EcgRepository;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcEcgDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcEcgDao;", "getEcgDao", "()Lcom/qcwireless/smart/ui/base/repository/dao/QcEcgDao;", "ecgDao", "Landroidx/lifecycle/MutableLiveData;", "", "c", "Landroidx/lifecycle/MutableLiveData;", "getEctListDataLD", "()Landroidx/lifecycle/MutableLiveData;", "ectListDataLD", "d", "getEcgDetailLD", "ecgDetailLD", "e", "Ljava/util/List;", "getPoints", "()Ljava/util/List;", "points", "f", "getResultPoints", "resultPoints", "Lcom/qcwireless/smart/ui/home/ecg/EcgViewModel$EcgUI;", "g", "_uiState", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "h", "_deviceSetting", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getDeviceSetting", "deviceSetting", "EcgUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EcgViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final EcgRepository ecgRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcEcgDao ecgDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData ectListDataLD;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData ecgDetailLD;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List points;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List resultPoints;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final MutableLiveData _deviceSetting;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/EcgViewModel$EcgUI;", "", "", "hasData", "Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;", "model", "<init>", "(ZLcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;)V", "component1", "()Z", "component2", "()Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;", "copy", "(ZLcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;)Lcom/qcwireless/smart/ui/home/ecg/EcgViewModel$EcgUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getHasData", "b", "Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;", "getModel", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class EcgUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean hasData;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final QcEcgEntity model;

        public EcgUI(boolean z, @Nullable QcEcgEntity qcEcgEntity) {
            this.hasData = z;
            this.model = qcEcgEntity;
        }

        public static /* synthetic */ EcgUI copy$default(EcgUI ecgUI, boolean z, QcEcgEntity qcEcgEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                z = ecgUI.hasData;
            }
            if ((i & 2) != 0) {
                qcEcgEntity = ecgUI.model;
            }
            return ecgUI.copy(z, qcEcgEntity);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getHasData() {
            return this.hasData;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final QcEcgEntity getModel() {
            return this.model;
        }

        @NotNull
        public final EcgUI copy(boolean hasData, @Nullable QcEcgEntity model) {
            return new EcgUI(hasData, model);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EcgUI)) {
                return false;
            }
            EcgUI ecgUI = (EcgUI) other;
            return this.hasData == ecgUI.hasData && Intrinsics.areEqual(this.model, ecgUI.model);
        }

        public final boolean getHasData() {
            return this.hasData;
        }

        @Nullable
        public final QcEcgEntity getModel() {
            return this.model;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.hasData;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            QcEcgEntity qcEcgEntity = this.model;
            return i + (qcEcgEntity == null ? 0 : qcEcgEntity.hashCode());
        }

        @NotNull
        public String toString() {
            return "EcgUI(hasData=" + this.hasData + ", model=" + this.model + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.ecg.EcgViewModel$deleteByDeviceAndDate$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.ecg.EcgViewModel$deleteByDeviceAndDate$1", f = "EcgViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $unixTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$unixTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EcgViewModel.this.new AnonymousClass1(this.$unixTime, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            EcgViewModel.this.getEcgDao().deleteByDeviceAndDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), this.$unixTime);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.ecg.EcgViewModel$deleteModels$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.ecg.EcgViewModel$deleteModels$1", f = "EcgViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nEcgViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgViewModel.kt\ncom/qcwireless/smart/ui/home/ecg/EcgViewModel$deleteModels$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1863#2,2:165\n*S KotlinDebug\n*F\n+ 1 EcgViewModel.kt\ncom/qcwireless/smart/ui/home/ecg/EcgViewModel$deleteModels$1\n*L\n93#1:165,2\n*E\n"})
    public static final class C08891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<QcEcgModel> $models;
        int label;
        final /* synthetic */ EcgViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08891(List<QcEcgModel> list, EcgViewModel ecgViewModel, Continuation<? super C08891> continuation) {
            super(2, continuation);
            this.$models = list;
            this.this$0 = ecgViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C08891(this.$models, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<QcEcgModel> list = this.$models;
            EcgViewModel ecgViewModel = this.this$0;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ecgViewModel.getEcgDao().deleteByDeviceAndDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), ((QcEcgModel) it.next()).getUnixTime());
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08891) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.ecg.EcgViewModel$insertEcgModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.ecg.EcgViewModel$insertEcgModel$1", f = "EcgViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ QcEcgEntity $entity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08901(QcEcgEntity qcEcgEntity, Continuation<? super C08901> continuation) {
            super(2, continuation);
            this.$entity = qcEcgEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EcgViewModel.this.new C08901(this.$entity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            EcgViewModel.this.getEcgDao().insert(this.$entity);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08901) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.ecg.EcgViewModel$queryEcgByUnixTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.ecg.EcgViewModel$queryEcgByUnixTime$1", f = "EcgViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $time;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08911(long j, Continuation<? super C08911> continuation) {
            super(2, continuation);
            this.$time = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EcgViewModel.this.new C08911(this.$time, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QcEcgEntity qcEcgEntityQueryEcgByUnixTime = EcgViewModel.this.ecgRepository.queryEcgByUnixTime(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), this.$time);
            if (qcEcgEntityQueryEcgByUnixTime != null) {
                EcgViewModel.this.getEcgDetailLD().postValue(qcEcgEntityQueryEcgByUnixTime);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08911) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.ecg.EcgViewModel$queryEcgDataByType$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.ecg.EcgViewModel$queryEcgDataByType$1", f = "EcgViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nEcgViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgViewModel.kt\ncom/qcwireless/smart/ui/home/ecg/EcgViewModel$queryEcgDataByType$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1863#2,2:165\n*S KotlinDebug\n*F\n+ 1 EcgViewModel.kt\ncom/qcwireless/smart/ui/home/ecg/EcgViewModel$queryEcgDataByType$1\n*L\n57#1:165,2\n*E\n"})
    public static final class C08931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $type;
        int label;
        final /* synthetic */ EcgViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08931(int i, EcgViewModel ecgViewModel, Continuation<? super C08931> continuation) {
            super(2, continuation);
            this.$type = i;
            this.this$0 = ecgViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C08931(this.$type, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<QcEcgEntity> listQueryAllEcg = this.$type == -1 ? this.this$0.getEcgDao().queryAllEcg(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear()) : this.this$0.getEcgDao().queryEcgByType(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), this.$type);
            ArrayList arrayList = new ArrayList();
            if (listQueryAllEcg != null && !listQueryAllEcg.isEmpty()) {
                for (Iterator it = listQueryAllEcg.iterator(); it.hasNext(); it = it) {
                    QcEcgEntity qcEcgEntity = (QcEcgEntity) it.next();
                    arrayList.add(new QcEcgModel(qcEcgEntity.getDeviceAddress(), qcEcgEntity.getDateStr(), qcEcgEntity.getType(), qcEcgEntity.getDataList(), qcEcgEntity.getUnixTime(), qcEcgEntity.getAvgHeart(), false, false, 192, null));
                }
            }
            this.this$0.getEctListDataLD().postValue(arrayList);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08931) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public EcgViewModel(@NotNull EcgRepository ecgRepository) {
        Intrinsics.checkNotNullParameter(ecgRepository, "ecgRepository");
        this.ecgRepository = ecgRepository;
        this.ecgDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcEcgDao();
        this.ectListDataLD = new MutableLiveData();
        this.ecgDetailLD = new MutableLiveData();
        this.points = new ArrayList();
        this.resultPoints = new ArrayList();
        this._uiState = new MutableLiveData();
        this._deviceSetting = new MutableLiveData();
    }

    public final void deleteByDeviceAndDate(long unixTime) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(unixTime, null), 2, null);
    }

    public final void deleteModels(@NotNull List<QcEcgModel> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C08891(models, this, null), 2, null);
    }

    @NotNull
    public final LiveData<DeviceSetting> getDeviceSetting() {
        return this._deviceSetting;
    }

    @NotNull
    public final QcEcgDao getEcgDao() {
        return this.ecgDao;
    }

    @NotNull
    public final MutableLiveData<QcEcgEntity> getEcgDetailLD() {
        return this.ecgDetailLD;
    }

    @NotNull
    public final Map<String, Float> getEcgStats(@NotNull float[] ecgData) {
        Intrinsics.checkNotNullParameter(ecgData, "ecgData");
        float f = 2.0f;
        float f2 = -2.0f;
        float f3 = 0.0f;
        for (float f4 : ecgData) {
            if (f4 < f) {
                f = f4;
            }
            if (f4 > f2) {
                f2 = f4;
            }
            f3 += f4;
        }
        return MapsKt.mapOf(TuplesKt.to("min", Float.valueOf(f)), TuplesKt.to("max", Float.valueOf(f2)), TuplesKt.to("avg", Float.valueOf(f3 / ecgData.length)), TuplesKt.to("count", Float.valueOf(ecgData.length)));
    }

    @NotNull
    public final String getEcgTypeStr(int ecgType) {
        return ecgType != 1 ? ecgType != 2 ? ecgType != 3 ? ecgType != 4 ? GlobalKt.getString(R.string.ecg_text_5) : GlobalKt.getString(R.string.ecg_text_4) : GlobalKt.getString(R.string.ecg_text_3) : GlobalKt.getString(R.string.ecg_text_2) : GlobalKt.getString(R.string.ecg_text_1);
    }

    @NotNull
    public final MutableLiveData<List<QcEcgModel>> getEctListDataLD() {
        return this.ectListDataLD;
    }

    @NotNull
    public final List<Float> getPoints() {
        return this.points;
    }

    @NotNull
    public final List<Float> getResultPoints() {
        return this.resultPoints;
    }

    @NotNull
    public final LiveData<EcgUI> getUiState() {
        return this._uiState;
    }

    public final void insertEcgModel(@NotNull QcEcgEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C08901(entity, null), 2, null);
    }

    public final void queryEcgByUnixTime(long time) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C08911(time, null), 2, null);
    }

    public final void queryEcgData() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<EcgViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.ecg.EcgViewModel.queryEcgData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EcgViewModel ecgViewModel) {
                invoke2(ecgViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull EcgViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                QcEcgEntity qcEcgEntityQueryLastEcg = ktxRunOnBgSingle.ecgRepository.queryLastEcg(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
                if (qcEcgEntityQueryLastEcg == null) {
                    ktxRunOnBgSingle._uiState.postValue(new EcgUI(false, null));
                } else {
                    ktxRunOnBgSingle._uiState.postValue(new EcgUI(true, qcEcgEntityQueryLastEcg));
                }
            }
        });
    }

    public final void queryEcgDataByType(int type) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C08931(type, this, null), 2, null);
    }

    public final void syncTodayData() {
    }
}
