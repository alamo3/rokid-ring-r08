package com.qcwireless.smart.ui.home.sleep;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.databinding.ActivitySleepContinuityBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.home.sleep.adapter.TargetContinuityAdapter;
import com.qcwireless.smart.ui.home.sleep.bean.SleepTargetWithTimeBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/SleepContinuityActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "initData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivitySleepContinuityBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivitySleepContinuityBinding;", "binding", "Lcom/qcwireless/smart/ui/home/sleep/adapter/TargetContinuityAdapter;", "b", "Lcom/qcwireless/smart/ui/home/sleep/adapter/TargetContinuityAdapter;", "adapter", "", "Lcom/qcwireless/smart/ui/home/sleep/bean/SleepTargetWithTimeBean;", "c", "Ljava/util/List;", "list", "", "d", "I", "time", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SleepContinuityActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivitySleepContinuityBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public TargetContinuityAdapter adapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List list = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int time;

    private final void initData() {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<SleepContinuityActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.SleepContinuityActivity.initData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepContinuityActivity sleepContinuityActivity) {
                invoke2(sleepContinuityActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SleepContinuityActivity ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                TargetEntity targetEntityQueryTarget = UserProfileRepository.INSTANCE.getGetInstance().queryTarget();
                if (targetEntityQueryTarget == null) {
                    targetEntityQueryTarget = TargetEntity.INSTANCE.getDeFault();
                }
                ActivitySleepContinuityBinding activitySleepContinuityBinding = ktxRunOnBgSingleAnother.binding;
                ActivitySleepContinuityBinding activitySleepContinuityBinding2 = null;
                if (activitySleepContinuityBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySleepContinuityBinding = null;
                }
                activitySleepContinuityBinding.h.setText(DateUtil.dayMinToStr(targetEntityQueryTarget.getSleepStart()));
                ActivitySleepContinuityBinding activitySleepContinuityBinding3 = ktxRunOnBgSingleAnother.binding;
                if (activitySleepContinuityBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activitySleepContinuityBinding2 = activitySleepContinuityBinding3;
                }
                activitySleepContinuityBinding2.g.setText(DateUtil.dayMinToStr(targetEntityQueryTarget.getSleepEnd()));
                for (int i = 6; -1 < i; i--) {
                    DateUtil dateUtil = new DateUtil(ktxRunOnBgSingleAnother.time, true);
                    dateUtil.addDay(-i);
                    String strFetchToDay = new DateUtil().fetchToDay(dateUtil.getDay());
                    Intrinsics.checkNotNullExpressionValue(strFetchToDay, "fetchToDay(...)");
                    SleepTargetWithTimeBean sleepTargetWithTimeBean = new SleepTargetWithTimeBean(false, 0, false, 0, strFetchToDay, targetEntityQueryTarget.getSleepStart(), targetEntityQueryTarget.getSleepEnd());
                    SleepDetailRepository getInstance = SleepDetailRepository.INSTANCE.getGetInstance();
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    if (getInstance.querySleepTotalByDate(y_m_d) != null) {
                        if (targetEntityQueryTarget.getSleepStart() - targetEntityQueryTarget.getSleepEnd() >= 540) {
                            if (new DateUtil(r2.getStartTime(), true).getTodayMin() >= 1080 && new DateUtil(r2.getStartTime(), true).getTodayMin() <= targetEntityQueryTarget.getSleepStart()) {
                                sleepTargetWithTimeBean.setStartFinish(true);
                            }
                        } else if (new DateUtil(r2.getStartTime(), true).getTodayMin() <= targetEntityQueryTarget.getSleepStart()) {
                            sleepTargetWithTimeBean.setStartFinish(true);
                        }
                        if (new DateUtil(r2.getEndTime(), true).getTodayMin() >= targetEntityQueryTarget.getSleepEnd()) {
                            sleepTargetWithTimeBean.setEndFinish(true);
                        }
                        sleepTargetWithTimeBean.setStartMin((int) new DateUtil(r2.getStartTime(), true).getUnixTimestamp());
                        sleepTargetWithTimeBean.setEndMin((int) new DateUtil(r2.getEndTime(), true).getUnixTimestamp());
                        sleepTargetWithTimeBean.setMax(targetEntityQueryTarget.getSleepEnd());
                        sleepTargetWithTimeBean.setMin(targetEntityQueryTarget.getSleepStart());
                        XLog.i(new Gson().toJson(sleepTargetWithTimeBean));
                    }
                    ktxRunOnBgSingleAnother.list.add(sleepTargetWithTimeBean);
                }
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySleepContinuityBinding activitySleepContinuityBindingInflate = ActivitySleepContinuityBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activitySleepContinuityBindingInflate, "inflate(...)");
        this.binding = activitySleepContinuityBindingInflate;
        if (activitySleepContinuityBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepContinuityBindingInflate = null;
        }
        ConstraintLayout root = activitySleepContinuityBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        ActivitySleepContinuityBinding activitySleepContinuityBinding = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("startTime")) : null;
        Intrinsics.checkNotNull(numValueOf);
        this.time = numValueOf.intValue();
        this.adapter = new TargetContinuityAdapter(this, this.list);
        ActivitySleepContinuityBinding activitySleepContinuityBinding2 = this.binding;
        if (activitySleepContinuityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepContinuityBinding2 = null;
        }
        activitySleepContinuityBinding2.e.h.setText(getString(R.string.ring_text_mine_65));
        ActivitySleepContinuityBinding activitySleepContinuityBinding3 = this.binding;
        if (activitySleepContinuityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepContinuityBinding3 = null;
        }
        activitySleepContinuityBinding3.d.setLayoutManager(new LinearLayoutManager(getActivity()));
        ActivitySleepContinuityBinding activitySleepContinuityBinding4 = this.binding;
        if (activitySleepContinuityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepContinuityBinding4 = null;
        }
        RecyclerView recyclerView = activitySleepContinuityBinding4.d;
        TargetContinuityAdapter targetContinuityAdapter = this.adapter;
        if (targetContinuityAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            targetContinuityAdapter = null;
        }
        recyclerView.setAdapter(targetContinuityAdapter);
        DateUtil dateUtil = new DateUtil(this.time, true);
        DateUtil dateUtil2 = new DateUtil(this.time, true);
        dateUtil2.addDay(-6);
        ActivitySleepContinuityBinding activitySleepContinuityBinding5 = this.binding;
        if (activitySleepContinuityBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySleepContinuityBinding = activitySleepContinuityBinding5;
        }
        activitySleepContinuityBinding.f.setText(dateUtil2.getY_M_D() + "~" + dateUtil.getY_M_D());
        initData();
    }
}
