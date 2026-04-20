package com.qcwireless.smart.ui.home.temperature;

import android.os.Bundle;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.databinding.ActivityTemperatureDescBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/TemperatureDescActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityTemperatureDescBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityTemperatureDescBinding;", "binding", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TemperatureDescActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityTemperatureDescBinding binding;

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityTemperatureDescBinding activityTemperatureDescBindingInflate = ActivityTemperatureDescBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityTemperatureDescBindingInflate, "inflate(...)");
        this.binding = activityTemperatureDescBindingInflate;
        if (activityTemperatureDescBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTemperatureDescBindingInflate = null;
        }
        ConstraintLayout root = activityTemperatureDescBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityTemperatureDescBinding activityTemperatureDescBinding = this.binding;
        ActivityTemperatureDescBinding activityTemperatureDescBinding2 = null;
        if (activityTemperatureDescBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTemperatureDescBinding = null;
        }
        activityTemperatureDescBinding.c.h.setText(getString(R.string.qc_text_801030));
        if (UserConfig.INSTANCE.getInstance().getTemperature()) {
            ActivityTemperatureDescBinding activityTemperatureDescBinding3 = this.binding;
            if (activityTemperatureDescBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityTemperatureDescBinding3 = null;
            }
            TextView textView = activityTemperatureDescBinding3.d;
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String string = getString(R.string.qc_text_801032);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{"89.6~96.8°F", "89.6°F"}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            ActivityTemperatureDescBinding activityTemperatureDescBinding4 = this.binding;
            if (activityTemperatureDescBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityTemperatureDescBinding2 = activityTemperatureDescBinding4;
            }
            TextView textView2 = activityTemperatureDescBinding2.g;
            String string2 = getString(R.string.qc_text_801034);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{"77.0°F", "59.0°F", "95.0°F"}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
            return;
        }
        ActivityTemperatureDescBinding activityTemperatureDescBinding5 = this.binding;
        if (activityTemperatureDescBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTemperatureDescBinding5 = null;
        }
        TextView textView3 = activityTemperatureDescBinding5.d;
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
        String string3 = getString(R.string.qc_text_801032);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{"32.0～36.0℃", "32.0℃"}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        textView3.setText(str3);
        ActivityTemperatureDescBinding activityTemperatureDescBinding6 = this.binding;
        if (activityTemperatureDescBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTemperatureDescBinding2 = activityTemperatureDescBinding6;
        }
        TextView textView4 = activityTemperatureDescBinding2.g;
        String string4 = getString(R.string.qc_text_801034);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String str4 = String.format(string4, Arrays.copyOf(new Object[]{"25.0℃", "15.0℃", "35.0°C"}, 3));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        textView4.setText(str4);
    }
}
