package com.qcwireless.smart.ui.home.bp;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityManualBloodPressureDetailBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.BloodPressureManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.home.bp.adapter.ManualBloodPressureDetailBgAdapter;
import com.qcwireless.smart.ui.home.bp.bean.BpDetailBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/home/bp/ManualBloodPressureDetailActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "queryManualBloodPressure", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityManualBloodPressureDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityManualBloodPressureDetailBinding;", "binding", "", "Lcom/qcwireless/smart/ui/home/bp/bean/BpDetailBean;", "b", "Ljava/util/List;", "getManualList", "()Ljava/util/List;", "manualList", "Lcom/qcwireless/smart/ui/home/bp/adapter/ManualBloodPressureDetailBgAdapter;", "c", "Lcom/qcwireless/smart/ui/home/bp/adapter/ManualBloodPressureDetailBgAdapter;", "adapter", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ManualBloodPressureDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityManualBloodPressureDetailBinding binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ManualBloodPressureDetailBgAdapter adapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List manualList = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil date = new DateUtil();

    private final void queryManualBloodPressure(final DateUtil date) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<ManualBloodPressureDetailActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.ManualBloodPressureDetailActivity.queryManualBloodPressure.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ManualBloodPressureDetailActivity manualBloodPressureDetailActivity) {
                invoke2(manualBloodPressureDetailActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ManualBloodPressureDetailActivity ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                BloodPressureRepository getInstance = BloodPressureRepository.INSTANCE.getGetInstance();
                String y_m_d = date.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                List<BloodPressureManualEntity> listQueryManualBloodPressureAll = getInstance.queryManualBloodPressureAll(y_m_d);
                ktxRunOnBgSingle.getManualList().clear();
                XLog.i(Integer.valueOf(listQueryManualBloodPressureAll.size()));
                for (BloodPressureManualEntity bloodPressureManualEntity : listQueryManualBloodPressureAll) {
                    ktxRunOnBgSingle.getManualList().add(new BpDetailBean(new DateUtil(bloodPressureManualEntity.getTimestamp(), true).getTodayMin(), bloodPressureManualEntity.getSbp(), bloodPressureManualEntity.getDbp(), bloodPressureManualEntity.getTimestamp()));
                }
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<ManualBloodPressureDetailActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.ManualBloodPressureDetailActivity.queryManualBloodPressure.1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ManualBloodPressureDetailActivity manualBloodPressureDetailActivity) {
                        invoke2(manualBloodPressureDetailActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull ManualBloodPressureDetailActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ManualBloodPressureDetailBgAdapter manualBloodPressureDetailBgAdapter = null;
                        if (ktxRunOnUi.getManualList().size() == 0) {
                            ActivityManualBloodPressureDetailBinding activityManualBloodPressureDetailBinding = ktxRunOnUi.binding;
                            if (activityManualBloodPressureDetailBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityManualBloodPressureDetailBinding = null;
                            }
                            ViewKt.visible(activityManualBloodPressureDetailBinding.c);
                            ActivityManualBloodPressureDetailBinding activityManualBloodPressureDetailBinding2 = ktxRunOnUi.binding;
                            if (activityManualBloodPressureDetailBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityManualBloodPressureDetailBinding2 = null;
                            }
                            ViewKt.visible(activityManualBloodPressureDetailBinding2.g);
                        } else {
                            ActivityManualBloodPressureDetailBinding activityManualBloodPressureDetailBinding3 = ktxRunOnUi.binding;
                            if (activityManualBloodPressureDetailBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityManualBloodPressureDetailBinding3 = null;
                            }
                            ViewKt.gone(activityManualBloodPressureDetailBinding3.c);
                            ActivityManualBloodPressureDetailBinding activityManualBloodPressureDetailBinding4 = ktxRunOnUi.binding;
                            if (activityManualBloodPressureDetailBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityManualBloodPressureDetailBinding4 = null;
                            }
                            ViewKt.gone(activityManualBloodPressureDetailBinding4.g);
                        }
                        ManualBloodPressureDetailBgAdapter manualBloodPressureDetailBgAdapter2 = ktxRunOnUi.adapter;
                        if (manualBloodPressureDetailBgAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            manualBloodPressureDetailBgAdapter = manualBloodPressureDetailBgAdapter2;
                        }
                        manualBloodPressureDetailBgAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    @NotNull
    public final List<BpDetailBean> getManualList() {
        return this.manualList;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityManualBloodPressureDetailBinding activityManualBloodPressureDetailBindingInflate = ActivityManualBloodPressureDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityManualBloodPressureDetailBindingInflate, "inflate(...)");
        this.binding = activityManualBloodPressureDetailBindingInflate;
        if (activityManualBloodPressureDetailBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityManualBloodPressureDetailBindingInflate = null;
        }
        ConstraintLayout root = activityManualBloodPressureDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if ((messageEvent instanceof ManualRefreshEvent) && this.date.isToday()) {
            queryManualBloodPressure(this.date);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        ManualBloodPressureDetailBgAdapter manualBloodPressureDetailBgAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt(LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)) : null;
        Intrinsics.checkNotNull(numValueOf);
        long jIntValue = numValueOf.intValue();
        this.date = new DateUtil(jIntValue, true);
        this.adapter = new ManualBloodPressureDetailBgAdapter(this, this.manualList);
        ActivityManualBloodPressureDetailBinding activityManualBloodPressureDetailBinding = this.binding;
        if (activityManualBloodPressureDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityManualBloodPressureDetailBinding = null;
        }
        activityManualBloodPressureDetailBinding.e.h.setText(getString(R.string.qc_text_480));
        activityManualBloodPressureDetailBinding.f.setText(new DateUtil(jIntValue, true).getY_M_D());
        activityManualBloodPressureDetailBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityManualBloodPressureDetailBinding.d;
        ManualBloodPressureDetailBgAdapter manualBloodPressureDetailBgAdapter2 = this.adapter;
        if (manualBloodPressureDetailBgAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            manualBloodPressureDetailBgAdapter = manualBloodPressureDetailBgAdapter2;
        }
        recyclerView.setAdapter(manualBloodPressureDetailBgAdapter);
        queryManualBloodPressure(this.date);
    }
}
