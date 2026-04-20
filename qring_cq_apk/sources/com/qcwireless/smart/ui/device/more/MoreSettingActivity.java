package com.qcwireless.smart.ui.device.more;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.req.RestoreKeyReq;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityMoreSettingBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.bean.device.OneKeySupport;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.watch.DeviceCmdInit;
import com.qcwireless.smart.ui.device.more.MoreSettingActivity;
import com.qcwireless.smart.ui.device.more.MoreSettingViewModel;
import com.qcwireless.smart.ui.device.more.ecard.ECardListActivity;
import com.squareup.moshi.JsonAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010!\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001c¨\u0006\""}, d2 = {"Lcom/qcwireless/smart/ui/device/more/MoreSettingActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "showRestartDialog", "showFactoryDialog", "Lcom/qcwireless/smart/databinding/ActivityMoreSettingBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMoreSettingBinding;", "binding", "Lcom/qcwireless/smart/ui/device/more/MoreSettingViewModel;", "b", "Lkotlin/Lazy;", "getMoreSettingVm", "()Lcom/qcwireless/smart/ui/device/more/MoreSettingViewModel;", "moreSettingVm", "", "c", "I", "screen", "d", "totalNeedle", "e", "currNeedle", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreSettingActivity.kt\ncom/qcwireless/smart/ui/device/more/MoreSettingActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,190:1\n54#2,3:191\n99#3:194\n33#4:195\n85#4:196\n*S KotlinDebug\n*F\n+ 1 MoreSettingActivity.kt\ncom/qcwireless/smart/ui/device/more/MoreSettingActivity\n*L\n45#1:191,3\n61#1:194\n61#1:195\n61#1:196\n*E\n"})
public final class MoreSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMoreSettingBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy moreSettingVm;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int screen;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int totalNeedle;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int currNeedle;

    public MoreSettingActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.moreSettingVm = LazyKt.lazy(new Function0<MoreSettingViewModel>() { // from class: com.qcwireless.smart.ui.device.more.MoreSettingActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.more.MoreSettingViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MoreSettingViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MoreSettingViewModel.class), qualifier, b);
            }
        });
        this.screen = 5;
        this.totalNeedle = 1;
    }

    private final MoreSettingViewModel getMoreSettingVm() {
        return (MoreSettingViewModel) this.moreSettingVm.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showFactoryDialog$lambda$4(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showFactoryDialog$lambda$5(MoreSettingActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setMuslimDefaultTarget(3000);
        companion.getInstance().setMuslimCustomTarget(3000);
        companion.getInstance().setMuslimUserTarget(true);
        companion.getInstance().save();
        CommandHandle.getInstance().executeReqCmdNoCallback(new RestoreKeyReq((byte) -1));
        DeviceCmdInit.Companion companion2 = DeviceCmdInit.INSTANCE;
        DeviceSetting deviceSetting = companion2.getGetInstance().getDeviceSetting();
        deviceSetting.setOpen(2);
        deviceSetting.setDisturbSwitch(false);
        deviceSetting.getAlarmList().clear();
        deviceSetting.setMetricUnit(0);
        deviceSetting.setCallSwitch(true);
        companion2.getGetInstance().saveDeviceSetting(deviceSetting);
        XLog.i("-----factory");
        this$0.getMoreSettingVm().cleanData();
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showRestartDialog$lambda$2(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showRestartDialog$lambda$3(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        CommandHandle.getInstance().executeReqCmdNoCallback(new SimpleKeyReq((byte) 8));
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMoreSettingBinding activityMoreSettingBindingInflate = ActivityMoreSettingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMoreSettingBindingInflate, "inflate(...)");
        this.binding = activityMoreSettingBindingInflate;
        if (activityMoreSettingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMoreSettingBindingInflate = null;
        }
        LinearLayout root = activityMoreSettingBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (!(messageEvent instanceof BluetoothEvent) || ((BluetoothEvent) messageEvent).getConnect()) {
            return;
        }
        String string = getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        finish();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityMoreSettingBinding activityMoreSettingBinding = null;
        try {
            String oneKeySupport = UserConfig.INSTANCE.getInstance().getOneKeySupport();
            if (oneKeySupport.length() > 0) {
                JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<OneKeySupport>() { // from class: com.qcwireless.smart.ui.device.more.MoreSettingActivity$setupViews$$inlined$fromJson$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                OneKeySupport oneKeySupport2 = (OneKeySupport) jsonAdapterAdapter.fromJson(oneKeySupport);
                if (oneKeySupport2 != null && oneKeySupport2.getSupportECard()) {
                    ActivityMoreSettingBinding activityMoreSettingBinding2 = this.binding;
                    if (activityMoreSettingBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMoreSettingBinding2 = null;
                    }
                    ViewKt.gone(activityMoreSettingBinding2.c);
                    ActivityMoreSettingBinding activityMoreSettingBinding3 = this.binding;
                    if (activityMoreSettingBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMoreSettingBinding3 = null;
                    }
                    ViewKt.gone(activityMoreSettingBinding3.f);
                    ActivityMoreSettingBinding activityMoreSettingBinding4 = this.binding;
                    if (activityMoreSettingBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMoreSettingBinding4 = null;
                    }
                    ViewKt.gone(activityMoreSettingBinding4.b);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        ActivityMoreSettingBinding activityMoreSettingBinding5 = this.binding;
        if (activityMoreSettingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMoreSettingBinding = activityMoreSettingBinding5;
        }
        activityMoreSettingBinding.i.h.setText(getString(R.string.qc_text_20));
        activityMoreSettingBinding.f.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.more.MoreSettingActivity$setupViews$1$1
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
            }
        });
        activityMoreSettingBinding.e.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.more.MoreSettingActivity$setupViews$1$2
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showRestartDialog();
            }
        });
        activityMoreSettingBinding.d.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.more.MoreSettingActivity$setupViews$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showFactoryDialog();
            }
        });
        activityMoreSettingBinding.c.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.more.MoreSettingActivity$setupViews$1$4
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                MoreSettingActivity moreSettingActivity = this.a;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(moreSettingActivity, (Class<?>) ECardListActivity.class);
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
                moreSettingActivity.startActivity(intent);
            }
        });
        LiveData<MoreSettingViewModel.MoreUI> uiState = getMoreSettingVm().getUiState();
        final Function1<MoreSettingViewModel.MoreUI, Unit> function1 = new Function1<MoreSettingViewModel.MoreUI, Unit>() { // from class: com.qcwireless.smart.ui.device.more.MoreSettingActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MoreSettingViewModel.MoreUI moreUI) {
                invoke2(moreUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MoreSettingViewModel.MoreUI moreUI) {
                ActivityMoreSettingBinding activityMoreSettingBinding6 = MoreSettingActivity.this.binding;
                if (activityMoreSettingBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMoreSettingBinding6 = null;
                }
                MoreSettingActivity moreSettingActivity = MoreSettingActivity.this;
                activityMoreSettingBinding6.f.setRightText(moreUI.getScreenSeconds() + "s");
                moreSettingActivity.screen = moreUI.getScreenSeconds();
                moreSettingActivity.totalNeedle = moreUI.getTotalNeedle();
                moreSettingActivity.currNeedle = moreUI.getCurrNeedle();
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r5.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MoreSettingActivity.setupViews$lambda$1(function1, obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    public final void showFactoryDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_factory);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r5.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreSettingActivity.showFactoryDialog$lambda$4(objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r5.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreSettingActivity.showFactoryDialog$lambda$5(this.a, objectRef, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    public final void showRestartDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_restart);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r5.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreSettingActivity.showRestartDialog$lambda$2(objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r5.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreSettingActivity.showRestartDialog$lambda$3(objectRef, view);
            }
        });
    }
}
