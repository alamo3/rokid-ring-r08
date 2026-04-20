package com.qcwireless.smart.ui.mine.question;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ImagesContract;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityWebBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/mine/question/FQuestionActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityWebBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityWebBinding;", "binding", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FQuestionActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityWebBinding binding;

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWebBinding activityWebBindingInflate = ActivityWebBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityWebBindingInflate, "inflate(...)");
        this.binding = activityWebBindingInflate;
        if (activityWebBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebBindingInflate = null;
        }
        ConstraintLayout root = activityWebBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"SetJavaScriptEnabled"})
    public void setupViews() {
        super.setupViews();
        ActivityWebBinding activityWebBinding = this.binding;
        ActivityWebBinding activityWebBinding2 = null;
        if (activityWebBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebBinding = null;
        }
        activityWebBinding.b.h.setText(getString(R.string.qc_text_102));
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString(ImagesContract.URL) : null;
        XLog.i(string);
        ActivityWebBinding activityWebBinding3 = this.binding;
        if (activityWebBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebBinding3 = null;
        }
        WebSettings settings = activityWebBinding3.c.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(false);
        settings.setSupportZoom(false);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setCacheMode(-1);
        if (string != null) {
            ActivityWebBinding activityWebBinding4 = this.binding;
            if (activityWebBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWebBinding4 = null;
            }
            activityWebBinding4.c.loadUrl(string);
        }
        ActivityWebBinding activityWebBinding5 = this.binding;
        if (activityWebBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWebBinding2 = activityWebBinding5;
        }
        activityWebBinding2.c.setWebChromeClient(new WebChromeClient() { // from class: com.qcwireless.smart.ui.mine.question.FQuestionActivity.setupViews.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(@Nullable WebView view, int newProgress) {
                try {
                    if (newProgress == 100) {
                        if (FQuestionActivity.this.getActivity() != null) {
                            FQuestionActivity.this.dismissLoadingDialog();
                        }
                    } else if (FQuestionActivity.this.getActivity() != null) {
                        FQuestionActivity.this.showLoadingDialog();
                    }
                } catch (Exception unused) {
                }
            }
        });
    }
}
