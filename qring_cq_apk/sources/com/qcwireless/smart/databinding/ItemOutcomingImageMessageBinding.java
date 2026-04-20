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
import com.qcwireless.smart.R;
import com.stfalcon.chatkit.utils.RoundedImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemOutcomingImageMessageBinding implements ViewBinding {
    public final RelativeLayout a;
    public final RoundedImageView b;
    public final View c;
    public final TextView d;

    private ItemOutcomingImageMessageBinding(@NonNull RelativeLayout relativeLayout, @NonNull RoundedImageView roundedImageView, @NonNull View view, @NonNull TextView textView) {
        this.a = relativeLayout;
        this.b = roundedImageView;
        this.c = view;
        this.d = textView;
    }

    @NonNull
    public static ItemOutcomingImageMessageBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.image;
        RoundedImageView roundedImageView = (RoundedImageView) ViewBindings.findChildViewById(view, i);
        if (roundedImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.imageOverlay))) != null) {
            i = R.id.messageTime;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new ItemOutcomingImageMessageBinding((RelativeLayout) view, roundedImageView, viewFindChildViewById, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemOutcomingImageMessageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemOutcomingImageMessageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_outcoming_image_message, viewGroup, false);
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
