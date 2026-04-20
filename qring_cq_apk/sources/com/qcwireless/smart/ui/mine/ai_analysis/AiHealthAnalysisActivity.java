package com.qcwireless.smart.ui.mine.ai_analysis;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ViewExtKt;
import com.qcwireless.smart.base.utils.time.Interval;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityAiHealthAnalysisBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisActivity;
import com.qcwireless.smart.ui.mine.ai_analysis.vm.AiHealthViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ai_analysis/AiHealthAnalysisActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "observer", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityAiHealthAnalysisBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityAiHealthAnalysisBinding;", "binding", "Lcom/qcwireless/smart/ui/mine/ai_analysis/vm/AiHealthViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/mine/ai_analysis/vm/AiHealthViewModel;", "viewModel", "Lcom/qcwireless/smart/base/utils/time/Interval;", "c", "Lcom/qcwireless/smart/base/utils/time/Interval;", "interval", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiHealthAnalysisActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiHealthAnalysisActivity.kt\ncom/qcwireless/smart/ui/mine/ai_analysis/AiHealthAnalysisActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,72:1\n54#2,3:73\n*S KotlinDebug\n*F\n+ 1 AiHealthAnalysisActivity.kt\ncom/qcwireless/smart/ui/mine/ai_analysis/AiHealthAnalysisActivity\n*L\n20#1:73,3\n*E\n"})
public final class AiHealthAnalysisActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityAiHealthAnalysisBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Interval interval;

    public AiHealthAnalysisActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<AiHealthViewModel>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.mine.ai_analysis.vm.AiHealthViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AiHealthViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(AiHealthViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AiHealthViewModel getViewModel() {
        return (AiHealthViewModel) this.viewModel.getValue();
    }

    private final void observer() {
        AiHealthViewModel viewModel = getViewModel();
        MutableLiveData<String> analysisLD = viewModel.getAnalysisLD();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                ActivityAiHealthAnalysisBinding activityAiHealthAnalysisBinding = this.this$0.binding;
                if (activityAiHealthAnalysisBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityAiHealthAnalysisBinding = null;
                }
                activityAiHealthAnalysisBinding.b.clearAnimation();
                AiHealthAnalysisActivity aiHealthAnalysisActivity = this.this$0;
                Pair pair = new Pair("page_data", str);
                ArrayList<Pair> arrayList = new ArrayList();
                arrayList.add(pair);
                Intent intent = new Intent(aiHealthAnalysisActivity, (Class<?>) AiHealthAnalysisResultActivity.class);
                for (Pair pair2 : arrayList) {
                    if (pair2 != null) {
                        String str2 = (String) pair2.getFirst();
                        Object second = pair2.getSecond();
                        if (second instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).intValue()), "putExtra(...)");
                        } else if (second instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).byteValue()), "putExtra(...)");
                        } else if (second instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Character) second).charValue()), "putExtra(...)");
                        } else if (second instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).shortValue()), "putExtra(...)");
                        } else if (second instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Boolean) second).booleanValue()), "putExtra(...)");
                        } else if (second instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).longValue()), "putExtra(...)");
                        } else if (second instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).floatValue()), "putExtra(...)");
                        } else if (second instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).doubleValue()), "putExtra(...)");
                        } else if (second instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (String) second), "putExtra(...)");
                        } else if (second instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (CharSequence) second), "putExtra(...)");
                        } else if (second instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Parcelable) second), "putExtra(...)");
                        } else if (second instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                        } else if (second instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                        } else if (second instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                        } else if (second instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (boolean[]) second), "putExtra(...)");
                        } else if (second instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (byte[]) second), "putExtra(...)");
                        } else if (second instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (short[]) second), "putExtra(...)");
                        } else if (second instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (char[]) second), "putExtra(...)");
                        } else if (second instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (int[]) second), "putExtra(...)");
                        } else if (second instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (long[]) second), "putExtra(...)");
                        } else if (second instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (float[]) second), "putExtra(...)");
                        } else if (second instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (double[]) second), "putExtra(...)");
                        } else if (second instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Bundle) second), "putExtra(...)");
                        } else if (second instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Parcelable) second), "putExtra(...)");
                        } else {
                            Unit unit = Unit.a;
                        }
                    }
                }
                aiHealthAnalysisActivity.startActivity(intent);
                this.this$0.finish();
            }
        };
        analysisLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r7.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiHealthAnalysisActivity.observer$lambda$3$lambda$0(function1, obj);
            }
        });
        MutableLiveData<Boolean> analysisFailLD = viewModel.getAnalysisFailLD();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisActivity$observer$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                String string = this.this$0.getString(R.string.qc_ai_text_3);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                this.this$0.finish();
            }
        };
        analysisFailLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r7.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiHealthAnalysisActivity.observer$lambda$3$lambda$1(function12, obj);
            }
        });
        MutableLiveData<Boolean> noTargetDataLD = viewModel.getNoTargetDataLD();
        final Function1<Boolean, Unit> function13 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisActivity$observer$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                String string = this.this$0.getString(R.string.qc_ai_text_9);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                this.this$0.finish();
            }
        };
        noTargetDataLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r7.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiHealthAnalysisActivity.observer$lambda$3$lambda$2(function13, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$3$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$3$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$3$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAiHealthAnalysisBinding activityAiHealthAnalysisBindingInflate = ActivityAiHealthAnalysisBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityAiHealthAnalysisBindingInflate, "inflate(...)");
        this.binding = activityAiHealthAnalysisBindingInflate;
        observer();
        ActivityAiHealthAnalysisBinding activityAiHealthAnalysisBinding = this.binding;
        if (activityAiHealthAnalysisBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAiHealthAnalysisBinding = null;
        }
        ConstraintLayout root = activityAiHealthAnalysisBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        Interval intervalFinish;
        super.setupViews();
        ActivityAiHealthAnalysisBinding activityAiHealthAnalysisBinding = this.binding;
        if (activityAiHealthAnalysisBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAiHealthAnalysisBinding = null;
        }
        activityAiHealthAnalysisBinding.c.h.setText(getString(R.string.qc_ai_text_1));
        ImageView ivAiBg = activityAiHealthAnalysisBinding.b;
        Intrinsics.checkNotNullExpressionValue(ivAiBg, "ivAiBg");
        ViewExtKt.rotate(ivAiBg, (63 & 1) != 0 ? 1400L : 0L, (63 & 2) != 0 ? -1 : 0, (63 & 4) != 0, (63 & 8) != 0 ? null : null, (63 & 16) != 0 ? 0L : 0L, (63 & 32) == 0 ? null : null);
        Interval intervalLife$default = Interval.life$default(new Interval(0L, 100L, TimeUnit.MILLISECONDS, 0L, 0L, 16, null), this, (Lifecycle.Event) null, 2, (Object) null);
        this.interval = intervalLife$default;
        if (intervalLife$default == null || (intervalFinish = intervalLife$default.subscribe(new Function2<Interval, Long, Unit>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisActivity$setupViews$1$1$1
            public final void invoke(@NotNull Interval subscribe, long j) {
                Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Interval interval, Long l) {
                invoke(interval, l.longValue());
                return Unit.a;
            }
        }).finish(new Function2<Interval, Long, Unit>() { // from class: com.qcwireless.smart.ui.mine.ai_analysis.AiHealthAnalysisActivity$setupViews$1$1$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Interval interval, Long l) {
                invoke(interval, l.longValue());
                return Unit.a;
            }

            public final void invoke(@NotNull Interval finish, long j) {
                Intrinsics.checkNotNullParameter(finish, "$this$finish");
                this.this$0.getViewModel().getChatGptHealthData();
            }
        })) == null) {
            return;
        }
        intervalFinish.start();
    }
}
