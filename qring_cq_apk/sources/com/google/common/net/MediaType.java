package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Charsets;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.net.MediaType;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Immutable;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MediaType {
    public final String a;
    public final String b;
    public final ImmutableListMultimap c;
    public String d;
    public int e;
    public Optional f;
    public static final ImmutableListMultimap g = ImmutableListMultimap.of("charset", Ascii.toLowerCase(Charsets.c.name()));
    public static final CharMatcher h = CharMatcher.ascii().and(CharMatcher.javaIsoControl().negate()).and(CharMatcher.isNot(' ')).and(CharMatcher.noneOf("()<>@,;:\\\"/[]?="));
    public static final CharMatcher i = CharMatcher.ascii().and(CharMatcher.noneOf("\"\\\r"));
    public static final CharMatcher j = CharMatcher.anyOf(" \t\r\n");
    public static final Map k = Maps.newHashMap();
    public static final MediaType l = createConstant(Marker.ANY_MARKER, Marker.ANY_MARKER);
    public static final MediaType m = createConstant("text", Marker.ANY_MARKER);
    public static final MediaType n = createConstant("image", Marker.ANY_MARKER);
    public static final MediaType o = createConstant("audio", Marker.ANY_MARKER);
    public static final MediaType p = createConstant("video", Marker.ANY_MARKER);
    public static final MediaType q = createConstant("application", Marker.ANY_MARKER);
    public static final MediaType r = createConstant("font", Marker.ANY_MARKER);
    public static final MediaType s = createConstantUtf8("text", "cache-manifest");
    public static final MediaType t = createConstantUtf8("text", "css");
    public static final MediaType u = createConstantUtf8("text", "csv");
    public static final MediaType v = createConstantUtf8("text", "html");
    public static final MediaType w = createConstantUtf8("text", "calendar");
    public static final MediaType x = createConstantUtf8("text", "plain");
    public static final MediaType y = createConstantUtf8("text", "javascript");
    public static final MediaType z = createConstantUtf8("text", "tab-separated-values");
    public static final MediaType A = createConstantUtf8("text", "vcard");
    public static final MediaType B = createConstantUtf8("text", "vnd.wap.wml");
    public static final MediaType C = createConstantUtf8("text", "xml");
    public static final MediaType D = createConstantUtf8("text", "vtt");
    public static final MediaType E = createConstant("image", "bmp");
    public static final MediaType F = createConstant("image", "x-canon-crw");
    public static final MediaType G = createConstant("image", "gif");
    public static final MediaType H = createConstant("image", "vnd.microsoft.icon");
    public static final MediaType I = createConstant("image", "jpeg");
    public static final MediaType J = createConstant("image", "png");
    public static final MediaType K = createConstant("image", "vnd.adobe.photoshop");
    public static final MediaType L = createConstantUtf8("image", "svg+xml");
    public static final MediaType M = createConstant("image", "tiff");
    public static final MediaType N = createConstant("image", "webp");
    public static final MediaType O = createConstant("image", "heif");
    public static final MediaType P = createConstant("image", "jp2");
    public static final MediaType Q = createConstant("audio", "mp4");
    public static final MediaType R = createConstant("audio", "mpeg");
    public static final MediaType S = createConstant("audio", "ogg");
    public static final MediaType T = createConstant("audio", "webm");
    public static final MediaType U = createConstant("audio", "l16");
    public static final MediaType V = createConstant("audio", "l24");
    public static final MediaType W = createConstant("audio", "basic");
    public static final MediaType X = createConstant("audio", "aac");
    public static final MediaType Y = createConstant("audio", "vorbis");
    public static final MediaType Z = createConstant("audio", "x-ms-wma");
    public static final MediaType a0 = createConstant("audio", "x-ms-wax");
    public static final MediaType b0 = createConstant("audio", "vnd.rn-realaudio");
    public static final MediaType c0 = createConstant("audio", "vnd.wave");
    public static final MediaType d0 = createConstant("video", "mp4");
    public static final MediaType e0 = createConstant("video", "mpeg");
    public static final MediaType f0 = createConstant("video", "ogg");
    public static final MediaType g0 = createConstant("video", "quicktime");
    public static final MediaType h0 = createConstant("video", "webm");
    public static final MediaType i0 = createConstant("video", "x-ms-wmv");
    public static final MediaType j0 = createConstant("video", "x-flv");
    public static final MediaType k0 = createConstant("video", "3gpp");
    public static final MediaType l0 = createConstant("video", "3gpp2");
    public static final MediaType m0 = createConstantUtf8("application", "xml");
    public static final MediaType n0 = createConstantUtf8("application", "atom+xml");
    public static final MediaType o0 = createConstant("application", "x-bzip2");
    public static final MediaType p0 = createConstantUtf8("application", "dart");
    public static final MediaType q0 = createConstant("application", "vnd.apple.pkpass");
    public static final MediaType r0 = createConstant("application", "vnd.ms-fontobject");
    public static final MediaType s0 = createConstant("application", "epub+zip");
    public static final MediaType t0 = createConstant("application", "x-www-form-urlencoded");
    public static final MediaType u0 = createConstant("application", "pkcs12");
    public static final MediaType v0 = createConstant("application", "binary");
    public static final MediaType w0 = createConstant("application", "geo+json");
    public static final MediaType x0 = createConstant("application", "x-gzip");
    public static final MediaType y0 = createConstant("application", "hal+json");
    public static final MediaType z0 = createConstantUtf8("application", "javascript");
    public static final MediaType A0 = createConstant("application", "jose");
    public static final MediaType B0 = createConstant("application", "jose+json");
    public static final MediaType C0 = createConstantUtf8("application", "json");
    public static final MediaType D0 = createConstantUtf8("application", "manifest+json");
    public static final MediaType E0 = createConstant("application", "vnd.google-earth.kml+xml");
    public static final MediaType F0 = createConstant("application", "vnd.google-earth.kmz");
    public static final MediaType G0 = createConstant("application", "mbox");
    public static final MediaType H0 = createConstant("application", "x-apple-aspen-config");
    public static final MediaType I0 = createConstant("application", "vnd.ms-excel");
    public static final MediaType J0 = createConstant("application", "vnd.ms-outlook");
    public static final MediaType K0 = createConstant("application", "vnd.ms-powerpoint");
    public static final MediaType L0 = createConstant("application", "msword");
    public static final MediaType M0 = createConstant("application", "dash+xml");
    public static final MediaType N0 = createConstant("application", "wasm");
    public static final MediaType O0 = createConstant("application", "x-nacl");
    public static final MediaType P0 = createConstant("application", "x-pnacl");
    public static final MediaType Q0 = createConstant("application", "octet-stream");
    public static final MediaType R0 = createConstant("application", "ogg");
    public static final MediaType S0 = createConstant("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
    public static final MediaType T0 = createConstant("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
    public static final MediaType U0 = createConstant("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    public static final MediaType V0 = createConstant("application", "vnd.oasis.opendocument.graphics");
    public static final MediaType W0 = createConstant("application", "vnd.oasis.opendocument.presentation");
    public static final MediaType X0 = createConstant("application", "vnd.oasis.opendocument.spreadsheet");
    public static final MediaType Y0 = createConstant("application", "vnd.oasis.opendocument.text");
    public static final MediaType Z0 = createConstantUtf8("application", "opensearchdescription+xml");
    public static final MediaType a1 = createConstant("application", "pdf");
    public static final MediaType b1 = createConstant("application", "postscript");
    public static final MediaType c1 = createConstant("application", "protobuf");
    public static final MediaType d1 = createConstantUtf8("application", "rdf+xml");
    public static final MediaType e1 = createConstantUtf8("application", "rtf");
    public static final MediaType f1 = createConstant("application", "font-sfnt");
    public static final MediaType g1 = createConstant("application", "x-shockwave-flash");
    public static final MediaType h1 = createConstant("application", "vnd.sketchup.skp");
    public static final MediaType i1 = createConstantUtf8("application", "soap+xml");
    public static final MediaType j1 = createConstant("application", "x-tar");
    public static final MediaType k1 = createConstant("application", "font-woff");
    public static final MediaType l1 = createConstant("application", "font-woff2");
    public static final MediaType m1 = createConstantUtf8("application", "xhtml+xml");
    public static final MediaType n1 = createConstantUtf8("application", "xrd+xml");
    public static final MediaType o1 = createConstant("application", "zip");
    public static final MediaType p1 = createConstant("font", "collection");
    public static final MediaType q1 = createConstant("font", "otf");
    public static final MediaType r1 = createConstant("font", "sfnt");
    public static final MediaType s1 = createConstant("font", "ttf");
    public static final MediaType t1 = createConstant("font", "woff");
    public static final MediaType u1 = createConstant("font", "woff2");
    public static final Joiner.MapJoiner v1 = Joiner.on("; ").withKeyValueSeparator("=");

    private MediaType(String str, String str2, ImmutableListMultimap<String, String> immutableListMultimap) {
        this.a = str;
        this.b = str2;
        this.c = immutableListMultimap;
    }

    private static MediaType addKnownType(MediaType mediaType) {
        k.put(mediaType, mediaType);
        return mediaType;
    }

    private String computeToString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        if (!this.c.isEmpty()) {
            sb.append("; ");
            v1.appendTo(sb, Multimaps.transformValues((ListMultimap) this.c, new Function() { // from class: com.realsil.sdk.bbpro.m3.a
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return MediaType.lambda$computeToString$0((String) obj);
                }
            }).entries());
        }
        return sb.toString();
    }

    public static MediaType create(String str, String str2) {
        MediaType mediaTypeCreate = create(str, str2, ImmutableListMultimap.of());
        mediaTypeCreate.f = Optional.absent();
        return mediaTypeCreate;
    }

    public static MediaType createApplicationType(String str) {
        return create("application", str);
    }

    public static MediaType createAudioType(String str) {
        return create("audio", str);
    }

    private static MediaType createConstant(String str, String str2) {
        MediaType mediaTypeAddKnownType = addKnownType(new MediaType(str, str2, ImmutableListMultimap.of()));
        mediaTypeAddKnownType.f = Optional.absent();
        return mediaTypeAddKnownType;
    }

    private static MediaType createConstantUtf8(String str, String str2) {
        MediaType mediaTypeAddKnownType = addKnownType(new MediaType(str, str2, g));
        mediaTypeAddKnownType.f = Optional.of(Charsets.c);
        return mediaTypeAddKnownType;
    }

    public static MediaType createFontType(String str) {
        return create("font", str);
    }

    public static MediaType createImageType(String str) {
        return create("image", str);
    }

    public static MediaType createTextType(String str) {
        return create("text", str);
    }

    public static MediaType createVideoType(String str) {
        return create("video", str);
    }

    private static String escapeAndQuote(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        sb.append('\"');
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        sb.append('\"');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$computeToString$0(String str) {
        return (!h.matchesAllOf(str) || str.isEmpty()) ? escapeAndQuote(str) : str;
    }

    private static String normalizeParameterValue(String str, String str2) {
        Preconditions.checkNotNull(str2);
        Preconditions.checkArgument(CharMatcher.ascii().matchesAllOf(str2), "parameter values must be ASCII: %s", str2);
        return "charset".equals(str) ? Ascii.toLowerCase(str2) : str2;
    }

    private static String normalizeToken(String str) {
        Preconditions.checkArgument(h.matchesAllOf(str));
        Preconditions.checkArgument(!str.isEmpty());
        return Ascii.toLowerCase(str);
    }

    private Map<String, ImmutableMultiset<String>> parametersAsMap() {
        return Maps.transformValues(this.c.asMap(), new Function() { // from class: com.realsil.sdk.bbpro.m3.b
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return ImmutableMultiset.copyOf((Collection) obj);
            }
        });
    }

    @CanIgnoreReturnValue
    public static MediaType parse(String str) {
        String strConsumeToken;
        Preconditions.checkNotNull(str);
        Tokenizer tokenizer = new Tokenizer(str);
        try {
            CharMatcher charMatcher = h;
            String strConsumeToken2 = tokenizer.consumeToken(charMatcher);
            tokenizer.consumeCharacter('/');
            String strConsumeToken3 = tokenizer.consumeToken(charMatcher);
            ImmutableListMultimap.Builder builder = ImmutableListMultimap.builder();
            while (tokenizer.hasMore()) {
                CharMatcher charMatcher2 = j;
                tokenizer.consumeTokenIfPresent(charMatcher2);
                tokenizer.consumeCharacter(';');
                tokenizer.consumeTokenIfPresent(charMatcher2);
                CharMatcher charMatcher3 = h;
                String strConsumeToken4 = tokenizer.consumeToken(charMatcher3);
                tokenizer.consumeCharacter('=');
                if ('\"' == tokenizer.previewChar()) {
                    tokenizer.consumeCharacter('\"');
                    StringBuilder sb = new StringBuilder();
                    while ('\"' != tokenizer.previewChar()) {
                        if ('\\' == tokenizer.previewChar()) {
                            tokenizer.consumeCharacter('\\');
                            sb.append(tokenizer.consumeCharacter(CharMatcher.ascii()));
                        } else {
                            sb.append(tokenizer.consumeToken(i));
                        }
                    }
                    strConsumeToken = sb.toString();
                    tokenizer.consumeCharacter('\"');
                } else {
                    strConsumeToken = tokenizer.consumeToken(charMatcher3);
                }
                builder.put(strConsumeToken4, strConsumeToken);
            }
            return create(strConsumeToken2, strConsumeToken3, builder.build());
        } catch (IllegalStateException e) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 18);
            sb2.append("Could not parse '");
            sb2.append(str);
            sb2.append("'");
            throw new IllegalArgumentException(sb2.toString(), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Optional<Charset> charset() {
        Optional<Charset> optionalAbsent = this.f;
        if (optionalAbsent == null) {
            optionalAbsent = Optional.absent();
            UnmodifiableIterator it = this.c.get("charset").iterator();
            String str = null;
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str == null) {
                    optionalAbsent = Optional.of(Charset.forName(str2));
                    str = str2;
                } else if (!str.equals(str2)) {
                    StringBuilder sb = new StringBuilder(str.length() + 35 + String.valueOf(str2).length());
                    sb.append("Multiple charset values defined: ");
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            this.f = optionalAbsent;
        }
        return optionalAbsent;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaType)) {
            return false;
        }
        MediaType mediaType = (MediaType) obj;
        return this.a.equals(mediaType.a) && this.b.equals(mediaType.b) && parametersAsMap().equals(mediaType.parametersAsMap());
    }

    public boolean hasWildcard() {
        return Marker.ANY_MARKER.equals(this.a) || Marker.ANY_MARKER.equals(this.b);
    }

    public int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Objects.hashCode(this.a, this.b, parametersAsMap());
        this.e = iHashCode;
        return iHashCode;
    }

    public boolean is(MediaType mediaType) {
        return (mediaType.a.equals(Marker.ANY_MARKER) || mediaType.a.equals(this.a)) && (mediaType.b.equals(Marker.ANY_MARKER) || mediaType.b.equals(this.b)) && this.c.entries().containsAll(mediaType.c.entries());
    }

    public ImmutableListMultimap<String, String> parameters() {
        return this.c;
    }

    public String subtype() {
        return this.b;
    }

    public String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        String strComputeToString = computeToString();
        this.d = strComputeToString;
        return strComputeToString;
    }

    public String type() {
        return this.a;
    }

    public MediaType withCharset(Charset charset) {
        Preconditions.checkNotNull(charset);
        MediaType mediaTypeWithParameter = withParameter("charset", charset.name());
        mediaTypeWithParameter.f = Optional.of(charset);
        return mediaTypeWithParameter;
    }

    public MediaType withParameter(String str, String str2) {
        return withParameters(str, ImmutableSet.of(str2));
    }

    public MediaType withParameters(Multimap<String, String> multimap) {
        return create(this.a, this.b, multimap);
    }

    public MediaType withoutParameters() {
        return this.c.isEmpty() ? this : create(this.a, this.b);
    }

    public MediaType withParameters(String str, Iterable<String> iterable) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(iterable);
        String strNormalizeToken = normalizeToken(str);
        ImmutableListMultimap.Builder builder = ImmutableListMultimap.builder();
        UnmodifiableIterator it = this.c.entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            if (!strNormalizeToken.equals(str2)) {
                builder.put(str2, (String) entry.getValue());
            }
        }
        Iterator<String> it2 = iterable.iterator();
        while (it2.hasNext()) {
            builder.put(strNormalizeToken, normalizeParameterValue(strNormalizeToken, it2.next()));
        }
        MediaType mediaType = new MediaType(this.a, this.b, builder.build());
        if (!strNormalizeToken.equals("charset")) {
            mediaType.f = this.f;
        }
        return (MediaType) MoreObjects.firstNonNull((MediaType) k.get(mediaType), mediaType);
    }

    private static MediaType create(String str, String str2, Multimap<String, String> multimap) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(str2);
        Preconditions.checkNotNull(multimap);
        String strNormalizeToken = normalizeToken(str);
        String strNormalizeToken2 = normalizeToken(str2);
        Preconditions.checkArgument(!Marker.ANY_MARKER.equals(strNormalizeToken) || Marker.ANY_MARKER.equals(strNormalizeToken2), "A wildcard type cannot be used with a non-wildcard subtype");
        ImmutableListMultimap.Builder builder = ImmutableListMultimap.builder();
        for (Map.Entry<String, String> entry : multimap.entries()) {
            String strNormalizeToken3 = normalizeToken(entry.getKey());
            builder.put(strNormalizeToken3, normalizeParameterValue(strNormalizeToken3, entry.getValue()));
        }
        MediaType mediaType = new MediaType(strNormalizeToken, strNormalizeToken2, builder.build());
        return (MediaType) MoreObjects.firstNonNull((MediaType) k.get(mediaType), mediaType);
    }

    public static final class Tokenizer {
        public final String a;
        public int b = 0;

        public Tokenizer(String str) {
            this.a = str;
        }

        public char consumeCharacter(CharMatcher charMatcher) {
            Preconditions.checkState(hasMore());
            char cPreviewChar = previewChar();
            Preconditions.checkState(charMatcher.matches(cPreviewChar));
            this.b++;
            return cPreviewChar;
        }

        public String consumeToken(CharMatcher charMatcher) {
            int i = this.b;
            String strConsumeTokenIfPresent = consumeTokenIfPresent(charMatcher);
            Preconditions.checkState(this.b != i);
            return strConsumeTokenIfPresent;
        }

        @CanIgnoreReturnValue
        public String consumeTokenIfPresent(CharMatcher charMatcher) {
            Preconditions.checkState(hasMore());
            int i = this.b;
            this.b = charMatcher.negate().indexIn(this.a, i);
            return hasMore() ? this.a.substring(i, this.b) : this.a.substring(i);
        }

        public boolean hasMore() {
            int i = this.b;
            return i >= 0 && i < this.a.length();
        }

        public char previewChar() {
            Preconditions.checkState(hasMore());
            return this.a.charAt(this.b);
        }

        @CanIgnoreReturnValue
        public char consumeCharacter(char c) {
            Preconditions.checkState(hasMore());
            Preconditions.checkState(previewChar() == c);
            this.b++;
            return c;
        }
    }
}
