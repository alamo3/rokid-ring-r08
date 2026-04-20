package com.qcwireless.smart.ui.home.muslim;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.MuslimRemindReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.MuslimRemindRsp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityCommonListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.muslim.MuslimTypeCalcActivity;
import com.qcwireless.smart.ui.home.muslim.adapter.MuslimCalcAdapter;
import com.qcwireless.smart.ui.home.muslim.bean.MuslimCalcModel;
import com.qcwireless.smart.ui.home.muslim.bean.RefreshCalcTypeEvent;
import com.qcwireless.smart.ui.home.muslim.bean.RefreshWorshipTimeEvent;
import com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/MuslimTypeCalcActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "observer", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "saveConfirm", "calcWorshipTime", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "binding", "Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "b", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "mViewModel", "", "c", "I", "algorithmIndex", "d", "asrAlgorithmIndex", "Lcom/qcwireless/smart/ui/home/muslim/adapter/MuslimCalcAdapter;", "e", "Lcom/qcwireless/smart/ui/home/muslim/adapter/MuslimCalcAdapter;", "mAdapter", "f", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMuslimTypeCalcActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimTypeCalcActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimTypeCalcActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,151:1\n54#2,3:152\n1872#3,3:155\n*S KotlinDebug\n*F\n+ 1 MuslimTypeCalcActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimTypeCalcActivity\n*L\n29#1:152,3\n110#1:155,3\n*E\n"})
public final class MuslimTypeCalcActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityCommonListBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy mViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int algorithmIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int asrAlgorithmIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MuslimCalcAdapter mAdapter;

    public MuslimTypeCalcActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<MuslimViewModel>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimTypeCalcActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MuslimViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MuslimViewModel.class), qualifier, b);
            }
        });
    }

    private final MuslimViewModel getMViewModel() {
        return (MuslimViewModel) this.mViewModel.getValue();
    }

    private final void initView() {
        ActivityCommonListBinding activityCommonListBinding = this.binding;
        MuslimCalcAdapter muslimCalcAdapter = null;
        if (activityCommonListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCommonListBinding = null;
        }
        activityCommonListBinding.g.h.setText(getString(R.string.qc_muslim_35));
        ViewKt.visible(activityCommonListBinding.g.g);
        activityCommonListBinding.g.g.setText(getString(R.string.qc_text_79));
        activityCommonListBinding.g.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimTypeCalcActivity.initView$lambda$5$lambda$2(this.a, view);
            }
        });
        String string = getString(R.string.qc_muslim_45);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.qc_muslim_39);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.qc_muslim_41);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R.string.qc_muslim_43);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = getString(R.string.qc_muslim_47);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = getString(R.string.qc_muslim_49);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{string, string2, string3, string4, string5, string6});
        String string7 = getString(R.string.qc_muslim_46);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String string8 = getString(R.string.qc_muslim_40);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        String string9 = getString(R.string.qc_muslim_42);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        String string10 = getString(R.string.qc_muslim_44);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        String string11 = getString(R.string.qc_muslim_48);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        String string12 = getString(R.string.qc_muslim_50);
        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{string7, string8, string9, string10, string11, string12});
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < 6) {
            String str = (String) CollectionsKt.getOrNull(listListOf, i);
            if (str == null) {
                str = "";
            }
            String str2 = (String) CollectionsKt.getOrNull(listListOf2, i);
            arrayList.add(new MuslimCalcModel(str, str2 != null ? str2 : "", this.algorithmIndex == i));
            i++;
        }
        activityCommonListBinding.f.setEnableRefresh(false);
        activityCommonListBinding.f.setEnableLoadMore(false);
        this.mAdapter = new MuslimCalcAdapter();
        activityCommonListBinding.e.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityCommonListBinding.e;
        MuslimCalcAdapter muslimCalcAdapter2 = this.mAdapter;
        if (muslimCalcAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            muslimCalcAdapter2 = null;
        }
        recyclerView.setAdapter(muslimCalcAdapter2);
        MuslimCalcAdapter muslimCalcAdapter3 = this.mAdapter;
        if (muslimCalcAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            muslimCalcAdapter3 = null;
        }
        muslimCalcAdapter3.setList(arrayList);
        MuslimCalcAdapter muslimCalcAdapter4 = this.mAdapter;
        if (muslimCalcAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            muslimCalcAdapter = muslimCalcAdapter4;
        }
        muslimCalcAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.s6.t1
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                MuslimTypeCalcActivity.initView$lambda$5$lambda$4(this.a, baseQuickAdapter, view, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$2(MuslimTypeCalcActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.saveConfirm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$4(MuslimTypeCalcActivity this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        this$0.algorithmIndex = i;
        MuslimCalcAdapter muslimCalcAdapter = this$0.mAdapter;
        MuslimCalcAdapter muslimCalcAdapter2 = null;
        if (muslimCalcAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            muslimCalcAdapter = null;
        }
        int i2 = 0;
        for (Object obj : muslimCalcAdapter.getData()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((MuslimCalcModel) obj).setSelect(i == i2);
            i2 = i3;
        }
        MuslimCalcAdapter muslimCalcAdapter3 = this$0.mAdapter;
        if (muslimCalcAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            muslimCalcAdapter2 = muslimCalcAdapter3;
        }
        muslimCalcAdapter2.notifyDataSetChanged();
    }

    private final void observer() {
        MutableLiveData<Boolean> worshipTimeCalculateSuccessLD = getMViewModel().getWorshipTimeCalculateSuccessLD();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimTypeCalcActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.dismissLoadingDialog();
                EventBus.getDefault().post(new RefreshWorshipTimeEvent(true, 0, false, 6, null));
                EventBus.getDefault().post(new RefreshCalcTypeEvent());
                this.this$0.finish();
            }
        };
        worshipTimeCalculateSuccessLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.s6.r1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MuslimTypeCalcActivity.observer$lambda$1$lambda$0(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$1$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveConfirm$lambda$6(MuslimTypeCalcActivity this$0, MuslimRemindRsp muslimRemindRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.calcWorshipTime();
    }

    public final void calcWorshipTime() {
        String lastPrayLocation = UserConfig.INSTANCE.getInstance().getLastPrayLocation();
        if (lastPrayLocation.length() <= 0 || !StringsKt.contains$default((CharSequence) lastPrayLocation, (CharSequence) ",", false, 2, (Object) null)) {
            String string = getString(R.string.qc_muslim_51);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        } else {
            XLog.i("获取缓存的定位信息");
            List listSplit$default = StringsKt.split$default((CharSequence) lastPrayLocation, new String[]{","}, false, 0, 6, (Object) null);
            getMViewModel().calculateWorshipTime(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)), true);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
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
        this.algorithmIndex = getIntent().getIntExtra("algorithm_index", 0);
        this.asrAlgorithmIndex = getIntent().getIntExtra("algorithm_asr_index", 0);
        observer();
        initView();
    }

    public final void saveConfirm() {
        showLoadingDialog();
        CommandHandle.getInstance().executeReqCmd(new MuslimRemindReq(this.algorithmIndex, this.asrAlgorithmIndex), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.u1
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimTypeCalcActivity.saveConfirm$lambda$6(this.a, (MuslimRemindRsp) baseRspCmd);
            }
        });
    }
}
