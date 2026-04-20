package com.qcwireless.smart.ui.home.bp;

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
import com.qcwireless.smart.databinding.ActivityBloodPressureDataDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.bp.BloodPressureDataDetailActivity;
import com.qcwireless.smart.ui.home.bp.BloodPressureViewModel;
import com.qcwireless.smart.ui.home.bp.adapter.BloodPressureDetailAdapter;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0015¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/qcwireless/smart/ui/home/bp/BloodPressureDataDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "startAnim", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityBloodPressureDataDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityBloodPressureDataDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/bp/BloodPressureViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/bp/BloodPressureViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/bp/adapter/BloodPressureDetailAdapter;", "c", "Lcom/qcwireless/smart/ui/home/bp/adapter/BloodPressureDetailAdapter;", "adapter", "Lcom/oudmon/qc_utils/date/DateUtil;", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodPressureDataDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodPressureDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/bp/BloodPressureDataDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,93:1\n54#2,3:94\n*S KotlinDebug\n*F\n+ 1 BloodPressureDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/bp/BloodPressureDataDetailActivity\n*L\n21#1:94,3\n*E\n"})
public final class BloodPressureDataDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityBloodPressureDataDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public BloodPressureDetailAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil date;

    public BloodPressureDataDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<BloodPressureViewModel>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureDataDetailActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.bp.BloodPressureViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BloodPressureViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(BloodPressureViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BloodPressureViewModel getViewModel() {
        return (BloodPressureViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(BloodPressureDataDetailActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startAnim();
        this$0.getViewModel().syncBp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void startAnim() {
        ActivityBloodPressureDataDetailBinding activityBloodPressureDataDetailBinding = this.binding;
        ActivityBloodPressureDataDetailBinding activityBloodPressureDataDetailBinding2 = null;
        if (activityBloodPressureDataDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureDataDetailBinding = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityBloodPressureDataDetailBinding.e.g, "rotation", 0.0f, 360.0f);
        float f = getResources().getDisplayMetrics().density * 10000;
        ActivityBloodPressureDataDetailBinding activityBloodPressureDataDetailBinding3 = this.binding;
        if (activityBloodPressureDataDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBloodPressureDataDetailBinding2 = activityBloodPressureDataDetailBinding3;
        }
        activityBloodPressureDataDetailBinding2.e.g.setCameraDistance(f);
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.start();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityBloodPressureDataDetailBinding activityBloodPressureDataDetailBindingInflate = ActivityBloodPressureDataDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityBloodPressureDataDetailBindingInflate, "inflate(...)");
        this.binding = activityBloodPressureDataDetailBindingInflate;
        if (activityBloodPressureDataDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureDataDetailBindingInflate = null;
        }
        ConstraintLayout root = activityBloodPressureDataDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if ((messageEvent instanceof ManualRefreshEvent) && this.date.isToday()) {
            getViewModel().queryBloodPressureByDateDetail(this.date);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"NotifyDataSetChanged"})
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        BloodPressureDetailAdapter bloodPressureDetailAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)) : null;
        Intrinsics.checkNotNull(numValueOf);
        long jIntValue = numValueOf.intValue();
        this.date = new DateUtil(jIntValue, true);
        getViewModel().queryBloodPressureByDateDetail(this.date);
        this.adapter = new BloodPressureDetailAdapter(this, getViewModel().getDetailList());
        ActivityBloodPressureDataDetailBinding activityBloodPressureDataDetailBinding = this.binding;
        if (activityBloodPressureDataDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBloodPressureDataDetailBinding = null;
        }
        activityBloodPressureDataDetailBinding.e.h.setText(getString(R.string.qc_text_480));
        activityBloodPressureDataDetailBinding.f.setText(new DateUtil(jIntValue, true).getY_M_D());
        if (this.date.isToday()) {
            ViewKt.visible(activityBloodPressureDataDetailBinding.e.g);
            activityBloodPressureDataDetailBinding.e.g.setBackgroundResource(R.mipmap.data_detail_refresh);
        } else {
            ViewKt.gone(activityBloodPressureDataDetailBinding.e.g);
        }
        activityBloodPressureDataDetailBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityBloodPressureDataDetailBinding.d;
        BloodPressureDetailAdapter bloodPressureDetailAdapter2 = this.adapter;
        if (bloodPressureDetailAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            bloodPressureDetailAdapter = bloodPressureDetailAdapter2;
        }
        recyclerView.setAdapter(bloodPressureDetailAdapter);
        activityBloodPressureDataDetailBinding.e.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.j6.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodPressureDataDetailActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        LiveData<BloodPressureViewModel.BloodPressureDetail> uiDetail = getViewModel().getUiDetail();
        final Function1<BloodPressureViewModel.BloodPressureDetail, Unit> function1 = new Function1<BloodPressureViewModel.BloodPressureDetail, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureDataDetailActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodPressureViewModel.BloodPressureDetail bloodPressureDetail) {
                invoke2(bloodPressureDetail);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BloodPressureViewModel.BloodPressureDetail bloodPressureDetail) {
                BloodPressureDataDetailActivity.this.getViewModel().getDetailList().clear();
                BloodPressureDataDetailActivity.this.getViewModel().getDetailList().addAll(bloodPressureDetail.getListData());
                BloodPressureDetailAdapter bloodPressureDetailAdapter3 = null;
                if (BloodPressureDataDetailActivity.this.getViewModel().getDetailList().size() == 0) {
                    ActivityBloodPressureDataDetailBinding activityBloodPressureDataDetailBinding2 = BloodPressureDataDetailActivity.this.binding;
                    if (activityBloodPressureDataDetailBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodPressureDataDetailBinding2 = null;
                    }
                    ViewKt.visible(activityBloodPressureDataDetailBinding2.c);
                    ActivityBloodPressureDataDetailBinding activityBloodPressureDataDetailBinding3 = BloodPressureDataDetailActivity.this.binding;
                    if (activityBloodPressureDataDetailBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodPressureDataDetailBinding3 = null;
                    }
                    ViewKt.visible(activityBloodPressureDataDetailBinding3.g);
                } else {
                    ActivityBloodPressureDataDetailBinding activityBloodPressureDataDetailBinding4 = BloodPressureDataDetailActivity.this.binding;
                    if (activityBloodPressureDataDetailBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityBloodPressureDataDetailBinding4 = null;
                    }
                    ViewKt.gone(activityBloodPressureDataDetailBinding4.c);
                }
                BloodPressureDetailAdapter bloodPressureDetailAdapter4 = BloodPressureDataDetailActivity.this.adapter;
                if (bloodPressureDetailAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    bloodPressureDetailAdapter3 = bloodPressureDetailAdapter4;
                }
                bloodPressureDetailAdapter3.notifyDataSetChanged();
            }
        };
        uiDetail.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.j6.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodPressureDataDetailActivity.setupViews$lambda$2(function1, obj);
            }
        });
    }
}
