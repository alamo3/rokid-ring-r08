package com.qcwireless.smart.ui.device.bp;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.qcwireless.smart.databinding.ActivityBloodPressureBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.bp.BloodPressureSettingActivity;
import com.qcwireless.smart.ui.device.bp.BloodPressureViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/qcwireless/smart/ui/device/bp/BloodPressureSettingActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityBloodPressureBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityBloodPressureBinding;", "binding", "Lcom/qcwireless/smart/ui/device/bp/BloodPressureViewModel;", "b", "Lkotlin/Lazy;", "getBpViewModel", "()Lcom/qcwireless/smart/ui/device/bp/BloodPressureViewModel;", "bpViewModel", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodPressureSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodPressureSettingActivity.kt\ncom/qcwireless/smart/ui/device/bp/BloodPressureSettingActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,33:1\n54#2,3:34\n*S KotlinDebug\n*F\n+ 1 BloodPressureSettingActivity.kt\ncom/qcwireless/smart/ui/device/bp/BloodPressureSettingActivity\n*L\n15#1:34,3\n*E\n"})
public final class BloodPressureSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityBloodPressureBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy bpViewModel;

    public BloodPressureSettingActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.bpViewModel = LazyKt.lazy(new Function0<BloodPressureViewModel>() { // from class: com.qcwireless.smart.ui.device.bp.BloodPressureSettingActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.bp.BloodPressureViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BloodPressureViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(BloodPressureViewModel.class), qualifier, b);
            }
        });
    }

    private final BloodPressureViewModel getBpViewModel() {
        return (BloodPressureViewModel) this.bpViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityBloodPressureBinding activityBloodPressureBindingInflate = ActivityBloodPressureBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityBloodPressureBindingInflate, "inflate(...)");
        this.binding = activityBloodPressureBindingInflate;
        if (activityBloodPressureBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureBindingInflate = null;
        }
        ConstraintLayout root = activityBloodPressureBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        BloodPressureViewModel bpViewModel = getBpViewModel();
        bpViewModel.getBpSetting("123");
        bpViewModel.saveBpSetting("123", true, 1, 23);
        LiveData<BloodPressureViewModel.BpUI> uiState = bpViewModel.getUiState();
        final BloodPressureSettingActivity$setupViews$1$1 bloodPressureSettingActivity$setupViews$1$1 = new Function1<BloodPressureViewModel.BpUI, Unit>() { // from class: com.qcwireless.smart.ui.device.bp.BloodPressureSettingActivity$setupViews$1$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BloodPressureViewModel.BpUI bpUI) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodPressureViewModel.BpUI bpUI) {
                invoke2(bpUI);
                return Unit.a;
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.i5.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodPressureSettingActivity.setupViews$lambda$1$lambda$0(bloodPressureSettingActivity$setupViews$1$1, obj);
            }
        });
    }
}
