package com.qcwireless.smart.ui.home.pressure;

import android.app.Activity;
import android.os.Bundle;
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
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityRingPressureBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.healthy.PressureRepository;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;
import com.qcwireless.smart.ui.base.view.QSwitchButtonView;
import com.qcwireless.smart.ui.home.pressure.RingPressureActivity;
import com.qcwireless.smart.ui.home.pressure.day.DayPressureFragment;
import com.qcwireless.smart.ui.home.pressure.month.MonthPressureFragment;
import com.qcwireless.smart.ui.home.pressure.week.WeekPressureFragment;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R.\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006C"}, d2 = {"Lcom/qcwireless/smart/ui/home/pressure/RingPressureActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroidx/fragment/app/FragmentTransaction;", "transaction", "", "hideFragments", "(Landroidx/fragment/app/FragmentTransaction;)V", "Landroid/app/Activity;", "activity", "", "", "Lcom/haibin/calendarview/Calendar;", "mSchemeDates", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "showCalendarDialog", "(Landroid/app/Activity;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "doCalendar", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "Lcom/qcwireless/smart/databinding/ActivityRingPressureBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityRingPressureBinding;", "binding", "", "b", "[Ljava/lang/String;", "titleList", "Lcom/qcwireless/smart/ui/home/pressure/day/DayPressureFragment;", "c", "Lcom/qcwireless/smart/ui/home/pressure/day/DayPressureFragment;", "dayPressureFragment", "Lcom/qcwireless/smart/ui/home/pressure/week/WeekPressureFragment;", "d", "Lcom/qcwireless/smart/ui/home/pressure/week/WeekPressureFragment;", "weekPressureFragment", "Lcom/qcwireless/smart/ui/home/pressure/month/MonthPressureFragment;", "e", "Lcom/qcwireless/smart/ui/home/pressure/month/MonthPressureFragment;", "monthPressureFragment", "Landroidx/fragment/app/FragmentManager;", "f", "Lkotlin/Lazy;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "fragmentManager", "g", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "map", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "h", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "calendarDialog", "i", "Lcom/oudmon/qc_utils/date/DateUtil;", "clickDate", "CalendarSelectListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RingPressureActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityRingPressureBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String[] titleList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DayPressureFragment dayPressureFragment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public WeekPressureFragment weekPressureFragment;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MonthPressureFragment monthPressureFragment;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public CenterDialog calendarDialog;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy fragmentManager = LazyKt.lazy(new Function0<FragmentManager>() { // from class: com.qcwireless.smart.ui.home.pressure.RingPressureActivity$fragmentManager$2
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

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/home/pressure/RingPressureActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/home/pressure/RingPressureActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
                CenterDialog centerDialog = RingPressureActivity.this.calendarDialog;
                if (centerDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
                    centerDialog = null;
                }
                centerDialog.dismiss();
                final RingPressureActivity ringPressureActivity = RingPressureActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<CalendarSelectListener, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.RingPressureActivity$CalendarSelectListener$onCalendarSelect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(RingPressureActivity.CalendarSelectListener calendarSelectListener) {
                        invoke2(calendarSelectListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull RingPressureActivity.CalendarSelectListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        DateUtil dateUtil = new DateUtil(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                        ringPressureActivity.clickDate = dateUtil;
                        ActivityRingPressureBinding activityRingPressureBinding = null;
                        if (ringPressureActivity.clickDate.futureDate()) {
                            String string = ringPressureActivity.getString(R.string.qc_text_229);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                        } else {
                            ActivityRingPressureBinding activityRingPressureBinding2 = ringPressureActivity.binding;
                            if (activityRingPressureBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityRingPressureBinding = activityRingPressureBinding2;
                            }
                            activityRingPressureBinding.d.select(0, true);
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
        DayPressureFragment dayPressureFragment = this.dayPressureFragment;
        if (dayPressureFragment != null) {
            Intrinsics.checkNotNull(dayPressureFragment);
            transaction.hide(dayPressureFragment);
        }
        WeekPressureFragment weekPressureFragment = this.weekPressureFragment;
        if (weekPressureFragment != null) {
            Intrinsics.checkNotNull(weekPressureFragment);
            transaction.hide(weekPressureFragment);
        }
        MonthPressureFragment monthPressureFragment = this.monthPressureFragment;
        if (monthPressureFragment != null) {
            Intrinsics.checkNotNull(monthPressureFragment);
            transaction.hide(monthPressureFragment);
        }
    }

    private final void showCalendarDialog(Activity activity, Map<String, Calendar> mSchemeDates, final DateUtil date) {
        CenterDialog.Builder builder = new CenterDialog.Builder(activity);
        builder.setContentView(R.layout.layout_dialog_calendar);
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
        qDateMonthSwitchPubuView.setDateListener(new QDateMonthSwitchPubuView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.pressure.RingPressureActivity.showCalendarDialog.1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView.QDateBefore
            public void clickBefore(boolean z, @NotNull final DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                XLog.i(dateUtil.getY_M_D());
                calendarView.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
                final RingPressureActivity ringPressureActivity = this;
                final CalendarView calendarView2 = calendarView;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<AnonymousClass1, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.RingPressureActivity$showCalendarDialog$1$clickBefore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(RingPressureActivity.AnonymousClass1 anonymousClass1) {
                        invoke2(anonymousClass1);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull RingPressureActivity.AnonymousClass1 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        ringPressureActivity.setMap(PressureRepository.INSTANCE.getGetInstance().calendarPressure(dateUtil.getYear(), dateUtil.getMonth()));
                        calendarView2.setSchemeDate(ringPressureActivity.getMap());
                    }
                });
            }
        });
        calendarView.setSchemeDate(mSchemeDates);
        calendarView.scrollToCalendar(date.getYear(), date.getMonth(), date.getDay());
        calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.x6.a
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                RingPressureActivity.showCalendarDialog$lambda$2(date, qDateMonthSwitchPubuView, this, calendarView, i, i2);
            }
        });
        calendarView.setOnCalendarSelectListener(new CalendarSelectListener());
        calendarView.setBackground(SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5));
        calendarView.setSelectedColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.white), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setTextColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_show_4), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCalendarDialog$lambda$2(DateUtil date, QDateMonthSwitchPubuView qDateMonthSwitchPubuView, RingPressureActivity this$0, final CalendarView calendarView, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i, i2, date.getDay());
        XLog.i(dateUtil.getY_M_D());
        qDateMonthSwitchPubuView.setMonth(new DateUtil(i, i2, dateUtil.getDay()));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<RingPressureActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.RingPressureActivity$showCalendarDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RingPressureActivity ringPressureActivity) {
                invoke2(ringPressureActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RingPressureActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(PressureRepository.INSTANCE.getGetInstance().calendarPressure(i, i2));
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
        ActivityRingPressureBinding activityRingPressureBindingInflate = ActivityRingPressureBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityRingPressureBindingInflate, "inflate(...)");
        this.binding = activityRingPressureBindingInflate;
        if (activityRingPressureBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRingPressureBindingInflate = null;
        }
        ConstraintLayout root = activityRingPressureBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void setMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        setStatusBarBackground(R.color.pressure_bg);
        String string = getString(R.string.qc_text_117);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.qc_text_105);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.qc_text_106);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.titleList = new String[]{string, string2, string3};
        ActivityRingPressureBinding activityRingPressureBinding = this.binding;
        String[] strArr = null;
        if (activityRingPressureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRingPressureBinding = null;
        }
        activityRingPressureBinding.e.h.setText(getString(R.string.qc_text_6666561));
        ViewKt.gone(activityRingPressureBinding.e.b);
        QSwitchButtonView qSwitchButtonView = activityRingPressureBinding.d;
        String[] strArr2 = this.titleList;
        if (strArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleList");
        } else {
            strArr = strArr2;
        }
        qSwitchButtonView.setTitle(strArr);
        activityRingPressureBinding.d.select(0, true);
        activityRingPressureBinding.d.setActivity(this);
        activityRingPressureBinding.d.setOnTabSelectedListener(new QSwitchButtonView.OnTabSelectedListener() { // from class: com.qcwireless.smart.ui.home.pressure.RingPressureActivity$setupViews$1$1
            @Override // com.qcwireless.smart.ui.base.view.QSwitchButtonView.OnTabSelectedListener
            public void onTabSelected(int index) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.a.getFragmentManager().beginTransaction();
                RingPressureActivity ringPressureActivity = this.a;
                Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
                ringPressureActivity.hideFragments(fragmentTransactionBeginTransaction);
                if (index != 0) {
                    if (index != 1) {
                        if (index == 2) {
                            if (ringPressureActivity.monthPressureFragment == null) {
                                ringPressureActivity.monthPressureFragment = MonthPressureFragment.INSTANCE.newInstance();
                                int i = R.id.stepContainer;
                                MonthPressureFragment monthPressureFragment = ringPressureActivity.monthPressureFragment;
                                Intrinsics.checkNotNull(monthPressureFragment);
                                fragmentTransactionBeginTransaction.add(i, monthPressureFragment);
                            } else {
                                MonthPressureFragment monthPressureFragment2 = ringPressureActivity.monthPressureFragment;
                                Intrinsics.checkNotNull(monthPressureFragment2);
                                fragmentTransactionBeginTransaction.show(monthPressureFragment2);
                            }
                        }
                    } else if (ringPressureActivity.weekPressureFragment == null) {
                        ringPressureActivity.weekPressureFragment = WeekPressureFragment.INSTANCE.newInstance();
                        int i2 = R.id.stepContainer;
                        WeekPressureFragment weekPressureFragment = ringPressureActivity.weekPressureFragment;
                        Intrinsics.checkNotNull(weekPressureFragment);
                        fragmentTransactionBeginTransaction.add(i2, weekPressureFragment);
                    } else {
                        WeekPressureFragment weekPressureFragment2 = ringPressureActivity.weekPressureFragment;
                        Intrinsics.checkNotNull(weekPressureFragment2);
                        fragmentTransactionBeginTransaction.show(weekPressureFragment2);
                    }
                } else if (ringPressureActivity.dayPressureFragment == null) {
                    ringPressureActivity.dayPressureFragment = DayPressureFragment.INSTANCE.newInstance();
                    int i3 = R.id.stepContainer;
                    DayPressureFragment dayPressureFragment = ringPressureActivity.dayPressureFragment;
                    Intrinsics.checkNotNull(dayPressureFragment);
                    fragmentTransactionBeginTransaction.add(i3, dayPressureFragment);
                } else {
                    DayPressureFragment dayPressureFragment2 = ringPressureActivity.dayPressureFragment;
                    Intrinsics.checkNotNull(dayPressureFragment2);
                    fragmentTransactionBeginTransaction.show(dayPressureFragment2);
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        });
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<RingPressureActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.RingPressureActivity.setupViews.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RingPressureActivity ringPressureActivity) {
                invoke2(ringPressureActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RingPressureActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(PressureRepository.INSTANCE.getGetInstance().calendarPressure(new DateUtil().getYear(), new DateUtil().getMonth()));
            }
        });
    }
}
