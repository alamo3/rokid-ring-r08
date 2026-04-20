package com.qcwireless.smart.base.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.qcksix.smart.base.ktx.NumberExtKt;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.WearingDetectionDialog;
import com.qcwireless.smart.base.ktx.ViewExtKt;
import com.qcwireless.smart.databinding.DialogFragmentWearingDetectionBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 C2\u00020\u0001:\u0002DEB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ0\u0010\u0010\u001a\u00020\u00042!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\u0010\u0010\u0011J0\u0010\u0012\u001a\u00020\u00042!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\u0012\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020!2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0018\u0010.\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00106\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R3\u0010=\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R3\u0010?\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006F"}, d2 = {"Lcom/qcwireless/smart/base/dialog/WearingDetectionDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "", "fillData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "view", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnConfirmListener", "(Lkotlin/jvm/functions/Function1;)V", "setOnCancelListener", "Lkotlin/Function0;", "action", "setOnDismissListener", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onStart", "", "a", "Ljava/lang/String;", "title", "b", "content", "c", "confirmMessage", "d", "cancelMessage", "", "e", "Z", "hideCancelButton", "f", "cancelable", "g", "canceledOnTouchOutside", "Lcom/qcwireless/smart/databinding/DialogFragmentWearingDetectionBinding;", "h", "Lcom/qcwireless/smart/databinding/DialogFragmentWearingDetectionBinding;", "binding", "i", "Lkotlin/jvm/functions/Function1;", "onConfirm", "j", "onCancel", "k", "Lkotlin/jvm/functions/Function0;", "dismiss", "l", "Builder", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WearingDetectionDialog extends DialogFragment {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String content;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String confirmMessage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String cancelMessage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean hideCancelButton;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean cancelable = true;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean canceledOnTouchOutside = true;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public DialogFragmentWearingDetectionBinding binding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Function1 onConfirm;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Function1 onCancel;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Function0 dismiss;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0007J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0012J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/qcwireless/smart/base/dialog/WearingDetectionDialog$Builder;", "", "<init>", "()V", "", "cancelable", "isCancelable", "(Z)Lcom/qcwireless/smart/base/dialog/WearingDetectionDialog$Builder;", "hideCancelButton", "", "margin", "titleMarginTop", "(I)Lcom/qcwireless/smart/base/dialog/WearingDetectionDialog$Builder;", "canceledOnTouchOutside", "isCanceledOnTouchOutside", "", "content", "setContent", "(Ljava/lang/String;)Lcom/qcwireless/smart/base/dialog/WearingDetectionDialog$Builder;", "title", "setTitle", "msg", "setConfirmMessage", "setCancelMessage", "Lcom/qcwireless/smart/base/dialog/WearingDetectionDialog;", "build", "()Lcom/qcwireless/smart/base/dialog/WearingDetectionDialog;", "a", "Ljava/lang/String;", "b", "c", "confirmMessage", "d", "cancelMessage", "e", "Ljava/lang/Boolean;", "f", "g", "Z", "h", "I", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String content;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public String confirmMessage;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public String cancelMessage;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public Boolean cancelable;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public Boolean canceledOnTouchOutside;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public boolean hideCancelButton;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int titleMarginTop = NumberExtKt.getDp(26);

        @NotNull
        public final WearingDetectionDialog build() {
            WearingDetectionDialog wearingDetectionDialogNewInstance = WearingDetectionDialog.INSTANCE.newInstance();
            Bundle bundle = new Bundle();
            String str = this.content;
            if (str != null) {
                bundle.putString("dialog_content", str);
            }
            String str2 = this.title;
            if (str2 != null) {
                bundle.putString("dialog_title", str2);
            }
            String str3 = this.confirmMessage;
            if (str3 != null) {
                bundle.putString("dialog_confirm_msg", str3);
            }
            String str4 = this.cancelMessage;
            if (str4 != null) {
                bundle.putString("dialog_cancel_msg", str4);
            }
            Boolean bool = this.cancelable;
            if (bool != null) {
                bundle.putBoolean("dialog_cancelable", bool.booleanValue());
            }
            Boolean bool2 = this.canceledOnTouchOutside;
            if (bool2 != null) {
                bundle.putBoolean("dialog_cancelable_outside", bool2.booleanValue());
            }
            bundle.putInt("dialog_title_margin_top", this.titleMarginTop);
            bundle.putBoolean("dialog_hide_cancel_button", this.hideCancelButton);
            wearingDetectionDialogNewInstance.setArguments(bundle);
            return wearingDetectionDialogNewInstance;
        }

        @NotNull
        public final Builder hideCancelButton(boolean hideCancelButton) {
            this.hideCancelButton = hideCancelButton;
            return this;
        }

        @NotNull
        public final Builder isCancelable(boolean cancelable) {
            this.cancelable = Boolean.valueOf(cancelable);
            return this;
        }

        @NotNull
        public final Builder isCanceledOnTouchOutside(boolean canceledOnTouchOutside) {
            this.canceledOnTouchOutside = Boolean.valueOf(canceledOnTouchOutside);
            return this;
        }

        @NotNull
        public final Builder setCancelMessage(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.cancelMessage = msg;
            return this;
        }

        @NotNull
        public final Builder setConfirmMessage(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.confirmMessage = msg;
            return this;
        }

        @NotNull
        public final Builder setContent(@NotNull String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
            return this;
        }

        @NotNull
        public final Builder setTitle(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            return this;
        }

        @NotNull
        public final Builder titleMarginTop(int margin) {
            this.titleMarginTop = margin;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/base/dialog/WearingDetectionDialog$Companion;", "", "()V", "DIALOG_CANCELABLE", "", "DIALOG_CANCELABLE_OUTSIDE", "DIALOG_CANCEL_MSG", "DIALOG_CONFIRM_MSG", "DIALOG_CONTENT", "DIALOG_HIDE_CANCEL_BUTTON", "DIALOG_TITLE", "DIALOG_TITLE_MARGIN_TOP", "newInstance", "Lcom/qcwireless/smart/base/dialog/WearingDetectionDialog;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WearingDetectionDialog newInstance() {
            return new WearingDetectionDialog();
        }

        private Companion() {
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void fillData() {
        DialogFragmentWearingDetectionBinding dialogFragmentWearingDetectionBinding = this.binding;
        DialogFragmentWearingDetectionBinding dialogFragmentWearingDetectionBinding2 = null;
        if (dialogFragmentWearingDetectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogFragmentWearingDetectionBinding = null;
        }
        ImageView ivClose = dialogFragmentWearingDetectionBinding.b;
        Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
        ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k4.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearingDetectionDialog.fillData$lambda$2(this.a, view);
            }
        });
        DialogFragmentWearingDetectionBinding dialogFragmentWearingDetectionBinding3 = this.binding;
        if (dialogFragmentWearingDetectionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogFragmentWearingDetectionBinding3 = null;
        }
        ViewExtKt.goneOrVisible(dialogFragmentWearingDetectionBinding3.c, !this.hideCancelButton);
        DialogFragmentWearingDetectionBinding dialogFragmentWearingDetectionBinding4 = this.binding;
        if (dialogFragmentWearingDetectionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogFragmentWearingDetectionBinding4 = null;
        }
        dialogFragmentWearingDetectionBinding4.f.setText(this.title);
        dialogFragmentWearingDetectionBinding4.e.setText(this.content);
        dialogFragmentWearingDetectionBinding4.d.setText(this.confirmMessage);
        dialogFragmentWearingDetectionBinding4.c.setText(this.cancelMessage);
        DialogFragmentWearingDetectionBinding dialogFragmentWearingDetectionBinding5 = this.binding;
        if (dialogFragmentWearingDetectionBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogFragmentWearingDetectionBinding5 = null;
        }
        dialogFragmentWearingDetectionBinding5.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k4.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearingDetectionDialog.fillData$lambda$4(this.a, view);
            }
        });
        DialogFragmentWearingDetectionBinding dialogFragmentWearingDetectionBinding6 = this.binding;
        if (dialogFragmentWearingDetectionBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogFragmentWearingDetectionBinding2 = dialogFragmentWearingDetectionBinding6;
        }
        dialogFragmentWearingDetectionBinding2.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k4.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearingDetectionDialog.fillData$lambda$5(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fillData$lambda$2(WearingDetectionDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fillData$lambda$4(WearingDetectionDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1 function1 = this$0.onConfirm;
        if (function1 != null) {
            Intrinsics.checkNotNull(view);
            function1.invoke(view);
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fillData$lambda$5(WearingDetectionDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1 function1 = this$0.onCancel;
        if (function1 != null) {
            Intrinsics.checkNotNull(view);
            function1.invoke(view);
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateDialog$lambda$1(WearingDetectionDialog this$0, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return i == 4 && !this$0.cancelable;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, R.style.Customer_Dialog);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.content = arguments.getString("dialog_content");
            this.title = arguments.getString("dialog_title");
            this.confirmMessage = arguments.getString("dialog_confirm_msg");
            this.cancelMessage = arguments.getString("dialog_cancel_msg");
            this.cancelable = arguments.getBoolean("dialog_cancelable", true);
            this.canceledOnTouchOutside = arguments.getBoolean("dialog_cancelable_outside", true);
            this.hideCancelButton = arguments.getBoolean("dialog_hide_cancel_button");
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(this.cancelable);
        dialogOnCreateDialog.setCanceledOnTouchOutside(this.canceledOnTouchOutside);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.realsil.sdk.bbpro.k4.c0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return WearingDetectionDialog.onCreateDialog$lambda$1(this.a, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        DialogFragmentWearingDetectionBinding dialogFragmentWearingDetectionBindingInflate = DialogFragmentWearingDetectionBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogFragmentWearingDetectionBindingInflate, "inflate(...)");
        this.binding = dialogFragmentWearingDetectionBindingInflate;
        fillData();
        DialogFragmentWearingDetectionBinding dialogFragmentWearingDetectionBinding = this.binding;
        if (dialogFragmentWearingDetectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogFragmentWearingDetectionBinding = null;
        }
        ConstraintLayout root = dialogFragmentWearingDetectionBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function0 function0 = this.dismiss;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
    }

    public final void setOnCancelListener(@NotNull Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onCancel = listener;
    }

    public final void setOnConfirmListener(@NotNull Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onConfirm = listener;
    }

    public final void setOnDismissListener(@NotNull Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.dismiss = action;
    }
}
