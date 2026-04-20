package com.qcwireless.smart.ui.plate.market;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.XLog;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.event.UnbindDeviceEvent;
import com.qcwireless.smart.base.event.WatchFaceDownloadProgressEvent;
import com.qcwireless.smart.base.event.WatchFaceInstallSuccessEvent;
import com.qcwireless.smart.base.event.WatchFaceRefreshEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.FragmentWatchMarketBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.repository.watchface.ListenerBean;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.base.view.MyRecycleView;
import com.qcwireless.smart.ui.home.healthy.sync.SyncStatus;
import com.qcwireless.smart.ui.plate.adapter.DeviceWatchFaceListAdapter;
import com.qcwireless.smart.ui.plate.adapter.MarketWatchFaceListAdapter;
import com.qcwireless.smart.ui.plate.bean.DeviceWatchFaceBean;
import com.qcwireless.smart.ui.plate.bean.MarketWatchFaceBean;
import com.qcwireless.smart.ui.plate.market.WatchMarketFragment;
import com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 M2\u00020\u0001:\u0002NOB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0018\u00010\n\"\u0004\b\u0000\u0010\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00102R\u0018\u0010=\u001a\u00060:R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00102R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00102R\u0016\u0010G\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00102R\u0014\u0010I\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\bH\u00102R\u0014\u0010L\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010K¨\u0006P"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "", "position", "", "toInstallActivity", "(I)V", "T", "", "source", "n", "fixedGrouping", "(Ljava/util/List;I)Ljava/util/List;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentWatchMarketBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentWatchMarketBinding;", "binding", "Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel;", "b", "Lkotlin/Lazy;", "getWatchFaceViewModel", "()Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragmentViewModel;", "watchFaceViewModel", "Lcom/qcwireless/smart/ui/plate/adapter/MarketWatchFaceListAdapter;", "c", "Lcom/qcwireless/smart/ui/plate/adapter/MarketWatchFaceListAdapter;", "marketAdapter", "Lcom/qcwireless/smart/ui/plate/adapter/DeviceWatchFaceListAdapter;", "d", "Lcom/qcwireless/smart/ui/plate/adapter/DeviceWatchFaceListAdapter;", "deviceAdapter", "e", "I", "marketItemClickPosition", "", "f", "Z", "ongoing", "g", "currDeletePosition", "Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragment$TimeOutRunnable;", "h", "Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragment$TimeOutRunnable;", "timeOutRunnable", "i", "maxWatchFace", "Lcom/qcwireless/smart/ui/plate/bean/MarketWatchFaceBean;", "j", "Lcom/qcwireless/smart/ui/plate/bean/MarketWatchFaceBean;", "currBean", "k", "totalPage", "l", "currPage", "m", "pageCount", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "o", "Companion", "TimeOutRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchMarketFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchMarketFragment.kt\ncom/qcwireless/smart/ui/plate/market/WatchMarketFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,515:1\n54#2,3:516\n29#3,9:519\n38#3,2:529\n86#3,38:531\n40#3:569\n1#4:528\n*S KotlinDebug\n*F\n+ 1 WatchMarketFragment.kt\ncom/qcwireless/smart/ui/plate/market/WatchMarketFragment\n*L\n42#1:516,3\n325#1:519,9\n325#1:529,2\n325#1:531,38\n325#1:569\n325#1:528\n*E\n"})
public final class WatchMarketFragment extends BaseFragment {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentWatchMarketBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy watchFaceViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public MarketWatchFaceListAdapter marketAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DeviceWatchFaceListAdapter deviceAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int marketItemClickPosition;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean ongoing;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int currDeletePosition;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final TimeOutRunnable timeOutRunnable;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int maxWatchFace;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public MarketWatchFaceBean currBean;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int totalPage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int currPage;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int pageCount;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Handler handler;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WatchMarketFragment newInstance() {
            return new WatchMarketFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragment$TimeOutRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/plate/market/WatchMarketFragment;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class TimeOutRunnable implements Runnable {
        public TimeOutRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WatchMarketFragment.this.ongoing = false;
            QCApplication.INSTANCE.getGetInstance().setUpdating(0);
        }
    }

    public WatchMarketFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.watchFaceViewModel = LazyKt.lazy(new Function0<WatchMarketFragmentViewModel>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.plate.market.WatchMarketFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WatchMarketFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(WatchMarketFragmentViewModel.class), qualifier, b);
            }
        });
        this.marketItemClickPosition = -1;
        this.currDeletePosition = -1;
        this.timeOutRunnable = new TimeOutRunnable();
        this.maxWatchFace = 6;
        this.totalPage = 320;
        this.currPage = 18;
        this.pageCount = 18;
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragment$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    private final <T> List<List<T>> fixedGrouping(List<? extends T> source, int n) {
        if (source == null || source.isEmpty() || n <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = source.size();
        int size2 = size % n == 0 ? size / n : (source.size() / n) + 1;
        int i = 0;
        while (i < size2) {
            ArrayList arrayList2 = new ArrayList();
            i++;
            int i2 = i * n;
            for (int i3 = i * n; i3 < i2; i3++) {
                if (i3 < size) {
                    arrayList2.add(source.get(i3));
                }
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WatchMarketFragmentViewModel getWatchFaceViewModel() {
        return (WatchMarketFragmentViewModel) this.watchFaceViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$4(WatchMarketFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        if (this$0.getWatchFaceViewModel().getMarketList().size() * 2 < UserConfig.INSTANCE.getInstance().getServerMarketSize()) {
            this$0.handler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.l8.e
                @Override // java.lang.Runnable
                public final void run() {
                    WatchMarketFragment.loadDataOnce$lambda$4$lambda$3();
                }
            }, 6000L);
        } else {
            if (!SyncStatus.INSTANCE.getGetInstance().getSync()) {
                this$0.toInstallActivity(i);
                return;
            }
            String string = this$0.getString(R.string.qc_text_236);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$4$lambda$3() {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setServerMarketSize(0);
        companion.getInstance().save();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMessageEvent$lambda$10(WatchMarketFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getWatchFaceViewModel().getWatchFaceFromDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMessageEvent$lambda$11(WatchMarketFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getWatchFaceViewModel().getWatchFaceFromDevice();
    }

    private final void toInstallActivity(int position) {
        if (getWatchFaceViewModel().getWatchList().size() >= this.maxWatchFace) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String string = getString(R.string.qc_text_268);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this.maxWatchFace)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            GlobalKt.showToast$default(str, 0, 1, null);
            return;
        }
        if (!BleOperateManager.getInstance().isConnected()) {
            String string2 = getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            GlobalKt.showToast$default(string2, 0, 1, null);
            return;
        }
        MarketWatchFaceBean marketWatchFaceBean = getWatchFaceViewModel().getMarketList().get(position);
        Bundle bundle = new Bundle();
        bundle.putString("dialName", marketWatchFaceBean.getWatchFace().getName());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) WatchFaceInstallActivity.class);
            intent.setFlags(1);
            intent.putExtras(bundle);
            for (Pair pair : arrayList) {
                if (pair != null) {
                    String str2 = (String) pair.getFirst();
                    Object second = pair.getSecond();
                    if (second instanceof Integer) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).intValue()), "putExtra(...)");
                    } else if (second instanceof Byte) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).byteValue()), "putExtra(...)");
                    } else if (second instanceof Character) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Character) second).charValue()), "putExtra(...)");
                    } else if (second instanceof Short) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).shortValue()), "putExtra(...)");
                    } else if (second instanceof Boolean) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Boolean) second).booleanValue()), "putExtra(...)");
                    } else if (second instanceof Long) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).longValue()), "putExtra(...)");
                    } else if (second instanceof Float) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).floatValue()), "putExtra(...)");
                    } else if (second instanceof Double) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).doubleValue()), "putExtra(...)");
                    } else if (second instanceof String) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (String) second), "putExtra(...)");
                    } else if (second instanceof CharSequence) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (CharSequence) second), "putExtra(...)");
                    } else if (second instanceof Parcelable) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Parcelable) second), "putExtra(...)");
                    } else if (second instanceof Object[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof ArrayList) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof Serializable) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof boolean[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (boolean[]) second), "putExtra(...)");
                    } else if (second instanceof byte[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (byte[]) second), "putExtra(...)");
                    } else if (second instanceof short[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (short[]) second), "putExtra(...)");
                    } else if (second instanceof char[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (char[]) second), "putExtra(...)");
                    } else if (second instanceof int[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (int[]) second), "putExtra(...)");
                    } else if (second instanceof long[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (long[]) second), "putExtra(...)");
                    } else if (second instanceof float[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (float[]) second), "putExtra(...)");
                    } else if (second instanceof double[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (double[]) second), "putExtra(...)");
                    } else if (second instanceof Bundle) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Bundle) second), "putExtra(...)");
                    } else if (second instanceof Intent) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Parcelable) second), "putExtra(...)");
                    } else {
                        Unit unit = Unit.a;
                    }
                }
            }
            startActivity(intent);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        MarketWatchFaceListAdapter marketWatchFaceListAdapter;
        super.loadDataOnce();
        int maxWatchFace = UserConfig.INSTANCE.getInstance().getMaxWatchFace();
        this.maxWatchFace = maxWatchFace;
        XLog.i(Integer.valueOf(maxWatchFace));
        getWatchFaceViewModel().getWatchFaceFromDevice();
        MarketWatchFaceListAdapter marketWatchFaceListAdapter2 = new MarketWatchFaceListAdapter(getActivity());
        this.marketAdapter = marketWatchFaceListAdapter2;
        marketWatchFaceListAdapter2.setData$com_github_CymChad_brvah(getWatchFaceViewModel().getMarketList());
        DeviceWatchFaceListAdapter deviceWatchFaceListAdapter = new DeviceWatchFaceListAdapter(getActivity());
        this.deviceAdapter = deviceWatchFaceListAdapter;
        deviceWatchFaceListAdapter.setData$com_github_CymChad_brvah(getWatchFaceViewModel().getWatchList());
        MarketWatchFaceListAdapter marketWatchFaceListAdapter3 = null;
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.recycleview_watch_market_header, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rcv_local_view);
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        DeviceWatchFaceListAdapter deviceWatchFaceListAdapter2 = this.deviceAdapter;
        if (deviceWatchFaceListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
            deviceWatchFaceListAdapter2 = null;
        }
        recyclerView.setAdapter(deviceWatchFaceListAdapter2);
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        MarketWatchFaceListAdapter marketWatchFaceListAdapter4 = this.marketAdapter;
        if (marketWatchFaceListAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
            marketWatchFaceListAdapter = null;
        } else {
            marketWatchFaceListAdapter = marketWatchFaceListAdapter4;
        }
        Intrinsics.checkNotNull(viewInflate);
        BaseQuickAdapter.addHeaderView$default(marketWatchFaceListAdapter, viewInflate, 0, 0, 6, null);
        FragmentWatchMarketBinding fragmentWatchMarketBinding = this.binding;
        if (fragmentWatchMarketBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchMarketBinding = null;
        }
        MarketWatchFaceListAdapter marketWatchFaceListAdapter5 = this.marketAdapter;
        if (marketWatchFaceListAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
            marketWatchFaceListAdapter5 = null;
        }
        marketWatchFaceListAdapter5.setHasStableIds(true);
        RecyclerView.ItemAnimator itemAnimator2 = fragmentWatchMarketBinding.b.getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator2, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator2).setSupportsChangeAnimations(false);
        MyRecycleView myRecycleView = fragmentWatchMarketBinding.b;
        MarketWatchFaceListAdapter marketWatchFaceListAdapter6 = this.marketAdapter;
        if (marketWatchFaceListAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
            marketWatchFaceListAdapter6 = null;
        }
        myRecycleView.setAdapter(marketWatchFaceListAdapter6);
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 3);
        fragmentWatchMarketBinding.b.setLayoutManager(gridLayoutManager);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragment$loadDataOnce$1$1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                if (position == 0) {
                    return gridLayoutManager.getSpanCount();
                }
                return 1;
            }
        });
        LiveData<WatchMarketFragmentViewModel.WatchMarketUI> uiState = getWatchFaceViewModel().getUiState();
        final Function1<WatchMarketFragmentViewModel.WatchMarketUI, Unit> function1 = new Function1<WatchMarketFragmentViewModel.WatchMarketUI, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WatchMarketFragmentViewModel.WatchMarketUI watchMarketUI) {
                invoke2(watchMarketUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WatchMarketFragmentViewModel.WatchMarketUI watchMarketUI) {
                XLog.i("-------------do it-----------" + watchMarketUI.getMarketList().size());
                WatchMarketFragment.this.getWatchFaceViewModel().getWatchList().clear();
                WatchMarketFragment.this.getWatchFaceViewModel().getWatchList().addAll(watchMarketUI.getWatchList());
                DeviceWatchFaceListAdapter deviceWatchFaceListAdapter3 = WatchMarketFragment.this.deviceAdapter;
                MarketWatchFaceListAdapter marketWatchFaceListAdapter7 = null;
                if (deviceWatchFaceListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
                    deviceWatchFaceListAdapter3 = null;
                }
                deviceWatchFaceListAdapter3.notifyDataSetChanged();
                if (watchMarketUI.getMarketList().size() != WatchMarketFragment.this.getWatchFaceViewModel().getMarketListBackup().size() || watchMarketUI.getWatchList().size() != WatchMarketFragment.this.getWatchFaceViewModel().getWatchListBackUp().size() || WatchMarketFragment.this.getWatchFaceViewModel().getMarketList().size() == 0) {
                    WatchMarketFragment.this.getWatchFaceViewModel().getWatchListBackUp().clear();
                    WatchMarketFragment.this.getWatchFaceViewModel().getWatchListBackUp().addAll(watchMarketUI.getWatchList());
                    WatchMarketFragment.this.getWatchFaceViewModel().getMarketList().clear();
                    WatchMarketFragment.this.getWatchFaceViewModel().getMarketList().addAll(watchMarketUI.getMarketList());
                    WatchMarketFragment.this.getWatchFaceViewModel().getMarketListBackup().clear();
                    WatchMarketFragment.this.getWatchFaceViewModel().getMarketListBackup().addAll(watchMarketUI.getMarketList());
                    XLog.i("-----刷新表盘");
                    MarketWatchFaceListAdapter marketWatchFaceListAdapter8 = WatchMarketFragment.this.marketAdapter;
                    if (marketWatchFaceListAdapter8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                    } else {
                        marketWatchFaceListAdapter7 = marketWatchFaceListAdapter8;
                    }
                    marketWatchFaceListAdapter7.notifyDataSetChanged();
                }
                XLog.i("market size:" + watchMarketUI.getMarketList().size());
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l8.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchMarketFragment.loadDataOnce$lambda$1(function1, obj);
            }
        });
        DeviceWatchFaceListAdapter deviceWatchFaceListAdapter3 = this.deviceAdapter;
        if (deviceWatchFaceListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
            deviceWatchFaceListAdapter3 = null;
        }
        LiveData<Integer> deletePosition = deviceWatchFaceListAdapter3.getDeletePosition();
        final Function1<Integer, Unit> function12 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragment.loadDataOnce.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                if (num != null) {
                    try {
                        if (!BleOperateManager.getInstance().isConnected()) {
                            String string = WatchMarketFragment.this.getString(R.string.qc_text_75);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                        } else if (WatchMarketFragment.this.ongoing) {
                            String string2 = WatchMarketFragment.this.getString(R.string.qc_text_249);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            GlobalKt.showToast$default(string2, 0, 1, null);
                        } else {
                            if (WatchMarketFragment.this.getWatchFaceViewModel().getWatchList().size() < num.intValue()) {
                                return;
                            }
                            WatchMarketFragment.this.showLoadingDialogTimeout(15000);
                            WatchMarketFragment.this.ongoing = false;
                            DeviceWatchFaceBean deviceWatchFaceBean = WatchMarketFragment.this.getWatchFaceViewModel().getWatchList().get(num.intValue());
                            WatchMarketFragment.this.currDeletePosition = num.intValue();
                            WatchMarketFragment.this.getWatchFaceViewModel().deleteWatchFaceToDevice(deviceWatchFaceBean.getWatchFace().getName());
                            WatchMarketFragment.this.handler.postDelayed(WatchMarketFragment.this.timeOutRunnable, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        };
        deletePosition.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l8.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchMarketFragment.loadDataOnce$lambda$2(function12, obj);
            }
        });
        MarketWatchFaceListAdapter marketWatchFaceListAdapter7 = this.marketAdapter;
        if (marketWatchFaceListAdapter7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
            marketWatchFaceListAdapter7 = null;
        }
        marketWatchFaceListAdapter7.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.l8.j
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WatchMarketFragment.loadDataOnce$lambda$4(this.a, baseQuickAdapter, view, i);
            }
        });
        LiveData<ListenerBean> fileDownloadSuccess = getWatchFaceViewModel().getFileDownloadSuccess();
        final Function1<ListenerBean, Unit> function13 = new Function1<ListenerBean, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragment.loadDataOnce.5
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
                if (!listenerBean.getSuccess()) {
                    if (NetWorkUtils.INSTANCE.isNetworkAvailable(WatchMarketFragment.this.getActivity())) {
                        return;
                    }
                    WatchMarketFragment.this.dismissLoadingDialogDelay(1000);
                    String string = WatchMarketFragment.this.getString(R.string.qc_text_223);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                if (WatchMarketFragment.this.getWatchFaceViewModel().getWatchList().size() >= WatchMarketFragment.this.maxWatchFace) {
                    WatchMarketFragment.this.ongoing = false;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                    String string2 = WatchMarketFragment.this.getString(R.string.qc_text_268);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(WatchMarketFragment.this.maxWatchFace)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    GlobalKt.showToast$default(str, 0, 1, null);
                    return;
                }
                for (MarketWatchFaceBean marketWatchFaceBean : WatchMarketFragment.this.getWatchFaceViewModel().getMarketList()) {
                    if (Intrinsics.areEqual(marketWatchFaceBean.getWatchFace().getName(), listenerBean.getName())) {
                        XLog.i(listenerBean.getName());
                        WatchMarketFragment.this.ongoing = false;
                        WatchMarketFragment.this.getWatchFaceViewModel().execWatchFaceToDeviceByName(marketWatchFaceBean.getWatchFace().getName());
                        return;
                    }
                }
            }
        };
        fileDownloadSuccess.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l8.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchMarketFragment.loadDataOnce$lambda$5(function13, obj);
            }
        });
        MarketWatchFaceListAdapter marketWatchFaceListAdapter8 = this.marketAdapter;
        if (marketWatchFaceListAdapter8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
        } else {
            marketWatchFaceListAdapter3 = marketWatchFaceListAdapter8;
        }
        LiveData<MarketWatchFaceBean> fileNotExists = marketWatchFaceListAdapter3.getFileNotExists();
        final Function1<MarketWatchFaceBean, Unit> function14 = new Function1<MarketWatchFaceBean, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragment.loadDataOnce.6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MarketWatchFaceBean marketWatchFaceBean) {
                invoke2(marketWatchFaceBean);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MarketWatchFaceBean marketWatchFaceBean) {
                WatchMarketFragmentViewModel watchFaceViewModel = WatchMarketFragment.this.getWatchFaceViewModel();
                Intrinsics.checkNotNull(marketWatchFaceBean);
                watchFaceViewModel.downloadWatchFaceImageFileNotExists(marketWatchFaceBean);
            }
        };
        fileNotExists.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l8.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchMarketFragment.loadDataOnce$lambda$6(function14, obj);
            }
        });
        LiveData<WatchMarketFragmentViewModel.ProgressUI> progressValue = getWatchFaceViewModel().getProgressValue();
        final Function1<WatchMarketFragmentViewModel.ProgressUI, Unit> function15 = new Function1<WatchMarketFragmentViewModel.ProgressUI, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragment.loadDataOnce.7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WatchMarketFragmentViewModel.ProgressUI progressUI) {
                invoke2(progressUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WatchMarketFragmentViewModel.ProgressUI progressUI) {
                WatchMarketFragment.this.ongoing = progressUI.isRunning();
                MarketWatchFaceListAdapter marketWatchFaceListAdapter9 = null;
                if (WatchMarketFragment.this.marketItemClickPosition >= 0 && !progressUI.isDelete() && WatchMarketFragment.this.marketItemClickPosition < WatchMarketFragment.this.getWatchFaceViewModel().getMarketList().size()) {
                    MarketWatchFaceBean marketWatchFaceBean = WatchMarketFragment.this.getWatchFaceViewModel().getMarketList().get(WatchMarketFragment.this.marketItemClickPosition);
                    marketWatchFaceBean.setProgressBar(progressUI.getProgress());
                    QCApplication.Companion companion = QCApplication.INSTANCE;
                    companion.getGetInstance().setUpdating(3);
                    if (!WatchMarketFragment.this.isDialogShowing()) {
                        WatchMarketFragment.this.showLoadingDialogTimeout(60000);
                        XLog.i("show dialog");
                    }
                    MarketWatchFaceListAdapter marketWatchFaceListAdapter10 = WatchMarketFragment.this.marketAdapter;
                    if (marketWatchFaceListAdapter10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                        marketWatchFaceListAdapter10 = null;
                    }
                    marketWatchFaceListAdapter10.notifyItemChanged(WatchMarketFragment.this.marketItemClickPosition);
                    if (progressUI.getProgress() == 100 && progressUI.getSuccess()) {
                        WatchMarketFragment.this.ongoing = false;
                        companion.getGetInstance().setUpdating(0);
                        WatchMarketFragment.this.handler.removeCallbacks(WatchMarketFragment.this.timeOutRunnable);
                        DeviceWatchFaceBean deviceWatchFaceBean = new DeviceWatchFaceBean(marketWatchFaceBean.getWatchFace(), true);
                        String name = marketWatchFaceBean.getWatchFace().getName();
                        MarketWatchFaceBean marketWatchFaceBean2 = WatchMarketFragment.this.currBean;
                        Intrinsics.checkNotNull(marketWatchFaceBean2);
                        if (Intrinsics.areEqual(name, marketWatchFaceBean2.getWatchFace().getName())) {
                            WatchMarketFragment.this.getWatchFaceViewModel().getWatchList().add(deviceWatchFaceBean);
                            WatchMarketFragment.this.getWatchFaceViewModel().getMarketList().remove(marketWatchFaceBean);
                            WatchMarketFragment.this.getWatchFaceViewModel().getLocalWatchFace().put(marketWatchFaceBean.getWatchFace().getName(), deviceWatchFaceBean);
                            DeviceWatchFaceListAdapter deviceWatchFaceListAdapter4 = WatchMarketFragment.this.deviceAdapter;
                            if (deviceWatchFaceListAdapter4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
                                deviceWatchFaceListAdapter4 = null;
                            }
                            deviceWatchFaceListAdapter4.notifyDataSetChanged();
                            MarketWatchFaceListAdapter marketWatchFaceListAdapter11 = WatchMarketFragment.this.marketAdapter;
                            if (marketWatchFaceListAdapter11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                                marketWatchFaceListAdapter11 = null;
                            }
                            marketWatchFaceListAdapter11.notifyDataSetChanged();
                        } else {
                            WatchMarketFragment.this.getWatchFaceViewModel().getWatchFaceFromDevice();
                        }
                        WatchMarketFragment.this.dismissLoadingDialog();
                    }
                }
                if (progressUI.isDelete()) {
                    try {
                        WatchMarketFragment.this.dismissLoadingDialog();
                        WatchMarketFragment.this.handler.removeCallbacks(WatchMarketFragment.this.timeOutRunnable);
                        WatchMarketFragment.this.ongoing = false;
                        DeviceWatchFaceBean deviceWatchFaceBean2 = WatchMarketFragment.this.getWatchFaceViewModel().getWatchList().get(WatchMarketFragment.this.currDeletePosition);
                        WatchMarketFragment.this.getWatchFaceViewModel().getLocalWatchFace().remove(deviceWatchFaceBean2.getWatchFace().getName());
                        WatchMarketFragment.this.getWatchFaceViewModel().getWatchList().remove(deviceWatchFaceBean2);
                        WatchMarketFragment.this.getWatchFaceViewModel().getMarketList().add(new MarketWatchFaceBean(deviceWatchFaceBean2.getWatchFace(), 0));
                        DeviceWatchFaceListAdapter deviceWatchFaceListAdapter5 = WatchMarketFragment.this.deviceAdapter;
                        if (deviceWatchFaceListAdapter5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
                            deviceWatchFaceListAdapter5 = null;
                        }
                        deviceWatchFaceListAdapter5.notifyDataSetChanged();
                        MarketWatchFaceListAdapter marketWatchFaceListAdapter12 = WatchMarketFragment.this.marketAdapter;
                        if (marketWatchFaceListAdapter12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                            marketWatchFaceListAdapter12 = null;
                        }
                        marketWatchFaceListAdapter12.notifyDataSetChanged();
                    } catch (Exception unused) {
                    }
                }
                if (progressUI.getError()) {
                    try {
                        WatchMarketFragment.this.ongoing = false;
                        WatchMarketFragment.this.dismissLoadingDialog();
                        MarketWatchFaceBean marketWatchFaceBean3 = WatchMarketFragment.this.getWatchFaceViewModel().getMarketList().get(WatchMarketFragment.this.marketItemClickPosition);
                        WatchMarketFragment.this.getWatchFaceViewModel().queryByName(marketWatchFaceBean3.getWatchFace().getName());
                        XLog.i("------------------手表报错");
                        if (progressUI.getProgress() == 666) {
                            marketWatchFaceBean3.getWatchFace().setLocalBinUrl("");
                            WatchMarketFragment.this.getWatchFaceViewModel().getMarketList().set(WatchMarketFragment.this.marketItemClickPosition, marketWatchFaceBean3);
                            WatchMarketFragment.this.getWatchFaceViewModel().downloadWatchFaceNotExistsNotRepeat(marketWatchFaceBean3);
                        }
                        DeviceWatchFaceListAdapter deviceWatchFaceListAdapter6 = WatchMarketFragment.this.deviceAdapter;
                        if (deviceWatchFaceListAdapter6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
                            deviceWatchFaceListAdapter6 = null;
                        }
                        deviceWatchFaceListAdapter6.notifyDataSetChanged();
                        MarketWatchFaceListAdapter marketWatchFaceListAdapter13 = WatchMarketFragment.this.marketAdapter;
                        if (marketWatchFaceListAdapter13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                        } else {
                            marketWatchFaceListAdapter9 = marketWatchFaceListAdapter13;
                        }
                        marketWatchFaceListAdapter9.notifyDataSetChanged();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        progressValue.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l8.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchMarketFragment.loadDataOnce$lambda$7(function15, obj);
            }
        });
        LiveData<WatchMarketFragmentViewModel.WatchMarketUI> marketState = getWatchFaceViewModel().getMarketState();
        final Function1<WatchMarketFragmentViewModel.WatchMarketUI, Unit> function16 = new Function1<WatchMarketFragmentViewModel.WatchMarketUI, Unit>() { // from class: com.qcwireless.smart.ui.plate.market.WatchMarketFragment.loadDataOnce.8
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WatchMarketFragmentViewModel.WatchMarketUI watchMarketUI) {
                invoke2(watchMarketUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WatchMarketFragmentViewModel.WatchMarketUI watchMarketUI) {
                WatchMarketFragment.this.getWatchFaceViewModel().getMarketList().clear();
                WatchMarketFragment.this.getWatchFaceViewModel().getMarketList().addAll(watchMarketUI.getMarketList());
                MarketWatchFaceListAdapter marketWatchFaceListAdapter9 = WatchMarketFragment.this.marketAdapter;
                if (marketWatchFaceListAdapter9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                    marketWatchFaceListAdapter9 = null;
                }
                marketWatchFaceListAdapter9.notifyDataSetChanged();
            }
        };
        marketState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l8.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchMarketFragment.loadDataOnce$lambda$8(function16, obj);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentWatchMarketBinding fragmentWatchMarketBindingInflate = FragmentWatchMarketBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentWatchMarketBindingInflate, "inflate(...)");
        this.binding = fragmentWatchMarketBindingInflate;
        EventBus.getDefault().register(this);
        FragmentWatchMarketBinding fragmentWatchMarketBinding = this.binding;
        if (fragmentWatchMarketBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWatchMarketBinding = null;
        }
        return fragmentWatchMarketBinding.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        RecyclerView.Adapter adapter = null;
        if ((messageEvent instanceof RefreshEvent) && Intrinsics.areEqual(WatchMarketFragment.class, ((RefreshEvent) messageEvent).getActivityClass())) {
            this.maxWatchFace = UserConfig.INSTANCE.getInstance().getMaxWatchFace();
            try {
                if (this.ongoing) {
                    MarketWatchFaceListAdapter marketWatchFaceListAdapter = this.marketAdapter;
                    if (marketWatchFaceListAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                        marketWatchFaceListAdapter = null;
                    }
                    marketWatchFaceListAdapter.notifyDataSetChanged();
                    DeviceWatchFaceListAdapter deviceWatchFaceListAdapter = this.deviceAdapter;
                    if (deviceWatchFaceListAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
                        deviceWatchFaceListAdapter = null;
                    }
                    deviceWatchFaceListAdapter.notifyDataSetChanged();
                } else {
                    XLog.i("----onMessageEvent WatchFaceRefreshEvent");
                    if (!BleOperateManager.getInstance().isConnected()) {
                        MarketWatchFaceListAdapter marketWatchFaceListAdapter2 = this.marketAdapter;
                        if (marketWatchFaceListAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                            marketWatchFaceListAdapter2 = null;
                        }
                        marketWatchFaceListAdapter2.notifyDataSetChanged();
                        DeviceWatchFaceListAdapter deviceWatchFaceListAdapter2 = this.deviceAdapter;
                        if (deviceWatchFaceListAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
                            deviceWatchFaceListAdapter2 = null;
                        }
                        deviceWatchFaceListAdapter2.notifyDataSetChanged();
                    } else if (SyncStatus.INSTANCE.getGetInstance().getSyncSportPlus()) {
                        this.handler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.l8.f
                            @Override // java.lang.Runnable
                            public final void run() {
                                WatchMarketFragment.onMessageEvent$lambda$10(this.a);
                            }
                        }, 3000L);
                    } else {
                        getWatchFaceViewModel().getMarketListBackup().clear();
                        getWatchFaceViewModel().getWatchFaceFromDevice();
                    }
                }
            } catch (Exception unused) {
            }
            String deviceAddress = UserConfig.INSTANCE.getInstance().getDeviceAddress();
            if (deviceAddress == null || deviceAddress.length() == 0) {
                getWatchFaceViewModel().getWatchList().clear();
                getWatchFaceViewModel().getMarketList().clear();
                DeviceWatchFaceListAdapter deviceWatchFaceListAdapter3 = this.deviceAdapter;
                if (deviceWatchFaceListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
                    deviceWatchFaceListAdapter3 = null;
                }
                deviceWatchFaceListAdapter3.notifyDataSetChanged();
                MarketWatchFaceListAdapter marketWatchFaceListAdapter3 = this.marketAdapter;
                if (marketWatchFaceListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                    marketWatchFaceListAdapter3 = null;
                }
                marketWatchFaceListAdapter3.notifyDataSetChanged();
            }
        }
        if (messageEvent instanceof WatchFaceRefreshEvent) {
            XLog.i("---WatchFaceRefreshEvent");
            getWatchFaceViewModel().getWatchFaceFromDevice();
            return;
        }
        try {
            if (messageEvent instanceof WatchFaceInstallSuccessEvent) {
                if (BleOperateManager.getInstance().isConnected()) {
                    if (SyncStatus.INSTANCE.getGetInstance().getSyncSportPlus()) {
                        this.handler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.l8.g
                            @Override // java.lang.Runnable
                            public final void run() {
                                WatchMarketFragment.onMessageEvent$lambda$11(this.a);
                            }
                        }, 3000L);
                        return;
                    } else {
                        getWatchFaceViewModel().getMarketListBackup().clear();
                        getWatchFaceViewModel().getWatchFaceFromDevice();
                        return;
                    }
                }
                MarketWatchFaceListAdapter marketWatchFaceListAdapter4 = this.marketAdapter;
                if (marketWatchFaceListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                    marketWatchFaceListAdapter4 = null;
                }
                marketWatchFaceListAdapter4.notifyDataSetChanged();
                DeviceWatchFaceListAdapter deviceWatchFaceListAdapter4 = this.deviceAdapter;
                if (deviceWatchFaceListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
                } else {
                    adapter = deviceWatchFaceListAdapter4;
                }
                adapter.notifyDataSetChanged();
                return;
            }
            if (messageEvent instanceof BluetoothEvent) {
                this.ongoing = false;
                if (((BluetoothEvent) messageEvent).getConnect()) {
                    return;
                }
                dismissLoadingDialog();
                DeviceWatchFaceListAdapter deviceWatchFaceListAdapter5 = this.deviceAdapter;
                if (deviceWatchFaceListAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
                    deviceWatchFaceListAdapter5 = null;
                }
                deviceWatchFaceListAdapter5.notifyDataSetChanged();
                MarketWatchFaceBean marketWatchFaceBean = getWatchFaceViewModel().getMarketList().get(this.marketItemClickPosition);
                marketWatchFaceBean.setProgressBar(0);
                getWatchFaceViewModel().getMarketList().set(this.marketItemClickPosition, marketWatchFaceBean);
                MarketWatchFaceListAdapter marketWatchFaceListAdapter5 = this.marketAdapter;
                if (marketWatchFaceListAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                    marketWatchFaceListAdapter5 = null;
                }
                marketWatchFaceListAdapter5.notifyItemChanged(this.marketItemClickPosition);
                MarketWatchFaceListAdapter marketWatchFaceListAdapter6 = this.marketAdapter;
                if (marketWatchFaceListAdapter6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                } else {
                    adapter = marketWatchFaceListAdapter6;
                }
                adapter.notifyDataSetChanged();
                return;
            }
            if (messageEvent instanceof WatchFaceDownloadProgressEvent) {
                WatchFaceDownloadProgressEvent watchFaceDownloadProgressEvent = (WatchFaceDownloadProgressEvent) messageEvent;
                if (watchFaceDownloadProgressEvent.getProgressValue() == 100) {
                    getWatchFaceViewModel().getMarketListBackup().clear();
                }
                getWatchFaceViewModel().getMarketWatchFace();
                XLog.i("刷新表盘:" + watchFaceDownloadProgressEvent.getProgressValue());
                return;
            }
            if (messageEvent instanceof UnbindDeviceEvent) {
                getWatchFaceViewModel().getWatchList().clear();
                getWatchFaceViewModel().getMarketList().clear();
                DeviceWatchFaceListAdapter deviceWatchFaceListAdapter6 = this.deviceAdapter;
                if (deviceWatchFaceListAdapter6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceAdapter");
                    deviceWatchFaceListAdapter6 = null;
                }
                deviceWatchFaceListAdapter6.notifyDataSetChanged();
                MarketWatchFaceListAdapter marketWatchFaceListAdapter7 = this.marketAdapter;
                if (marketWatchFaceListAdapter7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("marketAdapter");
                } else {
                    adapter = marketWatchFaceListAdapter7;
                }
                adapter.notifyDataSetChanged();
                XLog.i("---UnbindDeviceEvent------");
            }
        } catch (Exception unused2) {
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getWatchFaceViewModel().initCallback();
        getWatchFaceViewModel().checkCustomizeWatchFace();
    }
}
