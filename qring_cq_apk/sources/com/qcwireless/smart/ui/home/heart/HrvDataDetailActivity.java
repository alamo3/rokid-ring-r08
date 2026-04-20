package com.qcwireless.smart.ui.home.heart;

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
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityRingHrvDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.base.view.QHrvLineChartView;
import com.qcwireless.smart.ui.home.heart.HrvDataDetailActivity;
import com.qcwireless.smart.ui.home.heart.adapter.ManualHrvDetailAdapter;
import com.qcwireless.smart.ui.home.heart.bean.HeartRateDetailBean;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HrvDataDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "queryManualPressure", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "startAnim", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityRingHrvDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityRingHrvDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/heart/HrvActivityViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/heart/HrvActivityViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/heart/adapter/ManualHrvDetailAdapter;", "c", "Lcom/qcwireless/smart/ui/home/heart/adapter/ManualHrvDetailAdapter;", "adapter", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvDataDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/heart/HrvDataDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,113:1\n54#2,3:114\n*S KotlinDebug\n*F\n+ 1 HrvDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/heart/HrvDataDetailActivity\n*L\n27#1:114,3\n*E\n"})
public final class HrvDataDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityRingHrvDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ManualHrvDetailAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil date;

    public HrvDataDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<HrvActivityViewModel>() { // from class: com.qcwireless.smart.ui.home.heart.HrvDataDetailActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.heart.HrvActivityViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HrvActivityViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(HrvActivityViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HrvActivityViewModel getViewModel() {
        return (HrvActivityViewModel) this.viewModel.getValue();
    }

    private final void queryManualPressure(final DateUtil date) {
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<HrvDataDetailActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvDataDetailActivity.queryManualPressure.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HrvDataDetailActivity hrvDataDetailActivity) {
                invoke2(hrvDataDetailActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HrvDataDetailActivity ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                List<QHrvLineChartView.HeartDataBean> listQueryHrvByDateDetailResp = HRVRepository.INSTANCE.getGetInstance().queryHrvByDateDetailResp(date);
                ktxRunOnBgFix.getViewModel().getManualList().clear();
                XLog.i(Integer.valueOf(listQueryHrvByDateDetailResp.size()));
                DateUtil dateUtil = date;
                for (QHrvLineChartView.HeartDataBean heartDataBean : listQueryHrvByDateDetailResp) {
                    ktxRunOnBgFix.getViewModel().getManualList().add(new HeartRateDetailBean(dateUtil.getZeroTime() + ((long) (heartDataBean.getMin() * 60)), heartDataBean.getValue()));
                }
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgFix, new Function1<HrvDataDetailActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvDataDetailActivity.queryManualPressure.1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HrvDataDetailActivity hrvDataDetailActivity) {
                        invoke2(hrvDataDetailActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HrvDataDetailActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ManualHrvDetailAdapter manualHrvDetailAdapter = null;
                        if (ktxRunOnUi.getViewModel().getManualList().size() == 0) {
                            ActivityRingHrvDetailBinding activityRingHrvDetailBinding = ktxRunOnUi.binding;
                            if (activityRingHrvDetailBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRingHrvDetailBinding = null;
                            }
                            ViewKt.visible(activityRingHrvDetailBinding.c);
                            ActivityRingHrvDetailBinding activityRingHrvDetailBinding2 = ktxRunOnUi.binding;
                            if (activityRingHrvDetailBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRingHrvDetailBinding2 = null;
                            }
                            ViewKt.visible(activityRingHrvDetailBinding2.g);
                        } else {
                            ActivityRingHrvDetailBinding activityRingHrvDetailBinding3 = ktxRunOnUi.binding;
                            if (activityRingHrvDetailBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRingHrvDetailBinding3 = null;
                            }
                            ViewKt.gone(activityRingHrvDetailBinding3.g);
                            ActivityRingHrvDetailBinding activityRingHrvDetailBinding4 = ktxRunOnUi.binding;
                            if (activityRingHrvDetailBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRingHrvDetailBinding4 = null;
                            }
                            ViewKt.gone(activityRingHrvDetailBinding4.c);
                        }
                        ManualHrvDetailAdapter manualHrvDetailAdapter2 = ktxRunOnUi.adapter;
                        if (manualHrvDetailAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            manualHrvDetailAdapter = manualHrvDetailAdapter2;
                        }
                        manualHrvDetailAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(HrvDataDetailActivity this$0, View view) {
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
        ActivityRingHrvDetailBinding activityRingHrvDetailBinding = this.binding;
        ActivityRingHrvDetailBinding activityRingHrvDetailBinding2 = null;
        if (activityRingHrvDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRingHrvDetailBinding = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityRingHrvDetailBinding.e.g, "rotation", 0.0f, 360.0f);
        float f = getResources().getDisplayMetrics().density * 10000;
        ActivityRingHrvDetailBinding activityRingHrvDetailBinding3 = this.binding;
        if (activityRingHrvDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityRingHrvDetailBinding2 = activityRingHrvDetailBinding3;
        }
        activityRingHrvDetailBinding2.e.g.setCameraDistance(f);
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.start();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityRingHrvDetailBinding activityRingHrvDetailBindingInflate = ActivityRingHrvDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityRingHrvDetailBindingInflate, "inflate(...)");
        this.binding = activityRingHrvDetailBindingInflate;
        if (activityRingHrvDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRingHrvDetailBindingInflate = null;
        }
        ConstraintLayout root = activityRingHrvDetailBindingInflate.getRoot();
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
        ManualHrvDetailAdapter manualHrvDetailAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)) : null;
        Intrinsics.checkNotNull(numValueOf);
        long jIntValue = numValueOf.intValue();
        DateUtil dateUtil = new DateUtil(jIntValue, true);
        this.date = dateUtil;
        queryManualPressure(dateUtil);
        ManualHrvDetailAdapter manualHrvDetailAdapter2 = new ManualHrvDetailAdapter(this, getViewModel().getManualList());
        this.adapter = manualHrvDetailAdapter2;
        manualHrvDetailAdapter2.setEmptyView(R.layout.recycleview_heart_empty);
        ActivityRingHrvDetailBinding activityRingHrvDetailBinding = this.binding;
        if (activityRingHrvDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRingHrvDetailBinding = null;
        }
        activityRingHrvDetailBinding.e.h.setText(getString(R.string.qc_text_480));
        activityRingHrvDetailBinding.f.setText(new DateUtil(jIntValue, true).getY_M_D());
        activityRingHrvDetailBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityRingHrvDetailBinding.d;
        ManualHrvDetailAdapter manualHrvDetailAdapter3 = this.adapter;
        if (manualHrvDetailAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            manualHrvDetailAdapter = manualHrvDetailAdapter3;
        }
        recyclerView.setAdapter(manualHrvDetailAdapter);
        if (this.date.isToday()) {
            ViewKt.visible(activityRingHrvDetailBinding.e.g);
            activityRingHrvDetailBinding.e.g.setBackgroundResource(R.mipmap.data_detail_refresh);
        } else {
            ViewKt.gone(activityRingHrvDetailBinding.e.g);
        }
        activityRingHrvDetailBinding.e.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q6.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HrvDataDetailActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
    }
}
