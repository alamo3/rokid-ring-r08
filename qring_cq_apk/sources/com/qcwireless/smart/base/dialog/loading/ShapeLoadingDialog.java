package com.qcwireless.smart.base.dialog.loading;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.WindowManager;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.LoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ShapeLoadingDialog extends AlertDialog {
    public LoadingView a;
    public Builder b;

    public static class Builder {
        public Context a;
        public CharSequence c;
        public int f;
        public int g;
        public int b = 1;
        public boolean d = true;
        public boolean e = true;

        public Builder(Context context) {
            this.a = context;
        }

        public ShapeLoadingDialog build() {
            return new ShapeLoadingDialog(this);
        }

        public Builder cancelable(boolean z) {
            this.d = z;
            this.e = z;
            return this;
        }

        public Builder canceledOnTouchOutside(boolean z) {
            this.e = z;
            return this;
        }

        public Builder delay(int i) {
            this.b = i;
            return this;
        }

        public Builder loadText(CharSequence charSequence) {
            this.c = charSequence;
            return this;
        }

        public Builder setScreenAndStatus(int i, int i2) {
            this.f = i;
            this.g = i2;
            return this;
        }

        public ShapeLoadingDialog show() {
            ShapeLoadingDialog shapeLoadingDialogBuild = build();
            shapeLoadingDialogBuild.show();
            return shapeLoadingDialogBuild;
        }

        public Builder loadText(int i) {
            this.c = this.a.getString(i);
            return this;
        }
    }

    public Builder getBuilder() {
        return this.b;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.layout_dialog);
        LoadingView loadingView = (LoadingView) findViewById(R.id.loadView);
        this.a = loadingView;
        loadingView.setLoadingText(this.b.c);
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.qcwireless.smart.base.dialog.loading.ShapeLoadingDialog.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                ShapeLoadingDialog.this.a.setVisibility(8);
            }
        });
    }

    public void setLoadingText(String str) {
        LoadingView loadingView = this.a;
        if (loadingView != null) {
            loadingView.setLoadingText(str);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.a.setVisibility(0);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        attributes.height = this.b.f - this.b.g;
        getWindow().getDecorView().setPadding(0, 0, 0, 0);
        getWindow().setAttributes(attributes);
    }

    private ShapeLoadingDialog(Builder builder) {
        super(builder.a, R.style.loading_dialog);
        this.b = builder;
        setCancelable(builder.d);
        setCanceledOnTouchOutside(this.b.e);
    }
}
