package com.qcwireless.smart.ui.home.muslim.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.RequiresPermission;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.XLog;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.time.Interval;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.FragmentMuslimDetailBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.ext.NumberExt;
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.home.muslim.MuslimDetailActivity;
import com.qcwireless.smart.ui.home.muslim.MuslimTimerSettingActivity;
import com.qcwireless.smart.ui.home.muslim.adapter.WorshipTimeAdapter;
import com.qcwireless.smart.ui.home.muslim.bean.RefreshWorshipTimeEvent;
import com.qcwireless.smart.ui.home.muslim.fragment.MuslimDetailFragment;
import com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 V2\u00020\u0001:\u0003WXYB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u001d\u0010\u000f\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0003J\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\bH\u0007¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010\u0003R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R$\u0010G\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR \u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0Q0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006Z"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/fragment/MuslimDetailFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "", "countDownTime", "", "isStop", "", "startMuslimRemind", "(IZ)V", "getLocationByGoogle", "", "", "permissions", "showPermissionWarmingDialog", "(Ljava/util/List;)V", "observer", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationClient", "requestNewLocationData", "(Lcom/google/android/gms/location/FusedLocationProviderClient;)V", "", "latitude", "longitude", "locationCallback", "(DD)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/qcwireless/smart/ui/home/muslim/bean/RefreshWorshipTimeEvent;", "event", "onModifyWorshipTime", "(Lcom/qcwireless/smart/ui/home/muslim/bean/RefreshWorshipTimeEvent;)V", "checkLocationPermission", "onDestroy", "getMuslimLocation", "reqSystemLocation", "loadDataOnce", "onResume", "Lcom/qcwireless/smart/databinding/FragmentMuslimDetailBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentMuslimDetailBinding;", "binding", "Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "b", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "mViewModel", "Lcom/qcwireless/smart/ui/home/muslim/adapter/WorshipTimeAdapter;", "c", "Lcom/qcwireless/smart/ui/home/muslim/adapter/WorshipTimeAdapter;", "mAdapter", "Lcom/oudmon/qc_utils/date/DateUtil;", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "Lcom/baidu/location/LocationClient;", "e", "Lcom/baidu/location/LocationClient;", "getMLocationClient", "()Lcom/baidu/location/LocationClient;", "setMLocationClient", "(Lcom/baidu/location/LocationClient;)V", "mLocationClient", "Lcom/qcwireless/smart/ui/home/muslim/fragment/MuslimDetailFragment$MyLocationListener;", "f", "Lcom/qcwireless/smart/ui/home/muslim/fragment/MuslimDetailFragment$MyLocationListener;", "mLocationListener", "Lcom/qcwireless/smart/base/utils/time/Interval;", "g", "Lcom/qcwireless/smart/base/utils/time/Interval;", "intervalMuslimRemind", "Landroidx/lifecycle/Observer;", "", "Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;", "h", "Landroidx/lifecycle/Observer;", "observerWorshipTimes", "i", "Companion", "MuslimLocationCallBack", "MyLocationListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMuslimDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimDetailFragment.kt\ncom/qcwireless/smart/ui/home/muslim/fragment/MuslimDetailFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,557:1\n54#2,3:558\n29#3,9:561\n38#3,2:571\n86#3,38:573\n40#3:611\n1#4:570\n*S KotlinDebug\n*F\n+ 1 MuslimDetailFragment.kt\ncom/qcwireless/smart/ui/home/muslim/fragment/MuslimDetailFragment\n*L\n66#1:558,3\n520#1:561,9\n520#1:571,2\n520#1:573,38\n520#1:611\n520#1:570\n*E\n"})
public final class MuslimDetailFragment extends BaseFragment {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentMuslimDetailBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy mViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public WorshipTimeAdapter mAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil date;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public LocationClient mLocationClient;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public MyLocationListener mLocationListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Interval intervalMuslimRemind;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Observer observerWorshipTimes;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/fragment/MuslimDetailFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/muslim/fragment/MuslimDetailFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MuslimDetailFragment newInstance() {
            return new MuslimDetailFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/fragment/MuslimDetailFragment$MuslimLocationCallBack;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/home/muslim/fragment/MuslimDetailFragment;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MuslimLocationCallBack implements OnPermissionCallback {
        public MuslimLocationCallBack() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            XLog.i(permissions);
            XLog.i(Boolean.valueOf(never));
            if (never) {
                try {
                    MuslimDetailFragment.this.showPermissionWarmingDialog(permissions);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            XLog.i("有权限，直接请求朝拜定位信息！");
            MuslimDetailFragment.this.getMuslimLocation();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/fragment/MuslimDetailFragment$MyLocationListener;", "Lcom/baidu/location/BDAbstractLocationListener;", "Ljava/lang/ref/WeakReference;", "Lcom/qcwireless/smart/ui/home/muslim/fragment/MuslimDetailFragment;", "fragment", "<init>", "(Ljava/lang/ref/WeakReference;)V", "Lcom/baidu/location/BDLocation;", "location", "", "onReceiveLocation", "(Lcom/baidu/location/BDLocation;)V", "b", "Ljava/lang/ref/WeakReference;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class MyLocationListener extends BDAbstractLocationListener {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final WeakReference fragment;

        public MyLocationListener(@NotNull WeakReference<MuslimDetailFragment> fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.fragment = fragment;
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(@Nullable BDLocation location) {
            if (location == null) {
                MuslimDetailFragment muslimDetailFragment = (MuslimDetailFragment) this.fragment.get();
                if (muslimDetailFragment != null) {
                    muslimDetailFragment.getLocationByGoogle();
                    return;
                }
                return;
            }
            location.getLocType();
            if (location.getLatitude() == Double.MIN_VALUE) {
                MuslimDetailFragment muslimDetailFragment2 = (MuslimDetailFragment) this.fragment.get();
                if (muslimDetailFragment2 != null) {
                    muslimDetailFragment2.getLocationByGoogle();
                }
            } else {
                MuslimDetailFragment muslimDetailFragment3 = (MuslimDetailFragment) this.fragment.get();
                if (muslimDetailFragment3 != null) {
                    muslimDetailFragment3.locationCallback(location.getLatitude(), location.getLongitude());
                }
                UserConfig.Companion companion = UserConfig.INSTANCE;
                companion.getInstance().setLastPrayLocation(location.getLatitude() + "," + location.getLongitude());
                companion.getInstance().save();
            }
            XLog.e("baidu location:" + location.getLocType() + location.getLatitude() + "---" + location.getLongitude() + "---" + location.getCity());
        }
    }

    public MuslimDetailFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<MuslimViewModel>() { // from class: com.qcwireless.smart.ui.home.muslim.fragment.MuslimDetailFragment$special$$inlined$viewModel$default$1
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
        this.date = new DateUtil();
        this.observerWorshipTimes = new Observer() { // from class: com.realsil.sdk.bbpro.u6.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MuslimDetailFragment.observerWorshipTimes$lambda$4(this.a, (List) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getLocationByGoogle() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNull(contextRequireContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient((Activity) contextRequireContext);
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            XLog.i("没有权限");
            return;
        }
        try {
            Task<Location> lastLocation = fusedLocationProviderClient.getLastLocation();
            final Function1<Location, Unit> function1 = new Function1<Location, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.fragment.MuslimDetailFragment.getLocationByGoogle.1

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.fragment.MuslimDetailFragment$getLocationByGoogle$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.fragment.MuslimDetailFragment$getLocationByGoogle$1$1", f = "MuslimDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                public static final class C03081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ Location $location;
                    int label;
                    final /* synthetic */ MuslimDetailFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03081(MuslimDetailFragment muslimDetailFragment, Location location, Continuation<? super C03081> continuation) {
                        super(2, continuation);
                        this.this$0 = muslimDetailFragment;
                        this.$location = location;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C03081(this.this$0, this.$location, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.locationCallback(this.$location.getLatitude(), this.$location.getLongitude());
                        return Unit.a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((C03081) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Location location) {
                    invoke2(location);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Location location) {
                    if (location != null) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C03081(MuslimDetailFragment.this, location, null), 3, null);
                        return;
                    }
                    String lastPrayLocation = UserConfig.INSTANCE.getInstance().getLastPrayLocation();
                    if (lastPrayLocation.length() <= 0 || !StringsKt.contains$default((CharSequence) lastPrayLocation, (CharSequence) ",", false, 2, (Object) null)) {
                        MuslimDetailFragment.this.requestNewLocationData(fusedLocationProviderClient);
                        return;
                    }
                    XLog.i("获取缓存的定位信息");
                    List listSplit$default = StringsKt.split$default((CharSequence) lastPrayLocation, new String[]{","}, false, 0, 6, (Object) null);
                    MuslimDetailFragment.this.locationCallback(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)));
                }
            };
            lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.realsil.sdk.bbpro.u6.e
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    MuslimDetailFragment.getLocationByGoogle$lambda$1(function1, obj);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLocationByGoogle$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MuslimViewModel getMViewModel() {
        return (MuslimViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$13$lambda$11(MuslimDetailFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        Pair pair = new Pair("index_timer", Integer.valueOf(i));
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            arrayList.add(pair);
            Intent intent = new Intent(activity, (Class<?>) MuslimTimerSettingActivity.class);
            for (Pair pair2 : arrayList) {
                if (pair2 != null) {
                    String str = (String) pair2.getFirst();
                    Object second = pair2.getSecond();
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
    public static final void loadDataOnce$lambda$13$lambda$12(MuslimDetailFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.muslim.MuslimDetailActivity");
        ((MuslimDetailActivity) activity).doCalendar(this$0.date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void locationCallback(double latitude, double longitude) {
        MuslimViewModel.calculateWorshipTime$default(getMViewModel(), latitude, longitude, false, 4, null);
    }

    @SuppressLint({"SetTextI18n"})
    private final void observer() {
        final MuslimViewModel mViewModel = getMViewModel();
        MutableLiveData<Boolean> noWorshipTimesLD = mViewModel.getNoWorshipTimesLD();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.fragment.MuslimDetailFragment$observer$1$1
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
                this.this$0.checkLocationPermission();
            }
        };
        noWorshipTimesLD.observe(viewLifecycleOwner, new Observer() { // from class: com.realsil.sdk.bbpro.u6.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MuslimDetailFragment.observer$lambda$7$lambda$5(function1, obj);
            }
        });
        MutableLiveData<Boolean> worshipTimeCalculateSuccessLD = mViewModel.getWorshipTimeCalculateSuccessLD();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.fragment.MuslimDetailFragment$observer$1$2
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
                mViewModel.queryAllWorshipTimesHasData();
            }
        };
        worshipTimeCalculateSuccessLD.observe(viewLifecycleOwner2, new Observer() { // from class: com.realsil.sdk.bbpro.u6.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MuslimDetailFragment.observer$lambda$7$lambda$6(function12, obj);
            }
        });
        mViewModel.getWorshipTimesLD().observeForever(this.observerWorshipTimes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$7$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$7$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observerWorshipTimes$lambda$4(MuslimDetailFragment this$0, List list) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i("同步设置时间点：worshipTimesLD");
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        int i3 = calendar.get(13);
        int i4 = (i * 60) + i2;
        Iterator it = list.iterator();
        int i5 = -1;
        while (it.hasNext()) {
            i5++;
            if (i4 < ((WorshipTimeEntity) it.next()).getWorshipTime() + (r5.getOffsetTime() - 100)) {
                break;
            }
        }
        if (i5 != -1) {
            if (i5 >= list.size()) {
                i5 = 0;
            }
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{this$0.getString(R.string.qc_muslim_worship_1), this$0.getString(R.string.qc_muslim_worship_2), this$0.getString(R.string.qc_muslim_worship_3), this$0.getString(R.string.qc_muslim_worship_4), this$0.getString(R.string.qc_muslim_worship_5), this$0.getString(R.string.qc_muslim_worship_6)});
            int worshipTime = ((WorshipTimeEntity) list.get(i5)).getWorshipTime() + (r5.getOffsetTime() - 100);
            int i6 = worshipTime / 60;
            int i7 = worshipTime % 60;
            FragmentMuslimDetailBinding fragmentMuslimDetailBinding = this$0.binding;
            WorshipTimeAdapter worshipTimeAdapter = null;
            if (fragmentMuslimDetailBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMuslimDetailBinding = null;
            }
            TextView textView = fragmentMuslimDetailBinding.f;
            NumberExt numberExt = NumberExt.a;
            textView.setText(numberExt.toTwoDigits(i6) + ":" + numberExt.toTwoDigits(i7));
            FragmentMuslimDetailBinding fragmentMuslimDetailBinding2 = this$0.binding;
            if (fragmentMuslimDetailBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMuslimDetailBinding2 = null;
            }
            fragmentMuslimDetailBinding2.e.setText((CharSequence) listListOf.get(i5));
            int i8 = (worshipTime * 60) - ((i4 * 60) + i3);
            boolean z = i8 > 0;
            int iAbs = Math.abs(i8);
            int i9 = iAbs / 3600;
            int i10 = iAbs - (i9 * 3600);
            int i11 = i10 / 60;
            int i12 = i10 - (i11 * 60);
            if (z) {
                FragmentMuslimDetailBinding fragmentMuslimDetailBinding3 = this$0.binding;
                if (fragmentMuslimDetailBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMuslimDetailBinding3 = null;
                }
                fragmentMuslimDetailBinding3.g.setText("-" + numberExt.toTwoDigits(i9) + ":" + numberExt.toTwoDigits(i11) + ":" + numberExt.toTwoDigits(i12));
            } else {
                FragmentMuslimDetailBinding fragmentMuslimDetailBinding4 = this$0.binding;
                if (fragmentMuslimDetailBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMuslimDetailBinding4 = null;
                }
                fragmentMuslimDetailBinding4.g.setText(Marker.ANY_NON_NULL_MARKER + numberExt.toTwoDigits(i9) + ":" + numberExt.toTwoDigits(i11) + ":" + numberExt.toTwoDigits(i12));
            }
            if (z) {
                this$0.startMuslimRemind(iAbs, false);
            }
            ((WorshipTimeEntity) list.get(i5)).setSelected(true);
            WorshipTimeAdapter worshipTimeAdapter2 = this$0.mAdapter;
            if (worshipTimeAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                worshipTimeAdapter = worshipTimeAdapter2;
            }
            worshipTimeAdapter.setList(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reqSystemLocation$lambda$10(MuslimDetailFragment this$0, Location location) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(location, "location");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new MuslimDetailFragment$reqSystemLocation$2$1(this$0, location, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reqSystemLocation$lambda$9(MuslimDetailFragment this$0, Location location) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(location, "location");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new MuslimDetailFragment$reqSystemLocation$1$1(this$0, location, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestNewLocationData(final FusedLocationProviderClient fusedLocationClient) {
        LocationRequest locationRequestCreate = LocationRequest.create();
        locationRequestCreate.setPriority(100);
        locationRequestCreate.setInterval(10000L);
        locationRequestCreate.setFastestInterval(DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
        locationRequestCreate.setNumUpdates(1);
        Intrinsics.checkNotNullExpressionValue(locationRequestCreate, "apply(...)");
        try {
            fusedLocationClient.requestLocationUpdates(locationRequestCreate, new LocationCallback() { // from class: com.qcwireless.smart.ui.home.muslim.fragment.MuslimDetailFragment.requestNewLocationData.1
                @Override // com.google.android.gms.location.LocationCallback
                public void onLocationResult(@NotNull LocationResult locationResult) {
                    Intrinsics.checkNotNullParameter(locationResult, "locationResult");
                    Location lastLocation = locationResult.getLastLocation();
                    Double dValueOf = lastLocation != null ? Double.valueOf(lastLocation.getLatitude()) : null;
                    Double dValueOf2 = lastLocation != null ? Double.valueOf(lastLocation.getLongitude()) : null;
                    XLog.d("Location", "New Latitude: " + dValueOf + ", Longitude: " + dValueOf2);
                    fusedLocationClient.removeLocationUpdates(this);
                    if (lastLocation == null) {
                        String lastPrayLocation = UserConfig.INSTANCE.getInstance().getLastPrayLocation();
                        if (lastPrayLocation.length() <= 0 || !StringsKt.contains$default((CharSequence) lastPrayLocation, (CharSequence) ",", false, 2, (Object) null)) {
                            this.reqSystemLocation();
                            return;
                        }
                        XLog.i("获取缓存的定位信息");
                        List listSplit$default = StringsKt.split$default((CharSequence) lastPrayLocation, new String[]{","}, false, 0, 6, (Object) null);
                        this.locationCallback(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)));
                        return;
                    }
                    XLog.i("保存缓存的定位信息");
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    companion.getInstance().setLastPrayLocation(dValueOf + "," + dValueOf2);
                    companion.getInstance().save();
                }
            }, Looper.getMainLooper());
        } catch (SecurityException e) {
            XLog.e("Location", "Security Exception: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPermissionWarmingDialog(final List<String> permissions) {
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_permission_warming);
        final BottomDialog bottomDialogCreate = builder.create();
        Intrinsics.checkNotNull(bottomDialogCreate);
        bottomDialogCreate.show();
        View contentView = bottomDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        ((TextView) contentView.findViewById(R.id.tv_content)).setText(getString(R.string.qc_muslim_28));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.u6.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimDetailFragment.showPermissionWarmingDialog$lambda$2(bottomDialogCreate, this, permissions, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.u6.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimDetailFragment.showPermissionWarmingDialog$lambda$3(bottomDialogCreate, this, permissions, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionWarmingDialog$lambda$2(BottomDialog bottomDialog, MuslimDetailFragment this$0, List permissions, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNull(bottomDialog);
        bottomDialog.dismiss();
        XXPermissions.startPermissionActivity(this$0.getActivity(), (List<String>) permissions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionWarmingDialog$lambda$3(BottomDialog bottomDialog, MuslimDetailFragment this$0, List permissions, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNull(bottomDialog);
        bottomDialog.dismiss();
        XXPermissions.startPermissionActivity(this$0.getActivity(), (List<String>) permissions);
    }

    @SuppressLint({"SetTextI18n"})
    private final void startMuslimRemind(int countDownTime, boolean isStop) {
        Interval intervalFinish;
        if (isStop) {
            Interval interval = this.intervalMuslimRemind;
            if (interval != null) {
                interval.cancel();
                return;
            }
            return;
        }
        Interval interval2 = this.intervalMuslimRemind;
        if (interval2 != null) {
            interval2.cancel();
        }
        XLog.i("开始朝拜倒计时提醒：" + countDownTime);
        Interval intervalLife$default = Interval.life$default(new Interval(1L, 1L, TimeUnit.SECONDS, (long) countDownTime, 0L, 16, null), (Fragment) this, (Lifecycle.Event) null, 2, (Object) null);
        this.intervalMuslimRemind = intervalLife$default;
        if (intervalLife$default == null || (intervalFinish = intervalLife$default.subscribe(new Function2<Interval, Long, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.fragment.MuslimDetailFragment$startMuslimRemind$1$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Interval interval3, Long l) {
                invoke(interval3, l.longValue());
                return Unit.a;
            }

            public final void invoke(@NotNull Interval subscribe, long j) {
                Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
                int i = (int) j;
                boolean z = i > 0;
                int iAbs = Math.abs(i);
                int i2 = iAbs / 3600;
                int i3 = iAbs - (i2 * 3600);
                int i4 = i3 / 60;
                int i5 = i3 - (i4 * 60);
                FragmentMuslimDetailBinding fragmentMuslimDetailBinding = null;
                if (z) {
                    FragmentMuslimDetailBinding fragmentMuslimDetailBinding2 = this.this$0.binding;
                    if (fragmentMuslimDetailBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentMuslimDetailBinding = fragmentMuslimDetailBinding2;
                    }
                    TextView textView = fragmentMuslimDetailBinding.g;
                    NumberExt numberExt = NumberExt.a;
                    textView.setText("-" + numberExt.toTwoDigits(i2) + ":" + numberExt.toTwoDigits(i4) + ":" + numberExt.toTwoDigits(i5));
                    return;
                }
                FragmentMuslimDetailBinding fragmentMuslimDetailBinding3 = this.this$0.binding;
                if (fragmentMuslimDetailBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentMuslimDetailBinding = fragmentMuslimDetailBinding3;
                }
                TextView textView2 = fragmentMuslimDetailBinding.g;
                NumberExt numberExt2 = NumberExt.a;
                textView2.setText(Marker.ANY_NON_NULL_MARKER + numberExt2.toTwoDigits(i2) + ":" + numberExt2.toTwoDigits(i4) + ":" + numberExt2.toTwoDigits(i5));
            }
        }).finish(new MuslimDetailFragment$startMuslimRemind$1$2(this))) == null) {
            return;
        }
        intervalFinish.start();
    }

    public final void checkLocationPermission() {
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        PermissionUtilKt.requestLocationPermission((FragmentActivity) activity, new MuslimLocationCallBack());
    }

    @Nullable
    public final LocationClient getMLocationClient() {
        return this.mLocationClient;
    }

    public final void getMuslimLocation() {
        this.mLocationListener = new MyLocationListener(new WeakReference(this));
        if (this.mLocationClient == null) {
            this.mLocationClient = new LocationClient(requireContext().getApplicationContext());
        }
        LocationClient locationClient = this.mLocationClient;
        Intrinsics.checkNotNull(locationClient);
        locationClient.registerLocationListener(this.mLocationListener);
        LocationClientOption locationClientOption = new LocationClientOption();
        locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
        locationClientOption.setCoorType(BDLocation.BDLOCATION_COOR_TYPE_GCJ02);
        locationClientOption.setIsNeedAddress(true);
        locationClientOption.setIsNeedLocationDescribe(false);
        locationClientOption.setNeedDeviceDirect(false);
        locationClientOption.setLocationNotify(false);
        locationClientOption.setIgnoreKillProcess(true);
        locationClientOption.setIsNeedLocationDescribe(false);
        locationClientOption.setIsNeedLocationPoiList(false);
        locationClientOption.SetIgnoreCacheException(false);
        locationClientOption.setOpenGnss(true);
        locationClientOption.setIsNeedAltitude(false);
        locationClientOption.isOnceLocation = true;
        locationClientOption.autoNotifyMinTimeInterval = 60000;
        locationClientOption.timeOut = 20000;
        LocationClient locationClient2 = this.mLocationClient;
        if (locationClient2 != null) {
            Intrinsics.checkNotNull(locationClient2);
            locationClient2.setLocOption(locationClientOption);
            LocationClient locationClient3 = this.mLocationClient;
            Intrinsics.checkNotNull(locationClient3);
            locationClient3.stop();
            LocationClient locationClient4 = this.mLocationClient;
            Intrinsics.checkNotNull(locationClient4);
            locationClient4.start();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        getMViewModel().queryAllWorshipTimesAndInsert();
        final FragmentMuslimDetailBinding fragmentMuslimDetailBinding = this.binding;
        FragmentMuslimDetailBinding fragmentMuslimDetailBinding2 = null;
        if (fragmentMuslimDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMuslimDetailBinding = null;
        }
        this.mAdapter = new WorshipTimeAdapter();
        fragmentMuslimDetailBinding.d.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView = fragmentMuslimDetailBinding.d;
        WorshipTimeAdapter worshipTimeAdapter = this.mAdapter;
        if (worshipTimeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            worshipTimeAdapter = null;
        }
        recyclerView.setAdapter(worshipTimeAdapter);
        WorshipTimeAdapter worshipTimeAdapter2 = this.mAdapter;
        if (worshipTimeAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            worshipTimeAdapter2 = null;
        }
        worshipTimeAdapter2.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.u6.f
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MuslimDetailFragment.loadDataOnce$lambda$13$lambda$11(this.a, baseQuickAdapter, view, i);
            }
        });
        fragmentMuslimDetailBinding.c.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.muslim.fragment.MuslimDetailFragment$loadDataOnce$1$2
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                fragmentMuslimDetailBinding.c.setDateUtil(dateUtil);
                this.date = dateUtil;
                Activity activity = this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.muslim.MuslimDetailActivity");
                ((MuslimDetailActivity) activity).clickDate(this.date);
            }
        });
        fragmentMuslimDetailBinding.c.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.u6.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimDetailFragment.loadDataOnce$lambda$13$lambda$12(this.a, view);
            }
        });
        FragmentMuslimDetailBinding fragmentMuslimDetailBinding3 = this.binding;
        if (fragmentMuslimDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMuslimDetailBinding2 = fragmentMuslimDetailBinding3;
        }
        fragmentMuslimDetailBinding2.c.setDateUtil(this.date);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentMuslimDetailBinding fragmentMuslimDetailBindingInflate = FragmentMuslimDetailBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentMuslimDetailBindingInflate, "inflate(...)");
        this.binding = fragmentMuslimDetailBindingInflate;
        EventBus.getDefault().register(this);
        observer();
        FragmentMuslimDetailBinding fragmentMuslimDetailBinding = this.binding;
        if (fragmentMuslimDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMuslimDetailBinding = null;
        }
        return fragmentMuslimDetailBinding.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getMViewModel().getWorshipTimesLD().removeObserver(this.observerWorshipTimes);
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onModifyWorshipTime(@NotNull RefreshWorshipTimeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getIsRefreshAll()) {
            getMViewModel().queryAllWorshipTimesHasData();
        } else {
            getMViewModel().queryAllWorshipTimesHasData();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})
    public final void reqSystemLocation() {
        XLog.i("无法获取位置信息,请求系统定位");
        Object systemService = requireContext().getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager locationManager = (LocationManager) systemService;
        if (locationManager.isProviderEnabled("gps")) {
            locationManager.requestLocationUpdates("gps", DeviceOrientationRequest.OUTPUT_PERIOD_FAST, 10.0f, new LocationListener() { // from class: com.realsil.sdk.bbpro.u6.a
                @Override // android.location.LocationListener
                public final void onLocationChanged(Location location) {
                    MuslimDetailFragment.reqSystemLocation$lambda$9(this.a, location);
                }
            });
        } else {
            locationManager.requestLocationUpdates("network", DeviceOrientationRequest.OUTPUT_PERIOD_FAST, 10.0f, new LocationListener() { // from class: com.realsil.sdk.bbpro.u6.b
                @Override // android.location.LocationListener
                public final void onLocationChanged(Location location) {
                    MuslimDetailFragment.reqSystemLocation$lambda$10(this.a, location);
                }
            });
        }
    }

    public final void setMLocationClient(@Nullable LocationClient locationClient) {
        this.mLocationClient = locationClient;
    }
}
