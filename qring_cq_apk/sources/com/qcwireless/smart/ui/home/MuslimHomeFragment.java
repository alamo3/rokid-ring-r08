package com.qcwireless.smart.ui.home;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.FileProvider;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.MuslimCountDownEvent;
import com.qcwireless.smart.base.event.MuslimPraiseCountRefreshEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.FragmentHomeMuslimBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.MyRecycleView;
import com.qcwireless.smart.ui.home.MuslimHomeFragment;
import com.qcwireless.smart.ui.home.healthy.adapter.MuslimHomeAdapter;
import com.qcwireless.smart.ui.home.healthy.bean.LastMuslimItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastMuslimV2Item;
import com.qcwireless.smart.ui.home.healthy.bean.LastQiblaDirectionItem;
import com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel;
import com.qcwireless.smart.ui.home.muslim.MuslimActivity;
import com.qcwireless.smart.ui.home.muslim.MuslimDetailActivity;
import com.qcwireless.smart.ui.home.muslim.MuslimMoreActivity;
import com.qcwireless.smart.ui.home.muslim.PrayDirectionActivity;
import com.qcwireless.smart.ui.home.muslim.bean.MuslimTimeCalcSuccessEvent;
import com.qcwireless.smart.ui.home.muslim.bean.PhoneAngleEvent;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/qcwireless/smart/ui/home/MuslimHomeFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "", "observe", "refreshList", "Landroidx/core/widget/NestedScrollView;", "nestedScrollView", "Landroid/graphics/Bitmap;", "takeScreenshot", "(Landroidx/core/widget/NestedScrollView;)Landroid/graphics/Bitmap;", "screenshot", "", "saveScreenshotToStorage", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "imagePath", "shareImage", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel;", "a", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/home/healthy/adapter/MuslimHomeAdapter;", "b", "Lcom/qcwireless/smart/ui/home/healthy/adapter/MuslimHomeAdapter;", "healthyAdapter", "Lcom/qcwireless/smart/databinding/FragmentHomeMuslimBinding;", "c", "Lcom/qcwireless/smart/databinding/FragmentHomeMuslimBinding;", "binding", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMuslimHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimHomeFragment.kt\ncom/qcwireless/smart/ui/home/MuslimHomeFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,292:1\n54#2,3:293\n1872#3,3:296\n1872#3,3:299\n1872#3,3:302\n1872#3,3:305\n29#4,9:308\n38#4,2:318\n86#4,38:320\n40#4:358\n29#4,9:359\n38#4,2:369\n86#4,38:371\n40#4:409\n29#4,9:410\n38#4,2:420\n86#4,38:422\n40#4:460\n29#4,9:461\n38#4,2:471\n86#4,38:473\n40#4:511\n1#5:317\n1#5:368\n1#5:419\n1#5:470\n*S KotlinDebug\n*F\n+ 1 MuslimHomeFragment.kt\ncom/qcwireless/smart/ui/home/MuslimHomeFragment\n*L\n54#1:293,3\n144#1:296,3\n162#1:299,3\n176#1:302,3\n196#1:305,3\n92#1:308,9\n92#1:318,2\n92#1:320,38\n92#1:358\n116#1:359,9\n116#1:369,2\n116#1:371,38\n116#1:409\n120#1:410,9\n120#1:420,2\n120#1:422,38\n120#1:460\n124#1:461,9\n124#1:471,2\n124#1:473,38\n124#1:511\n92#1:317\n116#1:368\n120#1:419\n124#1:470\n*E\n"})
public final class MuslimHomeFragment extends BaseFragment {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public MuslimHomeAdapter healthyAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public FragmentHomeMuslimBinding binding;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/MuslimHomeFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/MuslimHomeFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MuslimHomeFragment newInstance() {
            return new MuslimHomeFragment();
        }

        private Companion() {
        }
    }

    public MuslimHomeFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<HealthyViewModel>() { // from class: com.qcwireless.smart.ui.home.MuslimHomeFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HealthyViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(HealthyViewModel.class), qualifier, b);
            }
        });
    }

    private final HealthyViewModel getViewModel() {
        return (HealthyViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$1(MuslimHomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentHomeMuslimBinding fragmentHomeMuslimBinding = this$0.binding;
        if (fragmentHomeMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHomeMuslimBinding = null;
        }
        NestedScrollView healthyCardNet = fragmentHomeMuslimBinding.d;
        Intrinsics.checkNotNullExpressionValue(healthyCardNet, "healthyCardNet");
        this$0.shareImage(this$0.saveScreenshotToStorage(this$0.takeScreenshot(healthyCardNet)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2(MuslimHomeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) MuslimMoreActivity.class);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$4$lambda$3(MuslimHomeFragment this$0, FragmentHomeMuslimBinding this_run, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(it, "it");
        if (BleOperateManager.getInstance().isConnected()) {
            this$0.refreshList();
            return;
        }
        String string = this$0.getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        this_run.g.finishRefresh(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5(MuslimHomeFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        if (i == 0) {
            FragmentActivity activity2 = this$0.getActivity();
            if (activity2 != null) {
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(activity2, (Class<?>) MuslimActivity.class);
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
                return;
            }
            return;
        }
        if (i != 1) {
            if (i == 2 && (activity = this$0.getActivity()) != null) {
                ArrayList<Pair> arrayList2 = new ArrayList();
                Intent intent2 = new Intent(activity, (Class<?>) MuslimDetailActivity.class);
                for (Pair pair2 : arrayList2) {
                    if (pair2 != null) {
                        String str2 = (String) pair2.getFirst();
                        Object second2 = pair2.getSecond();
                        if (second2 instanceof Integer) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).intValue()), "putExtra(...)");
                        } else if (second2 instanceof Byte) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).byteValue()), "putExtra(...)");
                        } else if (second2 instanceof Character) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Character) second2).charValue()), "putExtra(...)");
                        } else if (second2 instanceof Short) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).shortValue()), "putExtra(...)");
                        } else if (second2 instanceof Boolean) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Boolean) second2).booleanValue()), "putExtra(...)");
                        } else if (second2 instanceof Long) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).longValue()), "putExtra(...)");
                        } else if (second2 instanceof Float) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).floatValue()), "putExtra(...)");
                        } else if (second2 instanceof Double) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).doubleValue()), "putExtra(...)");
                        } else if (second2 instanceof String) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (String) second2), "putExtra(...)");
                        } else if (second2 instanceof CharSequence) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (CharSequence) second2), "putExtra(...)");
                        } else if (second2 instanceof Parcelable) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                        } else if (second2 instanceof Object[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                        } else if (second2 instanceof ArrayList) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                        } else if (second2 instanceof Serializable) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                        } else if (second2 instanceof boolean[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (boolean[]) second2), "putExtra(...)");
                        } else if (second2 instanceof byte[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (byte[]) second2), "putExtra(...)");
                        } else if (second2 instanceof short[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (short[]) second2), "putExtra(...)");
                        } else if (second2 instanceof char[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (char[]) second2), "putExtra(...)");
                        } else if (second2 instanceof int[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (int[]) second2), "putExtra(...)");
                        } else if (second2 instanceof long[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (long[]) second2), "putExtra(...)");
                        } else if (second2 instanceof float[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (float[]) second2), "putExtra(...)");
                        } else if (second2 instanceof double[]) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (double[]) second2), "putExtra(...)");
                        } else if (second2 instanceof Bundle) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Bundle) second2), "putExtra(...)");
                        } else if (second2 instanceof Intent) {
                            Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                        } else {
                            Unit unit2 = Unit.a;
                        }
                    }
                }
                this$0.startActivity(intent2);
                return;
            }
            return;
        }
        FragmentActivity activity3 = this$0.getActivity();
        if (activity3 != null) {
            ArrayList<Pair> arrayList3 = new ArrayList();
            Intent intent3 = new Intent(activity3, (Class<?>) PrayDirectionActivity.class);
            for (Pair pair3 : arrayList3) {
                if (pair3 != null) {
                    String str3 = (String) pair3.getFirst();
                    Object second3 = pair3.getSecond();
                    if (second3 instanceof Integer) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).intValue()), "putExtra(...)");
                    } else if (second3 instanceof Byte) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).byteValue()), "putExtra(...)");
                    } else if (second3 instanceof Character) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Character) second3).charValue()), "putExtra(...)");
                    } else if (second3 instanceof Short) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).shortValue()), "putExtra(...)");
                    } else if (second3 instanceof Boolean) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Boolean) second3).booleanValue()), "putExtra(...)");
                    } else if (second3 instanceof Long) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).longValue()), "putExtra(...)");
                    } else if (second3 instanceof Float) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).floatValue()), "putExtra(...)");
                    } else if (second3 instanceof Double) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, ((Number) second3).doubleValue()), "putExtra(...)");
                    } else if (second3 instanceof String) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (String) second3), "putExtra(...)");
                    } else if (second3 instanceof CharSequence) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (CharSequence) second3), "putExtra(...)");
                    } else if (second3 instanceof Parcelable) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Parcelable) second3), "putExtra(...)");
                    } else if (second3 instanceof Object[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Serializable) second3), "putExtra(...)");
                    } else if (second3 instanceof ArrayList) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Serializable) second3), "putExtra(...)");
                    } else if (second3 instanceof Serializable) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Serializable) second3), "putExtra(...)");
                    } else if (second3 instanceof boolean[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (boolean[]) second3), "putExtra(...)");
                    } else if (second3 instanceof byte[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (byte[]) second3), "putExtra(...)");
                    } else if (second3 instanceof short[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (short[]) second3), "putExtra(...)");
                    } else if (second3 instanceof char[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (char[]) second3), "putExtra(...)");
                    } else if (second3 instanceof int[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (int[]) second3), "putExtra(...)");
                    } else if (second3 instanceof long[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (long[]) second3), "putExtra(...)");
                    } else if (second3 instanceof float[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (float[]) second3), "putExtra(...)");
                    } else if (second3 instanceof double[]) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (double[]) second3), "putExtra(...)");
                    } else if (second3 instanceof Bundle) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Bundle) second3), "putExtra(...)");
                    } else if (second3 instanceof Intent) {
                        Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str3, (Parcelable) second3), "putExtra(...)");
                    } else {
                        Unit unit3 = Unit.a;
                    }
                }
            }
            this$0.startActivity(intent3);
        }
    }

    private final void observe() {
        getViewModel();
    }

    private final void refreshList() {
        ArrayList arrayList = new ArrayList();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getDeviceSupportMuslim()) {
            arrayList.add(new LastMuslimItem());
        }
        if (companion.getInstance().getSupportWorship()) {
            arrayList.add(new LastQiblaDirectionItem());
            arrayList.add(new LastMuslimV2Item());
        }
        MuslimHomeAdapter muslimHomeAdapter = this.healthyAdapter;
        FragmentHomeMuslimBinding fragmentHomeMuslimBinding = null;
        if (muslimHomeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            muslimHomeAdapter = null;
        }
        muslimHomeAdapter.setList(arrayList);
        FragmentHomeMuslimBinding fragmentHomeMuslimBinding2 = this.binding;
        if (fragmentHomeMuslimBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentHomeMuslimBinding = fragmentHomeMuslimBinding2;
        }
        fragmentHomeMuslimBinding.g.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.g6.a
            @Override // java.lang.Runnable
            public final void run() {
                MuslimHomeFragment.refreshList$lambda$10(this.a);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshList$lambda$10(MuslimHomeFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentHomeMuslimBinding fragmentHomeMuslimBinding = this$0.binding;
        if (fragmentHomeMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHomeMuslimBinding = null;
        }
        fragmentHomeMuslimBinding.g.finishRefresh();
    }

    private final String saveScreenshotToStorage(Bitmap screenshot) {
        FileUtils fileUtils = FileUtils.a;
        File file = new File(fileUtils.getGuideDirFile().getAbsoluteFile(), new DateUtil().getUnixTimestamp() + "screenshot.png");
        String absolutePath = fileUtils.getGuideDirFile().getAbsoluteFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        fileUtils.createDirs(absolutePath);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            screenshot.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        String absolutePath2 = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        return absolutePath2;
    }

    private final void shareImage(String imagePath) {
        Uri uriForFile = FileProvider.getUriForFile(getActivity(), getActivity().getPackageName() + ".imagePicker.provider", new File(imagePath));
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        startActivity(Intent.createChooser(intent, "分享截图到"));
    }

    private final Bitmap takeScreenshot(NestedScrollView nestedScrollView) {
        int childCount = nestedScrollView.getChildCount();
        int height = 0;
        for (int i = 0; i < childCount; i++) {
            height += nestedScrollView.getChildAt(i).getHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(nestedScrollView.getWidth(), height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(0, 0, nestedScrollView.getWidth(), height);
        Paint paint = new Paint();
        paint.setColor(SkinCompatResources.getColor(getActivity(), R.color.color_F9F9F9));
        canvas.drawRect(rect, paint);
        nestedScrollView.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        MuslimHomeAdapter muslimHomeAdapter;
        super.loadDataOnce();
        this.healthyAdapter = new MuslimHomeAdapter(getActivity());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 1);
        MuslimHomeAdapter muslimHomeAdapter2 = null;
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.recycleview_muslim_header, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.image_share);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.image_more);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.g6.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimHomeFragment.loadDataOnce$lambda$1(this.a, view);
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.g6.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimHomeFragment.loadDataOnce$lambda$2(this.a, view);
            }
        });
        MuslimHomeAdapter muslimHomeAdapter3 = this.healthyAdapter;
        if (muslimHomeAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            muslimHomeAdapter = null;
        } else {
            muslimHomeAdapter = muslimHomeAdapter3;
        }
        Intrinsics.checkNotNull(viewInflate);
        BaseQuickAdapter.addHeaderView$default(muslimHomeAdapter, viewInflate, 0, 0, 6, null);
        final FragmentHomeMuslimBinding fragmentHomeMuslimBinding = this.binding;
        if (fragmentHomeMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHomeMuslimBinding = null;
        }
        fragmentHomeMuslimBinding.e.setLayoutManager(gridLayoutManager);
        MyRecycleView myRecycleView = fragmentHomeMuslimBinding.e;
        MuslimHomeAdapter muslimHomeAdapter4 = this.healthyAdapter;
        if (muslimHomeAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
            muslimHomeAdapter4 = null;
        }
        myRecycleView.setAdapter(muslimHomeAdapter4);
        fragmentHomeMuslimBinding.g.setOnRefreshListener(new OnRefreshListener() { // from class: com.realsil.sdk.bbpro.g6.d
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                MuslimHomeFragment.loadDataOnce$lambda$4$lambda$3(this.a, fragmentHomeMuslimBinding, refreshLayout);
            }
        });
        MuslimHomeAdapter muslimHomeAdapter5 = this.healthyAdapter;
        if (muslimHomeAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
        } else {
            muslimHomeAdapter2 = muslimHomeAdapter5;
        }
        muslimHomeAdapter2.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.g6.e
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MuslimHomeFragment.loadDataOnce$lambda$5(this.a, baseQuickAdapter, view, i);
            }
        });
        observe();
        refreshList();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentHomeMuslimBinding fragmentHomeMuslimBindingInflate = FragmentHomeMuslimBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentHomeMuslimBindingInflate, "inflate(...)");
        this.binding = fragmentHomeMuslimBindingInflate;
        EventBus.getDefault().register(this);
        FragmentHomeMuslimBinding fragmentHomeMuslimBinding = this.binding;
        if (fragmentHomeMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHomeMuslimBinding = null;
        }
        return fragmentHomeMuslimBinding.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        int i = 0;
        MuslimHomeAdapter muslimHomeAdapter = null;
        if (messageEvent instanceof MuslimPraiseCountRefreshEvent) {
            MuslimHomeAdapter muslimHomeAdapter2 = this.healthyAdapter;
            if (muslimHomeAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                muslimHomeAdapter2 = null;
            }
            int i2 = -1;
            for (Object obj : muslimHomeAdapter2.getData()) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (((MultiItemEntity) obj) instanceof LastMuslimItem) {
                    i2 = i;
                }
                i = i3;
            }
            if (i2 != -1) {
                MuslimPraiseCountRefreshEvent muslimPraiseCountRefreshEvent = (MuslimPraiseCountRefreshEvent) messageEvent;
                if (muslimPraiseCountRefreshEvent.getNeedRefreshItem()) {
                    MuslimHomeAdapter muslimHomeAdapter3 = this.healthyAdapter;
                    if (muslimHomeAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                    } else {
                        muslimHomeAdapter = muslimHomeAdapter3;
                    }
                    muslimHomeAdapter.notifyItemChanged(i2 + 1);
                    return;
                }
                MuslimHomeAdapter muslimHomeAdapter4 = this.healthyAdapter;
                if (muslimHomeAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                } else {
                    muslimHomeAdapter = muslimHomeAdapter4;
                }
                muslimHomeAdapter.updateMuslimCount(muslimPraiseCountRefreshEvent.getCount(), true);
                return;
            }
            return;
        }
        if (messageEvent instanceof MuslimCountDownEvent) {
            MuslimHomeAdapter muslimHomeAdapter5 = this.healthyAdapter;
            if (muslimHomeAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                muslimHomeAdapter5 = null;
            }
            muslimHomeAdapter5.setCurrentMuslimTimeOffsetTime(((MuslimCountDownEvent) messageEvent).getTime());
            MuslimHomeAdapter muslimHomeAdapter6 = this.healthyAdapter;
            if (muslimHomeAdapter6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                muslimHomeAdapter6 = null;
            }
            int i4 = -1;
            for (Object obj2 : muslimHomeAdapter6.getData()) {
                int i5 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (((MultiItemEntity) obj2) instanceof LastMuslimV2Item) {
                    i4 = i;
                }
                i = i5;
            }
            if (i4 != -1) {
                MuslimHomeAdapter muslimHomeAdapter7 = this.healthyAdapter;
                if (muslimHomeAdapter7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                } else {
                    muslimHomeAdapter = muslimHomeAdapter7;
                }
                muslimHomeAdapter.notifyItemChanged(i4 + 1, "muslimV2Time");
                return;
            }
            return;
        }
        if (messageEvent instanceof PhoneAngleEvent) {
            MuslimHomeAdapter muslimHomeAdapter8 = this.healthyAdapter;
            if (muslimHomeAdapter8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                muslimHomeAdapter8 = null;
            }
            int i6 = -1;
            for (Object obj3 : muslimHomeAdapter8.getData()) {
                int i7 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                MultiItemEntity multiItemEntity = (MultiItemEntity) obj3;
                if (multiItemEntity instanceof LastQiblaDirectionItem) {
                    PhoneAngleEvent phoneAngleEvent = (PhoneAngleEvent) messageEvent;
                    if (phoneAngleEvent.getIsPhoneAngle()) {
                        ((LastQiblaDirectionItem) multiItemEntity).setNormalizedAzimuth(phoneAngleEvent.getAngle());
                    } else {
                        ((LastQiblaDirectionItem) multiItemEntity).setQiblaAngle(phoneAngleEvent.getAngle());
                    }
                    i6 = i;
                }
                i = i7;
            }
            if (i6 != -1) {
                MuslimHomeAdapter muslimHomeAdapter9 = this.healthyAdapter;
                if (muslimHomeAdapter9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                } else {
                    muslimHomeAdapter = muslimHomeAdapter9;
                }
                muslimHomeAdapter.notifyItemChanged(i6 + 1, "muslimAngle");
                return;
            }
            return;
        }
        if (!(messageEvent instanceof MuslimTimeCalcSuccessEvent)) {
            if (messageEvent instanceof BluetoothEvent) {
                ((BluetoothEvent) messageEvent).getConnect();
                return;
            }
            return;
        }
        MuslimHomeAdapter muslimHomeAdapter10 = this.healthyAdapter;
        if (muslimHomeAdapter10 != null) {
            if (muslimHomeAdapter10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                muslimHomeAdapter10 = null;
            }
            int i8 = -1;
            for (Object obj4 : muslimHomeAdapter10.getData()) {
                int i9 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (((MultiItemEntity) obj4) instanceof LastMuslimV2Item) {
                    i8 = i;
                }
                i = i9;
            }
            if (i8 != -1) {
                MuslimHomeAdapter muslimHomeAdapter11 = this.healthyAdapter;
                if (muslimHomeAdapter11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("healthyAdapter");
                } else {
                    muslimHomeAdapter = muslimHomeAdapter11;
                }
                muslimHomeAdapter.notifyItemChanged(i8 + 1);
            }
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        refreshList();
    }
}
