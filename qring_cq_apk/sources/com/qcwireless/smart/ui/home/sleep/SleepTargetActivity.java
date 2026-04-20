package com.qcwireless.smart.ui.home.sleep;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.GoalSettingEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivitySleepTargetBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.view.CircularSeekBar;
import com.qcwireless.smart.ui.home.sleep.SleepTargetActivity;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u0003J\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/SleepTargetActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "minutes", "convertMinutesToAngle", "(I)I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "time1", "time2", "", "calculateAngleDifference", "(II)F", "minutesToAngle", "(I)F", "Lcom/qcwireless/smart/databinding/ActivitySleepTargetBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivitySleepTargetBinding;", "binding", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "b", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "target", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SleepTargetActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivitySleepTargetBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public TargetEntity target = new TargetEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), 10000, 200.0f, 5.0f, 1.5f, 8.0f, 1320, 540, 660);

    private final int convertMinutesToAngle(int minutes) {
        return MathKt.roundToInt(((minutes * 0.25f) + 270) % 360);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$0(ActivitySleepTargetBinding this_run, final SleepTargetActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ThreadExtKt.ktxRunOnBgSingleAnother(this_run, new Function1<ActivitySleepTargetBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.SleepTargetActivity$setupViews$2$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ActivitySleepTargetBinding activitySleepTargetBinding) {
                invoke2(activitySleepTargetBinding);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ActivitySleepTargetBinding ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                UserProfileRepository.INSTANCE.getGetInstance().insertTarget(this.this$0.target);
            }
        });
        EventBus.getDefault().post(new GoalSettingEvent(1));
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$1(SleepTargetActivity this$0, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        float f3 = 360;
        float f4 = 1440;
        float f5 = (((f + 90) % f3) / f3) * f4;
        float f6 = ((f2 / f3) * f4) + f5;
        int i = (int) f5;
        int i2 = (int) (f6 % f4);
        int i3 = i2 > i ? i2 - i : (1440 - i) + i2;
        ActivitySleepTargetBinding activitySleepTargetBinding = this$0.binding;
        ActivitySleepTargetBinding activitySleepTargetBinding2 = null;
        if (activitySleepTargetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepTargetBinding = null;
        }
        TextView textView = activitySleepTargetBinding.f;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = this$0.getString(R.string.ring_text_mine_69);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{DateUtil.dayMinToStrShow(i3, this$0.getString(R.string.qc_text_90), this$0.getString(R.string.qc_text_91))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        if (z) {
            this$0.target.setSleepEnd(i2);
            ActivitySleepTargetBinding activitySleepTargetBinding3 = this$0.binding;
            if (activitySleepTargetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activitySleepTargetBinding2 = activitySleepTargetBinding3;
            }
            activitySleepTargetBinding2.g.setText(DateUtil.dayMinToStr(i2));
        } else {
            ActivitySleepTargetBinding activitySleepTargetBinding4 = this$0.binding;
            if (activitySleepTargetBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activitySleepTargetBinding2 = activitySleepTargetBinding4;
            }
            activitySleepTargetBinding2.h.setText(DateUtil.dayMinToStr(i));
            this$0.target.setSleepStart(i);
        }
        this$0.target.setSleepDuration(i3);
    }

    public final float calculateAngleDifference(int time1, int time2) {
        float fAbs = Math.abs(minutesToAngle(time1) - minutesToAngle(time2));
        float f = 360;
        float f2 = fAbs % f;
        return f2 > 180.0f ? f - f2 : f2;
    }

    public final float minutesToAngle(int minutes) {
        return ((minutes * 0.25f) + 270) % 360;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySleepTargetBinding activitySleepTargetBindingInflate = ActivitySleepTargetBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activitySleepTargetBindingInflate, "inflate(...)");
        this.binding = activitySleepTargetBindingInflate;
        if (activitySleepTargetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepTargetBindingInflate = null;
        }
        ConstraintLayout root = activitySleepTargetBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<SleepTargetActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.SleepTargetActivity.setupViews.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepTargetActivity sleepTargetActivity) {
                invoke2(sleepTargetActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SleepTargetActivity ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                TargetEntity targetEntityQueryTarget = UserProfileRepository.INSTANCE.getGetInstance().queryTarget();
                if (targetEntityQueryTarget != null) {
                    ktxRunOnBgSingleAnother.target = targetEntityQueryTarget;
                }
            }
        });
        final ActivitySleepTargetBinding activitySleepTargetBinding = this.binding;
        ActivitySleepTargetBinding activitySleepTargetBinding2 = null;
        if (activitySleepTargetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepTargetBinding = null;
        }
        activitySleepTargetBinding.d.h.setText(getString(R.string.ring_text_mine_68));
        ViewKt.visible(activitySleepTargetBinding.d.g);
        activitySleepTargetBinding.d.g.setText(getString(R.string.qc_text_79));
        activitySleepTargetBinding.d.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.b7.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepTargetActivity.setupViews$lambda$2$lambda$0(activitySleepTargetBinding, this, view);
            }
        });
        activitySleepTargetBinding.c.setInit(convertMinutesToAngle(this.target.getSleepStart()), MathKt.roundToInt(calculateAngleDifference(this.target.getSleepStart(), this.target.getSleepEnd())));
        activitySleepTargetBinding.c.setListener(new CircularSeekBar.OnProgressChangeListener() { // from class: com.realsil.sdk.bbpro.b7.g
            @Override // com.qcwireless.smart.ui.base.view.CircularSeekBar.OnProgressChangeListener
            public final void onProgressChange(float f, float f2, boolean z) {
                SleepTargetActivity.setupViews$lambda$2$lambda$1(this.a, f, f2, z);
            }
        });
        ActivitySleepTargetBinding activitySleepTargetBinding3 = this.binding;
        if (activitySleepTargetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepTargetBinding3 = null;
        }
        activitySleepTargetBinding3.h.setText(DateUtil.dayMinToStr(this.target.getSleepStart()));
        ActivitySleepTargetBinding activitySleepTargetBinding4 = this.binding;
        if (activitySleepTargetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepTargetBinding4 = null;
        }
        activitySleepTargetBinding4.g.setText(DateUtil.dayMinToStr(this.target.getSleepEnd()));
        ActivitySleepTargetBinding activitySleepTargetBinding5 = this.binding;
        if (activitySleepTargetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySleepTargetBinding2 = activitySleepTargetBinding5;
        }
        TextView textView = activitySleepTargetBinding2.f;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = getString(R.string.ring_text_mine_69);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{DateUtil.dayMinToStrShow(this.target.getSleepDuration(), getString(R.string.qc_text_90), getString(R.string.qc_text_91))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }
}
