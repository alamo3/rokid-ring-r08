package com.qcwireless.smart.ui.config.birthday.surprise;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public class StarActivity extends AppCompatActivity {
    public StarView a;
    public LinearLayout b;
    public Handler c = new Handler();
    public Runnable d = new Runnable() { // from class: com.qcwireless.smart.ui.config.birthday.surprise.StarActivity.2
        @Override // java.lang.Runnable
        public void run() {
            Log.d("123", "-------run------" + StarActivity.this.a.getStarNums());
            if (!StarActivity.this.a.isRunning()) {
                StarActivity.this.a.start();
            }
            StarActivity.this.a.addStars(25);
            StarActivity starActivity = StarActivity.this;
            starActivity.c.postDelayed(starActivity.d, 200L);
            if (StarActivity.this.a.getStarNums() >= 100) {
                StarActivity.this.c.removeCallbacksAndMessages(null);
            }
        }
    };

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_star);
        this.b = (LinearLayout) findViewById(R.id.stars_content);
        StarView starView = new StarView(this);
        this.a = starView;
        this.b.addView(starView);
        this.c.postDelayed(this.d, 0L);
        findViewById(R.id.click_try).setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.config.birthday.surprise.StarActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (StarActivity.this.a.isRunning()) {
                    StarActivity.this.a.pause();
                } else {
                    StarActivity.this.a.start();
                }
            }
        });
    }
}
