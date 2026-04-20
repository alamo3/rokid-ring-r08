package com.qcwireless.smart.ui.home.sleep;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.databinding.ActivitySleepDescBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/SleepDescActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivitySleepDescBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivitySleepDescBinding;", "binding", "", "b", "I", "descType", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SleepDescActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivitySleepDescBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int descType;

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySleepDescBinding activitySleepDescBindingInflate = ActivitySleepDescBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activitySleepDescBindingInflate, "inflate(...)");
        this.binding = activitySleepDescBindingInflate;
        if (activitySleepDescBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySleepDescBindingInflate = null;
        }
        ConstraintLayout root = activitySleepDescBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        ActivitySleepDescBinding activitySleepDescBinding = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("descType")) : null;
        Intrinsics.checkNotNull(numValueOf);
        this.descType = numValueOf.intValue();
        ActivitySleepDescBinding activitySleepDescBinding2 = this.binding;
        if (activitySleepDescBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySleepDescBinding = activitySleepDescBinding2;
        }
        activitySleepDescBinding.c.h.setText(getString(R.string.qc_text_8041));
        switch (this.descType) {
            case 1:
                activitySleepDescBinding.e.setText(getString(R.string.ring_text_mine_83));
                activitySleepDescBinding.d.setText(getString(R.string.ring_text_mine_84));
                break;
            case 2:
                activitySleepDescBinding.e.setText(getString(R.string.ring_text_mine_85));
                activitySleepDescBinding.d.setText(getString(R.string.ring_text_mine_86));
                break;
            case 3:
                activitySleepDescBinding.e.setText(getString(R.string.ring_text_mine_87));
                activitySleepDescBinding.d.setText(getString(R.string.ring_text_mine_88));
                break;
            case 4:
                activitySleepDescBinding.e.setText(getString(R.string.ring_text_mine_89));
                activitySleepDescBinding.d.setText(getString(R.string.ring_text_mine_90));
                break;
            case 5:
                activitySleepDescBinding.e.setText(getString(R.string.ring_text_mine_91));
                activitySleepDescBinding.d.setText(getString(R.string.ring_text_mine_92));
                break;
            case 6:
                activitySleepDescBinding.e.setText(getString(R.string.ring_text_mine_93));
                activitySleepDescBinding.d.setText(getString(R.string.ring_text_mine_94));
                break;
            case 7:
                activitySleepDescBinding.e.setText(getString(R.string.ring_text_mine_96));
                activitySleepDescBinding.d.setText(getString(R.string.ring_text_mine_97));
                break;
            case 8:
                if (!UserConfig.INSTANCE.getInstance().getSupportSkinTemperature()) {
                    activitySleepDescBinding.e.setText(getString(R.string.ring_text_mine_167));
                    activitySleepDescBinding.d.setText(getString(R.string.ring_text_mine_168));
                } else {
                    activitySleepDescBinding.e.setText(getString(R.string.ring_text_mine_98));
                    activitySleepDescBinding.d.setText(getString(R.string.ring_text_mine_99));
                }
                break;
        }
    }
}
