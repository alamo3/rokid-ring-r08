package com.google.zxing.datamatrix.encoder;

import com.google.zxing.common.MinimalECIInput;
import com.realsil.sdk.bbpro.equalizer.AudioEq;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MinimalEncoder {
    public static final char[] a = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};

    /* JADX INFO: renamed from: com.google.zxing.datamatrix.encoder.MinimalEncoder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[SymbolShapeHint.values().length];
            b = iArr;
            try {
                iArr[SymbolShapeHint.FORCE_SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[SymbolShapeHint.FORCE_RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Mode.values().length];
            a = iArr2;
            try {
                iArr2[Mode.ASCII.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Mode.B256.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Mode.C40.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Mode.TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Mode.X12.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Mode.EDF.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static final class Edge {
        public static final int[] g = {3, 5, 8, 10, 12, 16, 18, 22, 30, 32, 36, 44, 49, 62, 86, 114, GattError.GATT_DUP_REG, 174, AudioEq.SEND_EQ_DATA_LENGTH, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};
        public static final int[] h = {3, 5, 8, 12, 18, 22, 30, 36, 44, 62, 86, 114, GattError.GATT_DUP_REG, 174, AudioEq.SEND_EQ_DATA_LENGTH, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};
        public static final int[] i = {5, 10, 16, 33, 32, 49};
        public final Input a;
        public final Mode b;
        public final int c;
        public final int d;
        public final Edge e;
        public final int f;

        public /* synthetic */ Edge(Input input, Mode mode, int i2, int i3, Edge edge, AnonymousClass1 anonymousClass1) {
            this(input, mode, i2, i3, edge);
        }

        public static byte[] getBytes(int i2) {
            return new byte[]{(byte) i2};
        }

        private static int getC40Value(boolean z, int i2, char c, int i3) {
            if (c == i3) {
                return 27;
            }
            if (z) {
                if (c <= 31) {
                    return c;
                }
                if (c == ' ') {
                    return 3;
                }
                return c <= '/' ? c - '!' : c <= '9' ? c - ',' : c <= '@' ? c - '+' : c <= 'Z' ? c - '3' : c <= '_' ? c - 'E' : c <= 127 ? c - '`' : c;
            }
            if (c != 0) {
                if (i2 == 0 && c <= 3) {
                    return c - 1;
                }
                if (i2 == 1 && c <= 31) {
                    return c;
                }
                if (c == ' ') {
                    return 3;
                }
                if (c >= '!' && c <= '/') {
                    return c - '!';
                }
                if (c >= '0' && c <= '9') {
                    return c - ',';
                }
                if (c >= ':' && c <= '@') {
                    return c - '+';
                }
                if (c >= 'A' && c <= 'Z') {
                    return c - '@';
                }
                if (c >= '[' && c <= '_') {
                    return c - 'E';
                }
                if (c != '`') {
                    return (c < 'a' || c > 'z') ? (c < '{' || c > 127) ? c : c - '`' : c - 'S';
                }
            }
            return 0;
        }

        public static int getShiftValue(char c, boolean z, int i2) {
            if (!(z && MinimalEncoder.isInC40Shift1Set(c)) && (z || !MinimalEncoder.isInTextShift1Set(c))) {
                return (!(z && MinimalEncoder.isInC40Shift2Set(c, i2)) && (z || !MinimalEncoder.isInTextShift2Set(c, i2))) ? 2 : 1;
            }
            return 0;
        }

        private static int getX12Value(char c) {
            if (c == '\r') {
                return 0;
            }
            if (c == '*') {
                return 1;
            }
            if (c == '>') {
                return 2;
            }
            if (c == ' ') {
                return 3;
            }
            return (c < '0' || c > '9') ? (c < 'A' || c > 'Z') ? c : c - '3' : c - ',';
        }

        public static void setC40Word(byte[] bArr, int i2, int i3, int i4, int i5) {
            int i6 = ((i3 & 255) * 1600) + ((i4 & 255) * 40) + (i5 & 255) + 1;
            bArr[i2] = (byte) (i6 / 256);
            bArr[i2 + 1] = (byte) (i6 % 256);
        }

        public int getB256Size() {
            int i2 = 0;
            for (Edge edge = this; edge != null && edge.b == Mode.B256 && i2 <= 250; edge = edge.e) {
                i2++;
            }
            return i2;
        }

        public byte[] getC40Words(boolean z, int i2) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < this.d; i3++) {
                char cCharAt = this.a.charAt(this.c + i3);
                if ((z && HighLevelEncoder.isNativeC40(cCharAt)) || (!z && HighLevelEncoder.isNativeText(cCharAt))) {
                    arrayList.add(Byte.valueOf((byte) getC40Value(z, 0, cCharAt, i2)));
                } else if (MinimalEncoder.isExtendedASCII(cCharAt, i2)) {
                    char c = (char) ((cCharAt & 255) - 128);
                    if (!(z && HighLevelEncoder.isNativeC40(c)) && (z || !HighLevelEncoder.isNativeText(c))) {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        int shiftValue = getShiftValue(c, z, i2);
                        arrayList.add(Byte.valueOf((byte) shiftValue));
                        arrayList.add(Byte.valueOf((byte) getC40Value(z, shiftValue, c, i2)));
                    } else {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        arrayList.add(Byte.valueOf((byte) getC40Value(z, 0, c, i2)));
                    }
                } else {
                    int shiftValue2 = getShiftValue(cCharAt, z, i2);
                    arrayList.add(Byte.valueOf((byte) shiftValue2));
                    arrayList.add(Byte.valueOf((byte) getC40Value(z, shiftValue2, cCharAt, i2)));
                }
            }
            if (arrayList.size() % 3 != 0) {
                arrayList.add((byte) 0);
            }
            byte[] bArr = new byte[(arrayList.size() / 3) * 2];
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList.size(); i5 += 3) {
                setC40Word(bArr, i4, ((Byte) arrayList.get(i5)).byteValue() & 255, ((Byte) arrayList.get(i5 + 1)).byteValue() & 255, ((Byte) arrayList.get(i5 + 2)).byteValue() & 255);
                i4 += 2;
            }
            return bArr;
        }

        public int getCodewordsRemaining(int i2) {
            return getMinSymbolSize(i2) - i2;
        }

        public byte[] getDataBytes() {
            switch (AnonymousClass1.a[this.b.ordinal()]) {
                case 1:
                    return this.a.isECI(this.c) ? getBytes(241, this.a.getECIValue(this.c) + 1) : MinimalEncoder.isExtendedASCII(this.a.charAt(this.c), this.a.getFNC1Character()) ? getBytes(235, this.a.charAt(this.c) - 127) : this.d == 2 ? getBytes(((this.a.charAt(this.c) - '0') * 10) + this.a.charAt(this.c + 1) + 82) : this.a.isFNC1(this.c) ? getBytes(232) : getBytes(this.a.charAt(this.c) + 1);
                case 2:
                    return getBytes(this.a.charAt(this.c));
                case 3:
                    return getC40Words(true, this.a.getFNC1Character());
                case 4:
                    return getC40Words(false, this.a.getFNC1Character());
                case 5:
                    return getX12Words();
                case 6:
                    return getEDFBytes();
                default:
                    return new byte[0];
            }
        }

        public byte[] getEDFBytes() {
            int iCeil = (int) Math.ceil(((double) this.d) / 4.0d);
            byte[] bArr = new byte[iCeil * 3];
            int i2 = this.c;
            int iMin = Math.min((this.d + i2) - 1, this.a.length() - 1);
            for (int i3 = 0; i3 < iCeil; i3 += 3) {
                int[] iArr = new int[4];
                for (int i4 = 0; i4 < 4; i4++) {
                    if (i2 <= iMin) {
                        iArr[i4] = this.a.charAt(i2) & '?';
                        i2++;
                    } else {
                        iArr[i4] = i2 == iMin + 1 ? 31 : 0;
                    }
                }
                int i5 = (iArr[0] << 18) | (iArr[1] << 12) | (iArr[2] << 6) | iArr[3];
                bArr[i3] = (byte) ((i5 >> 16) & 255);
                bArr[i3 + 1] = (byte) ((i5 >> 8) & 255);
                bArr[i3 + 2] = (byte) (i5 & 255);
            }
            return bArr;
        }

        public Mode getEndMode() {
            if (this.b == Mode.EDF) {
                if (this.d < 4) {
                    return Mode.ASCII;
                }
                int lastASCII = getLastASCII();
                if (lastASCII > 0 && getCodewordsRemaining(this.f + lastASCII) <= 2 - lastASCII) {
                    return Mode.ASCII;
                }
            }
            Mode mode = this.b;
            if (mode == Mode.C40 || mode == Mode.TEXT || mode == Mode.X12) {
                if (this.c + this.d >= this.a.length() && getCodewordsRemaining(this.f) == 0) {
                    return Mode.ASCII;
                }
                if (getLastASCII() == 1 && getCodewordsRemaining(this.f + 1) == 0) {
                    return Mode.ASCII;
                }
            }
            return this.b;
        }

        public int getLastASCII() {
            int length = this.a.length();
            int i2 = this.c + this.d;
            int i3 = length - i2;
            if (i3 <= 4 && i2 < length) {
                if (i3 == 1) {
                    return MinimalEncoder.isExtendedASCII(this.a.charAt(i2), this.a.getFNC1Character()) ? 0 : 1;
                }
                if (i3 == 2) {
                    if (!MinimalEncoder.isExtendedASCII(this.a.charAt(i2), this.a.getFNC1Character())) {
                        int i4 = i2 + 1;
                        if (!MinimalEncoder.isExtendedASCII(this.a.charAt(i4), this.a.getFNC1Character())) {
                            return (HighLevelEncoder.isDigit(this.a.charAt(i2)) && HighLevelEncoder.isDigit(this.a.charAt(i4))) ? 1 : 2;
                        }
                    }
                    return 0;
                }
                if (i3 == 3) {
                    if (HighLevelEncoder.isDigit(this.a.charAt(i2)) && HighLevelEncoder.isDigit(this.a.charAt(i2 + 1)) && !MinimalEncoder.isExtendedASCII(this.a.charAt(i2 + 2), this.a.getFNC1Character())) {
                        return 2;
                    }
                    return (HighLevelEncoder.isDigit(this.a.charAt(i2 + 1)) && HighLevelEncoder.isDigit(this.a.charAt(i2 + 2)) && !MinimalEncoder.isExtendedASCII(this.a.charAt(i2), this.a.getFNC1Character())) ? 2 : 0;
                }
                if (HighLevelEncoder.isDigit(this.a.charAt(i2)) && HighLevelEncoder.isDigit(this.a.charAt(i2 + 1)) && HighLevelEncoder.isDigit(this.a.charAt(i2 + 2)) && HighLevelEncoder.isDigit(this.a.charAt(i2 + 3))) {
                    return 2;
                }
            }
            return 0;
        }

        public byte[] getLatchBytes() {
            int[] iArr = AnonymousClass1.a;
            switch (iArr[getPreviousMode().ordinal()]) {
                case 1:
                case 2:
                    int i2 = iArr[this.b.ordinal()];
                    if (i2 == 2) {
                        return getBytes(231);
                    }
                    if (i2 == 3) {
                        return getBytes(230);
                    }
                    if (i2 == 4) {
                        return getBytes(239);
                    }
                    if (i2 == 5) {
                        return getBytes(238);
                    }
                    if (i2 == 6) {
                        return getBytes(240);
                    }
                    break;
                case 3:
                case 4:
                case 5:
                    if (this.b != getPreviousMode()) {
                        switch (iArr[this.b.ordinal()]) {
                            case 1:
                                return getBytes(254);
                            case 2:
                                return getBytes(254, 231);
                            case 3:
                                return getBytes(254, 230);
                            case 4:
                                return getBytes(254, 239);
                            case 5:
                                return getBytes(254, 238);
                            case 6:
                                return getBytes(254, 240);
                        }
                    }
                    break;
            }
            return new byte[0];
        }

        public int getMinSymbolSize(int i2) {
            int i3 = AnonymousClass1.b[this.a.getShapeHint().ordinal()];
            if (i3 == 1) {
                for (int i4 : h) {
                    if (i4 >= i2) {
                        return i4;
                    }
                }
            } else if (i3 == 2) {
                for (int i5 : i) {
                    if (i5 >= i2) {
                        return i5;
                    }
                }
            }
            for (int i6 : g) {
                if (i6 >= i2) {
                    return i6;
                }
            }
            int[] iArr = g;
            return iArr[iArr.length - 1];
        }

        public Mode getMode() {
            return this.b;
        }

        public Mode getPreviousMode() {
            Edge edge = this.e;
            return edge == null ? Mode.ASCII : edge.getEndMode();
        }

        public Mode getPreviousStartMode() {
            Edge edge = this.e;
            return edge == null ? Mode.ASCII : edge.b;
        }

        public byte[] getX12Words() {
            int i2 = (this.d / 3) * 2;
            byte[] bArr = new byte[i2];
            for (int i3 = 0; i3 < i2; i3 += 2) {
                int i4 = (i3 / 2) * 3;
                setC40Word(bArr, i3, getX12Value(this.a.charAt(this.c + i4)), getX12Value(this.a.charAt(this.c + i4 + 1)), getX12Value(this.a.charAt(this.c + i4 + 2)));
            }
            return bArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x0073 A[PHI: r10
  0x0073: PHI (r10v12 int) = (r10v8 int), (r10v8 int), (r10v8 int), (r10v15 int), (r10v15 int), (r10v15 int) binds: [B:55:0x0093, B:57:0x0097, B:59:0x009b, B:38:0x006b, B:40:0x006f, B:41:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0076 A[PHI: r10
  0x0076: PHI (r10v10 int) = (r10v5 int), (r10v5 int), (r10v5 int), (r10v8 int), (r10v15 int), (r10v15 int) binds: [B:69:0x00bb, B:71:0x00bf, B:73:0x00c3, B:52:0x008e, B:32:0x0060, B:34:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private Edge(com.google.zxing.datamatrix.encoder.MinimalEncoder.Input r6, com.google.zxing.datamatrix.encoder.MinimalEncoder.Mode r7, int r8, int r9, com.google.zxing.datamatrix.encoder.MinimalEncoder.Edge r10) {
            /*
                Method dump skipped, instruction units count: 218
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.MinimalEncoder.Edge.<init>(com.google.zxing.datamatrix.encoder.MinimalEncoder$Input, com.google.zxing.datamatrix.encoder.MinimalEncoder$Mode, int, int, com.google.zxing.datamatrix.encoder.MinimalEncoder$Edge):void");
        }

        public static byte[] getBytes(int i2, int i3) {
            return new byte[]{(byte) i2, (byte) i3};
        }
    }

    public static final class Input extends MinimalECIInput {
        public final SymbolShapeHint c;
        public final int d;

        public /* synthetic */ Input(String str, Charset charset, int i, SymbolShapeHint symbolShapeHint, int i2, AnonymousClass1 anonymousClass1) {
            this(str, charset, i, symbolShapeHint, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getMacroId() {
            return this.d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SymbolShapeHint getShapeHint() {
            return this.c;
        }

        private Input(String str, Charset charset, int i, SymbolShapeHint symbolShapeHint, int i2) {
            super(str, charset, i);
            this.c = symbolShapeHint;
            this.d = i2;
        }
    }

    public enum Mode {
        ASCII,
        C40,
        TEXT,
        X12,
        EDF,
        B256
    }

    public static final class Result {
        public final byte[] a;

        public Result(Edge edge) {
            int i;
            Input input = edge.a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i2 = 0;
            int iPrepend = ((edge.b == Mode.C40 || edge.b == Mode.TEXT || edge.b == Mode.X12) && edge.getEndMode() != Mode.ASCII) ? prepend(Edge.getBytes(254), arrayList) : 0;
            for (Edge edge2 = edge; edge2 != null; edge2 = edge2.e) {
                iPrepend += prepend(edge2.getDataBytes(), arrayList);
                if (edge2.e == null || edge2.getPreviousStartMode() != edge2.getMode()) {
                    if (edge2.getMode() == Mode.B256) {
                        if (iPrepend <= 249) {
                            arrayList.add(0, Byte.valueOf((byte) iPrepend));
                            i = iPrepend + 1;
                        } else {
                            arrayList.add(0, Byte.valueOf((byte) (iPrepend % 250)));
                            arrayList.add(0, Byte.valueOf((byte) ((iPrepend / 250) + 249)));
                            i = iPrepend + 2;
                        }
                        arrayList2.add(Integer.valueOf(arrayList.size()));
                        arrayList3.add(Integer.valueOf(i));
                    }
                    prepend(edge2.getLatchBytes(), arrayList);
                    iPrepend = 0;
                }
            }
            if (input.getMacroId() == 5) {
                prepend(Edge.getBytes(236), arrayList);
            } else if (input.getMacroId() == 6) {
                prepend(Edge.getBytes(237), arrayList);
            }
            if (input.getFNC1Character() > 0) {
                prepend(Edge.getBytes(232), arrayList);
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                applyRandomPattern(arrayList, arrayList.size() - ((Integer) arrayList2.get(i3)).intValue(), ((Integer) arrayList3.get(i3)).intValue());
            }
            int minSymbolSize = edge.getMinSymbolSize(arrayList.size());
            if (arrayList.size() < minSymbolSize) {
                arrayList.add((byte) -127);
            }
            while (arrayList.size() < minSymbolSize) {
                arrayList.add(Byte.valueOf((byte) randomize253State(arrayList.size() + 1)));
            }
            this.a = new byte[arrayList.size()];
            while (true) {
                byte[] bArr = this.a;
                if (i2 >= bArr.length) {
                    return;
                }
                bArr[i2] = ((Byte) arrayList.get(i2)).byteValue();
                i2++;
            }
        }

        public static void applyRandomPattern(List<Byte> list, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i + i3;
                int iByteValue = (list.get(i4).byteValue() & 255) + (((i4 + 1) * 149) % 255) + 1;
                if (iByteValue > 255) {
                    iByteValue -= 256;
                }
                list.set(i4, Byte.valueOf((byte) iByteValue));
            }
        }

        public static int prepend(byte[] bArr, List<Byte> list) {
            for (int length = bArr.length - 1; length >= 0; length--) {
                list.add(0, Byte.valueOf(bArr[length]));
            }
            return bArr.length;
        }

        private static int randomize253State(int i) {
            int i2 = (i * 149) % GattError.GATT_CCC_CFG_ERR;
            int i3 = i2 + GattError.GATT_WRONG_STATE;
            return i3 <= 254 ? i3 : i2 - 124;
        }

        public byte[] getBytes() {
            return this.a;
        }
    }

    private MinimalEncoder() {
    }

    public static void addEdge(Edge[][] edgeArr, Edge edge) {
        int i = edge.c + edge.d;
        if (edgeArr[i][edge.getEndMode().ordinal()] == null || edgeArr[i][edge.getEndMode().ordinal()].f > edge.f) {
            edgeArr[i][edge.getEndMode().ordinal()] = edge;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void addEdges(Input input, Edge[][] edgeArr, int i, Edge edge) {
        if (input.isECI(i)) {
            addEdge(edgeArr, new Edge(input, Mode.ASCII, i, 1, edge, null));
            return;
        }
        char cCharAt = input.charAt(i);
        char c = 0;
        if (edge == null || edge.getEndMode() != Mode.EDF) {
            if (HighLevelEncoder.isDigit(cCharAt) && input.haveNCharacters(i, 2) && HighLevelEncoder.isDigit(input.charAt(i + 1))) {
                addEdge(edgeArr, new Edge(input, Mode.ASCII, i, 2, edge, null));
            } else {
                addEdge(edgeArr, new Edge(input, Mode.ASCII, i, 1, edge, null));
            }
            Mode[] modeArr = {Mode.C40, Mode.TEXT};
            int i2 = 0;
            while (i2 < 2) {
                Mode mode = modeArr[i2];
                int[] iArr = new int[1];
                if (getNumberOfC40Words(input, i, mode == Mode.C40 ? 1 : c, iArr) > 0) {
                    addEdge(edgeArr, new Edge(input, mode, i, iArr[c], edge, null));
                }
                i2++;
                c = 0;
            }
            if (input.haveNCharacters(i, 3) && HighLevelEncoder.isNativeX12(input.charAt(i)) && HighLevelEncoder.isNativeX12(input.charAt(i + 1)) && HighLevelEncoder.isNativeX12(input.charAt(i + 2))) {
                addEdge(edgeArr, new Edge(input, Mode.X12, i, 3, edge, null));
            }
            addEdge(edgeArr, new Edge(input, Mode.B256, i, 1, edge, null));
        }
        int i3 = 0;
        while (i3 < 3) {
            int i4 = i + i3;
            if (!input.haveNCharacters(i4, 1) || !HighLevelEncoder.isNativeEDIFACT(input.charAt(i4))) {
                break;
            }
            i3++;
            addEdge(edgeArr, new Edge(input, Mode.EDF, i, i3, edge, null));
        }
        if (i3 == 3 && input.haveNCharacters(i, 4) && HighLevelEncoder.isNativeEDIFACT(input.charAt(i + 3))) {
            addEdge(edgeArr, new Edge(input, Mode.EDF, i, 4, edge, null));
        }
    }

    public static byte[] encode(String str, Charset charset, int i, SymbolShapeHint symbolShapeHint, int i2) {
        return encodeMinimally(new Input(str, charset, i, symbolShapeHint, i2, null)).getBytes();
    }

    public static String encodeHighLevel(String str) {
        return encodeHighLevel(str, null, -1, SymbolShapeHint.FORCE_NONE);
    }

    public static Result encodeMinimally(Input input) {
        int length = input.length();
        int i = 0;
        Edge[][] edgeArr = (Edge[][]) Array.newInstance((Class<?>) Edge.class, length + 1, 6);
        addEdges(input, edgeArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < 6; i3++) {
                Edge edge = edgeArr[i2][i3];
                if (edge != null && i2 < length) {
                    addEdges(input, edgeArr, i2, edge);
                }
            }
            for (int i4 = 0; i4 < 6; i4++) {
                edgeArr[i2 - 1][i4] = null;
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        while (i < 6) {
            Edge edge2 = edgeArr[length][i];
            if (edge2 != null) {
                int i7 = (i < 1 || i > 3) ? edge2.f : edge2.f + 1;
                if (i7 < i6) {
                    i5 = i;
                    i6 = i7;
                }
            }
            i++;
        }
        if (i5 >= 0) {
            return new Result(edgeArr[length][i5]);
        }
        throw new IllegalStateException("Failed to encode \"" + input + "\"");
    }

    public static int getNumberOfC40Words(Input input, int i, boolean z, int[] iArr) {
        int i2 = 0;
        for (int i3 = i; i3 < input.length(); i3++) {
            if (input.isECI(i3)) {
                iArr[0] = 0;
                return 0;
            }
            char cCharAt = input.charAt(i3);
            if ((z && HighLevelEncoder.isNativeC40(cCharAt)) || (!z && HighLevelEncoder.isNativeText(cCharAt))) {
                i2++;
            } else if (isExtendedASCII(cCharAt, input.getFNC1Character())) {
                int i4 = cCharAt & 255;
                i2 = (i4 < 128 || (!(z && HighLevelEncoder.isNativeC40((char) (i4 + (-128)))) && (z || !HighLevelEncoder.isNativeText((char) (i4 + (-128)))))) ? i2 + 4 : i2 + 3;
            } else {
                i2 += 2;
            }
            if (i2 % 3 == 0 || ((i2 - 2) % 3 == 0 && i3 + 1 == input.length())) {
                iArr[0] = (i3 - i) + 1;
                return (int) Math.ceil(((double) i2) / 3.0d);
            }
        }
        iArr[0] = 0;
        return 0;
    }

    public static boolean isExtendedASCII(char c, int i) {
        return c != i && c >= 128 && c <= 255;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInC40Shift1Set(char c) {
        return c <= 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInC40Shift2Set(char c, int i) {
        for (char c2 : a) {
            if (c2 == c) {
                return true;
            }
        }
        return c == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInTextShift1Set(char c) {
        return isInC40Shift1Set(c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInTextShift2Set(char c, int i) {
        return isInC40Shift2Set(c, i);
    }

    public static String encodeHighLevel(String str, Charset charset, int i, SymbolShapeHint symbolShapeHint) {
        int i2;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i2 = 5;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i2 = 6;
        } else {
            i2 = 0;
        }
        return new String(encode(str, charset, i, symbolShapeHint, i2), StandardCharsets.ISO_8859_1);
    }
}
