package com.qcwireless.smart.base.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.InputFilter;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public class MuslinEditDialog extends Dialog implements View.OnClickListener {
    public Window a;
    public String b;
    public EditText c;
    public ImageView d;
    public ImageView e;
    public OnTextConfirmListener f;
    public int g;
    public Handler h;

    public interface OnTextConfirmListener {
        void OnConfirm(String str);
    }

    public MuslinEditDialog(Context context, String str) {
        super(context);
        this.g = 20;
        this.h = new Handler() { // from class: com.qcwireless.smart.base.dialog.MuslinEditDialog.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                MuslinEditDialog.this.c.setFocusable(true);
                MuslinEditDialog.this.c.setFocusableInTouchMode(true);
                MuslinEditDialog.this.c.requestFocus();
                ((InputMethodManager) MuslinEditDialog.this.c.getContext().getSystemService("input_method")).showSoftInput(MuslinEditDialog.this.c, 0);
            }
        };
        this.b = (str == null || str.length() == 0) ? "" : str;
    }

    private void initView() {
        this.d = (ImageView) findViewById(R.id.btn_save);
        this.e = (ImageView) findViewById(R.id.btn_cancel);
        this.c = (EditText) findViewById(R.id.name_edt);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.g)});
        this.c.setText(this.b);
        EditText editText = this.c;
        editText.setSelection(editText.length());
    }

    public boolean getDimEnabled() {
        return true;
    }

    public int getGravity() {
        return 81;
    }

    public int getHeight() {
        return -2;
    }

    public int getWidth() {
        return -1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.btn_save) {
            if (id == R.id.btn_cancel) {
                dismiss();
                return;
            }
            return;
        }
        String strTrim = this.c.getText().toString().trim();
        this.b = strTrim;
        String strReplaceAll = strTrim.replaceAll("\n", "");
        this.b = strReplaceAll;
        if (strReplaceAll.length() <= 0) {
            return;
        }
        OnTextConfirmListener onTextConfirmListener = this.f;
        if (onTextConfirmListener != null) {
            onTextConfirmListener.OnConfirm(this.b);
        }
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        setContentView(R.layout.layout_dialog_editview_muslin);
        Window window = getWindow();
        this.a = window;
        window.setBackgroundDrawableResource(android.R.color.transparent);
        this.a.setWindowAnimations(R.style.DialogAnimation);
        if (getDimEnabled()) {
            this.a.addFlags(2);
        } else {
            this.a.clearFlags(2);
        }
        WindowManager.LayoutParams attributes = this.a.getAttributes();
        attributes.width = getWidth();
        attributes.height = getHeight();
        attributes.gravity = getGravity();
        onWindowAttributesChanged(attributes);
        initView();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            this.h.sendEmptyMessageDelayed(0, 500L);
        }
    }

    public void setOnTextConfirmListener(OnTextConfirmListener onTextConfirmListener) {
        this.f = onTextConfirmListener;
    }

    public MuslinEditDialog(@NonNull Context context) {
        super(context);
        this.g = 20;
        this.h = new Handler() { // from class: com.qcwireless.smart.base.dialog.MuslinEditDialog.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                MuslinEditDialog.this.c.setFocusable(true);
                MuslinEditDialog.this.c.setFocusableInTouchMode(true);
                MuslinEditDialog.this.c.requestFocus();
                ((InputMethodManager) MuslinEditDialog.this.c.getContext().getSystemService("input_method")).showSoftInput(MuslinEditDialog.this.c, 0);
            }
        };
    }

    public MuslinEditDialog(@NonNull Context context, int i) {
        super(context, i);
        this.g = 20;
        this.h = new Handler() { // from class: com.qcwireless.smart.base.dialog.MuslinEditDialog.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                MuslinEditDialog.this.c.setFocusable(true);
                MuslinEditDialog.this.c.setFocusableInTouchMode(true);
                MuslinEditDialog.this.c.requestFocus();
                ((InputMethodManager) MuslinEditDialog.this.c.getContext().getSystemService("input_method")).showSoftInput(MuslinEditDialog.this.c, 0);
            }
        };
    }

    public MuslinEditDialog(@NonNull Context context, boolean z, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.g = 20;
        this.h = new Handler() { // from class: com.qcwireless.smart.base.dialog.MuslinEditDialog.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                MuslinEditDialog.this.c.setFocusable(true);
                MuslinEditDialog.this.c.setFocusableInTouchMode(true);
                MuslinEditDialog.this.c.requestFocus();
                ((InputMethodManager) MuslinEditDialog.this.c.getContext().getSystemService("input_method")).showSoftInput(MuslinEditDialog.this.c, 0);
            }
        };
    }
}
