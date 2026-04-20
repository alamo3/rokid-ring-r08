package com.qcwireless.smart.ui.device.ebook;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.file.EbookHandle;
import com.oudmon.ble.base.communication.file.IEbookCallback;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.EasyAdapter;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.FinishEbookAddFirstEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityEbookManagerBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.ebook.EbookManagerActivity;
import com.qcwireless.smart.ui.device.ebook.adapter.EbookManagerListAdapter;
import com.qcwireless.smart.ui.device.ebook.bean.Ebook;
import com.qcwireless.smart.ui.device.ebook.vm.EbookManagerViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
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
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u00060)R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/qcwireless/smart/ui/device/ebook/EbookManagerActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityEbookManagerBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityEbookManagerBinding;", "binding", "Lcom/qcwireless/smart/ui/device/ebook/adapter/EbookManagerListAdapter;", "b", "Lcom/qcwireless/smart/ui/device/ebook/adapter/EbookManagerListAdapter;", "adapter", "Lcom/qcwireless/smart/ui/device/ebook/vm/EbookManagerViewModel;", "c", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/device/ebook/vm/EbookManagerViewModel;", "viewModel", "", "d", "Z", "editFlag", "", "e", "I", "currPosition", "", "f", "Ljava/lang/String;", "deleteName", "Lcom/qcwireless/smart/ui/device/ebook/EbookManagerActivity$TimeoutRunnable;", "g", "Lcom/qcwireless/smart/ui/device/ebook/EbookManagerActivity$TimeoutRunnable;", "timeoutRunnable", "Landroid/os/Handler;", "h", "Landroid/os/Handler;", "handler", "TimeoutRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEbookManagerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EbookManagerActivity.kt\ncom/qcwireless/smart/ui/device/ebook/EbookManagerActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,250:1\n54#2,3:251\n*S KotlinDebug\n*F\n+ 1 EbookManagerActivity.kt\ncom/qcwireless/smart/ui/device/ebook/EbookManagerActivity\n*L\n32#1:251,3\n*E\n"})
public final class EbookManagerActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityEbookManagerBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public EbookManagerListAdapter adapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean editFlag;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int currPosition;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String deleteName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final TimeoutRunnable timeoutRunnable;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Handler handler;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/device/ebook/EbookManagerActivity$TimeoutRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/device/ebook/EbookManagerActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class TimeoutRunnable implements Runnable {
        public TimeoutRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EbookManagerActivity.this.dismissLoadingDialog();
            final EbookManagerActivity ebookManagerActivity = EbookManagerActivity.this;
            ThreadExtKt.ktxRunOnUi(this, new Function1<TimeoutRunnable, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity$TimeoutRunnable$run$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EbookManagerActivity.TimeoutRunnable timeoutRunnable) {
                    invoke2(timeoutRunnable);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull EbookManagerActivity.TimeoutRunnable ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    String string = ebookManagerActivity.getString(R.string.qc_text_561);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
            });
        }
    }

    public EbookManagerActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<EbookManagerViewModel>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.ebook.vm.EbookManagerViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final EbookManagerViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(EbookManagerViewModel.class), qualifier, b);
            }
        });
        this.currPosition = -1;
        this.deleteName = "";
        this.timeoutRunnable = new TimeoutRunnable();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EbookManagerViewModel getViewModel() {
        return (EbookManagerViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(EbookManagerActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        boolean z = this$0.editFlag;
        this$0.editFlag = !z;
        EbookManagerListAdapter ebookManagerListAdapter = null;
        if (z) {
            ActivityEbookManagerBinding activityEbookManagerBinding = this$0.binding;
            if (activityEbookManagerBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEbookManagerBinding = null;
            }
            ViewKt.gone(activityEbookManagerBinding.f);
            ActivityEbookManagerBinding activityEbookManagerBinding2 = this$0.binding;
            if (activityEbookManagerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEbookManagerBinding2 = null;
            }
            ViewKt.visible(activityEbookManagerBinding2.e);
            ActivityEbookManagerBinding activityEbookManagerBinding3 = this$0.binding;
            if (activityEbookManagerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEbookManagerBinding3 = null;
            }
            activityEbookManagerBinding3.j.g.setText(this$0.getString(R.string.qc_text_542));
            Iterator<Ebook> it = this$0.getViewModel().getDeviceEbookList().iterator();
            while (it.hasNext()) {
                it.next().setEditEbook(false);
            }
        } else {
            ActivityEbookManagerBinding activityEbookManagerBinding4 = this$0.binding;
            if (activityEbookManagerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEbookManagerBinding4 = null;
            }
            ViewKt.visible(activityEbookManagerBinding4.f);
            ActivityEbookManagerBinding activityEbookManagerBinding5 = this$0.binding;
            if (activityEbookManagerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEbookManagerBinding5 = null;
            }
            ViewKt.invisible(activityEbookManagerBinding5.e);
            ActivityEbookManagerBinding activityEbookManagerBinding6 = this$0.binding;
            if (activityEbookManagerBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEbookManagerBinding6 = null;
            }
            activityEbookManagerBinding6.j.g.setText(this$0.getString(R.string.qc_text_543));
            for (Ebook ebook : this$0.getViewModel().getDeviceEbookList()) {
                ebook.setSelect(false);
                ebook.setEditEbook(true);
            }
        }
        EbookManagerListAdapter ebookManagerListAdapter2 = this$0.adapter;
        if (ebookManagerListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            ebookManagerListAdapter = ebookManagerListAdapter2;
        }
        ebookManagerListAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(EbookManagerActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.currPosition >= 0) {
            EbookHandle.getInstance().deleteEbook(this$0.currPosition, this$0.deleteName);
        }
        ActivityEbookManagerBinding activityEbookManagerBinding = this$0.binding;
        if (activityEbookManagerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookManagerBinding = null;
        }
        activityEbookManagerBinding.j.g.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(EbookManagerActivity this$0, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Ebook ebook = this$0.getViewModel().getDeviceEbookList().get(i);
        int i2 = 0;
        for (Ebook ebook2 : this$0.getViewModel().getDeviceEbookList()) {
            int i3 = i2 + 1;
            if (i2 == i) {
                ebook2.setSelect(!ebook2.getSelect());
            } else {
                ebook2.setSelect(false);
            }
            i2 = i3;
        }
        this$0.deleteName = ebook.getName();
        this$0.currPosition = i;
        EbookManagerListAdapter ebookManagerListAdapter = this$0.adapter;
        if (ebookManagerListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            ebookManagerListAdapter = null;
        }
        ebookManagerListAdapter.notifyDataSetChanged();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEbookManagerBinding activityEbookManagerBindingInflate = ActivityEbookManagerBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityEbookManagerBindingInflate, "inflate(...)");
        this.binding = activityEbookManagerBindingInflate;
        if (activityEbookManagerBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookManagerBindingInflate = null;
        }
        ConstraintLayout root = activityEbookManagerBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        QCApplication.INSTANCE.getGetInstance().setUpdating(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v20, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, java.lang.String] */
    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        ActivityEbookManagerBinding activityEbookManagerBinding = null;
        if (!(messageEvent instanceof FinishEbookAddFirstEvent)) {
            if (!(messageEvent instanceof BluetoothEvent) || ((BluetoothEvent) messageEvent).getConnect()) {
                return;
            }
            QCApplication.INSTANCE.getGetInstance().setUpdating(0);
            String string = getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            finish();
            return;
        }
        FinishEbookAddFirstEvent finishEbookAddFirstEvent = (FinishEbookAddFirstEvent) messageEvent;
        final String path = finishEbookAddFirstEvent.getPath();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = finishEbookAddFirstEvent.getName();
        Iterator<Ebook> it = getViewModel().getDeviceEbookList().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(objectRef.element, it.next().getName())) {
                String string2 = getString(R.string.qc_text_557);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                GlobalKt.showToast$default(string2, 0, 1, null);
                return;
            }
        }
        ActivityEbookManagerBinding activityEbookManagerBinding2 = this.binding;
        if (activityEbookManagerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEbookManagerBinding = activityEbookManagerBinding2;
        }
        ViewKt.gone(activityEbookManagerBinding.h);
        if (((String) objectRef.element).length() >= 40) {
            ?? Substring = ((String) objectRef.element).substring(0, 40);
            Intrinsics.checkNotNullExpressionValue(Substring, "substring(...)");
            objectRef.element = Substring;
        }
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<EbookManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity.onMessageEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EbookManagerActivity ebookManagerActivity) throws Throwable {
                invoke2(ebookManagerActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull EbookManagerActivity ktxRunOnBgSingle) throws Throwable {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                EbookHandle.getInstance().setCurrFileType(4);
                boolean zExecuteFilePrepare = EbookHandle.getInstance().executeFilePrepare(path);
                XLog.i(path + "-----" + ((Object) objectRef.element) + zExecuteFilePrepare);
                if (zExecuteFilePrepare) {
                    EbookHandle.getInstance().cmdFileInit(objectRef.element);
                } else {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<EbookManagerActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity.onMessageEvent.1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EbookManagerActivity ebookManagerActivity) {
                            invoke2(ebookManagerActivity);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull EbookManagerActivity ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            String string3 = ktxRunOnUi.getString(R.string.qc_text_558);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            GlobalKt.showToast$default(string3, 0, 1, null);
                        }
                    });
                }
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityEbookManagerBinding activityEbookManagerBinding = this.binding;
        EbookManagerListAdapter ebookManagerListAdapter = null;
        if (activityEbookManagerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookManagerBinding = null;
        }
        TextView textView = activityEbookManagerBinding.c;
        ActivityEbookManagerBinding activityEbookManagerBinding2 = this.binding;
        if (activityEbookManagerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookManagerBinding2 = null;
        }
        GlobalKt.setOnClickListener(new View[]{textView, activityEbookManagerBinding2.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity.setupViews.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                boolean zAreEqual;
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                ActivityEbookManagerBinding activityEbookManagerBinding3 = EbookManagerActivity.this.binding;
                ActivityEbookManagerBinding activityEbookManagerBinding4 = null;
                if (activityEbookManagerBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityEbookManagerBinding3 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityEbookManagerBinding3.c)) {
                    zAreEqual = true;
                } else {
                    ActivityEbookManagerBinding activityEbookManagerBinding5 = EbookManagerActivity.this.binding;
                    if (activityEbookManagerBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityEbookManagerBinding4 = activityEbookManagerBinding5;
                    }
                    zAreEqual = Intrinsics.areEqual(setOnClickListener, activityEbookManagerBinding4.b);
                }
                if (zAreEqual) {
                    EbookManagerActivity ebookManagerActivity = EbookManagerActivity.this;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(ebookManagerActivity, (Class<?>) EbookSelectActivity.class);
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
                    ebookManagerActivity.startActivity(intent);
                }
            }
        });
        EbookManagerListAdapter ebookManagerListAdapter2 = new EbookManagerListAdapter(this, getViewModel().getDeviceEbookList());
        this.adapter = ebookManagerListAdapter2;
        ebookManagerListAdapter2.setSelectMode(EasyAdapter.SelectMode.SINGLE_SELECT);
        ActivityEbookManagerBinding activityEbookManagerBinding3 = this.binding;
        if (activityEbookManagerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookManagerBinding3 = null;
        }
        activityEbookManagerBinding3.i.setLayoutManager(new GridLayoutManager(this, 3));
        ActivityEbookManagerBinding activityEbookManagerBinding4 = this.binding;
        if (activityEbookManagerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookManagerBinding4 = null;
        }
        RecyclerView recyclerView = activityEbookManagerBinding4.i;
        EbookManagerListAdapter ebookManagerListAdapter3 = this.adapter;
        if (ebookManagerListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            ebookManagerListAdapter3 = null;
        }
        recyclerView.setAdapter(ebookManagerListAdapter3);
        ActivityEbookManagerBinding activityEbookManagerBinding5 = this.binding;
        if (activityEbookManagerBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookManagerBinding5 = null;
        }
        activityEbookManagerBinding5.j.h.setText(getString(R.string.qc_text_554));
        ActivityEbookManagerBinding activityEbookManagerBinding6 = this.binding;
        if (activityEbookManagerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookManagerBinding6 = null;
        }
        ViewKt.visible(activityEbookManagerBinding6.j.g);
        ActivityEbookManagerBinding activityEbookManagerBinding7 = this.binding;
        if (activityEbookManagerBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookManagerBinding7 = null;
        }
        activityEbookManagerBinding7.j.g.setText(getString(R.string.qc_text_542));
        EbookHandle.getInstance().initRegister();
        EbookHandle.getInstance().clearCallback();
        EbookHandle.getInstance().registerCallback(new IEbookCallback() { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity.setupViews.2
            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onActionResult(int errCode) {
                if (errCode == 7) {
                    final EbookManagerActivity ebookManagerActivity = EbookManagerActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass2, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity$setupViews$2$onActionResult$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EbookManagerActivity.AnonymousClass2 anonymousClass2) {
                            invoke2(anonymousClass2);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull EbookManagerActivity.AnonymousClass2 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            String string = ebookManagerActivity.getString(R.string.qc_text_559);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                        }
                    });
                }
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onComplete() {
                XLog.i("onComplete");
                final EbookManagerActivity ebookManagerActivity = EbookManagerActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass2, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity$setupViews$2$onComplete$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EbookManagerActivity.AnonymousClass2 anonymousClass2) {
                        invoke2(anonymousClass2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull EbookManagerActivity.AnonymousClass2 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ebookManagerActivity.dismissLoadingDialog();
                        ActivityEbookManagerBinding activityEbookManagerBinding8 = ebookManagerActivity.binding;
                        ActivityEbookManagerBinding activityEbookManagerBinding9 = null;
                        if (activityEbookManagerBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityEbookManagerBinding8 = null;
                        }
                        ViewKt.gone(activityEbookManagerBinding8.g);
                        ActivityEbookManagerBinding activityEbookManagerBinding10 = ebookManagerActivity.binding;
                        if (activityEbookManagerBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityEbookManagerBinding9 = activityEbookManagerBinding10;
                        }
                        ViewKt.visible(activityEbookManagerBinding9.o);
                        QCApplication.INSTANCE.getGetInstance().setUpdating(0);
                        ebookManagerActivity.handler.removeCallbacks(ebookManagerActivity.timeoutRunnable);
                        EbookHandle.getInstance().start(0);
                    }
                });
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onDeleteSuccess(int code) {
                if (code == 0) {
                    EbookHandle.getInstance().start(0);
                } else {
                    final EbookManagerActivity ebookManagerActivity = EbookManagerActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass2, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity$setupViews$2$onDeleteSuccess$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EbookManagerActivity.AnonymousClass2 anonymousClass2) {
                            invoke2(anonymousClass2);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull EbookManagerActivity.AnonymousClass2 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            String string = ebookManagerActivity.getString(R.string.qc_text_556);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                        }
                    });
                }
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onFileNames(@Nullable final ArrayList<String> fileNames) {
                if (fileNames != null) {
                    final EbookManagerActivity ebookManagerActivity = EbookManagerActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass2, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity$setupViews$2$onFileNames$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EbookManagerActivity.AnonymousClass2 anonymousClass2) {
                            invoke2(anonymousClass2);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull EbookManagerActivity.AnonymousClass2 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ebookManagerActivity.getViewModel().getDeviceEbookList().clear();
                            ArrayList<String> arrayList = fileNames;
                            EbookManagerActivity ebookManagerActivity2 = ebookManagerActivity;
                            for (String str : arrayList) {
                                Ebook ebook = new Ebook();
                                ebook.setEditEbook(false);
                                ebook.setName(str);
                                ebookManagerActivity2.getViewModel().getDeviceEbookList().add(ebook);
                            }
                            EbookManagerListAdapter ebookManagerListAdapter4 = null;
                            if (ebookManagerActivity.getViewModel().getDeviceEbookList().size() == 0) {
                                ActivityEbookManagerBinding activityEbookManagerBinding8 = ebookManagerActivity.binding;
                                if (activityEbookManagerBinding8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityEbookManagerBinding8 = null;
                                }
                                ViewKt.visible(activityEbookManagerBinding8.h);
                            } else {
                                ActivityEbookManagerBinding activityEbookManagerBinding9 = ebookManagerActivity.binding;
                                if (activityEbookManagerBinding9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    activityEbookManagerBinding9 = null;
                                }
                                ViewKt.gone(activityEbookManagerBinding9.h);
                            }
                            EbookManagerListAdapter ebookManagerListAdapter5 = ebookManagerActivity.adapter;
                            if (ebookManagerListAdapter5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            } else {
                                ebookManagerListAdapter4 = ebookManagerListAdapter5;
                            }
                            ebookManagerListAdapter4.notifyDataSetChanged();
                        }
                    });
                }
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onProgress(final float percent) {
                XLog.i(Float.valueOf(percent));
                final EbookManagerActivity ebookManagerActivity = EbookManagerActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass2, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookManagerActivity$setupViews$2$onProgress$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EbookManagerActivity.AnonymousClass2 anonymousClass2) {
                        invoke2(anonymousClass2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull EbookManagerActivity.AnonymousClass2 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        if (percent >= 0.0f) {
                            if (!ebookManagerActivity.isDialogShowing()) {
                                ebookManagerActivity.showLoadingDialogTimeoutNotCancel(80000);
                            }
                            ebookManagerActivity.handler.removeCallbacks(ebookManagerActivity.timeoutRunnable);
                            ebookManagerActivity.handler.postDelayed(ebookManagerActivity.timeoutRunnable, 10000L);
                            ActivityEbookManagerBinding activityEbookManagerBinding8 = ebookManagerActivity.binding;
                            ActivityEbookManagerBinding activityEbookManagerBinding9 = null;
                            if (activityEbookManagerBinding8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityEbookManagerBinding8 = null;
                            }
                            ViewKt.visible(activityEbookManagerBinding8.g);
                            ActivityEbookManagerBinding activityEbookManagerBinding10 = ebookManagerActivity.binding;
                            if (activityEbookManagerBinding10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityEbookManagerBinding10 = null;
                            }
                            ViewKt.invisible(activityEbookManagerBinding10.o);
                            ActivityEbookManagerBinding activityEbookManagerBinding11 = ebookManagerActivity.binding;
                            if (activityEbookManagerBinding11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityEbookManagerBinding9 = activityEbookManagerBinding11;
                            }
                            activityEbookManagerBinding9.n.setText(percent + "%");
                            QCApplication.INSTANCE.getGetInstance().setUpdating(4);
                        }
                    }
                });
            }
        });
        EbookHandle.getInstance().start(0);
        ActivityEbookManagerBinding activityEbookManagerBinding8 = this.binding;
        if (activityEbookManagerBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookManagerBinding8 = null;
        }
        activityEbookManagerBinding8.j.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.p5.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EbookManagerActivity.setupViews$lambda$0(this.a, view);
            }
        });
        ActivityEbookManagerBinding activityEbookManagerBinding9 = this.binding;
        if (activityEbookManagerBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookManagerBinding9 = null;
        }
        activityEbookManagerBinding9.k.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.p5.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EbookManagerActivity.setupViews$lambda$1(this.a, view);
            }
        });
        EbookManagerListAdapter ebookManagerListAdapter4 = this.adapter;
        if (ebookManagerListAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            ebookManagerListAdapter = ebookManagerListAdapter4;
        }
        ebookManagerListAdapter.setOnItemSingleSelectListener(new EasyAdapter.OnItemSingleSelectListener() { // from class: com.realsil.sdk.bbpro.p5.c
            @Override // com.qcwireless.smart.base.dialog.adapter.EasyAdapter.OnItemSingleSelectListener
            public final void onSelected(int i, boolean z) {
                EbookManagerActivity.setupViews$lambda$2(this.a, i, z);
            }
        });
    }
}
