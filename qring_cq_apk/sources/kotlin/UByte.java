package kotlin;

import com.google.firebase.messaging.Constants;
import kotlin.internal.InlineOnly;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\n\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087@\u0018\u0000 x2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001yB\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0097\n¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0014\u0010\tJ\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\u0016\u0010\rJ\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u0017\u0010\u0010J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u001a\u0010\tJ\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\u001c\u0010\rJ\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u001d\u0010\u0010J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b\u001e\u0010\u0019J\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u001f\u0010\tJ\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b!\u0010\rJ\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\"\u0010\u0010J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b#\u0010\u0019J\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b$\u0010\tJ\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b&\u0010\rJ\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b'\u0010\u0010J\u0018\u0010%\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b(\u0010\u0019J\u0018\u0010*\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b)\u0010\tJ\u0018\u0010*\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b+\u0010\rJ\u0018\u0010*\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b,\u0010\u0010J\u0018\u0010*\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b-\u0010\u0019J\u0018\u0010/\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b.\u0010\tJ\u0018\u0010/\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000bH\u0087\b¢\u0006\u0004\b0\u0010\rJ\u0018\u0010/\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b1\u0010\u0010J\u0018\u0010/\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0087\b¢\u0006\u0004\b2\u0010\u0019J\u0018\u00105\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b3\u00104J\u0018\u00105\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000bH\u0087\b¢\u0006\u0004\b6\u00107J\u0018\u00105\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b8\u0010\u0010J\u0018\u00105\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0087\b¢\u0006\u0004\b9\u0010\u0019J\u0013\u0010;\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b:\u0010\u0005J\u0013\u0010=\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b<\u0010\u0005J\u0018\u0010A\u001a\u00020>2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b?\u0010@J\u0018\u0010C\u001a\u00020>2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\bB\u0010@J\u0018\u0010E\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bD\u00104J\u0018\u0010G\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bF\u00104J\u0018\u0010I\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\bH\u00104J\u0013\u0010K\u001a\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\bJ\u0010\u0005J\u0010\u0010M\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\bL\u0010\u0005J\u0010\u0010Q\u001a\u00020NH\u0087\b¢\u0006\u0004\bO\u0010PJ\u0010\u0010T\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\bR\u0010SJ\u0010\u0010X\u001a\u00020UH\u0087\b¢\u0006\u0004\bV\u0010WJ\u0013\u0010Z\u001a\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\bY\u0010\u0005J\u0013\u0010\\\u001a\u00020\u000bH\u0087\bø\u0001\u0000¢\u0006\u0004\b[\u0010PJ\u0013\u0010^\u001a\u00020\u000eH\u0087\bø\u0001\u0000¢\u0006\u0004\b]\u0010SJ\u0013\u0010`\u001a\u00020\u0011H\u0087\bø\u0001\u0000¢\u0006\u0004\b_\u0010WJ\u0010\u0010d\u001a\u00020aH\u0087\b¢\u0006\u0004\bb\u0010cJ\u0010\u0010h\u001a\u00020eH\u0087\b¢\u0006\u0004\bf\u0010gJ\u000f\u0010l\u001a\u00020iH\u0016¢\u0006\u0004\bj\u0010kJ\u0010\u0010n\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\bm\u0010SJ\u001a\u0010s\u001a\u00020p2\b\u0010\u0006\u001a\u0004\u0018\u00010oHÖ\u0003¢\u0006\u0004\bq\u0010rR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\bt\u0010u\u0012\u0004\bv\u0010w\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!¨\u0006z"}, d2 = {"Lkotlin/UByte;", "", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "constructor-impl", "(B)B", "other", "", "compareTo-7apg3OU", "(BB)I", "compareTo", "Lkotlin/UShort;", "compareTo-xj2QHRw", "(BS)I", "Lkotlin/UInt;", "compareTo-WZ4Q5Ns", "(BI)I", "Lkotlin/ULong;", "compareTo-VKZWuLQ", "(BJ)I", "plus-7apg3OU", "plus", "plus-xj2QHRw", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "(BJ)J", "minus-7apg3OU", "minus", "minus-xj2QHRw", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "times-7apg3OU", "times", "times-xj2QHRw", "times-WZ4Q5Ns", "times-VKZWuLQ", "div-7apg3OU", "div", "div-xj2QHRw", "div-WZ4Q5Ns", "div-VKZWuLQ", "rem-7apg3OU", "rem", "rem-xj2QHRw", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "floorDiv-7apg3OU", "floorDiv", "floorDiv-xj2QHRw", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "mod-7apg3OU", "(BB)B", "mod", "mod-xj2QHRw", "(BS)S", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "inc-w2LRezQ", "inc", "dec-w2LRezQ", "dec", "Lkotlin/ranges/UIntRange;", "rangeTo-7apg3OU", "(BB)Lkotlin/ranges/UIntRange;", "rangeTo", "rangeUntil-7apg3OU", "rangeUntil", "and-7apg3OU", "and", "or-7apg3OU", "or", "xor-7apg3OU", "xor", "inv-w2LRezQ", "inv", "toByte-impl", "toByte", "", "toShort-impl", "(B)S", "toShort", "toInt-impl", "(B)I", "toInt", "", "toLong-impl", "(B)J", "toLong", "toUByte-w2LRezQ", "toUByte", "toUShort-Mh2AYeg", "toUShort", "toUInt-pVg5ArA", "toUInt", "toULong-s-VKNKU", "toULong", "", "toFloat-impl", "(B)F", "toFloat", "", "toDouble-impl", "(B)D", "toDouble", "", "toString-impl", "(B)Ljava/lang/String;", "toString", "hashCode-impl", "hashCode", "", "", "equals-impl", "(BLjava/lang/Object;)Z", "equals", "a", "B", "getData$annotations", "()V", "b", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
@JvmInline
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class UByte implements Comparable<UByte> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final byte data;

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ UByte(byte b) {
        this.data = b;
    }

    @InlineOnly
    /* JADX INFO: renamed from: and-7apg3OU, reason: not valid java name */
    private static final byte m94and7apg3OU(byte b, byte b2) {
        return m101constructorimpl((byte) (b & b2));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UByte m95boximpl(byte b) {
        return new UByte(b);
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private int m96compareTo7apg3OU(byte b) {
        return Intrinsics.compare(getData() & 255, b & 255);
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m98compareToVKZWuLQ(byte b, long j) {
        return Long.compareUnsigned(ULong.m257constructorimpl(((long) b) & 255), j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m99compareToWZ4Q5Ns(byte b, int i) {
        return Integer.compareUnsigned(UInt.m178constructorimpl(b & 255), i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m100compareToxj2QHRw(byte b, short s) {
        return Intrinsics.compare(b & 255, s & 65535);
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte m101constructorimpl(byte b) {
        return b;
    }

    @InlineOnly
    /* JADX INFO: renamed from: dec-w2LRezQ, reason: not valid java name */
    private static final byte m102decw2LRezQ(byte b) {
        return m101constructorimpl((byte) (b - 1));
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m103div7apg3OU(byte b, byte b2) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(b & 255), UInt.m178constructorimpl(b2 & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m104divVKZWuLQ(byte b, long j) {
        return Long.divideUnsigned(ULong.m257constructorimpl(((long) b) & 255), j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m105divWZ4Q5Ns(byte b, int i) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(b & 255), i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m106divxj2QHRw(byte b, short s) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(b & 255), UInt.m178constructorimpl(s & 65535));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m107equalsimpl(byte b, Object obj) {
        return (obj instanceof UByte) && b == ((UByte) obj).getData();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m108equalsimpl0(byte b, byte b2) {
        return b == b2;
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m109floorDiv7apg3OU(byte b, byte b2) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(b & 255), UInt.m178constructorimpl(b2 & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m110floorDivVKZWuLQ(byte b, long j) {
        return Long.divideUnsigned(ULong.m257constructorimpl(((long) b) & 255), j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m111floorDivWZ4Q5Ns(byte b, int i) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(b & 255), i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m112floorDivxj2QHRw(byte b, short s) {
        return Integer.divideUnsigned(UInt.m178constructorimpl(b & 255), UInt.m178constructorimpl(s & 65535));
    }

    @PublishedApi
    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m113hashCodeimpl(byte b) {
        return Byte.hashCode(b);
    }

    @InlineOnly
    /* JADX INFO: renamed from: inc-w2LRezQ, reason: not valid java name */
    private static final byte m114incw2LRezQ(byte b) {
        return m101constructorimpl((byte) (b + 1));
    }

    @InlineOnly
    /* JADX INFO: renamed from: inv-w2LRezQ, reason: not valid java name */
    private static final byte m115invw2LRezQ(byte b) {
        return m101constructorimpl((byte) (~b));
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m116minus7apg3OU(byte b, byte b2) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(b & 255) - UInt.m178constructorimpl(b2 & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m117minusVKZWuLQ(byte b, long j) {
        return ULong.m257constructorimpl(ULong.m257constructorimpl(((long) b) & 255) - j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m118minusWZ4Q5Ns(byte b, int i) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(b & 255) - i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m119minusxj2QHRw(byte b, short s) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(b & 255) - UInt.m178constructorimpl(s & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m120mod7apg3OU(byte b, byte b2) {
        return m101constructorimpl((byte) Integer.remainderUnsigned(UInt.m178constructorimpl(b & 255), UInt.m178constructorimpl(b2 & 255)));
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m121modVKZWuLQ(byte b, long j) {
        return Long.remainderUnsigned(ULong.m257constructorimpl(((long) b) & 255), j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m122modWZ4Q5Ns(byte b, int i) {
        return Integer.remainderUnsigned(UInt.m178constructorimpl(b & 255), i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m123modxj2QHRw(byte b, short s) {
        return UShort.m364constructorimpl((short) Integer.remainderUnsigned(UInt.m178constructorimpl(b & 255), UInt.m178constructorimpl(s & 65535)));
    }

    @InlineOnly
    /* JADX INFO: renamed from: or-7apg3OU, reason: not valid java name */
    private static final byte m124or7apg3OU(byte b, byte b2) {
        return m101constructorimpl((byte) (b | b2));
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m125plus7apg3OU(byte b, byte b2) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(b & 255) + UInt.m178constructorimpl(b2 & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m126plusVKZWuLQ(byte b, long j) {
        return ULong.m257constructorimpl(ULong.m257constructorimpl(((long) b) & 255) + j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m127plusWZ4Q5Ns(byte b, int i) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(b & 255) + i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m128plusxj2QHRw(byte b, short s) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(b & 255) + UInt.m178constructorimpl(s & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: rangeTo-7apg3OU, reason: not valid java name */
    private static final UIntRange m129rangeTo7apg3OU(byte b, byte b2) {
        return new UIntRange(UInt.m178constructorimpl(b & 255), UInt.m178constructorimpl(b2 & 255), null);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    /* JADX INFO: renamed from: rangeUntil-7apg3OU, reason: not valid java name */
    private static final UIntRange m130rangeUntil7apg3OU(byte b, byte b2) {
        return URangesKt.m1350untilJ1ME1BU(UInt.m178constructorimpl(b & 255), UInt.m178constructorimpl(b2 & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m131rem7apg3OU(byte b, byte b2) {
        return Integer.remainderUnsigned(UInt.m178constructorimpl(b & 255), UInt.m178constructorimpl(b2 & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m132remVKZWuLQ(byte b, long j) {
        return Long.remainderUnsigned(ULong.m257constructorimpl(((long) b) & 255), j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m133remWZ4Q5Ns(byte b, int i) {
        return Integer.remainderUnsigned(UInt.m178constructorimpl(b & 255), i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m134remxj2QHRw(byte b, short s) {
        return Integer.remainderUnsigned(UInt.m178constructorimpl(b & 255), UInt.m178constructorimpl(s & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m135times7apg3OU(byte b, byte b2) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(b & 255) * UInt.m178constructorimpl(b2 & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m136timesVKZWuLQ(byte b, long j) {
        return ULong.m257constructorimpl(ULong.m257constructorimpl(((long) b) & 255) * j);
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m137timesWZ4Q5Ns(byte b, int i) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(b & 255) * i);
    }

    @InlineOnly
    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m138timesxj2QHRw(byte b, short s) {
        return UInt.m178constructorimpl(UInt.m178constructorimpl(b & 255) * UInt.m178constructorimpl(s & 65535));
    }

    @InlineOnly
    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m139toByteimpl(byte b) {
        return b;
    }

    @InlineOnly
    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m140toDoubleimpl(byte b) {
        return UnsignedKt.uintToDouble(b & 255);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m141toFloatimpl(byte b) {
        return (float) UnsignedKt.uintToDouble(b & 255);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m142toIntimpl(byte b) {
        return b & 255;
    }

    @InlineOnly
    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m143toLongimpl(byte b) {
        return ((long) b) & 255;
    }

    @InlineOnly
    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m144toShortimpl(byte b) {
        return (short) (b & 255);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m145toStringimpl(byte b) {
        return String.valueOf(b & 255);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m146toUBytew2LRezQ(byte b) {
        return b;
    }

    @InlineOnly
    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m147toUIntpVg5ArA(byte b) {
        return UInt.m178constructorimpl(b & 255);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m148toULongsVKNKU(byte b) {
        return ULong.m257constructorimpl(((long) b) & 255);
    }

    @InlineOnly
    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m149toUShortMh2AYeg(byte b) {
        return UShort.m364constructorimpl((short) (b & 255));
    }

    @InlineOnly
    /* JADX INFO: renamed from: xor-7apg3OU, reason: not valid java name */
    private static final byte m150xor7apg3OU(byte b, byte b2) {
        return m101constructorimpl((byte) (b ^ b2));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UByte uByte) {
        return Intrinsics.compare(getData() & 255, uByte.getData() & 255);
    }

    public boolean equals(Object obj) {
        return m107equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m113hashCodeimpl(this.data);
    }

    @NotNull
    public String toString() {
        return m145toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ byte getData() {
        return this.data;
    }

    @InlineOnly
    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static int m97compareTo7apg3OU(byte b, byte b2) {
        return Intrinsics.compare(b & 255, b2 & 255);
    }
}
