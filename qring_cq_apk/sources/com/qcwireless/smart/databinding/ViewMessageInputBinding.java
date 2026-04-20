package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewMessageInputBinding implements ViewBinding {
    public final View a;
    public final ImageButton b;
    public final Space c;
    public final EditText d;
    public final ImageButton e;
    public final Space f;

    private ViewMessageInputBinding(@NonNull View view, @NonNull ImageButton imageButton, @NonNull Space space, @NonNull EditText editText, @NonNull ImageButton imageButton2, @NonNull Space space2) {
        this.a = view;
        this.b = imageButton;
        this.c = space;
        this.d = editText;
        this.e = imageButton2;
        this.f = space2;
    }

    @NonNull
    public static ViewMessageInputBinding bind(@NonNull View view) {
        int i = R.id.attachmentButton;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.attachmentButtonSpace;
            Space space = (Space) ViewBindings.findChildViewById(view, i);
            if (space != null) {
                i = R.id.messageInput;
                EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                if (editText != null) {
                    i = R.id.messageSendButton;
                    ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton2 != null) {
                        i = R.id.sendButtonSpace;
                        Space space2 = (Space) ViewBindings.findChildViewById(view, i);
                        if (space2 != null) {
                            return new ViewMessageInputBinding(view, imageButton, space, editText, imageButton2, space2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewMessageInputBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_message_input, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
