package com.qcwireless.smart.ui.home.menstruation;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityMenstruationBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.OneKeySupport;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchView;
import com.qcwireless.smart.ui.base.view.QSwitchView;
import com.qcwireless.smart.ui.home.menstruation.MenstruationActivity;
import com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel;
import com.qcwireless.smart.ui.home.menstruation.bean.MenstruationBean;
import com.qcwireless.smart.ui.home.temperature.bean.TemperatureDetailBean;
import com.squareup.moshi.JsonAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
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
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J)\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/qcwireless/smart/ui/home/menstruation/MenstruationActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "check", "", "addOrUpdate", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/qcwireless/smart/databinding/ActivityMenstruationBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMenstruationBinding;", "binding", "Lcom/qcwireless/smart/ui/home/menstruation/MenstruationViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/menstruation/MenstruationViewModel;", "viewModel", "Lcom/oudmon/qc_utils/date/DateUtil;", "c", "Lcom/oudmon/qc_utils/date/DateUtil;", "getSelectDate", "()Lcom/oudmon/qc_utils/date/DateUtil;", "setSelectDate", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "selectDate", "Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "d", "Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "settingBean", "CalendarSelectListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstruationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstruationActivity.kt\ncom/qcwireless/smart/ui/home/menstruation/MenstruationActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,258:1\n54#2,3:259\n*S KotlinDebug\n*F\n+ 1 MenstruationActivity.kt\ncom/qcwireless/smart/ui/home/menstruation/MenstruationActivity\n*L\n37#1:259,3\n*E\n"})
public final class MenstruationActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMenstruationBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DateUtil selectDate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public MenstruationBean settingBean;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/home/menstruation/MenstruationActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/home/menstruation/MenstruationActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class CalendarSelectListener implements CalendarView.OnCalendarSelectListener {
        public CalendarSelectListener() {
        }

        @Override // com.haibin.calendarview.CalendarView.OnCalendarSelectListener
        public void onCalendarOutOfRange(@NotNull Calendar calendar) {
            Intrinsics.checkNotNullParameter(calendar, "calendar");
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.haibin.calendarview.CalendarView.OnCalendarSelectListener
        public void onCalendarSelect(@NotNull Calendar calendar, boolean isClick) {
            Intrinsics.checkNotNullParameter(calendar, "calendar");
            String scheme = calendar.getScheme();
            ActivityMenstruationBinding activityMenstruationBinding = null;
            if (scheme == null) {
                ActivityMenstruationBinding activityMenstruationBinding2 = MenstruationActivity.this.binding;
                if (activityMenstruationBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityMenstruationBinding = activityMenstruationBinding2;
                }
                activityMenstruationBinding.o.setText(MenstruationActivity.this.getString(R.string.qc_text_184));
                return;
            }
            if (scheme.length() == 0) {
                ActivityMenstruationBinding activityMenstruationBinding3 = MenstruationActivity.this.binding;
                if (activityMenstruationBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityMenstruationBinding = activityMenstruationBinding3;
                }
                activityMenstruationBinding.o.setText(MenstruationActivity.this.getString(R.string.qc_text_184));
                return;
            }
            switch (scheme.hashCode()) {
                case 49:
                    if (scheme.equals("1")) {
                        ActivityMenstruationBinding activityMenstruationBinding4 = MenstruationActivity.this.binding;
                        if (activityMenstruationBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMenstruationBinding = activityMenstruationBinding4;
                        }
                        activityMenstruationBinding.o.setText(MenstruationActivity.this.getString(R.string.qc_text_186));
                        return;
                    }
                    break;
                case 50:
                    if (scheme.equals("2")) {
                        ActivityMenstruationBinding activityMenstruationBinding5 = MenstruationActivity.this.binding;
                        if (activityMenstruationBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMenstruationBinding = activityMenstruationBinding5;
                        }
                        activityMenstruationBinding.o.setText(MenstruationActivity.this.getString(R.string.qc_text_187));
                        return;
                    }
                    break;
                case 51:
                    if (scheme.equals("3")) {
                        ActivityMenstruationBinding activityMenstruationBinding6 = MenstruationActivity.this.binding;
                        if (activityMenstruationBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMenstruationBinding = activityMenstruationBinding6;
                        }
                        activityMenstruationBinding.o.setText(MenstruationActivity.this.getString(R.string.qc_text_185));
                        return;
                    }
                    break;
            }
            ActivityMenstruationBinding activityMenstruationBinding7 = MenstruationActivity.this.binding;
            if (activityMenstruationBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMenstruationBinding = activityMenstruationBinding7;
            }
            activityMenstruationBinding.o.setText(MenstruationActivity.this.getString(R.string.qc_text_184));
        }
    }

    public MenstruationActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<MenstruationViewModel>() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.menstruation.MenstruationViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MenstruationViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MenstruationViewModel.class), qualifier, b);
            }
        });
        this.selectDate = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addOrUpdate(boolean check) {
        DateUtil dateUtil = new DateUtil(this.selectDate.getUnixTimestamp(), true);
        MenstruationViewModel viewModel = getViewModel();
        MenstruationBean menstruationBean = this.settingBean;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingBean");
            menstruationBean = null;
        }
        viewModel.addMenstruationData(this, dateUtil, check, menstruationBean);
    }

    private final MenstruationViewModel getViewModel() {
        return (MenstruationViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$0(MenstruationActivity this$0, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.addOrUpdate(z);
        this$0.getViewModel().execToDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$1(MenstruationActivity this$0, ActivityMenstruationBinding this_run, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        DateUtil dateUtil = new DateUtil();
        MenstruationViewModel viewModel = this$0.getViewModel();
        DateUtil dateUtil2 = new DateUtil(i, i2, dateUtil.getDay());
        MenstruationBean menstruationBean = this$0.settingBean;
        if (menstruationBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingBean");
            menstruationBean = null;
        }
        viewModel.addMenstruationData(this$0, dateUtil2, false, menstruationBean);
        this$0.selectDate = (i == dateUtil.getYear() && i2 == dateUtil.getMonth()) ? new DateUtil(i, i2, dateUtil.getDay()) : new DateUtil(i, i2, 1);
        if (i == dateUtil.getYear() && i2 == dateUtil.getMonth()) {
            this_run.g.setMonth(new DateUtil(i, i2, dateUtil.getDay()));
        } else {
            this_run.g.setMonth(new DateUtil(i, i2, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @NotNull
    public final DateUtil getSelectDate() {
        return this.selectDate;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        setupViews();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMenstruationBinding activityMenstruationBindingInflate = ActivityMenstruationBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMenstruationBindingInflate, "inflate(...)");
        this.binding = activityMenstruationBindingInflate;
        if (activityMenstruationBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMenstruationBindingInflate = null;
        }
        NestedScrollView root = activityMenstruationBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void setSelectDate(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "<set-?>");
        this.selectDate = dateUtil;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        setStatusBarBackground(R.color.menstruation_bg);
        this.settingBean = new MenstruationBean(false, 0, 0, 0L, false, 0, 0, 0, 255, null);
        getViewModel().queryMenstruationSetting();
        final ActivityMenstruationBinding activityMenstruationBinding = this.binding;
        ActivityMenstruationBinding activityMenstruationBinding2 = null;
        if (activityMenstruationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMenstruationBinding = null;
        }
        activityMenstruationBinding.i.h.setText(getString(R.string.qc_text_190));
        ViewKt.gone(activityMenstruationBinding.i.b);
        activityMenstruationBinding.i.g.setTextColor(ContextCompat.getColor(this, R.color.menstruation_common_1));
        activityMenstruationBinding.i.g.setText(getString(R.string.qc_text_191));
        activityMenstruationBinding.i.g.setTextColor(SkinCompatResources.getColor(this, R.color.title_bar_center));
        ViewKt.visible(activityMenstruationBinding.i.g);
        activityMenstruationBinding.g.setShowFuture(true);
        activityMenstruationBinding.g.setImageNone(false);
        activityMenstruationBinding.g.setMonth(this.selectDate);
        XLog.i(this.selectDate.getY_M_D());
        activityMenstruationBinding.g.setDateListener(new QDateMonthSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationActivity$setupViews$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                activityMenstruationBinding.d.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
            }
        });
        activityMenstruationBinding.h.setQSettingItemCheckListener(new QSwitchView.OnSwitchStateChangeListener() { // from class: com.realsil.sdk.bbpro.r6.a
            @Override // com.qcwireless.smart.ui.base.view.QSwitchView.OnSwitchStateChangeListener
            public final void onSwitchStateChange(boolean z) {
                MenstruationActivity.setupViews$lambda$2$lambda$0(this.a, z);
            }
        });
        activityMenstruationBinding.d.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.r6.b
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                MenstruationActivity.setupViews$lambda$2$lambda$1(this.a, activityMenstruationBinding, i, i2);
            }
        });
        activityMenstruationBinding.d.setOnCalendarSelectListener(new CalendarSelectListener());
        activityMenstruationBinding.d.setBackground(SkinCompatResources.getColor(this, R.color.menstruation_show_5), SkinCompatResources.getColor(this, R.color.menstruation_show_5), SkinCompatResources.getColor(this, R.color.menstruation_show_5));
        activityMenstruationBinding.d.setSelectedColor(SkinCompatResources.getColor(this, R.color.menstruation_show_6), SkinCompatResources.getColor(this, R.color.menstruation_show_6), SkinCompatResources.getColor(this, R.color.menstruation_show_6));
        activityMenstruationBinding.d.setTextColor(SkinCompatResources.getColor(this, R.color.menstruation_theme), SkinCompatResources.getColor(this, R.color.menstruation_common_1), SkinCompatResources.getColor(this, R.color.menstruation_show_4), SkinCompatResources.getColor(this, R.color.menstruation_common_1), SkinCompatResources.getColor(this, R.color.menstruation_common_1));
        ActivityMenstruationBinding activityMenstruationBinding3 = this.binding;
        if (activityMenstruationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMenstruationBinding2 = activityMenstruationBinding3;
        }
        GlobalKt.setOnClickListener(new View[]{activityMenstruationBinding2.i.g}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                ActivityMenstruationBinding activityMenstruationBinding4 = MenstruationActivity.this.binding;
                if (activityMenstruationBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMenstruationBinding4 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityMenstruationBinding4.i.g)) {
                    MenstruationActivity menstruationActivity = MenstruationActivity.this;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(menstruationActivity, (Class<?>) MenstruationSettingActivity.class);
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
                    menstruationActivity.startActivityForResult(intent, 200);
                }
            }
        });
        LiveData<MenstruationViewModel.MenstruationSettingUI> uiState = getViewModel().getUiState();
        final Function1<MenstruationViewModel.MenstruationSettingUI, Unit> function1 = new Function1<MenstruationViewModel.MenstruationSettingUI, Unit>() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MenstruationViewModel.MenstruationSettingUI menstruationSettingUI) {
                invoke2(menstruationSettingUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MenstruationViewModel.MenstruationSettingUI menstruationSettingUI) {
                MenstruationActivity.this.settingBean = menstruationSettingUI.getEntity();
                MenstruationActivity.this.addOrUpdate(false);
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r6.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MenstruationActivity.setupViews$lambda$3(function1, obj);
            }
        });
        LiveData<MenstruationViewModel.MenstruationShowUI> uiShowState = getViewModel().getUiShowState();
        final Function1<MenstruationViewModel.MenstruationShowUI, Unit> function12 = new Function1<MenstruationViewModel.MenstruationShowUI, Unit>() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MenstruationViewModel.MenstruationShowUI menstruationShowUI) {
                invoke2(menstruationShowUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MenstruationViewModel.MenstruationShowUI menstruationShowUI) {
                ActivityMenstruationBinding activityMenstruationBinding4 = MenstruationActivity.this.binding;
                ActivityMenstruationBinding activityMenstruationBinding5 = null;
                if (activityMenstruationBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMenstruationBinding4 = null;
                }
                activityMenstruationBinding4.d.setSchemeDate(menstruationShowUI.getMap());
                ActivityMenstruationBinding activityMenstruationBinding6 = MenstruationActivity.this.binding;
                if (activityMenstruationBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMenstruationBinding6 = null;
                }
                activityMenstruationBinding6.d.scrollToCalendar(MenstruationActivity.this.getSelectDate().getYear(), MenstruationActivity.this.getSelectDate().getMonth(), MenstruationActivity.this.getSelectDate().getDay());
                try {
                    String oneKeySupport = UserConfig.INSTANCE.getInstance().getOneKeySupport();
                    if (oneKeySupport.length() > 0) {
                        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<OneKeySupport>() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationActivity$setupViews$4$invoke$$inlined$fromJson$1
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                        OneKeySupport oneKeySupport2 = (OneKeySupport) jsonAdapterAdapter.fromJson(oneKeySupport);
                        if (oneKeySupport2 != null) {
                            if (oneKeySupport2.getSupportTemp()) {
                                ActivityMenstruationBinding activityMenstruationBinding7 = MenstruationActivity.this.binding;
                                if (activityMenstruationBinding7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                } else {
                                    activityMenstruationBinding5 = activityMenstruationBinding7;
                                }
                                ViewKt.visible(activityMenstruationBinding5.q);
                            } else {
                                ActivityMenstruationBinding activityMenstruationBinding8 = MenstruationActivity.this.binding;
                                if (activityMenstruationBinding8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                } else {
                                    activityMenstruationBinding5 = activityMenstruationBinding8;
                                }
                                ViewKt.gone(activityMenstruationBinding5.q);
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                ThreadExtKt.ktxRunOnBgSingle(MenstruationActivity.this, new Function1<MenstruationActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationActivity.setupViews.4.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MenstruationActivity menstruationActivity) {
                        invoke2(menstruationActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MenstruationActivity ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        List<TemperatureDetailBean> listQueryTemperatureDetailByDate = TemperatureRepository.INSTANCE.getGetInstance().queryTemperatureDetailByDate(new DateUtil());
                        if (listQueryTemperatureDetailByDate.isEmpty()) {
                            ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<MenstruationActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationActivity.setupViews.4.1.2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(MenstruationActivity menstruationActivity) {
                                    invoke2(menstruationActivity);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull MenstruationActivity ktxRunOnUi) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                    ActivityMenstruationBinding activityMenstruationBinding9 = ktxRunOnUi.binding;
                                    if (activityMenstruationBinding9 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        activityMenstruationBinding9 = null;
                                    }
                                    activityMenstruationBinding9.l.setText("");
                                }
                            });
                        } else {
                            final TemperatureDetailBean temperatureDetailBean = listQueryTemperatureDetailByDate.get(0);
                            ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<MenstruationActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.menstruation.MenstruationActivity.setupViews.4.1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(MenstruationActivity menstruationActivity) {
                                    invoke2(menstruationActivity);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull MenstruationActivity ktxRunOnUi) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                    ActivityMenstruationBinding activityMenstruationBinding9 = null;
                                    if (!UserConfig.INSTANCE.getInstance().getTemperature()) {
                                        ActivityMenstruationBinding activityMenstruationBinding10 = ktxRunOnUi.binding;
                                        if (activityMenstruationBinding10 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        } else {
                                            activityMenstruationBinding9 = activityMenstruationBinding10;
                                        }
                                        activityMenstruationBinding9.l.setText(temperatureDetailBean.getValue() + ktxRunOnUi.getString(R.string.qc_text_27));
                                        return;
                                    }
                                    ActivityMenstruationBinding activityMenstruationBinding11 = ktxRunOnUi.binding;
                                    if (activityMenstruationBinding11 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        activityMenstruationBinding9 = activityMenstruationBinding11;
                                    }
                                    TextView textView = activityMenstruationBinding9.l;
                                    String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((temperatureDetailBean.getValue() * 1.8f) + 32)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                    textView.setText(str + ktxRunOnUi.getString(R.string.qc_text_28));
                                }
                            });
                        }
                    }
                });
            }
        };
        uiShowState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r6.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MenstruationActivity.setupViews$lambda$4(function12, obj);
            }
        });
    }
}
