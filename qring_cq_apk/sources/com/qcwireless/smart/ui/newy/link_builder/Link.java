package com.qcwireless.smart.ui.newy.link_builder;

import android.graphics.Color;
import android.graphics.Typeface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\u0018\u0000 J2\u00020\u0001:\u0003KLMB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\fJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0013\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001b\u001a\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u001b\u0010\u0018J\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010 J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020#¢\u0006\u0004\b(\u0010&J\u0015\u0010+\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b5\u00102R\u0018\u00108\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b7\u00102R\u0016\u0010;\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010@\u001a\u00020)8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010$\u001a\u00020#8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010'\u001a\u00020#8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bC\u0010BR\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006N"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "", "link", "<init>", "(Lcom/qcwireless/smart/ui/newy/link_builder/Link;)V", "", "text", "(Ljava/lang/String;)V", "Ljava/util/regex/Pattern;", "pattern", "(Ljava/util/regex/Pattern;)V", "setText", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "setPattern", "(Ljava/util/regex/Pattern;)Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "setPrependedText", "setAppendedText", "Lcom/qcwireless/smart/ui/newy/link_builder/Link$OnClickListener;", "clickListener", "setOnClickListener", "(Lcom/qcwireless/smart/ui/newy/link_builder/Link$OnClickListener;)Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "Lkotlin/Function1;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(Lkotlin/jvm/functions/Function1;)Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "Lcom/qcwireless/smart/ui/newy/link_builder/Link$OnLongClickListener;", "longClickListener", "setOnLongClickListener", "(Lcom/qcwireless/smart/ui/newy/link_builder/Link$OnLongClickListener;)Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "", "color", "setTextColor", "(I)Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "colorOfHighlightedLink", "setTextColorOfHighlightedLink", "", "underlined", "setUnderlined", "(Z)Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "bold", "setBold", "", "alpha", "setHighlightAlpha", "(F)Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "(Landroid/graphics/Typeface;)Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "a", "Ljava/lang/String;", "b", "Ljava/util/regex/Pattern;", "c", "prependedText", "d", "appendedText", "e", "I", "textColor", "f", "textColorOfHighlightedLink", "g", "F", "highlightAlpha", "h", "Z", "i", "j", "Landroid/graphics/Typeface;", "k", "Lcom/qcwireless/smart/ui/newy/link_builder/Link$OnClickListener;", "l", "Lcom/qcwireless/smart/ui/newy/link_builder/Link$OnLongClickListener;", "m", "Companion", "OnClickListener", "OnLongClickListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Link {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int n = Color.parseColor("#33B5E5");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Pattern pattern;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String prependedText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String appendedText;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int textColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int textColorOfHighlightedLink;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public float highlightAlpha;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean underlined;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean bold;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Typeface typeface;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public OnClickListener clickListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public OnLongClickListener longClickListener;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/Link$Companion;", "", "()V", "DEFAULT_ALPHA", "", "DEFAULT_COLOR", "", "getDEFAULT_COLOR", "()I", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getDEFAULT_COLOR() {
            return Link.n;
        }

        private Companion() {
        }
    }

    @FunctionalInterface
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/Link$OnClickListener;", "", "onClick", "", "clickedText", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnClickListener {
        void onClick(@NotNull String clickedText);
    }

    @FunctionalInterface
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/Link$OnLongClickListener;", "", "onLongClick", "", "clickedText", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnLongClickListener {
        void onLongClick(@NotNull String clickedText);
    }

    public Link(@NotNull Link link) {
        Intrinsics.checkNotNullParameter(link, "link");
        this.highlightAlpha = 0.2f;
        this.underlined = true;
        this.text = link.text;
        this.prependedText = link.prependedText;
        this.appendedText = link.appendedText;
        this.pattern = link.pattern;
        this.clickListener = link.clickListener;
        this.longClickListener = link.longClickListener;
        this.textColor = link.textColor;
        this.textColorOfHighlightedLink = link.textColorOfHighlightedLink;
        this.highlightAlpha = link.highlightAlpha;
        this.underlined = link.underlined;
        this.bold = link.bold;
        this.typeface = link.typeface;
    }

    @NotNull
    public final Link setAppendedText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.appendedText = text;
        return this;
    }

    @NotNull
    public final Link setBold(boolean bold) {
        this.bold = bold;
        return this;
    }

    @NotNull
    public final Link setHighlightAlpha(float alpha) {
        this.highlightAlpha = alpha;
        return this;
    }

    @NotNull
    public final Link setOnClickListener(@NotNull OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.clickListener = clickListener;
        return this;
    }

    @NotNull
    public final Link setOnLongClickListener(@NotNull OnLongClickListener longClickListener) {
        Intrinsics.checkNotNullParameter(longClickListener, "longClickListener");
        this.longClickListener = longClickListener;
        return this;
    }

    @NotNull
    public final Link setPattern(@NotNull Pattern pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        this.pattern = pattern;
        this.text = null;
        return this;
    }

    @NotNull
    public final Link setPrependedText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.prependedText = text;
        return this;
    }

    @NotNull
    public final Link setText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.pattern = null;
        return this;
    }

    @NotNull
    public final Link setTextColor(int color) {
        this.textColor = color;
        return this;
    }

    @NotNull
    public final Link setTextColorOfHighlightedLink(int colorOfHighlightedLink) {
        this.textColorOfHighlightedLink = colorOfHighlightedLink;
        return this;
    }

    @NotNull
    public final Link setTypeface(@NotNull Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        this.typeface = typeface;
        return this;
    }

    @NotNull
    public final Link setUnderlined(boolean underlined) {
        this.underlined = underlined;
        return this;
    }

    @NotNull
    public final Link setOnClickListener(@NotNull final Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.clickListener = new OnClickListener() { // from class: com.qcwireless.smart.ui.newy.link_builder.Link.setOnClickListener.1
            @Override // com.qcwireless.smart.ui.newy.link_builder.Link.OnClickListener
            public void onClick(@NotNull String clickedText) {
                Intrinsics.checkNotNullParameter(clickedText, "clickedText");
                listener.invoke(clickedText);
            }
        };
        return this;
    }

    @NotNull
    public final Link setOnLongClickListener(@NotNull final Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.longClickListener = new OnLongClickListener() { // from class: com.qcwireless.smart.ui.newy.link_builder.Link.setOnLongClickListener.1
            @Override // com.qcwireless.smart.ui.newy.link_builder.Link.OnLongClickListener
            public void onLongClick(@NotNull String clickedText) {
                Intrinsics.checkNotNullParameter(clickedText, "clickedText");
                listener.invoke(clickedText);
            }
        };
        return this;
    }

    public Link(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.highlightAlpha = 0.2f;
        this.underlined = true;
        this.text = text;
        this.pattern = null;
    }

    public Link(@NotNull Pattern pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        this.highlightAlpha = 0.2f;
        this.underlined = true;
        this.pattern = pattern;
        this.text = null;
    }
}
