package com.qcwireless.smart.ui.home.step;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.elvishew.xlog.XLog;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.event.CalendarNotifyEvent;
import com.qcwireless.smart.base.event.DeviceSyncTodayStepsAndDetailEvent;
import com.qcwireless.smart.base.event.ShareEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityStepBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;
import com.qcwireless.smart.ui.base.view.QSwitchButtonView;
import com.qcwireless.smart.ui.home.step.StepActivity;
import com.qcwireless.smart.ui.home.step.day.RingDayStepFragment;
import com.qcwireless.smart.ui.home.step.month.MonthStepFragment;
import com.qcwireless.smart.ui.home.step.week.WeekStepFragment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0019\u0010\u0003J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R.\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/StepActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroidx/fragment/app/FragmentTransaction;", "transaction", "", "hideFragments", "(Landroidx/fragment/app/FragmentTransaction;)V", "Landroid/app/Activity;", "activity", "", "", "Lcom/haibin/calendarview/Calendar;", "mSchemeDates", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "showCalendarDialog", "(Landroid/app/Activity;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "onDestroy", "doCalendar", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "Lcom/qcwireless/smart/databinding/ActivityStepBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityStepBinding;", "binding", "", "b", "[Ljava/lang/String;", "titleList", "Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment;", "c", "Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment;", "dayStepFragment", "Lcom/qcwireless/smart/ui/home/step/week/WeekStepFragment;", "d", "Lcom/qcwireless/smart/ui/home/step/week/WeekStepFragment;", "weekStepFragment", "Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragment;", "e", "Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragment;", "monthStepFragment", "Landroidx/fragment/app/FragmentManager;", "f", "Lkotlin/Lazy;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "fragmentManager", "g", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "map", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "h", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "calendarDialog", "i", "Lcom/oudmon/qc_utils/date/DateUtil;", "clickDate", "CalendarSelectListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepActivity.kt\ncom/qcwireless/smart/ui/home/step/StepActivity\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,279:1\n16#2,9:280\n25#2,2:290\n86#2,38:292\n27#2:330\n1#3:289\n*S KotlinDebug\n*F\n+ 1 StepActivity.kt\ncom/qcwireless/smart/ui/home/step/StepActivity\n*L\n84#1:280,9\n84#1:290,2\n84#1:292,38\n84#1:330\n84#1:289\n*E\n"})
public final class StepActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityStepBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String[] titleList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public RingDayStepFragment dayStepFragment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public WeekStepFragment weekStepFragment;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MonthStepFragment monthStepFragment;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public CenterDialog calendarDialog;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy fragmentManager = LazyKt.lazy(new Function0<FragmentManager>() { // from class: com.qcwireless.smart.ui.home.step.StepActivity$fragmentManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final FragmentManager invoke() {
            FragmentManager supportFragmentManager = this.this$0.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            return supportFragmentManager;
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Map map = new HashMap();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public DateUtil clickDate = new DateUtil();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/StepActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/home/step/StepActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class CalendarSelectListener implements CalendarView.OnCalendarSelectListener {
        public CalendarSelectListener() {
        }

        @Override // com.haibin.calendarview.CalendarView.OnCalendarSelectListener
        public void onCalendarOutOfRange(@NotNull Calendar calendar) {
            Intrinsics.checkNotNullParameter(calendar, "calendar");
        }

        @Override // com.haibin.calendarview.CalendarView.OnCalendarSelectListener
        public void onCalendarSelect(@NotNull final Calendar calendar, boolean isClick) {
            Intrinsics.checkNotNullParameter(calendar, "calendar");
            if (isClick) {
                CenterDialog centerDialog = StepActivity.this.calendarDialog;
                if (centerDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
                    centerDialog = null;
                }
                centerDialog.dismiss();
                final StepActivity stepActivity = StepActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<CalendarSelectListener, Unit>() { // from class: com.qcwireless.smart.ui.home.step.StepActivity$CalendarSelectListener$onCalendarSelect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(StepActivity.CalendarSelectListener calendarSelectListener) {
                        invoke2(calendarSelectListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull StepActivity.CalendarSelectListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        DateUtil dateUtil = new DateUtil(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                        stepActivity.clickDate = dateUtil;
                        ActivityStepBinding activityStepBinding = null;
                        if (stepActivity.clickDate.futureDate()) {
                            String string = stepActivity.getString(R.string.qc_text_229);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                        } else {
                            ActivityStepBinding activityStepBinding2 = stepActivity.binding;
                            if (activityStepBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityStepBinding = activityStepBinding2;
                            }
                            activityStepBinding.d.select(0, true);
                            EventBus.getDefault().post(new CalendarNotifyEvent(dateUtil));
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentManager getFragmentManager() {
        return (FragmentManager) this.fragmentManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideFragments(FragmentTransaction transaction) {
        RingDayStepFragment ringDayStepFragment = this.dayStepFragment;
        if (ringDayStepFragment != null) {
            Intrinsics.checkNotNull(ringDayStepFragment);
            transaction.hide(ringDayStepFragment);
        }
        WeekStepFragment weekStepFragment = this.weekStepFragment;
        if (weekStepFragment != null) {
            Intrinsics.checkNotNull(weekStepFragment);
            transaction.hide(weekStepFragment);
        }
        MonthStepFragment monthStepFragment = this.monthStepFragment;
        if (monthStepFragment != null) {
            Intrinsics.checkNotNull(monthStepFragment);
            transaction.hide(monthStepFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$0(View view) {
        EventBus.getDefault().post(new ShareEvent(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$1(StepActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) StepGuideActivity.class);
        for (Pair pair : arrayList) {
            if (pair != null) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if (second instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                } else if (second instanceof Byte) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                } else if (second instanceof Character) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                } else if (second instanceof Short) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                } else if (second instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                } else if (second instanceof Long) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                } else if (second instanceof Float) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                } else if (second instanceof Double) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                } else if (second instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                } else if (second instanceof CharSequence) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                } else if (second instanceof Parcelable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else if (second instanceof Object[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof ArrayList) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof Serializable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof boolean[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                } else if (second instanceof byte[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                } else if (second instanceof short[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                } else if (second instanceof char[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                } else if (second instanceof int[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                } else if (second instanceof long[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                } else if (second instanceof float[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                } else if (second instanceof double[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                } else if (second instanceof Bundle) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                } else if (second instanceof Intent) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else {
                    Unit unit = Unit.a;
                }
            }
        }
        this$0.startActivity(intent);
    }

    private final void showCalendarDialog(Activity activity, Map<String, Calendar> mSchemeDates, final DateUtil date) {
        CenterDialog.Builder builder = new CenterDialog.Builder(activity);
        builder.setContentView(R.layout.layout_dialog_calendar_target);
        CenterDialog centerDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(centerDialogCreate, "create(...)");
        this.calendarDialog = centerDialogCreate;
        CenterDialog centerDialog = null;
        if (centerDialogCreate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
            centerDialogCreate = null;
        }
        centerDialogCreate.show();
        CenterDialog centerDialog2 = this.calendarDialog;
        if (centerDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
        } else {
            centerDialog = centerDialog2;
        }
        View contentView = centerDialog.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        final QDateMonthSwitchPubuView qDateMonthSwitchPubuView = (QDateMonthSwitchPubuView) contentView.findViewById(R.id.qc_dialog_date_change);
        final CalendarView calendarView = (CalendarView) contentView.findViewById(R.id.calendarView);
        qDateMonthSwitchPubuView.setShowFuture(true);
        qDateMonthSwitchPubuView.setMonth(date);
        qDateMonthSwitchPubuView.setDateListener(new QDateMonthSwitchPubuView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.step.StepActivity.showCalendarDialog.1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView.QDateBefore
            public void clickBefore(boolean z, @NotNull final DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                XLog.i(dateUtil.getY_M_D());
                calendarView.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
                final StepActivity stepActivity = this;
                final CalendarView calendarView2 = calendarView;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<AnonymousClass1, Unit>() { // from class: com.qcwireless.smart.ui.home.step.StepActivity$showCalendarDialog$1$clickBefore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(StepActivity.AnonymousClass1 anonymousClass1) {
                        invoke2(anonymousClass1);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull StepActivity.AnonymousClass1 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        stepActivity.setMap(StepDetailRepository.INSTANCE.getGetInstance().calendarStepDetail(dateUtil.getYear(), dateUtil.getMonth()));
                        calendarView2.setSchemeDate(stepActivity.getMap());
                    }
                });
            }
        });
        calendarView.setSchemeDate(mSchemeDates);
        calendarView.scrollToCalendar(date.getYear(), date.getMonth(), date.getDay());
        calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.j7.a
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                StepActivity.showCalendarDialog$lambda$4(date, qDateMonthSwitchPubuView, this, calendarView, i, i2);
            }
        });
        calendarView.setOnCalendarSelectListener(new CalendarSelectListener());
        calendarView.setBackground(SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5));
        calendarView.setSchemeColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setSelectedColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setTextColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_show_4), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCalendarDialog$lambda$4(DateUtil date, QDateMonthSwitchPubuView qDateMonthSwitchPubuView, StepActivity this$0, final CalendarView calendarView, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i, i2, date.getDay());
        XLog.i(dateUtil.getY_M_D());
        qDateMonthSwitchPubuView.setMonth(new DateUtil(i, i2, dateUtil.getDay()));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<StepActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.step.StepActivity$showCalendarDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StepActivity stepActivity) {
                invoke2(stepActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull StepActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(StepDetailRepository.INSTANCE.getGetInstance().calendarStepDetail(i, i2));
                calendarView.setSchemeDate(ktxRunOnBgSingle.getMap());
            }
        });
    }

    public final void doCalendar(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.clickDate = date;
        showCalendarDialog(this, this.map, date);
    }

    @NotNull
    public final Map<String, Calendar> getMap() {
        return this.map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityStepBinding activityStepBindingInflate = ActivityStepBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityStepBindingInflate, "inflate(...)");
        this.binding = activityStepBindingInflate;
        if (activityStepBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStepBindingInflate = null;
        }
        ConstraintLayout root = activityStepBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().post(new DeviceSyncTodayStepsAndDetailEvent());
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    public final void setMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        setStatusBarBackground(R.color.step_bg);
        String string = getString(R.string.qc_text_117);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.qc_text_105);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.qc_text_106);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.titleList = new String[]{string, string2, string3};
        ActivityStepBinding activityStepBinding = this.binding;
        String[] strArr = null;
        if (activityStepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStepBinding = null;
        }
        activityStepBinding.e.h.setText(getString(R.string.qc_text_6666066));
        ViewKt.gone(activityStepBinding.e.b);
        QSwitchButtonView qSwitchButtonView = activityStepBinding.d;
        String[] strArr2 = this.titleList;
        if (strArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleList");
        } else {
            strArr = strArr2;
        }
        qSwitchButtonView.setTitle(strArr);
        activityStepBinding.d.select(0, true);
        activityStepBinding.d.setActivity(this);
        ViewKt.visible(activityStepBinding.e.g);
        activityStepBinding.e.g.setBackgroundResource(R.mipmap.app_desp);
        ViewKt.visible(activityStepBinding.e.c);
        activityStepBinding.e.c.setBackgroundResource(R.mipmap.app_share);
        activityStepBinding.e.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.j7.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StepActivity.setupViews$lambda$2$lambda$0(view);
            }
        });
        activityStepBinding.e.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.j7.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StepActivity.setupViews$lambda$2$lambda$1(this.a, view);
            }
        });
        activityStepBinding.d.setOnTabSelectedListener(new QSwitchButtonView.OnTabSelectedListener() { // from class: com.qcwireless.smart.ui.home.step.StepActivity$setupViews$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSwitchButtonView.OnTabSelectedListener
            public void onTabSelected(int index) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.a.getFragmentManager().beginTransaction();
                StepActivity stepActivity = this.a;
                Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
                stepActivity.hideFragments(fragmentTransactionBeginTransaction);
                if (index != 0) {
                    if (index != 1) {
                        if (index == 2) {
                            if (stepActivity.monthStepFragment == null) {
                                stepActivity.monthStepFragment = MonthStepFragment.INSTANCE.newInstance();
                                int i = R.id.stepContainer;
                                MonthStepFragment monthStepFragment = stepActivity.monthStepFragment;
                                Intrinsics.checkNotNull(monthStepFragment);
                                fragmentTransactionBeginTransaction.add(i, monthStepFragment);
                            } else {
                                MonthStepFragment monthStepFragment2 = stepActivity.monthStepFragment;
                                Intrinsics.checkNotNull(monthStepFragment2);
                                fragmentTransactionBeginTransaction.show(monthStepFragment2);
                            }
                        }
                    } else if (stepActivity.weekStepFragment == null) {
                        stepActivity.weekStepFragment = WeekStepFragment.INSTANCE.newInstance();
                        int i2 = R.id.stepContainer;
                        WeekStepFragment weekStepFragment = stepActivity.weekStepFragment;
                        Intrinsics.checkNotNull(weekStepFragment);
                        fragmentTransactionBeginTransaction.add(i2, weekStepFragment);
                    } else {
                        WeekStepFragment weekStepFragment2 = stepActivity.weekStepFragment;
                        Intrinsics.checkNotNull(weekStepFragment2);
                        fragmentTransactionBeginTransaction.show(weekStepFragment2);
                    }
                } else if (stepActivity.dayStepFragment == null) {
                    stepActivity.dayStepFragment = RingDayStepFragment.INSTANCE.newInstance();
                    int i3 = R.id.stepContainer;
                    RingDayStepFragment ringDayStepFragment = stepActivity.dayStepFragment;
                    Intrinsics.checkNotNull(ringDayStepFragment);
                    fragmentTransactionBeginTransaction.add(i3, ringDayStepFragment);
                } else {
                    RingDayStepFragment ringDayStepFragment2 = stepActivity.dayStepFragment;
                    Intrinsics.checkNotNull(ringDayStepFragment2);
                    fragmentTransactionBeginTransaction.show(ringDayStepFragment2);
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        });
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<StepActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.step.StepActivity.setupViews.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StepActivity stepActivity) {
                invoke2(stepActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull StepActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(StepDetailRepository.INSTANCE.getGetInstance().calendarStepDetail(new DateUtil().getYear(), new DateUtil().getMonth()));
            }
        });
    }
}
