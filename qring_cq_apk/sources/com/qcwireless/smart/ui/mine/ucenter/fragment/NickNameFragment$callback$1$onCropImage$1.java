package com.qcwireless.smart.ui.mine.ucenter.fragment;

import android.net.Uri;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
@DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.fragment.NickNameFragment$callback$1$onCropImage$1", f = "NickNameFragment.kt", i = {}, l = {172, 172}, m = "invokeSuspend", n = {}, s = {})
public final class NickNameFragment$callback$1$onCropImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $imageUri;
    int label;
    final /* synthetic */ NickNameFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NickNameFragment$callback$1$onCropImage$1(NickNameFragment nickNameFragment, Uri uri, Continuation<? super NickNameFragment$callback$1$onCropImage$1> continuation) {
        super(2, continuation);
        this.this$0 = nickNameFragment;
        this.$imageUri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new NickNameFragment$callback$1$onCropImage$1(this.this$0, this.$imageUri, continuation);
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
        final NickNameFragment nickNameFragment = this.this$0;
        final Uri uri = this.$imageUri;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.ucenter.fragment.NickNameFragment$callback$1$onCropImage$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                if (deviceSetting != null) {
                    nickNameFragment.setPictureToDevice(String.valueOf(uri.getPath()), deviceSetting);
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
        return ((NickNameFragment$callback$1$onCropImage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
