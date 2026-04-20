package com.qcwireless.smart.ui.config.birthday.surprise;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public class StarsFallView extends Activity {
    public StarView a;
    public LinearLayout b;
    public Handler c = new Handler();
    public Runnable d = new Runnable() { // from class: com.qcwireless.smart.ui.config.birthday.surprise.StarsFallView.1
        @Override // java.lang.Runnable
        public void run() {
            Log.d("123", "-------run------" + StarsFallView.this.a.getStarNums());
            if (!StarsFallView.this.a.isRunning()) {
                StarsFallView.this.a.start();
            }
            StarsFallView.this.a.addStars(25);
            StarsFallView starsFallView = StarsFallView.this;
            starsFallView.c.postDelayed(starsFallView.d, 200L);
            if (StarsFallView.this.a.getStarNums() >= 100) {
                StarsFallView.this.c.removeCallbacksAndMessages(null);
            }
        }
    };

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.stars_fall);
        this.b = (LinearLayout) findViewById(R.id.stars_content);
        StarView starView = new StarView(this);
        this.a = starView;
        this.b.addView(starView);
        this.c.postDelayed(this.d, 0L);
        findViewById(R.id.click_try).setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.config.birthday.surprise.StarsFallView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (StarsFallView.this.a.isRunning()) {
                    StarsFallView.this.a.pause();
                } else {
                    StarsFallView.this.a.start();
                }
            }
        });
    }
}
