package com.qcwireless.smart.ui.home.muslim;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.MuslimRemindReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.MuslimRemindRsp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityMuslimCalculateTypeBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.muslim.MuslimCalculateTypeActivity;
import com.qcwireless.smart.ui.home.muslim.bean.RefreshCalcTypeEvent;
import com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/MuslimCalculateTypeActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "observer", "initView", "", "algorithmIndex", "asrAlgorithmIndex", "refreshUI", "(II)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/qcwireless/smart/ui/home/muslim/bean/RefreshCalcTypeEvent;", "event", "refreshCalc", "(Lcom/qcwireless/smart/ui/home/muslim/bean/RefreshCalcTypeEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityMuslimCalculateTypeBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMuslimCalculateTypeBinding;", "binding", "b", "I", "c", "Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "d", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "mViewModel", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMuslimCalculateTypeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimCalculateTypeActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimCalculateTypeActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n54#2,3:104\n16#3,9:107\n25#3,2:117\n86#3,38:119\n27#3:157\n16#3,9:158\n25#3,2:168\n86#3,38:170\n27#3:208\n1#4:116\n1#4:167\n*S KotlinDebug\n*F\n+ 1 MuslimCalculateTypeActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimCalculateTypeActivity\n*L\n24#1:104,3\n70#1:107,9\n70#1:117,2\n70#1:119,38\n70#1:157\n77#1:158,9\n77#1:168,2\n77#1:170,38\n77#1:208\n70#1:116\n77#1:167\n*E\n"})
public final class MuslimCalculateTypeActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMuslimCalculateTypeBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int algorithmIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int asrAlgorithmIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy mViewModel;

    public MuslimCalculateTypeActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<MuslimViewModel>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimCalculateTypeActivity$special$$inlined$viewModel$default$1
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
        CommandHandle.getInstance().executeReqCmd(new MuslimRemindReq(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.t
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimCalculateTypeActivity.initView$lambda$2(this.a, (MuslimRemindRsp) baseRspCmd);
            }
        });
        ActivityMuslimCalculateTypeBinding activityMuslimCalculateTypeBinding = this.binding;
        if (activityMuslimCalculateTypeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimCalculateTypeBinding = null;
        }
        activityMuslimCalculateTypeBinding.d.h.setText(getString(R.string.ring_text_mine_124));
        activityMuslimCalculateTypeBinding.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimCalculateTypeActivity.initView$lambda$5$lambda$3(this.a, view);
            }
        });
        activityMuslimCalculateTypeBinding.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimCalculateTypeActivity.initView$lambda$5$lambda$4(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(MuslimCalculateTypeActivity this$0, MuslimRemindRsp muslimRemindRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.algorithmIndex = muslimRemindRsp.getAlgorithmIndex();
        this$0.asrAlgorithmIndex = muslimRemindRsp.getAsrAlgorithmIndex();
        this$0.refreshUI(muslimRemindRsp.getAlgorithmIndex(), muslimRemindRsp.getAsrAlgorithmIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$3(MuslimCalculateTypeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{new Pair("algorithm_index", Integer.valueOf(this$0.algorithmIndex)), new Pair("algorithm_asr_index", Integer.valueOf(this$0.asrAlgorithmIndex))});
        ArrayList<Pair> arrayList = new ArrayList();
        if (listListOf != null) {
            arrayList.addAll(listListOf);
        }
        Intent intent = new Intent(this$0, (Class<?>) MuslimTypeCalcActivity.class);
        for (Pair pair : arrayList) {
            if (pair != null) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if (second instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                } else if (second instanceof Byte) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                } else if (second instanceof Character) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                } else if (second instanceof Short) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                } else if (second instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                } else if (second instanceof Long) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                } else if (second instanceof Float) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                } else if (second instanceof Double) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                } else if (second instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                } else if (second instanceof CharSequence) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                } else if (second instanceof Parcelable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else if (second instanceof Object[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof ArrayList) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof Serializable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof boolean[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                } else if (second instanceof byte[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                } else if (second instanceof short[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                } else if (second instanceof char[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                } else if (second instanceof int[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                } else if (second instanceof long[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                } else if (second instanceof float[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                } else if (second instanceof double[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                } else if (second instanceof Bundle) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                } else if (second instanceof Intent) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else {
                    Unit unit = Unit.a;
                }
            }
        }
        this$0.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$4(MuslimCalculateTypeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{new Pair("algorithm_index", Integer.valueOf(this$0.algorithmIndex)), new Pair("algorithm_asr_index", Integer.valueOf(this$0.asrAlgorithmIndex))});
        ArrayList<Pair> arrayList = new ArrayList();
        if (listListOf != null) {
            arrayList.addAll(listListOf);
        }
        Intent intent = new Intent(this$0, (Class<?>) MuslimTypeAsrActivity.class);
        for (Pair pair : arrayList) {
            if (pair != null) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if (second instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                } else if (second instanceof Byte) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                } else if (second instanceof Character) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                } else if (second instanceof Short) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                } else if (second instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                } else if (second instanceof Long) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                } else if (second instanceof Float) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                } else if (second instanceof Double) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                } else if (second instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                } else if (second instanceof CharSequence) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                } else if (second instanceof Parcelable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else if (second instanceof Object[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof ArrayList) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof Serializable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof boolean[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                } else if (second instanceof byte[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                } else if (second instanceof short[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                } else if (second instanceof char[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                } else if (second instanceof int[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                } else if (second instanceof long[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                } else if (second instanceof float[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                } else if (second instanceof double[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                } else if (second instanceof Bundle) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                } else if (second instanceof Intent) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else {
                    Unit unit = Unit.a;
                }
            }
        }
        this$0.startActivity(intent);
    }

    private final void observer() {
        getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshCalc$lambda$1(MuslimCalculateTypeActivity this$0, MuslimRemindRsp muslimRemindRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(String.valueOf(muslimRemindRsp.getDataType()));
        if (muslimRemindRsp.getDataType() == 3) {
            this$0.algorithmIndex = muslimRemindRsp.getAlgorithmIndex();
            this$0.asrAlgorithmIndex = muslimRemindRsp.getAsrAlgorithmIndex();
            this$0.refreshUI(muslimRemindRsp.getAlgorithmIndex(), muslimRemindRsp.getAsrAlgorithmIndex());
        }
    }

    private final void refreshUI(int algorithmIndex, int asrAlgorithmIndex) {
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
        ActivityMuslimCalculateTypeBinding activityMuslimCalculateTypeBinding = this.binding;
        ActivityMuslimCalculateTypeBinding activityMuslimCalculateTypeBinding2 = null;
        if (activityMuslimCalculateTypeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimCalculateTypeBinding = null;
        }
        activityMuslimCalculateTypeBinding.f.setText((CharSequence) CollectionsKt.getOrNull(listListOf, algorithmIndex));
        String string7 = getString(R.string.qc_muslim_37);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String string8 = getString(R.string.qc_muslim_38);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{string7, string8});
        ActivityMuslimCalculateTypeBinding activityMuslimCalculateTypeBinding3 = this.binding;
        if (activityMuslimCalculateTypeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMuslimCalculateTypeBinding2 = activityMuslimCalculateTypeBinding3;
        }
        activityMuslimCalculateTypeBinding2.g.setText((CharSequence) CollectionsKt.getOrNull(listListOf2, asrAlgorithmIndex));
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMuslimCalculateTypeBinding activityMuslimCalculateTypeBindingInflate = ActivityMuslimCalculateTypeBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMuslimCalculateTypeBindingInflate, "inflate(...)");
        this.binding = activityMuslimCalculateTypeBindingInflate;
        if (activityMuslimCalculateTypeBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimCalculateTypeBindingInflate = null;
        }
        ConstraintLayout root = activityMuslimCalculateTypeBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        initView();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void refreshCalc(@NotNull RefreshCalcTypeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CommandHandle.getInstance().executeReqCmd(new MuslimRemindReq(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.w
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimCalculateTypeActivity.refreshCalc$lambda$1(this.a, (MuslimRemindRsp) baseRspCmd);
            }
        });
    }
}
