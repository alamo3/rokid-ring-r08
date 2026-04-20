package com.qcwireless.smart.ui.device.more.ecard.bean;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.internal.Util;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.qcwireless.smart.ui.device.more.ecard.bean.SoftwareLinksJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0012\u001a\u00020\tH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/qcwireless/smart/ui/device/more/ecard/bean/SoftwareLinksJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/qcwireless/smart/ui/device/more/ecard/bean/SoftwareLinks;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GeneratedJsonAdapter extends JsonAdapter<SoftwareLinks> {

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("qqUrl", "wechatUrl", "facebookUrl", "whatsappUrl", "twitterUrl");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.options = optionsOf;
        JsonAdapter<String> jsonAdapterAdapter = moshi.adapter(String.class, SetsKt.emptySet(), "qqUrl");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.stringAdapter = jsonAdapterAdapter;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(35);
        sb.append("GeneratedJsonAdapter(");
        sb.append("SoftwareLinks");
        sb.append(')');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public SoftwareLinks fromJson(@NotNull JsonReader reader) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        String qqUrl = null;
        String wechatUrl = null;
        String facebookUrl = null;
        String whatsappUrl = null;
        String twitterUrl = null;
        while (reader.hasNext()) {
            int iSelectName = reader.selectName(this.options);
            if (iSelectName == -1) {
                reader.skipName();
                reader.skipValue();
            } else if (iSelectName == 0) {
                qqUrl = this.stringAdapter.fromJson(reader);
                if (qqUrl == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("qqUrl", "qqUrl", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull;
                }
            } else if (iSelectName == 1) {
                wechatUrl = this.stringAdapter.fromJson(reader);
                if (wechatUrl == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("wechatUrl", "wechatUrl", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull2;
                }
            } else if (iSelectName == 2) {
                facebookUrl = this.stringAdapter.fromJson(reader);
                if (facebookUrl == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("facebookUrl", "facebookUrl", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull3;
                }
            } else if (iSelectName == 3) {
                whatsappUrl = this.stringAdapter.fromJson(reader);
                if (whatsappUrl == null) {
                    JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("whatsappUrl", "whatsappUrl", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(...)");
                    throw jsonDataExceptionUnexpectedNull4;
                }
            } else if (iSelectName == 4 && (twitterUrl = this.stringAdapter.fromJson(reader)) == null) {
                JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("twitterUrl", "twitterUrl", reader);
                Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(...)");
                throw jsonDataExceptionUnexpectedNull5;
            }
        }
        reader.endObject();
        SoftwareLinks softwareLinks = new SoftwareLinks();
        if (qqUrl == null) {
            qqUrl = softwareLinks.getQqUrl();
        }
        softwareLinks.setQqUrl(qqUrl);
        if (wechatUrl == null) {
            wechatUrl = softwareLinks.getWechatUrl();
        }
        softwareLinks.setWechatUrl(wechatUrl);
        if (facebookUrl == null) {
            facebookUrl = softwareLinks.getFacebookUrl();
        }
        softwareLinks.setFacebookUrl(facebookUrl);
        if (whatsappUrl == null) {
            whatsappUrl = softwareLinks.getWhatsappUrl();
        }
        softwareLinks.setWhatsappUrl(whatsappUrl);
        if (twitterUrl == null) {
            twitterUrl = softwareLinks.getTwitterUrl();
        }
        softwareLinks.setTwitterUrl(twitterUrl);
        return softwareLinks;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable SoftwareLinks value_) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("qqUrl");
        this.stringAdapter.toJson(writer, value_.getQqUrl());
        writer.name("wechatUrl");
        this.stringAdapter.toJson(writer, value_.getWechatUrl());
        writer.name("facebookUrl");
        this.stringAdapter.toJson(writer, value_.getFacebookUrl());
        writer.name("whatsappUrl");
        this.stringAdapter.toJson(writer, value_.getWhatsappUrl());
        writer.name("twitterUrl");
        this.stringAdapter.toJson(writer, value_.getTwitterUrl());
        writer.endObject();
    }
}
