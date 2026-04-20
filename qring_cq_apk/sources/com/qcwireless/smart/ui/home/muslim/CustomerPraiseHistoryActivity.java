package com.qcwireless.smart.ui.home.muslim;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityCommonListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.muslim.CustomerPraiseHistoryActivity;
import com.qcwireless.smart.ui.home.muslim.adapter.CustomerPraiseHistoryAdapter;
import com.qcwireless.smart.ui.home.muslim.bean.DayCustomerPraiseModel;
import com.qcwireless.smart.ui.home.muslim.vm.CustomerPraiseVM;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0015¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/CustomerPraiseHistoryActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "iniView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "binding", "Lcom/qcwireless/smart/ui/home/muslim/vm/CustomerPraiseVM;", "b", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/vm/CustomerPraiseVM;", "mViewModel", "Lcom/qcwireless/smart/ui/home/muslim/adapter/CustomerPraiseHistoryAdapter;", "c", "Lcom/qcwireless/smart/ui/home/muslim/adapter/CustomerPraiseHistoryAdapter;", "mAdapter", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "mTvCount", "Landroidx/constraintlayout/widget/ConstraintLayout;", "e", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clsTopHeader", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomerPraiseHistoryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomerPraiseHistoryActivity.kt\ncom/qcwireless/smart/ui/home/muslim/CustomerPraiseHistoryActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,90:1\n54#2,3:91\n*S KotlinDebug\n*F\n+ 1 CustomerPraiseHistoryActivity.kt\ncom/qcwireless/smart/ui/home/muslim/CustomerPraiseHistoryActivity\n*L\n34#1:91,3\n*E\n"})
public final class CustomerPraiseHistoryActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityCommonListBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy mViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public CustomerPraiseHistoryAdapter mAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public TextView mTvCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ConstraintLayout clsTopHeader;

    public CustomerPraiseHistoryActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<CustomerPraiseVM>() { // from class: com.qcwireless.smart.ui.home.muslim.CustomerPraiseHistoryActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.muslim.vm.CustomerPraiseVM] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CustomerPraiseVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(CustomerPraiseVM.class), qualifier, b);
            }
        });
    }

    private final CustomerPraiseVM getMViewModel() {
        return (CustomerPraiseVM) this.mViewModel.getValue();
    }

    private final void iniView() {
        CustomerPraiseHistoryAdapter customerPraiseHistoryAdapter;
        ActivityCommonListBinding activityCommonListBinding = this.binding;
        CustomerPraiseHistoryAdapter customerPraiseHistoryAdapter2 = null;
        if (activityCommonListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCommonListBinding = null;
        }
        activityCommonListBinding.g.h.setText(getString(R.string.qc_muslim_76));
        this.mAdapter = new CustomerPraiseHistoryAdapter();
        activityCommonListBinding.f.setEnableRefresh(false);
        activityCommonListBinding.f.setEnableLoadMore(false);
        activityCommonListBinding.e.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityCommonListBinding.e;
        CustomerPraiseHistoryAdapter customerPraiseHistoryAdapter3 = this.mAdapter;
        if (customerPraiseHistoryAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseHistoryAdapter3 = null;
        }
        recyclerView.setAdapter(customerPraiseHistoryAdapter3);
        activityCommonListBinding.d.setImageResource(R.mipmap.ic_no_history_data);
        activityCommonListBinding.i.setText(getString(R.string.qc_muslim_82));
        View viewInflate = View.inflate(this, R.layout.top_praise_cutomer_history_view, null);
        this.mTvCount = (TextView) viewInflate.findViewById(R.id.tv_count_total);
        this.clsTopHeader = (ConstraintLayout) viewInflate.findViewById(R.id.cls_top_header);
        CustomerPraiseHistoryAdapter customerPraiseHistoryAdapter4 = this.mAdapter;
        if (customerPraiseHistoryAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseHistoryAdapter = null;
        } else {
            customerPraiseHistoryAdapter = customerPraiseHistoryAdapter4;
        }
        Intrinsics.checkNotNull(viewInflate);
        BaseQuickAdapter.addHeaderView$default(customerPraiseHistoryAdapter, viewInflate, 0, 0, 6, null);
        CustomerPraiseHistoryAdapter customerPraiseHistoryAdapter5 = this.mAdapter;
        if (customerPraiseHistoryAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            customerPraiseHistoryAdapter2 = customerPraiseHistoryAdapter5;
        }
        customerPraiseHistoryAdapter2.setHeaderWithEmptyEnable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SetTextI18n"})
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCommonListBinding activityCommonListBindingInflate = ActivityCommonListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityCommonListBindingInflate, "inflate(...)");
        this.binding = activityCommonListBindingInflate;
        if (activityCommonListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCommonListBindingInflate = null;
        }
        ConstraintLayout root = activityCommonListBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        iniView();
        MutableLiveData<Integer> totalLD = getMViewModel().getTotalLD();
        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.CustomerPraiseHistoryActivity.onCreate.1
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
                TextView textView = CustomerPraiseHistoryActivity.this.mTvCount;
                if (textView == null) {
                    return;
                }
                textView.setText(num + CustomerPraiseHistoryActivity.this.getString(R.string.qc_muslim_77));
            }
        };
        totalLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.s6.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CustomerPraiseHistoryActivity.onCreate$lambda$0(function1, obj);
            }
        });
        MutableLiveData<List<DayCustomerPraiseModel>> allDataLd = getMViewModel().getAllDataLd();
        final Function1<List<? extends DayCustomerPraiseModel>, Unit> function12 = new Function1<List<? extends DayCustomerPraiseModel>, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.CustomerPraiseHistoryActivity.onCreate.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends DayCustomerPraiseModel> list) {
                invoke2((List<DayCustomerPraiseModel>) list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<DayCustomerPraiseModel> list) {
                ActivityCommonListBinding activityCommonListBinding = CustomerPraiseHistoryActivity.this.binding;
                CustomerPraiseHistoryAdapter customerPraiseHistoryAdapter = null;
                if (activityCommonListBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCommonListBinding = null;
                }
                ConstraintLayout clsNoData = activityCommonListBinding.c;
                Intrinsics.checkNotNullExpressionValue(clsNoData, "clsNoData");
                clsNoData.setVisibility(list.isEmpty() ? 0 : 8);
                ConstraintLayout constraintLayout = CustomerPraiseHistoryActivity.this.clsTopHeader;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(list.isEmpty() ? 8 : 0);
                }
                CustomerPraiseHistoryAdapter customerPraiseHistoryAdapter2 = CustomerPraiseHistoryActivity.this.mAdapter;
                if (customerPraiseHistoryAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    customerPraiseHistoryAdapter = customerPraiseHistoryAdapter2;
                }
                customerPraiseHistoryAdapter.setList(list);
            }
        };
        allDataLd.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.s6.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CustomerPraiseHistoryActivity.onCreate$lambda$1(function12, obj);
            }
        });
        getMViewModel().getByDeviceAddressOrderedByTime();
    }
}
