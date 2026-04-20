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
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.ArrayWheelAdapter;
import com.qcwireless.smart.base.dialog.adapter.MonthArrayWheelAdapter;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.FragmentBirthdayBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity;
import com.qcwireless.smart.ui.mine.ucenter.fragment.BirthdayFragment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010%\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001d0&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010$R\u0016\u0010-\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010$R \u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001d0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u00105\u001a\b\u0012\u0004\u0012\u00020\u001d028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/fragment/BirthdayFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "loadDataOnce", "", "year", "month", "setCurrItem", "(II)V", "Landroid/content/Context;", "context", "initData", "(Landroid/content/Context;)V", "Lcom/qcwireless/smart/databinding/FragmentBirthdayBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentBirthdayBinding;", "binding", "", "", "b", "Ljava/util/List;", "yearData", "c", "monthData", "d", "I", "minYear", "Lcom/qcwireless/smart/base/dialog/adapter/ArrayWheelAdapter;", "e", "Lcom/qcwireless/smart/base/dialog/adapter/ArrayWheelAdapter;", "adapter", "f", "currYear", "g", "currMonth", "", "h", "Ljava/util/Map;", "map", "Lcom/qcwireless/smart/base/dialog/adapter/MonthArrayWheelAdapter;", "i", "Lcom/qcwireless/smart/base/dialog/adapter/MonthArrayWheelAdapter;", "monthAdapter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BirthdayFragment extends BaseFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentBirthdayBinding binding;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ArrayWheelAdapter adapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public MonthArrayWheelAdapter monthAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List yearData = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List monthData = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int minYear = 1920;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int currYear = 1995;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int currMonth = 1;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Map map = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initData$lambda$0(BirthdayFragment this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.currYear = Integer.parseInt((String) this$0.yearData.get(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initData$lambda$1(BirthdayFragment this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.currMonth = Integer.parseInt((String) this$0.monthData.get(i));
    }

    public final void initData(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = this.minYear;
        int year = new DateUtil().getYear();
        if (i <= year) {
            while (true) {
                List list = this.yearData;
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                list.add(sb.toString());
                if (i == year) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.adapter = new ArrayWheelAdapter(this.yearData);
        FragmentBirthdayBinding fragmentBirthdayBinding = this.binding;
        FragmentBirthdayBinding fragmentBirthdayBinding2 = null;
        if (fragmentBirthdayBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding = null;
        }
        WheelView wheelView = fragmentBirthdayBinding.g;
        ArrayWheelAdapter arrayWheelAdapter = this.adapter;
        if (arrayWheelAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            arrayWheelAdapter = null;
        }
        wheelView.setAdapter(arrayWheelAdapter);
        FragmentBirthdayBinding fragmentBirthdayBinding3 = this.binding;
        if (fragmentBirthdayBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding3 = null;
        }
        fragmentBirthdayBinding3.g.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        FragmentBirthdayBinding fragmentBirthdayBinding4 = this.binding;
        if (fragmentBirthdayBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding4 = null;
        }
        fragmentBirthdayBinding4.g.setTextSize(30.0f);
        FragmentBirthdayBinding fragmentBirthdayBinding5 = this.binding;
        if (fragmentBirthdayBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding5 = null;
        }
        fragmentBirthdayBinding5.g.setDividerColor(ContextCompat.getColor(getActivity(), R.color.dialog_wheel_driver));
        FragmentBirthdayBinding fragmentBirthdayBinding6 = this.binding;
        if (fragmentBirthdayBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding6 = null;
        }
        fragmentBirthdayBinding6.g.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        FragmentBirthdayBinding fragmentBirthdayBinding7 = this.binding;
        if (fragmentBirthdayBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding7 = null;
        }
        fragmentBirthdayBinding7.g.setItemsVisibleCount(5);
        FragmentBirthdayBinding fragmentBirthdayBinding8 = this.binding;
        if (fragmentBirthdayBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding8 = null;
        }
        fragmentBirthdayBinding8.g.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.realsil.sdk.bbpro.e8.a
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public final void onItemSelected(int i2) {
                BirthdayFragment.initData$lambda$0(this.a, i2);
            }
        });
        this.monthData = new ArrayList();
        for (int i2 = 1; i2 < 13; i2++) {
            if (i2 < 10) {
                this.monthData.add("0" + i2);
            } else {
                List list2 = this.monthData;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i2);
                list2.add(sb2.toString());
            }
        }
        this.monthAdapter = new MonthArrayWheelAdapter(this.monthData, (Map<Integer, String>) this.map);
        FragmentBirthdayBinding fragmentBirthdayBinding9 = this.binding;
        if (fragmentBirthdayBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding9 = null;
        }
        WheelView wheelView2 = fragmentBirthdayBinding9.f;
        MonthArrayWheelAdapter monthArrayWheelAdapter = this.monthAdapter;
        if (monthArrayWheelAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monthAdapter");
            monthArrayWheelAdapter = null;
        }
        wheelView2.setAdapter(monthArrayWheelAdapter);
        FragmentBirthdayBinding fragmentBirthdayBinding10 = this.binding;
        if (fragmentBirthdayBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding10 = null;
        }
        fragmentBirthdayBinding10.f.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        FragmentBirthdayBinding fragmentBirthdayBinding11 = this.binding;
        if (fragmentBirthdayBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding11 = null;
        }
        fragmentBirthdayBinding11.f.setTextSize(30.0f);
        FragmentBirthdayBinding fragmentBirthdayBinding12 = this.binding;
        if (fragmentBirthdayBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding12 = null;
        }
        fragmentBirthdayBinding12.f.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        FragmentBirthdayBinding fragmentBirthdayBinding13 = this.binding;
        if (fragmentBirthdayBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding13 = null;
        }
        fragmentBirthdayBinding13.f.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        FragmentBirthdayBinding fragmentBirthdayBinding14 = this.binding;
        if (fragmentBirthdayBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding14 = null;
        }
        fragmentBirthdayBinding14.f.setItemsVisibleCount(5);
        FragmentBirthdayBinding fragmentBirthdayBinding15 = this.binding;
        if (fragmentBirthdayBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentBirthdayBinding2 = fragmentBirthdayBinding15;
        }
        fragmentBirthdayBinding2.f.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.realsil.sdk.bbpro.e8.b
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public final void onItemSelected(int i3) {
                BirthdayFragment.initData$lambda$1(this.a, i3);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        Map map = this.map;
        String string = getString(R.string.qc_text_435);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        map.put(1, string);
        Map map2 = this.map;
        String string2 = getString(R.string.qc_text_436);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        map2.put(2, string2);
        Map map3 = this.map;
        String string3 = getString(R.string.qc_text_437);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        map3.put(3, string3);
        Map map4 = this.map;
        String string4 = getString(R.string.qc_text_438);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        map4.put(4, string4);
        Map map5 = this.map;
        String string5 = getString(R.string.qc_text_439);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        map5.put(5, string5);
        Map map6 = this.map;
        String string6 = getString(R.string.qc_text_440);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        map6.put(6, string6);
        Map map7 = this.map;
        String string7 = getString(R.string.qc_text_441);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        map7.put(7, string7);
        Map map8 = this.map;
        String string8 = getString(R.string.qc_text_442);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        map8.put(8, string8);
        Map map9 = this.map;
        String string9 = getString(R.string.qc_text_443);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        map9.put(9, string9);
        Map map10 = this.map;
        String string10 = getString(R.string.qc_text_444);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        map10.put(10, string10);
        Map map11 = this.map;
        String string11 = getString(R.string.qc_text_445);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        map11.put(11, string11);
        Map map12 = this.map;
        String string12 = getString(R.string.qc_text_446);
        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
        map12.put(12, string12);
        FragmentBirthdayBinding fragmentBirthdayBinding = this.binding;
        FragmentBirthdayBinding fragmentBirthdayBinding2 = null;
        if (fragmentBirthdayBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding = null;
        }
        fragmentBirthdayBinding.b.setEnabled(true);
        initData(getActivity());
        FragmentBirthdayBinding fragmentBirthdayBinding3 = this.binding;
        if (fragmentBirthdayBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentBirthdayBinding2 = fragmentBirthdayBinding3;
        }
        GlobalKt.setOnClickListener(new View[]{fragmentBirthdayBinding2.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.fragment.BirthdayFragment.loadDataOnce.1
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
                FragmentBirthdayBinding fragmentBirthdayBinding4 = BirthdayFragment.this.binding;
                if (fragmentBirthdayBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentBirthdayBinding4 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentBirthdayBinding4.b)) {
                    if (new DateUtil(BirthdayFragment.this.currYear, BirthdayFragment.this.currMonth, 1).getUnixTimestamp() > new DateUtil().getUnixTimestamp()) {
                        String string13 = BirthdayFragment.this.getString(R.string.qc_text_229);
                        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                        GlobalKt.showToast$default(string13, 0, 1, null);
                        return;
                    }
                    FragmentActivity activity = BirthdayFragment.this.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity");
                    FirstProfileActivity firstProfileActivity = (FirstProfileActivity) activity;
                    UserEntity userEntity = firstProfileActivity.getViewModel().getUserEntity();
                    String yyyyMMDate = new DateUtil(BirthdayFragment.this.currYear, BirthdayFragment.this.currMonth, 1).getYyyyMMDate();
                    Intrinsics.checkNotNullExpressionValue(yyyyMMDate, "getYyyyMMDate(...)");
                    userEntity.setBirthday(yyyyMMDate);
                    firstProfileActivity.setCurrItem(3);
                }
            }
        });
        setCurrItem(1995, 1);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentBirthdayBinding fragmentBirthdayBindingInflate = FragmentBirthdayBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentBirthdayBindingInflate, "inflate(...)");
        this.binding = fragmentBirthdayBindingInflate;
        if (fragmentBirthdayBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBindingInflate = null;
        }
        return fragmentBirthdayBindingInflate.getRoot();
    }

    public final void setCurrItem(int year, int month) {
        int size = this.yearData.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(year);
            if (StringsKt.equals(sb.toString(), (String) this.yearData.get(i2), true)) {
                this.currYear = Integer.parseInt((String) this.yearData.get(i2));
                break;
            }
            i2++;
        }
        FragmentBirthdayBinding fragmentBirthdayBinding = this.binding;
        FragmentBirthdayBinding fragmentBirthdayBinding2 = null;
        if (fragmentBirthdayBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentBirthdayBinding = null;
        }
        fragmentBirthdayBinding.g.setCurrentItem(this.currYear - this.minYear);
        int size2 = this.monthData.size();
        while (true) {
            if (i >= size2) {
                break;
            }
            if (month == Integer.parseInt((String) this.monthData.get(i))) {
                this.currMonth = Integer.parseInt((String) this.monthData.get(i));
                break;
            }
            i++;
        }
        FragmentBirthdayBinding fragmentBirthdayBinding3 = this.binding;
        if (fragmentBirthdayBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentBirthdayBinding2 = fragmentBirthdayBinding3;
        }
        fragmentBirthdayBinding2.f.setCurrentItem(this.currMonth - 1);
    }
}
