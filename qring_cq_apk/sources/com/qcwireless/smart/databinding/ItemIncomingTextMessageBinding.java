package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.flexbox.FlexboxLayout;
import com.qcwireless.smart.R;
import com.stfalcon.chatkit.utils.ShapeImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemIncomingTextMessageBinding implements ViewBinding {
    public final RelativeLayout a;
    public final FlexboxLayout b;
    public final TextView c;
    public final TextView d;
    public final ShapeImageView e;

    private ItemIncomingTextMessageBinding(@NonNull RelativeLayout relativeLayout, @NonNull FlexboxLayout flexboxLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ShapeImageView shapeImageView) {
        this.a = relativeLayout;
        this.b = flexboxLayout;
        this.c = textView;
        this.d = textView2;
        this.e = shapeImageView;
    }

    @NonNull
    public static ItemIncomingTextMessageBinding bind(@NonNull View view) {
        int i = R.id.bubble;
        FlexboxLayout flexboxLayout = (FlexboxLayout) ViewBindings.findChildViewById(view, i);
        if (flexboxLayout != null) {
            i = R.id.messageText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.messageTime;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.messageUserAvatar;
                    ShapeImageView shapeImageView = (ShapeImageView) ViewBindings.findChildViewById(view, i);
                    if (shapeImageView != null) {
                        return new ItemIncomingTextMessageBinding((RelativeLayout) view, flexboxLayout, textView, textView2, shapeImageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemIncomingTextMessageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemIncomingTextMessageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_incoming_text_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.a;
    }
}
