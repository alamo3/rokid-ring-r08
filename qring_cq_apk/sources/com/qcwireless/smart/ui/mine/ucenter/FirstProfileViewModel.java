package com.qcwireless.smart.ui.mine.ucenter;

import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.TimeFormatReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.TimeFormatRsp;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.mine.ucenter.FirstProfileViewModel;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010#\u001a\u00020\b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\f¨\u0006$"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/FirstProfileViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "userProfileRepository", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "entity", "", "saveUserEntity", "(Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;)V", "", "boy", "age", "height", "weight", "execUserInfoToDevice", "(IIII)V", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "setting", "execUnit", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "initNotLoginUserEntity", "()V", "a", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "c", "Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "getUserEntity", "()Lcom/qcwireless/smart/ui/base/repository/entity/UserEntity;", "setUserEntity", "userEntity", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FirstProfileViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UserProfileRepository userProfileRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public UserEntity userEntity;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.FirstProfileViewModel$execUserInfoToDevice$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.FirstProfileViewModel$execUserInfoToDevice$1", f = "FirstProfileViewModel.kt", i = {}, l = {51, 52}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.FirstProfileViewModel$execUserInfoToDevice$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "emit", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class C03431<T> implements FlowCollector {
            public final /* synthetic */ FirstProfileViewModel a;

            public C03431(FirstProfileViewModel firstProfileViewModel) {
                this.a = firstProfileViewModel;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$0(TimeFormatRsp timeFormatRsp) {
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((DeviceSetting) obj, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                if (deviceSetting != null) {
                    CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getWriteInstance(deviceSetting.getTimeFormat() == 0, deviceSetting.getMetricUnit(), this.a.getUserEntity().getGender() - 1, this.a.getUserEntity().getAge(), (int) this.a.getUserEntity().getHeight(), (int) this.a.getUserEntity().getWeight(), 120, 90, deviceSetting.getWarmingHeart(), deviceSetting.getOpen()), new ICommandResponse() { // from class: com.qcwireless.smart.ui.mine.ucenter.a
                        @Override // com.oudmon.ble.base.communication.ICommandResponse
                        public final void onDataResponse(BaseRspCmd baseRspCmd) {
                            FirstProfileViewModel.C10681.C03431.emit$lambda$0((TimeFormatRsp) baseRspCmd);
                        }
                    });
                }
                return Unit.a;
            }
        }

        public C10681(Continuation<? super C10681> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FirstProfileViewModel.this.new C10681(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = getInstance.getDeviceSetting(deviceAddressNoClear, this);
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
            C03431 c03431 = new C03431(FirstProfileViewModel.this);
            this.label = 2;
            if (((Flow) obj).collect(c03431, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10681) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.FirstProfileViewModel$saveUserEntity$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.FirstProfileViewModel$saveUserEntity$2", f = "FirstProfileViewModel.kt", i = {}, l = {VendorConstants.Operation.SET_LLAPT_BRIGHTNESS, VendorConstants.Operation.SET_LLAPT_BRIGHTNESS}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserEntity $entity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserEntity userEntity, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$entity = userEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FirstProfileViewModel.this.new AnonymousClass2(this.$entity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserProfileRepository userProfileRepository = FirstProfileViewModel.this.userProfileRepository;
                UserEntity userEntity = this.$entity;
                this.label = 1;
                obj = userProfileRepository.updateUserProfileToServer(userEntity, this);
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
            AnonymousClass1 anonymousClass1 = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.ucenter.FirstProfileViewModel.saveUserEntity.2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<Integer>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<Integer> netState, @NotNull Continuation<? super Unit> continuation) {
                    XLog.i(new Gson().toJson(netState));
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public FirstProfileViewModel(@NotNull UserProfileRepository userProfileRepository, @NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(userProfileRepository, "userProfileRepository");
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.userProfileRepository = userProfileRepository;
        this.deviceSettingRepository = deviceSettingRepository;
    }

    public final void execUnit(@NotNull final DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<FirstProfileViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.FirstProfileViewModel.execUnit.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FirstProfileViewModel firstProfileViewModel) {
                invoke2(firstProfileViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull FirstProfileViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                UserProfileRepository getInstance = UserProfileRepository.INSTANCE.getGetInstance();
                UserConfig.Companion companion = UserConfig.INSTANCE;
                UserEntity userEntityQueryUserByUid = getInstance.queryUserByUid(companion.getInstance().getUid());
                if (userEntityQueryUserByUid == null) {
                    userEntityQueryUserByUid = UserEntity.INSTANCE.getDefaultUserEntity();
                }
                CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getWriteInstance(setting.getTimeFormat() == 0, setting.getMetricUnit(), userEntityQueryUserByUid.getGender() - 1, userEntityQueryUserByUid.getAge(), (int) userEntityQueryUserByUid.getHeight(), (int) userEntityQueryUserByUid.getWeight(), 120, 90, setting.getWarmingHeart(), setting.getOpen()), null);
                ktxRunOnBgSingle.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(companion.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
            }
        });
    }

    public final void execUserInfoToDevice(int boy, int age, int height, int weight) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10681(null), 3, null);
    }

    @NotNull
    public final UserEntity getUserEntity() {
        UserEntity userEntity = this.userEntity;
        if (userEntity != null) {
            return userEntity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userEntity");
        return null;
    }

    public final void initNotLoginUserEntity() {
        setUserEntity(UserEntity.INSTANCE.getDefaultUserEntity());
    }

    public final void saveUserEntity(@NotNull final UserEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<FirstProfileViewModel, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.FirstProfileViewModel.saveUserEntity.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FirstProfileViewModel firstProfileViewModel) {
                invoke2(firstProfileViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull FirstProfileViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.userProfileRepository.insertUser(entity);
            }
        });
        if (UserConfig.INSTANCE.getInstance().getLoginStatus()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass2(entity, null), 3, null);
        }
    }

    public final void setUserEntity(@NotNull UserEntity userEntity) {
        Intrinsics.checkNotNullParameter(userEntity, "<set-?>");
        this.userEntity = userEntity;
    }
}
