package com.qcwireless.smart.ui.config.birthday.dateselector;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.config.birthday.dateselector.DateSelectorView;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CustomDatePicker implements View.OnClickListener, DateSelectorView.OnSelectListener {
    public boolean a;
    public Callback b;
    public Context c;
    public Calendar d;
    public Calendar e;
    public Calendar f;
    public Dialog g;
    public DateSelectorView h;
    public DateSelectorView i;
    public DateSelectorView j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public List q;
    public List r;
    public List s;
    public List t;
    public List u;
    public DecimalFormat v;
    public boolean w;
    public int x;

    public interface Callback {
        void onTimeSelected(long j);
    }

    public CustomDatePicker(Context context, Callback callback, String str, String str2) {
        this(context, callback, DateFormatUtils.str2Long(str, true), DateFormatUtils.str2Long(str2, true));
    }

    private boolean canShow() {
        return this.a && this.g != null;
    }

    private int getValueInRange(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    private void initData() {
        this.f.setTimeInMillis(this.d.getTimeInMillis());
        this.k = this.d.get(1);
        this.l = this.d.get(2) + 1;
        this.m = this.d.get(5);
        this.n = this.e.get(1);
        this.o = this.e.get(2) + 1;
        int i = this.e.get(5);
        this.p = i;
        boolean z = this.k != this.n;
        boolean z2 = (z || this.l == this.o) ? false : true;
        boolean z3 = (z2 || this.m == i) ? false : true;
        if (z) {
            initDateUnits(12, this.d.getActualMaximum(5), 23, 59);
        } else if (z2) {
            initDateUnits(this.o, this.d.getActualMaximum(5), 23, 59);
        } else if (z3) {
            initDateUnits(this.o, i, 23, 59);
        }
    }

    private void initDateUnits(int i, int i2, int i3, int i4) {
        for (int i5 = this.k; i5 <= this.n; i5++) {
            this.q.add(String.valueOf(i5));
        }
        for (int i6 = this.l; i6 <= i; i6++) {
            this.r.add(this.v.format(i6));
        }
        for (int i7 = this.m; i7 <= i2; i7++) {
            this.s.add(this.v.format(i7));
        }
        this.h.setDataList(this.q);
        this.h.setSelected(0);
        this.i.setDataList(this.r);
        this.i.setSelected(0);
        this.j.setDataList(this.s);
        this.j.setSelected(0);
        setCanScroll();
    }

    private void initView() {
        Dialog dialog = new Dialog(this.c, R.style.switchStyle);
        this.g = dialog;
        dialog.requestWindowFeature(1);
        this.g.setContentView(R.layout.date_selector);
        Window window = this.g.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        this.g.findViewById(R.id.ds_cancel).setOnClickListener(this);
        this.g.findViewById(R.id.ds_commit).setOnClickListener(this);
        DateSelectorView dateSelectorView = (DateSelectorView) this.g.findViewById(R.id.ds_year);
        this.h = dateSelectorView;
        dateSelectorView.setOnSelectListener(this);
        DateSelectorView dateSelectorView2 = (DateSelectorView) this.g.findViewById(R.id.ds_month);
        this.i = dateSelectorView2;
        dateSelectorView2.setOnSelectListener(this);
        DateSelectorView dateSelectorView3 = (DateSelectorView) this.g.findViewById(R.id.ds_day);
        this.j = dateSelectorView3;
        dateSelectorView3.setOnSelectListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: linkageDayUnit, reason: merged with bridge method [inline-methods] */
    public void lambda$linkageMonthUnit$0(boolean z, long j) {
        int actualMaximum;
        int i = 1;
        int i2 = this.f.get(1);
        int i3 = this.f.get(2) + 1;
        int i4 = this.k;
        int i5 = this.n;
        if (i4 == i5) {
            i = this.m;
            actualMaximum = this.p;
        } else if (i2 == i4 && i3 == this.l) {
            i = this.m;
            actualMaximum = this.f.getActualMaximum(5);
        } else {
            actualMaximum = (i2 == i5 && i3 == this.o) ? this.p : this.f.getActualMaximum(5);
        }
        this.s.clear();
        for (int i6 = i; i6 <= actualMaximum; i6++) {
            this.s.add(this.v.format(i6));
        }
        this.j.setDataList(this.s);
        int valueInRange = getValueInRange(this.f.get(5), i, actualMaximum);
        this.f.set(5, valueInRange);
        this.j.setSelected(valueInRange - i);
        if (z) {
            this.j.startAnim();
        }
        setCanScroll();
    }

    private void linkageMonthUnit(final boolean z, final long j) {
        int i;
        int i2;
        int i3 = this.f.get(1);
        int i4 = this.k;
        int i5 = this.n;
        if (i4 == i5) {
            i = this.l;
            i2 = this.o;
        } else {
            if (i3 == i4) {
                i = this.l;
            } else if (i3 == i5) {
                i2 = this.o;
                i = 1;
            } else {
                i = 1;
            }
            i2 = 12;
        }
        this.r.clear();
        for (int i6 = i; i6 <= i2; i6++) {
            this.r.add(this.v.format(i6));
        }
        this.i.setDataList(this.r);
        int valueInRange = getValueInRange(this.f.get(2) + 1, i, i2);
        this.f.set(2, valueInRange - 1);
        this.i.setSelected(valueInRange - i);
        if (z) {
            this.i.startAnim();
        }
        this.i.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.d5.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$linkageMonthUnit$0(z, j);
            }
        }, j);
    }

    private void setCanScroll() {
        this.h.setCanScroll(this.q.size() > 1);
        this.i.setCanScroll(this.r.size() > 1);
        this.j.setCanScroll(this.s.size() > 1);
    }

    private boolean setSelectedTime(String str, boolean z) {
        return canShow() && !TextUtils.isEmpty(str) && setSelectedTime(DateFormatUtils.str2Long(str, this.w), z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Callback callback;
        if (view.getId() == 5 && (callback = this.b) != null) {
            callback.onTimeSelected(this.f.getTimeInMillis());
        }
        Dialog dialog = this.g;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.g.dismiss();
    }

    public void onDestroy() {
        Dialog dialog = this.g;
        if (dialog != null) {
            dialog.dismiss();
            this.g = null;
            this.h.onDestroy();
            this.i.onDestroy();
            this.j.onDestroy();
        }
    }

    @Override // com.qcwireless.smart.ui.config.birthday.dateselector.DateSelectorView.OnSelectListener
    public void onSelect(View view, String str) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            int i = Integer.parseInt(str);
            int id = view.getId();
            if (id == 1) {
                this.f.set(1, i);
                linkageMonthUnit(true, 100L);
            } else if (id != 2) {
                if (id != 3) {
                    return;
                }
                this.f.set(5, i);
            } else {
                this.f.add(2, i - (this.f.get(2) + 1));
                lambda$linkageMonthUnit$0(true, 100L);
            }
        } catch (Throwable unused) {
        }
    }

    public void setCanShowAnim(boolean z) {
        if (canShow()) {
            this.h.setCanShowAnim(z);
            this.i.setCanShowAnim(z);
            this.j.setCanShowAnim(z);
        }
    }

    public void setCancelable(boolean z) {
        if (canShow()) {
            this.g.setCancelable(z);
        }
    }

    public void setScrollLoop(boolean z) {
        if (canShow()) {
            this.h.setCanScrollLoop(z);
            this.i.setCanScrollLoop(z);
            this.j.setCanScrollLoop(z);
        }
    }

    public void show(String str) {
        if (canShow() && !TextUtils.isEmpty(str) && setSelectedTime(str, false)) {
            this.g.show();
        }
    }

    public CustomDatePicker(Context context, Callback callback, long j, long j2) {
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = new ArrayList();
        this.u = new ArrayList();
        this.v = new DecimalFormat("00");
        this.x = 3;
        if (context == null || callback == null || j <= 0 || j >= j2) {
            this.a = false;
            return;
        }
        this.c = context;
        this.b = callback;
        Calendar calendar = Calendar.getInstance();
        this.d = calendar;
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        this.e = calendar2;
        calendar2.setTimeInMillis(j2);
        this.f = Calendar.getInstance();
        initView();
        initData();
        this.a = true;
    }

    public boolean setSelectedTime(long j, boolean z) {
        if (!canShow()) {
            return false;
        }
        if (j < this.d.getTimeInMillis()) {
            j = this.d.getTimeInMillis();
        } else if (j > this.e.getTimeInMillis()) {
            j = this.e.getTimeInMillis();
        }
        this.f.setTimeInMillis(j);
        this.q.clear();
        for (int i = this.k; i <= this.n; i++) {
            this.q.add(String.valueOf(i));
        }
        this.h.setDataList(this.q);
        this.h.setSelected(this.f.get(1) - this.k);
        linkageMonthUnit(z, z ? 100L : 0L);
        return true;
    }
}
