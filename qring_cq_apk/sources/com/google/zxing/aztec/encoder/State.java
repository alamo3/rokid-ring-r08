package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;
import com.realsil.sdk.bbpro.params.Mmi;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class State {
    public static final State f = new State(Token.b, 0, 0, 0);
    public final int a;
    public final Token b;
    public final int c;
    public final int d;
    public final int e;

    private State(Token token, int i, int i2, int i3) {
        this.b = token;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = calculateBinaryShiftCost(i2);
    }

    private static int calculateBinaryShiftCost(int i) {
        if (i > 62) {
            return 21;
        }
        if (i > 31) {
            return 20;
        }
        return i > 0 ? 10 : 0;
    }

    public State addBinaryShiftChar(int i) {
        Token tokenAdd = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int i4 = HighLevelEncoder.d[i2][0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            tokenAdd = tokenAdd.add(i5, i6);
            i3 += i6;
            i2 = 0;
        }
        int i7 = this.c;
        State state = new State(tokenAdd, i2, i7 + 1, i3 + ((i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8));
        return state.c == 2078 ? state.endBinaryShift(i + 1) : state;
    }

    public State appendFLGn(int i) {
        Token tokenAdd;
        Token token = shiftAndAppend(4, 0).b;
        int length = 3;
        if (i < 0) {
            tokenAdd = token.add(0, 3);
        } else {
            if (i > 999999) {
                throw new IllegalArgumentException("ECI code must be between 0 and 999999");
            }
            byte[] bytes = Integer.toString(i).getBytes(StandardCharsets.ISO_8859_1);
            Token tokenAdd2 = token.add(bytes.length, 3);
            for (byte b : bytes) {
                tokenAdd2 = tokenAdd2.add(b + Mmi.AU_MMI_ANC_CYCLE, 4);
            }
            length = 3 + (bytes.length * 4);
            tokenAdd = tokenAdd2;
        }
        return new State(tokenAdd, this.a, 0, this.d + length);
    }

    public State endBinaryShift(int i) {
        int i2 = this.c;
        return i2 == 0 ? this : new State(this.b.addBinaryShift(i - i2, i2), this.a, 0, this.d);
    }

    public int getBinaryShiftByteCount() {
        return this.c;
    }

    public int getBitCount() {
        return this.d;
    }

    public int getMode() {
        return this.a;
    }

    public Token getToken() {
        return this.b;
    }

    public boolean isBetterThanOrEqualTo(State state) {
        int i = this.d + (HighLevelEncoder.d[this.a][state.a] >> 16);
        int i2 = this.c;
        int i3 = state.c;
        if (i2 < i3) {
            i += state.e - this.e;
        } else if (i2 > i3 && i3 > 0) {
            i += 10;
        }
        return i <= state.d;
    }

    public State latchAndAppend(int i, int i2) {
        int i3 = this.d;
        Token tokenAdd = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = HighLevelEncoder.d[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            tokenAdd = tokenAdd.add(i6, i7);
            i3 += i7;
        }
        int i8 = i == 2 ? 4 : 5;
        return new State(tokenAdd.add(i2, i8), i, 0, i3 + i8);
    }

    public State shiftAndAppend(int i, int i2) {
        Token token = this.b;
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        return new State(token.add(HighLevelEncoder.f[i3][i], i4).add(i2, 5), this.a, 0, this.d + i4 + 5);
    }

    public BitArray toBitArray(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        for (Token previous = endBinaryShift(bArr.length).b; previous != null; previous = previous.getPrevious()) {
            arrayList.add(previous);
        }
        BitArray bitArray = new BitArray();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Token) arrayList.get(size)).appendTo(bitArray, bArr);
        }
        return bitArray;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", HighLevelEncoder.c[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
