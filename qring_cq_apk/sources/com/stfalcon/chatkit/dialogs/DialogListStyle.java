package com.stfalcon.chatkit.dialogs;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.qcwireless.smart.R;
import com.stfalcon.chatkit.commons.Style;

/* JADX INFO: loaded from: classes4.dex */
class DialogListStyle extends Style {
    public int A;
    public int B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int d;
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
    public boolean s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public boolean z;

    private DialogListStyle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static DialogListStyle parse(Context context, AttributeSet attributeSet) {
        DialogListStyle dialogListStyle = new DialogListStyle(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DialogsList);
        dialogListStyle.G = typedArrayObtainStyledAttributes.getColor(R.styleable.DialogsList_dialogItemBackground, dialogListStyle.getColor(R.color.transparent));
        dialogListStyle.H = typedArrayObtainStyledAttributes.getColor(R.styleable.DialogsList_dialogUnreadItemBackground, dialogListStyle.getColor(R.color.transparent));
        dialogListStyle.d = typedArrayObtainStyledAttributes.getColor(R.styleable.DialogsList_dialogTitleTextColor, dialogListStyle.getColor(R.color.dialog_title_text));
        dialogListStyle.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialogsList_dialogTitleTextSize, context.getResources().getDimensionPixelSize(R.dimen.dialog_title_text_size));
        dialogListStyle.f = typedArrayObtainStyledAttributes.getInt(R.styleable.DialogsList_dialogTitleTextStyle, 0);
        dialogListStyle.g = typedArrayObtainStyledAttributes.getColor(R.styleable.DialogsList_dialogUnreadTitleTextColor, dialogListStyle.getColor(R.color.dialog_title_text));
        dialogListStyle.h = typedArrayObtainStyledAttributes.getInt(R.styleable.DialogsList_dialogUnreadTitleTextStyle, 0);
        dialogListStyle.i = typedArrayObtainStyledAttributes.getColor(R.styleable.DialogsList_dialogMessageTextColor, dialogListStyle.getColor(R.color.dialog_message_text));
        dialogListStyle.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialogsList_dialogMessageTextSize, context.getResources().getDimensionPixelSize(R.dimen.dialog_message_text_size));
        dialogListStyle.k = typedArrayObtainStyledAttributes.getInt(R.styleable.DialogsList_dialogMessageTextStyle, 0);
        dialogListStyle.l = typedArrayObtainStyledAttributes.getColor(R.styleable.DialogsList_dialogUnreadMessageTextColor, dialogListStyle.getColor(R.color.dialog_message_text));
        dialogListStyle.m = typedArrayObtainStyledAttributes.getInt(R.styleable.DialogsList_dialogUnreadMessageTextStyle, 0);
        dialogListStyle.n = typedArrayObtainStyledAttributes.getColor(R.styleable.DialogsList_dialogDateColor, dialogListStyle.getColor(R.color.dialog_date_text));
        dialogListStyle.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialogsList_dialogDateSize, context.getResources().getDimensionPixelSize(R.dimen.dialog_date_text_size));
        dialogListStyle.p = typedArrayObtainStyledAttributes.getInt(R.styleable.DialogsList_dialogDateStyle, 0);
        dialogListStyle.q = typedArrayObtainStyledAttributes.getColor(R.styleable.DialogsList_dialogUnreadDateColor, dialogListStyle.getColor(R.color.dialog_date_text));
        dialogListStyle.r = typedArrayObtainStyledAttributes.getInt(R.styleable.DialogsList_dialogUnreadDateStyle, 0);
        dialogListStyle.s = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DialogsList_dialogUnreadBubbleEnabled, true);
        dialogListStyle.w = typedArrayObtainStyledAttributes.getColor(R.styleable.DialogsList_dialogUnreadBubbleBackgroundColor, dialogListStyle.getColor(R.color.dialog_unread_bubble));
        dialogListStyle.t = typedArrayObtainStyledAttributes.getColor(R.styleable.DialogsList_dialogUnreadBubbleTextColor, dialogListStyle.getColor(R.color.dialog_unread_text));
        dialogListStyle.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialogsList_dialogUnreadBubbleTextSize, context.getResources().getDimensionPixelSize(R.dimen.dialog_unread_bubble_text_size));
        dialogListStyle.v = typedArrayObtainStyledAttributes.getInt(R.styleable.DialogsList_dialogUnreadBubbleTextStyle, 0);
        dialogListStyle.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialogsList_dialogAvatarWidth, context.getResources().getDimensionPixelSize(R.dimen.dialog_avatar_width));
        dialogListStyle.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialogsList_dialogAvatarHeight, context.getResources().getDimensionPixelSize(R.dimen.dialog_avatar_height));
        dialogListStyle.z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DialogsList_dialogMessageAvatarEnabled, true);
        dialogListStyle.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialogsList_dialogMessageAvatarWidth, context.getResources().getDimensionPixelSize(R.dimen.dialog_last_message_avatar_width));
        dialogListStyle.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialogsList_dialogMessageAvatarHeight, context.getResources().getDimensionPixelSize(R.dimen.dialog_last_message_avatar_height));
        dialogListStyle.C = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DialogsList_dialogDividerEnabled, true);
        dialogListStyle.D = typedArrayObtainStyledAttributes.getColor(R.styleable.DialogsList_dialogDividerColor, dialogListStyle.getColor(R.color.dialog_divider));
        dialogListStyle.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialogsList_dialogDividerLeftPadding, context.getResources().getDimensionPixelSize(R.dimen.dialog_divider_margin_left));
        dialogListStyle.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.DialogsList_dialogDividerRightPadding, context.getResources().getDimensionPixelSize(R.dimen.dialog_divider_margin_right));
        typedArrayObtainStyledAttributes.recycle();
        return dialogListStyle;
    }

    public int getDialogAvatarHeight() {
        return this.y;
    }

    public int getDialogAvatarWidth() {
        return this.x;
    }

    public int getDialogDateColor() {
        return this.n;
    }

    public int getDialogDateSize() {
        return this.o;
    }

    public int getDialogDateStyle() {
        return this.p;
    }

    public int getDialogDividerColor() {
        return this.D;
    }

    public int getDialogDividerLeftPadding() {
        return this.E;
    }

    public int getDialogDividerRightPadding() {
        return this.F;
    }

    public int getDialogItemBackground() {
        return this.G;
    }

    public int getDialogMessageAvatarHeight() {
        return this.B;
    }

    public int getDialogMessageAvatarWidth() {
        return this.A;
    }

    public int getDialogMessageTextColor() {
        return this.i;
    }

    public int getDialogMessageTextSize() {
        return this.j;
    }

    public int getDialogMessageTextStyle() {
        return this.k;
    }

    public int getDialogTitleTextColor() {
        return this.d;
    }

    public int getDialogTitleTextSize() {
        return this.e;
    }

    public int getDialogTitleTextStyle() {
        return this.f;
    }

    public int getDialogUnreadBubbleBackgroundColor() {
        return this.w;
    }

    public int getDialogUnreadBubbleTextColor() {
        return this.t;
    }

    public int getDialogUnreadBubbleTextSize() {
        return this.u;
    }

    public int getDialogUnreadBubbleTextStyle() {
        return this.v;
    }

    public int getDialogUnreadDateColor() {
        return this.q;
    }

    public int getDialogUnreadDateStyle() {
        return this.r;
    }

    public int getDialogUnreadItemBackground() {
        return this.H;
    }

    public int getDialogUnreadMessageTextColor() {
        return this.l;
    }

    public int getDialogUnreadMessageTextStyle() {
        return this.m;
    }

    public int getDialogUnreadTitleTextColor() {
        return this.g;
    }

    public int getDialogUnreadTitleTextStyle() {
        return this.h;
    }

    public boolean isDialogDividerEnabled() {
        return this.C;
    }

    public boolean isDialogMessageAvatarEnabled() {
        return this.z;
    }

    public boolean isDialogUnreadBubbleEnabled() {
        return this.s;
    }
}
