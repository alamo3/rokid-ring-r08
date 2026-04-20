package com.google.android.material.timepicker;

import android.view.accessibility.AccessibilityManager;
import androidx.core.content.ContextCompat;
import com.google.android.material.R;
import com.google.android.material.timepicker.ClockHandView;
import com.google.android.material.timepicker.TimePickerView;

/* JADX INFO: loaded from: classes2.dex */
class TimePickerClockPresenter implements ClockHandView.OnRotateListener, TimePickerView.OnSelectionChange, TimePickerView.OnPeriodChangeListener, ClockHandView.OnActionUpListener, TimePickerPresenter {
    public static final String[] f = {"12", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};
    public static final String[] g = {"00", "2", "4", "6", "8", "10", "12", "14", "16", "18", "20", "22"};
    public static final String[] h = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};
    public TimePickerView a;
    public TimeModel b;
    public float c;
    public float d;
    public boolean e = false;

    public TimePickerClockPresenter(TimePickerView timePickerView, TimeModel timeModel) {
        this.a = timePickerView;
        this.b = timeModel;
        initialize();
    }

    private int getDegreesPerHour() {
        return this.b.c == 1 ? 15 : 30;
    }

    private String[] getHourClockValues() {
        return this.b.c == 1 ? g : f;
    }

    private void performHapticFeedback(int i, int i2) {
        TimeModel timeModel = this.b;
        if (timeModel.e == i2 && timeModel.d == i) {
            return;
        }
        this.a.performHapticFeedback(4);
    }

    private void updateTime() {
        TimePickerView timePickerView = this.a;
        TimeModel timeModel = this.b;
        timePickerView.updateTime(timeModel.g, timeModel.getHourForDisplay(), this.b.e);
    }

    private void updateValues() {
        updateValues(f, "%d");
        updateValues(g, "%d");
        updateValues(h, "%02d");
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void hide() {
        this.a.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void initialize() {
        if (this.b.c == 0) {
            this.a.showToggle();
        }
        this.a.addOnRotateListener(this);
        this.a.setOnSelectionChangeListener(this);
        this.a.setOnPeriodChangeListener(this);
        this.a.setOnActionUpListener(this);
        updateValues();
        invalidate();
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void invalidate() {
        this.d = this.b.getHourForDisplay() * getDegreesPerHour();
        TimeModel timeModel = this.b;
        this.c = timeModel.e * 6;
        setSelection(timeModel.f, false);
        updateTime();
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OnActionUpListener
    public void onActionUp(float f2, boolean z) {
        this.e = true;
        TimeModel timeModel = this.b;
        int i = timeModel.e;
        int i2 = timeModel.d;
        if (timeModel.f == 10) {
            this.a.setHandRotation(this.d, false);
            if (!((AccessibilityManager) ContextCompat.getSystemService(this.a.getContext(), AccessibilityManager.class)).isTouchExplorationEnabled()) {
                setSelection(12, true);
            }
        } else {
            int iRound = Math.round(f2);
            if (!z) {
                this.b.setMinute(((iRound + 15) / 30) * 5);
                this.c = this.b.e * 6;
            }
            this.a.setHandRotation(this.c, z);
        }
        this.e = false;
        updateTime();
        performHapticFeedback(i2, i);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OnPeriodChangeListener
    public void onPeriodChange(int i) {
        this.b.setPeriod(i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OnRotateListener
    public void onRotate(float f2, boolean z) {
        if (this.e) {
            return;
        }
        TimeModel timeModel = this.b;
        int i = timeModel.d;
        int i2 = timeModel.e;
        int iRound = Math.round(f2);
        TimeModel timeModel2 = this.b;
        if (timeModel2.f == 12) {
            timeModel2.setMinute((iRound + 3) / 6);
            this.c = (float) Math.floor(this.b.e * 6);
        } else {
            this.b.setHour((iRound + (getDegreesPerHour() / 2)) / getDegreesPerHour());
            this.d = this.b.getHourForDisplay() * getDegreesPerHour();
        }
        if (z) {
            return;
        }
        updateTime();
        performHapticFeedback(i, i2);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OnSelectionChange
    public void onSelectionChanged(int i) {
        setSelection(i, true);
    }

    public void setSelection(int i, boolean z) {
        boolean z2 = i == 12;
        this.a.setAnimateOnTouchUp(z2);
        this.b.f = i;
        this.a.setValues(z2 ? h : getHourClockValues(), z2 ? R.string.material_minute_suffix : R.string.material_hour_suffix);
        this.a.setHandRotation(z2 ? this.c : this.d, z);
        this.a.setActiveSelection(i);
        this.a.setMinuteHourDelegate(new ClickActionDelegate(this.a.getContext(), R.string.material_hour_selection));
        this.a.setHourClickDelegate(new ClickActionDelegate(this.a.getContext(), R.string.material_minute_selection));
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void show() {
        this.a.setVisibility(0);
    }

    private void updateValues(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            strArr[i] = TimeModel.formatText(this.a.getResources(), strArr[i], str);
        }
    }
}
