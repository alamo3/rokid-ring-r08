package com.qcwireless.smart.ui.newy.link_builder;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.newy.link_builder.Link;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006$"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/TouchableSpan;", "Lcom/qcwireless/smart/ui/newy/link_builder/TouchableBaseSpan;", "Landroid/content/Context;", "context", "Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "link", "<init>", "(Landroid/content/Context;Lcom/qcwireless/smart/ui/newy/link_builder/Link;)V", "", "index", "getDefaultColor", "(Landroid/content/Context;I)I", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "onLongClick", "color", "", "factor", "adjustAlpha", "(IF)I", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "b", "Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "c", "I", "textColor", "d", "textColorOfHighlightedLink", "e", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TouchableSpan extends TouchableBaseSpan {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Link link;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int textColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int textColorOfHighlightedLink;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/TouchableSpan$Companion;", "", "()V", "obtainStyledAttrsFromThemeAttr", "Landroid/content/res/TypedArray;", "context", "Landroid/content/Context;", "themeAttr", "", "styleAttrs", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TypedArray obtainStyledAttrsFromThemeAttr(Context context, int themeAttr, int[] styleAttrs) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(themeAttr, typedValue, true);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(typedValue.resourceId, styleAttrs);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            return typedArrayObtainStyledAttributes;
        }

        private Companion() {
        }
    }

    public TouchableSpan(@NotNull Context context, @NotNull Link link) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link, "link");
        this.link = link;
        int i = link.textColor;
        if (i == 0) {
            this.textColor = getDefaultColor(context, R.styleable.LinkBuilder_defaultLinkColor);
        } else {
            this.textColor = i;
        }
        int i2 = link.textColorOfHighlightedLink;
        if (i2 != 0) {
            this.textColorOfHighlightedLink = i2;
            return;
        }
        int defaultColor = getDefaultColor(context, R.styleable.LinkBuilder_defaultTextColorOfHighlightedLink);
        this.textColorOfHighlightedLink = defaultColor;
        if (defaultColor == Link.INSTANCE.getDEFAULT_COLOR()) {
            this.textColorOfHighlightedLink = this.textColor;
        }
    }

    private final int getDefaultColor(Context context, int index) {
        Companion companion = INSTANCE;
        int i = R.attr.linkBuilderStyle;
        int[] LinkBuilder = R.styleable.LinkBuilder;
        Intrinsics.checkNotNullExpressionValue(LinkBuilder, "LinkBuilder");
        TypedArray typedArrayObtainStyledAttrsFromThemeAttr = companion.obtainStyledAttrsFromThemeAttr(context, i, LinkBuilder);
        int color = typedArrayObtainStyledAttrsFromThemeAttr.getColor(index, Link.INSTANCE.getDEFAULT_COLOR());
        typedArrayObtainStyledAttrsFromThemeAttr.recycle();
        return color;
    }

    public final int adjustAlpha(int color, float factor) {
        return Color.argb(Math.round(Color.alpha(color) * factor), Color.red(color), Color.green(color), Color.blue(color));
    }

    @Override // com.qcwireless.smart.ui.newy.link_builder.TouchableBaseSpan, android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        Link.OnClickListener onClickListener;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Link link = this.link;
        String str = link.text;
        if (str != null && (onClickListener = link.clickListener) != null) {
            Intrinsics.checkNotNull(str);
            onClickListener.onClick(str);
        }
        super.onClick(widget);
    }

    @Override // com.qcwireless.smart.ui.newy.link_builder.TouchableBaseSpan
    public void onLongClick(@NotNull View widget) {
        Link.OnLongClickListener onLongClickListener;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Link link = this.link;
        String str = link.text;
        if (str != null && (onLongClickListener = link.longClickListener) != null) {
            Intrinsics.checkNotNull(str);
            onLongClickListener.onLongClick(str);
        }
        super.onLongClick(widget);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        super.updateDrawState(ds);
        ds.setUnderlineText(this.link.underlined);
        ds.setFakeBoldText(this.link.bold);
        ds.setColor(getIsTouched() ? this.textColorOfHighlightedLink : this.textColor);
        ds.bgColor = getIsTouched() ? adjustAlpha(this.textColor, this.link.highlightAlpha) : 0;
        Typeface typeface = this.link.typeface;
        if (typeface != null) {
            ds.setTypeface(typeface);
        }
    }
}
