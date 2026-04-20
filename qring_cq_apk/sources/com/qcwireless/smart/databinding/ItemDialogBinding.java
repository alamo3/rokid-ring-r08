package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.stfalcon.chatkit.utils.ShapeImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemDialogBinding implements ViewBinding {
    public final FrameLayout a;
    public final ShapeImageView b;
    public final RelativeLayout c;
    public final TextView d;
    public final View e;
    public final FrameLayout f;
    public final TextView g;
    public final ShapeImageView h;
    public final TextView i;
    public final FrameLayout j;
    public final TextView k;

    private ItemDialogBinding(@NonNull FrameLayout frameLayout, @NonNull ShapeImageView shapeImageView, @NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull View view, @NonNull FrameLayout frameLayout2, @NonNull TextView textView2, @NonNull ShapeImageView shapeImageView2, @NonNull TextView textView3, @NonNull FrameLayout frameLayout3, @NonNull TextView textView4) {
        this.a = frameLayout;
        this.b = shapeImageView;
        this.c = relativeLayout;
        this.d = textView;
        this.e = view;
        this.f = frameLayout2;
        this.g = textView2;
        this.h = shapeImageView2;
        this.i = textView3;
        this.j = frameLayout3;
        this.k = textView4;
    }

    @NonNull
    public static ItemDialogBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.dialogAvatar;
        ShapeImageView shapeImageView = (ShapeImageView) ViewBindings.findChildViewById(view, i);
        if (shapeImageView != null) {
            i = R.id.dialogContainer;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
            if (relativeLayout != null) {
                i = R.id.dialogDate;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dialogDivider))) != null) {
                    i = R.id.dialogDividerContainer;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.dialogLastMessage;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.dialogLastMessageUserAvatar;
                            ShapeImageView shapeImageView2 = (ShapeImageView) ViewBindings.findChildViewById(view, i);
                            if (shapeImageView2 != null) {
                                i = R.id.dialogName;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    FrameLayout frameLayout2 = (FrameLayout) view;
                                    i = R.id.dialogUnreadBubble;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView4 != null) {
                                        return new ItemDialogBinding(frameLayout2, shapeImageView, relativeLayout, textView, viewFindChildViewById, frameLayout, textView2, shapeImageView2, textView3, frameLayout2, textView4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemDialogBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.a;
    }
}
