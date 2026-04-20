package com.qcwireless.smart.ui.home.temperature;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.databinding.ActivityTemperatureGuideBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/TemperatureGuideActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityTemperatureGuideBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityTemperatureGuideBinding;", "binding", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TemperatureGuideActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityTemperatureGuideBinding binding;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.temperature.TemperatureGuideActivity$setupViews$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.temperature.TemperatureGuideActivity$setupViews$2", f = "TemperatureGuideActivity.kt", i = {}, l = {28, VendorConstants.Operation.SET_MMI}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TemperatureGuideActivity.this.new AnonymousClass2(continuation);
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
                obj = getInstance.getDeviceDisplay(deviceAddressNoClear, this);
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
            final TemperatureGuideActivity temperatureGuideActivity = TemperatureGuideActivity.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureGuideActivity.setupViews.2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable Integer num, @NotNull Continuation<? super Unit> continuation) {
                    ActivityTemperatureGuideBinding activityTemperatureGuideBinding = null;
                    if (num != null && num.intValue() == 1) {
                        ActivityTemperatureGuideBinding activityTemperatureGuideBinding2 = temperatureGuideActivity.binding;
                        if (activityTemperatureGuideBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityTemperatureGuideBinding = activityTemperatureGuideBinding2;
                        }
                        activityTemperatureGuideBinding.e.setBackground(SkinCompatResources.getDrawable(temperatureGuideActivity, R.mipmap.device_checking_guide_s));
                    } else {
                        ActivityTemperatureGuideBinding activityTemperatureGuideBinding3 = temperatureGuideActivity.binding;
                        if (activityTemperatureGuideBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityTemperatureGuideBinding = activityTemperatureGuideBinding3;
                        }
                        activityTemperatureGuideBinding.e.setBackground(SkinCompatResources.getDrawable(temperatureGuideActivity, R.mipmap.device_checking_guide_y));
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
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityTemperatureGuideBinding activityTemperatureGuideBindingInflate = ActivityTemperatureGuideBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityTemperatureGuideBindingInflate, "inflate(...)");
        this.binding = activityTemperatureGuideBindingInflate;
        if (activityTemperatureGuideBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTemperatureGuideBindingInflate = null;
        }
        ConstraintLayout root = activityTemperatureGuideBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityTemperatureGuideBinding activityTemperatureGuideBinding = this.binding;
        if (activityTemperatureGuideBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTemperatureGuideBinding = null;
        }
        activityTemperatureGuideBinding.b.h.setText(getString(R.string.qc_text_500));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass2(null), 3, null);
    }
}
