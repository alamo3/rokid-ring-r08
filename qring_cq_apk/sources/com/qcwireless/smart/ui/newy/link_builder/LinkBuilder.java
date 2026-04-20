package com.qcwireless.smart.ui.newy.link_builder;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 C2\u00020\u0001:\u0002DEB\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0013\b\u0017\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0012J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\rJ\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u00020\u00002\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0+¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b/\u00100R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\t058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006F"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder;", "", "", "type", "<init>", "(I)V", "Landroid/widget/TextView;", "textView", "(Landroid/widget/TextView;)V", "Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "link", "", "addLinkToSpan", "(Lcom/qcwireless/smart/ui/newy/link_builder/Link;)V", "Landroid/text/Spannable;", "s", "(Landroid/text/Spannable;Lcom/qcwireless/smart/ui/newy/link_builder/Link;)V", "addLinkMovementMethod", "()V", "Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder$Range;", "range", "text", "applyLink", "(Lcom/qcwireless/smart/ui/newy/link_builder/Link;Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder$Range;Landroid/text/Spannable;)V", "turnPatternsToLinks", "applyAppendedAndPrependedText", "linkWithPattern", "addLinksFromPattern", "setTextView", "(Landroid/widget/TextView;)Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder;", "", "setText", "(Ljava/lang/CharSequence;)Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder;", "Landroid/content/Context;", "context", "setContext", "(Landroid/content/Context;)Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder;", "", "findOnlyFirst", "setFindOnlyFirstMatchesForAnyLink", "(Z)Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder;", "addLink", "(Lcom/qcwireless/smart/ui/newy/link_builder/Link;)Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder;", "", "links", "addLinks", "(Ljava/util/List;)Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder;", "build", "()Ljava/lang/CharSequence;", "a", "Landroid/content/Context;", "b", "I", "Ljava/util/ArrayList;", "c", "Ljava/util/ArrayList;", "d", "Landroid/widget/TextView;", "e", "Ljava/lang/CharSequence;", "f", "Z", "findOnlyFirstMatch", "Landroid/text/SpannableString;", "g", "Landroid/text/SpannableString;", "spannable", "h", "Companion", "Range", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LinkBuilder {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ArrayList links;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public TextView textView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public CharSequence text;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean findOnlyFirstMatch;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public SpannableString spannable;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder$Companion;", "", "()V", "TYPE_TEXT", "", "TYPE_TEXT_VIEW", "from", "Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder;", "context", "Landroid/content/Context;", "text", "", "on", "tv", "Landroid/widget/TextView;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final LinkBuilder from(@NotNull Context context, @NotNull CharSequence text) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(text, "text");
            return new LinkBuilder(1, null).setContext(context).setText(text);
        }

        @JvmStatic
        @NotNull
        public final LinkBuilder on(@NotNull TextView tv) {
            Intrinsics.checkNotNullParameter(tv, "tv");
            LinkBuilder linkBuilder = new LinkBuilder(2, null);
            Context context = tv.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return linkBuilder.setContext(context).setTextView(tv);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/LinkBuilder$Range;", "", "", "start", "end", "<init>", "(II)V", "a", "I", "getStart", "()I", "setStart", "(I)V", "b", "getEnd", "setEnd", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Range {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public int start;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int end;

        public Range(int i, int i2) {
            this.start = i;
            this.end = i2;
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getStart() {
            return this.start;
        }

        public final void setEnd(int i) {
            this.end = i;
        }

        public final void setStart(int i) {
            this.start = i;
        }
    }

    public /* synthetic */ LinkBuilder(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private final void addLinkMovementMethod() {
        TextView textView = this.textView;
        if (textView == null) {
            return;
        }
        Intrinsics.checkNotNull(textView);
        MovementMethod movementMethod = textView.getMovementMethod();
        if (movementMethod == null || !(movementMethod instanceof TouchableMovementMethod)) {
            TextView textView2 = this.textView;
            Intrinsics.checkNotNull(textView2);
            if (textView2.getLinksClickable()) {
                TextView textView3 = this.textView;
                Intrinsics.checkNotNull(textView3);
                textView3.setMovementMethod(TouchableMovementMethod.INSTANCE.getInstance());
            }
        }
    }

    private final void addLinkToSpan(Link link) {
        if (this.spannable == null) {
            this.spannable = SpannableString.valueOf(this.text);
        }
        SpannableString spannableString = this.spannable;
        Intrinsics.checkNotNull(spannableString);
        addLinkToSpan(spannableString, link);
    }

    private final void addLinksFromPattern(Link linkWithPattern) {
        Matcher matcher;
        Pattern pattern = linkWithPattern.pattern;
        if (pattern != null) {
            CharSequence charSequence = this.text;
            Intrinsics.checkNotNull(charSequence);
            matcher = pattern.matcher(charSequence);
        } else {
            matcher = null;
        }
        if (matcher == null) {
            return;
        }
        while (matcher.find()) {
            ArrayList arrayList = this.links;
            Link link = new Link(linkWithPattern);
            CharSequence charSequence2 = this.text;
            Intrinsics.checkNotNull(charSequence2);
            arrayList.add(link.setText(charSequence2.subSequence(matcher.start(), matcher.end()).toString()));
            if (this.findOnlyFirstMatch) {
                return;
            }
        }
    }

    private final void applyAppendedAndPrependedText() {
        int size = this.links.size();
        for (int i = 0; i < size; i++) {
            Object obj = this.links.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Link link = (Link) obj;
            String str = link.prependedText;
            if (str != null) {
                String str2 = str + " " + link.text;
                this.text = TextUtils.replace(this.text, new String[]{link.text}, new String[]{str2});
                ((Link) this.links.get(i)).setText(str2);
            }
            if (link.appendedText != null) {
                String str3 = link.text;
                String str4 = str3 + " " + str3;
                this.text = TextUtils.replace(this.text, new String[]{link.text}, new String[]{str4});
                ((Link) this.links.get(i)).setText(str4);
            }
        }
    }

    private final void applyLink(Link link, Range range, Spannable text) {
        TouchableSpan[] touchableSpanArr = (TouchableSpan[]) text.getSpans(range.getStart(), range.getEnd(), TouchableSpan.class);
        Intrinsics.checkNotNull(touchableSpanArr);
        if (touchableSpanArr.length == 0) {
            Context context = this.context;
            Intrinsics.checkNotNull(context);
            text.setSpan(new TouchableSpan(context, link), range.getStart(), range.getEnd(), 33);
            return;
        }
        for (TouchableSpan touchableSpan : touchableSpanArr) {
            SpannableString spannableString = this.spannable;
            Intrinsics.checkNotNull(spannableString);
            int spanStart = spannableString.getSpanStart(touchableSpan);
            SpannableString spannableString2 = this.spannable;
            Intrinsics.checkNotNull(spannableString2);
            int spanEnd = spannableString2.getSpanEnd(touchableSpan);
            if (range.getStart() > spanStart || range.getEnd() < spanEnd) {
                return;
            }
            text.removeSpan(touchableSpan);
        }
        Context context2 = this.context;
        Intrinsics.checkNotNull(context2);
        text.setSpan(new TouchableSpan(context2, link), range.getStart(), range.getEnd(), 33);
    }

    @JvmStatic
    @NotNull
    public static final LinkBuilder from(@NotNull Context context, @NotNull CharSequence charSequence) {
        return INSTANCE.from(context, charSequence);
    }

    @JvmStatic
    @NotNull
    public static final LinkBuilder on(@NotNull TextView textView) {
        return INSTANCE.on(textView);
    }

    private final void turnPatternsToLinks() {
        int size = this.links.size();
        int i = 0;
        while (i < size) {
            if (((Link) this.links.get(i)).pattern != null) {
                Object obj = this.links.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                addLinksFromPattern((Link) obj);
                this.links.remove(i);
                size--;
            } else {
                i++;
            }
        }
    }

    @NotNull
    public final LinkBuilder addLink(@NotNull Link link) {
        Intrinsics.checkNotNullParameter(link, "link");
        this.links.add(link);
        return this;
    }

    @NotNull
    public final LinkBuilder addLinks(@NotNull List<Link> links) {
        Intrinsics.checkNotNullParameter(links, "links");
        if (links.isEmpty()) {
            throw new IllegalArgumentException("link list is empty");
        }
        this.links.addAll(links);
        return this;
    }

    @Nullable
    public final CharSequence build() {
        turnPatternsToLinks();
        if (this.links.size() == 0) {
            return null;
        }
        applyAppendedAndPrependedText();
        for (Link link : this.links) {
            Intrinsics.checkNotNull(link);
            addLinkToSpan(link);
        }
        if (this.type == 2) {
            TextView textView = this.textView;
            Intrinsics.checkNotNull(textView);
            textView.setText(this.spannable);
            addLinkMovementMethod();
        }
        return this.spannable;
    }

    @NotNull
    public final LinkBuilder setContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        return this;
    }

    @NotNull
    public final LinkBuilder setFindOnlyFirstMatchesForAnyLink(boolean findOnlyFirst) {
        this.findOnlyFirstMatch = findOnlyFirst;
        return this;
    }

    @NotNull
    public final LinkBuilder setText(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        return this;
    }

    @NotNull
    public final LinkBuilder setTextView(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.textView = textView;
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return setText(text);
    }

    private LinkBuilder(int i) {
        this.links = new ArrayList();
        this.type = i;
    }

    private final void addLinkToSpan(Spannable s, Link link) {
        String str;
        Pattern patternCompile = Pattern.compile(Pattern.quote(link.text));
        CharSequence charSequence = this.text;
        Intrinsics.checkNotNull(charSequence);
        Matcher matcher = patternCompile.matcher(charSequence);
        while (matcher.find()) {
            int iStart = matcher.start();
            if (iStart >= 0 && (str = link.text) != null) {
                Intrinsics.checkNotNull(str);
                applyLink(link, new Range(iStart, str.length() + iStart), s);
            }
            if (this.findOnlyFirstMatch) {
                return;
            }
        }
    }

    @Deprecated(message = "")
    public LinkBuilder(@Nullable TextView textView) {
        this.links = new ArrayList();
        if (textView != null) {
            this.textView = textView;
            this.type = -1;
            setText(textView.getText().toString());
            return;
        }
        throw new IllegalArgumentException("textView is null");
    }
}
