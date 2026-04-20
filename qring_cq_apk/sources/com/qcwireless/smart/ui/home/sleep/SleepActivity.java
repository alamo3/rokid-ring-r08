package com.qcwireless.smart.ui.home.sleep;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.elvishew.xlog.XLog;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.event.CalendarNotifyEvent;
import com.qcwireless.smart.base.event.ShareEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivitySleepBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;
import com.qcwireless.smart.ui.base.view.QSwitchButtonView;
import com.qcwireless.smart.ui.base.view.pop.WPopup;
import com.qcwireless.smart.ui.base.view.pop.WPopupModel;
import com.qcwireless.smart.ui.home.sleep.SleepActivity;
import com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment;
import com.qcwireless.smart.ui.home.sleep.month.MonthSleepFragment;
import com.qcwireless.smart.ui.home.sleep.week.WeekSleepFragment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0017H\u0015¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\u0003J\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0003J\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R.\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010H\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/SleepActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/view/View;", "view", "", "showPopWindow", "(Landroid/view/View;)V", "Landroidx/fragment/app/FragmentTransaction;", "transaction", "hideFragments", "(Landroidx/fragment/app/FragmentTransaction;)V", "Landroid/app/Activity;", "activity", "", "", "Lcom/haibin/calendarview/Calendar;", "mSchemeDates", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "showCalendarDialog", "(Landroid/app/Activity;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "setupViews", "calcCalendar", "doCalendar", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "Lcom/qcwireless/smart/databinding/ActivitySleepBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivitySleepBinding;", "binding", "", "b", "[Ljava/lang/String;", "titleList", "Lcom/qcwireless/smart/ui/home/sleep/day/RingDaySleepFragment;", "c", "Lcom/qcwireless/smart/ui/home/sleep/day/RingDaySleepFragment;", "daySleepFragment", "Lcom/qcwireless/smart/ui/home/sleep/week/WeekSleepFragment;", "d", "Lcom/qcwireless/smart/ui/home/sleep/week/WeekSleepFragment;", "weekSleepFragment", "Lcom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragment;", "e", "Lcom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragment;", "monthSleepFragment", "Landroidx/fragment/app/FragmentManager;", "f", "Lkotlin/Lazy;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "fragmentManager", "g", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "map", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "h", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "calendarDialog", "i", "Lcom/oudmon/qc_utils/date/DateUtil;", "selectDate", "CalendarSelectListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SleepActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivitySleepBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String[] titleList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public RingDaySleepFragment daySleepFragment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public WeekSleepFragment weekSleepFragment;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MonthSleepFragment monthSleepFragment;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public CenterDialog calendarDialog;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy fragmentManager = LazyKt.lazy(new Function0<FragmentManager>() { // from class: com.qcwireless.smart.ui.home.sleep.SleepActivity$fragmentManager$2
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
    public DateUtil selectDate = new DateUtil();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/SleepActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/home/sleep/SleepActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
                CenterDialog centerDialog = SleepActivity.this.calendarDialog;
                if (centerDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
                    centerDialog = null;
                }
                centerDialog.dismiss();
                final SleepActivity sleepActivity = SleepActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<CalendarSelectListener, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.SleepActivity$CalendarSelectListener$onCalendarSelect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SleepActivity.CalendarSelectListener calendarSelectListener) {
                        invoke2(calendarSelectListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull SleepActivity.CalendarSelectListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        DateUtil dateUtil = new DateUtil(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                        sleepActivity.selectDate = dateUtil;
                        ActivitySleepBinding activitySleepBinding = null;
                        if (dateUtil.futureDate()) {
                            String string = sleepActivity.getString(R.string.qc_text_229);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                        } else {
                            ActivitySleepBinding activitySleepBinding2 = sleepActivity.binding;
                            if (activitySleepBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activitySleepBinding = activitySleepBinding2;
                            }
                            activitySleepBinding.c.select(0, true);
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
        RingDaySleepFragment ringDaySleepFragment = this.daySleepFragment;
        if (ringDaySleepFragment != null) {
            Intrinsics.checkNotNull(ringDaySleepFragment);
            transaction.hide(ringDaySleepFragment);
        }
        WeekSleepFragment weekSleepFragment = this.weekSleepFragment;
        if (weekSleepFragment != null) {
            Intrinsics.checkNotNull(weekSleepFragment);
            transaction.hide(weekSleepFragment);
        }
        MonthSleepFragment monthSleepFragment = this.monthSleepFragment;
        if (monthSleepFragment != null) {
            Intrinsics.checkNotNull(monthSleepFragment);
            transaction.hide(monthSleepFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$0(SleepActivity this$0, ActivitySleepBinding this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        TextView tvRightText = this_run.d.g;
        Intrinsics.checkNotNullExpressionValue(tvRightText, "tvRightText");
        this$0.showPopWindow(tvRightText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$1(View view) {
        EventBus.getDefault().post(new ShareEvent(2));
    }

    private final void showCalendarDialog(Activity activity, Map<String, Calendar> mSchemeDates, final DateUtil date) {
        CenterDialog.Builder builder = new CenterDialog.Builder(activity);
        builder.setContentView(R.layout.layout_dialog_calendar_sleep_target);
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
        qDateMonthSwitchPubuView.setDateListener(new QDateMonthSwitchPubuView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.sleep.SleepActivity.showCalendarDialog.1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView.QDateBefore
            public void clickBefore(boolean z, @NotNull final DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                XLog.i(dateUtil.getY_M_D());
                calendarView.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
                final SleepActivity sleepActivity = this;
                final CalendarView calendarView2 = calendarView;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<C10131, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.SleepActivity$showCalendarDialog$1$clickBefore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SleepActivity.C10131 c10131) {
                        invoke2(c10131);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull SleepActivity.C10131 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        sleepActivity.setMap(SleepDetailRepository.INSTANCE.getGetInstance().calendarSleep(dateUtil.getYear(), dateUtil.getMonth()));
                        calendarView2.setSchemeDate(sleepActivity.getMap());
                    }
                });
            }
        });
        calendarView.setSchemeDate(mSchemeDates);
        calendarView.scrollToCalendar(date.getYear(), date.getMonth(), date.getDay());
        calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.b7.c
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                SleepActivity.showCalendarDialog$lambda$4(date, qDateMonthSwitchPubuView, this, calendarView, i, i2);
            }
        });
        calendarView.setOnCalendarSelectListener(new CalendarSelectListener());
        calendarView.setBackground(SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5));
        calendarView.setSchemeColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setSelectedColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setTextColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_show_4), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCalendarDialog$lambda$4(DateUtil date, QDateMonthSwitchPubuView qDateMonthSwitchPubuView, SleepActivity this$0, final CalendarView calendarView, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i, i2, date.getDay());
        XLog.i(dateUtil.getY_M_D());
        qDateMonthSwitchPubuView.setMonth(new DateUtil(i, i2, dateUtil.getDay()));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<SleepActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.SleepActivity$showCalendarDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepActivity sleepActivity) {
                invoke2(sleepActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SleepActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(SleepDetailRepository.INSTANCE.getGetInstance().calendarSleep(i, i2));
                calendarView.setSchemeDate(ktxRunOnBgSingle.getMap());
            }
        });
    }

    private final void showPopWindow(View view) {
        String string = getString(R.string.ring_text_heart_1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        WPopupModel wPopupModel = new WPopupModel(string, 0, 2, null);
        String string2 = getString(R.string.ring_text_mine_68);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        new WPopup.Builder(this).setData(CollectionsKt.mutableListOf(wPopupModel, new WPopupModel(string2, 0, 2, null))).setCancelable(true).setPopupOrientation("VERTICAL").setDividerColor(SkinCompatResources.getColor(this, R.color.heart_common_1)).setPopupBgColor(ContextCompat.getColor(this, R.color.heart_pup_bg)).setOnItemClickListener(new WPopup.Builder.OnItemClickListener() { // from class: com.qcwireless.smart.ui.home.sleep.SleepActivity$showPopWindow$pop$1
            @Override // com.qcwireless.smart.ui.base.view.pop.WPopup.Builder.OnItemClickListener
            public void onItemClick(@NotNull View view2, int position) {
                Intrinsics.checkNotNullParameter(view2, "view");
                if (position == 0) {
                    SleepActivity sleepActivity = this.a;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(sleepActivity, (Class<?>) SleepGuideActivity.class);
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
                    sleepActivity.startActivity(intent);
                    return;
                }
                if (position != 1) {
                    return;
                }
                SleepActivity sleepActivity2 = this.a;
                ArrayList<Pair> arrayList2 = new ArrayList();
                Intent intent2 = new Intent(sleepActivity2, (Class<?>) SleepTargetActivity.class);
                for (Pair pair2 : arrayList2) {
                    if (pair2 != null) {
                        String str2 = (String) pair2.getFirst();
                        Object second2 = pair2.getSecond();
                        if (second2 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).intValue()), "putExtra(...)");
                        } else if (second2 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).byteValue()), "putExtra(...)");
                        } else if (second2 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Character) second2).charValue()), "putExtra(...)");
                        } else if (second2 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).shortValue()), "putExtra(...)");
                        } else if (second2 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Boolean) second2).booleanValue()), "putExtra(...)");
                        } else if (second2 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).longValue()), "putExtra(...)");
                        } else if (second2 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).floatValue()), "putExtra(...)");
                        } else if (second2 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).doubleValue()), "putExtra(...)");
                        } else if (second2 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (String) second2), "putExtra(...)");
                        } else if (second2 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (CharSequence) second2), "putExtra(...)");
                        } else if (second2 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                        } else if (second2 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                        } else if (second2 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                        } else if (second2 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                        } else if (second2 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (boolean[]) second2), "putExtra(...)");
                        } else if (second2 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (byte[]) second2), "putExtra(...)");
                        } else if (second2 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (short[]) second2), "putExtra(...)");
                        } else if (second2 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (char[]) second2), "putExtra(...)");
                        } else if (second2 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (int[]) second2), "putExtra(...)");
                        } else if (second2 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (long[]) second2), "putExtra(...)");
                        } else if (second2 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (float[]) second2), "putExtra(...)");
                        } else if (second2 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (double[]) second2), "putExtra(...)");
                        } else if (second2 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Bundle) second2), "putExtra(...)");
                        } else if (second2 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                        } else {
                            Unit unit2 = Unit.a;
                        }
                    }
                }
                sleepActivity2.startActivity(intent2);
            }
        }).create().showAtView(view);
    }

    public final void calcCalendar() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<SleepActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.SleepActivity.calcCalendar.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepActivity sleepActivity) {
                invoke2(sleepActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SleepActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(SleepDetailRepository.INSTANCE.getGetInstance().calendarSleep(ktxRunOnBgSingle.selectDate.getYear(), ktxRunOnBgSingle.selectDate.getMonth()));
            }
        });
    }

    public final void doCalendar(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.selectDate = date;
        showCalendarDialog(this, this.map, date);
    }

    @NotNull
    public final Map<String, Calendar> getMap() {
        return this.map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySleepBinding activitySleepBindingInflate = ActivitySleepBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activitySleepBindingInflate, "inflate(...)");
        this.binding = activitySleepBindingInflate;
        if (activitySleepBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepBindingInflate = null;
        }
        ConstraintLayout root = activitySleepBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    public final void setMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        setStatusBarBackground(R.color.sleep_bg);
        String string = getString(R.string.qc_text_117);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.qc_text_105);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.qc_text_106);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.titleList = new String[]{string, string2, string3};
        final ActivitySleepBinding activitySleepBinding = this.binding;
        String[] strArr = null;
        if (activitySleepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepBinding = null;
        }
        activitySleepBinding.d.h.setText(getString(R.string.qc_text_84));
        ViewKt.gone(activitySleepBinding.d.b);
        ViewKt.visible(activitySleepBinding.d.g);
        activitySleepBinding.d.g.setBackgroundResource(R.mipmap.title_bar_more);
        activitySleepBinding.d.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.b7.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepActivity.setupViews$lambda$2$lambda$0(this.a, activitySleepBinding, view);
            }
        });
        ViewKt.visible(activitySleepBinding.d.c);
        activitySleepBinding.d.c.setImageResource(R.mipmap.app_share);
        activitySleepBinding.d.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.b7.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepActivity.setupViews$lambda$2$lambda$1(view);
            }
        });
        QSwitchButtonView qSwitchButtonView = activitySleepBinding.c;
        String[] strArr2 = this.titleList;
        if (strArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleList");
        } else {
            strArr = strArr2;
        }
        qSwitchButtonView.setTitle(strArr);
        activitySleepBinding.c.setActivity(this);
        activitySleepBinding.c.select(0, true);
        activitySleepBinding.c.setOnTabSelectedListener(new QSwitchButtonView.OnTabSelectedListener() { // from class: com.qcwireless.smart.ui.home.sleep.SleepActivity$setupViews$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSwitchButtonView.OnTabSelectedListener
            public void onTabSelected(int index) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.a.getFragmentManager().beginTransaction();
                SleepActivity sleepActivity = this.a;
                Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
                sleepActivity.hideFragments(fragmentTransactionBeginTransaction);
                if (index != 0) {
                    if (index != 1) {
                        if (index == 2) {
                            if (sleepActivity.monthSleepFragment == null) {
                                sleepActivity.monthSleepFragment = MonthSleepFragment.INSTANCE.newInstance();
                                int i = R.id.sleepContainer;
                                MonthSleepFragment monthSleepFragment = sleepActivity.monthSleepFragment;
                                Intrinsics.checkNotNull(monthSleepFragment);
                                fragmentTransactionBeginTransaction.add(i, monthSleepFragment);
                            } else {
                                MonthSleepFragment monthSleepFragment2 = sleepActivity.monthSleepFragment;
                                Intrinsics.checkNotNull(monthSleepFragment2);
                                fragmentTransactionBeginTransaction.show(monthSleepFragment2);
                            }
                        }
                    } else if (sleepActivity.weekSleepFragment == null) {
                        sleepActivity.weekSleepFragment = WeekSleepFragment.INSTANCE.newInstance();
                        int i2 = R.id.sleepContainer;
                        WeekSleepFragment weekSleepFragment = sleepActivity.weekSleepFragment;
                        Intrinsics.checkNotNull(weekSleepFragment);
                        fragmentTransactionBeginTransaction.add(i2, weekSleepFragment);
                    } else {
                        WeekSleepFragment weekSleepFragment2 = sleepActivity.weekSleepFragment;
                        Intrinsics.checkNotNull(weekSleepFragment2);
                        fragmentTransactionBeginTransaction.show(weekSleepFragment2);
                    }
                } else if (sleepActivity.daySleepFragment == null) {
                    sleepActivity.daySleepFragment = RingDaySleepFragment.INSTANCE.newInstance();
                    int i3 = R.id.sleepContainer;
                    RingDaySleepFragment ringDaySleepFragment = sleepActivity.daySleepFragment;
                    Intrinsics.checkNotNull(ringDaySleepFragment);
                    fragmentTransactionBeginTransaction.add(i3, ringDaySleepFragment);
                } else {
                    RingDaySleepFragment ringDaySleepFragment2 = sleepActivity.daySleepFragment;
                    Intrinsics.checkNotNull(ringDaySleepFragment2);
                    fragmentTransactionBeginTransaction.show(ringDaySleepFragment2);
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        });
        calcCalendar();
    }
}
