package com.qcwireless.smart.ui.mine.ucenter;

import com.baidu.location.BDLocation;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository;
import com.qcwireless.smart.ui.home.drag.helper.ItemEntity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$setupViews$1$11$1", f = "UserProfileActivity.kt", i = {}, l = {BDLocation.TypeServerDecryptError, 163}, m = "invokeSuspend", n = {}, s = {})
public final class UserProfileActivity$setupViews$1$11$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ UserProfileActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserProfileActivity$setupViews$1$11$1(UserProfileActivity userProfileActivity, Continuation<? super UserProfileActivity$setupViews$1$11$1> continuation) {
        super(2, continuation);
        this.this$0 = userProfileActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new UserProfileActivity$setupViews$1$11$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceSupportRepository getInstance = DeviceSupportRepository.INSTANCE.getGetInstance();
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            this.label = 1;
            obj = getInstance.getDeviceSupport(deviceAddressNoClear, this);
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
        final UserProfileActivity userProfileActivity = this.this$0;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.ucenter.UserProfileActivity$setupViews$1$11$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                return emit((Map<Integer, ItemEntity>) obj2, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@Nullable Map<Integer, ItemEntity> map, @NotNull Continuation<? super Unit> continuation) {
                if (userProfileActivity.getUserEntity().getGender() == 1) {
                    if (map != null) {
                        map.remove(Boxing.boxInt(11));
                        DeviceSupportRepository.saveDeviceSupport$default(DeviceSupportRepository.INSTANCE.getGetInstance(), map, null, 2, null);
                    }
                } else if (userProfileActivity.getUserEntity().getGender() == 2 && map != null) {
                    ItemEntity itemEntity = map.get(Boxing.boxInt(11));
                    if (itemEntity != null) {
                        itemEntity.setChecked(true);
                    } else {
                        map.put(Boxing.boxInt(11), new ItemEntity(QCApplication.INSTANCE.getCONTEXT().getString(R.string.qc_text_94), true, 11, false, 8, null));
                    }
                    DeviceSupportRepository.saveDeviceSupport$default(DeviceSupportRepository.INSTANCE.getGetInstance(), map, null, 2, null);
                }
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
        return ((UserProfileActivity$setupViews$1$11$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
