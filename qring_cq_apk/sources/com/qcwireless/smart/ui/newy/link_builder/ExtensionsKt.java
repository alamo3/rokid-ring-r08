package com.qcwireless.smart.ui.newy.link_builder;

import android.content.Context;
import android.widget.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a#\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0002\u0010\t\u001a\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\n\u001a+\u0010\u000b\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"applyLinkedText", "", "Landroid/widget/TextView;", "text", "", "applyLinks", "links", "", "Lcom/qcwireless/smart/ui/newy/link_builder/Link;", "(Landroid/widget/TextView;[Lcom/qcwireless/smart/ui/newy/link_builder/Link;)V", "", "createLinks", "context", "Landroid/content/Context;", "(Ljava/lang/CharSequence;Landroid/content/Context;[Lcom/qcwireless/smart/ui/newy/link_builder/Link;)V", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\ncom/qcwireless/smart/ui/newy/link_builder/ExtensionsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,30:1\n13409#2,2:31\n13409#2,2:33\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\ncom/qcwireless/smart/ui/newy/link_builder/ExtensionsKt\n*L\n8#1:31,2\n27#1:33,2\n*E\n"})
public final class ExtensionsKt {
    public static final void applyLinkedText(@NotNull TextView textView, @NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        textView.setText(text);
        textView.setMovementMethod(TouchableMovementMethod.INSTANCE.getInstance());
    }

    public static final void applyLinks(@NotNull TextView textView, @NotNull Link... links) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(links, "links");
        LinkBuilder linkBuilderOn = LinkBuilder.INSTANCE.on(textView);
        for (Link link : links) {
            linkBuilderOn.addLink(link);
        }
        linkBuilderOn.build();
    }

    public static final void createLinks(@NotNull CharSequence charSequence, @NotNull Context context, @NotNull Link... links) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(links, "links");
        LinkBuilder linkBuilderFrom = LinkBuilder.INSTANCE.from(context, charSequence.toString());
        for (Link link : links) {
            linkBuilderFrom.addLink(link);
        }
        linkBuilderFrom.build();
    }

    public static final void applyLinks(@NotNull TextView textView, @NotNull List<Link> links) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(links, "links");
        LinkBuilder.INSTANCE.on(textView).addLinks(links).build();
    }
}
