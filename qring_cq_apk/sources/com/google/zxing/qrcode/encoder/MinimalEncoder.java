package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.ECIEncoderSet;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class MinimalEncoder {
    public final String a;
    public final boolean b;
    public final ECIEncoderSet c;
    public final ErrorCorrectionLevel d;

    /* JADX INFO: renamed from: com.google.zxing.qrcode.encoder.MinimalEncoder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Mode.values().length];
            b = iArr;
            try {
                iArr[Mode.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Mode.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Mode.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[Mode.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[VersionSize.values().length];
            a = iArr2;
            try {
                iArr2[VersionSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[VersionSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[VersionSize.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public final class Edge {
        public final Mode a;
        public final int b;
        public final int c;
        public final int d;
        public final Edge e;
        public final int f;

        public /* synthetic */ Edge(MinimalEncoder minimalEncoder, Mode mode, int i, int i2, int i3, Edge edge, Version version, AnonymousClass1 anonymousClass1) {
            this(mode, i, i2, i3, edge, version);
        }

        private Edge(Mode mode, int i, int i2, int i3, Edge edge, Version version) {
            this.a = mode;
            this.b = i;
            Mode mode2 = Mode.BYTE;
            int i4 = (mode == mode2 || edge == null) ? i2 : edge.c;
            this.c = i4;
            this.d = i3;
            this.e = edge;
            boolean z = false;
            int characterCountBits = edge != null ? edge.f : 0;
            if ((mode == mode2 && edge == null && i4 != 0) || (edge != null && i4 != edge.c)) {
                z = true;
            }
            characterCountBits = (edge == null || mode != edge.a || z) ? characterCountBits + mode.getCharacterCountBits(version) + 4 : characterCountBits;
            int i5 = AnonymousClass1.b[mode.ordinal()];
            if (i5 == 1) {
                characterCountBits += 13;
            } else if (i5 == 2) {
                characterCountBits += i3 == 1 ? 6 : 11;
            } else if (i5 == 3) {
                characterCountBits += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
            } else if (i5 == 4) {
                characterCountBits += MinimalEncoder.this.c.encode(MinimalEncoder.this.a.substring(i, i3 + i), i2).length * 8;
                if (z) {
                    characterCountBits += 12;
                }
            }
            this.f = characterCountBits;
        }
    }

    public final class ResultList {
        public final List a = new ArrayList();
        public final Version b;

        public final class ResultNode {
            public final Mode a;
            public final int b;
            public final int c;
            public final int d;

            public ResultNode(Mode mode, int i, int i2, int i3) {
                this.a = mode;
                this.b = i;
                this.c = i2;
                this.d = i3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void getBits(BitArray bitArray) throws WriterException {
                bitArray.appendBits(this.a.getBits(), 4);
                if (this.d > 0) {
                    bitArray.appendBits(getCharacterCountIndicator(), this.a.getCharacterCountBits(ResultList.this.b));
                }
                if (this.a == Mode.ECI) {
                    bitArray.appendBits(MinimalEncoder.this.c.getECIValue(this.c), 8);
                } else if (this.d > 0) {
                    String str = MinimalEncoder.this.a;
                    int i = this.b;
                    Encoder.appendBytes(str.substring(i, this.d + i), this.a, bitArray, MinimalEncoder.this.c.getCharset(this.c));
                }
            }

            private int getCharacterCountIndicator() {
                if (this.a != Mode.BYTE) {
                    return this.d;
                }
                ECIEncoderSet eCIEncoderSet = MinimalEncoder.this.c;
                String str = MinimalEncoder.this.a;
                int i = this.b;
                return eCIEncoderSet.encode(str.substring(i, this.d + i), this.c).length;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int getSize(Version version) {
                int characterCountIndicator;
                int i;
                int characterCountBits = this.a.getCharacterCountBits(version);
                int i2 = characterCountBits + 4;
                int i3 = AnonymousClass1.b[this.a.ordinal()];
                if (i3 != 1) {
                    int i4 = 0;
                    if (i3 == 2) {
                        int i5 = this.d;
                        i = i2 + ((i5 / 2) * 11);
                        if (i5 % 2 == 1) {
                            i4 = 6;
                        }
                    } else if (i3 == 3) {
                        int i6 = this.d;
                        i = i2 + ((i6 / 3) * 10);
                        int i7 = i6 % 3;
                        if (i7 == 1) {
                            i4 = 4;
                        } else if (i7 == 2) {
                            i4 = 7;
                        }
                    } else {
                        if (i3 != 4) {
                            return i3 != 5 ? i2 : characterCountBits + 12;
                        }
                        characterCountIndicator = getCharacterCountIndicator() * 8;
                    }
                    return i + i4;
                }
                characterCountIndicator = this.d * 13;
                return i2 + characterCountIndicator;
            }

            private String makePrintable(String str) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < str.length(); i++) {
                    if (str.charAt(i) < ' ' || str.charAt(i) > '~') {
                        sb.append('.');
                    } else {
                        sb.append(str.charAt(i));
                    }
                }
                return sb.toString();
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append('(');
                if (this.a == Mode.ECI) {
                    sb.append(MinimalEncoder.this.c.getCharset(this.c).displayName());
                } else {
                    String str = MinimalEncoder.this.a;
                    int i = this.b;
                    sb.append(makePrintable(str.substring(i, this.d + i)));
                }
                sb.append(')');
                return sb.toString();
            }
        }

        public ResultList(Version version, Edge edge) {
            int i;
            int i2;
            int i3 = 0;
            boolean z = false;
            while (true) {
                i = 1;
                if (edge == null) {
                    break;
                }
                int i4 = i3 + edge.d;
                Edge edge2 = edge.e;
                boolean z2 = (edge.a == Mode.BYTE && edge2 == null && edge.c != 0) || !(edge2 == null || edge.c == edge2.c);
                z = z2 ? true : z;
                if (edge2 == null || edge2.a != edge.a || z2) {
                    this.a.add(0, new ResultNode(edge.a, edge.b, edge.c, i4));
                    i4 = 0;
                }
                if (z2) {
                    this.a.add(0, new ResultNode(Mode.ECI, edge.b, edge.c, 0));
                }
                edge = edge2;
                i3 = i4;
            }
            if (MinimalEncoder.this.b) {
                ResultNode resultNode = (ResultNode) this.a.get(0);
                if (resultNode != null) {
                    Mode mode = resultNode.a;
                    Mode mode2 = Mode.ECI;
                    if (mode != mode2 && z) {
                        this.a.add(0, new ResultNode(mode2, 0, 0, 0));
                    }
                }
                this.a.add(((ResultNode) this.a.get(0)).a == Mode.ECI ? 1 : 0, new ResultNode(Mode.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int versionNumber = version.getVersionNumber();
            int i5 = AnonymousClass1.a[MinimalEncoder.getVersionSize(version).ordinal()];
            if (i5 == 1) {
                i2 = 9;
            } else if (i5 != 2) {
                i = 27;
                i2 = 40;
            } else {
                i = 10;
                i2 = 26;
            }
            int size = getSize(version);
            while (versionNumber < i2 && !Encoder.willFit(size, Version.getVersionForNumber(versionNumber), MinimalEncoder.this.d)) {
                versionNumber++;
            }
            while (versionNumber > i && Encoder.willFit(size, Version.getVersionForNumber(versionNumber - 1), MinimalEncoder.this.d)) {
                versionNumber--;
            }
            this.b = Version.getVersionForNumber(versionNumber);
        }

        public void getBits(BitArray bitArray) throws WriterException {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((ResultNode) it.next()).getBits(bitArray);
            }
        }

        public int getSize() {
            return getSize(this.b);
        }

        public Version getVersion() {
            return this.b;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            ResultNode resultNode = null;
            for (ResultNode resultNode2 : this.a) {
                if (resultNode != null) {
                    sb.append(",");
                }
                sb.append(resultNode2.toString());
                resultNode = resultNode2;
            }
            return sb.toString();
        }

        private int getSize(Version version) {
            Iterator it = this.a.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((ResultNode) it.next()).getSize(version);
            }
            return size;
        }
    }

    public enum VersionSize {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        private final String description;

        VersionSize(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    public MinimalEncoder(String str, Charset charset, boolean z, ErrorCorrectionLevel errorCorrectionLevel) {
        this.a = str;
        this.b = z;
        this.c = new ECIEncoderSet(str, charset, -1);
        this.d = errorCorrectionLevel;
    }

    public static ResultList encode(String str, Version version, Charset charset, boolean z, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        return new MinimalEncoder(str, charset, z, errorCorrectionLevel).encode(version);
    }

    public static int getCompactedOrdinal(Mode mode) {
        int i;
        if (mode == null || (i = AnonymousClass1.b[mode.ordinal()]) == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        throw new IllegalStateException("Illegal mode " + mode);
    }

    public static Version getVersion(VersionSize versionSize) {
        int i = AnonymousClass1.a[versionSize.ordinal()];
        return i != 1 ? i != 2 ? Version.getVersionForNumber(40) : Version.getVersionForNumber(26) : Version.getVersionForNumber(9);
    }

    public static VersionSize getVersionSize(Version version) {
        return version.getVersionNumber() <= 9 ? VersionSize.SMALL : version.getVersionNumber() <= 26 ? VersionSize.MEDIUM : VersionSize.LARGE;
    }

    public static boolean isAlphanumeric(char c) {
        return Encoder.getAlphanumericCode(c) != -1;
    }

    public static boolean isDoubleByteKanji(char c) {
        return Encoder.isOnlyDoubleByteKanji(String.valueOf(c));
    }

    public static boolean isNumeric(char c) {
        return c >= '0' && c <= '9';
    }

    public void addEdge(Edge[][][] edgeArr, int i, Edge edge) {
        Edge[] edgeArr2 = edgeArr[i + edge.d][edge.c];
        int compactedOrdinal = getCompactedOrdinal(edge.a);
        Edge edge2 = edgeArr2[compactedOrdinal];
        if (edge2 == null || edge2.f > edge.f) {
            edgeArr2[compactedOrdinal] = edge;
        }
    }

    public void addEdges(Version version, Edge[][][] edgeArr, int i, Edge edge) {
        int i2;
        int length = this.c.length();
        int priorityEncoderIndex = this.c.getPriorityEncoderIndex();
        if (priorityEncoderIndex < 0 || !this.c.canEncode(this.a.charAt(i), priorityEncoderIndex)) {
            priorityEncoderIndex = 0;
        } else {
            length = priorityEncoderIndex + 1;
        }
        int i3 = length;
        for (int i4 = priorityEncoderIndex; i4 < i3; i4++) {
            if (this.c.canEncode(this.a.charAt(i), i4)) {
                addEdge(edgeArr, i, new Edge(this, Mode.BYTE, i, i4, 1, edge, version, null));
            }
        }
        Mode mode = Mode.KANJI;
        if (canEncode(mode, this.a.charAt(i))) {
            addEdge(edgeArr, i, new Edge(this, mode, i, 0, 1, edge, version, null));
        }
        int length2 = this.a.length();
        Mode mode2 = Mode.ALPHANUMERIC;
        if (canEncode(mode2, this.a.charAt(i))) {
            int i5 = i + 1;
            addEdge(edgeArr, i, new Edge(this, mode2, i, 0, (i5 >= length2 || !canEncode(mode2, this.a.charAt(i5))) ? 1 : 2, edge, version, null));
        }
        Mode mode3 = Mode.NUMERIC;
        if (canEncode(mode3, this.a.charAt(i))) {
            int i6 = i + 1;
            if (i6 >= length2 || !canEncode(mode3, this.a.charAt(i6))) {
                i2 = 1;
            } else {
                int i7 = i + 2;
                i2 = (i7 >= length2 || !canEncode(mode3, this.a.charAt(i7))) ? 2 : 3;
            }
            addEdge(edgeArr, i, new Edge(this, mode3, i, 0, i2, edge, version, null));
        }
    }

    public boolean canEncode(Mode mode, char c) {
        int i = AnonymousClass1.b[mode.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i == 4 : isNumeric(c) : isAlphanumeric(c) : isDoubleByteKanji(c);
    }

    public ResultList encodeSpecificVersion(Version version) throws WriterException {
        int length = this.a.length();
        Edge[][][] edgeArr = (Edge[][][]) Array.newInstance((Class<?>) Edge.class, length + 1, this.c.length(), 4);
        addEdges(version, edgeArr, 0, null);
        for (int i = 1; i <= length; i++) {
            for (int i2 = 0; i2 < this.c.length(); i2++) {
                for (int i3 = 0; i3 < 4; i3++) {
                    Edge edge = edgeArr[i][i2][i3];
                    if (edge != null && i < length) {
                        addEdges(version, edgeArr, i, edge);
                    }
                }
            }
        }
        int i4 = -1;
        int i5 = Integer.MAX_VALUE;
        int i6 = -1;
        for (int i7 = 0; i7 < this.c.length(); i7++) {
            for (int i8 = 0; i8 < 4; i8++) {
                Edge edge2 = edgeArr[length][i7][i8];
                if (edge2 != null && edge2.f < i5) {
                    i5 = edge2.f;
                    i4 = i7;
                    i6 = i8;
                }
            }
        }
        if (i4 >= 0) {
            return new ResultList(version, edgeArr[length][i4][i6]);
        }
        throw new WriterException("Internal error: failed to encode \"" + this.a + "\"");
    }

    public ResultList encode(Version version) throws WriterException {
        if (version != null) {
            ResultList resultListEncodeSpecificVersion = encodeSpecificVersion(version);
            if (Encoder.willFit(resultListEncodeSpecificVersion.getSize(), getVersion(getVersionSize(resultListEncodeSpecificVersion.getVersion())), this.d)) {
                return resultListEncodeSpecificVersion;
            }
            throw new WriterException("Data too big for version" + version);
        }
        Version[] versionArr = {getVersion(VersionSize.SMALL), getVersion(VersionSize.MEDIUM), getVersion(VersionSize.LARGE)};
        ResultList[] resultListArr = {encodeSpecificVersion(versionArr[0]), encodeSpecificVersion(versionArr[1]), encodeSpecificVersion(versionArr[2])};
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 3; i3++) {
            int size = resultListArr[i3].getSize();
            if (Encoder.willFit(size, versionArr[i3], this.d) && size < i) {
                i2 = i3;
                i = size;
            }
        }
        if (i2 >= 0) {
            return resultListArr[i2];
        }
        throw new WriterException("Data too big for any version");
    }
}
