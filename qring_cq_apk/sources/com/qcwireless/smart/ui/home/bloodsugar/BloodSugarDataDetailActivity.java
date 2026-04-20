package com.qcwireless.smart.ui.home.bloodsugar;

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
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityBloodSugarDataDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivityViewModel;
import com.qcwireless.smart.ui.home.bloodsugar.BloodSugarDataDetailActivity;
import com.qcwireless.smart.ui.home.bloodsugar.adapter.BloodSugarDetailAdapter;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0015¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarDataDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "startAnim", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityBloodSugarDataDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityBloodSugarDataDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivityViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivityViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/bloodsugar/adapter/BloodSugarDetailAdapter;", "c", "Lcom/qcwireless/smart/ui/home/bloodsugar/adapter/BloodSugarDetailAdapter;", "adapter", "Lcom/oudmon/qc_utils/date/DateUtil;", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "e", "I", "type", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodSugarDataDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodSugarDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/bloodsugar/BloodSugarDataDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,110:1\n54#2,3:111\n*S KotlinDebug\n*F\n+ 1 BloodSugarDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/bloodsugar/BloodSugarDataDetailActivity\n*L\n21#1:111,3\n*E\n"})
public final class BloodSugarDataDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityBloodSugarDataDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public BloodSugarDetailAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil date;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int type;

    public BloodSugarDataDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<BloodSugarActivityViewModel>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarDataDetailActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivityViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BloodSugarActivityViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(BloodSugarActivityViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BloodSugarActivityViewModel getViewModel() {
        return (BloodSugarActivityViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(BloodSugarDataDetailActivity this$0, View view) {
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
        ActivityBloodSugarDataDetailBinding activityBloodSugarDataDetailBinding = this.binding;
        ActivityBloodSugarDataDetailBinding activityBloodSugarDataDetailBinding2 = null;
        if (activityBloodSugarDataDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarDataDetailBinding = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityBloodSugarDataDetailBinding.e.g, "rotation", 0.0f, 360.0f);
        float f = getResources().getDisplayMetrics().density * 10000;
        ActivityBloodSugarDataDetailBinding activityBloodSugarDataDetailBinding3 = this.binding;
        if (activityBloodSugarDataDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBloodSugarDataDetailBinding2 = activityBloodSugarDataDetailBinding3;
        }
        activityBloodSugarDataDetailBinding2.e.g.setCameraDistance(f);
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.start();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityBloodSugarDataDetailBinding activityBloodSugarDataDetailBindingInflate = ActivityBloodSugarDataDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityBloodSugarDataDetailBindingInflate, "inflate(...)");
        this.binding = activityBloodSugarDataDetailBindingInflate;
        if (activityBloodSugarDataDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarDataDetailBindingInflate = null;
        }
        ConstraintLayout root = activityBloodSugarDataDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if ((messageEvent instanceof ManualRefreshEvent) && this.date.isToday()) {
            getViewModel().queryBloodSugarByDateDetail(this.date);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"NotifyDataSetChanged"})
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        BloodSugarDetailAdapter bloodSugarDetailAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)) : null;
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = numValueOf.intValue();
        Bundle extras2 = getIntent().getExtras();
        Integer numValueOf2 = extras2 != null ? Integer.valueOf(extras2.getInt("type")) : null;
        Intrinsics.checkNotNull(numValueOf2);
        this.type = numValueOf2.intValue();
        long j = iIntValue;
        this.date = new DateUtil(j, true);
        this.adapter = new BloodSugarDetailAdapter(this, getViewModel().getDetailList());
        if (this.type > 0) {
            getViewModel().queryAppBloodSugarByDateDetail(this.date);
            BloodSugarDetailAdapter bloodSugarDetailAdapter2 = this.adapter;
            if (bloodSugarDetailAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                bloodSugarDetailAdapter2 = null;
            }
            bloodSugarDetailAdapter2.setApp(true);
        } else {
            getViewModel().queryBloodSugarByDateDetail(this.date);
        }
        ActivityBloodSugarDataDetailBinding activityBloodSugarDataDetailBinding = this.binding;
        if (activityBloodSugarDataDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodSugarDataDetailBinding = null;
        }
        activityBloodSugarDataDetailBinding.e.h.setText(getString(R.string.qc_text_480));
        activityBloodSugarDataDetailBinding.f.setText(new DateUtil(j, true).getY_M_D());
        if (!this.date.isToday() || this.type > 0) {
            ViewKt.gone(activityBloodSugarDataDetailBinding.e.g);
        } else {
            ViewKt.gone(activityBloodSugarDataDetailBinding.e.g);
            activityBloodSugarDataDetailBinding.e.g.setBackgroundResource(R.mipmap.data_detail_refresh);
        }
        activityBloodSugarDataDetailBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityBloodSugarDataDetailBinding.d;
        BloodSugarDetailAdapter bloodSugarDetailAdapter3 = this.adapter;
        if (bloodSugarDetailAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            bloodSugarDetailAdapter = bloodSugarDetailAdapter3;
        }
        recyclerView.setAdapter(bloodSugarDetailAdapter);
        activityBloodSugarDataDetailBinding.e.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.i6.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodSugarDataDetailActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        LiveData<BloodSugarActivityViewModel.BloodSugarDetail> uiDetail = getViewModel().getUiDetail();
        final Function1<BloodSugarActivityViewModel.BloodSugarDetail, Unit> function1 = new Function1<BloodSugarActivityViewModel.BloodSugarDetail, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarDataDetailActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivityViewModel.BloodSugarDetail bloodSugarDetail) {
                invoke2(bloodSugarDetail);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BloodSugarActivityViewModel.BloodSugarDetail bloodSugarDetail) {
                BloodSugarDataDetailActivity.this.getViewModel().getDetailList().clear();
                BloodSugarDataDetailActivity.this.getViewModel().getDetailList().addAll(bloodSugarDetail.getData());
                BloodSugarDetailAdapter bloodSugarDetailAdapter4 = null;
                if (BloodSugarDataDetailActivity.this.getViewModel().getDetailList().size() == 0) {
                    ActivityBloodSugarDataDetailBinding activityBloodSugarDataDetailBinding2 = BloodSugarDataDetailActivity.this.binding;
                    if (activityBloodSugarDataDetailBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarDataDetailBinding2 = null;
                    }
                    ViewKt.visible(activityBloodSugarDataDetailBinding2.c);
                    ActivityBloodSugarDataDetailBinding activityBloodSugarDataDetailBinding3 = BloodSugarDataDetailActivity.this.binding;
                    if (activityBloodSugarDataDetailBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarDataDetailBinding3 = null;
                    }
                    ViewKt.visible(activityBloodSugarDataDetailBinding3.g);
                } else {
                    ActivityBloodSugarDataDetailBinding activityBloodSugarDataDetailBinding4 = BloodSugarDataDetailActivity.this.binding;
                    if (activityBloodSugarDataDetailBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodSugarDataDetailBinding4 = null;
                    }
                    ViewKt.gone(activityBloodSugarDataDetailBinding4.c);
                }
                BloodSugarDetailAdapter bloodSugarDetailAdapter5 = BloodSugarDataDetailActivity.this.adapter;
                if (bloodSugarDetailAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    bloodSugarDetailAdapter4 = bloodSugarDetailAdapter5;
                }
                bloodSugarDetailAdapter4.notifyDataSetChanged();
            }
        };
        uiDetail.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.i6.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodSugarDataDetailActivity.setupViews$lambda$2(function1, obj);
            }
        });
    }
}
