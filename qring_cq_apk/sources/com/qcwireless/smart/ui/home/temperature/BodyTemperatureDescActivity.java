package com.qcwireless.smart.ui.home.temperature;

import android.os.Bundle;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.databinding.ActivityBodyTemperatureDescBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/BodyTemperatureDescActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityBodyTemperatureDescBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityBodyTemperatureDescBinding;", "binding", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BodyTemperatureDescActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityBodyTemperatureDescBinding binding;

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityBodyTemperatureDescBinding activityBodyTemperatureDescBindingInflate = ActivityBodyTemperatureDescBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityBodyTemperatureDescBindingInflate, "inflate(...)");
        this.binding = activityBodyTemperatureDescBindingInflate;
        if (activityBodyTemperatureDescBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureDescBindingInflate = null;
        }
        ConstraintLayout root = activityBodyTemperatureDescBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityBodyTemperatureDescBinding activityBodyTemperatureDescBinding = this.binding;
        ActivityBodyTemperatureDescBinding activityBodyTemperatureDescBinding2 = null;
        if (activityBodyTemperatureDescBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureDescBinding = null;
        }
        activityBodyTemperatureDescBinding.c.h.setText(getString(R.string.ring_text_mine_159));
        if (UserConfig.INSTANCE.getInstance().getTemperature()) {
            ActivityBodyTemperatureDescBinding activityBodyTemperatureDescBinding3 = this.binding;
            if (activityBodyTemperatureDescBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBodyTemperatureDescBinding3 = null;
            }
            TextView textView = activityBodyTemperatureDescBinding3.d;
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String string = getString(R.string.ring_text_mine_157);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{"96.8~98.6°F", "99.0.6°F", "100.4F"}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            ActivityBodyTemperatureDescBinding activityBodyTemperatureDescBinding4 = this.binding;
            if (activityBodyTemperatureDescBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBodyTemperatureDescBinding2 = activityBodyTemperatureDescBinding4;
            }
            TextView textView2 = activityBodyTemperatureDescBinding2.g;
            String string2 = getString(R.string.ring_text_mine_158);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{"77.0°F", "59.0°F", "95.0°F"}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
            return;
        }
        ActivityBodyTemperatureDescBinding activityBodyTemperatureDescBinding5 = this.binding;
        if (activityBodyTemperatureDescBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBodyTemperatureDescBinding5 = null;
        }
        TextView textView3 = activityBodyTemperatureDescBinding5.d;
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
        String string3 = getString(R.string.ring_text_mine_157);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{"36.0～37.0℃", "37.2℃", "38.0℃"}, 3));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        textView3.setText(str3);
        ActivityBodyTemperatureDescBinding activityBodyTemperatureDescBinding6 = this.binding;
        if (activityBodyTemperatureDescBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityBodyTemperatureDescBinding2 = activityBodyTemperatureDescBinding6;
        }
        TextView textView4 = activityBodyTemperatureDescBinding2.g;
        String string4 = getString(R.string.ring_text_mine_158);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String str4 = String.format(string4, Arrays.copyOf(new Object[]{"25.0℃", "15.0℃", "35.0°C"}, 3));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        textView4.setText(str4);
    }
}
