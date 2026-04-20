package com.stfalcon.chatkit.messages;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.gms.common.ConnectionResult;
import com.stfalcon.chatkit.commons.Style;

/* JADX INFO: loaded from: classes4.dex */
class MessageInputStyle extends Style {
    public int A;
    public String B;
    public String C;
    public int D;
    public int E;
    public int F;
    public Drawable G;
    public Drawable H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    private MessageInputStyle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private Drawable getSelector(@ColorInt int i, @ColorInt int i2, @ColorInt int i3, @DrawableRes int i4) {
        Drawable drawableMutate = DrawableCompat.wrap(getVectorDrawable(i4)).mutate();
        DrawableCompat.setTintList(drawableMutate, new ColorStateList(new int[][]{new int[]{R.attr.state_enabled, -16842919}, new int[]{R.attr.state_enabled, R.attr.state_pressed}, new int[]{-16842910}}, new int[]{i, i2, i3}));
        return drawableMutate;
    }

    public static MessageInputStyle parse(Context context, AttributeSet attributeSet) {
        MessageInputStyle messageInputStyle = new MessageInputStyle(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.qcwireless.smart.R.styleable.MessageInput);
        messageInputStyle.d = typedArrayObtainStyledAttributes.getBoolean(com.qcwireless.smart.R.styleable.MessageInput_showAttachmentButton, false);
        messageInputStyle.e = typedArrayObtainStyledAttributes.getResourceId(com.qcwireless.smart.R.styleable.MessageInput_attachmentButtonBackground, -1);
        messageInputStyle.f = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_attachmentButtonDefaultBgColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.white_four));
        messageInputStyle.g = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_attachmentButtonDefaultBgPressedColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.white_five));
        messageInputStyle.h = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_attachmentButtonDefaultBgDisabledColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.transparent));
        messageInputStyle.i = typedArrayObtainStyledAttributes.getResourceId(com.qcwireless.smart.R.styleable.MessageInput_attachmentButtonIcon, -1);
        messageInputStyle.j = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_attachmentButtonDefaultIconColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.cornflower_blue_two));
        messageInputStyle.k = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_attachmentButtonDefaultIconPressedColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.cornflower_blue_two_dark));
        messageInputStyle.l = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_attachmentButtonDefaultIconDisabledColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.cornflower_blue_light_40));
        messageInputStyle.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessageInput_attachmentButtonWidth, messageInputStyle.getDimension(com.qcwireless.smart.R.dimen.input_button_width));
        messageInputStyle.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessageInput_attachmentButtonHeight, messageInputStyle.getDimension(com.qcwireless.smart.R.dimen.input_button_height));
        messageInputStyle.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessageInput_attachmentButtonMargin, messageInputStyle.getDimension(com.qcwireless.smart.R.dimen.input_button_margin));
        messageInputStyle.p = typedArrayObtainStyledAttributes.getResourceId(com.qcwireless.smart.R.styleable.MessageInput_inputButtonBackground, -1);
        messageInputStyle.q = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_inputButtonDefaultBgColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.cornflower_blue_two));
        messageInputStyle.r = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_inputButtonDefaultBgPressedColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.cornflower_blue_two_dark));
        messageInputStyle.s = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_inputButtonDefaultBgDisabledColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.white_four));
        messageInputStyle.t = typedArrayObtainStyledAttributes.getResourceId(com.qcwireless.smart.R.styleable.MessageInput_inputButtonIcon, -1);
        messageInputStyle.u = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_inputButtonDefaultIconColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.white));
        messageInputStyle.v = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_inputButtonDefaultIconPressedColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.white));
        messageInputStyle.w = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_inputButtonDefaultIconDisabledColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.warm_grey));
        messageInputStyle.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessageInput_inputButtonWidth, messageInputStyle.getDimension(com.qcwireless.smart.R.dimen.input_button_width));
        messageInputStyle.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessageInput_inputButtonHeight, messageInputStyle.getDimension(com.qcwireless.smart.R.dimen.input_button_height));
        messageInputStyle.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessageInput_inputButtonMargin, messageInputStyle.getDimension(com.qcwireless.smart.R.dimen.input_button_margin));
        messageInputStyle.A = typedArrayObtainStyledAttributes.getInt(com.qcwireless.smart.R.styleable.MessageInput_inputMaxLines, 5);
        messageInputStyle.B = typedArrayObtainStyledAttributes.getString(com.qcwireless.smart.R.styleable.MessageInput_inputHint);
        messageInputStyle.C = typedArrayObtainStyledAttributes.getString(com.qcwireless.smart.R.styleable.MessageInput_inputText);
        messageInputStyle.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessageInput_inputTextSize, messageInputStyle.getDimension(com.qcwireless.smart.R.dimen.input_text_size));
        messageInputStyle.E = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_inputTextColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.dark_grey_two));
        messageInputStyle.F = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessageInput_inputHintColor, messageInputStyle.getColor(com.qcwireless.smart.R.color.warm_grey_three));
        messageInputStyle.G = typedArrayObtainStyledAttributes.getDrawable(com.qcwireless.smart.R.styleable.MessageInput_inputBackground);
        messageInputStyle.H = typedArrayObtainStyledAttributes.getDrawable(com.qcwireless.smart.R.styleable.MessageInput_inputCursorDrawable);
        messageInputStyle.M = typedArrayObtainStyledAttributes.getInt(com.qcwireless.smart.R.styleable.MessageInput_delayTypingStatus, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        typedArrayObtainStyledAttributes.recycle();
        messageInputStyle.I = messageInputStyle.getDimension(com.qcwireless.smart.R.dimen.input_padding_left);
        messageInputStyle.J = messageInputStyle.getDimension(com.qcwireless.smart.R.dimen.input_padding_right);
        messageInputStyle.K = messageInputStyle.getDimension(com.qcwireless.smart.R.dimen.input_padding_top);
        messageInputStyle.L = messageInputStyle.getDimension(com.qcwireless.smart.R.dimen.input_padding_bottom);
        return messageInputStyle;
    }

    public Drawable getAttachmentButtonBackground() {
        int i = this.e;
        return i == -1 ? getSelector(this.f, this.g, this.h, com.qcwireless.smart.R.mipmap.mask) : getDrawable(i);
    }

    public int getAttachmentButtonHeight() {
        return this.n;
    }

    public Drawable getAttachmentButtonIcon() {
        int i = this.i;
        return i == -1 ? getSelector(this.j, this.k, this.l, com.qcwireless.smart.R.mipmap.ic_add_attachment) : getDrawable(i);
    }

    public int getAttachmentButtonMargin() {
        return this.o;
    }

    public int getAttachmentButtonWidth() {
        return this.m;
    }

    public int getDelayTypingStatus() {
        return this.M;
    }

    public Drawable getInputBackground() {
        return this.G;
    }

    public Drawable getInputButtonBackground() {
        int i = this.p;
        return i == -1 ? getSelector(this.q, this.r, this.s, com.qcwireless.smart.R.mipmap.mask) : getDrawable(i);
    }

    public int getInputButtonHeight() {
        return this.y;
    }

    public Drawable getInputButtonIcon() {
        int i = this.t;
        return i == -1 ? getSelector(this.u, this.v, this.w, com.qcwireless.smart.R.mipmap.ic_send) : getDrawable(i);
    }

    public int getInputButtonMargin() {
        return this.z;
    }

    public int getInputButtonWidth() {
        return this.x;
    }

    public Drawable getInputCursorDrawable() {
        return this.H;
    }

    public int getInputDefaultPaddingBottom() {
        return this.L;
    }

    public int getInputDefaultPaddingLeft() {
        return this.I;
    }

    public int getInputDefaultPaddingRight() {
        return this.J;
    }

    public int getInputDefaultPaddingTop() {
        return this.K;
    }

    public String getInputHint() {
        return this.B;
    }

    public int getInputHintColor() {
        return this.F;
    }

    public int getInputMaxLines() {
        return this.A;
    }

    public String getInputText() {
        return this.C;
    }

    public int getInputTextColor() {
        return this.E;
    }

    public int getInputTextSize() {
        return this.D;
    }

    public boolean showAttachmentButton() {
        return this.d;
    }
}
