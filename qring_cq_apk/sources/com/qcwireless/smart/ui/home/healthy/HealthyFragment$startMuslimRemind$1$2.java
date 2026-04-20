package com.qcwireless.smart.ui.home.healthy;

import com.elvishew.xlog.XLog;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.utils.time.Interval;
import com.qcwireless.smart.databinding.FragmentHealthyBinding;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/base/utils/time/Interval;", "it", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class HealthyFragment$startMuslimRemind$1$2 extends Lambda implements Function2<Interval, Long, Unit> {
    final /* synthetic */ int $timeIndex;
    final /* synthetic */ HealthyFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthyFragment$startMuslimRemind$1$2(int i, HealthyFragment healthyFragment) {
        super(2);
        this.$timeIndex = i;
        this.this$0 = healthyFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(Interval this_finish, final HealthyFragment this$0) {
        Intrinsics.checkNotNullParameter(this_finish, "$this_finish");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ThreadExtKt.ktxRunOnUi(this_finish, new Function1<Interval, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$startMuslimRemind$1$2$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Interval interval) {
                invoke2(interval);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Interval ktxRunOnUi) {
                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                this$0.startCountDownTime();
            }
        });
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Interval interval, Long l) {
        invoke(interval, l.longValue());
        return Unit.a;
    }

    public final void invoke(@NotNull final Interval finish, long j) {
        Intrinsics.checkNotNullParameter(finish, "$this$finish");
        XLog.i("倒计时结束，查询当前朝拜是否禁用提醒：" + this.$timeIndex);
        this.this$0.getViewModel().getWorshipTimeStatue(this.$timeIndex);
        FragmentHealthyBinding fragmentHealthyBinding = this.this$0.binding;
        if (fragmentHealthyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHealthyBinding = null;
        }
        SmartRefreshLayout smartRefreshLayout = fragmentHealthyBinding.i;
        final HealthyFragment healthyFragment = this.this$0;
        smartRefreshLayout.postDelayed(new Runnable() { // from class: com.qcwireless.smart.ui.home.healthy.a
            @Override // java.lang.Runnable
            public final void run() {
                HealthyFragment$startMuslimRemind$1$2.invoke$lambda$0(finish, healthyFragment);
            }
        }, 3000L);
    }
}
