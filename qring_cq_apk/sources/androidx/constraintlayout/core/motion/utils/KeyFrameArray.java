package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import com.baidu.location.LocationConst;
import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class KeyFrameArray {

    public static class CustomArray {
        public int[] a = new int[LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH];
        public CustomAttribute[] b = new CustomAttribute[LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH];
        public int c;

        public CustomArray() {
            clear();
        }

        public void append(int i, CustomAttribute customAttribute) {
            if (this.b[i] != null) {
                remove(i);
            }
            this.b[i] = customAttribute;
            int[] iArr = this.a;
            int i2 = this.c;
            this.c = i2 + 1;
            iArr[i2] = i;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.a, 999);
            Arrays.fill(this.b, (Object) null);
            this.c = 0;
        }

        public void dump() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.a, this.c)));
            printStream.print("K: [");
            int i = 0;
            while (i < this.c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "" : ", ");
                sb.append(valueAt(i));
                printStream2.print(sb.toString());
                i++;
            }
            System.out.println("]");
        }

        public int keyAt(int i) {
            return this.a[i];
        }

        public void remove(int i) {
            this.b[i] = null;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = this.c;
                if (i2 >= i4) {
                    this.c = i4 - 1;
                    return;
                }
                int[] iArr = this.a;
                if (i == iArr[i2]) {
                    iArr[i2] = 999;
                    i3++;
                }
                if (i2 != i3) {
                    iArr[i2] = iArr[i3];
                }
                i3++;
                i2++;
            }
        }

        public int size() {
            return this.c;
        }

        public CustomAttribute valueAt(int i) {
            return this.b[this.a[i]];
        }
    }

    public static class CustomVar {
        public int[] a = new int[LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH];
        public CustomVariable[] b = new CustomVariable[LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH];
        public int c;

        public CustomVar() {
            clear();
        }

        public void append(int i, CustomVariable customVariable) {
            if (this.b[i] != null) {
                remove(i);
            }
            this.b[i] = customVariable;
            int[] iArr = this.a;
            int i2 = this.c;
            this.c = i2 + 1;
            iArr[i2] = i;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.a, 999);
            Arrays.fill(this.b, (Object) null);
            this.c = 0;
        }

        public void dump() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.a, this.c)));
            printStream.print("K: [");
            int i = 0;
            while (i < this.c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "" : ", ");
                sb.append(valueAt(i));
                printStream2.print(sb.toString());
                i++;
            }
            System.out.println("]");
        }

        public int keyAt(int i) {
            return this.a[i];
        }

        public void remove(int i) {
            this.b[i] = null;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = this.c;
                if (i2 >= i4) {
                    this.c = i4 - 1;
                    return;
                }
                int[] iArr = this.a;
                if (i == iArr[i2]) {
                    iArr[i2] = 999;
                    i3++;
                }
                if (i2 != i3) {
                    iArr[i2] = iArr[i3];
                }
                i3++;
                i2++;
            }
        }

        public int size() {
            return this.c;
        }

        public CustomVariable valueAt(int i) {
            return this.b[this.a[i]];
        }
    }

    public static class FloatArray {
        public int[] a = new int[LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH];
        public float[][] b = new float[LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH][];
        public int c;

        public FloatArray() {
            clear();
        }

        public void append(int i, float[] fArr) {
            if (this.b[i] != null) {
                remove(i);
            }
            this.b[i] = fArr;
            int[] iArr = this.a;
            int i2 = this.c;
            this.c = i2 + 1;
            iArr[i2] = i;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.a, 999);
            Arrays.fill(this.b, (Object) null);
            this.c = 0;
        }

        public void dump() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.a, this.c)));
            printStream.print("K: [");
            int i = 0;
            while (i < this.c) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "" : ", ");
                sb.append(Arrays.toString(valueAt(i)));
                printStream2.print(sb.toString());
                i++;
            }
            System.out.println("]");
        }

        public int keyAt(int i) {
            return this.a[i];
        }

        public void remove(int i) {
            this.b[i] = null;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = this.c;
                if (i2 >= i4) {
                    this.c = i4 - 1;
                    return;
                }
                int[] iArr = this.a;
                if (i == iArr[i2]) {
                    iArr[i2] = 999;
                    i3++;
                }
                if (i2 != i3) {
                    iArr[i2] = iArr[i3];
                }
                i3++;
                i2++;
            }
        }

        public int size() {
            return this.c;
        }

        public float[] valueAt(int i) {
            return this.b[this.a[i]];
        }
    }
}
