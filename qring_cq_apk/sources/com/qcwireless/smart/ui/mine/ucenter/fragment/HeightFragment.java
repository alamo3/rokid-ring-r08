package com.qcwireless.smart.ui.mine.ucenter.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.contrarywind.listener.OnItemSelectedListener;
import com.contrarywind.view.WheelView;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomHeightWeightDialog;
import com.qcwireless.smart.base.dialog.adapter.ArrayWheelAdapter;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MetricUtilsKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.FragmentHeightBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity;
import com.qcwireless.smart.ui.mine.ucenter.fragment.HeightFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J9\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0006\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0016\u00100\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00107\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00102R\u0016\u00109\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00102R(\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010(\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010(\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R\u0014\u0010E\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\bD\u00102R\u0014\u0010G\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\bF\u00102¨\u0006H"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/fragment/HeightFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "", "initDialogData", "initData", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "Landroid/content/Context;", "context", "", "", "dataList", "dataList1", "", "metric", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Z)V", "", "number", "unit", "setCurrItem", "(IZ)V", "Lcom/qcwireless/smart/databinding/FragmentHeightBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentHeightBinding;", "binding", "Lcom/qcwireless/smart/base/dialog/adapter/ArrayWheelAdapter;", "b", "Lcom/qcwireless/smart/base/dialog/adapter/ArrayWheelAdapter;", "adapter", "c", "Ljava/util/List;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "d", "metricList", "e", "imperialList", "f", "Z", "mOrI", "g", "I", "minInch", "h", "minMetric", "i", "currNumber", "j", "lastIndex", "k", "getIHeightList", "()Ljava/util/List;", "setIHeightList", "(Ljava/util/List;)V", "iHeightList", "l", "getMHeightList", "setMHeightList", "mHeightList", "m", "minHeightImperial", "n", "maxHeightImperial", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HeightFragment extends BaseFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentHeightBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ArrayWheelAdapter adapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean mOrI;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int currNumber;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List data = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List metricList = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List imperialList = new ArrayList();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int minInch = 13;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int minMetric = 33;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int lastIndex = -1;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public List iHeightList = new ArrayList();

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List mHeightList = new ArrayList();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int minHeightImperial = 13;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int maxHeightImperial = 100;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initData$lambda$0(HeightFragment this$0, int i) {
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
    public static final void initData$lambda$1(HeightFragment this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.mOrI) {
            this$0.currNumber = Integer.parseInt((String) this$0.data.get(i));
        } else {
            String str = (String) this$0.data.get(i);
            if (str.length() == 5) {
                String strSubstring = str.substring(0, 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = str.substring(2, 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                XLog.i(Integer.valueOf((Integer.parseInt(strSubstring) * 12) + Integer.parseInt(strSubstring2)));
                this$0.currNumber = (int) BottomHeightWeightDialog.inch2Cm((Integer.parseInt(strSubstring) * 12) + Integer.parseInt(strSubstring2));
            } else if (str.length() == 6) {
                String strSubstring3 = str.substring(0, 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                String strSubstring4 = str.substring(2, 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                XLog.i(Integer.valueOf((Integer.parseInt(strSubstring3) * 12) + Integer.parseInt(strSubstring4)));
                this$0.currNumber = (int) BottomHeightWeightDialog.inch2Cm((Integer.parseInt(strSubstring3) * 12) + Integer.parseInt(strSubstring4));
            }
        }
        XLog.i(Integer.valueOf(this$0.currNumber));
    }

    private final void initDialogData() {
        int i = 33;
        while (true) {
            int i2 = i + 1;
            this.mHeightList.add(String.valueOf(i));
            if (i2 > 255) {
                break;
            } else {
                i = i2;
            }
        }
        int i3 = this.minHeightImperial;
        int i4 = this.maxHeightImperial;
        if (i3 <= i4) {
            while (true) {
                List list = this.iHeightList;
                StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                String str = String.format("%d'%d''", Arrays.copyOf(new Object[]{Integer.valueOf(i3 / 12), Integer.valueOf(i3 % 12)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                list.add(str);
                if (i3 == i4) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        initData(getActivity(), this.mHeightList, this.iHeightList, true);
    }

    @NotNull
    public final List<String> getIHeightList() {
        return this.iHeightList;
    }

    @NotNull
    public final List<String> getMHeightList() {
        return this.mHeightList;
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
        arrayList.add("cm");
        arrayList.add("Ft-in");
        FragmentHeightBinding fragmentHeightBinding = this.binding;
        FragmentHeightBinding fragmentHeightBinding2 = null;
        if (fragmentHeightBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding = null;
        }
        fragmentHeightBinding.g.setAdapter(new ArrayWheelAdapter(arrayList));
        FragmentHeightBinding fragmentHeightBinding3 = this.binding;
        if (fragmentHeightBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding3 = null;
        }
        fragmentHeightBinding3.g.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        FragmentHeightBinding fragmentHeightBinding4 = this.binding;
        if (fragmentHeightBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding4 = null;
        }
        fragmentHeightBinding4.g.setTextSize(30.0f);
        FragmentHeightBinding fragmentHeightBinding5 = this.binding;
        if (fragmentHeightBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding5 = null;
        }
        fragmentHeightBinding5.g.setDividerColor(ContextCompat.getColor(requireContext(), R.color.dialog_wheel_driver));
        FragmentHeightBinding fragmentHeightBinding6 = this.binding;
        if (fragmentHeightBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding6 = null;
        }
        fragmentHeightBinding6.g.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        FragmentHeightBinding fragmentHeightBinding7 = this.binding;
        if (fragmentHeightBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding7 = null;
        }
        fragmentHeightBinding7.g.setItemsVisibleCount(2);
        FragmentHeightBinding fragmentHeightBinding8 = this.binding;
        if (fragmentHeightBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding8 = null;
        }
        fragmentHeightBinding8.g.setCyclic(false);
        FragmentHeightBinding fragmentHeightBinding9 = this.binding;
        if (fragmentHeightBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentHeightBinding2 = fragmentHeightBinding9;
        }
        fragmentHeightBinding2.g.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.realsil.sdk.bbpro.e8.d
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public final void onItemSelected(int i) {
                HeightFragment.initData$lambda$0(this.a, i);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        initDialogData();
        FragmentHeightBinding fragmentHeightBinding = this.binding;
        FragmentHeightBinding fragmentHeightBinding2 = null;
        if (fragmentHeightBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding = null;
        }
        fragmentHeightBinding.b.setEnabled(true);
        FragmentHeightBinding fragmentHeightBinding3 = this.binding;
        if (fragmentHeightBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentHeightBinding2 = fragmentHeightBinding3;
        }
        GlobalKt.setOnClickListener(new View[]{fragmentHeightBinding2.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.fragment.HeightFragment.loadDataOnce.1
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
                FragmentHeightBinding fragmentHeightBinding4 = HeightFragment.this.binding;
                if (fragmentHeightBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentHeightBinding4 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentHeightBinding4.b)) {
                    FragmentActivity activity = HeightFragment.this.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity");
                    FirstProfileActivity firstProfileActivity = (FirstProfileActivity) activity;
                    firstProfileActivity.getViewModel().getUserEntity().setHeight(HeightFragment.this.currNumber);
                    firstProfileActivity.setCurrItem(4);
                }
            }
        });
        setCurrItem(175, true);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentHeightBinding fragmentHeightBindingInflate = FragmentHeightBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentHeightBindingInflate, "inflate(...)");
        this.binding = fragmentHeightBindingInflate;
        if (fragmentHeightBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBindingInflate = null;
        }
        return fragmentHeightBindingInflate.getRoot();
    }

    public final void setCurrItem(int number, boolean unit) {
        this.currNumber = number;
        XLog.i(Integer.valueOf(number));
        FragmentHeightBinding fragmentHeightBinding = null;
        if (unit) {
            FragmentHeightBinding fragmentHeightBinding2 = this.binding;
            if (fragmentHeightBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentHeightBinding2 = null;
            }
            fragmentHeightBinding2.f.setCurrentItem(number - this.minMetric);
            FragmentHeightBinding fragmentHeightBinding3 = this.binding;
            if (fragmentHeightBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentHeightBinding = fragmentHeightBinding3;
            }
            fragmentHeightBinding.g.setCurrentItem(0);
            return;
        }
        int iCm2Inch = (int) BottomHeightWeightDialog.cm2Inch(number);
        FragmentHeightBinding fragmentHeightBinding4 = this.binding;
        if (fragmentHeightBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding4 = null;
        }
        fragmentHeightBinding4.f.setCurrentItem(iCm2Inch - this.minInch);
        FragmentHeightBinding fragmentHeightBinding5 = this.binding;
        if (fragmentHeightBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentHeightBinding = fragmentHeightBinding5;
        }
        fragmentHeightBinding.g.setCurrentItem(1);
    }

    public final void setIHeightList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.iHeightList = list;
    }

    public final void setMHeightList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mHeightList = list;
    }

    private final void initData() {
        this.adapter = new ArrayWheelAdapter(this.data);
        FragmentHeightBinding fragmentHeightBinding = this.binding;
        FragmentHeightBinding fragmentHeightBinding2 = null;
        if (fragmentHeightBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding = null;
        }
        WheelView wheelView = fragmentHeightBinding.f;
        ArrayWheelAdapter arrayWheelAdapter = this.adapter;
        if (arrayWheelAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            arrayWheelAdapter = null;
        }
        wheelView.setAdapter(arrayWheelAdapter);
        FragmentHeightBinding fragmentHeightBinding3 = this.binding;
        if (fragmentHeightBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding3 = null;
        }
        fragmentHeightBinding3.f.setTextColorCenter(SkinCompatResources.getColor(getContext(), R.color.color_FF6A00));
        FragmentHeightBinding fragmentHeightBinding4 = this.binding;
        if (fragmentHeightBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding4 = null;
        }
        fragmentHeightBinding4.f.setTextSize(30.0f);
        FragmentHeightBinding fragmentHeightBinding5 = this.binding;
        if (fragmentHeightBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding5 = null;
        }
        fragmentHeightBinding5.f.setDividerColor(ContextCompat.getColor(requireContext(), R.color.dialog_wheel_driver));
        FragmentHeightBinding fragmentHeightBinding6 = this.binding;
        if (fragmentHeightBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding6 = null;
        }
        fragmentHeightBinding6.f.setTextColorOut(ContextCompat.getColor(requireContext(), R.color.dialog_wheel_text_out));
        FragmentHeightBinding fragmentHeightBinding7 = this.binding;
        if (fragmentHeightBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding7 = null;
        }
        fragmentHeightBinding7.f.setItemsVisibleCount(5);
        FragmentHeightBinding fragmentHeightBinding8 = this.binding;
        if (fragmentHeightBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentHeightBinding8 = null;
        }
        fragmentHeightBinding8.f.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.realsil.sdk.bbpro.e8.c
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public final void onItemSelected(int i) {
                HeightFragment.initData$lambda$1(this.a, i);
            }
        });
        if (this.mOrI) {
            FragmentHeightBinding fragmentHeightBinding9 = this.binding;
            if (fragmentHeightBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentHeightBinding2 = fragmentHeightBinding9;
            }
            fragmentHeightBinding2.f.setCurrentItem(this.currNumber - this.minMetric);
            return;
        }
        FragmentHeightBinding fragmentHeightBinding10 = this.binding;
        if (fragmentHeightBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentHeightBinding2 = fragmentHeightBinding10;
        }
        fragmentHeightBinding2.f.setCurrentItem(MetricUtilsKt.cmToIn(this.currNumber) - this.minInch);
    }
}
