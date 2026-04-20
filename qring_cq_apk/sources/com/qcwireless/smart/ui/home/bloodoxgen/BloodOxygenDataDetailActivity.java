package com.qcwireless.smart.ui.home.bloodoxgen;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityBloodOxygenDataDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenDataDetailActivity;
import com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel;
import com.qcwireless.smart.ui.home.bloodoxgen.adapter.BloodOxygenDetailAdapter;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0015¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenDataDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "startAnim", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityBloodOxygenDataDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityBloodOxygenDataDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/bloodoxgen/adapter/BloodOxygenDetailAdapter;", "c", "Lcom/qcwireless/smart/ui/home/bloodoxgen/adapter/BloodOxygenDetailAdapter;", "adapter", "Lcom/oudmon/qc_utils/date/DateUtil;", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "e", "I", "type", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodOxygenDataDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodOxygenDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenDataDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,116:1\n54#2,3:117\n*S KotlinDebug\n*F\n+ 1 BloodOxygenDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenDataDetailActivity\n*L\n23#1:117,3\n*E\n"})
public final class BloodOxygenDataDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityBloodOxygenDataDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public BloodOxygenDetailAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil date;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int type;

    public BloodOxygenDataDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<BloodOxygenViewModel>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenDataDetailActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BloodOxygenViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(BloodOxygenViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BloodOxygenViewModel getViewModel() {
        return (BloodOxygenViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(BloodOxygenDataDetailActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startAnim();
        this$0.getViewModel().syncTodayData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void startAnim() {
        ActivityBloodOxygenDataDetailBinding activityBloodOxygenDataDetailBinding = this.binding;
        ActivityBloodOxygenDataDetailBinding activityBloodOxygenDataDetailBinding2 = null;
        if (activityBloodOxygenDataDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenDataDetailBinding = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityBloodOxygenDataDetailBinding.e.g, "rotation", 0.0f, 360.0f);
        float f = getResources().getDisplayMetrics().density * 10000;
        ActivityBloodOxygenDataDetailBinding activityBloodOxygenDataDetailBinding3 = this.binding;
        if (activityBloodOxygenDataDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBloodOxygenDataDetailBinding2 = activityBloodOxygenDataDetailBinding3;
        }
        activityBloodOxygenDataDetailBinding2.e.g.setCameraDistance(f);
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.start();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityBloodOxygenDataDetailBinding activityBloodOxygenDataDetailBindingInflate = ActivityBloodOxygenDataDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityBloodOxygenDataDetailBindingInflate, "inflate(...)");
        this.binding = activityBloodOxygenDataDetailBindingInflate;
        if (activityBloodOxygenDataDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenDataDetailBindingInflate = null;
        }
        ConstraintLayout root = activityBloodOxygenDataDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if ((messageEvent instanceof ManualRefreshEvent) && this.type <= 0 && this.date.isToday()) {
            getViewModel().queryBloodOxygenByDateDetail(this.date);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"NotifyDataSetChanged"})
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        BloodOxygenDetailAdapter bloodOxygenDetailAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)) : null;
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = numValueOf.intValue();
        Bundle extras2 = getIntent().getExtras();
        Integer numValueOf2 = extras2 != null ? Integer.valueOf(extras2.getInt("type")) : null;
        Intrinsics.checkNotNull(numValueOf2);
        this.type = numValueOf2.intValue();
        long j = iIntValue;
        this.date = new DateUtil(j, true);
        XLog.i(Integer.valueOf(this.type));
        if (this.type > 0) {
            getViewModel().queryAppBloodOxygenByDateDetail(this.date);
        } else {
            getViewModel().queryBloodOxygenByDateDetail(this.date);
        }
        BloodOxygenDetailAdapter bloodOxygenDetailAdapter2 = new BloodOxygenDetailAdapter(this, getViewModel().getDetailList());
        this.adapter = bloodOxygenDetailAdapter2;
        if (this.type > 0) {
            bloodOxygenDetailAdapter2.setApp(true);
        }
        ActivityBloodOxygenDataDetailBinding activityBloodOxygenDataDetailBinding = this.binding;
        if (activityBloodOxygenDataDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodOxygenDataDetailBinding = null;
        }
        activityBloodOxygenDataDetailBinding.e.h.setText(getString(R.string.qc_text_480));
        activityBloodOxygenDataDetailBinding.f.setText(new DateUtil(j, true).getY_M_D());
        if (this.date.isToday()) {
            if (this.type > 0) {
                ViewKt.gone(activityBloodOxygenDataDetailBinding.e.g);
            } else {
                ViewKt.visible(activityBloodOxygenDataDetailBinding.e.g);
            }
            activityBloodOxygenDataDetailBinding.e.g.setBackgroundResource(R.mipmap.data_detail_refresh);
        } else {
            ViewKt.gone(activityBloodOxygenDataDetailBinding.e.g);
        }
        activityBloodOxygenDataDetailBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityBloodOxygenDataDetailBinding.d;
        BloodOxygenDetailAdapter bloodOxygenDetailAdapter3 = this.adapter;
        if (bloodOxygenDetailAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            bloodOxygenDetailAdapter = bloodOxygenDetailAdapter3;
        }
        recyclerView.setAdapter(bloodOxygenDetailAdapter);
        activityBloodOxygenDataDetailBinding.e.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.h6.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodOxygenDataDetailActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        LiveData<BloodOxygenViewModel.BloodOxygenDetail> uiDetail = getViewModel().getUiDetail();
        final Function1<BloodOxygenViewModel.BloodOxygenDetail, Unit> function1 = new Function1<BloodOxygenViewModel.BloodOxygenDetail, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenDataDetailActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenViewModel.BloodOxygenDetail bloodOxygenDetail) {
                invoke2(bloodOxygenDetail);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BloodOxygenViewModel.BloodOxygenDetail bloodOxygenDetail) {
                BloodOxygenDataDetailActivity.this.getViewModel().getDetailList().clear();
                BloodOxygenDataDetailActivity.this.getViewModel().getDetailList().addAll(bloodOxygenDetail.getData());
                BloodOxygenDetailAdapter bloodOxygenDetailAdapter4 = null;
                if (BloodOxygenDataDetailActivity.this.getViewModel().getDetailList().size() == 0) {
                    ActivityBloodOxygenDataDetailBinding activityBloodOxygenDataDetailBinding2 = BloodOxygenDataDetailActivity.this.binding;
                    if (activityBloodOxygenDataDetailBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenDataDetailBinding2 = null;
                    }
                    ViewKt.visible(activityBloodOxygenDataDetailBinding2.c);
                    ActivityBloodOxygenDataDetailBinding activityBloodOxygenDataDetailBinding3 = BloodOxygenDataDetailActivity.this.binding;
                    if (activityBloodOxygenDataDetailBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenDataDetailBinding3 = null;
                    }
                    ViewKt.visible(activityBloodOxygenDataDetailBinding3.g);
                } else {
                    ActivityBloodOxygenDataDetailBinding activityBloodOxygenDataDetailBinding4 = BloodOxygenDataDetailActivity.this.binding;
                    if (activityBloodOxygenDataDetailBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodOxygenDataDetailBinding4 = null;
                    }
                    ViewKt.gone(activityBloodOxygenDataDetailBinding4.c);
                }
                BloodOxygenDetailAdapter bloodOxygenDetailAdapter5 = BloodOxygenDataDetailActivity.this.adapter;
                if (bloodOxygenDetailAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    bloodOxygenDetailAdapter4 = bloodOxygenDetailAdapter5;
                }
                bloodOxygenDetailAdapter4.notifyDataSetChanged();
            }
        };
        uiDetail.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.h6.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodOxygenDataDetailActivity.setupViews$lambda$2(function1, obj);
            }
        });
    }
}
