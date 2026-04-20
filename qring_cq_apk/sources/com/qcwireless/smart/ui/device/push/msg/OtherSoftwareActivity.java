package com.qcwireless.smart.ui.device.push.msg;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityOtherSoftwareBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.push.adapter.PushSoftwareAdapter;
import com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel;
import com.qcwireless.smart.ui.device.push.msg.OtherSoftwareActivity;
import com.qcwireless.smart.ui.me.push.bean.SoftwarePush;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/device/push/msg/OtherSoftwareActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityOtherSoftwareBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityOtherSoftwareBinding;", "binding", "Lcom/qcwireless/smart/ui/device/push/adapter/PushSoftwareAdapter;", "b", "Lcom/qcwireless/smart/ui/device/push/adapter/PushSoftwareAdapter;", "adapter", "Lcom/qcwireless/smart/ui/device/push/msg/OtherSoftwareViewModel;", "c", "Lkotlin/Lazy;", "getOtherViewModel", "()Lcom/qcwireless/smart/ui/device/push/msg/OtherSoftwareViewModel;", "otherViewModel", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOtherSoftwareActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OtherSoftwareActivity.kt\ncom/qcwireless/smart/ui/device/push/msg/OtherSoftwareActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,54:1\n54#2,3:55\n*S KotlinDebug\n*F\n+ 1 OtherSoftwareActivity.kt\ncom/qcwireless/smart/ui/device/push/msg/OtherSoftwareActivity\n*L\n19#1:55,3\n*E\n"})
public final class OtherSoftwareActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityOtherSoftwareBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PushSoftwareAdapter adapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy otherViewModel;

    public OtherSoftwareActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.otherViewModel = LazyKt.lazy(new Function0<OtherSoftwareViewModel>() { // from class: com.qcwireless.smart.ui.device.push.msg.OtherSoftwareActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.push.msg.OtherSoftwareViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final OtherSoftwareViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(OtherSoftwareViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OtherSoftwareViewModel getOtherViewModel() {
        return (OtherSoftwareViewModel) this.otherViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(OtherSoftwareActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        SoftwarePush softwarePush = this$0.getOtherViewModel().getSoftList().get(i);
        softwarePush.setSwitch(!softwarePush.getSwitch());
        this$0.getOtherViewModel().saveBean(softwarePush);
        PushSoftwareAdapter pushSoftwareAdapter = this$0.adapter;
        if (pushSoftwareAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            pushSoftwareAdapter = null;
        }
        pushSoftwareAdapter.notifyDataSetChanged();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityOtherSoftwareBinding activityOtherSoftwareBindingInflate = ActivityOtherSoftwareBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityOtherSoftwareBindingInflate, "inflate(...)");
        this.binding = activityOtherSoftwareBindingInflate;
        if (activityOtherSoftwareBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOtherSoftwareBindingInflate = null;
        }
        ConstraintLayout root = activityOtherSoftwareBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        showLoadingDialog();
        this.adapter = new PushSoftwareAdapter(this, getOtherViewModel().getSoftList());
        ActivityOtherSoftwareBinding activityOtherSoftwareBinding = this.binding;
        PushSoftwareAdapter pushSoftwareAdapter = null;
        if (activityOtherSoftwareBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOtherSoftwareBinding = null;
        }
        ActivityOtherSoftwareBinding activityOtherSoftwareBinding2 = this.binding;
        if (activityOtherSoftwareBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOtherSoftwareBinding2 = null;
        }
        activityOtherSoftwareBinding2.c.h.setText(getString(R.string.qc_text_243));
        activityOtherSoftwareBinding.b.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityOtherSoftwareBinding.b;
        PushSoftwareAdapter pushSoftwareAdapter2 = this.adapter;
        if (pushSoftwareAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            pushSoftwareAdapter2 = null;
        }
        recyclerView.setAdapter(pushSoftwareAdapter2);
        getOtherViewModel().queryOpenSoftWare(this);
        LiveData<MessagePushViewModel.MessagePushUI> uiState = getOtherViewModel().getUiState();
        final Function1<MessagePushViewModel.MessagePushUI, Unit> function1 = new Function1<MessagePushViewModel.MessagePushUI, Unit>() { // from class: com.qcwireless.smart.ui.device.push.msg.OtherSoftwareActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessagePushViewModel.MessagePushUI messagePushUI) {
                invoke2(messagePushUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MessagePushViewModel.MessagePushUI messagePushUI) {
                OtherSoftwareActivity.this.dismissLoadingDialog();
                List<SoftwarePush> data = messagePushUI.getData();
                if (data != null) {
                    OtherSoftwareActivity otherSoftwareActivity = OtherSoftwareActivity.this;
                    otherSoftwareActivity.getOtherViewModel().getSoftList().clear();
                    otherSoftwareActivity.getOtherViewModel().getSoftList().addAll(data);
                }
                PushSoftwareAdapter pushSoftwareAdapter3 = OtherSoftwareActivity.this.adapter;
                if (pushSoftwareAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    pushSoftwareAdapter3 = null;
                }
                pushSoftwareAdapter3.notifyDataSetChanged();
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.v5.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                OtherSoftwareActivity.setupViews$lambda$1(function1, obj);
            }
        });
        PushSoftwareAdapter pushSoftwareAdapter3 = this.adapter;
        if (pushSoftwareAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            pushSoftwareAdapter = pushSoftwareAdapter3;
        }
        pushSoftwareAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.v5.h
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                OtherSoftwareActivity.setupViews$lambda$2(this.a, baseQuickAdapter, view, i);
            }
        });
    }
}
