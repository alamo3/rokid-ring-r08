package com.qcwireless.smart.ui.home.muslim.fragment;

import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.base.utils.time.Interval;
import com.qcwireless.smart.databinding.FragmentMuslimDetailBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/base/utils/time/Interval;", "it", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class MuslimDetailFragment$startMuslimRemind$1$2 extends Lambda implements Function2<Interval, Long, Unit> {
    final /* synthetic */ MuslimDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MuslimDetailFragment$startMuslimRemind$1$2(MuslimDetailFragment muslimDetailFragment) {
        super(2);
        this.this$0 = muslimDetailFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(MuslimDetailFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getMViewModel().queryAllWorshipTimesAndInsert();
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Interval interval, Long l) {
        invoke(interval, l.longValue());
        return Unit.a;
    }

    public final void invoke(@NotNull Interval finish, long j) {
        Intrinsics.checkNotNullParameter(finish, "$this$finish");
        XLog.i("倒计时结束");
        FragmentMuslimDetailBinding fragmentMuslimDetailBinding = this.this$0.binding;
        if (fragmentMuslimDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMuslimDetailBinding = null;
        }
        RecyclerView recyclerView = fragmentMuslimDetailBinding.d;
        final MuslimDetailFragment muslimDetailFragment = this.this$0;
        recyclerView.postDelayed(new Runnable() { // from class: com.qcwireless.smart.ui.home.muslim.fragment.a
            @Override // java.lang.Runnable
            public final void run() {
                MuslimDetailFragment$startMuslimRemind$1$2.invoke$lambda$0(muslimDetailFragment);
            }
        }, 500L);
    }
}
