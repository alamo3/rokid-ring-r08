package com.qcwireless.smart.ui.base.repository.watchface;

import com.baidu.location.LocationConst;
import com.bumptech.glide.request.target.Target;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ImagesContract;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContextListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.event.WatchFaceDownloadProgressEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.bean.response.device.CustomDialResp;
import com.qcwireless.smart.ui.base.bean.response.watchface.WatchFaceResp;
import com.qcwireless.smart.ui.base.repository.dao.QcCustomFaceDao;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcDeviceSettingDao;
import com.qcwireless.smart.ui.base.repository.dao.QcWatchFaceDao;
import com.qcwireless.smart.ui.base.repository.entity.CustomFaceEntity;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.WatchFace;
import com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository;
import com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository;
import com.qcwireless.smart.ui.home.healthy.bean.WatchFaceVersionBean;
import com.qcwireless.smart.ui.plate.bean.DiyWatchFaceSettingBean;
import com.qcwireless.smart.ui.plate.bean.MarketWatchFaceBean;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 N2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u000bJ7\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\r\"\u0004\b\u0000\u0010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\r0\u00160\u00152\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00160\u00152\u0006\u0010\u0013\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\r2\u0006\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\u001e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\r2\u0006\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b%\u0010 J3\u0010*\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020'0\r2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000f¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\r¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020,2\u0006\u0010/\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u001e2\u0006\u00102\u001a\u00020,¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\u001e2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J#\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u00152\u0006\u00109\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b:\u0010\u001bJ'\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u00160\u00152\u0006\u0010\u0013\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b<\u0010\u001bJ)\u0010?\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020>\u0018\u00010\r0\u00152\u0006\u0010=\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b?\u0010\u001bJ\u001b\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b@\u0010AR\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "", "<init>", "()V", "", ImagesContract.URL, "fileName", "Lcom/liulishuo/okdownload/DownloadTask;", "createTask", "(Ljava/lang/String;Ljava/lang/String;)Lcom/liulishuo/okdownload/DownloadTask;", "tag", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/liulishuo/okdownload/DownloadTask;", "T", "", "source", "", "n", "averageAssign", "(Ljava/util/List;I)Ljava/util/List;", "hardwareVersion", "marketVersion", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceResp;", "getWatchFaceFromServer", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWatchFaceServiceVersion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "version", "", "downloadWatchFaceBinFile", "(Ljava/util/List;I)V", "Lcom/qcwireless/smart/ui/plate/bean/MarketWatchFaceBean;", "item", "downloadWatchFaceImageFileNotExists", "(Lcom/qcwireless/smart/ui/plate/bean/MarketWatchFaceBean;)V", "downloadWatchFaceImageFile", "bgUrl", "Lcom/qcwireless/smart/ui/base/bean/response/device/CustomDialResp$ElementUI;", "width", "height", "downloadCustomImage", "(Ljava/lang/String;Ljava/util/List;II)V", "Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "queryWatchFaceListByVersion", "()Ljava/util/List;", "name", "queryByName", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "bean", "updateWatchFaceBean", "(Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;)V", "Lcom/qcwireless/smart/ui/plate/bean/DiyWatchFaceSettingBean;", "watchFaceSettingBean", "saveWatchFaceSetting", "(Lcom/qcwireless/smart/ui/plate/bean/DiyWatchFaceSettingBean;)V", "mac", "getWatchFaceSetting", "Lcom/qcwireless/smart/ui/base/bean/response/device/CustomDialResp;", "getCustomWatchFaceParams", "address", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomFaceEntity;", "getCustomizeParamsFromLocal", "getCustomizeParamsFromLocalByType", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcWatchFaceDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcWatchFaceDao;", "watchFaceDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceSettingDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceSettingDao;", "qcDeviceSettingDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcCustomFaceDao;", "c", "Lcom/qcwireless/smart/ui/base/repository/dao/QcCustomFaceDao;", "qcCustomFaceDao", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchFaceRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFaceRepository.kt\ncom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,487:1\n49#2:488\n51#2:492\n46#3:489\n51#3:491\n105#4:490\n*S KotlinDebug\n*F\n+ 1 WatchFaceRepository.kt\ncom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository\n*L\n421#1:488\n421#1:492\n421#1:489\n421#1:491\n421#1:490\n*E\n"})
public final class WatchFaceRepository {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy e = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<WatchFaceRepository>() { // from class: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final WatchFaceRepository invoke() {
            return new WatchFaceRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcWatchFaceDao watchFaceDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcDeviceSettingDao qcDeviceSettingDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final QcCustomFaceDao qcCustomFaceDao;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WatchFaceRepository getGetInstance() {
            return (WatchFaceRepository) WatchFaceRepository.e.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/CustomDialResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$2", f = "WatchFaceRepository.kt", i = {1, 2}, l = {441, 445, 446, 448}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super WatchFaceState<CustomDialResp>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hardwareVersion;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "version", "Lcom/qcwireless/smart/ui/base/bean/response/device/CustomDialResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$2$1", f = "WatchFaceRepository.kt", i = {}, l = {447}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, CustomDialResp, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<WatchFaceState<CustomDialResp>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super WatchFaceState<CustomDialResp>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CustomDialResp customDialResp = (CustomDialResp) this.L$0;
                    FlowCollector<WatchFaceState<CustomDialResp>> flowCollector = this.$$this$flow;
                    WatchFaceState<CustomDialResp> watchFaceState = new WatchFaceState<>(customDialResp, 0);
                    this.label = 1;
                    if (flowCollector.emit(watchFaceState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.a;
            }

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull CustomDialResp customDialResp, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = customDialResp;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$2$2", f = "WatchFaceRepository.kt", i = {}, l = {449}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01092 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<WatchFaceState<CustomDialResp>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01092(FlowCollector<? super WatchFaceState<CustomDialResp>> flowCollector, Continuation<? super C01092> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<WatchFaceState<CustomDialResp>> flowCollector = this.$$this$flow;
                    WatchFaceState<CustomDialResp> watchFaceState = new WatchFaceState<>(null, i2, 1, null);
                    this.label = 1;
                    if (flowCollector.emit(watchFaceState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.a;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01092 c01092 = new C01092(this.$$this$flow, continuation);
                c01092.I$0 = i;
                return c01092.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$hardwareVersion = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$hardwareVersion, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0083 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L39
                if (r1 == r5) goto L35
                if (r1 == r4) goto L2d
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L1a
                goto L99
            L1a:
                r10 = move-exception
                goto L96
            L1d:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L25:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L1a
                goto L84
            L2d:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L1a
                goto L72
            L35:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L58
            L39:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.String r1 = r9.$hardwareVersion
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)
                if (r1 == 0) goto L5b
                com.qcwireless.smart.ui.base.repository.watchface.WatchFaceState r1 = new com.qcwireless.smart.ui.base.repository.watchface.WatchFaceState
                r2 = -10001(0xffffffffffffd8ef, float:NaN)
                r1.<init>(r6, r2, r5, r6)
                r9.label = r5
                java.lang.Object r10 = r10.emit(r1, r9)
                if (r10 != r0) goto L58
                return r0
            L58:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            L5b:
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L1a
                r7 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r7, r5, r6)     // Catch: java.lang.Exception -> L1a
                java.lang.String r5 = r9.$hardwareVersion     // Catch: java.lang.Exception -> L1a
                r9.L$0 = r10     // Catch: java.lang.Exception -> L1a
                r9.label = r4     // Catch: java.lang.Exception -> L1a
                java.lang.Object r1 = r1.getWatchFaceDialParameters(r5, r9)     // Catch: java.lang.Exception -> L1a
                if (r1 != r0) goto L6f
                return r0
            L6f:
                r8 = r1
                r1 = r10
                r10 = r8
            L72:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$2$1 r4 = new com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$2$1     // Catch: java.lang.Exception -> L1a
                r4.<init>(r1, r6)     // Catch: java.lang.Exception -> L1a
                r9.L$0 = r1     // Catch: java.lang.Exception -> L1a
                r9.label = r3     // Catch: java.lang.Exception -> L1a
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r10, r4, r9)     // Catch: java.lang.Exception -> L1a
                if (r10 != r0) goto L84
                return r0
            L84:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$2$2 r3 = new com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$2$2     // Catch: java.lang.Exception -> L1a
                r3.<init>(r1, r6)     // Catch: java.lang.Exception -> L1a
                r9.L$0 = r6     // Catch: java.lang.Exception -> L1a
                r9.label = r2     // Catch: java.lang.Exception -> L1a
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r10, r3, r9)     // Catch: java.lang.Exception -> L1a
                if (r10 != r0) goto L99
                return r0
            L96:
                r10.printStackTrace()
            L99:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super WatchFaceState<CustomDialResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/CustomDialResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$3", f = "WatchFaceRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super WatchFaceState<CustomDialResp>>, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super WatchFaceState<CustomDialResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/CustomDialResp;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomWatchFaceParams$4", f = "WatchFaceRepository.kt", i = {}, l = {457}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super WatchFaceState<CustomDialResp>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                WatchFaceState watchFaceState = new WatchFaceState(null, -11111, 1, null);
                this.label = 1;
                if (flowCollector.emit(watchFaceState, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super WatchFaceState<CustomDialResp>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocal$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomFaceEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocal$2", f = "WatchFaceRepository.kt", i = {}, l = {462}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06382 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends CustomFaceEntity>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $address;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06382(String str, Continuation<? super C06382> continuation) {
            super(2, continuation);
            this.$address = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06382 c06382 = WatchFaceRepository.this.new C06382(this.$address, continuation);
            c06382.L$0 = obj;
            return c06382;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CustomFaceEntity>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<CustomFaceEntity>>) flowCollector, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                List<CustomFaceEntity> listQueryWatchFaceList = WatchFaceRepository.this.qcCustomFaceDao.queryWatchFaceList(this.$address);
                this.label = 1;
                if (flowCollector.emit(listQueryWatchFaceList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super List<CustomFaceEntity>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06382) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocal$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomFaceEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocal$3", f = "WatchFaceRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06393 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends CustomFaceEntity>>, Continuation<? super Unit>, Object> {
        int label;

        public C06393(Continuation<? super C06393> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06393(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CustomFaceEntity>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<CustomFaceEntity>>) flowCollector, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super List<CustomFaceEntity>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06393) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocal$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomFaceEntity;", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocal$4", f = "WatchFaceRepository.kt", i = {}, l = {467}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06404 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CustomFaceEntity>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C06404(Continuation<? super C06404> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CustomFaceEntity>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<CustomFaceEntity>>) flowCollector, th, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                ((Throwable) this.L$1).printStackTrace();
                ArrayList arrayList = new ArrayList();
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(arrayList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super List<CustomFaceEntity>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C06404 c06404 = new C06404(continuation);
            c06404.L$0 = flowCollector;
            c06404.L$1 = th;
            return c06404.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocalByType$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomFaceEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocalByType$2", f = "WatchFaceRepository.kt", i = {}, l = {472}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06412 extends SuspendLambda implements Function2<FlowCollector<? super CustomFaceEntity>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C06412(Continuation<? super C06412> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06412 c06412 = WatchFaceRepository.this.new C06412(continuation);
            c06412.L$0 = obj;
            return c06412;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                CustomFaceEntity customFaceEntityQueryWatchFaceCustom = WatchFaceRepository.this.qcCustomFaceDao.queryWatchFaceCustom(UserConfig.INSTANCE.getInstance().getHwVersion());
                this.label = 1;
                if (flowCollector.emit(customFaceEntityQueryWatchFaceCustom, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super CustomFaceEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06412) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocalByType$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomFaceEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocalByType$3", f = "WatchFaceRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06423 extends SuspendLambda implements Function2<FlowCollector<? super CustomFaceEntity>, Continuation<? super Unit>, Object> {
        int label;

        public C06423(Continuation<? super C06423> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06423(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super CustomFaceEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06423) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocalByType$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomFaceEntity;", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getCustomizeParamsFromLocalByType$4", f = "WatchFaceRepository.kt", i = {}, l = {477}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06434 extends SuspendLambda implements Function3<FlowCollector<? super CustomFaceEntity>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C06434(Continuation<? super C06434> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                ((Throwable) this.L$1).printStackTrace();
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super CustomFaceEntity> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C06434 c06434 = new C06434(continuation);
            c06434.L$0 = flowCollector;
            c06434.L$1 = th;
            return c06434.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$2", f = "WatchFaceRepository.kt", i = {1, 2}, l = {57, 61, 61, 92}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C06442 extends SuspendLambda implements Function2<FlowCollector<? super WatchFaceState<List<? extends WatchFaceResp>>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hardwareVersion;
        final /* synthetic */ int $marketVersion;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ WatchFaceRepository this$0;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "watchFaceResp", "", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$2$1", f = "WatchFaceRepository.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends WatchFaceResp>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<WatchFaceState<List<WatchFaceResp>>> $$this$flow;
            final /* synthetic */ String $hardwareVersion;
            final /* synthetic */ int $marketVersion;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ WatchFaceRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(int i, WatchFaceRepository watchFaceRepository, String str, FlowCollector<? super WatchFaceState<List<WatchFaceResp>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$marketVersion = i;
                this.this$0 = watchFaceRepository;
                this.$hardwareVersion = str;
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends WatchFaceResp> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<WatchFaceResp>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                WatchFace watchFace;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<WatchFaceResp> list = (List) this.L$0;
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    companion.getInstance().setServerMarketSize(list.size());
                    companion.getInstance().save();
                    for (WatchFaceResp watchFaceResp : list) {
                        WatchFace watchFace2 = new WatchFace(watchFaceResp.getName(), watchFaceResp.getHardwareVersion(), watchFaceResp.getPreImageUrl(), watchFaceResp.getBinUrl(), watchFaceResp.getPrice(), 0, watchFaceResp.getWatchDesc(), "", "", this.$marketVersion, watchFaceResp.getTypeId());
                        WatchFace watchFaceQueryWatchFaceByNameAndHdVersion = this.this$0.watchFaceDao.queryWatchFaceByNameAndHdVersion(watchFace2.getName(), this.$hardwareVersion);
                        if (watchFaceQueryWatchFaceByNameAndHdVersion == null || watchFaceQueryWatchFaceByNameAndHdVersion.getLocalImageUrl().length() <= 0 || watchFaceQueryWatchFaceByNameAndHdVersion.getLocalBinUrl().length() <= 0) {
                            FileUtils fileUtils = FileUtils.a;
                            File watchFaceDirFile = fileUtils.getWatchFaceDirFile();
                            if (fileUtils.fileExists(watchFaceDirFile.getAbsolutePath() + "/" + watchFaceResp.getName())) {
                                watchFace = watchFace2;
                                watchFace.setLocalBinUrl(watchFaceDirFile.getAbsolutePath() + "/" + watchFaceResp.getName());
                            } else {
                                watchFace = watchFace2;
                            }
                            this.this$0.watchFaceDao.insert(watchFace);
                        } else {
                            watchFaceQueryWatchFaceByNameAndHdVersion.setMarketVersion(this.$marketVersion);
                            this.this$0.watchFaceDao.insert(watchFaceQueryWatchFaceByNameAndHdVersion);
                        }
                    }
                    FlowCollector<WatchFaceState<List<WatchFaceResp>>> flowCollector = this.$$this$flow;
                    WatchFaceState<List<WatchFaceResp>> watchFaceState = new WatchFaceState<>(list, 0);
                    this.label = 1;
                    if (flowCollector.emit(watchFaceState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.a;
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<WatchFaceResp> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$marketVersion, this.this$0, this.$hardwareVersion, this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$2$2", f = "WatchFaceRepository.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01102 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<WatchFaceState<List<WatchFaceResp>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01102(FlowCollector<? super WatchFaceState<List<WatchFaceResp>>> flowCollector, Continuation<? super C01102> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<WatchFaceState<List<WatchFaceResp>>> flowCollector = this.$$this$flow;
                    WatchFaceState<List<WatchFaceResp>> watchFaceState = new WatchFaceState<>(null, i2, 1, null);
                    this.label = 1;
                    if (flowCollector.emit(watchFaceState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.a;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01102 c01102 = new C01102(this.$$this$flow, continuation);
                c01102.I$0 = i;
                return c01102.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06442(String str, int i, WatchFaceRepository watchFaceRepository, Continuation<? super C06442> continuation) {
            super(2, continuation);
            this.$hardwareVersion = str;
            this.$marketVersion = i;
            this.this$0 = watchFaceRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06442 c06442 = new C06442(this.$hardwareVersion, this.$marketVersion, this.this$0, continuation);
            c06442.L$0 = obj;
            return c06442;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super WatchFaceState<List<? extends WatchFaceResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super WatchFaceState<List<WatchFaceResp>>>) flowCollector, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x008c A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) throws java.lang.Throwable {
            /*
                r14 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r14.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L39
                if (r1 == r5) goto L35
                if (r1 == r4) goto L2d
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L1a
                goto La2
            L1a:
                r15 = move-exception
                goto L9f
            L1d:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L25:
                java.lang.Object r1 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L1a
                goto L8d
            L2d:
                java.lang.Object r1 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L1a
                goto L72
            L35:
                kotlin.ResultKt.throwOnFailure(r15)
                goto L58
            L39:
                kotlin.ResultKt.throwOnFailure(r15)
                java.lang.Object r15 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r15 = (kotlinx.coroutines.flow.FlowCollector) r15
                java.lang.String r1 = r14.$hardwareVersion
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)
                if (r1 == 0) goto L5b
                com.qcwireless.smart.ui.base.repository.watchface.WatchFaceState r1 = new com.qcwireless.smart.ui.base.repository.watchface.WatchFaceState
                r2 = -10001(0xffffffffffffd8ef, float:NaN)
                r1.<init>(r6, r2, r5, r6)
                r14.label = r5
                java.lang.Object r15 = r15.emit(r1, r14)
                if (r15 != r0) goto L58
                return r0
            L58:
                kotlin.Unit r15 = kotlin.Unit.a
                return r15
            L5b:
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L1a
                r7 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r7, r5, r6)     // Catch: java.lang.Exception -> L1a
                java.lang.String r5 = r14.$hardwareVersion     // Catch: java.lang.Exception -> L1a
                r14.L$0 = r15     // Catch: java.lang.Exception -> L1a
                r14.label = r4     // Catch: java.lang.Exception -> L1a
                java.lang.Object r1 = r1.getWatchFace(r5, r14)     // Catch: java.lang.Exception -> L1a
                if (r1 != r0) goto L6f
                return r0
            L6f:
                r13 = r1
                r1 = r15
                r15 = r13
            L72:
                com.qcwireless.smart.ui.base.api.QcResponse r15 = (com.qcwireless.smart.ui.base.api.QcResponse) r15     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$2$1 r4 = new com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$2$1     // Catch: java.lang.Exception -> L1a
                int r8 = r14.$marketVersion     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository r9 = r14.this$0     // Catch: java.lang.Exception -> L1a
                java.lang.String r10 = r14.$hardwareVersion     // Catch: java.lang.Exception -> L1a
                r12 = 0
                r7 = r4
                r11 = r1
                r7.<init>(r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L1a
                r14.L$0 = r1     // Catch: java.lang.Exception -> L1a
                r14.label = r3     // Catch: java.lang.Exception -> L1a
                java.lang.Object r15 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r15, r4, r14)     // Catch: java.lang.Exception -> L1a
                if (r15 != r0) goto L8d
                return r0
            L8d:
                com.qcwireless.smart.ui.base.api.QcResponse r15 = (com.qcwireless.smart.ui.base.api.QcResponse) r15     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$2$2 r3 = new com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$2$2     // Catch: java.lang.Exception -> L1a
                r3.<init>(r1, r6)     // Catch: java.lang.Exception -> L1a
                r14.L$0 = r6     // Catch: java.lang.Exception -> L1a
                r14.label = r2     // Catch: java.lang.Exception -> L1a
                java.lang.Object r15 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r15, r3, r14)     // Catch: java.lang.Exception -> L1a
                if (r15 != r0) goto La2
                return r0
            L9f:
                r15.printStackTrace()
            La2:
                kotlin.Unit r15 = kotlin.Unit.a
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository.C06442.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super WatchFaceState<List<WatchFaceResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06442) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$3", f = "WatchFaceRepository.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06453 extends SuspendLambda implements Function2<FlowCollector<? super WatchFaceState<List<? extends WatchFaceResp>>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C06453(Continuation<? super C06453> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06453 c06453 = new C06453(continuation);
            c06453.L$0 = obj;
            return c06453;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super WatchFaceState<List<? extends WatchFaceResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super WatchFaceState<List<WatchFaceResp>>>) flowCollector, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                WatchFaceState watchFaceState = new WatchFaceState(null, 0, 3, null);
                this.label = 1;
                if (flowCollector.emit(watchFaceState, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super WatchFaceState<List<WatchFaceResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06453) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceResp;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceFromServer$4", f = "WatchFaceRepository.kt", i = {}, l = {LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06464 extends SuspendLambda implements Function3<FlowCollector<? super WatchFaceState<List<? extends WatchFaceResp>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C06464(Continuation<? super C06464> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super WatchFaceState<List<? extends WatchFaceResp>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super WatchFaceState<List<WatchFaceResp>>>) flowCollector, th, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                WatchFaceState watchFaceState = new WatchFaceState(null, -11111, 1, null);
                this.label = 1;
                if (flowCollector.emit(watchFaceState, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super WatchFaceState<List<WatchFaceResp>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C06464 c06464 = new C06464(continuation);
            c06464.L$0 = flowCollector;
            return c06464.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$2", f = "WatchFaceRepository.kt", i = {1, 2}, l = {108, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA, 114}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C06472 extends SuspendLambda implements Function2<FlowCollector<? super WatchFaceState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hardwareVersion;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "version", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$2$1", f = "WatchFaceRepository.kt", i = {}, l = {LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<WatchFaceState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super WatchFaceState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) this.L$0;
                    FlowCollector<WatchFaceState<String>> flowCollector = this.$$this$flow;
                    WatchFaceState<String> watchFaceState = new WatchFaceState<>(str, 0);
                    this.label = 1;
                    if (flowCollector.emit(watchFaceState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.a;
            }

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$2$2", f = "WatchFaceRepository.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01112 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<WatchFaceState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01112(FlowCollector<? super WatchFaceState<String>> flowCollector, Continuation<? super C01112> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<WatchFaceState<String>> flowCollector = this.$$this$flow;
                    WatchFaceState<String> watchFaceState = new WatchFaceState<>(null, i2, 1, null);
                    this.label = 1;
                    if (flowCollector.emit(watchFaceState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.a;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01112 c01112 = new C01112(this.$$this$flow, continuation);
                c01112.I$0 = i;
                return c01112.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06472(String str, Continuation<? super C06472> continuation) {
            super(2, continuation);
            this.$hardwareVersion = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06472 c06472 = new C06472(this.$hardwareVersion, continuation);
            c06472.L$0 = obj;
            return c06472;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0083 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L39
                if (r1 == r5) goto L35
                if (r1 == r4) goto L2d
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L1a
                goto L99
            L1a:
                r10 = move-exception
                goto L96
            L1d:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L25:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L1a
                goto L84
            L2d:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L1a
                goto L72
            L35:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L58
            L39:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.String r1 = r9.$hardwareVersion
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)
                if (r1 == 0) goto L5b
                com.qcwireless.smart.ui.base.repository.watchface.WatchFaceState r1 = new com.qcwireless.smart.ui.base.repository.watchface.WatchFaceState
                r2 = -10001(0xffffffffffffd8ef, float:NaN)
                r1.<init>(r6, r2, r5, r6)
                r9.label = r5
                java.lang.Object r10 = r10.emit(r1, r9)
                if (r10 != r0) goto L58
                return r0
            L58:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            L5b:
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L1a
                r7 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r7, r5, r6)     // Catch: java.lang.Exception -> L1a
                java.lang.String r5 = r9.$hardwareVersion     // Catch: java.lang.Exception -> L1a
                r9.L$0 = r10     // Catch: java.lang.Exception -> L1a
                r9.label = r4     // Catch: java.lang.Exception -> L1a
                java.lang.Object r1 = r1.getWatchFaceVersion(r5, r9)     // Catch: java.lang.Exception -> L1a
                if (r1 != r0) goto L6f
                return r0
            L6f:
                r8 = r1
                r1 = r10
                r10 = r8
            L72:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$2$1 r4 = new com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$2$1     // Catch: java.lang.Exception -> L1a
                r4.<init>(r1, r6)     // Catch: java.lang.Exception -> L1a
                r9.L$0 = r1     // Catch: java.lang.Exception -> L1a
                r9.label = r3     // Catch: java.lang.Exception -> L1a
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r10, r4, r9)     // Catch: java.lang.Exception -> L1a
                if (r10 != r0) goto L84
                return r0
            L84:
                com.qcwireless.smart.ui.base.api.QcResponse r10 = (com.qcwireless.smart.ui.base.api.QcResponse) r10     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$2$2 r3 = new com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$2$2     // Catch: java.lang.Exception -> L1a
                r3.<init>(r1, r6)     // Catch: java.lang.Exception -> L1a
                r9.L$0 = r6     // Catch: java.lang.Exception -> L1a
                r9.label = r2     // Catch: java.lang.Exception -> L1a
                java.lang.Object r10 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r10, r3, r9)     // Catch: java.lang.Exception -> L1a
                if (r10 != r0) goto L99
                return r0
            L96:
                r10.printStackTrace()
            L99:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository.C06472.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super WatchFaceState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06472) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$3", f = "WatchFaceRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06483 extends SuspendLambda implements Function2<FlowCollector<? super WatchFaceState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public C06483(Continuation<? super C06483> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06483(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super WatchFaceState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06483) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceServiceVersion$4", f = "WatchFaceRepository.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06494 extends SuspendLambda implements Function3<FlowCollector<? super WatchFaceState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C06494(Continuation<? super C06494> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                WatchFaceState watchFaceState = new WatchFaceState(null, -11111, 1, null);
                this.label = 1;
                if (flowCollector.emit(watchFaceState, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super WatchFaceState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C06494 c06494 = new C06494(continuation);
            c06494.L$0 = flowCollector;
            return c06494.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$2", f = "WatchFaceRepository.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06502 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06502(String str, Continuation<? super C06502> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06502 c06502 = WatchFaceRepository.this.new C06502(this.$mac, continuation);
            c06502.L$0 = obj;
            return c06502;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = WatchFaceRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.DiyWatchFaceSetting");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06502) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/plate/bean/DiyWatchFaceSettingBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$4", f = "WatchFaceRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06514 extends SuspendLambda implements Function2<FlowCollector<? super DiyWatchFaceSettingBean>, Continuation<? super Unit>, Object> {
        int label;

        public C06514(Continuation<? super C06514> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C06514(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super DiyWatchFaceSettingBean> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06514) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/plate/bean/DiyWatchFaceSettingBean;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$5", f = "WatchFaceRepository.kt", i = {}, l = {434}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass5 extends SuspendLambda implements Function3<FlowCollector<? super DiyWatchFaceSettingBean>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(String str, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                final WatchFaceRepository watchFaceRepository = WatchFaceRepository.this;
                final String str = this.$mac;
                ThreadExtKt.ktxRunOnBgSingle(flowCollector, new Function1<FlowCollector<? super DiyWatchFaceSettingBean>, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository.getWatchFaceSetting.5.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FlowCollector<? super DiyWatchFaceSettingBean> flowCollector2) {
                        invoke2(flowCollector2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FlowCollector<? super DiyWatchFaceSettingBean> ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        watchFaceRepository.qcDeviceSettingDao.insert(new DeviceSettingEntity(str, "com.qcwxkjvip.DiyWatchFaceSetting", MoshiUtilsKt.toJson(new DiyWatchFaceSettingBean(0, 0, 0, 0, 0, 0, null, null, null, 0, 0, null, null, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, 0, 0, 0, 0, null, null, 0, -1, 255, null))));
                    }
                });
                DiyWatchFaceSettingBean diyWatchFaceSettingBean = new DiyWatchFaceSettingBean(0, 0, 0, 0, 0, 0, null, null, null, 0, 0, null, null, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, 0, 0, 0, 0, null, null, 0, -1, 255, null);
                this.label = 1;
                if (flowCollector.emit(diyWatchFaceSettingBean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super DiyWatchFaceSettingBean> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass5 anonymousClass5 = WatchFaceRepository.this.new AnonymousClass5(this.$mac, continuation);
            anonymousClass5.L$0 = flowCollector;
            return anonymousClass5.invokeSuspend(Unit.a);
        }
    }

    public WatchFaceRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.watchFaceDao = companion.getDatabase(companion2.getCONTEXT()).qcWatchFaceDao();
        this.qcDeviceSettingDao = companion.getDatabase(companion2.getCONTEXT()).qcDeviceSettingDao();
        this.qcCustomFaceDao = companion.getDatabase(companion2.getCONTEXT()).qcCustomFaceDao();
    }

    private final <T> List<List<T>> averageAssign(List<? extends T> source, int n) {
        List<? extends T> listSubList;
        ArrayList arrayList = new ArrayList();
        int size = source.size() % n;
        int size2 = source.size() / n;
        int i = 0;
        for (int i2 = 0; i2 < n; i2++) {
            if (size > 0) {
                listSubList = source.subList((i2 * size2) + i, ((i2 + 1) * size2) + i + 1);
                size--;
                i++;
            } else {
                listSubList = source.subList((i2 * size2) + i, ((i2 + 1) * size2) + i);
            }
            arrayList.add(listSubList);
        }
        return arrayList;
    }

    private final DownloadTask createTask(String url, String fileName) {
        DownloadTask downloadTaskBuild = new DownloadTask.Builder(url, FileUtils.a.getCustomDialDirFile()).setFilename(fileName).setMinIntervalMillisCallbackProcess(64).setPriority(10).setPassIfAlreadyCompleted(false).setReadBufferSize(8192).build();
        Intrinsics.checkNotNullExpressionValue(downloadTaskBuild, "build(...)");
        return downloadTaskBuild;
    }

    public final void downloadCustomImage(@NotNull final String bgUrl, @NotNull List<CustomDialResp.ElementUI> list, final int width, final int height) {
        Intrinsics.checkNotNullParameter(bgUrl, "bgUrl");
        Intrinsics.checkNotNullParameter(list, "list");
        DownloadContext.QueueSet queueSet = new DownloadContext.QueueSet();
        final File customDialDirFile = FileUtils.a.getCustomDialDirFile();
        queueSet.setParentPathFile(customDialDirFile);
        queueSet.setMinIntervalMillisCallbackProcess(1000);
        DownloadContext.Builder builderCommit = queueSet.commit();
        for (CustomDialResp.ElementUI elementUI : list) {
            String strValueOf = String.valueOf(elementUI.getType());
            if (elementUI.getImageUrl().length() != 0) {
                UserConfig.Companion companion = UserConfig.INSTANCE;
                String str = companion.getInstance().getHwVersion() + "_" + strValueOf + ".png";
                if (!FileUtils.a.fileExists(customDialDirFile.getAbsolutePath() + "/" + str)) {
                    builderCommit.bindSetTask(createTask(elementUI.getImageUrl(), str));
                }
                this.qcCustomFaceDao.insert(new CustomFaceEntity(companion.getInstance().getDeviceAddressNoClear(), companion.getInstance().getHwVersion(), elementUI.getType(), elementUI.getX(), elementUI.getY(), elementUI.getImageUrl(), customDialDirFile.getAbsolutePath() + "/" + str));
            }
        }
        final String str2 = UserConfig.INSTANCE.getInstance().getHwVersion() + "_bg.png";
        if (!FileUtils.a.fileExists(customDialDirFile.getAbsolutePath() + "/" + str2)) {
            builderCommit.bindSetTask(createTask(bgUrl, str2));
        }
        builderCommit.setListener(new DownloadContextListener() { // from class: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository.downloadCustomImage.1
            @Override // com.liulishuo.okdownload.DownloadContextListener
            public void queueEnd(@NotNull DownloadContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                XLog.i("--------end");
                final int i = width;
                final int i2 = height;
                final String str3 = bgUrl;
                final File file = customDialDirFile;
                final String str4 = str2;
                final WatchFaceRepository watchFaceRepository = this;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<AnonymousClass1, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$downloadCustomImage$1$queueEnd$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(WatchFaceRepository.AnonymousClass1 anonymousClass1) {
                        invoke2(anonymousClass1);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull WatchFaceRepository.AnonymousClass1 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        UserConfig.Companion companion2 = UserConfig.INSTANCE;
                        watchFaceRepository.qcCustomFaceDao.insert(new CustomFaceEntity(companion2.getInstance().getDeviceAddressNoClear(), companion2.getInstance().getHwVersion(), 666, i, i2, str3, file.getAbsolutePath() + "/" + str4));
                    }
                });
            }

            @Override // com.liulishuo.okdownload.DownloadContextListener
            public void taskEnd(@NotNull DownloadContext context, @NotNull DownloadTask task, @NotNull EndCause cause, @Nullable Exception realCause, int remainCount) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(task, "task");
                Intrinsics.checkNotNullParameter(cause, "cause");
            }
        });
        builderCommit.build().startOnParallel(new QueueDiyImageListener());
    }

    public final void downloadWatchFaceBinFile(@NotNull List<WatchFaceResp> list, int version) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public final void downloadWatchFaceImageFile(@NotNull List<WatchFaceResp> list, final int version) {
        Intrinsics.checkNotNullParameter(list, "list");
        int size = list.size() / 10;
        int i = 1;
        if (size == 0) {
            size = 1;
        }
        List<List> listAverageAssign = averageAssign(list, size);
        final int size2 = listAverageAssign.size();
        final Ref.IntRef intRef = new Ref.IntRef();
        for (List<WatchFaceResp> list2 : listAverageAssign) {
            DownloadContext.QueueSet queueSet = new DownloadContext.QueueSet();
            File watchFaceDirFile = FileUtils.a.getWatchFaceDirFile();
            queueSet.setParentPathFile(watchFaceDirFile);
            queueSet.setMinIntervalMillisCallbackProcess(1000);
            DownloadContext.Builder builderCommit = queueSet.commit();
            for (WatchFaceResp watchFaceResp : list2) {
                String name = watchFaceResp.getName();
                String preImageUrl = watchFaceResp.getPreImageUrl();
                char[] cArr = new char[i];
                cArr[0] = '.';
                List listSplit$default = StringsKt.split$default((CharSequence) preImageUrl, cArr, false, 0, 6, (Object) null);
                String str = (String) listSplit$default.get(listSplit$default.size() - i);
                char[] cArr2 = new char[i];
                cArr2[0] = '.';
                String str2 = StringsKt.split$default((CharSequence) name, cArr2, false, 0, 6, (Object) null).get(0) + "." + str;
                if (FileUtils.a.fileExists(watchFaceDirFile.getAbsolutePath() + "/" + str2)) {
                    WatchFace watchFaceQueryWatchFaceByNameAndHdVersion = this.watchFaceDao.queryWatchFaceByNameAndHdVersion(watchFaceResp.getName(), UserConfig.INSTANCE.getInstance().getHwVersion());
                    if (watchFaceQueryWatchFaceByNameAndHdVersion != null) {
                        watchFaceQueryWatchFaceByNameAndHdVersion.setLocalImageUrl(watchFaceDirFile.getAbsolutePath() + "/" + str2);
                        watchFaceQueryWatchFaceByNameAndHdVersion.setMarketVersion(version);
                        this.watchFaceDao.insert(watchFaceQueryWatchFaceByNameAndHdVersion);
                    }
                } else {
                    builderCommit.bindSetTask(createTask(watchFaceResp.getPreImageUrl(), str2, name));
                }
                i = 1;
            }
            builderCommit.setListener(new DownloadContextListener() { // from class: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository.downloadWatchFaceImageFile.1
                @Override // com.liulishuo.okdownload.DownloadContextListener
                public void queueEnd(@NotNull DownloadContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Ref.IntRef intRef2 = intRef;
                    int i2 = intRef2.element + 1;
                    intRef2.element = i2;
                    if (i2 >= size2) {
                        XLog.i("------------1000");
                        QCApplication.INSTANCE.getGetInstance().setDownloadWatchFace(false);
                        XLog.i("-----------图片下载完");
                        EventBus.getDefault().post(new WatchFaceDownloadProgressEvent(50));
                        HealthyRepository.INSTANCE.getGetInstance().saveWatchFaceVersion(new WatchFaceVersionBean(UserConfig.INSTANCE.getInstance().getHwVersion(), String.valueOf(version)));
                    }
                }

                @Override // com.liulishuo.okdownload.DownloadContextListener
                public void taskEnd(@NotNull DownloadContext context, @NotNull DownloadTask task, @NotNull EndCause cause, @Nullable Exception realCause, int remainCount) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(task, "task");
                    Intrinsics.checkNotNullParameter(cause, "cause");
                }
            });
            builderCommit.build().startOnParallel(new QueueImageListener());
            i = 1;
        }
    }

    public final void downloadWatchFaceImageFileNotExists(@NotNull MarketWatchFaceBean item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FileUtils fileUtils = FileUtils.a;
        File watchFaceDirFile = fileUtils.getWatchFaceDirFile();
        String name = item.getWatchFace().getName();
        List listSplit$default = StringsKt.split$default((CharSequence) name, new char[]{'.'}, false, 0, 6, (Object) null);
        String str = (String) listSplit$default.get(listSplit$default.size() - 1);
        String str2 = StringsKt.split$default((CharSequence) name, new char[]{'.'}, false, 0, 6, (Object) null).get(0) + "." + str;
        if (fileUtils.fileExists(watchFaceDirFile.getAbsolutePath() + "/" + str2)) {
            fileUtils.deleteFile(watchFaceDirFile.getAbsolutePath() + "/" + str2);
        }
        createTask(item.getWatchFace().getPreImageUrl(), str2, name).enqueue(new DownloadAImageListener());
    }

    @Nullable
    public final Object getCustomWatchFaceParams(@NotNull String str, @NotNull Continuation<? super Flow<WatchFaceState<CustomDialResp>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(str, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null));
    }

    @Nullable
    public final Object getCustomizeParamsFromLocal(@NotNull String str, @NotNull Continuation<? super Flow<? extends List<CustomFaceEntity>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C06382(str, null)), new C06393(null)), Dispatchers.getIO()), new C06404(null));
    }

    @Nullable
    public final Object getCustomizeParamsFromLocalByType(@NotNull Continuation<? super Flow<CustomFaceEntity>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C06412(null)), new C06423(null)), Dispatchers.getIO()), new C06434(null));
    }

    @Nullable
    public final Object getWatchFaceFromServer(@NotNull String str, int i, @NotNull Continuation<? super Flow<WatchFaceState<List<WatchFaceResp>>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C06442(str, i, this, null)), new C06453(null)), Dispatchers.getIO()), new C06464(null));
    }

    @Nullable
    public final Object getWatchFaceServiceVersion(@NotNull String str, @NotNull Continuation<? super Flow<WatchFaceState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C06472(str, null)), new C06483(null)), Dispatchers.getIO()), new C06494(null));
    }

    @Nullable
    public final Object getWatchFaceSetting(@NotNull String str, @NotNull Continuation<? super Flow<DiyWatchFaceSettingBean>> continuation) {
        final Flow flow = FlowKt.flow(new C06502(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<DiyWatchFaceSettingBean>() { // from class: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 WatchFaceRepository.kt\ncom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n422#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 WatchFaceRepository.kt\ncom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository\n*L\n422#1:52\n422#1:53\n422#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$$inlined$map$1$2", f = "WatchFaceRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$lambda$0$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$lambda$0$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository$getWatchFaceSetting$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super DiyWatchFaceSettingBean> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C06514(null)), Dispatchers.getIO()), new AnonymousClass5(str, null));
    }

    @NotNull
    public final WatchFace queryByName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.watchFaceDao.queryWatchFaceByName(name, UserConfig.INSTANCE.getInstance().getHwVersion());
    }

    @Nullable
    public final List<WatchFace> queryWatchFaceListByVersion() {
        QcWatchFaceDao qcWatchFaceDao = this.watchFaceDao;
        UserConfig.Companion companion = UserConfig.INSTANCE;
        String hwVersion = companion.getInstance().getHwVersion();
        Intrinsics.checkNotNull(hwVersion);
        return qcWatchFaceDao.queryWatchFaceByHardwareVersion(hwVersion, companion.getInstance().getWatchFaceMarketVersion());
    }

    public final void saveWatchFaceSetting(@NotNull final DiyWatchFaceSettingBean watchFaceSettingBean) {
        Intrinsics.checkNotNullParameter(watchFaceSettingBean, "watchFaceSettingBean");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<WatchFaceRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository.saveWatchFaceSetting.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WatchFaceRepository watchFaceRepository) {
                invoke2(watchFaceRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull WatchFaceRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                List<CustomFaceEntity> listQueryWatchFaceList = ktxRunOnBgSingle.qcCustomFaceDao.queryWatchFaceList(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
                if (listQueryWatchFaceList != null && !listQueryWatchFaceList.isEmpty()) {
                    for (CustomFaceEntity customFaceEntity : listQueryWatchFaceList) {
                        int type = customFaceEntity.getType();
                        if (type == 1) {
                            watchFaceSettingBean.setLocalHourImageUrl(customFaceEntity.getLocalUrl());
                        } else if (type == 2) {
                            watchFaceSettingBean.setLocalBatteryImageUrl(customFaceEntity.getLocalUrl());
                        } else if (type == 3) {
                            watchFaceSettingBean.setLocalDataImageUrl(customFaceEntity.getLocalUrl());
                        } else if (type == 666) {
                            watchFaceSettingBean.setLocalDefaultImageUrl(customFaceEntity.getLocalUrl());
                        }
                    }
                }
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.DiyWatchFaceSetting", MoshiUtilsKt.toJson(watchFaceSettingBean)));
            }
        });
    }

    public final void updateWatchFaceBean(@NotNull WatchFace bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.watchFaceDao.insert(bean);
    }

    private final DownloadTask createTask(String url, String fileName, String tag) {
        DownloadTask downloadTaskBuild = new DownloadTask.Builder(url, FileUtils.a.getWatchFaceDirFile()).setFilename(fileName).setMinIntervalMillisCallbackProcess(64).setPassIfAlreadyCompleted(false).setPriority(10).setConnectionCount(1).setReadBufferSize(8192).build();
        downloadTaskBuild.setTag(tag);
        Intrinsics.checkNotNull(downloadTaskBuild);
        return downloadTaskBuild;
    }
}
