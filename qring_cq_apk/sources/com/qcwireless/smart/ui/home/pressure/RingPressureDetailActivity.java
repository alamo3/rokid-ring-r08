package com.qcwireless.smart.ui.home.pressure;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityRingPressureDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.PressureDetail;
import com.qcwireless.smart.ui.base.repository.entity.PressureManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.PressureRepository;
import com.qcwireless.smart.ui.base.util.StringUtilsKt;
import com.qcwireless.smart.ui.home.pressure.RingPressureDetailActivity;
import com.qcwireless.smart.ui.home.pressure.adapter.AppManualPressureDetailAdapter;
import com.qcwireless.smart.ui.home.pressure.bean.PressureDetailBean;
import com.qcwireless.smart.ui.home.pressure.day.DayPressureFragmentViewModel;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/qcwireless/smart/ui/home/pressure/RingPressureDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "type", "", "queryManualPressure", "(Lcom/oudmon/qc_utils/date/DateUtil;I)V", "startAnim", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityRingPressureDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityRingPressureDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/pressure/day/DayPressureFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/pressure/day/DayPressureFragmentViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/pressure/adapter/AppManualPressureDetailAdapter;", "c", "Lcom/qcwireless/smart/ui/home/pressure/adapter/AppManualPressureDetailAdapter;", "adapter", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRingPressureDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RingPressureDetailActivity.kt\ncom/qcwireless/smart/ui/home/pressure/RingPressureDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,147:1\n54#2,3:148\n*S KotlinDebug\n*F\n+ 1 RingPressureDetailActivity.kt\ncom/qcwireless/smart/ui/home/pressure/RingPressureDetailActivity\n*L\n30#1:148,3\n*E\n"})
public final class RingPressureDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityRingPressureDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public AppManualPressureDetailAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil date;

    public RingPressureDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<DayPressureFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.pressure.RingPressureDetailActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.pressure.day.DayPressureFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DayPressureFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DayPressureFragmentViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DayPressureFragmentViewModel getViewModel() {
        return (DayPressureFragmentViewModel) this.viewModel.getValue();
    }

    private final void queryManualPressure(final DateUtil date, final int type) {
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<RingPressureDetailActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.RingPressureDetailActivity.queryManualPressure.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RingPressureDetailActivity ringPressureDetailActivity) {
                invoke2(ringPressureDetailActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RingPressureDetailActivity ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                int i = type;
                if (i == 2) {
                    List<PressureManualEntity> listQueryManualPressureAll = PressureRepository.INSTANCE.getGetInstance().queryManualPressureAll(date);
                    ktxRunOnBgFix.getViewModel().getManualList().clear();
                    XLog.i(Integer.valueOf(listQueryManualPressureAll.size()));
                    for (PressureManualEntity pressureManualEntity : listQueryManualPressureAll) {
                        ktxRunOnBgFix.getViewModel().getManualList().add(new PressureDetailBean(pressureManualEntity.getTimestamp(), pressureManualEntity.getPressure()));
                    }
                } else if (i == 1) {
                    PressureRepository getInstance = PressureRepository.INSTANCE.getGetInstance();
                    String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                    String y_m_d = date.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    PressureDetail pressureDetailQueryPressureByDate = getInstance.queryPressureByDate(deviceAddressNoClear, y_m_d);
                    ktxRunOnBgFix.getViewModel().getManualList().clear();
                    if (pressureDetailQueryPressureByDate != null) {
                        int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(pressureDetailQueryPressureByDate.getIndex_str());
                        int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(pressureDetailQueryPressureByDate.getValue());
                        int length = iArrStringToIntArray.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            int i3 = iArrStringToIntArray[i2];
                            if (iArrStringToIntArray2[i2] != 0) {
                                ktxRunOnBgFix.getViewModel().getManualList().add(new PressureDetailBean(((int) new DateUtil(pressureDetailQueryPressureByDate.getUnixTime(), true).getZeroTime()) + (i3 * pressureDetailQueryPressureByDate.getIntervar() * 60), iArrStringToIntArray2[i2]));
                            }
                        }
                    }
                    List<PressureDetailBean> manualList = ktxRunOnBgFix.getViewModel().getManualList();
                    if (manualList.size() > 1) {
                        CollectionsKt.sortWith(manualList, new Comparator() { // from class: com.qcwireless.smart.ui.home.pressure.RingPressureDetailActivity$queryManualPressure$1$invoke$$inlined$sortByDescending$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(Integer.valueOf(((PressureDetailBean) t2).getSeconds() / 60), Integer.valueOf(((PressureDetailBean) t).getSeconds() / 60));
                            }
                        });
                    }
                }
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgFix, new Function1<RingPressureDetailActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.RingPressureDetailActivity.queryManualPressure.1.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(RingPressureDetailActivity ringPressureDetailActivity) {
                        invoke2(ringPressureDetailActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull RingPressureDetailActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        AppManualPressureDetailAdapter appManualPressureDetailAdapter = null;
                        if (ktxRunOnUi.getViewModel().getManualList().size() == 0) {
                            ActivityRingPressureDetailBinding activityRingPressureDetailBinding = ktxRunOnUi.binding;
                            if (activityRingPressureDetailBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRingPressureDetailBinding = null;
                            }
                            ViewKt.visible(activityRingPressureDetailBinding.c);
                            ActivityRingPressureDetailBinding activityRingPressureDetailBinding2 = ktxRunOnUi.binding;
                            if (activityRingPressureDetailBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRingPressureDetailBinding2 = null;
                            }
                            ViewKt.visible(activityRingPressureDetailBinding2.g);
                        } else {
                            ActivityRingPressureDetailBinding activityRingPressureDetailBinding3 = ktxRunOnUi.binding;
                            if (activityRingPressureDetailBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRingPressureDetailBinding3 = null;
                            }
                            ViewKt.gone(activityRingPressureDetailBinding3.c);
                            ActivityRingPressureDetailBinding activityRingPressureDetailBinding4 = ktxRunOnUi.binding;
                            if (activityRingPressureDetailBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRingPressureDetailBinding4 = null;
                            }
                            ViewKt.gone(activityRingPressureDetailBinding4.g);
                        }
                        AppManualPressureDetailAdapter appManualPressureDetailAdapter2 = ktxRunOnUi.adapter;
                        if (appManualPressureDetailAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            appManualPressureDetailAdapter = appManualPressureDetailAdapter2;
                        }
                        appManualPressureDetailAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(RingPressureDetailActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (BleOperateManager.getInstance().isConnected()) {
            this$0.getViewModel().syncTodayData();
            this$0.startAnim();
        } else {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    private final void startAnim() {
        ActivityRingPressureDetailBinding activityRingPressureDetailBinding = this.binding;
        ActivityRingPressureDetailBinding activityRingPressureDetailBinding2 = null;
        if (activityRingPressureDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRingPressureDetailBinding = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityRingPressureDetailBinding.e.g, "rotation", 0.0f, 360.0f);
        float f = getResources().getDisplayMetrics().density * 10000;
        ActivityRingPressureDetailBinding activityRingPressureDetailBinding3 = this.binding;
        if (activityRingPressureDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityRingPressureDetailBinding2 = activityRingPressureDetailBinding3;
        }
        activityRingPressureDetailBinding2.e.g.setCameraDistance(f);
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.start();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityRingPressureDetailBinding activityRingPressureDetailBindingInflate = ActivityRingPressureDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityRingPressureDetailBindingInflate, "inflate(...)");
        this.binding = activityRingPressureDetailBindingInflate;
        if (activityRingPressureDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRingPressureDetailBindingInflate = null;
        }
        ConstraintLayout root = activityRingPressureDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if ((messageEvent instanceof ManualRefreshEvent) && this.date.isToday()) {
            getViewModel().queryPressureByDate(this.date);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        AppManualPressureDetailAdapter appManualPressureDetailAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)) : null;
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = numValueOf.intValue();
        Bundle extras2 = getIntent().getExtras();
        Integer numValueOf2 = extras2 != null ? Integer.valueOf(extras2.getInt("type")) : null;
        Intrinsics.checkNotNull(numValueOf2);
        int iIntValue2 = numValueOf2.intValue();
        long j = iIntValue;
        DateUtil dateUtil = new DateUtil(j, true);
        this.date = dateUtil;
        queryManualPressure(dateUtil, iIntValue2);
        AppManualPressureDetailAdapter appManualPressureDetailAdapter2 = new AppManualPressureDetailAdapter(this, getViewModel().getManualList());
        this.adapter = appManualPressureDetailAdapter2;
        appManualPressureDetailAdapter2.setEmptyView(R.layout.recycleview_heart_empty);
        ActivityRingPressureDetailBinding activityRingPressureDetailBinding = this.binding;
        if (activityRingPressureDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRingPressureDetailBinding = null;
        }
        activityRingPressureDetailBinding.e.h.setText(getString(R.string.qc_text_480));
        activityRingPressureDetailBinding.f.setText(new DateUtil(j, true).getY_M_D());
        ViewKt.gone(activityRingPressureDetailBinding.e.g);
        activityRingPressureDetailBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityRingPressureDetailBinding.d;
        AppManualPressureDetailAdapter appManualPressureDetailAdapter3 = this.adapter;
        if (appManualPressureDetailAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            appManualPressureDetailAdapter = appManualPressureDetailAdapter3;
        }
        recyclerView.setAdapter(appManualPressureDetailAdapter);
        if (this.date.isToday()) {
            ViewKt.visible(activityRingPressureDetailBinding.e.g);
            activityRingPressureDetailBinding.e.g.setBackgroundResource(R.mipmap.data_detail_refresh);
        } else {
            ViewKt.gone(activityRingPressureDetailBinding.e.g);
        }
        activityRingPressureDetailBinding.e.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.x6.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RingPressureDetailActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
    }
}
