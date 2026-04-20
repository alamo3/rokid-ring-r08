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
import com.stfalcon.chatkit.commons.Style;

/* JADX INFO: loaded from: classes4.dex */
public class MessagesListStyle extends Style {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public String Y;
    public int Z;
    public int a0;
    public int b0;
    public Drawable c0;
    public int d;
    public Drawable d0;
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

    private MessagesListStyle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private Drawable getMessageSelector(@ColorInt int i, @ColorInt int i2, @ColorInt int i3, @DrawableRes int i4) {
        Drawable drawableMutate = DrawableCompat.wrap(getVectorDrawable(i4)).mutate();
        DrawableCompat.setTintList(drawableMutate, new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[]{R.attr.state_pressed}, new int[]{-16842919, -16842913}}, new int[]{i2, i3, i}));
        return drawableMutate;
    }

    public static MessagesListStyle parse(Context context, AttributeSet attributeSet) {
        MessagesListStyle messagesListStyle = new MessagesListStyle(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.qcwireless.smart.R.styleable.MessagesList);
        messagesListStyle.d = typedArrayObtainStyledAttributes.getInt(com.qcwireless.smart.R.styleable.MessagesList_textAutoLink, 0);
        messagesListStyle.e = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_incomingTextLinkColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.white_two));
        messagesListStyle.f = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_outcomingTextLinkColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.white_two));
        messagesListStyle.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_incomingAvatarWidth, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_avatar_width));
        messagesListStyle.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_incomingAvatarHeight, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_avatar_height));
        messagesListStyle.i = typedArrayObtainStyledAttributes.getResourceId(com.qcwireless.smart.R.styleable.MessagesList_incomingBubbleDrawable, -1);
        messagesListStyle.j = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_incomingDefaultBubbleColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.white_two));
        messagesListStyle.k = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_incomingDefaultBubblePressedColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.white_two));
        messagesListStyle.l = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_incomingDefaultBubbleSelectedColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.cornflower_blue_two_24));
        messagesListStyle.m = typedArrayObtainStyledAttributes.getResourceId(com.qcwireless.smart.R.styleable.MessagesList_incomingImageOverlayDrawable, -1);
        messagesListStyle.n = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_incomingDefaultImageOverlayPressedColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.transparent));
        messagesListStyle.o = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_incomingDefaultImageOverlaySelectedColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.cornflower_blue_light_40));
        messagesListStyle.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_incomingBubblePaddingLeft, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_padding_left));
        messagesListStyle.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_incomingBubblePaddingRight, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_padding_right));
        messagesListStyle.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_incomingBubblePaddingTop, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_padding_top));
        messagesListStyle.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_incomingBubblePaddingBottom, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_padding_bottom));
        messagesListStyle.t = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_incomingTextColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.dark_grey_two));
        messagesListStyle.u = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_incomingQuestionTextColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.dark_grey_two));
        messagesListStyle.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_incomingTextSize, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_text_size));
        messagesListStyle.w = typedArrayObtainStyledAttributes.getInt(com.qcwireless.smart.R.styleable.MessagesList_incomingTextStyle, 0);
        messagesListStyle.x = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_incomingTimeTextColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.warm_grey_four));
        messagesListStyle.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_incomingTimeTextSize, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_time_text_size));
        messagesListStyle.z = typedArrayObtainStyledAttributes.getInt(com.qcwireless.smart.R.styleable.MessagesList_incomingTimeTextStyle, 0);
        messagesListStyle.A = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_incomingImageTimeTextColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.warm_grey_four));
        messagesListStyle.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_incomingImageTimeTextSize, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_time_text_size));
        messagesListStyle.C = typedArrayObtainStyledAttributes.getInt(com.qcwireless.smart.R.styleable.MessagesList_incomingImageTimeTextStyle, 0);
        messagesListStyle.D = typedArrayObtainStyledAttributes.getResourceId(com.qcwireless.smart.R.styleable.MessagesList_outcomingBubbleDrawable, -1);
        messagesListStyle.E = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_outcomingDefaultBubbleColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.cornflower_blue_two));
        messagesListStyle.F = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_outcomingDefaultBubblePressedColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.cornflower_blue_two));
        messagesListStyle.G = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_outcomingDefaultBubbleSelectedColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.cornflower_blue_two_24));
        messagesListStyle.H = typedArrayObtainStyledAttributes.getResourceId(com.qcwireless.smart.R.styleable.MessagesList_outcomingImageOverlayDrawable, -1);
        messagesListStyle.I = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_outcomingDefaultImageOverlayPressedColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.transparent));
        messagesListStyle.J = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_outcomingDefaultImageOverlaySelectedColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.cornflower_blue_light_40));
        messagesListStyle.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_outcomingBubblePaddingLeft, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_padding_left));
        messagesListStyle.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_outcomingBubblePaddingRight, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_padding_right));
        messagesListStyle.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_outcomingBubblePaddingTop, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_padding_top));
        messagesListStyle.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_outcomingBubblePaddingBottom, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_padding_bottom));
        messagesListStyle.O = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_outcomingTextColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.white));
        messagesListStyle.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_outcomingTextSize, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_text_size));
        messagesListStyle.Q = typedArrayObtainStyledAttributes.getInt(com.qcwireless.smart.R.styleable.MessagesList_outcomingTextStyle, 0);
        messagesListStyle.R = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_outcomingTimeTextColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.white60));
        messagesListStyle.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_outcomingTimeTextSize, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_time_text_size));
        messagesListStyle.T = typedArrayObtainStyledAttributes.getInt(com.qcwireless.smart.R.styleable.MessagesList_outcomingTimeTextStyle, 0);
        messagesListStyle.U = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_outcomingImageTimeTextColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.warm_grey_four));
        messagesListStyle.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_outcomingImageTimeTextSize, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_time_text_size));
        messagesListStyle.W = typedArrayObtainStyledAttributes.getInt(com.qcwireless.smart.R.styleable.MessagesList_outcomingImageTimeTextStyle, 0);
        messagesListStyle.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_dateHeaderPadding, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_date_header_padding));
        messagesListStyle.Y = typedArrayObtainStyledAttributes.getString(com.qcwireless.smart.R.styleable.MessagesList_dateHeaderFormat);
        messagesListStyle.Z = typedArrayObtainStyledAttributes.getColor(com.qcwireless.smart.R.styleable.MessagesList_dateHeaderTextColor, messagesListStyle.getColor(com.qcwireless.smart.R.color.warm_grey_two));
        messagesListStyle.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.qcwireless.smart.R.styleable.MessagesList_dateHeaderTextSize, messagesListStyle.getDimension(com.qcwireless.smart.R.dimen.message_date_header_text_size));
        messagesListStyle.b0 = typedArrayObtainStyledAttributes.getInt(com.qcwireless.smart.R.styleable.MessagesList_dateHeaderTextStyle, 0);
        typedArrayObtainStyledAttributes.recycle();
        return messagesListStyle;
    }

    public String getDateHeaderFormat() {
        return this.Y;
    }

    public int getDateHeaderPadding() {
        return this.X;
    }

    public int getDateHeaderTextColor() {
        return this.Z;
    }

    public int getDateHeaderTextSize() {
        return this.a0;
    }

    public int getDateHeaderTextStyle() {
        return this.b0;
    }

    public Drawable getInComing() {
        return this.c0;
    }

    public int getIncomingAvatarHeight() {
        return this.h;
    }

    public int getIncomingAvatarWidth() {
        return this.g;
    }

    public Drawable getIncomingBubbleDrawable() {
        int i = this.i;
        return i == -1 ? getMessageSelector(this.j, this.l, this.k, com.qcwireless.smart.R.drawable.shape_incoming_message) : getDrawable(i);
    }

    public int getIncomingDefaultBubblePaddingBottom() {
        return this.s;
    }

    public int getIncomingDefaultBubblePaddingLeft() {
        return this.p;
    }

    public int getIncomingDefaultBubblePaddingRight() {
        return this.q;
    }

    public int getIncomingDefaultBubblePaddingTop() {
        return this.r;
    }

    public Drawable getIncomingImageOverlayDrawable() {
        int i = this.m;
        return i == -1 ? getMessageSelector(0, this.o, this.n, com.qcwireless.smart.R.drawable.shape_incoming_message) : getDrawable(i);
    }

    public int getIncomingImageTimeTextColor() {
        return this.A;
    }

    public int getIncomingImageTimeTextSize() {
        return this.B;
    }

    public int getIncomingImageTimeTextStyle() {
        return this.C;
    }

    public int getIncomingQuestionTextColor() {
        return this.u;
    }

    public int getIncomingTextColor() {
        return this.t;
    }

    public int getIncomingTextLinkColor() {
        return this.e;
    }

    public int getIncomingTextSize() {
        return this.v;
    }

    public int getIncomingTextStyle() {
        return this.w;
    }

    public int getIncomingTimeTextColor() {
        return this.x;
    }

    public int getIncomingTimeTextSize() {
        return this.y;
    }

    public int getIncomingTimeTextStyle() {
        return this.z;
    }

    public Drawable getOutComing() {
        return this.d0;
    }

    public Drawable getOutcomingBubbleDrawable() {
        int i = this.D;
        return i == -1 ? getMessageSelector(this.E, this.G, this.F, com.qcwireless.smart.R.drawable.shape_outcoming_message) : getDrawable(i);
    }

    public int getOutcomingDefaultBubblePaddingBottom() {
        return this.N;
    }

    public int getOutcomingDefaultBubblePaddingLeft() {
        return this.K;
    }

    public int getOutcomingDefaultBubblePaddingRight() {
        return this.L;
    }

    public int getOutcomingDefaultBubblePaddingTop() {
        return this.M;
    }

    public Drawable getOutcomingImageOverlayDrawable() {
        int i = this.H;
        return i == -1 ? getMessageSelector(0, this.J, this.I, com.qcwireless.smart.R.drawable.shape_outcoming_message) : getDrawable(i);
    }

    public int getOutcomingImageTimeTextColor() {
        return this.U;
    }

    public int getOutcomingImageTimeTextSize() {
        return this.V;
    }

    public int getOutcomingImageTimeTextStyle() {
        return this.W;
    }

    public int getOutcomingTextColor() {
        return this.O;
    }

    public int getOutcomingTextLinkColor() {
        return this.f;
    }

    public int getOutcomingTextSize() {
        return this.P;
    }

    public int getOutcomingTextStyle() {
        return this.Q;
    }

    public int getOutcomingTimeTextColor() {
        return this.R;
    }

    public int getOutcomingTimeTextSize() {
        return this.S;
    }

    public int getOutcomingTimeTextStyle() {
        return this.T;
    }

    public int getTextAutoLinkMask() {
        return this.d;
    }

    public void setInComingDrawable(Drawable drawable) {
        this.c0 = drawable;
    }

    public void setIncomingQuestionTextColor(int i) {
        this.u = i;
    }

    public void setOutComingDrawable(Drawable drawable) {
        this.d0 = drawable;
    }
}
