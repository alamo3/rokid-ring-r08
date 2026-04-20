package com.qcwireless.smart.ui.config.birthday;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.config.birthday.dateselector.CustomDatePicker;
import com.qcwireless.smart.ui.config.birthday.dateselector.DateFormatUtils;
import com.qcwireless.smart.ui.config.birthday.dateselector.DrawClock;
import com.qcwireless.smart.ui.config.birthday.surprise.StarsFallView;
import com.qcwireless.smart.ui.config.ninepic.NiftyDialogBuilder;

/* JADX INFO: loaded from: classes4.dex */
public class StartActivity extends Activity implements View.OnClickListener {
    public CustomDatePicker a;
    public TextView b;
    public DrawClock c;
    public Handler d;
    public Runnable e = new Runnable() { // from class: com.qcwireless.smart.ui.config.birthday.StartActivity.2
        @Override // java.lang.Runnable
        public void run() {
            StartActivity.this.c.refreshClock();
            StartActivity.this.d.postDelayed(StartActivity.this.e, 1000L);
        }
    };

    private void initDateSelector() {
        long jStr2Long = DateFormatUtils.str2Long("1971-01-01", false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.b.setText(DateFormatUtils.long2Str(jCurrentTimeMillis, false));
        CustomDatePicker customDatePicker = new CustomDatePicker(this, new CustomDatePicker.Callback() { // from class: com.qcwireless.smart.ui.config.birthday.StartActivity.1
            @Override // com.qcwireless.smart.ui.config.birthday.dateselector.CustomDatePicker.Callback
            public void onTimeSelected(long j) {
                StartActivity.this.b.setText(DateFormatUtils.long2Str(j, false));
            }
        }, jStr2Long, jCurrentTimeMillis);
        this.a = customDatePicker;
        customDatePicker.setCancelable(false);
        this.a.setScrollLoop(false);
        this.a.setCanShowAnim(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == 6) {
            this.a.show(this.b.getText().toString());
        } else {
            if (id != 7) {
                return;
            }
            startActivity(new Intent(this, (Class<?>) StarsFallView.class));
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.start_layout);
        findViewById(R.id.choose_date_btn).setOnClickListener(this);
        findViewById(R.id.next_btn).setOnClickListener(this);
        this.b = (TextView) findViewById(R.id.input_date);
        initDateSelector();
        this.c = new DrawClock(this, null);
        this.d = new Handler();
        NiftyDialogBuilder.getInstance(this);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.a.onDestroy();
    }
}
