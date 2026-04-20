package com.qcwireless.smart.ui.device.push.msg;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.PermissionChecker;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.oudmon.ble.base.util.ThreadUtils;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.MessagePermissionEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityMessagePushBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;
import com.qcwireless.smart.ui.device.push.adapter.PushSoftwareAdapter;
import com.qcwireless.smart.ui.device.push.msg.MessagePushActivity;
import com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel;
import com.qcwireless.smart.ui.me.push.bean.SoftwarePush;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J9\u0010\u0014\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/device/push/msg/MessagePushActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Landroid/widget/TextView;", "textView", "", "content", "target", "", "color", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setRichText", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)V", "Lcom/qcwireless/smart/databinding/ActivityMessagePushBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMessagePushBinding;", "binding", "Lcom/qcwireless/smart/ui/device/push/adapter/PushSoftwareAdapter;", "b", "Lcom/qcwireless/smart/ui/device/push/adapter/PushSoftwareAdapter;", "adapter", "Lcom/qcwireless/smart/ui/device/push/msg/MessagePushViewModel;", "c", "Lkotlin/Lazy;", "getPushViewModel", "()Lcom/qcwireless/smart/ui/device/push/msg/MessagePushViewModel;", "pushViewModel", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "d", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMessagePushActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessagePushActivity.kt\ncom/qcwireless/smart/ui/device/push/msg/MessagePushActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,300:1\n54#2,3:301\n*S KotlinDebug\n*F\n+ 1 MessagePushActivity.kt\ncom/qcwireless/smart/ui/device/push/msg/MessagePushActivity\n*L\n53#1:301,3\n*E\n"})
public final class MessagePushActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMessagePushBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PushSoftwareAdapter adapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy pushViewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    public MessagePushActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.pushViewModel = LazyKt.lazy(new Function0<MessagePushViewModel>() { // from class: com.qcwireless.smart.ui.device.push.msg.MessagePushActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MessagePushViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MessagePushViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MessagePushViewModel getPushViewModel() {
        return (MessagePushViewModel) this.pushViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$0(CompoundButton compoundButton, boolean z) {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setOtherSoftwarePush(z);
        companion.getInstance().save();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$1(ActivityMessagePushBinding this_run, MessagePushActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            ViewKt.visible(this_run.c);
        } else {
            ViewKt.gone(this_run.c);
        }
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setMessagePushEnable(z);
        companion.getInstance().save();
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setMessagePushSwitch(z);
        MessagePushViewModel pushViewModel = this$0.getPushViewModel();
        String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting3;
        }
        pushViewModel.saveDeviceSetting(new DeviceSettingEntity(deviceAddressNoClear, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(deviceSetting2)));
        EventBus.getDefault().post(new MessagePermissionEvent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(MessagePushActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        SoftwarePush softwarePush = this$0.getPushViewModel().getSoftList().get(i);
        softwarePush.setSwitch(!softwarePush.getSwitch());
        this$0.getPushViewModel().saveBean(softwarePush);
        PushSoftwareAdapter pushSoftwareAdapter = this$0.adapter;
        if (pushSoftwareAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            pushSoftwareAdapter = null;
        }
        pushSoftwareAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(MessagePushActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivityForResult(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"), 100);
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMessagePushBinding activityMessagePushBindingInflate = ActivityMessagePushBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMessagePushBindingInflate, "inflate(...)");
        this.binding = activityMessagePushBindingInflate;
        if (activityMessagePushBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMessagePushBindingInflate = null;
        }
        ConstraintLayout root = activityMessagePushBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ThreadUtils.postDelay(new ThreadUtils.TimeTask() { // from class: com.qcwireless.smart.ui.device.push.msg.MessagePushActivity.onResume.1
            @Override // com.oudmon.ble.base.util.ThreadUtils.TimeTask
            public void task() {
                ArrayList arrayList = new ArrayList();
                arrayList.add("android.permission.READ_SMS");
                arrayList.add("android.permission.RECEIVE_SMS");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    PermissionChecker.checkSelfPermission(MessagePushActivity.this, (String) it.next());
                }
            }
        }, 100L);
    }

    public final void setRichText(@NotNull TextView textView, @Nullable String content, @Nullable String target, final int color, @NotNull final View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
        Matcher matcher = Pattern.compile(target).matcher(content);
        while (matcher.find()) {
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.qcwireless.smart.ui.device.push.msg.MessagePushActivity.setRichText.1
                @Override // android.text.style.ClickableSpan
                public void onClick(@NonNull @NotNull View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    listener.onClick(view);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NonNull @NotNull TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(true);
                    ds.setColor(color);
                }
            }, matcher.start(), matcher.end(), 33);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        PushSoftwareAdapter pushSoftwareAdapter;
        super.setupViews();
        this.adapter = new PushSoftwareAdapter(this, getPushViewModel().getSoftList());
        final ActivityMessagePushBinding activityMessagePushBinding = this.binding;
        ActivityMessagePushBinding activityMessagePushBinding2 = null;
        if (activityMessagePushBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMessagePushBinding = null;
        }
        ActivityMessagePushBinding activityMessagePushBinding3 = this.binding;
        if (activityMessagePushBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMessagePushBinding3 = null;
        }
        activityMessagePushBinding3.f.h.setText(getString(R.string.qc_text_48));
        activityMessagePushBinding.d.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityMessagePushBinding.d;
        PushSoftwareAdapter pushSoftwareAdapter2 = this.adapter;
        if (pushSoftwareAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            pushSoftwareAdapter2 = null;
        }
        recyclerView.setAdapter(pushSoftwareAdapter2);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.recycleview_item_msg_push_footer, (ViewGroup) null);
        QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) viewInflate.findViewById(R.id.qc_other_switch);
        qSettingItemWithClickSystem.setChecked(UserConfig.INSTANCE.getInstance().getOtherSoftwarePush());
        qSettingItemWithClickSystem.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.v5.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MessagePushActivity.setupViews$lambda$3$lambda$0(compoundButton, z);
            }
        });
        PushSoftwareAdapter pushSoftwareAdapter3 = this.adapter;
        if (pushSoftwareAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            pushSoftwareAdapter = null;
        } else {
            pushSoftwareAdapter = pushSoftwareAdapter3;
        }
        Intrinsics.checkNotNull(viewInflate);
        BaseQuickAdapter.addFooterView$default(pushSoftwareAdapter, viewInflate, 0, 0, 6, null);
        activityMessagePushBinding.e.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.v5.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MessagePushActivity.setupViews$lambda$3$lambda$1(activityMessagePushBinding, this, compoundButton, z);
            }
        });
        LiveData<DeviceSetting> deviceSetting = getPushViewModel().getDeviceSetting();
        final Function1<DeviceSetting, Unit> function1 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.device.push.msg.MessagePushActivity$setupViews$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSetting deviceSetting2) {
                invoke2(deviceSetting2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceSetting deviceSetting2) {
                if (deviceSetting2 != null) {
                    this.this$0.deviceSetting = deviceSetting2;
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    XLog.i(Boolean.valueOf(companion.getInstance().getMessagePushEnable()));
                    ActivityMessagePushBinding activityMessagePushBinding4 = this.this$0.binding;
                    ActivityMessagePushBinding activityMessagePushBinding5 = null;
                    if (activityMessagePushBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityMessagePushBinding4 = null;
                    }
                    activityMessagePushBinding4.e.setChecked(companion.getInstance().getMessagePushEnable());
                    if (companion.getInstance().getMessagePushEnable()) {
                        ActivityMessagePushBinding activityMessagePushBinding6 = this.this$0.binding;
                        if (activityMessagePushBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityMessagePushBinding5 = activityMessagePushBinding6;
                        }
                        ViewKt.visible(activityMessagePushBinding5.c);
                        return;
                    }
                    ActivityMessagePushBinding activityMessagePushBinding7 = this.this$0.binding;
                    if (activityMessagePushBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityMessagePushBinding5 = activityMessagePushBinding7;
                    }
                    ViewKt.gone(activityMessagePushBinding5.c);
                }
            }
        };
        deviceSetting.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.v5.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MessagePushActivity.setupViews$lambda$3$lambda$2(function1, obj);
            }
        });
        LiveData<MessagePushViewModel.MessagePushUI> uiState = getPushViewModel().getUiState();
        final Function1<MessagePushViewModel.MessagePushUI, Unit> function12 = new Function1<MessagePushViewModel.MessagePushUI, Unit>() { // from class: com.qcwireless.smart.ui.device.push.msg.MessagePushActivity.setupViews.2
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
                if (!messagePushUI.getInitFlag()) {
                    MessagePushActivity.this.getPushViewModel().queryOpenSoftWare(MessagePushActivity.this);
                    return;
                }
                if (messagePushUI.getData() != null) {
                    MessagePushActivity.this.getPushViewModel().getSoftList().clear();
                    List<SoftwarePush> softList = MessagePushActivity.this.getPushViewModel().getSoftList();
                    List<SoftwarePush> data = messagePushUI.getData();
                    Intrinsics.checkNotNull(data);
                    softList.addAll(data);
                    XLog.i("消息推送列表长度:" + MessagePushActivity.this.getPushViewModel().getSoftList().size());
                    PushSoftwareAdapter pushSoftwareAdapter4 = MessagePushActivity.this.adapter;
                    if (pushSoftwareAdapter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        pushSoftwareAdapter4 = null;
                    }
                    pushSoftwareAdapter4.notifyDataSetChanged();
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.v5.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MessagePushActivity.setupViews$lambda$4(function12, obj);
            }
        });
        PushSoftwareAdapter pushSoftwareAdapter4 = this.adapter;
        if (pushSoftwareAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            pushSoftwareAdapter4 = null;
        }
        pushSoftwareAdapter4.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.v5.e
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MessagePushActivity.setupViews$lambda$5(this.a, baseQuickAdapter, view, i);
            }
        });
        ActivityMessagePushBinding activityMessagePushBinding4 = this.binding;
        if (activityMessagePushBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMessagePushBinding2 = activityMessagePushBinding4;
        }
        TextView tvInfo1 = activityMessagePushBinding2.g;
        Intrinsics.checkNotNullExpressionValue(tvInfo1, "tvInfo1");
        setRichText(tvInfo1, getString(R.string.qc_text_336), getString(R.string.qc_text_337), SkinCompatResources.getColor(this, R.color.color_FF6A00), new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.v5.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MessagePushActivity.setupViews$lambda$6(this.a, view);
            }
        });
        getPushViewModel().initData();
        getPushViewModel().initDeviceSetting();
    }
}
