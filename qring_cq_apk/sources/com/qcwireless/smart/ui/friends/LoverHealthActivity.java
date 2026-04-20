package com.qcwireless.smart.ui.friends;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.GestureDetectorCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.CalendarNotifyEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MetricUtilsKt;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityLoverHealthBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter;
import com.qcwireless.smart.ui.friends.LoverHealthActivity;
import com.qcwireless.smart.ui.friends.adapter.WeekDaySelectAdapter;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import com.qcwireless.smart.ui.friends.vm.LoverSpaceVM;
import com.qcwireless.smart.ui.home.healthy.bean.LunchSleepBean;
import com.qcwireless.smart.ui.home.healthy.bean.LunchSleepData;
import com.qcwireless.smart.ui.home.healthy.bean.SleepData;
import com.qcwireless.smart.ui.home.step.bean.WeekDayTag;
import com.squareup.moshi.JsonAdapter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001c\u001d\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0013H\u0014J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0017J\b\u0010\u001b\u001a\u00020\u0013H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/qcwireless/smart/ui/friends/LoverHealthActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "binding", "Lcom/qcwireless/smart/databinding/ActivityLoverHealthBinding;", "date", "Lcom/oudmon/qc_utils/date/DateUtil;", "nickName", "", "tagAdapter", "Lcom/qcwireless/smart/ui/friends/adapter/WeekDaySelectAdapter;", "uid", "viewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "getViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "viewModel$delegate", "Lkotlin/Lazy;", "observer", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onMessageEvent", "messageEvent", "Lcom/qcwireless/smart/base/event/MessageEvent;", "setupViews", "Companion", "MyTouchListener", "RecyclerViewSwipeListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoverHealthActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoverHealthActivity.kt\ncom/qcwireless/smart/ui/friends/LoverHealthActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,364:1\n54#2,3:365\n*S KotlinDebug\n*F\n+ 1 LoverHealthActivity.kt\ncom/qcwireless/smart/ui/friends/LoverHealthActivity\n*L\n43#1:365,3\n*E\n"})
public final class LoverHealthActivity extends BaseActivity {

    @NotNull
    public static final String NICK_NAME = "nick_name";

    @NotNull
    public static final String USER_ID = "user_id";
    private ActivityLoverHealthBinding binding;

    @NotNull
    private DateUtil date;

    @NotNull
    private String nickName;
    private WeekDaySelectAdapter tagAdapter;

    @NotNull
    private String uid;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/qcwireless/smart/ui/friends/LoverHealthActivity$MyTouchListener;", "", "touchDirection", "", "direction", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface MyTouchListener {
        void touchDirection(int direction);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0016J\u0018\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/qcwireless/smart/ui/friends/LoverHealthActivity$RecyclerViewSwipeListener;", "Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;", "context", "Landroid/content/Context;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/qcwireless/smart/ui/friends/LoverHealthActivity$MyTouchListener;", "(Landroid/content/Context;Lcom/qcwireless/smart/ui/friends/LoverHealthActivity$MyTouchListener;)V", "gestureDetector", "Landroidx/core/view/GestureDetectorCompat;", "onInterceptTouchEvent", "", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "e", "Landroid/view/MotionEvent;", "onRequestDisallowInterceptTouchEvent", "", "disallowIntercept", "onTouchEvent", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class RecyclerViewSwipeListener implements RecyclerView.OnItemTouchListener {

        @NotNull
        private final GestureDetectorCompat gestureDetector;

        public RecyclerViewSwipeListener(@NotNull Context context, @NotNull final MyTouchListener listener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.gestureDetector = new GestureDetectorCompat(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.qcwireless.smart.ui.friends.LoverHealthActivity.RecyclerViewSwipeListener.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(@Nullable MotionEvent e1, @NotNull MotionEvent e2, float velocityX, float velocityY) {
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    float y = e2.getY();
                    Intrinsics.checkNotNull(e1);
                    float y2 = y - e1.getY();
                    float x = e2.getX() - e1.getX();
                    if (Math.abs(x) <= Math.abs(y2)) {
                        return false;
                    }
                    if (x > 0.0f) {
                        XLog.i("-----右滑");
                        listener.touchDirection(1);
                    } else {
                        XLog.i("-----左滑");
                        listener.touchDirection(2);
                    }
                    return true;
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(@NotNull MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onSingleTapUp(@NotNull MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    return true;
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public boolean onInterceptTouchEvent(@NotNull RecyclerView rv, @NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e, "e");
            this.gestureDetector.onTouchEvent(e);
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onTouchEvent(@NotNull RecyclerView rv, @NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e, "e");
            this.gestureDetector.onTouchEvent(e);
        }
    }

    public LoverHealthActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<LoverSpaceVM>() { // from class: com.qcwireless.smart.ui.friends.LoverHealthActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.friends.vm.LoverSpaceVM] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LoverSpaceVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(LoverSpaceVM.class), qualifier, b);
            }
        });
        this.uid = "";
        this.nickName = "";
        this.date = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoverSpaceVM getViewModel() {
        return (LoverSpaceVM) this.viewModel.getValue();
    }

    private final void observer() {
        getViewModel();
        LiveData<FriendStepModel> uiState = getViewModel().getUiState();
        final Function1<FriendStepModel, Unit> function1 = new Function1<FriendStepModel, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverHealthActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FriendStepModel friendStepModel) {
                invoke2(friendStepModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FriendStepModel friendStepModel) {
                SleepData sleepData;
                ActivityLoverHealthBinding activityLoverHealthBinding = this.this$0.binding;
                LunchSleepData lunchSleepData = null;
                if (activityLoverHealthBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityLoverHealthBinding = null;
                }
                LoverHealthActivity loverHealthActivity = this.this$0;
                if (friendStepModel != null) {
                    activityLoverHealthBinding.z.setText(friendStepModel.getStep() == 0 ? "--" : String.valueOf(friendStepModel.getStep()));
                    activityLoverHealthBinding.n.setText(friendStepModel.getCalories() == 0 ? "--" : String.valueOf(friendStepModel.getCalories() / 1000));
                    if (!UserConfig.INSTANCE.getInstance().getMetric()) {
                        activityLoverHealthBinding.p.setText(String.valueOf(new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn((friendStepModel.getDistance() * 1.0f) / 1000))).setScale(2, RoundingMode.HALF_UP)));
                    } else if (friendStepModel.getDistance() == 0) {
                        activityLoverHealthBinding.p.setText("--");
                    } else {
                        activityLoverHealthBinding.p.setText(String.valueOf(new BigDecimal(String.valueOf((friendStepModel.getDistance() * 1.0f) / 1000)).setScale(2, RoundingMode.HALF_UP)));
                    }
                    String sleep = friendStepModel.getSleep();
                    if (sleep == null || sleep.length() == 0) {
                        sleepData = null;
                    } else {
                        String sleep2 = friendStepModel.getSleep();
                        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<SleepData>() { // from class: com.qcwireless.smart.ui.friends.LoverHealthActivity$observer$1$1$invoke$lambda$1$$inlined$fromJson$1
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                        sleepData = (SleepData) jsonAdapterAdapter.fromJson(sleep2);
                    }
                    String lunchSleep = friendStepModel.getLunchSleep();
                    if (lunchSleep != null && lunchSleep.length() != 0) {
                        String lunchSleep2 = friendStepModel.getLunchSleep();
                        JsonAdapter jsonAdapterAdapter2 = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<LunchSleepData>() { // from class: com.qcwireless.smart.ui.friends.LoverHealthActivity$observer$1$1$invoke$lambda$1$$inlined$fromJson$2
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
                        lunchSleepData = (LunchSleepData) jsonAdapterAdapter2.fromJson(lunchSleep2);
                    }
                    Log.d("FriendsTest", "lunchSleepData:" + lunchSleepData);
                    if (sleepData == null) {
                        activityLoverHealthBinding.w.setText("--");
                        activityLoverHealthBinding.x.setText("--");
                    } else {
                        String string = loverHealthActivity.getString(R.string.qc_text_8052);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(sleepData.getMin() / 60), String.valueOf(sleepData.getMin() % 60)}, 2));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        activityLoverHealthBinding.w.setText(str);
                        activityLoverHealthBinding.x.setText(new DateUtil(sleepData.getSt(), true).getHHmmDate() + "~" + new DateUtil(sleepData.getEt(), true).getHHmmDate());
                    }
                    if (lunchSleepData == null) {
                        ViewKt.gone(activityLoverHealthBinding.u);
                        ViewKt.gone(activityLoverHealthBinding.v);
                        ViewKt.gone(activityLoverHealthBinding.t);
                        activityLoverHealthBinding.u.setText("--");
                        activityLoverHealthBinding.v.setText("--");
                    } else {
                        ViewKt.visible(activityLoverHealthBinding.u);
                        ViewKt.visible(activityLoverHealthBinding.v);
                        ViewKt.visible(activityLoverHealthBinding.t);
                        activityLoverHealthBinding.u.setText(lunchSleepData.getLunchMin() + loverHealthActivity.getString(R.string.qc_text_8087));
                        Log.d("FriendsTest", "lunchSleepData.lunchList:" + lunchSleepData.getLunchList());
                        String str2 = "";
                        if (lunchSleepData.getLunchList().isEmpty()) {
                            str2 = ((Object) "") + new DateUtil(lunchSleepData.getSt(), true).getHHmmDate() + "~" + new DateUtil(lunchSleepData.getEt(), true).getHHmmDate();
                            Log.d("FriendsTest", "lunchSleepData.lunchSleepRange:" + ((Object) str2));
                        } else {
                            int i = 0;
                            for (Object obj : lunchSleepData.getLunchList()) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                LunchSleepBean lunchSleepBean = (LunchSleepBean) obj;
                                if (i != 0) {
                                    str2 = ((Object) str2) + "\n";
                                }
                                str2 = ((Object) str2) + new DateUtil(lunchSleepBean.getSt(), true).getHHmmDate() + "~" + new DateUtil(lunchSleepBean.getEt(), true).getHHmmDate();
                                i = i2;
                            }
                        }
                        if (str2.length() == 0) {
                            str2 = "--";
                        }
                        activityLoverHealthBinding.v.setText(str2);
                    }
                    activityLoverHealthBinding.s.setText(friendStepModel.getHeartRate() == 0 ? "--" : String.valueOf(friendStepModel.getHeartRate()));
                    activityLoverHealthBinding.m.setText(friendStepModel.getBloodOxygen() != 0 ? String.valueOf(friendStepModel.getBloodOxygen()) : "--");
                } else {
                    activityLoverHealthBinding.z.setText("--");
                    activityLoverHealthBinding.n.setText("--");
                    activityLoverHealthBinding.p.setText("--");
                    activityLoverHealthBinding.w.setText("--");
                    activityLoverHealthBinding.x.setText("--");
                    activityLoverHealthBinding.u.setText("--");
                    activityLoverHealthBinding.v.setText("--");
                    ViewKt.gone(activityLoverHealthBinding.t);
                    ViewKt.gone(activityLoverHealthBinding.u);
                    ViewKt.gone(activityLoverHealthBinding.v);
                    activityLoverHealthBinding.s.setText("--");
                    activityLoverHealthBinding.m.setText("--");
                }
                if (UserConfig.INSTANCE.getInstance().getMetric()) {
                    activityLoverHealthBinding.q.setText(loverHealthActivity.getString(R.string.qc_text_88));
                } else {
                    activityLoverHealthBinding.q.setText(loverHealthActivity.getString(R.string.qc_text_358));
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.q1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoverHealthActivity.observer$lambda$6$lambda$2(function1, obj);
            }
        });
        final ActivityLoverHealthBinding activityLoverHealthBinding = this.binding;
        WeekDaySelectAdapter weekDaySelectAdapter = null;
        if (activityLoverHealthBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverHealthBinding = null;
        }
        LiveData<Integer> tagState = getViewModel().getTagState();
        final Function1<Integer, Unit> function12 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverHealthActivity$observer$1$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                WeekDaySelectAdapter weekDaySelectAdapter2 = this.this$0.tagAdapter;
                if (weekDaySelectAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
                    weekDaySelectAdapter2 = null;
                }
                weekDaySelectAdapter2.notifyDataSetChanged();
            }
        };
        tagState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.r1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoverHealthActivity.observer$lambda$6$lambda$5$lambda$3(function12, obj);
            }
        });
        WeekDaySelectAdapter weekDaySelectAdapter2 = this.tagAdapter;
        if (weekDaySelectAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
        } else {
            weekDaySelectAdapter = weekDaySelectAdapter2;
        }
        weekDaySelectAdapter.setOnItemSingleSelectListener(new WeekDayAdapter.OnItemSingleSelectListener() { // from class: com.realsil.sdk.bbpro.f6.s1
            @Override // com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter.OnItemSingleSelectListener
            public final void onSelected(int i, boolean z) {
                LoverHealthActivity.observer$lambda$6$lambda$5$lambda$4(this.a, activityLoverHealthBinding, i, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$6$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$6$lambda$5$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$6$lambda$5$lambda$4(final LoverHealthActivity this$0, ActivityLoverHealthBinding this_run, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        DateUtil dateUtil = this$0.getViewModel().getWeekTagList().get(i).getDateUtil();
        if (dateUtil.getUnixTimestamp() > new DateUtil().getUnixTimestamp()) {
            ThreadExtKt.ktxRunOnUi(this_run, new Function1<ActivityLoverHealthBinding, Unit>() { // from class: com.qcwireless.smart.ui.friends.LoverHealthActivity$observer$1$2$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActivityLoverHealthBinding activityLoverHealthBinding) {
                    invoke2(activityLoverHealthBinding);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ActivityLoverHealthBinding ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    String string = this.this$0.getString(R.string.qc_text_229);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
            });
            return;
        }
        Intrinsics.checkNotNull(dateUtil);
        this$0.date = dateUtil;
        Iterator<WeekDayTag> it = this$0.getViewModel().getWeekTagList().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            it.next().setCheck(i2 == i);
            i2 = i3;
        }
        WeekDaySelectAdapter weekDaySelectAdapter = this$0.tagAdapter;
        ActivityLoverHealthBinding activityLoverHealthBinding = null;
        if (weekDaySelectAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter = null;
        }
        weekDaySelectAdapter.notifyDataSetChanged();
        ActivityLoverHealthBinding activityLoverHealthBinding2 = this$0.binding;
        if (activityLoverHealthBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLoverHealthBinding = activityLoverHealthBinding2;
        }
        activityLoverHealthBinding.i.setDateUtil(this$0.date);
        XLog.i(this$0.date.getY_M_D());
        LoverSpaceVM viewModel = this$0.getViewModel();
        String y_m_d = this$0.date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        viewModel.queryStepDetailByDate(y_m_d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(View view) {
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLoverHealthBinding activityLoverHealthBindingInflate = ActivityLoverHealthBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityLoverHealthBindingInflate, "inflate(...)");
        this.binding = activityLoverHealthBindingInflate;
        String stringExtra = getIntent().getStringExtra("user_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.uid = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("nick_name");
        this.nickName = stringExtra2 != null ? stringExtra2 : "";
        ActivityLoverHealthBinding activityLoverHealthBinding = this.binding;
        if (activityLoverHealthBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverHealthBinding = null;
        }
        LinearLayout root = activityLoverHealthBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof CalendarNotifyEvent) {
            DateUtil date = ((CalendarNotifyEvent) messageEvent).getDate();
            this.date = date;
            ActivityLoverHealthBinding activityLoverHealthBinding = this.binding;
            if (activityLoverHealthBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLoverHealthBinding = null;
            }
            activityLoverHealthBinding.i.setDateUtil(date);
            XLog.i(date.getY_M_D());
            LoverSpaceVM viewModel = getViewModel();
            String y_m_d = date.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            viewModel.queryStepDetailByDate(y_m_d);
            int whatDayRing = DateUtil.getWhatDayRing(this.date.getUnixTimestamp());
            LoverSpaceVM viewModel2 = getViewModel();
            DateUtil dateUtilFirstDayOfWeekRing = DateUtil.firstDayOfWeekRing(this.date);
            Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing, "firstDayOfWeekRing(...)");
            viewModel2.queryTagData(dateUtilFirstDayOfWeekRing, whatDayRing);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityLoverHealthBinding activityLoverHealthBinding = this.binding;
        ActivityLoverHealthBinding activityLoverHealthBinding2 = null;
        if (activityLoverHealthBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverHealthBinding = null;
        }
        activityLoverHealthBinding.k.h.setText(this.nickName);
        int whatDayRing = DateUtil.getWhatDayRing(new DateUtil().getUnixTimestamp());
        LoverSpaceVM viewModel = getViewModel();
        DateUtil dateUtilFirstDayOfWeekRing = DateUtil.firstDayOfWeekRing(this.date);
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing, "firstDayOfWeekRing(...)");
        viewModel.queryTagData(dateUtilFirstDayOfWeekRing, whatDayRing);
        this.tagAdapter = new WeekDaySelectAdapter(this, getViewModel().getWeekTagList());
        observer();
        final ActivityLoverHealthBinding activityLoverHealthBinding3 = this.binding;
        if (activityLoverHealthBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverHealthBinding3 = null;
        }
        activityLoverHealthBinding3.i.showCalendarView(false);
        WeekDaySelectAdapter weekDaySelectAdapter = this.tagAdapter;
        if (weekDaySelectAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter = null;
        }
        weekDaySelectAdapter.setSelectMode(WeekDayAdapter.SelectMode.SINGLE_SELECT);
        RecyclerView recyclerView = activityLoverHealthBinding3.A;
        WeekDaySelectAdapter weekDaySelectAdapter2 = this.tagAdapter;
        if (weekDaySelectAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            weekDaySelectAdapter2 = null;
        }
        recyclerView.setAdapter(weekDaySelectAdapter2);
        activityLoverHealthBinding3.A.setLayoutManager(new GridLayoutManager(getActivity(), 7));
        RecyclerViewSwipeListener recyclerViewSwipeListener = new RecyclerViewSwipeListener(this, new MyTouchListener() { // from class: com.qcwireless.smart.ui.friends.LoverHealthActivity$setupViews$1$touch$1
            @Override // com.qcwireless.smart.ui.friends.LoverHealthActivity.MyTouchListener
            public void touchDirection(int direction) {
                ActivityLoverHealthBinding activityLoverHealthBinding4 = null;
                if (DateUtil.firstDayOfWeekRing(this.this$0.date).getUnixTimestamp() + ((long) 604800) > new DateUtil().getUnixTimestamp() && direction == 2) {
                    String string = this.this$0.getString(R.string.qc_text_229);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                DateUtil dateUtil = this.this$0.date;
                if (direction == 1) {
                    dateUtil.addDay(-7);
                    this.this$0.getViewModel().queryTagData(dateUtil, DateUtil.getWhatDayRing(dateUtil.getUnixTimestamp()));
                } else {
                    dateUtil.addDay(7);
                    if (dateUtil.getZeroTime() > new DateUtil().getUnixTimestamp()) {
                        this.this$0.getViewModel().queryTagData(new DateUtil(), DateUtil.getWhatDayRing(new DateUtil().getUnixTimestamp()));
                        this.this$0.date = new DateUtil();
                        ActivityLoverHealthBinding activityLoverHealthBinding5 = this.this$0.binding;
                        if (activityLoverHealthBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityLoverHealthBinding4 = activityLoverHealthBinding5;
                        }
                        activityLoverHealthBinding4.i.setDateUtil(this.this$0.date);
                        XLog.i(this.this$0.date.getY_M_D());
                        LoverSpaceVM viewModel2 = this.this$0.getViewModel();
                        String y_m_d = this.this$0.date.getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        viewModel2.queryStepDetailByDate(y_m_d);
                        return;
                    }
                    this.this$0.getViewModel().queryTagData(dateUtil, DateUtil.getWhatDayRing(dateUtil.getUnixTimestamp()));
                }
                this.this$0.date = dateUtil;
                ActivityLoverHealthBinding activityLoverHealthBinding6 = this.this$0.binding;
                if (activityLoverHealthBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityLoverHealthBinding4 = activityLoverHealthBinding6;
                }
                activityLoverHealthBinding4.i.setDateUtil(dateUtil);
                XLog.i(dateUtil.getY_M_D());
                LoverSpaceVM viewModel3 = this.this$0.getViewModel();
                String y_m_d2 = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                viewModel3.queryStepDetailByDate(y_m_d2);
            }
        });
        ActivityLoverHealthBinding activityLoverHealthBinding4 = this.binding;
        if (activityLoverHealthBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLoverHealthBinding2 = activityLoverHealthBinding4;
        }
        activityLoverHealthBinding2.A.addOnItemTouchListener(recyclerViewSwipeListener);
        activityLoverHealthBinding3.i.setDateUtil(new DateUtil());
        activityLoverHealthBinding3.i.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.friends.LoverHealthActivity$setupViews$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                activityLoverHealthBinding3.i.setDateUtil(dateUtil);
                LoverSpaceVM viewModel2 = this.getViewModel();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                viewModel2.queryStepDetailByDate(y_m_d);
                this.date = dateUtil;
                XLog.i(this.date.getY_M_D());
                XLog.i(DateUtil.firstDayOfWeekRing(this.date).getY_M_D());
                int whatDayRing2 = DateUtil.getWhatDayRing(this.date.getUnixTimestamp());
                LoverSpaceVM viewModel3 = this.getViewModel();
                DateUtil dateUtilFirstDayOfWeekRing2 = DateUtil.firstDayOfWeekRing(this.date);
                Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing2, "firstDayOfWeekRing(...)");
                viewModel3.queryTagData(dateUtilFirstDayOfWeekRing2, whatDayRing2);
            }
        });
        activityLoverHealthBinding3.i.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoverHealthActivity.setupViews$lambda$1$lambda$0(view);
            }
        });
        getViewModel().loverDataHistory(this.uid);
    }
}
