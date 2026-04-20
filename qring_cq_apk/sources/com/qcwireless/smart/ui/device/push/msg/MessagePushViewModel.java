package com.qcwireless.smart.ui.device.push.msg;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.req.SetANCSReq;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.MessagePushEntity;
import com.qcwireless.smart.ui.device.push.MessagePushRepository;
import com.qcwireless.smart.ui.me.push.bean.SoftwarePush;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010%R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020#0*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020'0*8F¢\u0006\u0006\u001a\u0004\b.\u0010,¨\u00061"}, d2 = {"Lcom/qcwireless/smart/ui/device/push/msg/MessagePushViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/device/push/MessagePushRepository;", "mpRepository", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/device/push/MessagePushRepository;Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "", "initData", "()V", "initDeviceSetting", "Landroid/app/Activity;", "activity", "queryOpenSoftWare", "(Landroid/app/Activity;)V", "Lcom/qcwireless/smart/ui/me/push/bean/SoftwarePush;", "entity", "saveBean", "(Lcom/qcwireless/smart/ui/me/push/bean/SoftwarePush;)V", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;", "deviceSettingEntity", "saveDeviceSetting", "(Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;)V", "a", "Lcom/qcwireless/smart/ui/device/push/MessagePushRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "", "c", "Ljava/util/List;", "getSoftList", "()Ljava/util/List;", "softList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/device/push/msg/MessagePushViewModel$MessagePushUI;", "d", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "e", "_deviceSetting", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getDeviceSetting", "deviceSetting", "MessagePushUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MessagePushViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public MessagePushRepository mpRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List softList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _deviceSetting;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/device/push/msg/MessagePushViewModel$MessagePushUI;", "", "", "initFlag", "", "Lcom/qcwireless/smart/ui/me/push/bean/SoftwarePush;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(ZLjava/util/List;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "copy", "(ZLjava/util/List;)Lcom/qcwireless/smart/ui/device/push/msg/MessagePushViewModel$MessagePushUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getInitFlag", "b", "Ljava/util/List;", "getData", "setData", "(Ljava/util/List;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MessagePushUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean initFlag;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public List data;

        public MessagePushUI() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MessagePushUI copy$default(MessagePushUI messagePushUI, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = messagePushUI.initFlag;
            }
            if ((i & 2) != 0) {
                list = messagePushUI.data;
            }
            return messagePushUI.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getInitFlag() {
            return this.initFlag;
        }

        @Nullable
        public final List<SoftwarePush> component2() {
            return this.data;
        }

        @NotNull
        public final MessagePushUI copy(boolean initFlag, @Nullable List<SoftwarePush> data) {
            return new MessagePushUI(initFlag, data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessagePushUI)) {
                return false;
            }
            MessagePushUI messagePushUI = (MessagePushUI) other;
            return this.initFlag == messagePushUI.initFlag && Intrinsics.areEqual(this.data, messagePushUI.data);
        }

        @Nullable
        public final List<SoftwarePush> getData() {
            return this.data;
        }

        public final boolean getInitFlag() {
            return this.initFlag;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.initFlag;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            List list = this.data;
            return i + (list == null ? 0 : list.hashCode());
        }

        public final void setData(@Nullable List<SoftwarePush> list) {
            this.data = list;
        }

        @NotNull
        public String toString() {
            return "MessagePushUI(initFlag=" + this.initFlag + ", data=" + this.data + ")";
        }

        public MessagePushUI(boolean z, @Nullable List<SoftwarePush> list) {
            this.initFlag = z;
            this.data = list;
        }

        public /* synthetic */ MessagePushUI(boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : list);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel$initDeviceSetting$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel$initDeviceSetting$1", f = "MessagePushViewModel.kt", i = {}, l = {56, 57}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C07291(Continuation<? super C07291> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MessagePushViewModel.this.new C07291(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = MessagePushViewModel.this.deviceSettingRepository;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = deviceSettingRepository.getDeviceSetting(deviceAddressNoClear, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            final MessagePushViewModel messagePushViewModel = MessagePushViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel.initDeviceSetting.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    messagePushViewModel._deviceSetting.postValue(deviceSetting);
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07291) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel$saveDeviceSetting$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel$saveDeviceSetting$1", f = "MessagePushViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DeviceSettingEntity $deviceSettingEntity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07321(DeviceSettingEntity deviceSettingEntity, Continuation<? super C07321> continuation) {
            super(2, continuation);
            this.$deviceSettingEntity = deviceSettingEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MessagePushViewModel.this.new C07321(this.$deviceSettingEntity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MessagePushViewModel.this.deviceSettingRepository.saveDeviceSetting(this.$deviceSettingEntity);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07321) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public MessagePushViewModel(@NotNull MessagePushRepository mpRepository, @NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(mpRepository, "mpRepository");
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.mpRepository = mpRepository;
        this.deviceSettingRepository = deviceSettingRepository;
        this.softList = new ArrayList();
        this._uiState = new MutableLiveData();
        this._deviceSetting = new MutableLiveData();
    }

    @NotNull
    public final LiveData<DeviceSetting> getDeviceSetting() {
        return this._deviceSetting;
    }

    @NotNull
    public final List<SoftwarePush> getSoftList() {
        return this.softList;
    }

    @NotNull
    public final LiveData<MessagePushUI> getUiState() {
        return this._uiState;
    }

    public final void initData() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MessagePushViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel.initData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessagePushViewModel messagePushViewModel) {
                invoke2(messagePushViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MessagePushViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.mpRepository.initData();
                ArrayList arrayList = new ArrayList();
                CommandHandle.getInstance().executeReqCmdNoCallback(new SetANCSReq());
                ktxRunOnBgSingle._uiState.postValue(new MessagePushUI(false, arrayList));
            }
        });
    }

    public final void initDeviceSetting() {
        launchOnUI(new C07291(null));
    }

    public final void queryOpenSoftWare(@NotNull final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MessagePushViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel.queryOpenSoftWare.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessagePushViewModel messagePushViewModel) {
                invoke2(messagePushViewModel);
                return Unit.a;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MessagePushViewModel ktxRunOnBgSingle) {
                boolean z;
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                final ArrayList arrayList = new ArrayList();
                List<MessagePushEntity> listQueryByOpen = ktxRunOnBgSingle.mpRepository.queryByOpen(3);
                if (listQueryByOpen != null) {
                    for (MessagePushEntity messagePushEntity : listQueryByOpen) {
                        String packageName = messagePushEntity.getPackageName();
                        switch (packageName.hashCode()) {
                            case -1901151293:
                                if (packageName.equals("com.zing.zalo")) {
                                    String string = GlobalKt.getString(R.string.qc_text_597);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable = ContextCompat.getDrawable(activity, R.mipmap.zalo);
                                    Intrinsics.checkNotNull(drawable);
                                    arrayList.add(new SoftwarePush(string, "com.zing.zalo", z, drawable));
                                }
                                break;
                            case -1897170512:
                                if (packageName.equals("org.telegram.messenger")) {
                                    String string2 = GlobalKt.getString(R.string.qc_text_427);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable2 = ContextCompat.getDrawable(activity, R.mipmap.telegram);
                                    Intrinsics.checkNotNull(drawable2);
                                    arrayList.add(new SoftwarePush(string2, "org.telegram.messenger", z, drawable2));
                                }
                                break;
                            case -1651733025:
                                if (packageName.equals("com.viber.voip")) {
                                    String string3 = GlobalKt.getString(R.string.qc_text_423);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable3 = ContextCompat.getDrawable(activity, R.mipmap.viber);
                                    Intrinsics.checkNotNull(drawable3);
                                    arrayList.add(new SoftwarePush(string3, "com.viber.voip", z, drawable3));
                                }
                                break;
                            case -1547699361:
                                if (packageName.equals("com.whatsapp")) {
                                    String string4 = GlobalKt.getString(R.string.qc_text_419);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable4 = ContextCompat.getDrawable(activity, R.mipmap.whatsap);
                                    Intrinsics.checkNotNull(drawable4);
                                    arrayList.add(new SoftwarePush(string4, "com.whatsapp", z, drawable4));
                                }
                                break;
                            case -1521143749:
                                if (packageName.equals("jp.naver.line.android")) {
                                    String string5 = GlobalKt.getString(R.string.qc_text_431);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable5 = ContextCompat.getDrawable(activity, R.mipmap.line);
                                    Intrinsics.checkNotNull(drawable5);
                                    arrayList.add(new SoftwarePush(string5, "jp.naver.line.android", z, drawable5));
                                }
                                break;
                            case -973170826:
                                if (packageName.equals("com.tencent.mm")) {
                                    String string6 = GlobalKt.getString(R.string.qc_text_434);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable6 = ContextCompat.getDrawable(activity, R.mipmap.wechat);
                                    Intrinsics.checkNotNull(drawable6);
                                    arrayList.add(new SoftwarePush(string6, "com.tencent.mm", z, drawable6));
                                }
                                break;
                            case -662003450:
                                if (packageName.equals("com.instagram.android")) {
                                    String string7 = GlobalKt.getString(R.string.qc_text_422);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable7 = ContextCompat.getDrawable(activity, R.mipmap.instagram);
                                    Intrinsics.checkNotNull(drawable7);
                                    arrayList.add(new SoftwarePush(string7, "com.instagram.android", z, drawable7));
                                }
                                break;
                            case -583737491:
                                if (packageName.equals("com.pinterest")) {
                                    String string8 = GlobalKt.getString(R.string.qc_text_432);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable8 = ContextCompat.getDrawable(activity, R.mipmap.pinterest);
                                    Intrinsics.checkNotNull(drawable8);
                                    arrayList.add(new SoftwarePush(string8, "com.pinterest", z, drawable8));
                                }
                                break;
                            case -543674259:
                                if (packageName.equals("com.google.android.gm")) {
                                    String string9 = GlobalKt.getString(R.string.qc_text_428);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable9 = ContextCompat.getDrawable(activity, R.mipmap.gmail);
                                    Intrinsics.checkNotNull(drawable9);
                                    arrayList.add(new SoftwarePush(string9, "com.google.android.gm", z, drawable9));
                                }
                                break;
                            case 10619783:
                                if (packageName.equals("com.twitter.android")) {
                                    String string10 = GlobalKt.getString(R.string.qc_text_424);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable10 = ContextCompat.getDrawable(activity, R.mipmap.twitter);
                                    Intrinsics.checkNotNull(drawable10);
                                    arrayList.add(new SoftwarePush(string10, "com.twitter.android", z, drawable10));
                                }
                                break;
                            case 361910168:
                                if (packageName.equals("com.tencent.mobileqq")) {
                                    String string11 = GlobalKt.getString(R.string.qc_text_433);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable11 = ContextCompat.getDrawable(activity, R.mipmap.qq);
                                    Intrinsics.checkNotNull(drawable11);
                                    arrayList.add(new SoftwarePush(string11, "com.tencent.mobileqq", z, drawable11));
                                }
                                break;
                            case 714499313:
                                if (packageName.equals("com.facebook.katana")) {
                                    String string12 = GlobalKt.getString(R.string.qc_text_421);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable12 = ContextCompat.getDrawable(activity, R.mipmap.facebook);
                                    Intrinsics.checkNotNull(drawable12);
                                    arrayList.add(new SoftwarePush(string12, "com.facebook.katana", z, drawable12));
                                }
                                break;
                            case 908140028:
                                if (packageName.equals("com.facebook.orca")) {
                                    String string13 = GlobalKt.getString(R.string.qc_text_425);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable13 = ContextCompat.getDrawable(activity, R.mipmap.messenger);
                                    Intrinsics.checkNotNull(drawable13);
                                    arrayList.add(new SoftwarePush(string13, "com.facebook.orca", z, drawable13));
                                }
                                break;
                            case 1120358242:
                                if (packageName.equals("com.skype.insiders")) {
                                    String string14 = GlobalKt.getString(R.string.qc_text_418);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable14 = ContextCompat.getDrawable(activity, R.mipmap.skype);
                                    Intrinsics.checkNotNull(drawable14);
                                    arrayList.add(new SoftwarePush(string14, "com.skype.insiders", z, drawable14));
                                }
                                break;
                            case 1153658444:
                                if (packageName.equals("com.linkedin.android")) {
                                    String string15 = GlobalKt.getString(R.string.qc_text_420);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable15 = ContextCompat.getDrawable(activity, R.mipmap.linkedln);
                                    Intrinsics.checkNotNull(drawable15);
                                    arrayList.add(new SoftwarePush(string15, "com.linkedin.android", z, drawable15));
                                }
                                break;
                            case 1249065348:
                                if (packageName.equals("com.kakao.talk")) {
                                    String string16 = GlobalKt.getString(R.string.qc_text_430);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable16 = ContextCompat.getDrawable(activity, R.mipmap.kakaotalk);
                                    Intrinsics.checkNotNull(drawable16);
                                    arrayList.add(new SoftwarePush(string16, "com.kakao.talk", z, drawable16));
                                }
                                break;
                            case 1256689897:
                                if (packageName.equals("com.tumblr")) {
                                    String string17 = GlobalKt.getString(R.string.qc_text_426);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable17 = ContextCompat.getDrawable(activity, R.mipmap.tumblr);
                                    Intrinsics.checkNotNull(drawable17);
                                    arrayList.add(new SoftwarePush(string17, "com.tumblr", z, drawable17));
                                }
                                break;
                            case 2094270320:
                                if (packageName.equals("com.snapchat.android")) {
                                    String string18 = GlobalKt.getString(R.string.qc_text_429);
                                    z = messagePushEntity.getOpen() == 1;
                                    Drawable drawable18 = ContextCompat.getDrawable(activity, R.mipmap.snapchat);
                                    Intrinsics.checkNotNull(drawable18);
                                    arrayList.add(new SoftwarePush(string18, "com.snapchat.android", z, drawable18));
                                }
                                break;
                        }
                    }
                }
                if (arrayList.size() > 1) {
                    CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel$queryOpenSoftWare$1$invoke$$inlined$sortByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Boolean.valueOf(((SoftwarePush) t2).getSwitch()), Boolean.valueOf(((SoftwarePush) t).getSwitch()));
                        }
                    });
                }
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<MessagePushViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel.queryOpenSoftWare.1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MessagePushViewModel messagePushViewModel) {
                        invoke2(messagePushViewModel);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MessagePushViewModel ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ktxRunOnUi._uiState.postValue(new MessagePushUI(true, arrayList));
                    }
                });
            }
        });
    }

    public final void saveBean(@NotNull final SoftwarePush entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MessagePushViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel.saveBean.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessagePushViewModel messagePushViewModel) {
                invoke2(messagePushViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MessagePushViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                if (entity.getSwitch()) {
                    if (!Intrinsics.areEqual(entity.getPackageName(), "com.skype.insiders")) {
                        ktxRunOnBgSingle.mpRepository.saveData(new MessagePushEntity(entity.getPackageName(), 1));
                        return;
                    }
                    ktxRunOnBgSingle.mpRepository.saveData(new MessagePushEntity("com.skype.insiders", 1));
                    ktxRunOnBgSingle.mpRepository.saveData(new MessagePushEntity("com.skype.raider", 1));
                    ktxRunOnBgSingle.mpRepository.saveData(new MessagePushEntity("com.skype.rover", 1));
                    return;
                }
                if (!Intrinsics.areEqual(entity.getPackageName(), "com.skype.insiders")) {
                    ktxRunOnBgSingle.mpRepository.saveData(new MessagePushEntity(entity.getPackageName(), 2));
                    return;
                }
                ktxRunOnBgSingle.mpRepository.saveData(new MessagePushEntity("com.skype.insiders", 2));
                ktxRunOnBgSingle.mpRepository.saveData(new MessagePushEntity("com.skype.raider", 2));
                ktxRunOnBgSingle.mpRepository.saveData(new MessagePushEntity("com.skype.rover", 2));
            }
        });
    }

    public final void saveDeviceSetting(@NotNull DeviceSettingEntity deviceSettingEntity) {
        Intrinsics.checkNotNullParameter(deviceSettingEntity, "deviceSettingEntity");
        launchOnUI(new C07321(deviceSettingEntity, null));
    }
}
