package com.qcwireless.smart.ui.home.heart;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityExerciseHeartGuideBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.heart.ExerciseHeartGuideActivity;
import com.qcwireless.smart.ui.home.heart.HeartActivityViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/ExerciseHeartGuideActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityExerciseHeartGuideBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityExerciseHeartGuideBinding;", "binding", "Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel;", "viewModel", "", "c", "I", "maxHeart", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseHeartGuideActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseHeartGuideActivity.kt\ncom/qcwireless/smart/ui/home/heart/ExerciseHeartGuideActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,35:1\n54#2,3:36\n*S KotlinDebug\n*F\n+ 1 ExerciseHeartGuideActivity.kt\ncom/qcwireless/smart/ui/home/heart/ExerciseHeartGuideActivity\n*L\n12#1:36,3\n*E\n"})
public final class ExerciseHeartGuideActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityExerciseHeartGuideBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int maxHeart;

    public ExerciseHeartGuideActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<HeartActivityViewModel>() { // from class: com.qcwireless.smart.ui.home.heart.ExerciseHeartGuideActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.heart.HeartActivityViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HeartActivityViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(HeartActivityViewModel.class), qualifier, b);
            }
        });
        this.maxHeart = 200;
    }

    private final HeartActivityViewModel getViewModel() {
        return (HeartActivityViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityExerciseHeartGuideBinding activityExerciseHeartGuideBindingInflate = ActivityExerciseHeartGuideBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityExerciseHeartGuideBindingInflate, "inflate(...)");
        this.binding = activityExerciseHeartGuideBindingInflate;
        if (activityExerciseHeartGuideBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityExerciseHeartGuideBindingInflate = null;
        }
        ConstraintLayout root = activityExerciseHeartGuideBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        getViewModel().m65getAge();
        LiveData<HeartActivityViewModel.UserAge> age = getViewModel().getAge();
        final Function1<HeartActivityViewModel.UserAge, Unit> function1 = new Function1<HeartActivityViewModel.UserAge, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.ExerciseHeartGuideActivity.setupViews.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartActivityViewModel.UserAge userAge) {
                invoke2(userAge);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HeartActivityViewModel.UserAge userAge) {
                ExerciseHeartGuideActivity.this.maxHeart = 220 - userAge.getAge();
                ActivityExerciseHeartGuideBinding activityExerciseHeartGuideBinding = ExerciseHeartGuideActivity.this.binding;
                if (activityExerciseHeartGuideBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityExerciseHeartGuideBinding = null;
                }
                ExerciseHeartGuideActivity exerciseHeartGuideActivity = ExerciseHeartGuideActivity.this;
                activityExerciseHeartGuideBinding.c.h.setText(exerciseHeartGuideActivity.getString(R.string.qc_text_498));
                activityExerciseHeartGuideBinding.e.setText(String.valueOf(MathKt.roundToInt(((double) exerciseHeartGuideActivity.maxHeart) * 0.5d)));
                activityExerciseHeartGuideBinding.k.setText(String.valueOf(MathKt.roundToInt(((double) exerciseHeartGuideActivity.maxHeart) * 0.6d)));
                activityExerciseHeartGuideBinding.i.setText(String.valueOf(MathKt.roundToInt(((double) exerciseHeartGuideActivity.maxHeart) * 0.7d)));
                activityExerciseHeartGuideBinding.g.setText(String.valueOf(MathKt.roundToInt(((double) exerciseHeartGuideActivity.maxHeart) * 0.8d)));
                activityExerciseHeartGuideBinding.d.setText(String.valueOf(MathKt.roundToInt(((double) exerciseHeartGuideActivity.maxHeart) * 0.9d)));
            }
        };
        age.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.q6.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ExerciseHeartGuideActivity.setupViews$lambda$0(function1, obj);
            }
        });
    }
}
