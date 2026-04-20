package com.qcwireless.smart.ui.home.heart;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityAppHeartDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.heart.AppHeartDetailActivity;
import com.qcwireless.smart.ui.home.heart.HeartActivityViewModel;
import com.qcwireless.smart.ui.home.heart.adapter.HeartRateDetailAdapter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/AppHeartDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityAppHeartDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityAppHeartDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/heart/adapter/HeartRateDetailAdapter;", "c", "Lcom/qcwireless/smart/ui/home/heart/adapter/HeartRateDetailAdapter;", "adapter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppHeartDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppHeartDetailActivity.kt\ncom/qcwireless/smart/ui/home/heart/AppHeartDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,53:1\n54#2,3:54\n*S KotlinDebug\n*F\n+ 1 AppHeartDetailActivity.kt\ncom/qcwireless/smart/ui/home/heart/AppHeartDetailActivity\n*L\n15#1:54,3\n*E\n"})
public final class AppHeartDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityAppHeartDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public HeartRateDetailAdapter adapter;

    public AppHeartDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<HeartActivityViewModel>() { // from class: com.qcwireless.smart.ui.home.heart.AppHeartDetailActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.heart.HeartActivityViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HeartActivityViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(HeartActivityViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HeartActivityViewModel getViewModel() {
        return (HeartActivityViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAppHeartDetailBinding activityAppHeartDetailBindingInflate = ActivityAppHeartDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityAppHeartDetailBindingInflate, "inflate(...)");
        this.binding = activityAppHeartDetailBindingInflate;
        if (activityAppHeartDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAppHeartDetailBindingInflate = null;
        }
        ConstraintLayout root = activityAppHeartDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        HeartRateDetailAdapter heartRateDetailAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)) : null;
        Intrinsics.checkNotNull(numValueOf);
        final int iIntValue = numValueOf.intValue();
        long j = iIntValue;
        getViewModel().queryAppHeartRateByDateDetail(new DateUtil(j, true));
        HeartRateDetailAdapter heartRateDetailAdapter2 = new HeartRateDetailAdapter(this, getViewModel().getDetailList());
        this.adapter = heartRateDetailAdapter2;
        heartRateDetailAdapter2.setEmptyView(R.layout.recycleview_heart_empty);
        ActivityAppHeartDetailBinding activityAppHeartDetailBinding = this.binding;
        if (activityAppHeartDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAppHeartDetailBinding = null;
        }
        activityAppHeartDetailBinding.e.h.setText(getString(R.string.qc_text_480));
        activityAppHeartDetailBinding.f.setText(new DateUtil(j, true).getY_M_D());
        ViewKt.gone(activityAppHeartDetailBinding.e.g);
        activityAppHeartDetailBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityAppHeartDetailBinding.d;
        HeartRateDetailAdapter heartRateDetailAdapter3 = this.adapter;
        if (heartRateDetailAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            heartRateDetailAdapter = heartRateDetailAdapter3;
        }
        recyclerView.setAdapter(heartRateDetailAdapter);
        LiveData<HeartActivityViewModel.HeartRateDetail> uiDetail = getViewModel().getUiDetail();
        final Function1<HeartActivityViewModel.HeartRateDetail, Unit> function1 = new Function1<HeartActivityViewModel.HeartRateDetail, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.AppHeartDetailActivity.setupViews.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartActivityViewModel.HeartRateDetail heartRateDetail) {
                invoke2(heartRateDetail);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HeartActivityViewModel.HeartRateDetail heartRateDetail) {
                AppHeartDetailActivity.this.getViewModel().getDetailList().clear();
                AppHeartDetailActivity.this.getViewModel().getDetailList().addAll(heartRateDetail.getData());
                HeartRateDetailAdapter heartRateDetailAdapter4 = null;
                if (AppHeartDetailActivity.this.getViewModel().getDetailList().size() == 0) {
                    ActivityAppHeartDetailBinding activityAppHeartDetailBinding2 = AppHeartDetailActivity.this.binding;
                    if (activityAppHeartDetailBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityAppHeartDetailBinding2 = null;
                    }
                    ViewKt.visible(activityAppHeartDetailBinding2.c);
                    if (new DateUtil(iIntValue, true).isToday()) {
                        ActivityAppHeartDetailBinding activityAppHeartDetailBinding3 = AppHeartDetailActivity.this.binding;
                        if (activityAppHeartDetailBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityAppHeartDetailBinding3 = null;
                        }
                        ViewKt.visible(activityAppHeartDetailBinding3.g);
                    } else {
                        ActivityAppHeartDetailBinding activityAppHeartDetailBinding4 = AppHeartDetailActivity.this.binding;
                        if (activityAppHeartDetailBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityAppHeartDetailBinding4 = null;
                        }
                        ViewKt.visible(activityAppHeartDetailBinding4.g);
                    }
                } else {
                    ActivityAppHeartDetailBinding activityAppHeartDetailBinding5 = AppHeartDetailActivity.this.binding;
                    if (activityAppHeartDetailBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityAppHeartDetailBinding5 = null;
                    }
                    ViewKt.gone(activityAppHeartDetailBinding5.c);
                }
                HeartRateDetailAdapter heartRateDetailAdapter5 = AppHeartDetailActivity.this.adapter;
                if (heartRateDetailAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    heartRateDetailAdapter4 = heartRateDetailAdapter5;
                }
                heartRateDetailAdapter4.notifyDataSetChanged();
            }
        };
        uiDetail.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.q6.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AppHeartDetailActivity.setupViews$lambda$1(function1, obj);
            }
        });
    }
}
