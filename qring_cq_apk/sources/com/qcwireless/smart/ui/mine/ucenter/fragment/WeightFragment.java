package com.qcwireless.smart.ui.mine.ucenter.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.contrarywind.listener.OnItemSelectedListener;
import com.contrarywind.view.WheelView;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.ArrayWheelAdapter;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MetricUtilsKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.FragmentWeightBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.mine.goal.GoalSettingActivity;
import com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity;
import com.qcwireless.smart.ui.mine.ucenter.fragment.WeightFragment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J9\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0006\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R(\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010$R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010$R\u001c\u00105\u001a\b\u0012\u0004\u0012\u00020\u0014028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010$R\u0016\u0010:\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<¨\u0006@"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/fragment/WeightFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "", "initWeightData", "initData", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "Landroid/content/Context;", "context", "", "", "dataList", "dataList1", "", "metric", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Z)V", "", "number", "unit", "setCurrItem", "(IZ)V", "Lcom/qcwireless/smart/databinding/FragmentWeightBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentWeightBinding;", "binding", "b", "Ljava/util/List;", "getMWeightList", "()Ljava/util/List;", "setMWeightList", "(Ljava/util/List;)V", "mWeightList", "c", "getIWeightList", "setIWeightList", "iWeightList", "d", "metricList", "e", "imperialList", "Lcom/qcwireless/smart/base/dialog/adapter/ArrayWheelAdapter;", "f", "Lcom/qcwireless/smart/base/dialog/adapter/ArrayWheelAdapter;", "adapter", "g", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "h", "Z", "mOrI", "i", "I", "currNumber", "j", "lastIndex", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WeightFragment extends BaseFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentWeightBinding binding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public ArrayWheelAdapter adapter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean mOrI;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int currNumber;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List mWeightList = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List iWeightList = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List metricList = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List imperialList = new ArrayList();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List data = new ArrayList();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int lastIndex = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initData$lambda$0(WeightFragment this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(Integer.valueOf(i));
        if (i == this$0.lastIndex) {
            return;
        }
        this$0.lastIndex = i;
        if (i == 0) {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setMetric(true);
            companion.getInstance().save();
            this$0.mOrI = true;
            this$0.data = this$0.metricList;
            this$0.initData();
            return;
        }
        if (i != 1) {
            return;
        }
        UserConfig.Companion companion2 = UserConfig.INSTANCE;
        companion2.getInstance().setMetric(false);
        companion2.getInstance().save();
        this$0.data = this$0.imperialList;
        this$0.mOrI = false;
        this$0.initData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initData$lambda$1(WeightFragment this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.currNumber = Integer.parseInt((String) this$0.data.get(i));
    }

    private final void initWeightData() {
        int i = 1;
        while (true) {
            int i2 = i + 1;
            this.mWeightList.add(String.valueOf(i));
            if (i2 > 255) {
                break;
            } else {
                i = i2;
            }
        }
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            this.iWeightList.add(String.valueOf(i3));
            if (i4 > 562) {
                break;
            } else {
                i3 = i4;
            }
        }
        Activity activity = getActivity();
        List<String> list = this.mWeightList;
        List<String> list2 = this.iWeightList;
        UserConfig.Companion companion = UserConfig.INSTANCE;
        initData(activity, list, list2, companion.getInstance().getMetric());
        if (companion.getInstance().getMetric()) {
            setCurrItem(75, true);
        } else {
            setCurrItem(165, false);
        }
    }

    @NotNull
    public final List<String> getIWeightList() {
        return this.iWeightList;
    }

    @NotNull
    public final List<String> getMWeightList() {
        return this.mWeightList;
    }

    public final void initData(@NotNull Context context, @NotNull List<String> dataList, @NotNull List<String> dataList1, boolean metric) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(dataList1, "dataList1");
        this.metricList.clear();
        this.imperialList.clear();
        this.metricList.addAll(dataList);
        this.imperialList.addAll(dataList1);
        if (metric) {
            this.mOrI = true;
            this.data = dataList;
        } else {
            this.mOrI = false;
            this.data = dataList1;
        }
        initData();
        ArrayList arrayList = new ArrayList();
        arrayList.add("kg");
        arrayList.add("lbs");
        FragmentWeightBinding fragmentWeightBinding = this.binding;
        FragmentWeightBinding fragmentWeightBinding2 = null;
        if (fragmentWeightBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding = null;
        }
        fragmentWeightBinding.g.setAdapter(new ArrayWheelAdapter(arrayList));
        FragmentWeightBinding fragmentWeightBinding3 = this.binding;
        if (fragmentWeightBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding3 = null;
        }
        fragmentWeightBinding3.g.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        FragmentWeightBinding fragmentWeightBinding4 = this.binding;
        if (fragmentWeightBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding4 = null;
        }
        fragmentWeightBinding4.g.setTextSize(30.0f);
        FragmentWeightBinding fragmentWeightBinding5 = this.binding;
        if (fragmentWeightBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding5 = null;
        }
        fragmentWeightBinding5.g.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        FragmentWeightBinding fragmentWeightBinding6 = this.binding;
        if (fragmentWeightBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding6 = null;
        }
        fragmentWeightBinding6.g.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        FragmentWeightBinding fragmentWeightBinding7 = this.binding;
        if (fragmentWeightBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding7 = null;
        }
        fragmentWeightBinding7.g.setItemsVisibleCount(2);
        FragmentWeightBinding fragmentWeightBinding8 = this.binding;
        if (fragmentWeightBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding8 = null;
        }
        fragmentWeightBinding8.g.setCyclic(false);
        FragmentWeightBinding fragmentWeightBinding9 = this.binding;
        if (fragmentWeightBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentWeightBinding2 = fragmentWeightBinding9;
        }
        fragmentWeightBinding2.g.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.realsil.sdk.bbpro.e8.i
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public final void onItemSelected(int i) {
                WeightFragment.initData$lambda$0(this.a, i);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        initWeightData();
        FragmentWeightBinding fragmentWeightBinding = this.binding;
        if (fragmentWeightBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding = null;
        }
        GlobalKt.setOnClickListener(new View[]{fragmentWeightBinding.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.fragment.WeightFragment.loadDataOnce.1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.ucenter.fragment.WeightFragment$loadDataOnce$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @DebugMetadata(c = "com.qcwireless.smart.ui.mine.ucenter.fragment.WeightFragment$loadDataOnce$1$1", f = "WeightFragment.kt", i = {}, l = {75, 76}, m = "invokeSuspend", n = {}, s = {})
            public static final class C03551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ FirstProfileActivity $activity;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03551(FirstProfileActivity firstProfileActivity, Continuation<? super C03551> continuation) {
                    super(2, continuation);
                    this.$activity = firstProfileActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C03551(this.$activity, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                        this.label = 1;
                        obj = getInstance.getDeviceSetting(deviceAddressNoClear, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.a;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    final FirstProfileActivity firstProfileActivity = this.$activity;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.ucenter.fragment.WeightFragment.loadDataOnce.1.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                        }

                        @Nullable
                        public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                            if (deviceSetting != null) {
                                if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                    deviceSetting.setMetricUnit(0);
                                } else {
                                    deviceSetting.setMetricUnit(1);
                                }
                                firstProfileActivity.getViewModel().execUnit(deviceSetting);
                            }
                            return Unit.a;
                        }
                    };
                    this.label = 2;
                    if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.a;
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C03551) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
                }
            }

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
                FragmentWeightBinding fragmentWeightBinding2 = WeightFragment.this.binding;
                if (fragmentWeightBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeightBinding2 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentWeightBinding2.b)) {
                    FragmentActivity activity = WeightFragment.this.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity");
                    FirstProfileActivity firstProfileActivity = (FirstProfileActivity) activity;
                    if (UserConfig.INSTANCE.getInstance().getMetric()) {
                        firstProfileActivity.getViewModel().getUserEntity().setWeight(WeightFragment.this.currNumber);
                    } else {
                        firstProfileActivity.getViewModel().getUserEntity().setWeightLbs(WeightFragment.this.currNumber);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("firstOrNot", 1);
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C03551(firstProfileActivity, null), 3, null);
                    firstProfileActivity.getViewModel().saveUserEntity(firstProfileActivity.getViewModel().getUserEntity());
                    UserEntity userEntity = firstProfileActivity.getViewModel().getUserEntity();
                    int ageByBirthday = DateUtil.getAgeByBirthday(DateUtil.String2Date("yyyy-MM-dd", userEntity.getBirthday() + "-01"));
                    if (userEntity.getNickName().length() > 0) {
                        LargeDataHandler.getInstance().setDeviceNickName(userEntity.getNickName());
                    }
                    firstProfileActivity.getViewModel().execUserInfoToDevice(userEntity.getGender() - 1, ageByBirthday, (int) userEntity.getHeight(), (int) userEntity.getWeight());
                    WeightFragment weightFragment = WeightFragment.this;
                    FragmentActivity activity2 = weightFragment.getActivity();
                    if (activity2 != null) {
                        ArrayList<Pair> arrayList = new ArrayList();
                        Intent intent = new Intent(activity2, (Class<?>) GoalSettingActivity.class);
                        intent.setFlags(1);
                        intent.putExtras(bundle);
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
                        weightFragment.startActivity(intent);
                    }
                }
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentWeightBinding fragmentWeightBindingInflate = FragmentWeightBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentWeightBindingInflate, "inflate(...)");
        this.binding = fragmentWeightBindingInflate;
        if (fragmentWeightBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBindingInflate = null;
        }
        return fragmentWeightBindingInflate.getRoot();
    }

    public final void setCurrItem(int number, boolean unit) {
        this.currNumber = number;
        XLog.i(Integer.valueOf(number));
        int i = 1;
        FragmentWeightBinding fragmentWeightBinding = null;
        if (unit) {
            FragmentWeightBinding fragmentWeightBinding2 = this.binding;
            if (fragmentWeightBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWeightBinding2 = null;
            }
            fragmentWeightBinding2.f.setCurrentItem(number - 1);
            FragmentWeightBinding fragmentWeightBinding3 = this.binding;
            if (fragmentWeightBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWeightBinding = fragmentWeightBinding3;
            }
            i = 0;
            fragmentWeightBinding.g.setCurrentItem(0);
        } else {
            FragmentWeightBinding fragmentWeightBinding4 = this.binding;
            if (fragmentWeightBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWeightBinding4 = null;
            }
            fragmentWeightBinding4.f.setCurrentItem(number - 1);
            FragmentWeightBinding fragmentWeightBinding5 = this.binding;
            if (fragmentWeightBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWeightBinding = fragmentWeightBinding5;
            }
            fragmentWeightBinding.g.setCurrentItem(1);
        }
        this.lastIndex = i;
    }

    public final void setIWeightList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.iWeightList = list;
    }

    public final void setMWeightList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mWeightList = list;
    }

    private final void initData() {
        this.adapter = new ArrayWheelAdapter(this.data);
        FragmentWeightBinding fragmentWeightBinding = this.binding;
        FragmentWeightBinding fragmentWeightBinding2 = null;
        if (fragmentWeightBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding = null;
        }
        WheelView wheelView = fragmentWeightBinding.f;
        ArrayWheelAdapter arrayWheelAdapter = this.adapter;
        if (arrayWheelAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            arrayWheelAdapter = null;
        }
        wheelView.setAdapter(arrayWheelAdapter);
        FragmentWeightBinding fragmentWeightBinding3 = this.binding;
        if (fragmentWeightBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding3 = null;
        }
        fragmentWeightBinding3.f.setTextColorCenter(SkinCompatResources.getColor(getContext(), R.color.color_FF6A00));
        FragmentWeightBinding fragmentWeightBinding4 = this.binding;
        if (fragmentWeightBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding4 = null;
        }
        fragmentWeightBinding4.f.setTextSize(30.0f);
        FragmentWeightBinding fragmentWeightBinding5 = this.binding;
        if (fragmentWeightBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding5 = null;
        }
        WheelView wheelView2 = fragmentWeightBinding5.f;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        wheelView2.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        FragmentWeightBinding fragmentWeightBinding6 = this.binding;
        if (fragmentWeightBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding6 = null;
        }
        WheelView wheelView3 = fragmentWeightBinding6.f;
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        wheelView3.setTextColorOut(ContextCompat.getColor(context2, R.color.dialog_wheel_text_out));
        FragmentWeightBinding fragmentWeightBinding7 = this.binding;
        if (fragmentWeightBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding7 = null;
        }
        fragmentWeightBinding7.f.setItemsVisibleCount(5);
        FragmentWeightBinding fragmentWeightBinding8 = this.binding;
        if (fragmentWeightBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeightBinding8 = null;
        }
        fragmentWeightBinding8.f.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.realsil.sdk.bbpro.e8.h
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public final void onItemSelected(int i) {
                WeightFragment.initData$lambda$1(this.a, i);
            }
        });
        if (this.mOrI) {
            this.currNumber = MetricUtilsKt.lbsToKg(this.currNumber);
            FragmentWeightBinding fragmentWeightBinding9 = this.binding;
            if (fragmentWeightBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWeightBinding2 = fragmentWeightBinding9;
            }
            fragmentWeightBinding2.f.setCurrentItem(this.currNumber - 1);
            return;
        }
        this.currNumber = MetricUtilsKt.kgToLbs(this.currNumber);
        FragmentWeightBinding fragmentWeightBinding10 = this.binding;
        if (fragmentWeightBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentWeightBinding2 = fragmentWeightBinding10;
        }
        fragmentWeightBinding2.f.setCurrentItem(this.currNumber - 1);
    }
}
