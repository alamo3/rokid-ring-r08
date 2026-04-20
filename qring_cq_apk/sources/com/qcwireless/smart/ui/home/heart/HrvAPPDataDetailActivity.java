package com.qcwireless.smart.ui.home.heart;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityRingHrvDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.HRVManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.home.heart.adapter.ManualHrvDetailAdapter;
import com.qcwireless.smart.ui.home.heart.bean.HeartRateDetailBean;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HrvAPPDataDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "queryManualPressure", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityRingHrvDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityRingHrvDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/heart/HrvActivityViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/heart/HrvActivityViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/heart/adapter/ManualHrvDetailAdapter;", "c", "Lcom/qcwireless/smart/ui/home/heart/adapter/ManualHrvDetailAdapter;", "adapter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvAPPDataDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvAPPDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/heart/HrvAPPDataDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,72:1\n54#2,3:73\n*S KotlinDebug\n*F\n+ 1 HrvAPPDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/heart/HrvAPPDataDetailActivity\n*L\n20#1:73,3\n*E\n"})
public final class HrvAPPDataDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityRingHrvDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ManualHrvDetailAdapter adapter;

    public HrvAPPDataDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<HrvActivityViewModel>() { // from class: com.qcwireless.smart.ui.home.heart.HrvAPPDataDetailActivity$special$$inlined$viewModel$default$1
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HrvActivityViewModel getViewModel() {
        return (HrvActivityViewModel) this.viewModel.getValue();
    }

    private final void queryManualPressure(final DateUtil date) {
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<HrvAPPDataDetailActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvAPPDataDetailActivity.queryManualPressure.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HrvAPPDataDetailActivity hrvAPPDataDetailActivity) {
                invoke2(hrvAPPDataDetailActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HrvAPPDataDetailActivity ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                List<HRVManualEntity> listQueryManualPressureAll = HRVRepository.INSTANCE.getGetInstance().queryManualPressureAll(date);
                ktxRunOnBgFix.getViewModel().getManualList().clear();
                XLog.i(Integer.valueOf(listQueryManualPressureAll.size()));
                Iterator<T> it = listQueryManualPressureAll.iterator();
                while (it.hasNext()) {
                    ktxRunOnBgFix.getViewModel().getManualList().add(new HeartRateDetailBean(r1.getTimestamp(), ((HRVManualEntity) it.next()).getPressure()));
                }
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgFix, new Function1<HrvAPPDataDetailActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvAPPDataDetailActivity.queryManualPressure.1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HrvAPPDataDetailActivity hrvAPPDataDetailActivity) {
                        invoke2(hrvAPPDataDetailActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HrvAPPDataDetailActivity ktxRunOnUi) {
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
                            ViewKt.gone(activityRingHrvDetailBinding3.c);
                            ActivityRingHrvDetailBinding activityRingHrvDetailBinding4 = ktxRunOnUi.binding;
                            if (activityRingHrvDetailBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRingHrvDetailBinding4 = null;
                            }
                            ViewKt.gone(activityRingHrvDetailBinding4.g);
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

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        ManualHrvDetailAdapter manualHrvDetailAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)) : null;
        Intrinsics.checkNotNull(numValueOf);
        long jIntValue = numValueOf.intValue();
        queryManualPressure(new DateUtil(jIntValue, true));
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
        ViewKt.gone(activityRingHrvDetailBinding.e.g);
        activityRingHrvDetailBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityRingHrvDetailBinding.d;
        ManualHrvDetailAdapter manualHrvDetailAdapter3 = this.adapter;
        if (manualHrvDetailAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            manualHrvDetailAdapter = manualHrvDetailAdapter3;
        }
        recyclerView.setAdapter(manualHrvDetailAdapter);
    }
}
