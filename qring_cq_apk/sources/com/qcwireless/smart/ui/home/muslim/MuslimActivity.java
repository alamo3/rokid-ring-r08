package com.qcwireless.smart.ui.home.muslim;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.MuslimReq;
import com.oudmon.ble.base.communication.req.MuslimTargetReq;
import com.oudmon.ble.base.communication.req.TouchControlReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.MuslimTargetRsp;
import com.oudmon.ble.base.communication.rsp.TouchControlResp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.event.CalendarNotifyEvent;
import com.qcwireless.smart.base.event.DeviceSyncTodayStepsAndDetailEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.MuslimDataDeleteEvent;
import com.qcwireless.smart.base.event.MuslimDataEvent;
import com.qcwireless.smart.base.event.MuslimTargetDataEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityMuslimBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView;
import com.qcwireless.smart.ui.base.view.QSwitchButtonView;
import com.qcwireless.smart.ui.base.view.pop.WPopup;
import com.qcwireless.smart.ui.base.view.pop.WPopupModel;
import com.qcwireless.smart.ui.home.muslim.MuslimActivity;
import com.qcwireless.smart.ui.home.muslim.bean.RefreshGoalEvent;
import com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragment;
import com.qcwireless.smart.ui.home.muslim.month.MonthMuslimFragment;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002pqB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u000b\u001a\u00020\t2%\b\u0002\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0003J3\u0010\"\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010$H\u0014¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\tH\u0014¢\u0006\u0004\b(\u0010\u0003J\u001f\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020)2\u0006\u0010\b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001d¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\t2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\tH\u0014¢\u0006\u0004\b1\u0010\u0003J\u0015\u00102\u001a\u00020\t2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b2\u00100J\u0017\u00105\u001a\u00020\t2\u0006\u00104\u001a\u000203H\u0017¢\u0006\u0004\b5\u00106R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001d0;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010L\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR.\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010/\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010]\u001a\u00060ZR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010`\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010_R\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010i\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010o\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010_¨\u0006r"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/MuslimActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lkotlin/Function1;", "Lcom/oudmon/ble/base/communication/rsp/MuslimTargetRsp;", "Lkotlin/ParameterName;", "name", "res", "", "action", "getCmdOpenStatus", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "view", "showPopWindow", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "textView", "(Landroid/widget/TextView;)V", "Landroidx/fragment/app/FragmentTransaction;", "transaction", "hideFragments", "(Landroidx/fragment/app/FragmentTransaction;)V", "showUnbindDialog", "readGesture", "Landroid/app/Activity;", "activity", "", "", "Lcom/haibin/calendarview/Calendar;", "mSchemeDates", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "showCalendarDialog", "(Landroid/app/Activity;Ljava/util/Map;Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "number", "refreshNewTotal", "(ILcom/oudmon/ble/base/communication/rsp/MuslimTargetRsp;)V", "updateTotal", "(Ljava/lang/String;)V", "clickDate", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "onDestroy", "doCalendar", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityMuslimBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMuslimBinding;", "binding", "", "b", "[Ljava/lang/String;", "titleList", "Lcom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragment;", "c", "Lcom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragment;", "dayStepFragment", "Lcom/qcwireless/smart/ui/home/muslim/month/MonthMuslimFragment;", "d", "Lcom/qcwireless/smart/ui/home/muslim/month/MonthMuslimFragment;", "monthStepFragment", "Landroidx/fragment/app/FragmentManager;", "e", "Lkotlin/Lazy;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "fragmentManager", "f", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "map", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "g", "Lcom/qcwireless/smart/base/dialog/CenterDialog;", "calendarDialog", "h", "Lcom/oudmon/qc_utils/date/DateUtil;", "Lcom/qcwireless/smart/ui/home/muslim/MuslimActivity$MyRunnable;", "i", "Lcom/qcwireless/smart/ui/home/muslim/MuslimActivity$MyRunnable;", "timeout", "j", "I", "currIndex", "k", "appType", "", "l", "Z", "open", "m", "Lcom/oudmon/ble/base/communication/rsp/MuslimTargetRsp;", "muslimTargetRsp", "Landroid/os/Handler;", "n", "Landroid/os/Handler;", "myHandler", "o", "mCurrentNum", "CalendarSelectListener", "MyRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMuslimActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimActivity\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,614:1\n16#2,9:615\n25#2,2:625\n86#2,38:627\n27#2:665\n1#3:624\n*S KotlinDebug\n*F\n+ 1 MuslimActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimActivity\n*L\n114#1:615,9\n114#1:625,2\n114#1:627,38\n114#1:665\n114#1:624\n*E\n"})
public final class MuslimActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMuslimBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String[] titleList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DayMuslimFragment dayStepFragment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public MonthMuslimFragment monthStepFragment;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public CenterDialog calendarDialog;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int currIndex;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean open;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public MuslimTargetRsp muslimTargetRsp;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Handler myHandler;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int mCurrentNum;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy fragmentManager = LazyKt.lazy(new Function0<FragmentManager>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity$fragmentManager$2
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

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Map map = new HashMap();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public DateUtil clickDate = new DateUtil();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final MyRunnable timeout = new MyRunnable();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int appType = 3;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/MuslimActivity$CalendarSelectListener;", "Lcom/haibin/calendarview/CalendarView$OnCalendarSelectListener;", "(Lcom/qcwireless/smart/ui/home/muslim/MuslimActivity;)V", "onCalendarOutOfRange", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "onCalendarSelect", "isClick", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
                CenterDialog centerDialog = MuslimActivity.this.calendarDialog;
                if (centerDialog == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarDialog");
                    centerDialog = null;
                }
                centerDialog.dismiss();
                final MuslimActivity muslimActivity = MuslimActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<CalendarSelectListener, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity$CalendarSelectListener$onCalendarSelect$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MuslimActivity.CalendarSelectListener calendarSelectListener) {
                        invoke2(calendarSelectListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MuslimActivity.CalendarSelectListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        DateUtil dateUtil = new DateUtil(calendar.getYear(), calendar.getMonth(), calendar.getDay());
                        muslimActivity.clickDate = dateUtil;
                        ActivityMuslimBinding activityMuslimBinding = null;
                        if (muslimActivity.clickDate.futureDate()) {
                            String string = muslimActivity.getString(R.string.qc_text_229);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                        } else {
                            ActivityMuslimBinding activityMuslimBinding2 = muslimActivity.binding;
                            if (activityMuslimBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityMuslimBinding = activityMuslimBinding2;
                            }
                            activityMuslimBinding.g.select(0, true);
                            EventBus.getDefault().post(new CalendarNotifyEvent(dateUtil));
                        }
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/MuslimActivity$MyRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/home/muslim/MuslimActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyRunnable implements Runnable {
        public MyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EventBus.getDefault().post(new MuslimDataEvent(0, true));
        }
    }

    public MuslimActivity() {
        final Looper mainLooper = Looper.getMainLooper();
        this.myHandler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity$myHandler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    private final void getCmdOpenStatus(final Function1<? super MuslimTargetRsp, Unit> action) {
        if (UserConfig.INSTANCE.getInstance().getSupportNewPraise()) {
            CommandHandle.getInstance().executeReqCmd(new MuslimTargetReq(true, 0, 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.p
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    MuslimActivity.getCmdOpenStatus$lambda$4(this.a, action, (MuslimTargetRsp) baseRspCmd);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getCmdOpenStatus$default(MuslimActivity muslimActivity, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        muslimActivity.getCmdOpenStatus(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCmdOpenStatus$lambda$4(MuslimActivity this$0, Function1 function1, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(new Gson().toJson(muslimTargetRsp));
        this$0.muslimTargetRsp = muslimTargetRsp;
        if (function1 != null) {
            Intrinsics.checkNotNull(muslimTargetRsp);
            function1.invoke(muslimTargetRsp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentManager getFragmentManager() {
        return (FragmentManager) this.fragmentManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideFragments(FragmentTransaction transaction) {
        DayMuslimFragment dayMuslimFragment = this.dayStepFragment;
        if (dayMuslimFragment != null) {
            Intrinsics.checkNotNull(dayMuslimFragment);
            transaction.hide(dayMuslimFragment);
        }
        MonthMuslimFragment monthMuslimFragment = this.monthStepFragment;
        if (monthMuslimFragment != null) {
            Intrinsics.checkNotNull(monthMuslimFragment);
            transaction.hide(monthMuslimFragment);
        }
    }

    private final void readGesture() {
        CommandHandle.getInstance().executeReqCmd(TouchControlReq.getReadTouchInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.o
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimActivity.readGesture$lambda$9(this.a, (TouchControlResp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readGesture$lambda$9(MuslimActivity this$0, TouchControlResp touchControlResp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (touchControlResp.isRead()) {
            int appType = touchControlResp.getAppType();
            this$0.appType = appType;
            XLog.i(Integer.valueOf(appType));
            boolean z = this$0.appType > 0;
            this$0.open = z;
            ActivityMuslimBinding activityMuslimBinding = null;
            if (z) {
                ActivityMuslimBinding activityMuslimBinding2 = this$0.binding;
                if (activityMuslimBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityMuslimBinding = activityMuslimBinding2;
                }
                activityMuslimBinding.d.setBackgroundResource(R.mipmap.btn_open);
                return;
            }
            ActivityMuslimBinding activityMuslimBinding3 = this$0.binding;
            if (activityMuslimBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMuslimBinding = activityMuslimBinding3;
            }
            activityMuslimBinding.d.setBackgroundResource(R.mipmap.btn_off);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$0(MuslimActivity this$0, ActivityMuslimBinding this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (UserConfig.INSTANCE.getInstance().getSupportNewPraise()) {
            TextView tvRightText = this_run.h.g;
            Intrinsics.checkNotNullExpressionValue(tvRightText, "tvRightText");
            this$0.showPopWindow(tvRightText);
            return;
        }
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) MuslimGoalActivity.class);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$1(MuslimActivity this$0, ActivityMuslimBinding this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (this$0.open) {
            this$0.open = false;
            this_run.d.setBackgroundResource(R.mipmap.btn_off);
            CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteTpSleepInstance(0, 1), null);
        } else {
            this$0.open = true;
            CommandHandle.getInstance().executeReqCmd(TouchControlReq.getWriteTpSleepInstance(3, 1), null);
            this_run.d.setBackgroundResource(R.mipmap.btn_open);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(MuslimActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i("--------");
        this$0.showUnbindDialog();
    }

    private final void showCalendarDialog(Activity activity, Map<String, Calendar> mSchemeDates, final DateUtil date) {
        XLog.i(new Gson().toJson(mSchemeDates));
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
        qDateMonthSwitchPubuView.setDateListener(new QDateMonthSwitchPubuView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity.showCalendarDialog.1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchPubuView.QDateBefore
            public void clickBefore(boolean z, @NotNull final DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                XLog.i(dateUtil.getY_M_D());
                calendarView.scrollToCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay());
                final MuslimActivity muslimActivity = this;
                final CalendarView calendarView2 = calendarView;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<C09821, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity$showCalendarDialog$1$clickBefore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MuslimActivity.C09821 c09821) {
                        invoke2(c09821);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MuslimActivity.C09821 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        muslimActivity.setMap(MuslimRepository.INSTANCE.getGetInstance().calendarPressure(dateUtil.getYear(), dateUtil.getMonth()));
                        calendarView2.setSchemeDate(muslimActivity.getMap());
                    }
                });
            }
        });
        calendarView.setSchemeDate(mSchemeDates);
        calendarView.scrollToCalendar(date.getYear(), date.getMonth(), date.getDay());
        calendarView.setOnMonthChangeListener(new CalendarView.OnMonthChangeListener() { // from class: com.realsil.sdk.bbpro.s6.s
            @Override // com.haibin.calendarview.CalendarView.OnMonthChangeListener
            public final void onMonthChange(int i, int i2) {
                MuslimActivity.showCalendarDialog$lambda$10(date, qDateMonthSwitchPubuView, this, calendarView, i, i2);
            }
        });
        calendarView.setOnCalendarSelectListener(new CalendarSelectListener());
        calendarView.setBackground(SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5), SkinCompatResources.getColor(activity, R.color.menstruation_show_5));
        calendarView.setSelectedColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.white), SkinCompatResources.getColor(activity, R.color.black));
        calendarView.setTextColor(SkinCompatResources.getColor(activity, R.color.pubu_dialog_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_show_4), SkinCompatResources.getColor(activity, R.color.menstruation_common_1), SkinCompatResources.getColor(activity, R.color.menstruation_common_1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCalendarDialog$lambda$10(DateUtil date, QDateMonthSwitchPubuView qDateMonthSwitchPubuView, MuslimActivity this$0, final CalendarView calendarView, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = new DateUtil(i, i2, date.getDay());
        XLog.i(dateUtil.getY_M_D());
        qDateMonthSwitchPubuView.setMonth(new DateUtil(i, i2, dateUtil.getDay()));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<MuslimActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity$showCalendarDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MuslimActivity muslimActivity) {
                invoke2(muslimActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MuslimActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(MuslimRepository.INSTANCE.getGetInstance().calendarPressure(i, i2));
                calendarView.setSchemeDate(ktxRunOnBgSingle.getMap());
            }
        });
    }

    private final void showPopWindow(View view) {
        String string = getString(R.string.qc_muslim_60);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        WPopupModel wPopupModel = new WPopupModel(string, 0, 2, null);
        String string2 = getString(R.string.qc_muslim_61);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        new WPopup.Builder(this).setData(CollectionsKt.mutableListOf(wPopupModel, new WPopupModel(string2, 0, 2, null))).setCancelable(true).setPopupOrientation("VERTICAL").setDividerColor(SkinCompatResources.getColor(this, R.color.heart_common_1)).setPopupBgColor(ContextCompat.getColor(this, R.color.heart_pup_bg)).setOnItemClickListener(new WPopup.Builder.OnItemClickListener() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity$showPopWindow$pop$1
            @Override // com.qcwireless.smart.ui.base.view.pop.WPopup.Builder.OnItemClickListener
            public void onItemClick(@NotNull View view2, int position) {
                Intrinsics.checkNotNullParameter(view2, "view");
                if (position == 0) {
                    MuslimActivity muslimActivity = this.a;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(muslimActivity, (Class<?>) MuslimGoalV2Activity.class);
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
                    muslimActivity.startActivity(intent);
                    return;
                }
                if (position != 1) {
                    return;
                }
                MuslimActivity muslimActivity2 = this.a;
                ArrayList<Pair> arrayList2 = new ArrayList();
                Intent intent2 = new Intent(muslimActivity2, (Class<?>) MuslimGoalCustomerActivity.class);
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
                muslimActivity2.startActivity(intent2);
            }
        }).create().showAtView(view);
    }

    private final void showUnbindDialog() {
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_muslim);
        final BottomDialog bottomDialogCreate = builder.create();
        bottomDialogCreate.show();
        View contentView = bottomDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bottomDialogCreate.dismiss();
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimActivity.showUnbindDialog$lambda$8(bottomDialogCreate, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showUnbindDialog$lambda$8(BottomDialog bottomDialog, View view) {
        CommandHandle.getInstance().executeReqCmdNoCallback(MuslimReq.getWriteInstance(true));
        MuslimRepository.INSTANCE.getGetInstance().deleteData();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setMuslimNotification("");
        companion.getInstance().save();
        EventBus.getDefault().post(new MuslimDataDeleteEvent());
        bottomDialog.dismiss();
    }

    private final void textView(TextView view) {
        view.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        view.setSingleLine();
        view.setSelected(true);
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
    }

    public final void clickDate(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.clickDate = date;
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
        ActivityMuslimBinding activityMuslimBindingInflate = ActivityMuslimBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMuslimBindingInflate, "inflate(...)");
        this.binding = activityMuslimBindingInflate;
        if (activityMuslimBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimBindingInflate = null;
        }
        ConstraintLayout root = activityMuslimBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().post(new DeviceSyncTodayStepsAndDetailEvent());
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        ActivityMuslimBinding activityMuslimBinding = null;
        if (messageEvent instanceof MuslimDataEvent) {
            MuslimDataEvent muslimDataEvent = (MuslimDataEvent) messageEvent;
            if (!muslimDataEvent.getTab() || muslimDataEvent.getNumber() > 0) {
                final int number = muslimDataEvent.getNumber();
                XLog.i(Integer.valueOf(number));
                if (this.clickDate.isToday()) {
                    ActivityMuslimBinding activityMuslimBinding2 = this.binding;
                    if (activityMuslimBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMuslimBinding2 = null;
                    }
                    activityMuslimBinding2.l.setText(String.valueOf(number));
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    if (companion.getInstance().getSupportNewPraise()) {
                        MuslimTargetRsp muslimTargetRsp = this.muslimTargetRsp;
                        if (muslimTargetRsp == null) {
                            getCmdOpenStatus(new Function1<MuslimTargetRsp, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity.onMessageEvent.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(MuslimTargetRsp muslimTargetRsp2) {
                                    invoke2(muslimTargetRsp2);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull MuslimTargetRsp it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    MuslimActivity.this.refreshNewTotal(number, it);
                                }
                            });
                        } else {
                            Intrinsics.checkNotNull(muslimTargetRsp);
                            refreshNewTotal(number, muslimTargetRsp);
                        }
                    } else if (companion.getInstance().getMuslimUserTarget()) {
                        ActivityMuslimBinding activityMuslimBinding3 = this.binding;
                        if (activityMuslimBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMuslimBinding3 = null;
                        }
                        activityMuslimBinding3.j.setText("/" + companion.getInstance().getMuslimDefaultTarget());
                        ActivityMuslimBinding activityMuslimBinding4 = this.binding;
                        if (activityMuslimBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMuslimBinding = activityMuslimBinding4;
                        }
                        activityMuslimBinding.c.setProgress((number * 100.0f) / companion.getInstance().getMuslimDefaultTarget());
                    } else {
                        ActivityMuslimBinding activityMuslimBinding5 = this.binding;
                        if (activityMuslimBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityMuslimBinding5 = null;
                        }
                        activityMuslimBinding5.j.setText("/" + companion.getInstance().getMuslimCustomTarget());
                        ActivityMuslimBinding activityMuslimBinding6 = this.binding;
                        if (activityMuslimBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMuslimBinding = activityMuslimBinding6;
                        }
                        activityMuslimBinding.c.setProgress((number * 100.0f) / companion.getInstance().getMuslimCustomTarget());
                    }
                }
                this.myHandler.removeCallbacks(this.timeout);
                this.myHandler.postDelayed(this.timeout, 2000L);
                return;
            }
            return;
        }
        if (messageEvent instanceof RefreshGoalEvent) {
            MuslimTargetRsp muslimTargetRsp2 = this.muslimTargetRsp;
            if (muslimTargetRsp2 != null) {
                RefreshGoalEvent refreshGoalEvent = (RefreshGoalEvent) messageEvent;
                muslimTargetRsp2.setnTargetNum(refreshGoalEvent.getNTargetNum());
                int openIndex = refreshGoalEvent.getOpenIndex();
                if (openIndex == 1) {
                    muslimTargetRsp2.setHundredIsOpen(true);
                    muslimTargetRsp2.setThreeIsOpen(false);
                    muslimTargetRsp2.setnIsOpen(false);
                } else if (openIndex == 2) {
                    muslimTargetRsp2.setHundredIsOpen(true);
                    muslimTargetRsp2.setThreeIsOpen(true);
                    muslimTargetRsp2.setnIsOpen(false);
                } else if (openIndex != 3) {
                    muslimTargetRsp2.setThreeIsOpen(true);
                    muslimTargetRsp2.setHundredIsOpen(false);
                    muslimTargetRsp2.setnIsOpen(false);
                } else {
                    muslimTargetRsp2.setHundredIsOpen(false);
                    muslimTargetRsp2.setThreeIsOpen(false);
                    muslimTargetRsp2.setnIsOpen(true);
                }
                refreshNewTotal(this.currIndex, muslimTargetRsp2);
                return;
            }
            return;
        }
        if (messageEvent instanceof MuslimTargetDataEvent) {
            try {
                ActivityMuslimBinding activityMuslimBinding7 = this.binding;
                if (activityMuslimBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMuslimBinding7 = null;
                }
                final int i = Integer.parseInt(activityMuslimBinding7.l.getText().toString());
                UserConfig.Companion companion2 = UserConfig.INSTANCE;
                if (companion2.getInstance().getSupportNewPraise()) {
                    MuslimTargetRsp muslimTargetRsp3 = this.muslimTargetRsp;
                    if (muslimTargetRsp3 == null) {
                        getCmdOpenStatus(new Function1<MuslimTargetRsp, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity.onMessageEvent.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(MuslimTargetRsp muslimTargetRsp4) {
                                invoke2(muslimTargetRsp4);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull MuslimTargetRsp it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                MuslimActivity.this.refreshNewTotal(i, it);
                            }
                        });
                        return;
                    } else {
                        Intrinsics.checkNotNull(muslimTargetRsp3);
                        refreshNewTotal(i, muslimTargetRsp3);
                        return;
                    }
                }
                if (companion2.getInstance().getMuslimUserTarget()) {
                    ActivityMuslimBinding activityMuslimBinding8 = this.binding;
                    if (activityMuslimBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMuslimBinding8 = null;
                    }
                    activityMuslimBinding8.j.setText("/" + companion2.getInstance().getMuslimDefaultTarget());
                    ActivityMuslimBinding activityMuslimBinding9 = this.binding;
                    if (activityMuslimBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityMuslimBinding = activityMuslimBinding9;
                    }
                    activityMuslimBinding.c.setProgress((i * 100.0f) / companion2.getInstance().getMuslimDefaultTarget());
                    return;
                }
                ActivityMuslimBinding activityMuslimBinding10 = this.binding;
                if (activityMuslimBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMuslimBinding10 = null;
                }
                activityMuslimBinding10.j.setText("/" + companion2.getInstance().getMuslimCustomTarget());
                ActivityMuslimBinding activityMuslimBinding11 = this.binding;
                if (activityMuslimBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityMuslimBinding = activityMuslimBinding11;
                }
                activityMuslimBinding.c.setProgress((i * 100.0f) / companion2.getInstance().getMuslimCustomTarget());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void refreshNewTotal(int number, @NotNull MuslimTargetRsp res) {
        Intrinsics.checkNotNullParameter(res, "res");
        ActivityMuslimBinding activityMuslimBinding = this.binding;
        if (activityMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimBinding = null;
        }
        this.mCurrentNum = number;
        ViewKt.gone(activityMuslimBinding.o);
        if (res.isnIsOpen() && res.getnTargetNum() != 0) {
            activityMuslimBinding.j.setText("/" + res.getnTargetNum() + "*N");
            if (number == 0 || number % res.getnTargetNum() != 0) {
                activityMuslimBinding.c.setProgress(((number % res.getnTargetNum()) * 100.0f) / res.getnTargetNum());
            } else {
                activityMuslimBinding.c.setProgress(100.0f);
            }
        }
        if (res.isThreeIsOpen() && res.isHundredIsOpen()) {
            if (number >= 100) {
                activityMuslimBinding.j.setText("/" + getString(R.string.qc_muslim_65));
                int i = number % 100;
                if (i == 0) {
                    activityMuslimBinding.c.setProgress(100.0f);
                    return;
                } else {
                    activityMuslimBinding.c.setProgress((i * 100.0f) / 100);
                    return;
                }
            }
            activityMuslimBinding.j.setText("/" + getString(R.string.qc_muslim_64));
            if (number == 0 || number % 33 != 0) {
                activityMuslimBinding.c.setProgress(((number % 33) * 100.0f) / 33);
                return;
            } else {
                activityMuslimBinding.c.setProgress(100.0f);
                return;
            }
        }
        if (res.isThreeIsOpen()) {
            activityMuslimBinding.j.setText("/" + getString(R.string.qc_muslim_64));
            if (number == 0 || number % 33 != 0) {
                activityMuslimBinding.c.setProgress(((number % 33) * 100.0f) / 33);
                return;
            } else {
                activityMuslimBinding.c.setProgress(100.0f);
                return;
            }
        }
        if (res.isHundredIsOpen()) {
            activityMuslimBinding.j.setText("/" + getString(R.string.qc_muslim_65));
            if (number == 0 || number % 100 != 0) {
                activityMuslimBinding.c.setProgress(((number % 100) * 100.0f) / 100);
            } else {
                activityMuslimBinding.c.setProgress(100.0f);
            }
        }
    }

    public final void setMap(@NotNull Map<String, Calendar> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.map = map;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        readGesture();
        setStatusBarBackground(R.color.step_bg);
        String string = getString(R.string.qc_text_117);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.qc_text_106);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.titleList = new String[]{string, string2};
        final ActivityMuslimBinding activityMuslimBinding = this.binding;
        ActivityMuslimBinding activityMuslimBinding2 = null;
        if (activityMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimBinding = null;
        }
        activityMuslimBinding.h.h.setText(getString(R.string.qc_text_801025));
        ViewKt.gone(activityMuslimBinding.h.b);
        ViewKt.visible(activityMuslimBinding.h.g);
        activityMuslimBinding.h.g.setBackgroundResource(R.mipmap.ring_goal_setting);
        activityMuslimBinding.h.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimActivity.setupViews$lambda$2$lambda$0(this.a, activityMuslimBinding, view);
            }
        });
        activityMuslimBinding.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimActivity.setupViews$lambda$2$lambda$1(this.a, activityMuslimBinding, view);
            }
        });
        if (UserConfig.INSTANCE.getInstance().getRingTouchOnly()) {
            ViewKt.visible(activityMuslimBinding.d);
        } else {
            ViewKt.gone(activityMuslimBinding.d);
        }
        QSwitchButtonView qSwitchButtonView = activityMuslimBinding.g;
        String[] strArr = this.titleList;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleList");
            strArr = null;
        }
        qSwitchButtonView.setTitle(strArr);
        activityMuslimBinding.g.select(0, true);
        activityMuslimBinding.g.setActivity(this);
        activityMuslimBinding.g.setOnTabSelectedListener(new QSwitchButtonView.OnTabSelectedListener() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity$setupViews$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSwitchButtonView.OnTabSelectedListener
            public void onTabSelected(int index) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.a.getFragmentManager().beginTransaction();
                MuslimActivity muslimActivity = this.a;
                Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
                muslimActivity.hideFragments(fragmentTransactionBeginTransaction);
                muslimActivity.currIndex = index;
                if (index != 0) {
                    if (index == 1) {
                        if (muslimActivity.monthStepFragment == null) {
                            muslimActivity.monthStepFragment = MonthMuslimFragment.INSTANCE.newInstance();
                            int i = R.id.stepContainer;
                            MonthMuslimFragment monthMuslimFragment = muslimActivity.monthStepFragment;
                            Intrinsics.checkNotNull(monthMuslimFragment);
                            fragmentTransactionBeginTransaction.add(i, monthMuslimFragment);
                        } else {
                            MonthMuslimFragment monthMuslimFragment2 = muslimActivity.monthStepFragment;
                            Intrinsics.checkNotNull(monthMuslimFragment2);
                            fragmentTransactionBeginTransaction.show(monthMuslimFragment2);
                        }
                    }
                } else if (muslimActivity.dayStepFragment == null) {
                    muslimActivity.dayStepFragment = DayMuslimFragment.INSTANCE.newInstance();
                    int i2 = R.id.stepContainer;
                    DayMuslimFragment dayMuslimFragment = muslimActivity.dayStepFragment;
                    Intrinsics.checkNotNull(dayMuslimFragment);
                    fragmentTransactionBeginTransaction.add(i2, dayMuslimFragment);
                } else {
                    DayMuslimFragment dayMuslimFragment2 = muslimActivity.dayStepFragment;
                    Intrinsics.checkNotNull(dayMuslimFragment2);
                    fragmentTransactionBeginTransaction.show(dayMuslimFragment2);
                }
                EventBus.getDefault().post(new MuslimDataEvent(0, true));
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        });
        ActivityMuslimBinding activityMuslimBinding3 = this.binding;
        if (activityMuslimBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimBinding3 = null;
        }
        TextView tvTitle = activityMuslimBinding3.m;
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        textView(tvTitle);
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MuslimActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity.setupViews.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MuslimActivity muslimActivity) {
                invoke2(muslimActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MuslimActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.setMap(MuslimRepository.INSTANCE.getGetInstance().calendarPressure(new DateUtil().getYear(), new DateUtil().getMonth()));
            }
        });
        ActivityMuslimBinding activityMuslimBinding4 = this.binding;
        if (activityMuslimBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMuslimBinding2 = activityMuslimBinding4;
        }
        activityMuslimBinding2.k.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimActivity.setupViews$lambda$3(this.a, view);
            }
        });
    }

    public final void updateTotal(@NotNull String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        final Ref.IntRef intRef = new Ref.IntRef();
        ActivityMuslimBinding activityMuslimBinding = this.binding;
        ActivityMuslimBinding activityMuslimBinding2 = null;
        if (activityMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimBinding = null;
        }
        activityMuslimBinding.l.setText(number.toString());
        intRef.element = Intrinsics.areEqual("--", number) ? 0 : Integer.parseInt(number);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getSupportNewPraise()) {
            MuslimTargetRsp muslimTargetRsp = this.muslimTargetRsp;
            if (muslimTargetRsp == null) {
                getCmdOpenStatus(new Function1<MuslimTargetRsp, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimActivity.updateTotal.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(MuslimTargetRsp muslimTargetRsp2) {
                        invoke2(muslimTargetRsp2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull MuslimTargetRsp it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        MuslimActivity.this.refreshNewTotal(intRef.element, it);
                    }
                });
                return;
            }
            int i = intRef.element;
            Intrinsics.checkNotNull(muslimTargetRsp);
            refreshNewTotal(i, muslimTargetRsp);
            return;
        }
        if (companion.getInstance().getMuslimUserTarget()) {
            ActivityMuslimBinding activityMuslimBinding3 = this.binding;
            if (activityMuslimBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMuslimBinding3 = null;
            }
            activityMuslimBinding3.j.setText("/" + companion.getInstance().getMuslimDefaultTarget());
            ActivityMuslimBinding activityMuslimBinding4 = this.binding;
            if (activityMuslimBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMuslimBinding2 = activityMuslimBinding4;
            }
            activityMuslimBinding2.c.setProgress((intRef.element * 100.0f) / companion.getInstance().getMuslimDefaultTarget());
            return;
        }
        ActivityMuslimBinding activityMuslimBinding5 = this.binding;
        if (activityMuslimBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimBinding5 = null;
        }
        activityMuslimBinding5.j.setText("/" + companion.getInstance().getMuslimCustomTarget());
        ActivityMuslimBinding activityMuslimBinding6 = this.binding;
        if (activityMuslimBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMuslimBinding2 = activityMuslimBinding6;
        }
        activityMuslimBinding2.c.setProgress((intRef.element * 100.0f) / companion.getInstance().getMuslimCustomTarget());
    }
}
