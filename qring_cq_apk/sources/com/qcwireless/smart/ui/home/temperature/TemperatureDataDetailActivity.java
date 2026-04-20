package com.qcwireless.smart.ui.home.temperature;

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
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityTemperatureDataDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.temperature.TemperatureDataDetailActivity;
import com.qcwireless.smart.ui.home.temperature.adapter.TemperatureDetailAdapter;
import com.qcwireless.smart.ui.home.temperature.bean.TemperatureDetailBean;
import com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0015¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/TemperatureDataDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "startAnim", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityTemperatureDataDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityTemperatureDataDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/temperature/vm/TemperatureViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/temperature/vm/TemperatureViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/temperature/adapter/TemperatureDetailAdapter;", "c", "Lcom/qcwireless/smart/ui/home/temperature/adapter/TemperatureDetailAdapter;", "adapter", "Lcom/oudmon/qc_utils/date/DateUtil;", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemperatureDataDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemperatureDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/temperature/TemperatureDataDetailActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,101:1\n54#2,3:102\n*S KotlinDebug\n*F\n+ 1 TemperatureDataDetailActivity.kt\ncom/qcwireless/smart/ui/home/temperature/TemperatureDataDetailActivity\n*L\n25#1:102,3\n*E\n"})
public final class TemperatureDataDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityTemperatureDataDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public TemperatureDetailAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil date;

    public TemperatureDataDetailActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<TemperatureViewModel>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureDataDetailActivity$special$$inlined$viewModel$default$1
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
        this.date = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TemperatureViewModel getViewModel() {
        return (TemperatureViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(TemperatureDataDetailActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (BleOperateManager.getInstance().isConnected()) {
            this$0.getViewModel().syncTemperatureSingleCheck();
            this$0.startAnim();
        } else {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void startAnim() {
        ActivityTemperatureDataDetailBinding activityTemperatureDataDetailBinding = this.binding;
        ActivityTemperatureDataDetailBinding activityTemperatureDataDetailBinding2 = null;
        if (activityTemperatureDataDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTemperatureDataDetailBinding = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityTemperatureDataDetailBinding.e.g, "rotation", 0.0f, 360.0f);
        float f = getResources().getDisplayMetrics().density * 10000;
        ActivityTemperatureDataDetailBinding activityTemperatureDataDetailBinding3 = this.binding;
        if (activityTemperatureDataDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTemperatureDataDetailBinding2 = activityTemperatureDataDetailBinding3;
        }
        activityTemperatureDataDetailBinding2.e.g.setCameraDistance(f);
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.start();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityTemperatureDataDetailBinding activityTemperatureDataDetailBindingInflate = ActivityTemperatureDataDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityTemperatureDataDetailBindingInflate, "inflate(...)");
        this.binding = activityTemperatureDataDetailBindingInflate;
        if (activityTemperatureDataDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTemperatureDataDetailBindingInflate = null;
        }
        ConstraintLayout root = activityTemperatureDataDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if ((messageEvent instanceof ManualRefreshEvent) && this.date.isToday()) {
            getViewModel().queryTemperatureByDateDetail(this.date);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"NotifyDataSetChanged"})
    public void setupViews() {
        super.setupViews();
        setStatusBarBackground(R.color.color_F9F9F9);
        Bundle extras = getIntent().getExtras();
        TemperatureDetailAdapter temperatureDetailAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)) : null;
        Intrinsics.checkNotNull(numValueOf);
        long jIntValue = numValueOf.intValue();
        this.date = new DateUtil(jIntValue, true);
        getViewModel().queryTemperatureByDateDetail(this.date);
        TemperatureDetailAdapter temperatureDetailAdapter2 = new TemperatureDetailAdapter(this, getViewModel().getDetailList());
        this.adapter = temperatureDetailAdapter2;
        temperatureDetailAdapter2.setEmptyView(R.layout.recycleview_heart_empty);
        ActivityTemperatureDataDetailBinding activityTemperatureDataDetailBinding = this.binding;
        if (activityTemperatureDataDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTemperatureDataDetailBinding = null;
        }
        activityTemperatureDataDetailBinding.e.h.setText(getString(R.string.qc_text_480));
        activityTemperatureDataDetailBinding.f.setText(new DateUtil(jIntValue, true).getY_M_D());
        if (this.date.isToday()) {
            ViewKt.visible(activityTemperatureDataDetailBinding.e.g);
            activityTemperatureDataDetailBinding.e.g.setBackgroundResource(R.mipmap.data_detail_refresh);
        } else {
            ViewKt.gone(activityTemperatureDataDetailBinding.e.g);
        }
        activityTemperatureDataDetailBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityTemperatureDataDetailBinding.d;
        TemperatureDetailAdapter temperatureDetailAdapter3 = this.adapter;
        if (temperatureDetailAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            temperatureDetailAdapter = temperatureDetailAdapter3;
        }
        recyclerView.setAdapter(temperatureDetailAdapter);
        activityTemperatureDataDetailBinding.e.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n7.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemperatureDataDetailActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        LiveData<List<TemperatureDetailBean>> uiDetail = getViewModel().getUiDetail();
        final Function1<List<? extends TemperatureDetailBean>, Unit> function1 = new Function1<List<? extends TemperatureDetailBean>, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.TemperatureDataDetailActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends TemperatureDetailBean> list) {
                invoke2((List<TemperatureDetailBean>) list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<TemperatureDetailBean> list) {
                TemperatureDataDetailActivity.this.getViewModel().getDetailList().clear();
                List<TemperatureDetailBean> detailList = TemperatureDataDetailActivity.this.getViewModel().getDetailList();
                Intrinsics.checkNotNull(list);
                detailList.addAll(list);
                TemperatureDetailAdapter temperatureDetailAdapter4 = null;
                if (TemperatureDataDetailActivity.this.getViewModel().getDetailList().size() == 0) {
                    ActivityTemperatureDataDetailBinding activityTemperatureDataDetailBinding2 = TemperatureDataDetailActivity.this.binding;
                    if (activityTemperatureDataDetailBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityTemperatureDataDetailBinding2 = null;
                    }
                    ViewKt.visible(activityTemperatureDataDetailBinding2.c);
                } else {
                    ActivityTemperatureDataDetailBinding activityTemperatureDataDetailBinding3 = TemperatureDataDetailActivity.this.binding;
                    if (activityTemperatureDataDetailBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityTemperatureDataDetailBinding3 = null;
                    }
                    ViewKt.gone(activityTemperatureDataDetailBinding3.c);
                }
                TemperatureDetailAdapter temperatureDetailAdapter5 = TemperatureDataDetailActivity.this.adapter;
                if (temperatureDetailAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    temperatureDetailAdapter4 = temperatureDetailAdapter5;
                }
                temperatureDetailAdapter4.notifyDataSetChanged();
            }
        };
        uiDetail.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.n7.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TemperatureDataDetailActivity.setupViews$lambda$2(function1, obj);
            }
        });
    }
}
