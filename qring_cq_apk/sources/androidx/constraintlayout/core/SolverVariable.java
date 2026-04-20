package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class SolverVariable implements Comparable<SolverVariable> {
    public static int r = 1;
    public static int s = 1;
    public static int t = 1;
    public static int u = 1;
    public static int v = 1;
    public boolean a;
    public String b;
    public int c;
    public int d;
    public int e;
    public float f;
    public boolean g;
    public float[] h;
    public float[] i;
    public Type j;
    public ArrayRow[] k;
    public int l;
    public int m;
    public boolean n;
    public int o;
    public float p;
    public HashSet q;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.SolverVariable$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Type.values().length];
            a = iArr;
            try {
                iArr[Type.UNRESTRICTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Type.CONSTANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Type.SLACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Type.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Type.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(String str, Type type) {
        this.c = -1;
        this.d = -1;
        this.e = 0;
        this.g = false;
        this.h = new float[9];
        this.i = new float[9];
        this.k = new ArrayRow[16];
        this.l = 0;
        this.m = 0;
        this.n = false;
        this.o = -1;
        this.p = 0.0f;
        this.q = null;
        this.b = str;
        this.j = type;
    }

    private static String getUniqueName(Type type, String str) {
        if (str != null) {
            return str + s;
        }
        int i = AnonymousClass1.a[type.ordinal()];
        if (i == 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("U");
            int i2 = t + 1;
            t = i2;
            sb.append(i2);
            return sb.toString();
        }
        if (i == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("C");
            int i3 = u + 1;
            u = i3;
            sb2.append(i3);
            return sb2.toString();
        }
        if (i == 3) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("S");
            int i4 = r + 1;
            r = i4;
            sb3.append(i4);
            return sb3.toString();
        }
        if (i == 4) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("e");
            int i5 = s + 1;
            s = i5;
            sb4.append(i5);
            return sb4.toString();
        }
        if (i != 5) {
            throw new AssertionError(type.name());
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append("V");
        int i6 = v + 1;
        v = i6;
        sb5.append(i6);
        return sb5.toString();
    }

    public static void increaseErrorId() {
        s++;
    }

    public final void addToRow(ArrayRow arrayRow) {
        int i = 0;
        while (true) {
            int i2 = this.l;
            if (i >= i2) {
                ArrayRow[] arrayRowArr = this.k;
                if (i2 >= arrayRowArr.length) {
                    this.k = (ArrayRow[]) Arrays.copyOf(arrayRowArr, arrayRowArr.length * 2);
                }
                ArrayRow[] arrayRowArr2 = this.k;
                int i3 = this.l;
                arrayRowArr2[i3] = arrayRow;
                this.l = i3 + 1;
                return;
            }
            if (this.k[i] == arrayRow) {
                return;
            } else {
                i++;
            }
        }
    }

    public void clearStrengths() {
        for (int i = 0; i < 9; i++) {
            this.h[i] = 0.0f;
        }
    }

    public String getName() {
        return this.b;
    }

    public final void removeFromRow(ArrayRow arrayRow) {
        int i = this.l;
        int i2 = 0;
        while (i2 < i) {
            if (this.k[i2] == arrayRow) {
                while (i2 < i - 1) {
                    ArrayRow[] arrayRowArr = this.k;
                    int i3 = i2 + 1;
                    arrayRowArr[i2] = arrayRowArr[i3];
                    i2 = i3;
                }
                this.l--;
                return;
            }
            i2++;
        }
    }

    public void reset() {
        this.b = null;
        this.j = Type.UNKNOWN;
        this.e = 0;
        this.c = -1;
        this.d = -1;
        this.f = 0.0f;
        this.g = false;
        this.n = false;
        this.o = -1;
        this.p = 0.0f;
        int i = this.l;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2] = null;
        }
        this.l = 0;
        this.m = 0;
        this.a = false;
        Arrays.fill(this.i, 0.0f);
    }

    public void setFinalValue(LinearSystem linearSystem, float f) {
        this.f = f;
        this.g = true;
        this.n = false;
        this.o = -1;
        this.p = 0.0f;
        int i = this.l;
        this.d = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].updateFromFinalVariable(linearSystem, this, false);
        }
        this.l = 0;
    }

    public void setName(String str) {
        this.b = str;
    }

    public void setSynonym(LinearSystem linearSystem, SolverVariable solverVariable, float f) {
        this.n = true;
        this.o = solverVariable.c;
        this.p = f;
        int i = this.l;
        this.d = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].updateFromSynonymVariable(linearSystem, this, false);
        }
        this.l = 0;
        linearSystem.displayReadableRows();
    }

    public void setType(Type type, String str) {
        this.j = type;
    }

    public String strengthsToString() {
        String str = this + "[";
        boolean z = false;
        boolean z2 = true;
        for (int i = 0; i < this.h.length; i++) {
            String str2 = str + this.h[i];
            float[] fArr = this.h;
            float f = fArr[i];
            if (f > 0.0f) {
                z = false;
            } else if (f < 0.0f) {
                z = true;
            }
            if (f != 0.0f) {
                z2 = false;
            }
            str = i < fArr.length - 1 ? str2 + ", " : str2 + "] ";
        }
        if (z) {
            str = str + " (-)";
        }
        if (!z2) {
            return str;
        }
        return str + " (*)";
    }

    public String toString() {
        if (this.b != null) {
            return "" + this.b;
        }
        return "" + this.c;
    }

    public final void updateReferencesWithNewDefinition(LinearSystem linearSystem, ArrayRow arrayRow) {
        int i = this.l;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].updateFromRow(linearSystem, arrayRow, false);
        }
        this.l = 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(SolverVariable solverVariable) {
        return this.c - solverVariable.c;
    }

    public SolverVariable(Type type, String str) {
        this.c = -1;
        this.d = -1;
        this.e = 0;
        this.g = false;
        this.h = new float[9];
        this.i = new float[9];
        this.k = new ArrayRow[16];
        this.l = 0;
        this.m = 0;
        this.n = false;
        this.o = -1;
        this.p = 0.0f;
        this.q = null;
        this.j = type;
    }
}
