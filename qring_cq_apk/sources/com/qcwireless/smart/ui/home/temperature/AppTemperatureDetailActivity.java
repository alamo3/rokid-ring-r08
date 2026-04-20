package com.qcwireless.smart.ui.home.temperature;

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
import com.qcwireless.smart.databinding.ActivityAppHeartDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.AppTemperatureEntity;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.home.temperature.adapter.ManualTemperatureDetailAdapter;
import com.qcwireless.smart.ui.home.temperature.bean.AppTemperatureDetailBean;
import com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/AppTemperatureDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "queryManualPressure", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityAppHeartDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityAppHeartDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/temperature/vm/TemperatureViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/temperature/vm/TemperatureViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/temperature/adapter/ManualTemperatureDetailAdapter;", "c", "Lcom/qcwireless/smart/ui/home/temperature/adapter/ManualTemperatureDetailAdapter;", "adapter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppTemperatureDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppTemperatureDetailActivity.kt\ncom/qcwireless/smart/ui/home/temperature/AppTemperatureDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,79:1\n54#2,3:80\n*S KotlinDebug\n*F\n+ 1 AppTemperatureDetailActivity.kt\ncom/qcwireless/smart/ui/home/temperature/AppTemperatureDetailActivity\n*L\n27#1:80,3\n*E\n"})
public final class AppTemperatureDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityAppHeartDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ManualTemperatureDetailAdapter adapter;

    public AppTemperatureDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<TemperatureViewModel>() { // from class: com.qcwireless.smart.ui.home.temperature.AppTemperatureDetailActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TemperatureViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(TemperatureViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TemperatureViewModel getViewModel() {
        return (TemperatureViewModel) this.viewModel.getValue();
    }

    private final void queryManualPressure(final DateUtil date) {
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<AppTemperatureDetailActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.AppTemperatureDetailActivity.queryManualPressure.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AppTemperatureDetailActivity appTemperatureDetailActivity) {
                invoke2(appTemperatureDetailActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull AppTemperatureDetailActivity ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                List<AppTemperatureEntity> listQueryManualPressureAll = TemperatureRepository.INSTANCE.getGetInstance().queryManualPressureAll(date);
                ktxRunOnBgFix.getViewModel().getManualList().clear();
                XLog.i(Integer.valueOf(listQueryManualPressureAll.size()));
                Iterator<T> it = listQueryManualPressureAll.iterator();
                while (it.hasNext()) {
                    ktxRunOnBgFix.getViewModel().getManualList().add(new AppTemperatureDetailBean(r1.getTimestamp(), ((AppTemperatureEntity) it.next()).getTemperature()));
                }
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgFix, new Function1<AppTemperatureDetailActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.AppTemperatureDetailActivity.queryManualPressure.1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AppTemperatureDetailActivity appTemperatureDetailActivity) {
                        invoke2(appTemperatureDetailActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull AppTemperatureDetailActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ManualTemperatureDetailAdapter manualTemperatureDetailAdapter = null;
                        if (ktxRunOnUi.getViewModel().getManualList().size() == 0) {
                            ActivityAppHeartDetailBinding activityAppHeartDetailBinding = ktxRunOnUi.binding;
                            if (activityAppHeartDetailBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityAppHeartDetailBinding = null;
                            }
                            ViewKt.visible(activityAppHeartDetailBinding.c);
                            ActivityAppHeartDetailBinding activityAppHeartDetailBinding2 = ktxRunOnUi.binding;
                            if (activityAppHeartDetailBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityAppHeartDetailBinding2 = null;
                            }
                            ViewKt.visible(activityAppHeartDetailBinding2.g);
                        } else {
                            ActivityAppHeartDetailBinding activityAppHeartDetailBinding3 = ktxRunOnUi.binding;
                            if (activityAppHeartDetailBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityAppHeartDetailBinding3 = null;
                            }
                            ViewKt.gone(activityAppHeartDetailBinding3.c);
                            ActivityAppHeartDetailBinding activityAppHeartDetailBinding4 = ktxRunOnUi.binding;
                            if (activityAppHeartDetailBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityAppHeartDetailBinding4 = null;
                            }
                            ViewKt.gone(activityAppHeartDetailBinding4.g);
                        }
                        ManualTemperatureDetailAdapter manualTemperatureDetailAdapter2 = ktxRunOnUi.adapter;
                        if (manualTemperatureDetailAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            manualTemperatureDetailAdapter = manualTemperatureDetailAdapter2;
                        }
                        manualTemperatureDetailAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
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
        ManualTemperatureDetailAdapter manualTemperatureDetailAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)) : null;
        Intrinsics.checkNotNull(numValueOf);
        long jIntValue = numValueOf.intValue();
        queryManualPressure(new DateUtil(jIntValue, true));
        ManualTemperatureDetailAdapter manualTemperatureDetailAdapter2 = new ManualTemperatureDetailAdapter(this, getViewModel().getManualList());
        this.adapter = manualTemperatureDetailAdapter2;
        manualTemperatureDetailAdapter2.setEmptyView(R.layout.recycleview_heart_empty);
        ActivityAppHeartDetailBinding activityAppHeartDetailBinding = this.binding;
        if (activityAppHeartDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAppHeartDetailBinding = null;
        }
        activityAppHeartDetailBinding.e.h.setText(getString(R.string.qc_text_480));
        activityAppHeartDetailBinding.f.setText(new DateUtil(jIntValue, true).getY_M_D());
        ViewKt.gone(activityAppHeartDetailBinding.e.g);
        activityAppHeartDetailBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityAppHeartDetailBinding.d;
        ManualTemperatureDetailAdapter manualTemperatureDetailAdapter3 = this.adapter;
        if (manualTemperatureDetailAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            manualTemperatureDetailAdapter = manualTemperatureDetailAdapter3;
        }
        recyclerView.setAdapter(manualTemperatureDetailAdapter);
    }
}
