package com.qcwireless.smart.base.dialog;

import android.app.Dialog;
import android.content.Context;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public class PrivacyDialog extends Dialog {
    public PrivacyDialog(Context context) {
        super(context, R.style.PrivacyThemeDialog);
        setContentView(R.layout.dialog_privary);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }
}
