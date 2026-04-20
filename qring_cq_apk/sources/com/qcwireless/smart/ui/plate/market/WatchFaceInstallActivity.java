package com.qcwireless.smart.ui.plate.market;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.signature.ObjectKey;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.WatchFaceInstallSuccessEvent;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityWatchFaceInstallBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.WatchFace;
import com.qcwireless.smart.ui.base.repository.watchface.ListenerBean;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.home.healthy.sync.SyncStatus;
import com.qcwireless.smart.ui.plate.bean.MarketWatchFaceBean;
import com.qcwireless.smart.ui.plate.market.WatchFaceInstallActivity;
import com.qcwireless.smart.ui.plate.market.WatchFaceInstallViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u00060\"R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001aR\u0016\u0010)\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001aR\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityWatchFaceInstallBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityWatchFaceInstallBinding;", "binding", "Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallViewModel;", "viewModel", "", "c", "Ljava/lang/String;", "parentFile", "d", "name", "Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "e", "Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "watchFace", "Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallActivity$TimeOutRunnable;", "f", "Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallActivity$TimeOutRunnable;", "timeOutRunnable", "g", "CNBASEPATH", "h", "HWBASEPATH", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "handler", "TimeOutRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchFaceInstallActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFaceInstallActivity.kt\ncom/qcwireless/smart/ui/plate/market/WatchFaceInstallActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,253:1\n54#2,3:254\n*S KotlinDebug\n*F\n+ 1 WatchFaceInstallActivity.kt\ncom/qcwireless/smart/ui/plate/market/WatchFaceInstallActivity\n*L\n35#1:254,3\n*E\n"})
public final class WatchFaceInstallActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityWatchFaceInstallBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String parentFile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String name;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public WatchFace watchFace;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final TimeOutRunnable timeOutRunnable;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String CNBASEPATH;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String HWBASEPATH;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Handler handler;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallActivity$TimeOutRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/plate/market/WatchFaceInstallActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class TimeOutRunnable implements Runnable {
        public TimeOutRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            QCApplication.INSTANCE.getGetInstance().setUpdating(0);
        }
    }

    public WatchFaceInstallActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<WatchFaceInstallViewModel>() { // from class: com.qcwireless.smart.ui.plate.market.WatchFaceInstallActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.plate.market.WatchFaceInstallViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WatchFaceInstallViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(WatchFaceInstallViewModel.class), qualifier, b);
            }
        });
        String absolutePath = FileUtils.a.getWatchFaceDirFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        this.parentFile = absolutePath;
        this.timeOutRunnable = new TimeOutRunnable();
        this.CNBASEPATH = "https://qcwxwatchface.oss-cn-hangzhou.aliyuncs.com";
        this.HWBASEPATH = "http://api2.qcwxkjvip.com/download/watchface";
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.plate.market.WatchFaceInstallActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WatchFaceInstallViewModel getViewModel() {
        return (WatchFaceInstallViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWatchFaceInstallBinding activityWatchFaceInstallBindingInflate = ActivityWatchFaceInstallBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityWatchFaceInstallBindingInflate, "inflate(...)");
        this.binding = activityWatchFaceInstallBindingInflate;
        if (activityWatchFaceInstallBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWatchFaceInstallBindingInflate = null;
        }
        ConstraintLayout root = activityWatchFaceInstallBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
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
        Bundle extras = getIntent().getExtras();
        ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding = null;
        String string = extras != null ? extras.getString("dialName") : null;
        this.name = string;
        if (string != null) {
            WatchFaceInstallViewModel viewModel = getViewModel();
            String str = this.name;
            Intrinsics.checkNotNull(str);
            viewModel.queryByName(str);
            getViewModel().cleanWatchFaceCallback();
        }
        QCApplication.INSTANCE.getGetInstance().pingHwServer();
        ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding2 = this.binding;
        if (activityWatchFaceInstallBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWatchFaceInstallBinding2 = null;
        }
        activityWatchFaceInstallBinding2.b.setText(getString(R.string.qc_text_2486));
        LiveData<WatchFace> marketUI = getViewModel().getMarketUI();
        final Function1<WatchFace, Unit> function1 = new Function1<WatchFace, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchFaceInstallActivity.setupViews.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WatchFace watchFace) {
                invoke2(watchFace);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WatchFace watchFace) {
                if (watchFace == null) {
                    XLog.i("此处应该不能为空才对");
                    WatchFaceInstallActivity.this.finish();
                    return;
                }
                WatchFaceInstallActivity.this.watchFace = watchFace;
                WatchFace watchFace2 = WatchFaceInstallActivity.this.watchFace;
                ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding3 = null;
                if (watchFace2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("watchFace");
                    watchFace2 = null;
                }
                XLog.i(watchFace2);
                String str2 = StringsKt.endsWith$default(watchFace.getPreImageUrl(), ".png", false, 2, (Object) null) ? ".png" : ".gif";
                String str3 = StringsKt.split$default((CharSequence) watchFace.getName(), new char[]{'.'}, false, 0, 6, (Object) null).get(0) + str2;
                if (!FileUtils.a.fileExists(WatchFaceInstallActivity.this.parentFile + "/" + str3)) {
                    XLog.i(watchFace.getPreImageUrl());
                    RequestBuilder requestBuilderSignature = Glide.with((FragmentActivity) WatchFaceInstallActivity.this).load(watchFace.getPreImageUrl()).fitCenter().signature(new ObjectKey(watchFace.getName()));
                    ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding4 = WatchFaceInstallActivity.this.binding;
                    if (activityWatchFaceInstallBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityWatchFaceInstallBinding3 = activityWatchFaceInstallBinding4;
                    }
                    requestBuilderSignature.into(activityWatchFaceInstallBinding3.c);
                    return;
                }
                String str4 = "file://" + WatchFaceInstallActivity.this.parentFile + "/" + str3;
                XLog.i(str4);
                RequestBuilder requestBuilderSignature2 = Glide.with((FragmentActivity) WatchFaceInstallActivity.this).load(str4).fitCenter().skipMemoryCache(true).diskCacheStrategy(DiskCacheStrategy.NONE).signature(new ObjectKey(str3));
                final WatchFaceInstallActivity watchFaceInstallActivity = WatchFaceInstallActivity.this;
                requestBuilderSignature2.into(new CustomTarget<Drawable>() { // from class: com.qcwireless.smart.ui.plate.market.WatchFaceInstallActivity.setupViews.1.1
                    @Override // com.bumptech.glide.request.target.Target
                    public void onLoadCleared(@Nullable Drawable placeholder) {
                    }

                    @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                    public void onLoadFailed(@Nullable Drawable errorDrawable) {
                        super.onLoadFailed(errorDrawable);
                    }

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                        onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                    }

                    public void onResourceReady(@NotNull Drawable resource, @Nullable Transition<? super Drawable> transition) {
                        Intrinsics.checkNotNullParameter(resource, "resource");
                        ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding5 = null;
                        if (!(resource instanceof GifDrawable)) {
                            ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding6 = watchFaceInstallActivity.binding;
                            if (activityWatchFaceInstallBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activityWatchFaceInstallBinding5 = activityWatchFaceInstallBinding6;
                            }
                            activityWatchFaceInstallBinding5.c.setImageDrawable(resource);
                            return;
                        }
                        ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding7 = watchFaceInstallActivity.binding;
                        if (activityWatchFaceInstallBinding7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityWatchFaceInstallBinding5 = activityWatchFaceInstallBinding7;
                        }
                        activityWatchFaceInstallBinding5.c.setImageDrawable(resource);
                        ((GifDrawable) resource).start();
                    }
                });
            }
        };
        marketUI.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchFaceInstallActivity.setupViews$lambda$0(function1, obj);
            }
        });
        ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding3 = this.binding;
        if (activityWatchFaceInstallBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWatchFaceInstallBinding = activityWatchFaceInstallBinding3;
        }
        GlobalKt.setOnClickListener(new View[]{activityWatchFaceInstallBinding.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchFaceInstallActivity.setupViews.2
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
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding4 = WatchFaceInstallActivity.this.binding;
                WatchFace watchFace = null;
                if (activityWatchFaceInstallBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityWatchFaceInstallBinding4 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityWatchFaceInstallBinding4.b)) {
                    if (!NetWorkUtils.INSTANCE.isNetworkAvailable(WatchFaceInstallActivity.this) || !QCApplication.INSTANCE.getGetInstance().getPingHwServer()) {
                        String string2 = WatchFaceInstallActivity.this.getString(R.string.qc_text_223);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        GlobalKt.showToast$default(string2, 0, 1, null);
                        QCApplication.INSTANCE.getGetInstance().pingHwServer();
                        return;
                    }
                    if (!BleOperateManager.getInstance().isConnected()) {
                        String string3 = WatchFaceInstallActivity.this.getString(R.string.qc_text_75);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        GlobalKt.showToast$default(string3, 0, 1, null);
                        return;
                    }
                    SyncStatus.Companion companion = SyncStatus.INSTANCE;
                    if (companion.getGetInstance().getSync() || companion.getGetInstance().getSyncSportPlus()) {
                        String string4 = WatchFaceInstallActivity.this.getString(R.string.qc_text_236);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        GlobalKt.showToast$default(string4, 0, 1, null);
                        return;
                    }
                    try {
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (!FileUtils.a.fileExists(WatchFaceInstallActivity.this.parentFile + "/" + WatchFaceInstallActivity.this.name)) {
                        WatchFaceInstallViewModel viewModel2 = WatchFaceInstallActivity.this.getViewModel();
                        WatchFace watchFace2 = WatchFaceInstallActivity.this.watchFace;
                        if (watchFace2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("watchFace");
                        } else {
                            watchFace = watchFace2;
                        }
                        viewModel2.downloadWatchFaceNotExists(new MarketWatchFaceBean(watchFace, 0));
                        WatchFaceInstallActivity.this.showLoadingDialogTimeoutNotCancel(60000);
                        return;
                    }
                    WatchFaceInstallViewModel viewModel3 = WatchFaceInstallActivity.this.getViewModel();
                    String str2 = WatchFaceInstallActivity.this.name;
                    Intrinsics.checkNotNull(str2);
                    viewModel3.execWatchFaceToDevice(str2, WatchFaceInstallActivity.this.parentFile + "/" + WatchFaceInstallActivity.this.name);
                    setOnClickListener.getHandler().postDelayed(WatchFaceInstallActivity.this.timeOutRunnable, 90000L);
                    WatchFaceInstallActivity.this.showLoadingDialogTimeoutNotCancel(60000);
                }
            }
        });
        LiveData<ListenerBean> fileDownloadSuccess = getViewModel().getFileDownloadSuccess();
        final Function1<ListenerBean, Unit> function12 = new Function1<ListenerBean, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchFaceInstallActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ListenerBean listenerBean) {
                invoke2(listenerBean);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ListenerBean listenerBean) {
                if (listenerBean.getSuccess()) {
                    WatchFaceInstallActivity.this.dismissLoadingDialog();
                    XLog.i(WatchFaceInstallActivity.this.parentFile + "/" + WatchFaceInstallActivity.this.name);
                    WatchFaceInstallViewModel viewModel2 = WatchFaceInstallActivity.this.getViewModel();
                    String str2 = WatchFaceInstallActivity.this.name;
                    Intrinsics.checkNotNull(str2);
                    viewModel2.execWatchFaceToDevice(str2, WatchFaceInstallActivity.this.parentFile + "/" + WatchFaceInstallActivity.this.name);
                    return;
                }
                int progress = listenerBean.getProgress();
                WatchFace watchFace = null;
                ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding4 = null;
                if (1 > progress || progress >= 100) {
                    if (listenerBean.getProgress() == -1) {
                        WatchFace watchFace2 = WatchFaceInstallActivity.this.watchFace;
                        if (watchFace2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("watchFace");
                            watchFace2 = null;
                        }
                        String strReplace$default = StringsKt.replace$default(watchFace2.getBinUrl(), WatchFaceInstallActivity.this.HWBASEPATH, WatchFaceInstallActivity.this.CNBASEPATH, false, 4, (Object) null);
                        WatchFace watchFace3 = WatchFaceInstallActivity.this.watchFace;
                        if (watchFace3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("watchFace");
                            watchFace3 = null;
                        }
                        watchFace3.setBinUrl(strReplace$default);
                        WatchFaceInstallViewModel viewModel3 = WatchFaceInstallActivity.this.getViewModel();
                        WatchFace watchFace4 = WatchFaceInstallActivity.this.watchFace;
                        if (watchFace4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("watchFace");
                        } else {
                            watchFace = watchFace4;
                        }
                        viewModel3.downloadWatchFaceNotExists(new MarketWatchFaceBean(watchFace, 0));
                        return;
                    }
                    return;
                }
                if (!WatchFaceInstallActivity.this.isDialogShowing()) {
                    WatchFaceInstallActivity.this.showLoadingDialogTimeoutNotCancel(60000);
                }
                ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding5 = WatchFaceInstallActivity.this.binding;
                if (activityWatchFaceInstallBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityWatchFaceInstallBinding5 = null;
                }
                activityWatchFaceInstallBinding5.b.reset();
                ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding6 = WatchFaceInstallActivity.this.binding;
                if (activityWatchFaceInstallBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityWatchFaceInstallBinding6 = null;
                }
                activityWatchFaceInstallBinding6.b.setProgress(listenerBean.getProgress());
                ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding7 = WatchFaceInstallActivity.this.binding;
                if (activityWatchFaceInstallBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityWatchFaceInstallBinding4 = activityWatchFaceInstallBinding7;
                }
                activityWatchFaceInstallBinding4.b.setText(WatchFaceInstallActivity.this.getString(R.string.qc_text_3530, listenerBean.getProgress() + "%"));
            }
        };
        fileDownloadSuccess.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchFaceInstallActivity.setupViews$lambda$1(function12, obj);
            }
        });
        LiveData<WatchFaceInstallViewModel.ProgressUI> progressValue = getViewModel().getProgressValue();
        final Function1<WatchFaceInstallViewModel.ProgressUI, Unit> function13 = new Function1<WatchFaceInstallViewModel.ProgressUI, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchFaceInstallActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WatchFaceInstallViewModel.ProgressUI progressUI) {
                invoke2(progressUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WatchFaceInstallViewModel.ProgressUI progressUI) {
                if (progressUI != null && !progressUI.isDelete()) {
                    QCApplication.Companion companion = QCApplication.INSTANCE;
                    companion.getGetInstance().setUpdating(3);
                    if (!WatchFaceInstallActivity.this.isDialogShowing()) {
                        WatchFaceInstallActivity.this.showLoadingDialogTimeoutNotCancel(80000);
                        XLog.i("show dialog");
                    }
                    ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding4 = WatchFaceInstallActivity.this.binding;
                    if (activityWatchFaceInstallBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityWatchFaceInstallBinding4 = null;
                    }
                    activityWatchFaceInstallBinding4.b.reset();
                    ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding5 = WatchFaceInstallActivity.this.binding;
                    if (activityWatchFaceInstallBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityWatchFaceInstallBinding5 = null;
                    }
                    activityWatchFaceInstallBinding5.b.setProgress(progressUI.getProgress());
                    ActivityWatchFaceInstallBinding activityWatchFaceInstallBinding6 = WatchFaceInstallActivity.this.binding;
                    if (activityWatchFaceInstallBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityWatchFaceInstallBinding6 = null;
                    }
                    activityWatchFaceInstallBinding6.b.setText(WatchFaceInstallActivity.this.getString(R.string.qc_text_331, progressUI.getProgress() + "%"));
                    if (progressUI.getProgress() == 100 && progressUI.getSuccess()) {
                        companion.getGetInstance().setUpdating(0);
                        WatchFaceInstallActivity.this.handler.removeCallbacks(WatchFaceInstallActivity.this.timeOutRunnable);
                        WatchFaceInstallActivity.this.dismissLoadingDialog();
                        EventBus.getDefault().post(new WatchFaceInstallSuccessEvent());
                        String string2 = WatchFaceInstallActivity.this.getString(R.string.qc_text_3532);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        GlobalKt.showToast$default(string2, 0, 1, null);
                        WatchFaceInstallActivity.this.finish();
                    }
                }
                if (progressUI == null || !progressUI.getError()) {
                    return;
                }
                try {
                    WatchFaceInstallActivity.this.dismissLoadingDialog();
                    String string3 = WatchFaceInstallActivity.this.getString(R.string.qc_text_3531);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    GlobalKt.showToast$default(string3, 0, 1, null);
                    EventBus.getDefault().post(new WatchFaceInstallSuccessEvent());
                    WatchFaceInstallActivity.this.finish();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        progressValue.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchFaceInstallActivity.setupViews$lambda$2(function13, obj);
            }
        });
    }
}
