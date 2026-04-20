package com.qcwireless.smart.ui.config.supdia;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.qcwireless.smart.ui.config.supdia.SuperDialog;
import com.qcwireless.smart.ui.config.supdia.auto.AutoUtils;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContent;
import com.qcwireless.smart.ui.config.supdia.view.Controller;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
abstract class BaseDialog extends DialogFragment {
    public Controller.Params a;

    public static class Builder<T extends Builder> implements Serializable {
        protected Controller.Params mParams;

        public Builder(FragmentActivity fragmentActivity) {
            this.mParams = new Controller.Params(fragmentActivity);
        }

        public void checkBuilderParams() {
            Controller.Params params = this.mParams;
            if (params.mProviderContent == null) {
                throw new IllegalArgumentException("message is empty, please set");
            }
            float f = params.mAlpha;
            if (f < 0.0f || f > 1.0f) {
                throw new IllegalArgumentException("alpha is 0.0 to 1.0, please setAlpha");
            }
            float f2 = params.mWidth;
            if (f2 < 0.0f || f2 > 1.0f) {
                throw new IllegalArgumentException("width is 0.0 to 1.0, please setWidth");
            }
        }

        public T setAlpha(@FloatRange(from = 0.0d, to = 1.0d) float f) {
            this.mParams.mAlpha = f;
            return this;
        }

        public T setBackgroundColor(@ColorInt int i) {
            this.mParams.mBackgroundColor = i;
            return this;
        }

        public T setCancelable(boolean z) {
            this.mParams.mCancelable = z;
            return this;
        }

        public T setCanceledOnTouchOutside(boolean z) {
            this.mParams.mCanceledOnTouchOutside = z;
            return this;
        }

        public T setConfigDialog(SuperDialog.ConfigDialog configDialog) {
            this.mParams.mConfigDialog = configDialog;
            return this;
        }

        public T setDimEnabled(boolean z) {
            this.mParams.isDimEnabled = z;
            return this;
        }

        public T setGravity(int i) {
            this.mParams.mGravity = i;
            return this;
        }

        public T setItemsBottomMargin(int i) {
            this.mParams.mItemsBottomMargin = i;
            return this;
        }

        public T setPadding(int i, int i2, int i3, int i4) {
            this.mParams.mPadding = new int[]{i, i2, i3, i4};
            return this;
        }

        public T setRadius(int i) {
            this.mParams.mRadius = i;
            return this;
        }

        public T setShowAsDropDown(View view) {
            this.mParams.mAsDropDownAnchor = view;
            return this;
        }

        public T setShowAtLocation(int i, int i2, int i3) {
            if (i <= 0) {
                i = 8388659;
            }
            Controller.Params params = this.mParams;
            params.mAtLocationGravity = i;
            params.x = i2;
            params.y = i3;
            return this;
        }

        public T setWidth(@FloatRange(from = 0.0d, to = 1.0d) float f) {
            this.mParams.mWidth = f;
            return this;
        }

        public T setWindowAnimations(int i) {
            this.mParams.mAnimStyle = i;
            return this;
        }

        public T setShowAsDropDown(View view, int i, int i2) {
            Controller.Params params = this.mParams;
            params.mAsDropDownAnchor = view;
            params.x = i;
            params.y = i2;
            return this;
        }
    }

    private int getSystemBarHeight() {
        Rect rect = new Rect();
        this.a.mActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    private int getSystemTitleHeight() {
        Rect rect = new Rect();
        this.a.mActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        Rect rect2 = new Rect();
        this.a.mActivity.getWindow().findViewById(R.id.content).getDrawingRect(rect2);
        return rect.height() - rect2.height();
    }

    private void setDialogGravity(Dialog dialog) {
        Window window = dialog.getWindow();
        window.setBackgroundDrawableResource(R.color.transparent);
        WindowManager.LayoutParams attributes = window.getAttributes();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f = displayMetrics.widthPixels;
        Controller.Params params = this.a;
        attributes.width = (int) (f * params.mWidth);
        View view = params.mAsDropDownAnchor;
        if (view != null) {
            attributes.gravity = 8388659;
            int height = view.getHeight();
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            Controller.Params params2 = this.a;
            attributes.x = params2.x + i;
            attributes.y = ((params2.y + i2) + height) - getSystemBarHeight();
        } else {
            int i3 = params.mAtLocationGravity;
            if (i3 != 0) {
                attributes.gravity = i3;
                attributes.x = params.x;
                attributes.y = params.y - getSystemBarHeight();
            } else {
                attributes.gravity = params.mGravity;
                if (params.mProviderContent.getMode() == ProviderContent.Mode.MULTIPLE && attributes.gravity == 80) {
                    attributes.y = 20;
                }
            }
        }
        int[] iArr2 = this.a.mPadding;
        if (iArr2 != null) {
            attributes.width = -1;
            window.getDecorView().setPadding(AutoUtils.scaleValue(iArr2[0]), AutoUtils.scaleValue(iArr2[1]), AutoUtils.scaleValue(iArr2[2]), AutoUtils.scaleValue(iArr2[3]));
        }
        int i4 = this.a.mAnimStyle;
        if (i4 != 0) {
            window.setWindowAnimations(i4);
        }
        if (this.a.isDimEnabled) {
            window.addFlags(2);
        } else {
            window.clearFlags(2);
        }
        SuperDialog.ConfigDialog configDialog = this.a.mConfigDialog;
        if (configDialog != null) {
            configDialog.onConfig(dialog, window, attributes, displayMetrics);
        }
        window.setAttributes(attributes);
    }

    public abstract View createView();

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setView(createView());
        AlertDialog alertDialogCreate = builder.create();
        Controller.Params params = this.a;
        if (params != null) {
            params.mDialogFragment = this;
            alertDialogCreate.setCanceledOnTouchOutside(params.mCanceledOnTouchOutside);
        }
        return alertDialogCreate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.a = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Controller.Params params;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (params = this.a) == null) {
            return;
        }
        setCancelable(params.mCancelable);
        setDialogGravity(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.setTransition(4097);
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
