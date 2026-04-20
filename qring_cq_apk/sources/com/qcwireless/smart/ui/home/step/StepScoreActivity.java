package com.qcwireless.smart.ui.home.step;

import android.os.Bundle;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.location.BDLocation;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.databinding.ActivityStepScoreBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/StepScoreActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "step", "", "calcScore", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityStepScoreBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityStepScoreBinding;", "binding", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StepScoreActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityStepScoreBinding binding;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.step.StepScoreActivity$calcScore$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.step.StepScoreActivity$calcScore$1", f = "StepScoreActivity.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $step;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StepScoreActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, StepScoreActivity stepScoreActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$step = i;
            this.this$0 = stepScoreActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$step, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<Integer> userAge = UserProfileRepository.INSTANCE.getGetInstance().getUserAge();
                final int i2 = this.$step;
                final StepScoreActivity stepScoreActivity = this.this$0;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.step.StepScoreActivity.calcScore.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(int i3, @NotNull Continuation<? super Unit> continuation) {
                        final Ref.IntRef intRef = new Ref.IntRef();
                        final Ref.IntRef intRef2 = new Ref.IntRef();
                        XLog.i(Boxing.boxInt(i3));
                        if (i3 <= 12) {
                            intRef.element = MathKt.roundToInt((i2 / 150) * 1.0f);
                            intRef2.element = 75;
                        } else if (13 <= i3 && i3 < 19) {
                            intRef.element = MathKt.roundToInt((i2 / BDLocation.TypeCoarseLocation) * 1.0f);
                            intRef2.element = 80;
                        } else if (19 <= i3 && i3 < 36) {
                            intRef.element = MathKt.roundToInt((i2 / 187) * 1.0f);
                            intRef2.element = 75;
                        } else if (36 > i3 || i3 >= 60) {
                            intRef.element = MathKt.roundToInt((i2 / 100) * 1.0f);
                            intRef2.element = 55;
                        } else {
                            intRef.element = MathKt.roundToInt((i2 / 125) * 1.0f);
                            intRef2.element = 65;
                        }
                        CoroutineScope coroutineScope2 = coroutineScope;
                        final StepScoreActivity stepScoreActivity2 = stepScoreActivity;
                        ThreadExtKt.ktxRunOnUiDelay(coroutineScope2, 200L, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.step.StepScoreActivity.calcScore.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                                invoke2(coroutineScope3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull CoroutineScope ktxRunOnUiDelay) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUiDelay, "$this$ktxRunOnUiDelay");
                                Ref.IntRef intRef3 = intRef;
                                if (intRef3.element > 100) {
                                    intRef3.element = 100;
                                }
                                ActivityStepScoreBinding activityStepScoreBinding = stepScoreActivity2.binding;
                                ActivityStepScoreBinding activityStepScoreBinding2 = null;
                                if (activityStepScoreBinding == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityStepScoreBinding = null;
                                }
                                activityStepScoreBinding.b.setData(intRef.element, intRef2.element, 70);
                                int i4 = intRef.element;
                                int i5 = intRef2.element;
                                if (i4 > i5) {
                                    ActivityStepScoreBinding activityStepScoreBinding3 = stepScoreActivity2.binding;
                                    if (activityStepScoreBinding3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        activityStepScoreBinding2 = activityStepScoreBinding3;
                                    }
                                    TextView textView = activityStepScoreBinding2.i;
                                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                                    String string = stepScoreActivity2.getString(R.string.ring_text_mine_50_1);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(intRef.element - intRef2.element)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                    textView.setText(str);
                                    return;
                                }
                                if (i4 >= i5) {
                                    ActivityStepScoreBinding activityStepScoreBinding4 = stepScoreActivity2.binding;
                                    if (activityStepScoreBinding4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        activityStepScoreBinding2 = activityStepScoreBinding4;
                                    }
                                    activityStepScoreBinding2.i.setText(stepScoreActivity2.getString(R.string.ring_text_mine_50_3));
                                    return;
                                }
                                ActivityStepScoreBinding activityStepScoreBinding5 = stepScoreActivity2.binding;
                                if (activityStepScoreBinding5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                } else {
                                    activityStepScoreBinding2 = activityStepScoreBinding5;
                                }
                                TextView textView2 = activityStepScoreBinding2.i;
                                StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                                String string2 = stepScoreActivity2.getString(R.string.ring_text_mine_50_2);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                String str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(intRef2.element - intRef.element)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                textView2.setText(str2);
                            }
                        });
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (userAge.collect(flowCollector, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    private final void calcScore(int step) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(step, this, null), 3, null);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityStepScoreBinding activityStepScoreBindingInflate = ActivityStepScoreBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityStepScoreBindingInflate, "inflate(...)");
        this.binding = activityStepScoreBindingInflate;
        if (activityStepScoreBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStepScoreBindingInflate = null;
        }
        ConstraintLayout root = activityStepScoreBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityStepScoreBinding activityStepScoreBinding = this.binding;
        if (activityStepScoreBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStepScoreBinding = null;
        }
        activityStepScoreBinding.h.h.setText(getString(R.string.ring_text_mine_49));
        Bundle extras = getIntent().getExtras();
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("step")) : null;
        Intrinsics.checkNotNull(numValueOf);
        calcScore(numValueOf.intValue());
    }
}
