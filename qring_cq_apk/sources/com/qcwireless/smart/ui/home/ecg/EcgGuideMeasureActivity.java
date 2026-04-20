package com.qcwireless.smart.ui.home.ecg;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityEcgGuildMeasureBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/home/ecg/EcgGuideMeasureActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityEcgGuildMeasureBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityEcgGuildMeasureBinding;", "binding", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EcgGuideMeasureActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityEcgGuildMeasureBinding binding;

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEcgGuildMeasureBinding activityEcgGuildMeasureBindingInflate = ActivityEcgGuildMeasureBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityEcgGuildMeasureBindingInflate, "inflate(...)");
        this.binding = activityEcgGuildMeasureBindingInflate;
        if (activityEcgGuildMeasureBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgGuildMeasureBindingInflate = null;
        }
        ConstraintLayout root = activityEcgGuildMeasureBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityEcgGuildMeasureBinding activityEcgGuildMeasureBinding = this.binding;
        if (activityEcgGuildMeasureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEcgGuildMeasureBinding = null;
        }
        activityEcgGuildMeasureBinding.c.h.setText(getString(R.string.ecg_text_10));
    }
}
